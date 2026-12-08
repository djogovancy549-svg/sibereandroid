package com.example.ui.viewmodel

import android.app.Application
import android.content.ContentResolver
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.LocalHistoryStore
import com.example.data.model.JenisPeriode
import com.example.data.model.MainTab
import com.example.data.model.MetodePembayaran
import com.example.data.model.PaymentHistoryItem
import com.example.data.model.RetribusiConstants
import com.example.data.model.SelectedImageFile
import com.example.data.model.UploadBuktiRequest
import com.example.data.model.UserProfileSettings
import com.example.data.model.WargaTarif
import com.example.data.repository.RetribusiRepository
import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class TariffCalculation(
  val jumlahBulan: Int,
  val totalBayar: Int,
  val infoPeriodeText: String,
)

data class RetribusiUiState(
  val currentTab: MainTab = MainTab.BERANDA,
  val isLoadingMaster: Boolean = true,
  val masterError: String? = null,
  val dataMaster: Map<String, Map<String, WargaTarif>> = emptyMap(),
  val selectedKelurahan: String? = null,
  val selectedNama: String? = null,
  val tarifPerBulan: Int = 0,
  val kategoriDaya: String = "",
  val jenisPeriode: JenisPeriode = JenisPeriode.SATU_BULAN,
  val selectedBulanTunggal: String? = null,
  val selectedTahunFull: String = "2026",
  val startDateMillis: Long? = null,
  val endDateMillis: Long? = null,
  val jumlahBulan: Int = 0,
  val totalBayar: Int = 0,
  val infoPeriodeText: String = "",
  val metodePembayaran: MetodePembayaran? = null,
  val selectedFile: SelectedImageFile? = null,
  val isUploading: Boolean = false,
  val lastSuccessSummary: String? = null,
  val historyItems: List<PaymentHistoryItem> = emptyList(),
  val savedKelurahan: String? = null,
  val savedNama: String? = null,
  val userProfile: UserProfileSettings = UserProfileSettings(),
  val hasUnreadNotification: Boolean = true,
) {
  val listKelurahan: List<String>
    get() = dataMaster.keys.toList()

  val listNama: List<String>
    get() = selectedKelurahan?.let { dataMaster[it]?.keys?.toList() }.orEmpty()
}

sealed interface RetribusiUiEvent {
  data class ShowMessage(val message: String, val isError: Boolean = false) : RetribusiUiEvent
  data class ShowSuccess(val summary: String) : RetribusiUiEvent
}

class RetribusiViewModel(application: Application) : AndroidViewModel(application) {

  private val repository = RetribusiRepository()
  private val historyStore = LocalHistoryStore(application.applicationContext)

  private val _uiState =
    MutableStateFlow(
      RetribusiUiState(
        historyItems = historyStore.loadHistory(),
        savedKelurahan = historyStore.getLastProfile().first,
        savedNama = historyStore.getLastProfile().second,
        userProfile = historyStore.loadProfileSettings(),
      )
    )
  val uiState: StateFlow<RetribusiUiState> = _uiState.asStateFlow()

  private val _events = MutableSharedFlow<RetribusiUiEvent>()
  val events: SharedFlow<RetribusiUiEvent> = _events.asSharedFlow()

  init {
    fetchDataWarga()
  }

  fun onTabSelected(tab: MainTab) {
    _uiState.update { it.copy(currentTab = tab) }
  }

  fun onNotificationOpened() {
    _uiState.update { it.copy(hasUnreadNotification = false) }
  }

  fun saveProfileSettings(
    displayName: String,
    kelurahan: String,
    alamatOrPhone: String,
  ) {
    val updatedProfile =
      _uiState.value.userProfile.copy(
        displayName = displayName.trim(),
        kelurahan = kelurahan.trim(),
        alamatOrPhone = alamatOrPhone.trim(),
      )
    historyStore.saveProfileSettings(updatedProfile)
    _uiState.update { it.copy(userProfile = updatedProfile) }
    viewModelScope.launch {
      _events.emit(RetribusiUiEvent.ShowMessage("Profil warga berhasil disimpan."))
    }
  }

