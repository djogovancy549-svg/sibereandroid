package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.AttachFile
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudUpload
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.MetodePembayaran
import com.example.data.model.RetribusiConstants
import com.example.data.model.SelectedImageFile
import com.example.ui.theme.AlertRed
import com.example.ui.theme.AmberCashBg
import com.example.ui.theme.AmberCashBorder
import com.example.ui.theme.AmberCashInk
import com.example.ui.theme.AmberCashNote
import com.example.ui.theme.AmberIcon
import com.example.ui.theme.CobaltPrimary
import com.example.ui.theme.EmeraldBannerMid
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.IndigoInvoiceBg
import com.example.ui.theme.IndigoInvoiceBorder
import com.example.ui.theme.IndigoInvoiceInk
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.RoseQrisBg
import com.example.ui.theme.RoseQrisBorder
import com.example.ui.theme.RoseQrisIcon
import com.example.ui.theme.SlateFieldSurface
import com.example.ui.theme.SoftBlueBorder
import com.example.ui.theme.SoftBlueCard
import com.example.ui.theme.SoftBlueSurface
import com.example.ui.theme.SoftGreenBorder
import com.example.ui.theme.SoftGreenSurface
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.viewmodel.RetribusiViewModel

@Composable
fun NumberedStepHeader(
  stepNumber: Int,
  title: String,
  subtitle: String,
  modifier: Modifier = Modifier,
  trailingIcon: ImageVector? = null,
  stepColor: Color = EmeraldPrimary,
) {
  Row(
    modifier = modifier.fillMaxWidth().padding(bottom = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Box(
      modifier =
        Modifier.size(30.dp)
          .clip(CircleShape)
          .background(stepColor),
      contentAlignment = Alignment.Center,
    ) {
      Text(
        text = stepNumber.toString(),
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = Color.White,
      )
    }
    Spacer(modifier = Modifier.width(10.dp))
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
    if (trailingIcon != null) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = stepColor.copy(alpha = 0.12f),
        modifier = Modifier.size(34.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = trailingIcon,
            contentDescription = null,
            tint = stepColor,
            modifier = Modifier.size(19.dp),
          )
        }
      }
    }
  }
}

