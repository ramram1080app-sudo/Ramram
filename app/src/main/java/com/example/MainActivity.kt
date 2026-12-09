package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.DevotionalSplashOverlay
import com.example.ui.screens.BookingScreen
import com.example.ui.screens.ConnectScreen
import com.example.ui.screens.CounterScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LegalPolicyScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.RamRamTheme
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.delay

enum class AppTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    HOME("Home", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    SERVICES("Services", Icons.Filled.Spa, Icons.Outlined.Spa, "nav_services"),
    BOOK("Book Jaap", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_book"),
    COUNTER("Counter", Icons.Filled.SelfImprovement, Icons.Outlined.SelfImprovement, "nav_counter"),
    CONNECT("Connect", Icons.Filled.Public, Icons.Outlined.Public, "nav_connect")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RamRamTheme {
                RamRamPlatformApp()
            }
        }
    }
}

@Composable
fun RamRamPlatformApp(
    viewModel: MainViewModel = viewModel()
) {
    var currentTab by rememberSaveable { mutableStateOf(AppTab.HOME) }
    var legalPolicyType by rememberSaveable { mutableStateOf<Boolean?>(null) } // true=Privacy, false=Terms
    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(950)
        showSplash = false
    }

    val jaapCount by viewModel.jaapCount.collectAsStateWithLifecycle()
    val bookingForm by viewModel.bookingForm.collectAsStateWithLifecycle()
    val bookingErrors by viewModel.bookingErrors.collectAsStateWithLifecycle()
    val bookingSummary by viewModel.bookingSummary.collectAsStateWithLifecycle()
    val contactForm by viewModel.contactForm.collectAsStateWithLifecycle()
    val contactErrors by viewModel.contactErrors.collectAsStateWithLifecycle()
    val preparedContactMessage by viewModel.contactPreparedMessage.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        if (legalPolicyType != null) {
            LegalPolicyScreen(
                isPrivacyPolicy = legalPolicyType == true,
                onBack = { legalPolicyType = null },
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            )
        } else {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavigationRail = maxWidth >= 600.dp

                if (useNavigationRail) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .windowInsetsPadding(WindowInsets.safeDrawing)
                    ) {
                        NavigationRail(
                            modifier = Modifier.fillMaxHeight(),
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            AppTab.entries.forEach { tab ->
                                val selected = currentTab == tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { currentTab = tab },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            TabContent(
                                currentTab = currentTab,
                                jaapCount = jaapCount,
                                viewModel = viewModel,
                                onNavigateTab = { currentTab = it },
                                onOpenLegalPolicy = { legalPolicyType = it }
                            )
                        }
                    }
                } else {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        contentWindowInsets = WindowInsets.safeDrawing,
                        bottomBar = {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface
                            ) {
                                AppTab.entries.forEach { tab ->
                                    val selected = currentTab == tab
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { currentTab = tab },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tab.label
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = tab.label,
                                                maxLines = 1
                                            )
                                        },
                                        modifier = Modifier.testTag(tab.testTag)
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            TabContent(
                                currentTab = currentTab,
                                jaapCount = jaapCount,
                                viewModel = viewModel,
                                onNavigateTab = { currentTab = it },
                                onOpenLegalPolicy = { legalPolicyType = it }
                            )
                        }
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = showSplash,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            DevotionalSplashOverlay()
        }
    }
}

@Composable
private fun TabContent(
    currentTab: AppTab,
    jaapCount: Int,
    viewModel: MainViewModel,
    onNavigateTab: (AppTab) -> Unit,
    onOpenLegalPolicy: (Boolean) -> Unit
) {
    val bookingForm by viewModel.bookingForm.collectAsStateWithLifecycle()
    val bookingErrors by viewModel.bookingErrors.collectAsStateWithLifecycle()
    val bookingSummary by viewModel.bookingSummary.collectAsStateWithLifecycle()
    val contactForm by viewModel.contactForm.collectAsStateWithLifecycle()
    val contactErrors by viewModel.contactErrors.collectAsStateWithLifecycle()
    val preparedContactMessage by viewModel.contactPreparedMessage.collectAsStateWithLifecycle()

    Crossfade(targetState = currentTab, label = "tab_crossfade") { tab ->
        when (tab) {
            AppTab.HOME -> HomeScreen(
                jaapCount = jaapCount,
                onBookJaapClick = { onNavigateTab(AppTab.BOOK) },
                onExploreServicesClick = { onNavigateTab(AppTab.SERVICES) },
                onOpenCounterClick = { onNavigateTab(AppTab.COUNTER) },
                onOpenConnectClick = { onNavigateTab(AppTab.CONNECT) },
                onOpenLegalPolicy = onOpenLegalPolicy
            )

            AppTab.SERVICES -> ServicesScreen(
                onBookServiceClick = { category ->
                    viewModel.preselectServiceForBooking(category)
                    onNavigateTab(AppTab.BOOK)
                }
            )

            AppTab.BOOK -> BookingScreen(
                form = bookingForm,
                errors = bookingErrors,
                preparedSummary = bookingSummary,
                onCustomerNameChange = viewModel::updateCustomerName,
                onCountrySelected = viewModel::updateCountry,
                onEmailChange = viewModel::updateEmail,
                onWhatsappChange = viewModel::updateWhatsappNumber,
                onBookingForSelected = viewModel::updateBookingFor,
                onPurposeChange = viewModel::updatePurposeOfJaap,
                onPreferredDateChange = viewModel::updatePreferredDate,
                onSpecialPrayerChange = viewModel::updateSpecialPrayer,
                onSubmitClick = { viewModel.submitBookingEnquiry() },
                onEditDetailsClick = viewModel::editBookingDetails,
                onClearFormClick = viewModel::clearBookingForm
            )

            AppTab.COUNTER -> CounterScreen(
                jaapCount = jaapCount,
                onIncrementClick = viewModel::incrementJaapCount,
                onResetConfirm = viewModel::resetJaapCount,
                onBookTeamJaapClick = { onNavigateTab(AppTab.BOOK) }
            )

            AppTab.CONNECT -> ConnectScreen(
                contactForm = contactForm,
                contactErrors = contactErrors,
                preparedContactMessage = preparedContactMessage,
                onContactNameChange = viewModel::updateContactName,
                onContactCountrySelected = viewModel::updateContactCountry,
                onContactEmailChange = viewModel::updateContactEmail,
                onContactMessageChange = viewModel::updateContactMessage,
                onSubmitContactEnquiry = { viewModel.submitContactEnquiry() },
                onClearPreparedContactMessage = viewModel::clearPreparedContactMessage,
                onOpenPrivacyPolicy = { onOpenLegalPolicy(true) },
                onOpenTermsOfService = { onOpenLegalPolicy(false) }
            )
        }
    }
}
