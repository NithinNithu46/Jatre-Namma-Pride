package com.jatrenamma.app.presentation.screens.lostfound

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.LostFoundStatus
import com.jatrenamma.app.domain.model.LostFoundType
import com.jatrenamma.app.presentation.components.*
import com.jatrenamma.app.presentation.navigation.Screen
import com.jatrenamma.app.presentation.theme.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * Lost & Found list screen.
 */
@Composable
fun LostFoundScreen(
    navController: NavController,
    viewModel: LostFoundViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FestiveTopBar(
            title = "Lost & Found",
            subtitle = "Help reunite people & belongings",
            onBackClick = { navController.popBackStack() },
            actions = {
                IconButton(onClick = { navController.navigate(Screen.ReportLostItem.route) }) {
                    Icon(Icons.Default.Add, contentDescription = "Report", tint = Color.White)
                }
            }
        )

        when {
            uiState.isLoading -> LoadingScreen("Loading reports…")
            uiState.error != null -> ErrorScreen(
                message = uiState.error!!,
                onRetry = { viewModel.loadItems() }
            )
            uiState.items.isEmpty() -> EmptyScreen(
                message = "No reports yet",
                subtitle = "Tap + to report a lost item or person"
            )
            else -> LostFoundList(
                items = uiState.items,
                onMarkResolved = { viewModel.markAsResolved(it) }
            )
        }
    }
}

@Composable
private fun LostFoundList(
    items: List<LostFoundItem>,
    onMarkResolved: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items, key = { it.id }) { item ->
            LostFoundCard(item = item, onMarkResolved = onMarkResolved)
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun LostFoundCard(
    item: LostFoundItem,
    onMarkResolved: (String) -> Unit
) {
    val isActive = item.status == LostFoundStatus.ACTIVE
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) MaterialTheme.colorScheme.surface
            else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            // Image or placeholder
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (item.imageUrl.isNotBlank()) {
                    AsyncImage(
                        model = item.imageUrl,
                        contentDescription = item.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(
                        imageVector = if (item.type == LostFoundType.PERSON)
                            Icons.Default.Person else Icons.Default.Inventory2,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    StatusBadge(
                        text = item.status.displayName,
                        backgroundColor = if (isActive) ActiveOrangeBg else ResolvedGreenBg,
                        textColor = if (isActive) ActiveOrange else ResolvedGreen
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Type badge
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (item.type == LostFoundType.PERSON)
                        Color(0xFFE3F2FD) else Color(0xFFF3E5F5)
                ) {
                    Text(
                        text = if (item.type == LostFoundType.PERSON) "👤 Person" else "📦 Item",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (item.type == LostFoundType.PERSON)
                            UpcomingBlue else FestivePurple,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Phone, contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = item.contactNumber,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = formatDate(item.reportedAt),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                }

                if (isActive) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { onMarkResolved(item.id) },
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(vertical = 4.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = ResolvedGreen
                        ),
                        border = ButtonDefaults.outlinedButtonBorder.copy(
                            brush = androidx.compose.ui.graphics.SolidColor(ResolvedGreen)
                        )
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Mark Resolved", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}

private fun formatDate(date: Date): String =
    SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(date)

// ─────────────────────────────────────────────────────────────────────────────
// Report Lost Item Screen
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Screen to report a new lost item or person.
 */
@Composable
fun ReportLostItemScreen(
    navController: NavController,
    viewModel: LostFoundViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val formState by viewModel.formState.collectAsStateWithLifecycle()

    // Navigate back on success
    LaunchedEffect(uiState.submitSuccess) {
        if (uiState.submitSuccess) {
            viewModel.resetSubmitState()
            navController.popBackStack()
        }
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> viewModel.updateImageUri(uri) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FestiveTopBar(
            title = "Report Lost Item",
            subtitle = "Help others find what's missing",
            onBackClick = { navController.popBackStack() }
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Type selector
                Text(
                    text = "What are you reporting?",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    LostFoundType.values().forEach { type ->
                        val selected = formState.type == type
                        FilterChip(
                            selected = selected,
                            onClick = { viewModel.updateType(type) },
                            label = {
                                Text(
                                    if (type == LostFoundType.PERSON) "👤 Person" else "📦 Item"
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = FestiveOrange,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = formState.title,
                    onValueChange = { viewModel.updateTitle(it) },
                    label = { Text("Title *") },
                    placeholder = { Text("e.g. Lost red wallet, Missing child") },
                    isError = formState.titleError != null,
                    supportingText = formState.titleError?.let { { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            item {
                OutlinedTextField(
                    value = formState.description,
                    onValueChange = { viewModel.updateDescription(it) },
                    label = { Text("Description *") },
                    placeholder = { Text("Describe the item/person in detail…") },
                    isError = formState.descriptionError != null,
                    supportingText = formState.descriptionError?.let { { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )
            }

            item {
                OutlinedTextField(
                    value = formState.lastSeenLocation,
                    onValueChange = { viewModel.updateLocation(it) },
                    label = { Text("Last Seen Location") },
                    placeholder = { Text("e.g. Near main stage, Gate 2") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(Icons.Default.LocationOn, contentDescription = null)
                    },
                    singleLine = true
                )
            }

            item {
                OutlinedTextField(
                    value = formState.contactNumber,
                    onValueChange = { viewModel.updateContact(it) },
                    label = { Text("Contact Number *") },
                    placeholder = { Text("10-digit mobile number") },
                    isError = formState.contactError != null,
                    supportingText = formState.contactError?.let { { Text(it) } },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    leadingIcon = {
                        Icon(Icons.Default.Phone, contentDescription = null)
                    },
                    singleLine = true
                )
            }

            item {
                OutlinedTextField(
                    value = formState.reportedBy,
                    onValueChange = { viewModel.updateReportedBy(it) },
                    label = { Text("Your Name (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(Icons.Default.Person, contentDescription = null)
                    },
                    singleLine = true
                )
            }

            // Image picker
            item {
                Text(
                    text = "Add Photo (optional)",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(
                            2.dp,
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                            RoundedCornerShape(12.dp)
                        )
                        .clickable { imagePickerLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (formState.imageUri != null) {
                        AsyncImage(
                            model = formState.imageUri,
                            contentDescription = "Selected image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        // Remove button
                        IconButton(
                            onClick = { viewModel.updateImageUri(null) },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(4.dp)
                                .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Remove", tint = Color.White)
                        }
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.AddPhotoAlternate,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Tap to add photo",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            // Error message
            if (uiState.submitError != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.errorContainer
                    ) {
                        Text(
                            text = uiState.submitError!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            // Submit button
            item {
                Button(
                    onClick = { viewModel.submitReport() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    enabled = !uiState.isSubmitting,
                    colors = ButtonDefaults.buttonColors(containerColor = FestiveOrange)
                ) {
                    if (uiState.isSubmitting) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(Icons.Default.Send, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Submit Report",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
