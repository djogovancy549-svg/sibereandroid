package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Recycling
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BannerGoldAccent
import com.example.ui.theme.CobaltPrimary
import com.example.ui.theme.EmeraldBannerEnd
import com.example.ui.theme.EmeraldBannerMid
import com.example.ui.theme.EmeraldBannerStart
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.SkyIconBlue
import com.example.ui.theme.SoftGreenBorder
import com.example.ui.theme.SoftGreenSurface
import com.example.ui.theme.SoftSkyBorder
import com.example.ui.theme.SoftSkyCard
import kotlinx.coroutines.delay

data class PromoSlide(
  val badge: String,
  val titleLine1: String,
  val titleLine2: String,
  val subtitle: String,
  val mainIcon: ImageVector,
  val accentIcon: ImageVector,
  val gradientColors: List<Color> =
    listOf(EmeraldDeep, EmeraldBannerStart, EmeraldBannerMid, EmeraldBannerEnd),
  val highlightColor: Color = EmeraldMint,
)

val eightBannerSlides =
  listOf(
    PromoSlide(
      badge = "Ekonomi Sirkular",
      titleLine1 = "Bank Sampah",
      titleLine2 = "Daur Ulang",
      subtitle = "Ubah Sampah Menjadi Berkah & Nilai Ekonomi Kerakyatan",
      mainIcon = Icons.Rounded.Recycling,
      accentIcon = Icons.Rounded.Eco,
      gradientColors = listOf(Color(0xFF064E3B), Color(0xFF0B5E42), Color(0xFF059669), Color(0xFF0D9488)),
      highlightColor = Color(0xFF6EE7B7),
    ),
    PromoSlide(
      badge = "Layanan Digital",
      titleLine1 = "Bayar Retribusi",
      titleLine2 = "Lebih Cepat",
      subtitle = "Cek Tagihan & Unggah Bukti Transfer Langsung dari Ponsel",
      mainIcon = Icons.Rounded.ReceiptLong,
      accentIcon = Icons.Rounded.AccountBalanceWallet,
      gradientColors = listOf(Color(0xFF1E3A8A), Color(0xFF1D4ED8), Color(0xFF2563EB), Color(0xFF0284C7)),
      highlightColor = Color(0xFF93C5FD),
    ),
    PromoSlide(
      badge = "Nagekeo Bersih",
      titleLine1 = "Lingkungan Asri",
      titleLine2 = "Warga Nyaman",
      subtitle = "Dukung Pengelolaan Kebersihan Dinas PUPR Kab. Nagekeo",
      mainIcon = Icons.Rounded.Eco,
      accentIcon = Icons.Rounded.VerifiedUser,
      gradientColors = listOf(Color(0xFF065F46), Color(0xFF047857), Color(0xFF10B981), Color(0xFF14B8A6)),
      highlightColor = Color(0xFFA7F3D0),
    ),
    PromoSlide(
      badge = "Tarif Resmi",
      titleLine1 = "Nominal Terkunci",
      titleLine2 = "Transparan",
      subtitle = "Perhitungan Otomatis Sesuai Kategori & Daya Pelanggan",
      mainIcon = Icons.Rounded.Shield,
      accentIcon = Icons.Rounded.ReceiptLong,
      gradientColors = listOf(Color(0xFF312E81), Color(0xFF4338CA), Color(0xFF4F46E5), Color(0xFF6366F1)),
      highlightColor = Color(0xFFC7D2FE),
    ),
    PromoSlide(
      badge = "Disiplin Waktu",
      titleLine1 = "Jadwal Angkut",
      titleLine2 = "Tepat Waktu",
      subtitle = "Letakkan Sampah di Titik Kumpul Sesuai Waktu Penjemputan",
      mainIcon = Icons.Rounded.DeleteOutline,
      accentIcon = Icons.Rounded.Schedule,
      gradientColors = listOf(Color(0xFF0F766E), Color(0xFF0D9488), Color(0xFF0891B2), Color(0xFF0284C7)),
      highlightColor = Color(0xFF99F6E4),
    ),
    PromoSlide(
      badge = "Rekening Resmi",
      titleLine1 = "Transfer Bank",
      titleLine2 = "PAD Nagekeo",
      subtitle = "Rekening Bank NTT 0400 1040 0001 50 a.n. PAD Kab. Nagekeo",
      mainIcon = Icons.Rounded.AccountBalance,
      accentIcon = Icons.Rounded.VerifiedUser,
      gradientColors = listOf(Color(0xFF0C4A6E), Color(0xFF0369A1), Color(0xFF0284C7), Color(0xFF0EA5E9)),
      highlightColor = Color(0xFFBAE6FD),
    ),
    PromoSlide(
      badge = "Pelayanan PLP",
      titleLine1 = "Loket Kantor",
      titleLine2 = "Dinas PUPR",
      subtitle = "Melayani Pembayaran Tunai & Verifikasi Pada Jam Kerja",
      mainIcon = Icons.Rounded.Apartment,
      accentIcon = Icons.Rounded.Groups,
      gradientColors = listOf(Color(0xFF78350F), Color(0xFF92400E), Color(0xFFB45309), Color(0xFFD97706)),
      highlightColor = Color(0xFFFDE68A),
    ),
    PromoSlide(
      badge = "Gerakan Pilah",
      titleLine1 = "Pilah Organik",
      titleLine2 = "& Anorganik",
      subtitle = "Pisahkan Sampah Rumah Tangga Demi Nagekeo Sehat & Maju",
      mainIcon = Icons.Rounded.LocalShipping,
      accentIcon = Icons.Rounded.Recycling,
      gradientColors = listOf(Color(0xFF064E3B), Color(0xFF047857), Color(0xFF059669), Color(0xFF16A34A)),
      highlightColor = Color(0xFFBBF7D0),
    ),
  )

