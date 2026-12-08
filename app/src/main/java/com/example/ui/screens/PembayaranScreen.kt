package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Recycling
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.JenisPeriode
import com.example.data.model.MainTab
import com.example.data.model.MetodePembayaran
import com.example.data.model.RetribusiConstants
import com.example.ui.components.BottomPromoBannerCarousel
import com.example.ui.components.DateRangePickerRow
import com.example.ui.components.KantorPuprInfoCard
import com.example.ui.components.LockedNominalSection
import com.example.ui.components.MetodePembayaranGrid
import com.example.ui.components.NumberedStepHeader
import com.example.ui.components.QuickActionCardsRow
import com.example.ui.components.RincianTagihanCard
import com.example.ui.components.SearchableSelectorField
import com.example.ui.components.TopHeroBannerCarousel
import com.example.ui.components.TransferBankInfoCard
import com.example.ui.components.UploadBuktiSection
import com.example.ui.components.UploadSuccessDialog
import com.example.ui.components.ValuePropositionStrip
import com.example.ui.theme.AlertRed
import com.example.ui.theme.AlertRedBg
import com.example.ui.theme.AmberIcon
import com.example.ui.theme.CobaltPrimary
import com.example.ui.theme.EmeraldBannerMid
import com.example.ui.theme.SoftBlueSurface
import com.example.ui.theme.SoftGreenSurface
import com.example.ui.theme.SuccessGreen
import com.example.ui.viewmodel.RetribusiUiEvent
import com.example.ui.viewmodel.RetribusiViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun PembayaranScreen(
  viewModel: RetribusiViewModel,
  onBackToWelcome: () -> Unit,
  onOpenMenu: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  var showNotificationSheet by remember { mutableStateOf(false) }

  BackHandler {
    if (uiState.currentTab != MainTab.BERANDA) {
      viewModel.onTabSelected(MainTab.BERANDA)
    } else {
      onBackToWelcome()
    }
  }

  val photoPickerLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.PickVisualMedia(),
      onResult = { uri ->
        if (uri != null) {
          viewModel.onImagePicked(context.contentResolver, uri)
        }
      },
    )

  val profilePhotoPickerLauncher =
    rememberLauncherForActivityResult(
      contract = ActivityResultContracts.PickVisualMedia(),
      onResult = { uri ->
        if (uri != null) {
          viewModel.onProfilePhotoPicked(context.contentResolver, uri)
        }
      },
    )

  LaunchedEffect(viewModel) {
    viewModel.events.collectLatest { event ->
      when (event) {
        is RetribusiUiEvent.ShowMessage -> {
          snackbarHostState.showSnackbar(
            message = event.message,
            actionLabel = if (event.isError) "OK" else null,
            duration = SnackbarDuration.Short,
          )
        }
        is RetribusiUiEvent.ShowSuccess -> {
          snackbarHostState.showSnackbar(
            message = context.getString(R.string.msg_upload_success),
            duration = SnackbarDuration.Short,
          )
        }
      }
    }
  }

  val openExternalUrl: (String) -> Unit = { url ->
    try {
      val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
      context.startActivity(intent)
    } catch (_: Exception) {
      viewModel.notifyMessage(context.getString(R.string.msg_open_link_failed), isError = true)
    }
  }

  val copyBankAccount: () -> Unit = {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    val clip = ClipData.newPlainText("Rekening Bank NTT", RetribusiConstants.BANK_NTT_REK_RAW)
    clipboard?.setPrimaryClip(clip)
    viewModel.notifyMessage(context.getString(R.string.msg_copy_success), isError = false)
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    snackbarHost = {
      SnackbarHost(hostState = snackbarHostState) { data ->
        val isErrorLike = data.visuals.actionLabel == "OK"
        Snackbar(
          snackbarData = data,
          containerColor = if (isErrorLike) AlertRedBg else SuccessGreen,
          contentColor = if (isErrorLike) AlertRed else Color.White,
          actionColor = if (isErrorLike) AlertRed else Color.White,
        )
      }
    },
  ) { innerPadding ->
    Column(
      modifier =
        Modifier.fillMaxSize()
          .padding(innerPadding)
          .statusBarsPadding()
          .navigationBarsPadding(),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Unified Top App Bar with Menu Garis Tiga (replaces Bottom NavigationBar)
      Row(
        modifier =
          Modifier.widthIn(max = 560.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 2.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
            modifier =
              Modifier.minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onOpenMenu)
                .testTag("dashboard_menu_drawer_button"),
          ) {
            Box(
              modifier = Modifier.size(44.dp),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.Menu,
                contentDescription = "Buka Menu Garis Tiga",
                tint = CobaltPrimary,
                modifier = Modifier.size(24.dp),
              )
            }
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier =
              Modifier.clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onBackToWelcome)
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .testTag("header_back_to_welcome"),
          ) {
            Surface(
              shape = CircleShape,
              color = Color.White,
              shadowElevation = 2.dp,
              modifier = Modifier.size(40.dp).border(2.dp, EmeraldBannerMid, CircleShape),
            ) {
              Box(
                modifier = Modifier.fillMaxSize().background(SoftGreenSurface),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Rounded.Recycling,
                  contentDescription = stringResource(R.string.header_title),
                  tint = EmeraldBannerMid,
                  modifier = Modifier.size(22.dp),
                )
              }
            }
            Column {
              Text(
                text = stringResource(R.string.header_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
              )
              Text(
                text =
                  if (uiState.currentTab == MainTab.BERANDA)
                    stringResource(R.string.header_subtitle)
                  else uiState.currentTab.label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        Surface(
          shape = CircleShape,
          color = MaterialTheme.colorScheme.surface,
          shadowElevation = 2.dp,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        ) {
          Box {
            IconButton(
              onClick = {
                viewModel.onNotificationOpened()
                showNotificationSheet = true
              },
              modifier = Modifier.minimumInteractiveComponentSize().testTag("notification_button"),
            ) {
              Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = "Pengumuman layanan",
                tint = MaterialTheme.colorScheme.onSurface,
              )
            }
            if (uiState.hasUnreadNotification) {
              Box(
                modifier =
                  Modifier.align(Alignment.TopEnd)
                    .offset(x = (-10).dp, y = 10.dp)
                    .size(8.dp)
                    .background(AlertRed, CircleShape),
              )
            }
          }
        }
      }

      when (uiState.currentTab) {
        MainTab.BERANDA -> {
          BerandaContent(
            uiState = uiState,
            onRetryLoad = { viewModel.fetchDataWarga() },
            onOpenUrl = openExternalUrl,
            onCopyBankAccount = copyBankAccount,
            onKelurahanSelected = { viewModel.onKelurahanSelected(it) },
            onNamaSelected = { viewModel.onNamaSelected(it) },
            onJenisPeriodeSelected = { viewModel.onJenisPeriodeSelected(it) },
            onBulanTunggalSelected = { viewModel.onBulanTunggalSelected(it) },
            onTahunFullSelected = { viewModel.onTahunFullSelected(it) },
            onStartDateSelected = { viewModel.onStartDateSelected(it) },
            onEndDateSelected = { viewModel.onEndDateSelected(it) },
            onMetodeSelected = { viewModel.onMetodeSelected(it) },
            onUnavailableTap = { msg -> viewModel.notifyUnavailableMethod(msg) },
            onPickFile = {
              photoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
              )
            },
            onClearFile = { viewModel.clearSelectedFile() },
            onSubmit = { viewModel.kirimData() },
          )
        }
        MainTab.RIWAYAT -> {
          RiwayatTabContent(
            historyItems = uiState.historyItems,
            onClearHistory = { viewModel.clearHistory() },
            onGoToPay = { viewModel.onTabSelected(MainTab.BERANDA) },
          )
        }
        MainTab.INFORMASI -> {
          InformasiTabContent(
            onCopyAccount = copyBankAccount,
            onOpenUrl = openExternalUrl,
          )
        }
        MainTab.PROFIL -> {
          ProfilTabContent(
            userProfile = uiState.userProfile,
            savedKelurahan = uiState.savedKelurahan,
            savedNama = uiState.savedNama,
            totalHistoryCount = uiState.historyItems.size,
            onSaveProfile = { name, kelurahan, alamatPhone ->
              viewModel.saveProfileSettings(name, kelurahan, alamatPhone)
            },
            onPickProfilePhoto = {
              profilePhotoPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
              )
            },
            onClearProfilePhoto = { viewModel.clearProfilePhoto() },
            onUseSavedProfile = { viewModel.applySavedProfileToForm() },
            onOpenRegister = { openExternalUrl(RetribusiConstants.REGISTER_URL) },
          )
        }
      }
    }
  }

  if (showNotificationSheet) {
    NotificationSheet(onDismiss = { showNotificationSheet = false })
  }

  uiState.lastSuccessSummary?.let { summary ->
    UploadSuccessDialog(
      summary = summary,
      onDismiss = { viewModel.dismissSuccessDialog() },
    )
  }
}

