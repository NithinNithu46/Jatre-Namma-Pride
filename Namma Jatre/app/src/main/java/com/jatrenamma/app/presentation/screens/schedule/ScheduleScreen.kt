package com.jatrenamma.app.presentation.screens.schedule

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.jatrenamma.app.domain.model.Event
import com.jatrenamma.app.domain.model.EventCategory
import com.jatrenamma.app.domain.model.EventStatus
import com.jatrenamma.app.presentation.components.*
import com.jatrenamma.app.presentation.theme.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * Schedule screen — shows all fair events with live status highlighting.
 */
@Composable
fun ScheduleScreen(
    navController: NavController,
    viewModel: ScheduleViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val filteredEvents by remember(uiState) {
        derivedStateOf { viewModel.filteredEvents() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top bar
        FestiveTopBar(
            title = "Live Schedule",
            subtitle = "Real-time event updates",
            onBackClick = { navController.popBackStack() }
        )

        // Ongoing events banner
        AnimatedVisibility(
            visible = uiState.ongoingEvents.isNotEmpty(),
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            OngoingEventsBanner(events = uiState.ongoingEvents)
        }

        // Filter chips
        FilterChipsRow(
            selectedFilter = uiState.selectedFilter,
            onFilterSelected = { viewModel.setFilter(it) },
            counts = mapOf(
                null to uiState.events.size,
                EventStatus.ONGOING to uiState.ongoingEvents.size,
                EventStatus.UPCOMING to uiState.upcomingEvents.size,
                EventStatus.COMPLETED to uiState.completedEvents.size
            )
        )

        // Content
        when {
            uiState.isLoading -> LoadingScreen("Fetching events…")
            uiState.error != null -> ErrorScreen(
                message = uiState.error!!,
                onRetry = { viewModel.loadEvents() }
            )
            filteredEvents.isEmpty() -> EmptyScreen(
                message = "No events found",
                subtitle = "Check back soon for updates"
            )
            else -> EventList(events = filteredEvents)
        }
    }
}

@Composable
private fun OngoingEventsBanner(events: List<Event>) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(listOf(OngoingGreen, Color(0xFF388E3C)))
            )
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            PulsingDot(color = Color.White)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "NOW: ${events.first().title}",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            if (events.size > 1) {
                Text(
                    text = "+${events.size - 1} more",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
private fun FilterChipsRow(
    selectedFilter: EventStatus?,
    onFilterSelected: (EventStatus?) -> Unit,
    counts: Map<EventStatus?, Int>
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            FilterChip(
                selected = selectedFilter == null,
                onClick = { onFilterSelected(null) },
                label = { Text("All (${counts[null] ?: 0})") }
            )
        }
        items(EventStatus.values()) { status ->
            FilterChip(
                selected = selectedFilter == status,
                onClick = { onFilterSelected(status) },
                label = { Text("${status.displayName} (${counts[status] ?: 0})") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = when (status) {
                        EventStatus.ONGOING -> OngoingGreen
                        EventStatus.UPCOMING -> UpcomingBlue
                        EventStatus.COMPLETED -> CompletedGray
                    },
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Composable
private fun EventList(events: List<Event>) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(events, key = { it.id }) { event ->
            EventCard(event = event)
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun EventCard(event: Event) {
    val statusColor = when (event.status) {
        EventStatus.ONGOING -> OngoingGreen
        EventStatus.UPCOMING -> UpcomingBlue
        EventStatus.COMPLETED -> CompletedGray
    }
    val statusBgColor = when (event.status) {
        EventStatus.ONGOING -> OngoingGreenBg
        EventStatus.UPCOMING -> UpcomingBlueBg
        EventStatus.COMPLETED -> CompletedGrayBg
    }
    val borderModifier = if (event.status == EventStatus.ONGOING) {
        Modifier.border(2.dp, OngoingGreen, RoundedCornerShape(16.dp))
    } else Modifier

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .then(borderModifier),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (event.status == EventStatus.ONGOING) 6.dp else 2.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (event.status == EventStatus.ONGOING)
                OngoingGreenBg else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (event.status == EventStatus.ONGOING) {
                            PulsingDot(color = OngoingGreen)
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Text(
                            text = event.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    CategoryChip(category = event.category)
                }
                Spacer(modifier = Modifier.width(8.dp))
                StatusBadge(
                    text = event.status.displayName,
                    backgroundColor = statusBgColor,
                    textColor = statusColor
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Time row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${formatTime(event.startTime)} – ${formatTime(event.endTime)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Location row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = event.location,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            if (event.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = event.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun CategoryChip(category: EventCategory) {
    val (bg, fg) = when (category) {
        EventCategory.RATHOTSAVA -> Pair(Color(0xFFFFF3E0), FestiveOrange)
        EventCategory.WRESTLING -> Pair(Color(0xFFFFEBEE), FestiveRed)
        EventCategory.DRAMA -> Pair(Color(0xFFF3E5F5), FestivePurple)
        EventCategory.MUSIC -> Pair(Color(0xFFE8F5E9), FestiveGreen)
        EventCategory.DANCE -> Pair(Color(0xFFFCE4EC), Color(0xFFE91E63))
        EventCategory.RELIGIOUS -> Pair(Color(0xFFFFF8E1), FestiveGold)
        else -> Pair(Color(0xFFF5F5F5), CompletedGray)
    }
    Surface(
        shape = RoundedCornerShape(50),
        color = bg
    ) {
        Text(
            text = category.displayName,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

private fun formatTime(date: Date): String =
    SimpleDateFormat("hh:mm a", Locale.getDefault()).format(date)
