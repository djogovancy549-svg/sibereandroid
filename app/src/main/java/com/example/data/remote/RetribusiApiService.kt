package com.example.data.remote

import com.example.data.model.RetribusiConstants
import com.example.data.model.UploadBuktiRequest
import com.example.data.model.UploadResult
import com.example.data.model.WargaTarif
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class RetribusiApiService(
  private val client: OkHttpClient =
    OkHttpClient.Builder()
      .connectTimeout(30, TimeUnit.SECONDS)
      .readTimeout(45, TimeUnit.SECONDS)
      .writeTimeout(45, TimeUnit.SECONDS)
      .followRedirects(true)
      .followSslRedirects(true)
      .build(),
) {

  suspend fun fetchListWarga(): Result<Map<String, Map<String, WargaTarif>>> =
    withContext(Dispatchers.IO) {
      try {
        val request =
          Request.Builder()
            .url("${RetribusiConstants.BASE_URL}?action=getListWarga")
            .get()
            .build()

        client.newCall(request).execute().use { response ->
          val bodyString = response.body?.string().orEmpty()
          if (!response.isSuccessful) {
            return@withContext Result.failure(
              IOException("Server error ${response.code}: ${response.message}")
            )
          }
          val parsed = parseWargaResponse(bodyString)
          Result.success(parsed)
        }
      } catch (e: Exception) {
        Result.failure(e)
      }
    }

  suspend fun uploadBukti(payload: UploadBuktiRequest): Result<UploadResult> =
    withContext(Dispatchers.IO) {
      try {
        val jsonPayload =
          JSONObject().apply {
            put("action", "uploadBukti")
            put("kelurahan", payload.kelurahan)
            put("namaPelanggan", payload.namaPelanggan)
            put("infoPeriode", payload.infoPeriode)
            put("nominal", payload.nominal)
            put("fileBase64", payload.fileBase64)
            put("fileName", payload.fileName)
            put("mimeType", payload.mimeType)
          }

        val mediaType = "text/plain; charset=utf-8".toMediaType()
        val body = jsonPayload.toString().toRequestBody(mediaType)

        val request =
          Request.Builder()
            .url(RetribusiConstants.BASE_URL)
            .post(body)
            .build()

        client.newCall(request).execute().use { response ->
          val bodyString = response.body?.string().orEmpty()
          if (!response.isSuccessful) {
            return@withContext Result.failure(
              IOException("Upload gagal (${response.code}): ${response.message}")
            )
          }
          val json = JSONObject(bodyString)
          val status = json.optString("status", "")
          val message = json.optString("message", "")
          Result.success(
            UploadResult(
              success = status == "success",
              message = message,
            )
          )
        }
      } catch (e: Exception) {
        Result.failure(e)
      }
    }

  companion object {
    fun parseWargaResponse(rawJson: String): Map<String, Map<String, WargaTarif>> {
      val root = JSONObject(rawJson)
      if (root.optString("status") != "success") {
        val msg = root.optString("message", "Gagal memuat data Warga.")
        throw IllegalStateException(msg)
      }
      val dataObj = root.optJSONObject("data") ?: return emptyMap()
      val kelurahanMap = linkedMapOf<String, Map<String, WargaTarif>>()

      val kelKeys = dataObj.keys()
      while (kelKeys.hasNext()) {
        val kelurahan = kelKeys.next()
        val wargaObj = dataObj.optJSONObject(kelurahan) ?: continue
        val residentMap = linkedMapOf<String, WargaTarif>()
        val namaKeys = wargaObj.keys()
        while (namaKeys.hasNext()) {
          val nama = namaKeys.next()
          val detail = wargaObj.optJSONObject(nama) ?: continue
          val tarif = detail.optInt("tarif", 0)
          val kategori = detail.optString("kategori", "")
          val dayaRaw = detail.opt("daya")
          val daya =
            when {
              dayaRaw == null || dayaRaw == JSONObject.NULL -> ""
              else -> dayaRaw.toString()
            }
          residentMap[nama] =
            WargaTarif(
              tarif = tarif,
              kategori = kategori,
              daya = daya,
            )
        }
        kelurahanMap[kelurahan] = residentMap
      }
      return kelurahanMap
    }
  }
}