@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
  Text(
    text = text,
    style = MaterialTheme.typography.titleSmall,
    color = MaterialTheme.colorScheme.onSurface,
    modifier = modifier.padding(bottom = 8.dp),
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchableSelectorField(
  value: String?,
  placeholder: String,
  leadingIcon: ImageVector?,
  options: List<String>,
  enabled: Boolean,
  sheetTitle: String,
  searchHint: String,
  onSelected: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  var showSheet by remember { mutableStateOf(false) }

  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(12.dp))
        .clickable(enabled = enabled) { showSheet = true },
    shape = RoundedCornerShape(12.dp),
    color =
      if (enabled) SlateFieldSurface
      else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
    border =
      BorderStroke(
        width = 1.dp,
        color =
          if (enabled) MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
          else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
      ),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      if (leadingIcon != null) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color =
            if (value != null) CobaltPrimary.copy(alpha = 0.14f)
            else if (enabled) EmeraldBannerMid.copy(alpha = 0.12f)
            else MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.size(32.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = leadingIcon,
              contentDescription = null,
              tint =
                if (value != null) CobaltPrimary
                else if (enabled) EmeraldBannerMid
                else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp),
            )
          }
        }
        Spacer(modifier = Modifier.width(10.dp))
      }
      Text(
        text = value ?: placeholder,
        style = MaterialTheme.typography.bodyLarge,
        color =
          if (value != null) Color(0xFF0F172A)
          else MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.weight(1f),
      )
      Spacer(modifier = Modifier.width(8.dp))
      Icon(
        imageVector = Icons.Rounded.KeyboardArrowDown,
        contentDescription = null,
        tint =
          if (enabled) MaterialTheme.colorScheme.onSurfaceVariant
          else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
      )
    }
  }

  if (showSheet) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var query by remember { mutableStateOf("") }
    val filteredOptions =
      remember(options, query) {
        if (query.isBlank()) options
        else options.filter { it.contains(query.trim(), ignoreCase = true) }
      }

    ModalBottomSheet(
      onDismissRequest = { showSheet = false },
      sheetState = sheetState,
      containerColor = MaterialTheme.colorScheme.surface,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 20.dp, vertical = 8.dp)
      ) {
        Text(
          text = sheetTitle,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
          value = query,
          onValueChange = { query = it },
          placeholder = { Text(searchHint) },
          leadingIcon = { Icon(imageVector = Icons.Rounded.Search, contentDescription = null) },
          trailingIcon = {
            if (query.isNotEmpty()) {
              IconButton(onClick = { query = "" }) {
                Icon(imageVector = Icons.Rounded.Close, contentDescription = "Hapus pencarian")
              }
            }
          },
          singleLine = true,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(12.dp))
        if (filteredOptions.isEmpty()) {
          Box(
            modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = "Data tidak ditemukan",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        } else {
          LazyColumn(
            modifier = Modifier.fillMaxWidth().heightIn(max = 380.dp),
          ) {
            items(filteredOptions, key = { it }) { item ->
              val isSelected = item == value
              Row(
                modifier =
                  Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                      if (isSelected) SoftGreenSurface
                      else Color.Transparent
                    )
                    .clickable {
                      onSelected(item)
                      showSheet = false
                    }
                    .padding(horizontal = 12.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = item,
                  style = MaterialTheme.typography.bodyLarge,
                  fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                  color =
                    if (isSelected) EmeraldBannerMid
                    else MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.weight(1f),
                )
                if (isSelected) {
                  Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Terpilih",
                    tint = EmeraldBannerMid,
                    modifier = Modifier.size(20.dp),
                  )
                }
              }
            }
          }
        }
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateRangePickerRow(
  startDateMillis: Long?,
  endDateMillis: Long?,
  onStartDateSelected: (Long) -> Unit,
  onEndDateSelected: (Long) -> Unit,
  modifier: Modifier = Modifier,
) {
  var pickingStart by remember { mutableStateOf<Boolean?>(null) }

  Row(
    modifier = modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    DateBox(
      label = startDateMillis?.let { RetribusiViewModel.formatDateMillis(it) } ?: "Mulai...",
      isPlaceholder = startDateMillis == null,
      onClick = { pickingStart = true },
      modifier = Modifier.weight(1f).testTag("start_date_button"),
    )
    DateBox(
      label = endDateMillis?.let { RetribusiViewModel.formatDateMillis(it) } ?: "Sampai...",
      isPlaceholder = endDateMillis == null,
      onClick = { pickingStart = false },
      modifier = Modifier.weight(1f).testTag("end_date_button"),
    )
  }

  pickingStart?.let { isStart ->
    val initialMillis = if (isStart) startDateMillis else endDateMillis
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = initialMillis)
    DatePickerDialog(
      onDismissRequest = { pickingStart = null },
      confirmButton = {
        TextButton(
          onClick = {
            datePickerState.selectedDateMillis?.let { picked ->
              if (isStart) onStartDateSelected(picked) else onEndDateSelected(picked)
            }
            pickingStart = null
          }
        ) {
          Text("Pilih")
        }
      },
      dismissButton = {
        TextButton(onClick = { pickingStart = null }) {
          Text("Batal")
        }
      },
    ) {
      DatePicker(state = datePickerState)
    }
  }
}

