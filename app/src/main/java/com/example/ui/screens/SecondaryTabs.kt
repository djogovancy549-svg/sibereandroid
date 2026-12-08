package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.AppRegistration
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.ManageAccounts
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Recycling
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.model.PaymentHistoryItem
import com.example.data.model.RetribusiConstants
import com.example.data.model.UserProfileSettings
import com.example.ui.components.QuickActionCardsRow
import com.example.ui.components.TransferBankInfoCard
import com.example.ui.theme.AlertRed
import com.example.ui.theme.AmberIcon
import com.example.ui.theme.CobaltPrimary
import com.example.ui.theme.EmeraldBannerMid
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.RoseQrisIcon
import com.example.ui.theme.SoftBlueSurface
import com.example.ui.theme.SoftGreenSurface
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.viewmodel.RetribusiViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun RiwayatTabContent(
  historyItems: List<PaymentHistoryItem>,
  onClearHistory: () -> Unit,
  onGoToPay: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val totalNominal = remember(historyItems) { historyItems.sumOf { it.nominal } }

  Column(
    modifier = modifier.widthIn(max = 560.dp).fillMaxSize().padding(horizontal = 16.dp),
  ) {
    Spacer(modifier = Modifier.height(6.dp))
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.weight(1f),
      ) {
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = Color(0xFFEDE9FE),
          modifier = Modifier.size(46.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Rounded.History,
              contentDescription = null,
              tint = Color(0xFF7C3AED),
              modifier = Modifier.size(26.dp),
            )
          }
        }
        Column {
          Text(
            text = "Riwayat Pengiriman",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "Catatan pengiriman bukti & transaksi Anda",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
      if (historyItems.isNotEmpty()) {
        TextButton(onClick = onClearHistory) {
          Icon(
            imageVector = Icons.Rounded.DeleteSweep,
            contentDescription = null,
            tint = AlertRed,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text("Hapus", color = AlertRed)
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    if (historyItems.isEmpty()) {
      Box(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        contentAlignment = Alignment.Center,
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Box(contentAlignment = Alignment.BottomEnd) {
            Surface(
              shape = CircleShape,
              color = Color(0xFFEDE9FE),
              modifier = Modifier.size(82.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Rounded.History,
                  contentDescription = null,
                  tint = Color(0xFF7C3AED),
                  modifier = Modifier.size(38.dp),
                )
              }
            }
            Surface(
              shape = CircleShape,
              color = EmeraldBannerMid,
              border = BorderStroke(2.dp, Color.White),
              modifier = Modifier.size(30.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Rounded.ReceiptLong,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(15.dp),
                )
              }
            }
          }
          Spacer(modifier = Modifier.height(16.dp))
          Text(
            text = "Belum Ada Riwayat",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text =
              "Riwayat pembayaran retribusi yang Anda kirimkan melalui SIBERES-PAY akan muncul di sini.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
          Spacer(modifier = Modifier.height(20.dp))
          Button(
            onClick = onGoToPay,
            colors = ButtonDefaults.buttonColors(containerColor = CobaltPrimary),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.height(48.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Payments,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Buat Pembayaran", fontWeight = FontWeight.Bold)
          }
        }
      }
    } else {
      // Colorful summary pills row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        HistoryStatCard(
          icon = Icons.Rounded.ReceiptLong,
          label = "Total Transaksi",
          value = "${historyItems.size} kali",
          accentColor = Color(0xFF7C3AED),
          bgColor = Color(0xFFEDE9FE),
          modifier = Modifier.weight(1f),
        )
        HistoryStatCard(
          icon = Icons.Rounded.AccountBalanceWallet,
          label = "Total Nominal",
          value = RetribusiViewModel.formatRupiah(totalNominal),
          accentColor = EmeraldBannerMid,
          bgColor = SoftGreenSurface,
          modifier = Modifier.weight(1f),
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      val dateFormatter = SimpleDateFormat("dd MMM yyyy • HH:mm", Locale.forLanguageTag("id-ID"))
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        items(historyItems, key = { it.id }) { item ->
          val isTransfer = item.metodeLabel.contains("Transfer", ignoreCase = true)
          val methodIcon =
            if (isTransfer) Icons.Rounded.AccountBalance else Icons.Rounded.Apartment
          val methodTint = if (isTransfer) CobaltPrimary else EmeraldBannerMid
          val methodBg = if (isTransfer) SoftBlueSurface else SoftGreenSurface

          Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = methodBg,
                  modifier = Modifier.size(38.dp),
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(
                      imageVector = methodIcon,
                      contentDescription = null,
                      tint = methodTint,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
                Text(
                  text = item.namaPelanggan,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.weight(1f),
                )
                Surface(
                  shape = RoundedCornerShape(8.dp),
                  color = SuccessGreenBg,
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Rounded.CheckCircle,
                      contentDescription = null,
                      tint = SuccessGreen,
                      modifier = Modifier.size(13.dp),
                    )
                    Text(
                      text = "Terkirim",
                      style = MaterialTheme.typography.labelSmall,
                      color = SuccessGreen,
                    )
                  }
                }
              }
              Spacer(modifier = Modifier.height(10.dp))
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.LocationOn,
                  contentDescription = null,
                  tint = EmeraldBannerMid,
                  modifier = Modifier.size(15.dp),
                )
                Text(
                  text = "Kel. ${item.kelurahan}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              Spacer(modifier = Modifier.height(4.dp))
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.DateRange,
                  contentDescription = null,
                  tint = AmberIcon,
                  modifier = Modifier.size(15.dp),
                )
                Text(
                  text = item.infoPeriode,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
              HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                  Text(
                    text = item.metodeLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = methodTint,
                    fontWeight = FontWeight.SemiBold,
                  )
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Rounded.Schedule,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.onSurfaceVariant,
                      modifier = Modifier.size(13.dp),
                    )
                    Text(
                      text = dateFormatter.format(Date(item.timestampMillis)),
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                  Icon(
                    imageVector = Icons.Rounded.Payments,
                    contentDescription = null,
                    tint = EmeraldBannerMid,
                    modifier = Modifier.size(17.dp),
                  )
                  Text(
                    text = RetribusiViewModel.formatRupiah(item.nominal),
                    style =
                      MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                }
              }
            }
          }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
      }
    }
  }
}

