package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.AppNavigationDrawerSheet
import com.example.ui.screens.PembayaranScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.ERetribusiTheme
import com.example.ui.viewmodel.RetribusiViewModel
import kotlinx.coroutines.launch

private enum class AppStage {
  SPLASH,
  WELCOME,
  DASHBOARD,
}

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      ERetribusiTheme {
        val viewModel: RetribusiViewModel = viewModel()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
        var stage by rememberSaveable { mutableStateOf(AppStage.SPLASH) }
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope = rememberCoroutineScope()

        val openExternalUrl: (String) -> Unit = { url ->
          try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
          } catch (_: Exception) {
            viewModel.notifyMessage(getString(R.string.msg_open_link_failed), isError = true)
          }
        }

        BackHandler(enabled = drawerState.isOpen) {
          scope.launch { drawerState.close() }
        }

        ModalNavigationDrawer(
          drawerState = drawerState,
          gesturesEnabled = stage != AppStage.SPLASH,
          drawerContent = {
            AppNavigationDrawerSheet(
              isOnWelcome = stage == AppStage.WELCOME,
              activeTab = uiState.currentTab,
              userProfile = uiState.userProfile,
              historyCount = uiState.historyItems.size,
              onSelectWelcome = {
                scope.launch { drawerState.close() }
                stage = AppStage.WELCOME
              },
              onSelectTab = { targetTab ->
                scope.launch { drawerState.close() }
                viewModel.onTabSelected(targetTab)
                stage = AppStage.DASHBOARD
              },
              onOpenExternalUrl = { url ->
                scope.launch { drawerState.close() }
                openExternalUrl(url)
              },
            )
          },
        ) {
          Crossfade(
            targetState = stage,
            animationSpec = tween(durationMillis = 300),
            label = "appStageTransition",
          ) { currentStage ->
            when (currentStage) {
              AppStage.SPLASH -> {
                SplashScreen(onSplashFinished = { stage = AppStage.WELCOME })
              }
              AppStage.WELCOME -> {
                WelcomeScreen(
                  userProfile = uiState.userProfile,
                  onEnterDashboard = { targetTab ->
                    viewModel.onTabSelected(targetTab)
                    stage = AppStage.DASHBOARD
                  },
                  onOpenMenu = { scope.launch { drawerState.open() } },
                )
              }
              AppStage.DASHBOARD -> {
                PembayaranScreen(
                  viewModel = viewModel,
                  onBackToWelcome = { stage = AppStage.WELCOME },
                  onOpenMenu = { scope.launch { drawerState.open() } },
                )
              }
            }
          }
        }
      }
    }
  }
}