@Composable
private fun DateBox(
  label: String,
  isPlaceholder: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier =
      modifier
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(12.dp))
        .clickable(onClick = onClick),
    shape = RoundedCornerShape(12.dp),
    color = SlateFieldSurface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Rounded.CalendarToday,
        contentDescription = null,
        tint = EmeraldBannerMid,
        modifier = Modifier.size(16.dp),
      )
      Text(
        text = label,
        style = MaterialTheme.typography.bodyMedium,
        color =
          if (isPlaceholder) MaterialTheme.colorScheme.onSurfaceVariant
          else Color(0xFF0F172A),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
fun RincianTagihanCard(
  kategoriDaya: String,
  tarifPerBulan: Int,
  jumlahBulan: Int,
  totalBayar: Int,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(14.dp),
    color = IndigoInvoiceBg,
    border = BorderStroke(1.dp, IndigoInvoiceBorder),
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = IndigoInvoiceInk.copy(alpha = 0.14f),
          modifier = Modifier.size(28.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Rounded.ReceiptLong,
              contentDescription = null,
              tint = IndigoInvoiceInk,
              modifier = Modifier.size(16.dp),
            )
          }
        }
        Text(
          text = "RINCIAN TAGIHAN ($kategoriDaya)",
          style = MaterialTheme.typography.labelSmall,
          color = IndigoInvoiceInk,
          letterSpacing = 0.8.sp,
          modifier = Modifier.weight(1f),
        )
      }
      Spacer(modifier = Modifier.height(12.dp))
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
            imageVector = Icons.Rounded.Payments,
            contentDescription = null,
            tint = EmeraldBannerMid,
            modifier = Modifier.size(17.dp),
          )
          Text(
            text = "Tarif Per Bulan:",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF1E293B),
          )
        }
        Text(
          text = RetribusiViewModel.formatRupiah(tarifPerBulan),
          style = MaterialTheme.typography.bodyMedium.copy(fontFamily = JetBrainsMonoFamily),
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A),
        )
      }
      Spacer(modifier = Modifier.height(8.dp))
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
            imageVector = Icons.Rounded.CalendarMonth,
            contentDescription = null,
            tint = AmberIcon,
            modifier = Modifier.size(17.dp),
          )
          Text(
            text = "Total Periode:",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF1E293B),
          )
        }
        Text(
          text = "$jumlahBulan Bulan",
          style = MaterialTheme.typography.bodyMedium,
          fontWeight = FontWeight.Bold,
          color = IndigoInvoiceInk,
        )
      }
      HorizontalDivider(
        modifier = Modifier.padding(vertical = 10.dp),
        color = IndigoInvoiceBorder,
      )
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
            imageVector = Icons.Rounded.AccountBalanceWallet,
            contentDescription = null,
            tint = IndigoInvoiceInk,
            modifier = Modifier.size(19.dp),
          )
          Text(
            text = "Harus Dibayar:",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = IndigoInvoiceInk,
          )
        }
        Text(
          text = RetribusiViewModel.formatRupiah(totalBayar),
          style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A),
        )
      }
    }
  }
}

