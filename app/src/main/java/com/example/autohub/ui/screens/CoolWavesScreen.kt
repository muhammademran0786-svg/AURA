package com.example.autohub.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.PrecisionManufacturing
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.autohub.ui.components.HeaderBannerCard
import com.example.autohub.ui.components.LocationCard
import com.example.ui.theme.CoolBlueContainer
import com.example.ui.theme.CoolBluePrimary

data class ServicePackage(
    val title: String,
    val category: String,
    val description: String,
    val priceEst: String,
    val duration: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val highlights: List<String>
)

@Composable
fun CoolWavesScreen(
    onBookService: (String) -> Unit,
    onOpenWebPreview: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val servicePackages = listOf(
        ServicePackage(
            title = "R134a / R1234yf AC Gas Refill & Leak Test",
            category = "Cooling System",
            description = "Complete vacuum pressure recovery, precision refrigerant refill with UV leak detector dye injection.",
            priceEst = "\$65 - \$95",
            duration = "45 Mins",
            icon = Icons.Default.AcUnit,
            highlights = listOf("Vacuum Pressure Test", "PAG Oil Top-Up", "UV Leak Detector")
        ),
        ServicePackage(
            title = "AC Compressor Repair & Clutch Overhaul",
            category = "Mechanical Overhaul",
            description = "Disassembly, replacement of worn bearings, electromagnetic clutch, shaft seal, and bench pressure testing.",
            priceEst = "\$140 - \$220",
            duration = "2.5 Hours",
            icon = Icons.Default.PrecisionManufacturing,
            highlights = listOf("New Clutch & Pulley", "Shaft Seal Upgrade", "6 Months Warranty")
        ),
        ServicePackage(
            title = "Evaporator Cooling Coil Flush & Replace",
            category = "Dashboard & Ducting",
            description = "Deep cleaning or replacement of clogged evaporator coil inside dashboard with zero damage assurance.",
            priceEst = "\$110 - \$180",
            duration = "3 Hours",
            icon = Icons.Default.Build,
            highlights = listOf("Aluminum High-Flow Core", "Dashboard Alignment", "Expansion Valve Clean")
        ),
        ServicePackage(
            title = "Antibacterial Duct Sanitize & HEPA Filter",
            category = "Air Hygiene",
            description = "Ozone duct sterilization removing mold, bacteria, and dust allergens. Includes fresh activated charcoal cabin filter.",
            priceEst = "\$45 - \$60",
            duration = "30 Mins",
            icon = Icons.Default.Shield,
            highlights = listOf("Ozone Sterilization", "Charcoal HEPA Filter", "Musty Odor Elimination")
        ),
        ServicePackage(
            title = "Cool Waves Mobile On-Demand AC Diagnostic",
            category = "Mobile Service Van",
            description = "Certified AC service truck visits your office or residence for on-site diagnostic & climate repair.",
            priceEst = "\$80 - \$130",
            duration = "On-Site",
            icon = Icons.Default.Speed,
            highlights = listOf("At Your Doorstep", "Computerized OBD Diagnostic", "Immediate On-Site Refill")
        )
    )

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onBookService("") },
                containerColor = CoolBluePrimary,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Book AC Service", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 80.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Banner
            item {
                HeaderBannerCard(
                    title = "Cool Waves Smart Car AC Services",
                    subtitle = "Precision Climate Diagnostics, Compressor Overhaul & On-Demand Service",
                    badgeText = "AC SPECIALISTS",
                    imageRes = R.drawable.img_cool_waves_banner_1785183943552,
                    primaryButtonText = "Book Appointment",
                    onPrimaryClick = { onBookService("") },
                    secondaryButtonText = "Launch coolwaves.netlify.app",
                    onSecondaryClick = { onOpenWebPreview("https://coolwaves.netlify.app/") },
                    isCoolWaves = true
                )
            }

            // Web Portal Quick Action Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenWebPreview("https://coolwaves.netlify.app/") },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CoolBlueContainer)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(CoolBluePrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Language,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Cool Waves Web Application",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "https://coolwaves.netlify.app/",
                                fontSize = 12.sp,
                                color = CoolBluePrimary
                            )
                        }

                        Icon(
                            imageVector = Icons.Default.LocalOffer,
                            contentDescription = null,
                            tint = CoolBluePrimary
                        )
                    }
                }
            }

            // Service Packages Title
            item {
                Text(
                    text = "AC Service & Repair Catalog",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // List of Service Packages
            items(servicePackages) { pkg ->
                ServicePackageCard(
                    pkg = pkg,
                    onBookClick = { onBookService(pkg.title) }
                )
            }

            // Locator Card
            item {
                Text(
                    text = "Cool Waves Workshop Locator",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))

                LocationCard(
                    businessName = "Cool Waves Smart Car AC Services & Repair",
                    subtitle = "Main Workshop & Mobile Service Dispatch",
                    address = "Cool Waves Auto Climate Center, Al Quoz Industrial Area, Dubai / UAE",
                    hours = "Saturday - Thursday: 08:00 AM - 09:00 PM",
                    phone = "+971501234567",
                    googleShareUrl = "https://share.google/gKZKW1qrjYTNCTS96",
                    websiteUrl = "https://coolwaves.netlify.app/",
                    isCoolWaves = true,
                    onOpenWebPreview = onOpenWebPreview
                )
            }
        }
    }
}

@Composable
fun ServicePackageCard(pkg: ServicePackage, onBookClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(CoolBlueContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = pkg.icon,
                        contentDescription = null,
                        tint = CoolBluePrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = pkg.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${pkg.category} • Est. Time: ${pkg.duration}",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = pkg.description,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Highlights Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                pkg.highlights.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = CoolBluePrimary,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = tag,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Estimated Cost",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = pkg.priceEst,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = CoolBluePrimary
                    )
                }

                Button(
                    onClick = onBookClick,
                    colors = ButtonDefaults.buttonColors(containerColor = CoolBluePrimary),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = "Book Package", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