@Composable
private fun HistoryStatCard(
  icon: ImageVector,
  label: String,
  value: String,
  accentColor: Color,
  bgColor: Color,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(14.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
  ) {
    Row(
      modifier = Modifier.padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = bgColor,
        modifier = Modifier.size(36.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(19.dp),
          )
        }
      }
      Column {
        Text(
          text = label,
          style = MaterialTheme.typography.labelSmall,
          fontSize = 10.sp,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
          text = value,
          style = MaterialTheme.typography.labelLarge,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
    }
  }
}

@Composable
fun InformasiTabContent(
  onCopyAccount: () -> Unit,
  onOpenUrl: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .widthIn(max = 560.dp)
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFCFFAFE),
        modifier = Modifier.size(46.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Rounded.SupportAgent,
            contentDescription = null,
            tint = Color(0xFF0891B2),
            modifier = Modifier.size(26.dp),
          )
        }
      }
      Column {
        Text(
          text = "Informasi Layanan",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = "Panduan, rekening resmi, dan ketentuan retribusi",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    QuickActionCardsRow(
      onGuideClick = { onOpenUrl(RetribusiConstants.GUIDE_URL) },
      onRegisterClick = { onOpenUrl(RetribusiConstants.REGISTER_URL) },
    )

    TransferBankInfoCard(
      onCopyAccount = onCopyAccount,
      onOpenBankUrl = onOpenUrl,
    )

    InfoSectionCard(
      icon = Icons.Rounded.Apartment,
      accentColor = EmeraldBannerMid,
      iconBg = SoftGreenSurface,
      title = "Loket Pelayanan Bidang PLP",
      description =
        "Dinas Pekerjaan Umum dan Penataan Ruang (PUPR) Kabupaten Nagekeo melayani pembayaran langsung dan konsultasi retribusi persampahan pada jam kerja (Senin - Jumat).",
    )

    InfoSectionCard(
      icon = Icons.Rounded.LocalShipping,
      accentColor = AmberIcon,
      iconBg = Color(0xFFFEF3C7),
      title = "Jadwal & Titik Kumpul Sampah",
      description =
        "Pastikan sampah rumah tangga telah dipilah dan diletakkan di titik kumpul sebelum jadwal armada pengangkutan tiba di wilayah kelurahan/desa Anda.",
    )

    InfoSectionCard(
      icon = Icons.Rounded.ReceiptLong,
      accentColor = CobaltPrimary,
      iconBg = SoftBlueSurface,
      title = "Ketentuan Nominal Tagihan",
      description =
        "Nominal tagihan dihitung otomatis berdasarkan kategori pelanggan dan daya listrik yang terdaftar pada database resmi Dinas PUPR Kabupaten Nagekeo.",
    )

    InfoSectionCard(
      icon = Icons.Rounded.VerifiedUser,
      accentColor = Color(0xFF7C3AED),
      iconBg = Color(0xFFEDE9FE),
      title = "Verifikasi Bukti Pembayaran",
      description =
        "Setiap bukti transfer yang dikirim melalui SIBERES-PAY akan diverifikasi oleh Bidang PLP dan tercatat otomatis pada riwayat perangkat Anda.",
    )
  }
}

