package com.example.data.repository

import android.content.ContentResolver
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import android.util.Base64
import com.example.data.model.SelectedImageFile
import com.example.data.model.UploadBuktiRequest
import com.example.data.model.UploadResult
import com.example.data.model.WargaTarif
import com.example.data.remote.RetribusiApiService
import java.io.ByteArrayOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RetribusiRepository(
  private val apiService: RetribusiApiService = RetribusiApiService(),
) {

  suspend fun getListWarga(): Result<Map<String, Map<String, WargaTarif>>> {
    return apiService.fetchListWarga()
  }

  suspend fun uploadBukti(request: UploadBuktiRequest): Result<UploadResult> {
    return apiService.uploadBukti(request)
  }

  suspend fun prepareImageFile(
    contentResolver: ContentResolver,
    uri: Uri,
  ): Result<SelectedImageFile> =
    withContext(Dispatchers.IO) {
      try {
        val displayName = resolveFileName(contentResolver, uri)
        val rawBytes =
          contentResolver.openInputStream(uri)?.use { it.readBytes() }
            ?: return@withContext Result.failure(IllegalStateException("Tidak dapat membaca file"))

        val (finalBytes, mimeType) =
          if (rawBytes.size > MAX_RAW_BYTES) {
            compressBitmapToJpeg(rawBytes) to "image/jpeg"
          } else {
            val detectedMime = contentResolver.getType(uri) ?: "image/jpeg"
            rawBytes to detectedMime
          }

        val encoded = Base64.encodeToString(finalBytes, Base64.NO_WRAP)
        Result.success(
          SelectedImageFile(
            uriString = uri.toString(),
            fileName = displayName,
            mimeType = mimeType,
            base64Content = encoded,
          )
        )
      } catch (e: Exception) {
        Result.failure(e)
      }
    }

  private fun resolveFileName(contentResolver: ContentResolver, uri: Uri): String {
    contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
      cursor ->
      if (cursor.moveToFirst()) {
        val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        if (index >= 0) {
          val name = cursor.getString(index)
          if (!name.isNullOrBlank()) return name
        }
      }
    }
    return uri.lastPathSegment?.substringAfterLast('/')?.takeIf { it.isNotBlank() }
      ?: "bukti_transfer.jpg"
  }

  private fun compressBitmapToJpeg(rawBytes: ByteArray): ByteArray {
    val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size, options)
    var sampleSize = 1
    while (options.outWidth / sampleSize > 1600 || options.outHeight / sampleSize > 1600) {
      sampleSize *= 2
    }
    val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
    val bitmap = BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size, decodeOpts)
      ?: return rawBytes
    val out = ByteArrayOutputStream()
    bitmap.compress(Bitmap.CompressFormat.JPEG, 82, out)
    bitmap.recycle()
    return out.toByteArray()
  }

  companion object {
    private const val MAX_RAW_BYTES = 2 * 1024 * 1024 // 2 MB threshold for safe Apps Script upload
  }
}
