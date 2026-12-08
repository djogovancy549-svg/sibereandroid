package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AppRegistration
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Recycling
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.MainTab
import com.example.data.model.RetribusiConstants
import com.example.data.model.UserProfileSettings
import com.example.ui.components.EightBannerSlideCarousel
import com.example.ui.theme.EmeraldBannerMid
import com.example.ui.theme.EmeraldMint
import java.io.File

private data class ConnectedMenuBadge(
  val id: String,
  val label: String,
  val icon: ImageVector,
  val accentColor: Color,
  val isLeft: Boolean,
  val testTag: String,
  val onClick: () -> Unit,
)

@Composable
fun WelcomeScreen(
  userProfile: UserProfileSettings,
  onEnterDashboard: (MainTab) -> Unit,
  onOpenMenu: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val context = LocalContext.current
  val openExternalUrl: (String) -> Unit = { url ->
    try {
      context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (_: Exception) {
      // No browser available
    }
  }

  val leftBadges =
    remember(onEnterDashboard) {
      listOf(
        ConnectedMenuBadge(
          id = "left_bayar",
          label = "Bayar",
          icon = Icons.Rounded.Payments,
          accentColor = Color(0xFF10B981),
          isLeft = true,
          testTag = "fly_left_bayar",
          onClick = { onEnterDashboard(MainTab.BERANDA) },
        ),
        ConnectedMenuBadge(
          id = "left_daftar",
          label = "Daftar",
          icon = Icons.Rounded.AppRegistration,
          accentColor = Color(0xFF38BDF8),
          isLeft = true,
          testTag = "fly_left_daftar",
          onClick = { openExternalUrl(RetribusiConstants.REGISTER_URL) },
        ),
        ConnectedMenuBadge(
          id = "left_panduan",
          label = "Panduan",
          icon = Icons.AutoMirrored.Rounded.MenuBook,
          accentColor = Color(0xFFFBBF24),
          isLeft = true,
          testTag = "fly_left_panduan",
          onClick = { openExternalUrl(RetribusiConstants.GUIDE_URL) },
        ),
        ConnectedMenuBadge(
          id = "left_tagihan",
          label = "Tagihan",
          icon = Icons.Rounded.ReceiptLong,
          accentColor = Color(0xFF22D3EE),
          isLeft = true,
          testTag = "fly_left_tagihan",
          onClick = { onEnterDashboard(MainTab.BERANDA) },
        ),
      )
    }

  val rightBadges =
    remember(onEnterDashboard) {
      listOf(
        ConnectedMenuBadge(
          id = "right_riwayat",
          label = "Riwayat",
          icon = Icons.Rounded.History,
          accentColor = Color(0xFFA78BFA),
          isLeft = false,
          testTag = "fly_right_riwayat",
          onClick = { onEnterDashboard(MainTab.RIWAYAT) },
        ),
        ConnectedMenuBadge(
          id = "right_rekening",
          label = "Rekening",
          icon = Icons.Rounded.AccountBalance,
          accentColor = Color(0xFF2DD4BF),
          isLeft = false,
          testTag = "fly_right_rekening",
          onClick = { onEnterDashboard(MainTab.INFORMASI) },
        ),
        ConnectedMenuBadge(
          id = "right_profil",
          label = "Profil",
          icon = Icons.Rounded.Person,
          accentColor = Color(0xFFFB7185),
          isLeft = false,
          testTag = "fly_right_profil",
          onClick = { onEnterDashboard(MainTab.PROFIL) },
        ),
        ConnectedMenuBadge(
          id = "right_bersih",
          label = "Bersih",
          icon = Icons.Rounded.Eco,
          accentColor = Color(0xFFA3E635),
          isLeft = false,
          testTag = "fly_right_bersih",
          onClick = { onEnterDashboard(MainTab.INFORMASI) },
        ),
      )
    }

  val stageBgColor = Color(0xFF0E2439)

  var stageCoordinates by remember { mutableStateOf<LayoutCoordinates?>(null) }
  val badgeAnchors = remember { mutableStateMapOf<String, Offset>() }

  Box(
    modifier =
      modifier
        .fillMaxSize()
        .background(
          brush =
            Brush.verticalGradient(
              colors = listOf(stageBgColor, Color(0xFF102C46), Color(0xFF0A2438)),
            )
        ),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(
      modifier =
        Modifier.widthIn(max = 560.dp)
          .fillMaxSize()
          .verticalScroll(rememberScrollState())
          .statusBarsPadding()
          .navigationBarsPadding()
          .padding(horizontal = 16.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // Top Pill Brand Bar + Customize Profile Action
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.14f),
          border = BorderStroke(1.dp, Color.White.copy(alpha = 0.24f)),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Box(
              modifier = Modifier.size(24.dp).background(EmeraldBannerMid, CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Rounded.Recycling,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(15.dp),
              )
            }
            Text(
              text = "SIBERES-PAY",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.ExtraBold,
              color = Color.White,
            )
          }
        }

        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.14f),
          border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
          modifier =
            Modifier.minimumInteractiveComponentSize()
              .clip(CircleShape)
              .clickable(onClick = onOpenMenu)
              .testTag("welcome_menu_drawer_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Menu,
              contentDescription = "Buka Menu Navigasi",
              tint = Color.White,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = "Menu",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = Color.White,
            )
          }
        }
      }

      // Full-Body Welcoming Character in Lush Dinas PUPR Kab. Nagekeo Bidang PLP Courtyard
      Surface(
        modifier = Modifier.fillMaxWidth().aspectRatio(0.78f),
        shape = RoundedCornerShape(24.dp),
        color = stageBgColor,
        shadowElevation = 6.dp,
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.24f)),
      ) {
        Box(
          modifier =
            Modifier.fillMaxSize().onGloballyPositioned { stageCoordinates = it },
        ) {
          // Scenic Courtyard Illustration (Dinas PUPR Kabupaten Nagekeo Bidang PLP)
          Image(
            painter = painterResource(id = R.drawable.img_welcome_courtyard_plp_1796715089061),
            contentDescription =
              "Gambar Pembuka Layanan Retribusi Dinas PUPR Kabupaten Nagekeo Bidang PLP",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )

          // Subtle side edge scrims so left/right menu icons pop cleanly over the bright greenery
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.horizontalGradient(
                    0.0f to Color(0x66091B2C),
                    0.22f to Color.Transparent,
                    0.78f to Color.Transparent,
                    1.0f to Color(0x66091B2C),
                  )
                )
          )

          // Crisp Connecting Lines (Garis Penghubung) radiating from her open welcoming palms to Left/Right icons
          Canvas(modifier = Modifier.fillMaxSize()) {
            val hubLeft = Offset(size.width * 0.27f, size.height * 0.41f)
            val hubRight = Offset(size.width * 0.73f, size.height * 0.41f)

            (leftBadges + rightBadges).forEach { badge ->
              val target = badgeAnchors[badge.id] ?: return@forEach
              val start = if (badge.isLeft) hubLeft else hubRight
              val ctrl1 =
                Offset(
                  x = start.x + (target.x - start.x) * 0.35f,
                  y = start.y,
                )
              val ctrl2 =
                Offset(
                  x = start.x + (target.x - start.x) * 0.65f,
                  y = target.y,
                )

              val curve =
                Path().apply {
                  moveTo(start.x, start.y)
                  cubicTo(ctrl1.x, ctrl1.y, ctrl2.x, ctrl2.y, target.x, target.y)
                }

              // Dark backing stroke so lines remain crisp over sunlit office courtyard
              drawPath(
                path = curve,
                color = Color(0x80091B2C),
                style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round),
              )
              drawPath(
                path = curve,
                color = badge.accentColor.copy(alpha = 0.92f),
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
              )
              drawCircle(
                color = Color(0xAA091B2C),
                radius = 5.dp.toPx(),
                center = target,
              )
              drawCircle(
                color = badge.accentColor,
                radius = 3.5.dp.toPx(),
                center = target,
              )
              drawCircle(
                color = badge.accentColor.copy(alpha = 0.45f),
                radius = 6.dp.toPx(),
                center = start,
              )
            }
          }

          // Connected Menu Icons - LEFT SIDE
          Column(
            modifier =
              Modifier.align(Alignment.CenterStart)
                .fillMaxHeight()
                .padding(start = 10.dp, top = 18.dp, bottom = 18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start,
          ) {
            leftBadges.forEach { badge ->
              ConnectedIconCard(
                badge = badge,
                stageCoordinates = stageCoordinates,
                onAnchorMeasured = { id, offset -> badgeAnchors[id] = offset },
              )
            }
          }

          // Connected Menu Icons - RIGHT SIDE
          Column(
            modifier =
              Modifier.align(Alignment.CenterEnd)
                .fillMaxHeight()
                .padding(end = 10.dp, top = 18.dp, bottom = 18.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End,
          ) {
            rightBadges.forEach { badge ->
              ConnectedIconCard(
                badge = badge,
                stageCoordinates = stageCoordinates,
                onAnchorMeasured = { id, offset -> badgeAnchors[id] = offset },
              )
            }
          }

          // Clean Service Pill at Top-Center (no ASN identity)
          Surface(
            shape = CircleShape,
            color = Color(0xB3091B2C),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.24f)),
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 10.dp),
          ) {
            Text(
              text = "Layanan Retribusi Masyarakat",
              style = MaterialTheme.typography.labelSmall,
              fontSize = 10.sp,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            )
          }
        }
      }

      // Greeting Strip with Resident Photo from HP (tappable to edit profile)
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable { onEnterDashboard(MainTab.PROFIL) }
            .padding(horizontal = 4.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        val photoFile =
          remember(userProfile.photoPath) {
            userProfile.photoPath.takeIf { it.isNotBlank() }?.let(::File)?.takeIf { it.exists() }
          }
        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.14f),
          border = BorderStroke(1.5.dp, EmeraldMint),
          modifier = Modifier.size(46.dp),
        ) {
          if (photoFile != null) {
            AsyncImage(
              model = photoFile,
              contentDescription = "Foto Profil Warga",
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize().clip(CircleShape),
            )
          } else {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = "Profil Warga",
                tint = Color.White,
                modifier = Modifier.size(24.dp),
              )
            }
          }
        }

        Column(modifier = Modifier.weight(1f)) {
          val greetingTitle =
            if (userProfile.displayName.isNotBlank()) "Halo, ${userProfile.displayName}"
            else "Selamat Datang, Wajib Retribusi"
          val greetingSubtitle =
            buildString {
              if (userProfile.kelurahan.isNotBlank()) {
                append("Kel./Desa ${userProfile.kelurahan} • ")
              }
              append("Dinas PUPR Kab. Nagekeo • Bidang PLP")
            }
          Text(
            text = greetingTitle,
            style = MaterialTheme.typography.titleLarge,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = greetingSubtitle,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.86f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      // 8-Banner Slide Mode Section
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = "Sorotan Layanan (8 Banner)",
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = Color.White,
        )
        Text(
          text = "Geser untuk lihat semua →",
          style = MaterialTheme.typography.labelSmall,
          color = EmeraldMint,
        )
      }

      EightBannerSlideCarousel(
        onBannerClick = { onEnterDashboard(MainTab.BERANDA) },
      )

      Spacer(modifier = Modifier.height(10.dp))
    }
  }
}