@Composable
fun MetodePembayaranGrid(
  selectedMetode: MetodePembayaran?,
  onSelectMetode: (MetodePembayaran) -> Unit,
  onUnavailableTap: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val lobbyMsg = stringResource(R.string.msg_lobby_dev)
  val qrisMsg = stringResource(R.string.msg_qris_dev)

  Column(
    modifier = modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      MetodeCardItem(
        title = "Transfer Bank",
        subtitle = "Melalui rekening yang tersedia",
        icon = Icons.Rounded.AccountBalance,
        cardBg = SoftBlueCard,
        cardBorder = SoftBlueBorder,
        selectedBorder = CobaltPrimary,
        iconBg = Color(0xFFDBEAFE),
        iconTint = CobaltPrimary,
        isSelected = selectedMetode == MetodePembayaran.TRANSFER,
        onClick = { onSelectMetode(MetodePembayaran.TRANSFER) },
        modifier = Modifier.weight(1f).fillMaxHeight().testTag("metode_transfer_btn"),
      )
      MetodeCardItem(
        title = "Kantor PUPR",
        subtitle = "Pembayaran langsung di kantor",
        icon = Icons.Rounded.Apartment,
        cardBg = SoftGreenSurface,
        cardBorder = SoftGreenBorder,
        selectedBorder = EmeraldBannerMid,
        iconBg = Color(0xFFD1FAE5),
        iconTint = EmeraldBannerMid,
        isSelected = selectedMetode == MetodePembayaran.KANTOR,
        onClick = { onSelectMetode(MetodePembayaran.KANTOR) },
        modifier = Modifier.weight(1f).fillMaxHeight().testTag("metode_kantor_btn"),
      )
    }
    Row(
      modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      MetodeCardItem(
        title = "Lobby (Counter)",
        subtitle = "Pembayaran di loket layanan",
        icon = Icons.Rounded.Storefront,
        cardBg = AmberCashBg,
        cardBorder = AmberCashBorder,
        selectedBorder = AmberIcon,
        iconBg = Color(0xFFFEF3C7),
        iconTint = AmberIcon,
        isSelected = false,
        onClick = { onUnavailableTap(lobbyMsg) },
        modifier = Modifier.weight(1f).fillMaxHeight().testTag("metode_lobby_btn"),
      )
      MetodeCardItem(
        title = "Bayar QRIS",
        subtitle = "Scan QR untuk pembayaran cepat",
        icon = Icons.Rounded.QrCodeScanner,
        cardBg = RoseQrisBg,
        cardBorder = RoseQrisBorder,
        selectedBorder = RoseQrisIcon,
        iconBg = Color(0xFFFFE4E6),
        iconTint = RoseQrisIcon,
        isSelected = false,
        onClick = { onUnavailableTap(qrisMsg) },
        modifier = Modifier.weight(1f).fillMaxHeight().testTag("metode_qris_btn"),
      )
    }
  }
}

@Composable
private fun MetodeCardItem(
  title: String,
  subtitle: String,
  icon: ImageVector,
  cardBg: Color,
  cardBorder: Color,
  selectedBorder: Color,
  iconBg: Color,
  iconTint: Color,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val borderColor by
    animateColorAsState(
      targetValue = if (isSelected) selectedBorder else cardBorder,
      label = "metodeBorder",
    )

  Surface(
    modifier =
      modifier
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick),
    shape = RoundedCornerShape(14.dp),
    color = cardBg,
    border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = iconBg,
        modifier = Modifier.size(36.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = title,
            tint = iconTint,
            modifier = Modifier.size(19.dp),
          )
        }
      }
      Spacer(modifier = Modifier.width(8.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.labelLarge,
          fontSize = 13.sp,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A),
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          fontSize = 10.sp,
          lineHeight = 13.sp,
          color = Color(0xFF475569),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
      Spacer(modifier = Modifier.width(2.dp))
      Icon(
        imageVector = if (isSelected) Icons.Rounded.CheckCircle else Icons.AutoMirrored.Rounded.KeyboardArrowRight,
        contentDescription = null,
        tint = iconTint,
        modifier = Modifier.size(18.dp),
      )
    }
  }
}

@Composable
fun KantorPuprInfoCard(modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(14.dp),
    color = AmberCashBg,
    border = BorderStroke(1.dp, AmberCashBorder),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Surface(
        shape = CircleShape,
        color = AmberIcon.copy(alpha = 0.18f),
        modifier = Modifier.size(44.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Rounded.Apartment,
            contentDescription = null,
            tint = AmberCashInk,
            modifier = Modifier.size(24.dp),
          )
        }
      }
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "Pembayaran Langsung (Tunai)",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = AmberCashInk,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text =
          "Silakan kunjungi loket pelayanan Bidang PLP di Kantor PUPR Kab. Nagekeo pada jam kerja.",
        style = MaterialTheme.typography.bodyMedium,
        color = AmberCashInk,
        textAlign = TextAlign.Center,
      )
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "*Sampaikan Nominal dan Periode yang telah dihitung sistem ini ke petugas kasir.",
        style = MaterialTheme.typography.bodySmall,
        fontStyle = FontStyle.Italic,
        color = AmberCashNote,
        textAlign = TextAlign.Center,
      )
    }
  }
}

