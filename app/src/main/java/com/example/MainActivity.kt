package com.example.MainActivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.autohub.ui.AutoHubViewModel
import com.example.autohub.ui.components.WebLinkModal
import com.example.autohub.ui.modals.BookingDialog
import com.example.autohub.ui.modals.EditAppointmentDialog
import com.example.autohub.ui.modals.EditPartDialog
import com.example.autohub.ui.modals.PartReservationDialog
import com.example.autohub.ui.screens.BookingsAndOrdersScreen
import com.example.autohub.ui.screens.CoolWavesScreen
import com.example.autohub.ui.screens.DashboardScreen
import com.example.autohub.ui.screens.ImranMotorsScreen
import com.example.autohub.ui.screens.LocatorScreen
import com.example.ui.theme.AutoHubTheme
import com.example.ui.theme.CoolBluePrimary
import com.example.ui.theme.MotorAmberPrimary

class MainActivity : ComponentActivity() {

    private val viewModel: AutoHubViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AutoHubTheme {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(viewModel: AutoHubViewModel) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val appointments by viewModel.appointments.collectAsStateWithLifecycle()
    val parts by viewModel.allParts.collectAsStateWithLifecycle()
    val featuredParts by viewModel.featuredParts.collectAsStateWithLifecycle()
    val filteredParts by viewModel.filteredParts.collectAsStateWithLifecycle()
    val reservations by viewModel.reservations.collectAsStateWithLifecycle()
    val spareParts by viewModel.spareParts.collectAsStateWithLifecycle()

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCarMake by viewModel.selectedCarMake.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()

    val showBookingModal by viewModel.showBookingModal.collectAsStateWithLifecycle()
    val selectedPartForReservation by viewModel.selectedPartForReservation.collectAsStateWithLifecycle()
    val appointmentToEdit by viewModel.appointmentToEdit.collectAsStateWithLifecycle()
    val partToEdit by viewModel.partToEdit.collectAsStateWithLifecycle()
    val webPreviewUrl by viewModel.webPreviewUrl.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AcUnit,
                            contentDescription = null,
                            tint = CoolBluePrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Cool Waves",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 17.sp,
                            color = CoolBluePrimary
                        )
                        Text(
                            text = " & ",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = null,
                            tint = MotorAmberPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Imran Auto",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 17.sp,
                            color = MotorAmberPrimary
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.openWebPreview("https://coolwaves.netlify.app/") },
                        modifier = Modifier.testTag("coolwaves_web_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = "Cool Waves Web Portal",
                            tint = CoolBluePrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { viewModel.setTab(0) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Overview", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CoolBluePrimary,
                        selectedTextColor = CoolBluePrimary
                    ),
                    modifier = Modifier.testTag("tab_dashboard")
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { viewModel.setTab(1) },
                    icon = { Icon(Icons.Default.AcUnit, contentDescription = "Cool Waves AC") },
                    label = { Text("Cool Waves", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CoolBluePrimary,
                        selectedTextColor = CoolBluePrimary
                    ),
                    modifier = Modifier.testTag("tab_coolwaves")
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { viewModel.setTab(2) },
                    icon = { Icon(Icons.Default.Build, contentDescription = "Spare Parts") },
                    label = { Text("Imran Parts", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MotorAmberPrimary,
                        selectedTextColor = MotorAmberPrimary
                    ),
                    modifier = Modifier.testTag("tab_imran_parts")
                )

                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { viewModel.setTab(3) },
                    icon = { Icon(Icons.Default.LocationOn, contentDescription = "Locators") },
                    label = { Text("Locators", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CoolBluePrimary,
                        selectedTextColor = CoolBluePrimary
                    ),
                    modifier = Modifier.testTag("tab_locators")
                )

                NavigationBarItem(
                    selected = selectedTab == 4,
                    onClick = { viewModel.setTab(4) },
                    icon = { Icon(Icons.Default.ReceiptLong, contentDescription = "Trackers") },
                    label = { Text("My Orders", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CoolBluePrimary,
                        selectedTextColor = CoolBluePrimary
                    ),
                    modifier = Modifier.testTag("tab_orders")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> DashboardScreen(
                    appointments = appointments,
                    parts = parts,
                    featuredParts = featuredParts,
                    reservations = reservations,
                    spareParts = spareParts,
                    onNavigateTab = { tab -> viewModel.setTab(tab) },
                    onBookAcClick = { viewModel.openBookingModal() },
                    onPartClick = { part -> viewModel.openPartReservationModal(part) },
                    onOpenWebPreview = { url -> viewModel.openWebPreview(url) }
                )

                1 -> CoolWavesScreen(
                    onBookService = { service -> viewModel.openBookingModal(service) },
                    onOpenWebPreview = { url -> viewModel.openWebPreview(url) }
                )

                2 -> ImranMotorsScreen(
                    parts = filteredParts,
                    searchQuery = searchQuery,
                    onSearchChange = { q -> viewModel.setSearchQuery(q) },
                    selectedCarMake = selectedCarMake,
                    onCarMakeSelect = { m -> viewModel.setSelectedCarMake(m) },
                    selectedCategory = selectedCategory,
                    onCategorySelect = { c -> viewModel.setSelectedCategory(c) },
                    onPartReserveClick = { part -> viewModel.openPartReservationModal(part) },
                    onEditPart = { part -> viewModel.openEditPartModal(part) },
                    onDeletePart = { id -> viewModel.deletePart(id) },
                    onOpenWebPreview = { url -> viewModel.openWebPreview(url) }
                )

                3 -> LocatorScreen(
                    onOpenWebPreview = { url -> viewModel.openWebPreview(url) }
                )

                4 -> BookingsAndOrdersScreen(
                    appointments = appointments,
                    reservations = reservations,
                    onUpdateAppointmentStatus = { appt, status -> viewModel.updateAppointmentStatus(appt, status) },
                    onDeleteAppointment = { id -> viewModel.deleteAppointment(id) },
                    onEditAppointment = { appt -> viewModel.openEditAppointmentModal(appt) },
                    onUpdateReservationStatus = { res, status -> viewModel.updateReservationStatus(res, status) },
                    onDeleteReservation = { id -> viewModel.deleteReservation(id) },
                    onBookAcClick = { viewModel.openBookingModal() }
                )
            }
        }
    }

    // Modal Dialogs
    if (showBookingModal) {
        BookingDialog(
            onDismiss = { viewModel.closeBookingModal() },
            onConfirm = { name, phone, make, model, year, plate, service, location, date, time, notes ->
                viewModel.bookAppointment(name, phone, make, model, year, plate, service, location, date, time, notes)
            }
        )
    }

    selectedPartForReservation?.let { part ->
        PartReservationDialog(
            part = part,
            onDismiss = { viewModel.closePartReservationModal() },
            onConfirm = { name, phone, quantity, requestType, date, notes ->
                viewModel.reservePart(part, name, phone, quantity, requestType, date, notes)
            }
        )
    }

    appointmentToEdit?.let { appt ->
        EditAppointmentDialog(
            appointment = appt,
            onDismiss = { viewModel.closeEditAppointmentModal() },
            onConfirm = { updated ->
                viewModel.saveAppointmentEdit(updated)
            }
        )
    }

    partToEdit?.let { part ->
        EditPartDialog(
            part = part,
            onDismiss = { viewModel.closeEditPartModal() },
            onConfirm = { updated ->
                viewModel.savePartEdit(updated)
            }
        )
    }

    webPreviewUrl?.let { url ->
        WebLinkModal(
            url = url,
            title = if (url.contains("coolwaves")) "Cool Waves Smart Car AC Portal" else "Google Maps Locator",
            onDismiss = { viewModel.closeWebPreview() }
        )
    }
}
