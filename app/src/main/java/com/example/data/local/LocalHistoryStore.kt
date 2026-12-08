package com.example.data.local

import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.example.data.model.PaymentHistoryItem
import com.example.data.model.UserProfileSettings
import java.io.File
import java.io.FileOutputStream
import kotlin.math.max
import org.json.JSONArray
import org.json.JSONObject

class LocalHistoryStore(private val context: Context) {
  private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

  fun loadHistory(): List<PaymentHistoryItem> {
    val raw = prefs.getString(KEY_HISTORY, null) ?: return emptyList()
    return try {
      val array = JSONArray(raw)
      buildList {
        for (i in 0 until array.length()) {
          val obj = array.optJSONObject(i) ?: continue
          add(
            PaymentHistoryItem(
              id = obj.optLong("id", 0L),
              kelurahan = obj.optString("kelurahan", ""),
              namaPelanggan = obj.optString("namaPelanggan", ""),
              infoPeriode = obj.optString("infoPeriode", ""),
              nominal = obj.optInt("nominal", 0),
              metodeLabel = obj.optString("metodeLabel", ""),
              timestampMillis = obj.optLong("timestampMillis", 0L),
            )
          )
        }
      }
    } catch (_: Exception) {
      emptyList()
    }
  }

  fun addHistoryItem(item: PaymentHistoryItem): List<PaymentHistoryItem> {
    val updated = (listOf(item) + loadHistory()).take(50)
    saveHistory(updated)
    prefs
      .edit()
      .putString(KEY_LAST_KELURAHAN, item.kelurahan)
      .putString(KEY_LAST_NAMA, item.namaPelanggan)
      .apply()
    return updated
  }

  fun clearHistory() {
    prefs.edit().remove(KEY_HISTORY).apply()
  }

  fun getLastProfile(): Pair<String?, String?> {
    val kel = prefs.getString(KEY_LAST_KELURAHAN, null)
    val nama = prefs.getString(KEY_LAST_NAMA, null)
    return kel to nama
  }

  fun loadProfileSettings(): UserProfileSettings {
    val displayName = prefs.getString(KEY_PROFILE_NAME, "").orEmpty()
    val kelurahan = prefs.getString(KEY_PROFILE_KELURAHAN, "").orEmpty()
    val alamatOrPhone = prefs.getString(KEY_PROFILE_ALAMAT_PHONE, "").orEmpty()
    val savedPhotoPath = prefs.getString(KEY_PROFILE_PHOTO_PATH, "").orEmpty()
    val validPhotoPath =
      if (savedPhotoPath.isNotBlank() && File(savedPhotoPath).exists()) savedPhotoPath else ""
    return UserProfileSettings(
      displayName = displayName,
      kelurahan = kelurahan,
      alamatOrPhone = alamatOrPhone,
      photoPath = validPhotoPath,
    )
  }

  fun saveProfileSettings(settings: UserProfileSettings) {
    prefs
      .edit()
      .putString(KEY_PROFILE_NAME, settings.displayName.trim())
      .putString(KEY_PROFILE_KELURAHAN, settings.kelurahan.trim())
      .putString(KEY_PROFILE_ALAMAT_PHONE, settings.alamatOrPhone.trim())
      .putString(KEY_PROFILE_PHOTO_PATH, settings.photoPath)
      .apply()
  }

  fun saveProfilePhoto(contentResolver: ContentResolver, uri: Uri): Result<String> {
    return runCatching {
      val bytes =
        contentResolver.openInputStream(uri)?.use { it.readBytes() }
          ?: error("Tidak dapat membaca foto yang dipilih")

      val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
      BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
      val maxDim = max(bounds.outWidth, bounds.outHeight)
      var sampleSize = 1
      while (maxDim / sampleSize > 1024) {
        sampleSize *= 2
      }

      val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
      val decoded =
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, decodeOpts)
          ?: error("Format foto tidak didukung")

      val scaled =
        if (max(decoded.width, decoded.height) > 640) {
          val ratio = 640f / max(decoded.width, decoded.height).toFloat()
          val w = (decoded.width * ratio).toInt().coerceAtLeast(1)
          val h = (decoded.height * ratio).toInt().coerceAtLeast(1)
          Bitmap.createScaledBitmap(decoded, w, h, true).also {
            if (it != decoded) decoded.recycle()
          }
        } else {
          decoded
        }

      // Clean up old profile photo files
      context.filesDir
        .listFiles { file -> file.name.startsWith("user_profile_photo_") }
        ?.forEach { it.delete() }

      val outFile = File(context.filesDir, "user_profile_photo_${System.currentTimeMillis()}.jpg")
      FileOutputStream(outFile).use { fos ->
        scaled.compress(Bitmap.CompressFormat.JPEG, 88, fos)
      }
      scaled.recycle()

      prefs.edit().putString(KEY_PROFILE_PHOTO_PATH, outFile.absolutePath).apply()
      outFile.absolutePath
    }
  }

  fun clearProfilePhoto() {
    context.filesDir
      .listFiles { file -> file.name.startsWith("user_profile_photo_") }
      ?.forEach { it.delete() }
    prefs.edit().remove(KEY_PROFILE_PHOTO_PATH).apply()
  }

  private fun saveHistory(items: List<PaymentHistoryItem>) {
    val array = JSONArray()
    items.forEach { item ->
      array.put(
        JSONObject().apply {
          put("id", item.id)
          put("kelurahan", item.kelurahan)
          put("namaPelanggan", item.namaPelanggan)
          put("infoPeriode", item.infoPeriode)
          put("nominal", item.nominal)
          put("metodeLabel", item.metodeLabel)
          put("timestampMillis", item.timestampMillis)
        }
      )
    }
    prefs.edit().putString(KEY_HISTORY, array.toString()).apply()
  }

  companion object {
    private const val PREFS_NAME = "siberes_pay_local"
    private const val KEY_HISTORY = "payment_history"
    private const val KEY_LAST_KELURAHAN = "last_kelurahan"
    private const val KEY_LAST_NAMA = "last_nama"
    private const val KEY_PROFILE_NAME = "profile_display_name"
    private const val KEY_PROFILE_KELURAHAN = "profile_unit_kelurahan"
    private const val KEY_PROFILE_ALAMAT_PHONE = "profile_alamat_phone"
    private const val KEY_PROFILE_PHOTO_PATH = "profile_photo_path"
  }
}