private val bottomSlides =
  listOf(
    eightBannerSlides[4],
    eightBannerSlides[7],
    eightBannerSlides[2],
    eightBannerSlides[5],
    eightBannerSlides[0],
  )

@Composable
fun EightBannerSlideCarousel(
  modifier: Modifier = Modifier,
  initialPage: Int = 0,
  autoScrollDelayMs: Long = 4500L,
  onBannerClick: (() -> Unit)? = null,
) {
  BannerCarousel(
    slides = eightBannerSlides,
    initialPage = initialPage,
    autoScrollDelayMs = autoScrollDelayMs,
    showSlideCounter = true,
    onBannerClick = onBannerClick,
    modifier = modifier.testTag("eight_banner_carousel"),
  )
}

@Composable
fun TopHeroBannerCarousel(modifier: Modifier = Modifier) {
  BannerCarousel(
    slides = eightBannerSlides,
    initialPage = 0,
    autoScrollDelayMs = 5000L,
    showSlideCounter = true,
    onBannerClick = null,
    modifier = modifier,
  )
}

@Composable
fun BottomPromoBannerCarousel(modifier: Modifier = Modifier) {
  BannerCarousel(
    slides = bottomSlides,
    initialPage = 0,
    autoScrollDelayMs = 6000L,
    showSlideCounter = false,
    onBannerClick = null,
    modifier = modifier,
  )
}