@Composable
fun TransferBankInfoCard(
  onCopyAccount: () -> Unit,
  onOpenBankUrl: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(14.dp),
    color = SoftBlueSurface,
    border = BorderStroke(1.dp, SoftBlueBorder),
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.AccountBalance,
          contentDescription = null,
          tint = CobaltPrimary,
          modifier = Modifier.size(16.dp),
        )
        Text(
          text = "TUJUAN TRANSFER RESMI:",
          style = MaterialTheme.typography.labelSmall,
          color = CobaltPrimary,
          letterSpacing = 0.6.sp,
        )
      }
      Spacer(modifier = Modifier.height(10.dp))
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = SoftBlueSurface,
            modifier = Modifier.size(38.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.AccountBalance,
                contentDescription = null,
                tint = CobaltPrimary,
                modifier = Modifier.size(20.dp),
              )
            }
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Bank NTT",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF334155),
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = RetribusiConstants.BANK_NTT_REK_DISPLAY,
              style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
              fontWeight = FontWeight.Bold,
              color = NavyPrimary,
            )
          }
          IconButton(
            onClick = onCopyAccount,
            modifier =
              Modifier.minimumInteractiveComponentSize()
                .background(SoftBlueSurface, RoundedCornerShape(8.dp))
                .testTag("copy_rekening_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.ContentCopy,
              contentDescription = "Salin nomor rekening Bank NTT",
              tint = CobaltPrimary,
              modifier = Modifier.size(20.dp),
            )
          }
        }
      }
      Spacer(modifier = Modifier.height(8.dp))
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.VerifiedUser,
          contentDescription = null,
          tint = EmeraldBannerMid,
          modifier = Modifier.size(15.dp),
        )
        Text(
          text = "a.n. PAD Kab. Nagekeo (Rek. BANK NTT)",
          style = MaterialTheme.typography.bodySmall,
          fontWeight = FontWeight.SemiBold,
          color = NavyPrimary,
          textAlign = TextAlign.Center,
        )
      }
      Spacer(modifier = Modifier.height(16.dp))
      Text(
        text = "Buka M-Banking / Internet Banking:",
        style = MaterialTheme.typography.labelSmall,
        color = CobaltPrimary,
      )
      Spacer(modifier = Modifier.height(8.dp))
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        BankPortalCard(
          title = "Bank NTT",
          icon = Icons.Rounded.AccountBalance,
          accentColor = CobaltPrimary,
          onClick = { onOpenBankUrl(RetribusiConstants.BANK_NTT_URL) },
          modifier = Modifier.weight(1f).testTag("bank_ntt_link"),
        )
        BankPortalCard(
          title = "BRImo",
          icon = Icons.Rounded.PhoneAndroid,
          accentColor = Color(0xFF0284C7),
          onClick = { onOpenBankUrl(RetribusiConstants.BRIMO_URL) },
          modifier = Modifier.weight(1f).testTag("brimo_link"),
        )
        BankPortalCard(
          title = "BNI",
          icon = Icons.Rounded.Language,
          accentColor = AmberIcon,
          onClick = { onOpenBankUrl(RetribusiConstants.BNI_URL) },
          modifier = Modifier.weight(1f).testTag("bni_link"),
        )
      }
    }
  }
}

@Composable
private fun BankPortalCard(
  title: String,
  icon: ImageVector,
  accentColor: Color,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier =
      modifier.minimumInteractiveComponentSize().clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick),
    shape = RoundedCornerShape(10.dp),
    color = Color.White,
    border = BorderStroke(1.dp, SoftBlueBorder),
  ) {
    Column(
      modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Surface(
        shape = CircleShape,
        color = accentColor.copy(alpha = 0.14f),
        modifier = Modifier.size(30.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(16.dp),
          )
        }
      }
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = title,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = NavyPrimary,
        maxLines = 1,
      )
    }
  }
}

