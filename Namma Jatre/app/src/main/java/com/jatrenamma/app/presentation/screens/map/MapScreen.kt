package com.jatrenamma.app.presentation.screens.map

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.jatrenamma.app.domain.model.MapMarkerItem
import com.jatrenamma.app.domain.model.MarkerType
import com.jatrenamma.app.presentation.components.*
import com.jatrenamma.app.presentation.theme.*

/**
 * Map screen — shows fair grounds with categorised markers.
 */
@Composable
fun MapScreen(
    navController: NavController,
    viewModel: MapViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val filteredMarkers by remember(uiState) {
        derivedStateOf { viewModel.filteredMarkers() }
    }

    // Default camera position — centre of fair grounds (update with real coords)
    val fairCenter = LatLng(12.9716, 77.5946)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(fairCenter, 16f)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FestiveTopBar(
            title = "Fair Map",
            subtitle = "Navigate the grounds",
            onBackClick = { navController.popBackStack() }
        )

        // Filter chips
        MarkerFilterRow(
            activeFilter = uiState.activeFilter,
            onFilterSelected = { viewModel.setFilter(it) }
        )

        Box(modifier = Modifier.fillMaxSize()) {
            when {
                uiState.isLoading -> LoadingScreen("Loading map…")
                uiState.error != null -> ErrorScreen(
                    message = uiState.error!!,
                    onRetry = { viewModel.loadMarkers() }
                )
                else -> {
                    // Google Map
                    GoogleMap(
                        modifier = Modifier.fillMaxSize(),
                        cameraPositionState = cameraPositionState,
                        properties = MapProperties(
                            isMyLocationEnabled = false,
                            mapType = MapType.NORMAL
                        ),
                        uiSettings = MapUiSettings(
                            zoomControlsEnabled = true,
                            myLocationButtonEnabled = false,
                            mapToolbarEnabled = false
                        )
                    ) {
                        filteredMarkers.forEach { marker ->
                            FairMarker(
                                marker = marker,
                                isSelected = uiState.selectedMarker?.id == marker.id,
                                onClick = { viewModel.selectMarker(marker) }
                            )
                        }
                    }

                    // Marker detail bottom sheet
                    androidx.compose.animation.AnimatedVisibility(
                        visible = uiState.selectedMarker != null,
                        modifier = Modifier.align(Alignment.BottomCenter),
                        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
                    ) {
                        uiState.selectedMarker?.let { marker ->
                            MarkerDetailCard(
                                marker = marker,
                                onDismiss = { viewModel.selectMarker(null) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MarkerFilterRow(
    activeFilter: MarkerType?,
    onFilterSelected: (MarkerType?) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            FilterChip(
                selected = activeFilter == null,
                onClick = { onFilterSelected(null) },
                label = { Text("All") },
                leadingIcon = { Text("🗺️") }
            )
        }
        items(MarkerType.values()) { type ->
            FilterChip(
                selected = activeFilter == type,
                onClick = { onFilterSelected(type) },
                label = { Text(type.displayName) },
                leadingIcon = { Text(markerEmoji(type)) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = markerColor(type),
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Composable
private fun FairMarker(
    marker: MapMarkerItem,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val hue = when (marker.type) {
        MarkerType.PARKING -> BitmapDescriptorFactory.HUE_AZURE
        MarkerType.FIRST_AID -> BitmapDescriptorFactory.HUE_RED
        MarkerType.FOOD_STALL -> BitmapDescriptorFactory.HUE_ORANGE
        MarkerType.EVENT_LOCATION -> BitmapDescriptorFactory.HUE_YELLOW
        MarkerType.TOILET -> BitmapDescriptorFactory.HUE_CYAN
        MarkerType.ENTRY_GATE -> BitmapDescriptorFactory.HUE_GREEN
        MarkerType.OTHER -> BitmapDescriptorFactory.HUE_VIOLET
    }
    Marker(
        state = MarkerState(position = LatLng(marker.latitude, marker.longitude)),
        title = marker.title,
        snippet = marker.description,
        icon = BitmapDescriptorFactory.defaultMarker(hue),
        onClick = {
            onClick()
            false // return false to show default info window too
        }
    )
}

@Composable
private fun MarkerDetailCard(
    marker: MapMarkerItem,
    onDismiss: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 16.dp, bottomEnd = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = markerColor(marker.type).copy(alpha = 0.15f)
                    ) {
                        Text(
                            text = markerEmoji(marker.type),
                            modifier = Modifier.padding(10.dp),
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = marker.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = markerColor(marker.type).copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = marker.type.displayName,
                                style = MaterialTheme.typography.labelSmall,
                                color = markerColor(marker.type),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Dismiss")
                }
            }

            if (marker.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = marker.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.MyLocation,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "%.4f, %.4f".format(marker.latitude, marker.longitude),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
    }
}

private fun markerEmoji(type: MarkerType): String = when (type) {
    MarkerType.PARKING -> "🅿️"
    MarkerType.FIRST_AID -> "🏥"
    MarkerType.FOOD_STALL -> "🍽️"
    MarkerType.EVENT_LOCATION -> "🎪"
    MarkerType.TOILET -> "🚻"
    MarkerType.ENTRY_GATE -> "🚪"
    MarkerType.OTHER -> "📍"
}

@Composable
private fun markerColor(type: MarkerType): Color = when (type) {
    MarkerType.PARKING -> UpcomingBlue
    MarkerType.FIRST_AID -> FestiveRed
    MarkerType.FOOD_STALL -> FestiveOrange
    MarkerType.EVENT_LOCATION -> FestiveGold
    MarkerType.TOILET -> Color(0xFF00ACC1)
    MarkerType.ENTRY_GATE -> FestiveGreen
    MarkerType.OTHER -> FestivePurple
}