  fun onProfilePhotoPicked(contentResolver: ContentResolver, uri: Uri) {
    viewModelScope.launch {
      val result =
        withContext(Dispatchers.IO) {
          historyStore.saveProfilePhoto(contentResolver, uri)
        }
      result
        .onSuccess { savedPath ->
          _uiState.update {
            it.copy(userProfile = it.userProfile.copy(photoPath = savedPath))
          }
          _events.emit(RetribusiUiEvent.ShowMessage("Foto profil berhasil diperbarui."))
        }
        .onFailure {
          _events.emit(
            RetribusiUiEvent.ShowMessage("Gagal memuat foto dari HP.", isError = true)
          )
        }
    }
  }

  fun clearProfilePhoto() {
    historyStore.clearProfilePhoto()
    _uiState.update {
      it.copy(userProfile = it.userProfile.copy(photoPath = ""))
    }
    viewModelScope.launch {
      _events.emit(RetribusiUiEvent.ShowMessage("Foto profil dihapus."))
    }
  }

  fun clearHistory() {
    historyStore.clearHistory()
    _uiState.update { it.copy(historyItems = emptyList()) }
    viewModelScope.launch {
      _events.emit(RetribusiUiEvent.ShowMessage("Riwayat lokal berhasil dibersihkan."))
    }
  }

  fun applySavedProfileToForm() {
    val state = _uiState.value
    val kel = state.savedKelurahan ?: return
    val nama = state.savedNama ?: return
    val dataWarga = state.dataMaster[kel]?.get(nama)
    if (dataWarga != null) {
      val updated =
        state.copy(
          currentTab = MainTab.BERANDA,
          selectedKelurahan = kel,
          selectedNama = nama,
          tarifPerBulan = dataWarga.tarif,
          kategoriDaya = dataWarga.formattedKategoriDaya,
        )
      _uiState.value = applyTariffCalculation(updated)
    } else {
      _uiState.update { it.copy(currentTab = MainTab.BERANDA) }
    }
  }

  fun fetchDataWarga() {
    viewModelScope.launch {
      _uiState.update { it.copy(isLoadingMaster = true, masterError = null) }
      repository
        .getListWarga()
        .onSuccess { master ->
          _uiState.update {
            it.copy(
              isLoadingMaster = false,
              masterError = null,
              dataMaster = master,
            )
          }
        }
        .onFailure { error ->
          _uiState.update {
            it.copy(
              isLoadingMaster = false,
              masterError = error.localizedMessage ?: "Gagal memuat data Warga.",
            )
          }
          _events.emit(RetribusiUiEvent.ShowMessage("Gagal memuat data Warga.", isError = true))
        }
    }
  }

  fun onKelurahanSelected(kelurahan: String) {
    _uiState.update {
      it.copy(
        selectedKelurahan = kelurahan,
        selectedNama = null,
        tarifPerBulan = 0,
        kategoriDaya = "",
        jumlahBulan = 0,
        totalBayar = 0,
        infoPeriodeText = "",
        selectedFile = null,
      )
    }
  }

  fun onNamaSelected(nama: String) {
    val current = _uiState.value
    val kelurahan = current.selectedKelurahan ?: return
    val dataWarga = current.dataMaster[kelurahan]?.get(nama) ?: return
    val updated =
      current.copy(
        selectedNama = nama,
        tarifPerBulan = dataWarga.tarif,
        kategoriDaya = dataWarga.formattedKategoriDaya,
      )
    _uiState.value = applyTariffCalculation(updated)
  }

  fun onJenisPeriodeSelected(jenis: JenisPeriode) {
    val updated = _uiState.value.copy(jenisPeriode = jenis)
    _uiState.value = applyTariffCalculation(updated)
  }

  fun onBulanTunggalSelected(bulan: String) {
    val updated = _uiState.value.copy(selectedBulanTunggal = bulan)
    _uiState.value = applyTariffCalculation(updated)
  }

  fun onTahunFullSelected(tahun: String) {
    val updated = _uiState.value.copy(selectedTahunFull = tahun)
    _uiState.value = applyTariffCalculation(updated)
  }

  fun onStartDateSelected(millis: Long) {
    val updated = _uiState.value.copy(startDateMillis = millis)
    _uiState.value = applyTariffCalculation(updated)
  }