@Composable
private fun ConnectedIconCard(
  badge: ConnectedMenuBadge,
  stageCoordinates: LayoutCoordinates?,
  onAnchorMeasured: (String, Offset) -> Unit,
) {
  Surface(
    modifier =
      Modifier.onGloballyPositioned { coords ->
          val parent = stageCoordinates ?: return@onGloballyPositioned
          if (parent.isAttached && coords.isAttached) {
            val localAnchor =
              if (badge.isLeft) {
                Offset(coords.size.width.toFloat(), coords.size.height / 2f)
              } else {
                Offset(0f, coords.size.height / 2f)
              }
            val posInStage = parent.localPositionOf(coords, localAnchor)
            onAnchorMeasured(badge.id, posInStage)
          }
        }
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(14.dp))
        .clickable(onClick = badge.onClick)
        .testTag(badge.testTag),
    shape = RoundedCornerShape(14.dp),
    color = Color(0xE60F2940),
    border = BorderStroke(1.2.dp, badge.accentColor.copy(alpha = 0.78f)),
    shadowElevation = 4.dp,
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Box(
        modifier =
          Modifier.size(30.dp)
            .background(badge.accentColor.copy(alpha = 0.20f), CircleShape),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = badge.icon,
          contentDescription = badge.label,
          tint = badge.accentColor,
          modifier = Modifier.size(18.dp),
        )
      }
      Spacer(modifier = Modifier.height(3.dp))
      Text(
        text = badge.label,
        style = MaterialTheme.typography.labelSmall,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
        maxLines = 1,
      )
    }
  }
}