@Composable
private fun BerandaContent(
  uiState: com.example.ui.viewmodel.RetribusiUiState,
  onRetryLoad: () -> Unit,
  onOpenUrl: (String) -> Unit,
  onCopyBankAccount: () -> Unit,
  onKelurahanSelected: (String) -> Unit,
  onNamaSelected: (String) -> Unit,
  onJenisPeriodeSelected: (JenisPeriode) -> Unit,
  onBulanTunggalSelected: (String) -> Unit,
  onTahunFullSelected: (String) -> Unit,
  onStartDateSelected: (Long) -> Unit,
  onEndDateSelected: (Long) -> Unit,
  onMetodeSelected: (MetodePembayaran) -> Unit,
  onUnavailableTap: (String) -> Unit,
  onPickFile: () -> Unit,
  onClearFile: () -> Unit,
  onSubmit: () -> Unit,
) {
  Column(
    modifier =
      Modifier.widthIn(max = 560.dp)
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // 1. Top Hero Carousel Banner
    TopHeroBannerCarousel()

    // 2. Bersih • Sehat • Maju Value Strip
    ValuePropositionStrip()

    // 3. Panduan & Daftar Wajib Quick Actions
    QuickActionCardsRow(
      onGuideClick = { onOpenUrl(RetribusiConstants.GUIDE_URL) },
      onRegisterClick = { onOpenUrl(RetribusiConstants.REGISTER_URL) },
    )

    // 4. Main Form Card
    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(20.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
      shadowElevation = 2.dp,
    ) {
      Column(modifier = Modifier.padding(18.dp)) {
        when {
          uiState.isLoadingMaster && uiState.dataMaster.isEmpty() -> {
            Column(
              modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              CircularProgressIndicator(color = EmeraldBannerMid)
              Spacer(modifier = Modifier.height(14.dp))
              Text(
                text = stringResource(R.string.msg_loading_warga),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
          uiState.masterError != null && uiState.dataMaster.isEmpty() -> {
            Column(
              modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              Icon(
                imageVector = Icons.Rounded.ErrorOutline,
                contentDescription = null,
                tint = AlertRed,
                modifier = Modifier.size(44.dp),
              )
              Spacer(modifier = Modifier.height(10.dp))
              Text(
                text = stringResource(R.string.msg_error_warga),
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = uiState.masterError ?: "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
              )
              Spacer(modifier = Modifier.height(16.dp))
              Button(
                onClick = onRetryLoad,
                colors = ButtonDefaults.buttonColors(containerColor = CobaltPrimary),
                modifier = Modifier.testTag("retry_load_button"),
              ) {
                Text(stringResource(R.string.btn_retry))
              }
            }
          }
          else -> {
            // Step 1: Kelurahan / Desa
            NumberedStepHeader(
              stepNumber = 1,
              title = stringResource(R.string.label_kelurahan),
              subtitle = stringResource(R.string.subtitle_kelurahan),
              trailingIcon = Icons.Rounded.LocationOn,
              stepColor = EmeraldBannerMid,
            )
            SearchableSelectorField(
              value = uiState.selectedKelurahan,
              placeholder = stringResource(R.string.hint_kelurahan),
              leadingIcon = Icons.Outlined.Home,
              options = uiState.listKelurahan,
              enabled = uiState.listKelurahan.isNotEmpty(),
              sheetTitle = "Pilih Kelurahan / Desa",
              searchHint = "Cari kelurahan / desa...",
              onSelected = onKelurahanSelected,
              modifier = Modifier.testTag("kelurahan_selector"),
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Step 2: Nama Lengkap
            NumberedStepHeader(
              stepNumber = 2,
              title = stringResource(R.string.label_nama),
              subtitle = stringResource(R.string.subtitle_nama),
              trailingIcon = Icons.Rounded.Badge,
              stepColor = CobaltPrimary,
            )
            SearchableSelectorField(
              value = uiState.selectedNama,
              placeholder =
                if (uiState.selectedKelurahan == null) stringResource(R.string.hint_nama_no_kel)
                else stringResource(R.string.hint_nama),
              leadingIcon = Icons.Outlined.Person,
              options = uiState.listNama,
              enabled = uiState.selectedKelurahan != null,
              sheetTitle = "Pilih Nama Wajib Retribusi",
              searchHint = "Cari nama lengkap...",
              onSelected = onNamaSelected,
              modifier = Modifier.testTag("nama_selector"),
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Step 3: Metode Pembayaran (Visible immediately as in screenshot)
            NumberedStepHeader(
              stepNumber = 3,
              title = stringResource(R.string.label_metode),
              subtitle = stringResource(R.string.subtitle_metode),
              trailingIcon = Icons.Rounded.AccountBalanceWallet,
              stepColor = Color(0xFF7C3AED),
            )
            MetodePembayaranGrid(
              selectedMetode = uiState.metodePembayaran,
              onSelectMetode = onMetodeSelected,
              onUnavailableTap = onUnavailableTap,
            )

            // Prompt if a payment method is selected before picking resident
            AnimatedVisibility(
              visible = uiState.metodePembayaran != null && uiState.tarifPerBulan <= 0,
              enter = fadeIn() + expandVertically(),
              exit = fadeOut() + shrinkVertically(),
            ) {
              Surface(
                modifier = Modifier.fillMaxWidth().padding(top = 14.dp),
                shape = RoundedCornerShape(12.dp),
                color = SoftBlueSurface,
                border = BorderStroke(1.dp, CobaltPrimary.copy(alpha = 0.25f)),
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Icon(
                    imageVector = Icons.Rounded.Info,
                    contentDescription = null,
                    tint = CobaltPrimary,
                    modifier = Modifier.size(20.dp),
                  )
                  Text(
                    text = stringResource(R.string.msg_select_customer_first),
                    style = MaterialTheme.typography.bodySmall,
                    color = CobaltPrimary,
                    fontWeight = FontWeight.Medium,
                  )
                }
              }
            }

            // Step 4: Periode & Rincian Tagihan (Revealed once resident is selected)
            AnimatedVisibility(
              visible = uiState.tarifPerBulan > 0,
              enter = fadeIn() + expandVertically(),
              exit = fadeOut() + shrinkVertically(),
            ) {
              Column {
                Spacer(modifier = Modifier.height(20.dp))
                NumberedStepHeader(
                  stepNumber = 4,
                  title = stringResource(R.string.label_periode),
                  subtitle = stringResource(R.string.subtitle_periode),
                  trailingIcon = Icons.Rounded.DateRange,
                  stepColor = AmberIcon,
                )
                SearchableSelectorField(
                  value = uiState.jenisPeriode.label,
                  placeholder = uiState.jenisPeriode.label,
                  leadingIcon = Icons.Rounded.DateRange,
                  options = JenisPeriode.entries.map { it.label },
                  enabled = true,
                  sheetTitle = "Pilih Jenis Periode",
                  searchHint = "Cari jenis periode...",
                  onSelected = { label ->
                    JenisPeriode.entries
                      .firstOrNull { it.label == label }
                      ?.let(onJenisPeriodeSelected)
                  },
                  modifier = Modifier.testTag("jenis_periode_selector"),
                )

                Spacer(modifier = Modifier.height(10.dp))

                when (uiState.jenisPeriode) {
                  JenisPeriode.SATU_BULAN -> {
                    SearchableSelectorField(
                      value = uiState.selectedBulanTunggal,
                      placeholder = stringResource(R.string.hint_bulan),
                      leadingIcon = Icons.Rounded.CalendarMonth,
                      options = RetribusiConstants.LIST_BULAN,
                      enabled = true,
                      sheetTitle = "Pilih Bulan",
                      searchHint = "Cari nama bulan...",
                      onSelected = onBulanTunggalSelected,
                      modifier = Modifier.testTag("bulan_tunggal_selector"),
                    )
                  }
                  JenisPeriode.SATU_TAHUN -> {
                    SearchableSelectorField(
                      value = "Tahun ${uiState.selectedTahunFull}",
                      placeholder = "Pilih Tahun",
                      leadingIcon = Icons.Rounded.CalendarMonth,
                      options = RetribusiConstants.LIST_TAHUN.map { "Tahun $it" },
                      enabled = true,
                      sheetTitle = "Pilih Tahun Penuh",
                      searchHint = "Cari tahun...",
                      onSelected = { label ->
                        onTahunFullSelected(label.removePrefix("Tahun ").trim())
                      },
                      modifier = Modifier.testTag("tahun_full_selector"),
                    )
                  }
                  JenisPeriode.RENTANG -> {
                    DateRangePickerRow(
                      startDateMillis = uiState.startDateMillis,
                      endDateMillis = uiState.endDateMillis,
                      onStartDateSelected = onStartDateSelected,
                      onEndDateSelected = onEndDateSelected,
                    )
                  }
                }

                Spacer(modifier = Modifier.height(16.dp))

                RincianTagihanCard(
                  kategoriDaya = uiState.kategoriDaya,
                  tarifPerBulan = uiState.tarifPerBulan,
                  jumlahBulan = uiState.jumlahBulan,
                  totalBayar = uiState.totalBayar,
                )
              }
            }

            // Payment Method Specific Panels (Kantor PUPR / Transfer Bank)
            AnimatedVisibility(
              visible = uiState.metodePembayaran == MetodePembayaran.KANTOR,
              enter = fadeIn() + expandVertically(),
              exit = fadeOut() + shrinkVertically(),
            ) {
              Column {
                Spacer(modifier = Modifier.height(16.dp))
                KantorPuprInfoCard()
              }
            }

            AnimatedVisibility(
              visible = uiState.metodePembayaran == MetodePembayaran.TRANSFER,
              enter = fadeIn() + expandVertically(),
              exit = fadeOut() + shrinkVertically(),
            ) {
              Column {
                Spacer(modifier = Modifier.height(16.dp))
                TransferBankInfoCard(
                  onCopyAccount = onCopyBankAccount,
                  onOpenBankUrl = onOpenUrl,
                )
                if (uiState.tarifPerBulan > 0) {
                  Spacer(modifier = Modifier.height(20.dp))
                  LockedNominalSection(totalBayar = uiState.totalBayar)
                  Spacer(modifier = Modifier.height(20.dp))
                  UploadBuktiSection(
                    selectedFile = uiState.selectedFile,
                    onPickFile = onPickFile,
                    onClearFile = onClearFile,
                  )
                }
              }
            }

            // Primary Submit Button
            AnimatedVisibility(
              visible = uiState.metodePembayaran != null && uiState.tarifPerBulan > 0,
              enter = fadeIn() + expandVertically(),
              exit = fadeOut() + shrinkVertically(),
            ) {
              Column {
                Spacer(modifier = Modifier.height(22.dp))
                Button(
                  onClick = onSubmit,
                  enabled = !uiState.isUploading,
                  shape = RoundedCornerShape(12.dp),
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = CobaltPrimary,
                      contentColor = Color.White,
                    ),
                  modifier =
                    Modifier.fillMaxWidth()
                      .height(52.dp)
                      .testTag("submit_button"),
                ) {
                  if (uiState.isUploading) {
                    CircularProgressIndicator(
                      color = Color.White,
                      strokeWidth = 2.5.dp,
                      modifier = Modifier.size(22.dp),
                    )
                  } else {
                    Icon(
                      imageVector = Icons.AutoMirrored.Rounded.Send,
                      contentDescription = null,
                      modifier = Modifier.size(19.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                      text =
                        if (uiState.metodePembayaran == MetodePembayaran.TRANSFER)
                          stringResource(R.string.btn_kirim_bukti)
                        else stringResource(R.string.btn_kirim_tanpa_bukti),
                      style = MaterialTheme.typography.titleMedium,
                      fontWeight = FontWeight.Bold,
                    )
                  }
                }
              }
            }
          }
        }
      }
    }

    // 5. Bottom Promo Carousel ("Jadwal Angkut Tepat Waktu") matching second screenshot
    BottomPromoBannerCarousel()

    Spacer(modifier = Modifier.height(12.dp))
  }
}