  fun onEndDateSelected(millis: Long) {
    val updated = _uiState.value.copy(endDateMillis = millis)
    _uiState.value = applyTariffCalculation(updated)
  }

  fun onMetodeSelected(metode: MetodePembayaran) {
    _uiState.update { it.copy(metodePembayaran = metode) }
  }

  fun onImagePicked(contentResolver: ContentResolver, uri: Uri) {
    viewModelScope.launch {
      repository
        .prepareImageFile(contentResolver, uri)
        .onSuccess { file ->
          _uiState.update { it.copy(selectedFile = file) }
        }
        .onFailure {
          _events.emit(
            RetribusiUiEvent.ShowMessage("Gagal membaca file gambar yang dipilih.", isError = true)
          )
        }
    }
  }

  fun clearSelectedFile() {
    _uiState.update { it.copy(selectedFile = null) }
  }

  fun notifyUnavailableMethod(message: String) {
    viewModelScope.launch {
      _events.emit(RetribusiUiEvent.ShowMessage(message, isError = true))
    }
  }

  fun notifyMessage(message: String, isError: Boolean = false) {
    viewModelScope.launch {
      _events.emit(RetribusiUiEvent.ShowMessage(message, isError = isError))
    }
  }

  fun dismissSuccessDialog() {
    _uiState.update { it.copy(lastSuccessSummary = null) }
  }

  fun kirimData() {
    val state = _uiState.value
    if (state.isUploading) return

    viewModelScope.launch {
      if (state.selectedKelurahan == null || state.selectedNama == null || state.tarifPerBulan <= 0) {
        _events.emit(
          RetribusiUiEvent.ShowMessage(
            "Pilih Kelurahan dan Nama Lengkap terlebih dahulu!",
            isError = true,
          )
        )
        return@launch
      }

      if (state.totalBayar <= 0) {
        _events.emit(
          RetribusiUiEvent.ShowMessage("Silakan lengkapi periode pembayaran!", isError = true)
        )
        return@launch
      }

      val metode = state.metodePembayaran
      if (metode == null) {
        _events.emit(
          RetribusiUiEvent.ShowMessage("Silakan pilih metode pembayaran!", isError = true)
        )
        return@launch
      }

      if (metode == MetodePembayaran.TRANSFER && state.selectedFile == null) {
        _events.emit(
          RetribusiUiEvent.ShowMessage("Silakan pilih file bukti transfer!", isError = true)
        )
        return@launch
      }

      val kelurahan = state.selectedKelurahan
      val nama = state.selectedNama

      _uiState.update { it.copy(isUploading = true) }

      val base64Image: String
      val fileName: String
      val mimeType: String

      if (metode == MetodePembayaran.TRANSFER && state.selectedFile != null) {
        base64Image = state.selectedFile.base64Content
        fileName = state.selectedFile.fileName
        mimeType = state.selectedFile.mimeType
      } else {
        base64Image = RetribusiConstants.LOKET_EMPTY_GIF_BASE64
        fileName = RetribusiConstants.LOKET_EMPTY_GIF_NAME
        mimeType = RetribusiConstants.LOKET_EMPTY_GIF_MIME
      }

      val request =
        UploadBuktiRequest(
          kelurahan = kelurahan,
          namaPelanggan = nama,
          infoPeriode = state.infoPeriodeText,
          nominal = state.totalBayar,
          fileBase64 = base64Image,
          fileName = fileName,
          mimeType = mimeType,
        )

      repository
        .uploadBukti(request)
        .onSuccess { result ->
          if (result.success) {
            val now = System.currentTimeMillis()
            val updatedHistory =
              historyStore.addHistoryItem(
                PaymentHistoryItem(
                  id = now,
                  kelurahan = kelurahan,
                  namaPelanggan = nama,
                  infoPeriode = state.infoPeriodeText,
                  nominal = state.totalBayar,
                  metodeLabel = metode.label,
                  timestampMillis = now,
                )
              )
            val summary =
              "$nama ($kelurahan) • ${state.infoPeriodeText} • ${formatRupiah(state.totalBayar)}"
            _uiState.update {
              it.copy(
                isUploading = false,
                selectedKelurahan = null,
                selectedNama = null,
                tarifPerBulan = 0,
                kategoriDaya = "",
                jumlahBulan = 0,
                totalBayar = 0,
                infoPeriodeText = "",
                metodePembayaran = null,
                selectedFile = null,
                selectedBulanTunggal = null,
                startDateMillis = null,
                endDateMillis = null,
                lastSuccessSummary = summary,
                historyItems = updatedHistory,
                savedKelurahan = kelurahan,
                savedNama = nama,
              )
            }
            _events.emit(RetribusiUiEvent.ShowSuccess(summary))
          } else {
            _uiState.update { it.copy(isUploading = false) }
            val errMsg = result.message.ifBlank { "Terjadi kesalahan pada server." }
            _events.emit(RetribusiUiEvent.ShowMessage("Gagal: $errMsg", isError = true))
          }
        }
        .onFailure {
          _uiState.update { it.copy(isUploading = false) }
          _events.emit(
            RetribusiUiEvent.ShowMessage("Gagal upload! Cek koneksi Anda.", isError = true)
          )
        }
    }
  }