@Composable
private fun BannerCarousel(
  slides: List<PromoSlide>,
  initialPage: Int,
  autoScrollDelayMs: Long,
  showSlideCounter: Boolean,
  onBannerClick: (() -> Unit)?,
  modifier: Modifier = Modifier,
) {
  val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { slides.size })

  LaunchedEffect(pagerState) {
    while (true) {
      delay(autoScrollDelayMs)
      val next = (pagerState.currentPage + 1) % slides.size
      pagerState.animateScrollToPage(next)
    }
  }

  Column(
    modifier = modifier.fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    HorizontalPager(
      state = pagerState,
      modifier = Modifier.fillMaxWidth(),
      pageSpacing = 12.dp,
    ) { page ->
      val slide = slides[page]
      HeroBannerCard(
        slide = slide,
        slideIndex = page + 1,
        totalSlides = slides.size,
        showSlideCounter = showSlideCounter,
        onClick = onBannerClick,
      )
    }

    Spacer(modifier = Modifier.height(10.dp))

    Row(
      horizontalArrangement = Arrangement.spacedBy(5.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      repeat(slides.size) { idx ->
        val isActive = pagerState.currentPage == idx
        val width by animateDpAsState(targetValue = if (isActive) 22.dp else 6.dp, label = "dotW")
        val color by
          animateColorAsState(
            targetValue = if (isActive) EmeraldBannerMid else Color(0xFFCBD5E1),
            label = "dotC",
          )
        Box(
          modifier =
            Modifier.height(6.dp)
              .width(width)
              .clip(CircleShape)
              .background(color),
        )
      }
    }
  }
}

