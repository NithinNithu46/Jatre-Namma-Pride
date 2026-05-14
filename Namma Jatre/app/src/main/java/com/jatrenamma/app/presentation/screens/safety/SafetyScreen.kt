package com.jatrenamma.app.presentation.screens.safety

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FireTruck
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.jatrenamma.app.domain.model.EmergencyContact
import com.jatrenamma.app.domain.model.ParkingZone
import com.jatrenamma.app.domain.model.SafetyInfo
import com.jatrenamma.app.domain.model.SafetyInfoType
import com.jatrenamma.app.presentation.components.ErrorScreen
import com.jatrenamma.app.presentation.components.FestiveTopBar
import com.jatrenamma.app.presentation.components.LoadingScreen
import com.jatrenamma.app.presentation.theme.FestiveGold
import com.jatrenamma.app.presentation.theme.FestiveGreen
import com.jatrenamma.app.presentation.theme.FestiveGreenLight
import com.jatrenamma.app.presentation.theme.FestiveOrange
import com.jatrenamma.app.presentation.theme.FestiveRed
import com.jatrenamma.app.presentation.theme.FestiveRedLight
import com.jatrenamma.app.presentation.theme.UpcomingBlue

/**
 * Safety & Parking screen — emergency contacts, safety tips, parking zones.
 */
@Composable
fun SafetyScreen(
    navController: NavController,
    viewModel: SafetyViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FestiveTopBar(
            title = "Safety & Parking",
            subtitle = "Stay safe at the fair",
            onBackClick = { navController.popBackStack() }
        )

        when {
            uiState.isLoading -> LoadingScreen("Loading safety info…")
            uiState.error != null -> ErrorScreen(
                message = uiState.error!!,
                onRetry = { viewModel.loadSafetyData() }
            )
            else -> SafetyContent(uiState = uiState)
        }
    }
}

@Composable
private fun SafetyContent(uiState: SafetyUiState) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ── Emergency Banner ──────────────────────────────────────────────
        item {
            EmergencyBanner()
        }

        // ── Emergency Contacts ────────────────────────────────────────────
        item {
            SectionHeader(
                icon = Icons.Default.Call,
                title = "Emergency Contacts",
                iconTint = FestiveRed
            )
        }

        if (uiState.emergencyContacts.isEmpty()) {
            // Fallback static contacts when Firebase is empty
            items(defaultEmergencyContacts()) { contact ->
                EmergencyContactCard(contact = contact)
            }
        } else {
            items(uiState.emergencyContacts, key = { it.id }) { contact ->
                EmergencyContactCard(contact = contact)
            }
        }

        // ── Parking Zones ─────────────────────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(4.dp))
            SectionHeader(
                icon = Icons.Default.LocalParking,
                title = "Parking Zones",
                iconTint = UpcomingBlue
            )
        }

        if (uiState.parkingZones.isEmpty()) {
            items(defaultParkingZones()) { zone ->
                ParkingZoneCard(zone = zone)
            }
        } else {
            items(uiState.parkingZones, key = { it.id }) { zone ->
                ParkingZoneCard(zone = zone)
            }
        }

        // ── Safety Tips ───────────────────────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(4.dp))
            SectionHeader(
                icon = Icons.Default.Shield,
                title = "Safety Guidelines",
                iconTint = FestiveGreen
            )
        }

        if (uiState.safetyInfo.isEmpty()) {
            items(defaultSafetyInfo()) { info ->
                SafetyInfoCard(info = info)
            }
        } else {
            items(uiState.safetyInfo, key = { it.id }) { info ->
                SafetyInfoCard(info = info)
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

// ── Emergency Banner ──────────────────────────────────────────────────────────

@Composable
private fun EmergencyBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.horizontalGradient(listOf(FestiveRed, FestiveRedLight))
            )
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.2f),
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = "Emergency? Call 112",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                Text(
                    text = "National Emergency Number — available 24/7",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

// ── Section Header ────────────────────────────────────────────────────────────

@Composable
private fun SectionHeader(
    icon: ImageVector,
    title: String,
    iconTint: Color
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = iconTint.copy(alpha = 0.12f),
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

// ── Emergency Contact Card ────────────────────────────────────────────────────

@Composable
private fun EmergencyContactCard(contact: EmergencyContact) {
    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Role icon
            Surface(
                shape = CircleShape,
                color = FestiveRed.copy(alpha = 0.1f),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = roleIcon(contact.role),
                        contentDescription = null,
                        tint = FestiveRed,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = contact.name,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = contact.role,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // Call button
            Surface(
                shape = RoundedCornerShape(50),
                color = FestiveGreen.copy(alpha = 0.12f),
                modifier = Modifier.clickable {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${contact.phone}"))
                    context.startActivity(intent)
                }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Call",
                        tint = FestiveGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = contact.phone,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = FestiveGreen
                    )
                }
            }
        }
    }
}

// ── Parking Zone Card ─────────────────────────────────────────────────────────

@Composable
private fun ParkingZoneCard(zone: ParkingZone) {
    val occupancyColor = when {
        zone.occupancyPercent < 0.6f -> FestiveGreen
        zone.occupancyPercent < 0.85f -> FestiveGold
        else -> FestiveRed
    }
    val occupancyLabel = when {
        zone.occupancyPercent < 0.6f -> "Available"
        zone.occupancyPercent < 0.85f -> "Filling Up"
        else -> "Almost Full"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.DirectionsCar,
                        contentDescription = null,
                        tint = UpcomingBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = zone.name,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = zone.vehicleType,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = occupancyColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = occupancyLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = occupancyColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Occupancy progress bar
            LinearProgressIndicator(
                progress = { zone.occupancyPercent.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(50)),
                color = occupancyColor,
                trackColor = occupancyColor.copy(alpha = 0.15f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${zone.availableSpots} spots free",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = occupancyColor
                )
                Text(
                    text = "Capacity: ${zone.capacity}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

            if (zone.directions.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Default.DirectionsCar,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = zone.directions,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

// ── Safety Info Card ──────────────────────────────────────────────────────────

@Composable
private fun SafetyInfoCard(info: SafetyInfo) {
    var expanded by remember { mutableStateOf(false) }
    val (iconTint, bgColor) = safetyTypeColors(info.type)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = bgColor,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = safetyTypeIcon(info.type),
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = info.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = info.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f)
                    )
                }
            }
        }
    }
}

