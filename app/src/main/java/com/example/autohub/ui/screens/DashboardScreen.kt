package com.example.autohub.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.autohub.data.AppointmentEntity
import com.example.autohub.data.PartEntity
import com.example.autohub.data.PartReservationEntity
import com.example.autohub.data.SparePart
import com.example.autohub.ui.components.HeaderBannerCard
import com.example.autohub.ui.components.LocationCard
import com.example.autohub.ui.components.StatusChip
import com.example.ui.theme.CoolBlueContainer
import com.example.ui.theme.CoolBluePrimary
import com.example.ui.theme.MotorAmberContainer
import com.example.ui.theme.MotorAmberPrimary

@Composable
fun DashboardScreen(
    appointments: List<AppointmentEntity>,
    parts: List<PartEntity>,
    featuredParts: List<PartEntity>,
    reservations: List<PartReservationEntity>,
    spareParts: List<SparePart> = emptyList(),
    onNavigateTab: (Int) -> Unit,
    onBookAcClick: () -> Unit,
    onPartClick: (PartEntity) -> Unit,
    onOpenWebPreview: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Calculate pending appointments
    val pendingAppointmentsCount = appointments.count { appt ->
        appt.status.equals("Pending", ignoreCase = true) ||
        appt.status.equals("Confirmed", ignoreCase = true) ||
        appt.status.equals("In Workshop", ignoreCase = true)
    }

    // Calculate low stock count across spare parts and main parts inventory (<= 3 or <= 10)
    val lowStockMainParts = parts.count { it.stockQuantity in 1..3 }
    val outOfStockMainParts = parts.count { it.stockQuantity == 0 }
    val lowStockSpareParts = spareParts.count { it.quantity in 1..10 }
    val outOfStockSpareParts = spareParts.count { it.quantity == 0 }
    val totalLowStockCount = lowStockMainParts + outOfStockMainParts + lowStockSpareParts + outOfStockSpareParts

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome Banner
        item {
            HeaderBannerCard(
                title = "Cool Waves & Imran Auto Hub",
                subtitle = "Smart Car AC Repair & Old Motors Spare Parts Inventory Locator",
                badgeText = "UNIFIED AUTO PORTAL",
                imageRes = R.drawable.img_cool_waves_banner_1785183943552,
                primaryButtonText = "Book AC Service",
                onPrimaryClick = onBookAcClick,
                secondaryButtonText = "Cool Waves Web",
                onSecondaryClick = { onOpenWebPreview("https://coolwaves.netlify.app/") },
                isCoolWaves = true
            )
        }

        // Metrics Summary Section
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "System Summary & Key Metrics",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Row 1: Pending Appointments & Low Stock Spare Parts Summary Cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Summary Card 1: Total Pending Appointments
                    MetricCard(
                        title = "Pending AC Bookings",
                        value = "$pendingAppointmentsCount",
                        subtitle = "${appointments.size} Total Appointments",
                        icon = Icons.Default.Schedule,
                        accentColor = CoolBluePrimary,
                        containerColor = CoolBlueContainer,
                        onClick = { onNavigateTab(4) },
                        modifier = Modifier.weight(1f)
                    )

                    // Summary Card 2: Total Count of Low-Stock Spare Parts
                    MetricCard(
                        title = "Low-Stock Spare Parts",
                        value = "$totalLowStockCount",
                        subtitle = if (totalLowStockCount > 0) "$totalLowStockCount Items Alert" else "Stock Healthy",
                        icon = Icons.Default.Warning,
                        accentColor = if (totalLowStockCount > 0) Color(0xFFDC2626) else Color(0xFF10B981),
                        containerColor = if (totalLowStockCount > 0) Color(0xFFFEE2E2) else Color(0xFFD1FAE5),
                        onClick = { onNavigateTab(2) },
                        modifier = Modifier.weight(1f)
                    )
                }

                // Row 2: Part Reservations & Total Inventory
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Summary Card 3: Part Inquiries / Reservations
                    MetricCard(
                        title = "Part Orders",
                        value = "${reservations.size}",
                        subtitle = "Active Reservations",
                        icon = Icons.Default.ShoppingBag,
                        accentColor = MotorAmberPrimary,
                        containerColor = MotorAmberContainer,
                        onClick = { onNavigateTab(4) },
                        modifier = Modifier.weight(1f)
                    )

                    // Summary Card 4: Total Spare Parts Catalog Count
                    MetricCard(
                        title = "Parts Catalog",
                        value = "${parts.size + spareParts.size}",
                        subtitle = "Total Stocked Items",
                        icon = Icons.Default.Inventory,
                        accentColor = Color(0xFF10B981),
                        containerColor = Color(0xFFD1FAE5),
                        onClick = { onNavigateTab(2) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Low Stock Detailed Alert Banner (if low stock exists)
        if (totalLowStockCount > 0) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateTab(2) },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)),
                    border = BorderStroke(1.dp, Color(0xFFFCA5A5))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFFEE2E2)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Low Stock Alert",
                                tint = Color(0xFFDC2626),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Low Stock Alert: $totalLowStockCount Spare Parts",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = Color(0xFF991B1B)
                            )
                            Text(
                                text = "Some auto components have 3 or fewer items remaining in inventory. Tap to view Imran Motors stock.",
                                fontSize = 11.sp,
                                color = Color(0xFF7F1D1D)
                            )
                        }
                    }
                }
            }
        }

        // Quick Shortcut Hub
        item {
            Text(
                text = "Quick Auto Services",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ShortcutTile(
                    title = "AC Repair",
                    icon = Icons.Default.AcUnit,
                    bgColor = CoolBluePrimary,
                    onClick = { onNavigateTab(1) },
                    modifier = Modifier.weight(1f)
                )
                ShortcutTile(
                    title = "Spare Parts",
                    icon = Icons.Default.Build,
                    bgColor = MotorAmberPrimary,
                    onClick = { onNavigateTab(2) },
                    modifier = Modifier.weight(1f)
                )
                ShortcutTile(
                    title = "Locators",
                    icon = Icons.Default.LocationOn,
                    bgColor = Color(0xFF0284C7),
                    onClick = { onNavigateTab(3) },
                    modifier = Modifier.weight(1f)
                )
                ShortcutTile(
                    title = "Web Portal",
                    icon = Icons.Default.Language,
                    bgColor = Color(0xFF6366F1),
                    onClick = { onOpenWebPreview("https://coolwaves.netlify.app/") },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Featured Spare Parts Section (Imran Old Motors)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Imran Old Motors - Featured Parts",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Tested pre-owned & refurbished spare parts",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Text(
                    text = "View All",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MotorAmberPrimary,
                    modifier = Modifier.clickable { onNavigateTab(2) }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(featuredParts) { part ->
                    FeaturedPartCard(part = part, onClick = { onPartClick(part) })
                }
            }
        }

        // Locators Highlight Card
        item {
            Text(
                text = "Store & Workshop Locators",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                LocationCard(
                    businessName = "Cool Waves Smart Car AC Services",
                    subtitle = "Car AC Repair, Gas Top-Up & Cooling Diagnostics",
                    address = "Cool Waves Main Workshop, Al Quoz Auto Hub / Dubai",
                    hours = "Sat - Thu: 08:00 AM - 09:00 PM",
                    phone = "+971501234567",
                    googleShareUrl = "https://share.google/gKZKW1qrjYTNCTS96",
                    websiteUrl = "https://coolwaves.netlify.app/",
                    isCoolWaves = true,
                    onOpenWebPreview = onOpenWebPreview
                )

                LocationCard(
                    businessName = "Imran Old Motors Parts Store",
                    subtitle = "Used Car Parts, Engines & AC Compressors",
                    address = "Imran Old Motors Spare Parts Market, Sharjah / UAE",
                    hours = "Sat - Thu: 08:30 AM - 10:00 PM",
                    phone = "+971524448899",
                    googleShareUrl = "https://share.google/ifejiY52jYrA0IzK6",
                    websiteUrl = null,
                    isCoolWaves = false,
                    onOpenWebPreview = null
                )
            }
        }

        // Active Appointments Preview
        if (appointments.isNotEmpty()) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Upcoming AC Appointments",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "View Trackers",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = CoolBluePrimary,
                        modifier = Modifier.clickable { onNavigateTab(4) }
                    )
                }
            }

            items(appointments.take(2)) { appt ->
                AppointmentRowItem(appointment = appt)
            }
        }
    }
}

@Composable
fun MetricCard(
    title: String,
    value: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accentColor: Color,
    containerColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(containerColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )
            Text(
                text = subtitle,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun ShortcutTile(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    bgColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun FeaturedPartCard(part: PartEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            color = MotorAmberContainer,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = part.carMake,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MotorAmberPrimary
                    )
                }

                Text(
                    text = part.condition,
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = part.partName,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = "${part.carModel} (${part.yearRange})",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "\$${String.format("%.2f", part.price)}",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    color = MotorAmberPrimary
                )

                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(containerColor = MotorAmberPrimary),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(30.dp)
                ) {
                    Text(text = "Reserve", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun AppointmentRowItem(appointment: AppointmentEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(14.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(CoolBlueContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.DirectionsCar,
                    contentDescription = null,
                    tint = CoolBluePrimary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${appointment.vehicleMake} ${appointment.vehicleModel} (${appointment.vehicleYear})",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = appointment.serviceType,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${appointment.date} @ ${appointment.timeSlot}",
                    fontSize = 11.sp,
                    color = CoolBluePrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            StatusChip(status = appointment.status)
        }
    }
}
