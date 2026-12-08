package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AppRegistration
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Recycling
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.model.MainTab
import com.example.data.model.RetribusiConstants
import com.example.data.model.UserProfileSettings
import com.example.ui.theme.AmberIcon
import com.example.ui.theme.CobaltPrimary
import com.example.ui.theme.EmeraldBannerMid
import com.example.ui.theme.EmeraldMint
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.RoseQrisIcon
import java.io.File

@Composable
fun AppNavigationDrawerSheet(
  isOnWelcome: Boolean,
  activeTab: MainTab,
  userProfile: UserProfileSettings,
  historyCount: Int,
  onSelectWelcome: () -> Unit,
  onSelectTab: (MainTab) -> Unit,
  onOpenExternalUrl: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val photoFile =
    remember(userProfile.photoPath) {
      userProfile.photoPath.takeIf { it.isNotBlank() }?.let(::File)?.takeIf { it.exists() }
    }

  ModalDrawerSheet(
    modifier = modifier.width(304.dp),
    drawerContainerColor = MaterialTheme.colorScheme.surface,
  ) {
    Column(
      modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
    ) {
      // Rich Gradient Drawer Header with Resident Photo from HP
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .background(
              Brush.linearGradient(
                colors = listOf(NavyPrimary, CobaltPrimary, EmeraldBannerMid)
              )
            )
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 22.dp),
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Surface(
              shape = CircleShape,
              color = Color.White.copy(alpha = 0.16f),
              border = BorderStroke(2.dp, EmeraldMint),
              modifier = Modifier.size(56.dp),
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
                    modifier = Modifier.size(28.dp),
                  )
                }
              }
            }
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = userProfile.displayName.ifBlank { "Warga Wajib Retribusi" },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text =
                  userProfile.kelurahan.ifBlank { "Dinas PUPR Kab. Nagekeo" },
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.86f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }

          Surface(
            shape = CircleShape,
            color = Color.Black.copy(alpha = 0.22f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Recycling,
                contentDescription = null,
                tint = EmeraldMint,
                modifier = Modifier.size(14.dp),
              )
              Text(
                text = "SIBERES-PAY • Bidang PLP",
                style = MaterialTheme.typography.labelSmall,
                fontSize = 11.sp,
                color = Color.White,
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = "MENU NAVIGASI",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        letterSpacing = 0.8.sp,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
      )

      DrawerColoredItem(
        label = "Halaman Pembuka",
        selected = isOnWelcome,
        icon = Icons.Rounded.Home,
        accentColor = CobaltPrimary,
        iconBg = Color(0xFFDBEAFE),
        testTag = "drawer_item_welcome",
        onClick = onSelectWelcome,
      )

      DrawerColoredItem(
        label = "Bayar Retribusi",
        selected = !isOnWelcome && activeTab == MainTab.BERANDA,
        icon = Icons.Rounded.Payments,
        accentColor = EmeraldBannerMid,
        iconBg = Color(0xFFD1FAE5),
        testTag = "drawer_item_beranda",
        onClick = { onSelectTab(MainTab.BERANDA) },
      )

      DrawerColoredItem(
        label = "Riwayat Bayar",
        selected = !isOnWelcome && activeTab == MainTab.RIWAYAT,
        icon = Icons.Rounded.History,
        accentColor = Color(0xFF7C3AED),
        iconBg = Color(0xFFEDE9FE),
        badgeText = if (historyCount > 0) historyCount.toString() else null,
        testTag = "drawer_item_riwayat",
        onClick = { onSelectTab(MainTab.RIWAYAT) },
      )

      DrawerColoredItem(
        label = "Informasi & Rekening",
        selected = !isOnWelcome && activeTab == MainTab.INFORMASI,
        icon = Icons.Rounded.AccountBalance,
        accentColor = Color(0xFF0891B2),
        iconBg = Color(0xFFCFFAFE),
        testTag = "drawer_item_informasi",
        onClick = { onSelectTab(MainTab.INFORMASI) },
      )

      DrawerColoredItem(
        label = "Profil Warga",
        selected = !isOnWelcome && activeTab == MainTab.PROFIL,
        icon = Icons.Rounded.Person,
        accentColor = RoseQrisIcon,
        iconBg = Color(0xFFFFE4E6),
        testTag = "drawer_item_profil",
        onClick = { onSelectTab(MainTab.PROFIL) },
      )

      HorizontalDivider(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
      )

      Text(
        text = "LAYANAN CEPAT",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        letterSpacing = 0.8.sp,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
      )

      DrawerColoredItem(
        label = "Panduan Pembayaran",
        selected = false,
        icon = Icons.AutoMirrored.Rounded.MenuBook,
        accentColor = AmberIcon,
        iconBg = Color(0xFFFEF3C7),
        testTag = "drawer_item_panduan",
        onClick = { onOpenExternalUrl(RetribusiConstants.GUIDE_URL) },
      )

      DrawerColoredItem(
        label = "Daftar Wajib Retribusi",
        selected = false,
        icon = Icons.Rounded.AppRegistration,
        accentColor = Color(0xFF0284C7),
        iconBg = Color(0xFFE0F2FE),
        testTag = "drawer_item_daftar",
        onClick = { onOpenExternalUrl(RetribusiConstants.REGISTER_URL) },
      )

      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}

@Composable
private fun DrawerColoredItem(
  label: String,
  selected: Boolean,
  icon: ImageVector,
  accentColor: Color,
  iconBg: Color,
  testTag: String,
  onClick: () -> Unit,
  badgeText: String? = null,
) {
  NavigationDrawerItem(
    selected = selected,
    onClick = onClick,
    icon = {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (selected) accentColor else iconBg,
        modifier = Modifier.size(34.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) Color.White else accentColor,
            modifier = Modifier.size(19.dp),
          )
        }
      }
    },
    label = {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
      )
    },
    badge = {
      if (badgeText != null) {
        Surface(
          shape = CircleShape,
          color = accentColor.copy(alpha = 0.14f),
        ) {
          Text(
            text = badgeText,
            style = MaterialTheme.typography.labelSmall,
            color = accentColor,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
          )
        }
      }
    },
    colors =
      NavigationDrawerItemDefaults.colors(
        selectedContainerColor = iconBg.copy(alpha = 0.65f),
        selectedTextColor = Color(0xFF0F172A),
        unselectedTextColor = MaterialTheme.colorScheme.onSurface,
      ),
    modifier =
      Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
        .testTag(testTag),
  )
}