// ── Helpers ───────────────────────────────────────────────────────────────────

private fun roleIcon(role: String): ImageVector = when {
    role.contains("police", ignoreCase = true) ||
    role.contains("security", ignoreCase = true) -> Icons.Default.Security
    role.contains("medical", ignoreCase = true) ||
    role.contains("doctor", ignoreCase = true) ||
    role.contains("ambulance", ignoreCase = true) -> Icons.Default.LocalHospital
    role.contains("fire", ignoreCase = true) -> Icons.Default.FireTruck
    role.contains("crowd", ignoreCase = true) ||
    role.contains("volunteer", ignoreCase = true) -> Icons.Default.Groups
    else -> Icons.Default.Call
}

@Composable
private fun safetyTypeColors(type: SafetyInfoType): Pair<Color, Color> = when (type) {
    SafetyInfoType.MEDICAL -> Pair(FestiveRed, FestiveRed.copy(alpha = 0.12f))
    SafetyInfoType.FIRE -> Pair(FestiveOrange, FestiveOrange.copy(alpha = 0.12f))
    SafetyInfoType.CROWD -> Pair(UpcomingBlue, UpcomingBlue.copy(alpha = 0.12f))
    SafetyInfoType.PARKING -> Pair(FestiveGreen, FestiveGreen.copy(alpha = 0.12f))
    SafetyInfoType.GENERAL -> Pair(FestiveGold, FestiveGold.copy(alpha = 0.12f))
}

private fun safetyTypeIcon(type: SafetyInfoType): ImageVector = when (type) {
    SafetyInfoType.MEDICAL -> Icons.Default.LocalHospital
    SafetyInfoType.FIRE -> Icons.Default.FireTruck
    SafetyInfoType.CROWD -> Icons.Default.Groups
    SafetyInfoType.PARKING -> Icons.Default.LocalParking
    SafetyInfoType.GENERAL -> Icons.Default.Shield
}

// ── Static fallback data (shown when Firebase is empty / offline) ─────────────

private fun defaultEmergencyContacts(): List<EmergencyContact> = listOf(
    EmergencyContact("1", "Police Control Room", "100", "Police"),
    EmergencyContact("2", "Ambulance / Medical", "108", "Medical Emergency"),
    EmergencyContact("3", "Fire Brigade", "101", "Fire Emergency"),
    EmergencyContact("4", "Fair Security Head", "9876543210", "Security"),
    EmergencyContact("5", "First Aid Center", "9876543211", "Medical"),
    EmergencyContact("6", "Lost & Found Desk", "9876543212", "Volunteer")
)

private fun defaultParkingZones(): List<ParkingZone> = listOf(
    ParkingZone("1", "Zone A – North Gate", 500, 210, "Enter from NH-48, turn left at the signal", "Cars & SUVs"),
    ParkingZone("2", "Zone B – South Gate", 300, 285, "Enter from State Highway, near the water tank", "Cars & SUVs"),
    ParkingZone("3", "Zone C – Bike Parking", 1000, 430, "Adjacent to Zone A, follow the blue signs", "Two-Wheelers"),
    ParkingZone("4", "Zone D – Bus Stand", 50, 12, "Near the main entrance, reserved for buses", "Buses & Trucks")
)

private fun defaultSafetyInfo(): List<SafetyInfo> = listOf(
    SafetyInfo(
        id = "1",
        title = "Crowd Safety Tips",
        description = "• Stay with your group at all times\n• Identify a meeting point in case you get separated\n• Avoid pushing or rushing in crowded areas\n• Follow instructions from security personnel\n• Keep children close and hold their hands",
        type = SafetyInfoType.CROWD
    ),
    SafetyInfo(
        id = "2",
        title = "Medical & First Aid",
        description = "• First Aid centers are located at Gate 1, Gate 3, and near the main stage\n• Carry any personal medications you may need\n• Stay hydrated — free water stations are available\n• Report any medical emergency to the nearest volunteer immediately",
        type = SafetyInfoType.MEDICAL
    ),
    SafetyInfo(
        id = "3",
        title = "Fire Safety",
        description = "• Do not light firecrackers inside the fair grounds\n• Fire extinguishers are placed every 50 meters\n• In case of fire, move away calmly and call 101\n• Do not block emergency exits",
        type = SafetyInfoType.FIRE
    ),
    SafetyInfo(
        id = "4",
        title = "Parking Guidelines",
        description = "• Park only in designated zones\n• Do not block emergency vehicle lanes\n• Keep your vehicle keys with you\n• Parking is free for all visitors\n• Overnight parking is not permitted",
        type = SafetyInfoType.PARKING
    ),
    SafetyInfo(
        id = "5",
        title = "General Fair Rules",
        description = "• No alcohol or drugs allowed inside the fair\n• Respect cultural and religious sentiments\n• Do not litter — use the dustbins provided\n• Photography is allowed except in restricted areas\n• Fair timings: 6:00 AM to 11:00 PM",
        type = SafetyInfoType.GENERAL
    )
)