  companion object {
    private val indoLocale = Locale.forLanguageTag("id-ID")

    fun formatRupiah(amount: Int): String {
      val formatter = NumberFormat.getIntegerInstance(indoLocale)
      return "Rp ${formatter.format(amount)}"
    }

    fun formatDateMillis(millis: Long): String {
      val cal = Calendar.getInstance().apply { timeInMillis = millis }
      val day = cal.get(Calendar.DAY_OF_MONTH)
      val month = cal.get(Calendar.MONTH) + 1
      val year = cal.get(Calendar.YEAR)
      return "$day/$month/$year"
    }

    fun calculateTariff(
      tarifPerBulan: Int,
      jenisPeriode: JenisPeriode,
      selectedBulanTunggal: String?,
      selectedTahunFull: String,
      startDateMillis: Long?,
      endDateMillis: Long?,
    ): TariffCalculation {
      if (tarifPerBulan <= 0) {
        return TariffCalculation(jumlahBulan = 0, totalBayar = 0, infoPeriodeText = "")
      }

      var calcBulan = 0
      var calcInfo = ""

      when (jenisPeriode) {
        JenisPeriode.SATU_BULAN -> {
          if (!selectedBulanTunggal.isNullOrBlank()) {
            calcBulan = 1
            calcInfo = "Bulan $selectedBulanTunggal"
          }
        }
        JenisPeriode.SATU_TAHUN -> {
          calcBulan = 12
          calcInfo = "Tahun Penuh $selectedTahunFull"
        }
        JenisPeriode.RENTANG -> {
          if (startDateMillis != null && endDateMillis != null && endDateMillis >= startDateMillis) {
            val startCal = Calendar.getInstance().apply { timeInMillis = startDateMillis }
            val endCal = Calendar.getInstance().apply { timeInMillis = endDateMillis }
            val monthsDiff =
              ((endCal.get(Calendar.YEAR) - startCal.get(Calendar.YEAR)) * 12) +
                (endCal.get(Calendar.MONTH) - startCal.get(Calendar.MONTH)) +
                1
            if (monthsDiff > 0) {
              calcBulan = monthsDiff
              calcInfo = "${formatDateMillis(startDateMillis)} s/d ${formatDateMillis(endDateMillis)}"
            }
          }
        }
      }

      return TariffCalculation(
        jumlahBulan = calcBulan,
        totalBayar = tarifPerBulan * calcBulan,
        infoPeriodeText = calcInfo,
      )
    }

    private fun applyTariffCalculation(state: RetribusiUiState): RetribusiUiState {
      val calc =
        calculateTariff(
          tarifPerBulan = state.tarifPerBulan,
          jenisPeriode = state.jenisPeriode,
          selectedBulanTunggal = state.selectedBulanTunggal,
          selectedTahunFull = state.selectedTahunFull,
          startDateMillis = state.startDateMillis,
          endDateMillis = state.endDateMillis,
        )
      return state.copy(
        jumlahBulan = calc.jumlahBulan,
        totalBayar = calc.totalBayar,
        infoPeriodeText = calc.infoPeriodeText,
      )
    }
  }
}