@Composable
private fun InfoSectionCard(
  icon: ImageVector,
  title: String,
  description: String,
  accentColor: Color = EmeraldBannerMid,
  iconBg: Color = SoftGreenSurface,
) {
  Surface(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f)),
  ) {
    Row(
      modifier = Modifier.padding(16.dp),
      verticalAlignment = Alignment.Top,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = iconBg,
        modifier = Modifier.size(44.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(24.dp),
          )
        }
      }
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          lineHeight = 18.sp,
        )
      }
    }
  }
}

@Composable
fun ProfilTabContent(
  userProfile: UserProfileSettings,
  savedKelurahan: String?,
  savedNama: String?,
  totalHistoryCount: Int,
  onSaveProfile: (String, String, String) -> Unit,
  onPickProfilePhoto: () -> Unit,
  onClearProfilePhoto: () -> Unit,
  onUseSavedProfile: () -> Unit,
  onOpenRegister: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var nameInput by remember { mutableStateOf(userProfile.displayName) }
  var kelurahanInput by remember { mutableStateOf(userProfile.kelurahan) }
  var alamatPhoneInput by remember { mutableStateOf(userProfile.alamatOrPhone) }

  LaunchedEffect(userProfile) {
    nameInput = userProfile.displayName
    kelurahanInput = userProfile.kelurahan
    alamatPhoneInput = userProfile.alamatOrPhone
  }

  val photoFile =
    remember(userProfile.photoPath) {
      userProfile.photoPath.takeIf { it.isNotBlank() }?.let(::File)?.takeIf { it.exists() }
    }

  Column(
    modifier =
      modifier
        .widthIn(max = 560.dp)
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFFFE4E6),
        modifier = Modifier.size(46.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Rounded.ManageAccounts,
            contentDescription = null,
            tint = RoseQrisIcon,
            modifier = Modifier.size(26.dp),
          )
        }
      }
      Column {
        Text(
          text = "Profil Wajib Retribusi",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = "Atur biodata dan foto profil masyarakat",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    // Citizen Profile Card with Custom Photo from HP
    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(18.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
    ) {
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Box(
            modifier =
              Modifier.size(88.dp)
                .clip(CircleShape)
                .clickable(onClick = onPickProfilePhoto)
                .testTag("profile_avatar_picker"),
          ) {
            Surface(
              shape = CircleShape,
              color = SoftBlueSurface,
              border = BorderStroke(2.dp, CobaltPrimary.copy(alpha = 0.45f)),
              modifier = Modifier.fillMaxSize(),
            ) {
              if (photoFile != null) {
                AsyncImage(
                  model = photoFile,
                  contentDescription = "Foto Profil Anda",
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.fillMaxSize(),
                )
              } else {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Rounded.Person,
                    contentDescription = "Avatar Warga",
                    tint = CobaltPrimary,
                    modifier = Modifier.size(42.dp),
                  )
                }
              }
            }
            Surface(
              shape = CircleShape,
              color = CobaltPrimary,
              border = BorderStroke(1.5.dp, Color.White),
              modifier = Modifier.align(Alignment.BottomEnd).size(28.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Rounded.PhotoCamera,
                  contentDescription = "Pilih Foto dari HP",
                  tint = Color.White,
                  modifier = Modifier.size(15.dp),
                )
              }
            }
          }

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = nameInput.ifBlank { savedNama ?: "Warga Wajib Retribusi" },
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.LocationOn,
                contentDescription = null,
                tint = EmeraldBannerMid,
                modifier = Modifier.size(14.dp),
              )
              Text(
                text =
                  kelurahanInput.ifBlank {
                    savedKelurahan?.let { "Kelurahan / Desa: $it" } ?: "Kabupaten Nagekeo"
                  },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            if (alamatPhoneInput.isNotBlank()) {
              Spacer(modifier = Modifier.height(2.dp))
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.PhoneAndroid,
                  contentDescription = null,
                  tint = CobaltPrimary,
                  modifier = Modifier.size(13.dp),
                )
                Text(
                  text = alamatPhoneInput,
                  style = MaterialTheme.typography.labelSmall,
                  color = CobaltPrimary,
                )
              }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
              shape = CircleShape,
              color = SoftGreenSurface,
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.VerifiedUser,
                  contentDescription = null,
                  tint = EmeraldBannerMid,
                  modifier = Modifier.size(13.dp),
                )
                Text(
                  text = "Akun Masyarakat",
                  style = MaterialTheme.typography.labelSmall,
                  color = EmeraldBannerMid,
                )
              }
            }
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          OutlinedButton(
            onClick = onPickProfilePhoto,
            shape = RoundedCornerShape(12.dp),
            modifier =
              Modifier.weight(1f)
                .minimumInteractiveComponentSize()
                .testTag("pick_profile_photo_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.PhotoLibrary,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (photoFile != null) "Ganti Foto HP" else "Pilih Foto dari HP",
              fontWeight = FontWeight.SemiBold,
            )
          }

          if (photoFile != null) {
            OutlinedButton(
              onClick = onClearProfilePhoto,
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.outlinedButtonColors(contentColor = AlertRed),
              border = BorderStroke(1.dp, AlertRed.copy(alpha = 0.5f)),
              modifier =
                Modifier.minimumInteractiveComponentSize()
                  .testTag("clear_profile_photo_button"),
            ) {
              Icon(
                imageVector = Icons.Rounded.DeleteOutline,
                contentDescription = "Hapus Foto",
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text("Hapus")
            }
          }
        }
      }
    }

    // Editable Resident Profile Fields
    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(18.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
    ) {
      Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = SoftBlueSurface,
            modifier = Modifier.size(30.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.EditNote,
                contentDescription = null,
                tint = CobaltPrimary,
                modifier = Modifier.size(18.dp),
              )
            }
          }
          Text(
            text = "Atur Informasi Profil",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
          )
        }

        OutlinedTextField(
          value = nameInput,
          onValueChange = { nameInput = it },
          label = { Text("Nama Lengkap") },
          leadingIcon = {
            Icon(Icons.Rounded.Person, contentDescription = null, tint = CobaltPrimary)
          },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("profile_name_input"),
        )

        OutlinedTextField(
          value = kelurahanInput,
          onValueChange = { kelurahanInput = it },
          label = { Text("Kelurahan / Desa") },
          leadingIcon = {
            Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = EmeraldBannerMid)
          },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("profile_kelurahan_input"),
        )

        OutlinedTextField(
          value = alamatPhoneInput,
          onValueChange = { alamatPhoneInput = it },
          label = { Text("Alamat Rumah / No. HP (Opsional)") },
          leadingIcon = {
            Icon(Icons.Rounded.PhoneAndroid, contentDescription = null, tint = AmberIcon)
          },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().testTag("profile_alamat_input"),
        )

        Button(
          onClick = { onSaveProfile(nameInput, kelurahanInput, alamatPhoneInput) },
          colors = ButtonDefaults.buttonColors(containerColor = CobaltPrimary),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("save_profile_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Save,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text("Simpan Pengaturan Profil", fontWeight = FontWeight.Bold)
        }

        if (savedNama != null && savedKelurahan != null) {
          OutlinedButton(
            onClick = onUseSavedProfile,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().testTag("apply_saved_profile_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.AutoFixHigh,
              contentDescription = null,
              tint = EmeraldBannerMid,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Isi Form Pembayaran ($savedNama)")
          }
        }

        OutlinedButton(
          onClick = onOpenRegister,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Icon(
            imageVector = Icons.Rounded.AppRegistration,
            contentDescription = null,
            tint = CobaltPrimary,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text("Daftar / Perbarui Data Wajib Retribusi")
        }
      }
    }

    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(16.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
    ) {
      Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = SoftGreenSurface,
            modifier = Modifier.size(34.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.Recycling,
                contentDescription = null,
                tint = EmeraldBannerMid,
                modifier = Modifier.size(19.dp),
              )
            }
          }
          Text(
            text = "Tentang SIBERES-PAY",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
          )
        }
        Text(
          text =
            "Sistem Pembayaran Retribusi Pelayanan Persampahan/Kebersihan resmi Bidang PLP Dinas PUPR Kabupaten Nagekeo untuk masyarakat.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.ReceiptLong,
              contentDescription = null,
              tint = Color(0xFF7C3AED),
              modifier = Modifier.size(16.dp),
            )
            Text("Total Transaksi Perangkat", style = MaterialTheme.typography.bodySmall)
          }
          Text(
            "$totalHistoryCount kali",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
          )
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Verified,
              contentDescription = null,
              tint = CobaltPrimary,
              modifier = Modifier.size(16.dp),
            )
            Text("Versi Aplikasi", style = MaterialTheme.typography.bodySmall)
          }
          Text(
            "1.0",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationSheet(
  onDismiss: () -> Unit,
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = MaterialTheme.colorScheme.surface,
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 20.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.NotificationsActive,
          contentDescription = null,
          tint = EmeraldBannerMid,
        )
        Text(
          text = "Pengumuman Layanan",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
      }
      InfoSectionCard(
        icon = Icons.Rounded.Info,
        title = "Pembayaran Resmi via Bank NTT",
        description =
          "Pastikan transfer sesuai nominal sistem ke rekening Bank NTT 0400 1040 0001 50 a.n. PAD Kab. Nagekeo dan unggah bukti transfer Anda.",
      )
      InfoSectionCard(
        icon = Icons.Rounded.Schedule,
        title = "Status QRIS & Lobby Counter",
        description =
          "Kanal pembayaran QRIS dan Lobby (Counter) sedang dalam tahap integrasi. Gunakan Transfer Bank atau Kantor PUPR.",
      )
      Spacer(modifier = Modifier.height(12.dp))
    }
  }
}