@Composable
fun LockedNominalSection(
  totalBayar: Int,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth()) {
    SectionLabel(stringResource(R.string.label_nominal_sistem))
    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp),
      color = MaterialTheme.colorScheme.surfaceVariant,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = EmeraldBannerMid.copy(alpha = 0.14f),
            modifier = Modifier.size(32.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.AccountBalanceWallet,
                contentDescription = null,
                tint = EmeraldBannerMid,
                modifier = Modifier.size(18.dp),
              )
            }
          }
          Text(
            text = if (totalBayar > 0) RetribusiViewModel.formatRupiah(totalBayar) else "-",
            style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.75f),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Lock,
              contentDescription = "Nominal terkunci",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = "Terkunci",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = stringResource(R.string.warning_nominal_locked),
      style = MaterialTheme.typography.bodySmall,
      fontStyle = FontStyle.Italic,
      color = AlertRed,
    )
  }
}

@Composable
fun UploadBuktiSection(
  selectedFile: SelectedImageFile?,
  onPickFile: () -> Unit,
  onClearFile: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth()) {
    SectionLabel(stringResource(R.string.label_upload_bukti))
    Surface(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(12.dp),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier =
            Modifier.minimumInteractiveComponentSize()
              .background(SoftBlueSurface)
              .clickable(onClick = onPickFile)
              .padding(horizontal = 16.dp, vertical = 14.dp)
              .testTag("pick_file_button"),
          contentAlignment = Alignment.Center,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.CloudUpload,
              contentDescription = null,
              tint = CobaltPrimary,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = stringResource(R.string.btn_pilih_file),
              style = MaterialTheme.typography.labelLarge,
              color = CobaltPrimary,
            )
          }
        }
        Spacer(modifier = Modifier.width(10.dp))
        Icon(
          imageVector = Icons.Rounded.AttachFile,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(17.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = selectedFile?.fileName ?: stringResource(R.string.no_file_selected),
          style = MaterialTheme.typography.bodyMedium,
          color =
            if (selectedFile != null) MaterialTheme.colorScheme.onSurface
            else MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f).padding(end = 8.dp),
        )
        if (selectedFile != null) {
          IconButton(
            onClick = onClearFile,
            modifier = Modifier.minimumInteractiveComponentSize(),
          ) {
            Icon(
              imageVector = Icons.Rounded.Close,
              contentDescription = "Hapus file terpilih",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    if (selectedFile != null) {
      Spacer(modifier = Modifier.height(10.dp))
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
      ) {
        Row(
          modifier = Modifier.padding(10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          AsyncImage(
            model = selectedFile.uriString,
            contentDescription = "Pratinjau bukti transfer",
            contentScale = ContentScale.Crop,
            modifier =
              Modifier.size(56.dp)
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp)),
          )
          Column(modifier = Modifier.weight(1f)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Image,
                contentDescription = null,
                tint = SuccessGreen,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = "Bukti siap dikirim",
                style = MaterialTheme.typography.labelMedium,
                color = SuccessGreen,
                fontWeight = FontWeight.Bold,
              )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
              text = selectedFile.fileName,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }
    }
  }
}

@Composable
fun UploadSuccessDialog(
  summary: String,
  onDismiss: () -> Unit,
) {
  AlertDialog(
    onDismissRequest = onDismiss,
    icon = {
      Box(
        modifier =
          Modifier.size(56.dp).background(SuccessGreenBg, shape = RoundedCornerShape(28.dp)),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Rounded.CheckCircle,
          contentDescription = null,
          tint = SuccessGreen,
          modifier = Modifier.size(32.dp),
        )
      }
    },
    title = {
      Text(
        text = "Berhasil Dikirim!",
        style = MaterialTheme.typography.titleLarge,
        textAlign = TextAlign.Center,
      )
    },
    text = {
      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = "Data pembayaran retribusi Anda telah diterima oleh sistem Dinas PUPR Kab. Nagekeo.",
          style = MaterialTheme.typography.bodyMedium,
          textAlign = TextAlign.Center,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = summary,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(12.dp),
          )
        }
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = CobaltPrimary),
        modifier = Modifier.fillMaxWidth().testTag("success_dialog_ok_button"),
      ) {
        Text("Selesai")
      }
    },
  )
}
