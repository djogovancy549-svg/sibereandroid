package com.example.data.model

data class WargaTarif(
  val tarif: Int,
  val kategori: String,
  val daya: String,
) {
  val formattedKategoriDaya: String
    get() {
      val dayaText = daya.ifBlank { "Non-Listrik" }
      return if (kategori.isBlank()) dayaText else "$kategori | $dayaText"
    }
}

enum class JenisPeriode(val id: String, val label: String) {
  SATU_BULAN("1bulan", "Satu Bulan Tertentu"),
  RENTANG("rentang", "Rentang Tanggal (Berapa Bulan)"),
  SATU_TAHUN("1tahun", "Satu Tahun Penuh (12 Bulan)"),
}

enum class MetodePembayaran(val id: String, val label: String) {
  TRANSFER("transfer", "Transfer Bank"),
  KANTOR("kantor", "Kantor PUPR"),
}

enum class MainTab(val label: String) {
  BERANDA("Beranda"),
  RIWAYAT("Riwayat"),
  INFORMASI("Informasi"),
  PROFIL("Profil"),
}

data class UserProfileSettings(
  val displayName: String = "",
  val kelurahan: String = "",
  val alamatOrPhone: String = "",
  val photoPath: String = "",
)

data class PaymentHistoryItem(
  val id: Long,
  val kelurahan: String,
  val namaPelanggan: String,
  val infoPeriode: String,
  val nominal: Int,
  val metodeLabel: String,
  val timestampMillis: Long,
)

data class UploadBuktiRequest(
  val kelurahan: String,
  val namaPelanggan: String,
  val infoPeriode: String,
  val nominal: Int,
  val fileBase64: String,
  val fileName: String,
  val mimeType: String,
)

data class UploadResult(
  val success: Boolean,
  val message: String,
)

data class SelectedImageFile(
  val uriString: String,
  val fileName: String,
  val mimeType: String,
  val base64Content: String,
)

object RetribusiConstants {
  const val BASE_URL =
    "https://script.google.com/macros/s/AKfycbyJUKESFpH8wYr7VLWpn8k8127XWMvN5K0JZB_Ca1HlErEYoBXFv7tHY2-UEeyKh2Q/exec"
  const val GUIDE_URL =
    "https://script.google.com/macros/s/AKfycbwUiInOY0xz6SW1CQG15UO0M9UYc43jEdpHHoee_V25LlopCkM8YLdBkdkcInIq49I/exec"
  const val REGISTER_URL =
    "https://docs.google.com/forms/d/e/1FAIpQLSe1cZJ3c3SPhIJdxQV_6BsbGhaXqHiJ1o01zS3W5jIQAg22BQ/viewform?usp=header"

  const val BANK_NTT_REK_DISPLAY = "0400 1040 0001 50"
  const val BANK_NTT_REK_RAW = "04001040000150"
  const val BANK_NTT_URL = "https://ibank.bpdntt.co.id/"
  const val BRIMO_URL = "https://ib.bri.co.id/ib-bri/"
  const val BNI_URL = "https://ibank.bni.co.id/"

  const val LOKET_EMPTY_GIF_BASE64 =
    "R0lGODlhAQABAIAAAP///wAAACH5BAEAAAAALAAAAAABAAEAAAICRAEAOw=="
  const val LOKET_EMPTY_GIF_NAME = "Bayar_Langsung_Loket.gif"
  const val LOKET_EMPTY_GIF_MIME = "image/gif"

  val LIST_BULAN =
    listOf(
      "Januari",
      "Februari",
      "Maret",
      "April",
      "Mei",
      "Juni",
      "Juli",
      "Agustus",
      "September",
      "Oktober",
      "November",
      "Desember",
    )

  val LIST_TAHUN = listOf("2024", "2025", "2026", "2027")
}