@Composable
private fun HeroBannerCard(
  slide: PromoSlide,
  slideIndex: Int,
  totalSlides: Int,
  showSlideCounter: Boolean,
  onClick: (() -> Unit)?,
) {
  Surface(
    modifier =
      Modifier.fillMaxWidth()
        .then(if (onClick != null) Modifier.clip(RoundedCornerShape(20.dp)).clickable(onClick = onClick) else Modifier),
    shape = RoundedCornerShape(20.dp),
    shadowElevation = 4.dp,
    color = Color.Transparent,
  ) {
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .background(
            brush =
              Brush.linearGradient(
                colors = slide.gradientColors,
                start = Offset(0f, 0f),
                end = Offset(1000f, 420f),
              )
          )
          .drawBehind {
            val wavePath =
              Path().apply {
                moveTo(0f, size.height * 0.72f)
                quadraticTo(
                  size.width * 0.25f,
                  size.height * 0.96f,
                  size.width * 0.56f,
                  size.height,
                )
                lineTo(0f, size.height)
                close()
              }
            drawPath(path = wavePath, color = BannerGoldAccent.copy(alpha = 0.85f))

            val innerWavePath =
              Path().apply {
                moveTo(0f, size.height * 0.84f)
                quadraticTo(
                  size.width * 0.22f,
                  size.height * 0.99f,
                  size.width * 0.45f,
                  size.height,
                )
                lineTo(0f, size.height)
                close()
              }
            drawPath(path = innerWavePath, color = EmeraldPrimary.copy(alpha = 0.55f))

            drawCircle(
              color = Color.White.copy(alpha = 0.06f),
              radius = size.height * 0.6f,
              center = Offset(size.width * 0.82f, size.height * 0.15f),
            )
          }
          .padding(horizontal = 18.dp, vertical = 18.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Surface(
              shape = CircleShape,
              color = Color.White.copy(alpha = 0.18f),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Shield,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(12.dp),
                )
                Text(
                  text = slide.badge,
                  style = MaterialTheme.typography.labelSmall,
                  color = Color.White,
                  maxLines = 1,
                )
              }
            }
            if (showSlideCounter) {
              Surface(
                shape = CircleShape,
                color = Color.Black.copy(alpha = 0.24f),
              ) {
                Text(
                  text = "$slideIndex/$totalSlides",
                  style = MaterialTheme.typography.labelSmall,
                  fontSize = 10.sp,
                  color = Color.White.copy(alpha = 0.9f),
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          Text(
            text = slide.titleLine1,
            style = MaterialTheme.typography.titleLarge,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            lineHeight = 24.sp,
          )
          Text(
            text = slide.titleLine2,
            style = MaterialTheme.typography.titleLarge,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold,
            color = slide.highlightColor,
            lineHeight = 24.sp,
          )

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = slide.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.88f),
            lineHeight = 16.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Surface(
          modifier = Modifier.size(92.dp),
          shape = RoundedCornerShape(16.dp),
          color = Color.White.copy(alpha = 0.14f),
          border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.35f)),
        ) {
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.22f), Color.Transparent)
                  )
                ),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = slide.mainIcon,
              contentDescription = slide.titleLine1,
              tint = Color.White,
              modifier = Modifier.size(46.dp),
            )
            Surface(
              modifier = Modifier.align(Alignment.BottomEnd).padding(6.dp).size(26.dp),
              shape = CircleShape,
              color = BannerGoldAccent,
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = slide.accentIcon,
                  contentDescription = null,
                  tint = EmeraldDeep,
                  modifier = Modifier.size(15.dp),
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun ValuePropositionStrip(modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
    shadowElevation = 1.dp,
  ) {
    Row(
      modifier =
        Modifier.fillMaxWidth().height(IntrinsicSize.Min).padding(vertical = 12.dp, horizontal = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      ValueStripItem(
        icon = Icons.Rounded.Eco,
        title = "Bersih",
        subtitle = "Lingkungannya",
        modifier = Modifier.weight(1f),
      )
      VerticalDivider(
        modifier = Modifier.fillMaxHeight().padding(vertical = 4.dp),
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
      )
      ValueStripItem(
        icon = Icons.Rounded.Groups,
        title = "Sehat",
        subtitle = "Masyarakatnya",
        modifier = Modifier.weight(1f),
      )
      VerticalDivider(
        modifier = Modifier.fillMaxHeight().padding(vertical = 4.dp),
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
      )
      ValueStripItem(
        icon = Icons.Rounded.VerifiedUser,
        title = "Maju",
        subtitle = "Daerahnya",
        modifier = Modifier.weight(1f),
      )
    }
  }
}

@Composable
private fun ValueStripItem(
  icon: ImageVector,
  title: String,
  subtitle: String,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.padding(horizontal = 6.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.Center,
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = EmeraldBannerMid,
      modifier = Modifier.size(20.dp),
    )
    Spacer(modifier = Modifier.width(6.dp))
    Column {
      Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.labelSmall,
        fontSize = 10.sp,
        fontWeight = FontWeight.Normal,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
fun QuickActionCardsRow(
  onGuideClick: () -> Unit,
  onRegisterClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.fillMaxWidth().height(IntrinsicSize.Min),
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    QuickActionCard(
      title = stringResource(R.string.action_guide),
      subtitle = stringResource(R.string.action_guide_desc),
      icon = Icons.AutoMirrored.Rounded.MenuBook,
      containerColor = SoftGreenSurface,
      borderColor = SoftGreenBorder,
      iconBadgeColor = EmeraldBannerMid,
      chevronColor = EmeraldBannerMid,
      onClick = onGuideClick,
      modifier = Modifier.weight(1f).fillMaxHeight().testTag("panduan_button"),
    )
    QuickActionCard(
      title = stringResource(R.string.action_register),
      subtitle = stringResource(R.string.action_register_desc),
      icon = Icons.Rounded.Description,
      containerColor = SoftSkyCard,
      borderColor = SoftSkyBorder,
      iconBadgeColor = SkyIconBlue,
      chevronColor = CobaltPrimary,
      onClick = onRegisterClick,
      modifier = Modifier.weight(1f).fillMaxHeight().testTag("daftar_wajib_button"),
    )
  }
}

@Composable
private fun QuickActionCard(
  title: String,
  subtitle: String,
  icon: ImageVector,
  containerColor: Color,
  borderColor: Color,
  iconBadgeColor: Color,
  chevronColor: Color,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier =
      modifier
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = onClick),
    shape = RoundedCornerShape(14.dp),
    color = containerColor,
    border = BorderStroke(1.dp, borderColor),
  ) {
    Row(
      modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = iconBadgeColor,
        modifier = Modifier.size(38.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(20.dp),
          )
        }
      }
      Spacer(modifier = Modifier.width(10.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A),
          maxLines = 1,
        )
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          fontSize = 11.sp,
          lineHeight = 14.sp,
          color = Color(0xFF475569),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
      }
      Spacer(modifier = Modifier.width(4.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
        contentDescription = null,
        tint = chevronColor,
        modifier = Modifier.size(20.dp),
      )
    }
  }
}
