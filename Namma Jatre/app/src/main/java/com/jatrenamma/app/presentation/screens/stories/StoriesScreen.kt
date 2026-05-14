package com.jatrenamma.app.presentation.screens.stories

import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.jatrenamma.app.domain.model.CulturalStory
import com.jatrenamma.app.presentation.components.EmptyScreen
import com.jatrenamma.app.presentation.components.ErrorScreen
import com.jatrenamma.app.presentation.components.FestiveTopBar
import com.jatrenamma.app.presentation.components.LoadingScreen
import com.jatrenamma.app.presentation.navigation.Screen
import com.jatrenamma.app.presentation.theme.FestiveGold
import com.jatrenamma.app.presentation.theme.FestiveOrange
import com.jatrenamma.app.presentation.theme.FestivePurple
import com.jatrenamma.app.presentation.theme.FestivePurpleLight

/**
 * Cultural Stories list screen.
 */
@Composable
fun StoriesScreen(
    navController: NavController,
    viewModel: StoriesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        FestiveTopBar(
            title = "Cultural Stories",
            subtitle = "Heritage & traditions of the fair",
            onBackClick = { navController.popBackStack() }
        )

        when {
            uiState.isLoading -> LoadingScreen("Loading stories…")
            uiState.error != null -> ErrorScreen(
                message = uiState.error!!,
                onRetry = { viewModel.loadStories() }
            )
            uiState.stories.isEmpty() -> {
                // Show static fallback stories when Firebase is empty
                StoriesList(
                    stories = defaultStories(),
                    onStoryClick = { story ->
                        navController.navigate(Screen.StoryDetail.createRoute(story.id))
                    }
                )
            }
            else -> StoriesList(
                stories = uiState.stories,
                onStoryClick = { story ->
                    navController.navigate(Screen.StoryDetail.createRoute(story.id))
                }
            )
        }
    }
}

@Composable
private fun StoriesList(
    stories: List<CulturalStory>,
    onStoryClick: (CulturalStory) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Featured story (first item)
        if (stories.isNotEmpty()) {
            item {
                FeaturedStoryCard(
                    story = stories.first(),
                    onClick = { onStoryClick(stories.first()) }
                )
            }
        }

        // Remaining stories
        items(
            items = if (stories.size > 1) stories.drop(1) else emptyList(),
            key = { it.id }
        ) { story ->
            StoryCard(story = story, onClick = { onStoryClick(story) })
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

// ── Featured Story Card ───────────────────────────────────────────────────────

@Composable
private fun FeaturedStoryCard(
    story: CulturalStory,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background image or gradient
            if (story.imageUrl.isNotBlank()) {
                AsyncImage(
                    model = story.imageUrl,
                    contentDescription = story.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(FestivePurple, FestiveOrange)
                            )
                        )
                ) {
                    Text(
                        text = "📖",
                        fontSize = 72.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            // Gradient overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f)),
                            startY = 80f
                        )
                    )
            )

            // Content overlay
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = FestiveGold.copy(alpha = 0.9f)
                ) {
                    Text(
                        text = "✨ Featured",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${story.readTimeMinutes} min read",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    if (story.category.isNotBlank()) {
                        Text(
                            text = "  •  ${story.category}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }
    }
}

// ── Regular Story Card ────────────────────────────────────────────────────────

@Composable
private fun StoryCard(
    story: CulturalStory,
    onClick: () -> Unit
) {
    var bookmarked by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            // Thumbnail
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(listOf(FestivePurple.copy(alpha = 0.7f), FestiveOrange.copy(alpha = 0.7f)))
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (story.imageUrl.isNotBlank()) {
                    AsyncImage(
                        model = story.imageUrl,
                        contentDescription = story.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(text = categoryEmoji(story.category), fontSize = 32.sp)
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
                        text = story.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = { bookmarked = !bookmarked },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = if (bookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Bookmark",
                            tint = if (bookmarked) FestiveOrange else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                if (story.category.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = FestivePurple.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = story.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = FestivePurple,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }

                // Preview text
                Text(
                    text = story.content,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${story.readTimeMinutes} min read",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)
                    )
                }
            }
        }
    }
}

// ── Story Detail Screen ───────────────────────────────────────────────────────

/**
 * Full story detail screen — shows complete story content.
 */
@Composable
fun StoryDetailScreen(
    storyId: String,
    navController: NavController,
    viewModel: StoriesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Load story by ID, or find it in the already-loaded list
    val story = uiState.selectedStory
        ?: uiState.stories.find { it.id == storyId }
        ?: defaultStories().find { it.id == storyId }

    LaunchedEffect(storyId) {
        if (story == null) {
            viewModel.loadStoryById(storyId)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (story == null) {
            FestiveTopBar(
                title = "Story",
                onBackClick = { navController.popBackStack() }
            )
            LoadingScreen("Loading story…")
        } else {
            StoryDetailContent(story = story, onBack = { navController.popBackStack() })
        }
    }
}

@Composable
private fun StoryDetailContent(
    story: CulturalStory,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        // Hero image / header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
            ) {
                if (story.imageUrl.isNotBlank()) {
                    AsyncImage(
                        model = story.imageUrl,
                        contentDescription = story.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(listOf(FestivePurple, FestiveOrange))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = categoryEmoji(story.category),
                            fontSize = 80.sp
                        )
                    }
                }

                // Gradient overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Black.copy(alpha = 0.3f), Color.Transparent),
                                endY = 200f
                            )
                        )
                )

                // Back button
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.35f), RoundedCornerShape(50))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            }
        }

        // Story content
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Category & read time
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (story.category.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = FestivePurple.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = story.category,
                                style = MaterialTheme.typography.labelMedium,
                                color = FestivePurple,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${story.readTimeMinutes} min read",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Title
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Decorative divider
                Box(
                    modifier = Modifier
                        .width(60.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(listOf(FestiveOrange, FestiveGold))
                        )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Story body
                Text(
                    text = story.content,
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 28.sp),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                    modifier = Modifier.animateContentSize()
                )

                Spacer(modifier = Modifier.height(40.dp))

                // Footer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = null,
                        tint = FestiveOrange.copy(alpha = 0.5f),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Jatre-Namma Cultural Archive",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

// ── Helpers ───────────────────────────────────────────────────────────────────

private fun categoryEmoji(category: String): String = when {
    category.contains("temple", ignoreCase = true) ||
    category.contains("religious", ignoreCase = true) -> "🛕"
    category.contains("music", ignoreCase = true) -> "🎵"
    category.contains("dance", ignoreCase = true) -> "💃"
    category.contains("food", ignoreCase = true) -> "🍛"
    category.contains("craft", ignoreCase = true) ||
    category.contains("art", ignoreCase = true) -> "🎨"
    category.contains("history", ignoreCase = true) -> "📜"
    else -> "📖"
}

// ── Static fallback stories ───────────────────────────────────────────────────

private fun defaultStories(): List<CulturalStory> = listOf(
    CulturalStory(
        id = "story_1",
        title = "The Legend of the Village Jatre",
        content = """Every year, as the monsoon retreats and the fields turn golden, the village comes alive with the sound of drums and the fragrance of incense. The Jatre — a sacred fair — is not merely a gathering; it is a living thread connecting generations.

The tradition dates back over three centuries, when the village deity is said to have appeared in a dream to the village elder, asking for a grand celebration in gratitude for a bountiful harvest. Since then, the fair has been held without interruption, surviving droughts, floods, and the passage of time.

The Rathotsava — the chariot procession — is the heart of the Jatre. The deity's idol is placed on an elaborately decorated wooden chariot, pulled by hundreds of devotees through the village streets. The chariot, built fresh each year by the village carpenter, is adorned with marigolds, mango leaves, and silk cloth.

As the chariot moves, the air fills with the sound of nagaswaram and tavil, traditional instruments that have accompanied this procession for centuries. Devotees throw flowers and coconuts, and the streets are carpeted with petals.

The Jatre is also a time for reunion. Families that have moved to cities return to their roots. Old friendships are renewed over shared meals of pongal and payasam. The fair is a reminder that no matter how far one travels, the village always calls you back.""",
        imageUrl = "",
        category = "History",
        readTimeMinutes = 4
    ),
    CulturalStory(
        id = "story_2",
        title = "The Art of Kolam — Drawing with Rice Flour",
        content = """Before the sun rises over the fair grounds, the women of the village are already awake, bent over the earth, drawing intricate patterns with white rice flour. These are kolams — geometric designs that have been passed down from mother to daughter for thousands of years.

A kolam is more than decoration. It is a daily prayer, a welcome to guests, and an offering to the earth. The patterns are drawn freehand, from memory, with a speed and precision that takes years to master.

During the Jatre, the kolams grow larger and more elaborate. Some span the entire width of a doorway; others fill entire courtyards. The designs range from simple dots and lines to complex lotus flowers, peacocks, and geometric mandalas.

The rice flour is also an offering to ants and small creatures — a reminder that all life is sacred. As the day progresses and feet walk over the kolam, it fades, only to be redrawn the next morning. Impermanence is part of its beauty.

Young girls learn kolam from their grandmothers, sitting beside them in the early morning light, their small fingers tracing the patterns in the dust before attempting them in flour. The knowledge is oral and visual, never written — a living tradition carried in the hands and hearts of women.""",
        imageUrl = "",
        category = "Art & Craft",
        readTimeMinutes = 3
    ),
    CulturalStory(
        id = "story_3",
        title = "Yakshagana — The Night Drama",
        content = """As darkness falls over the fair grounds and the stars appear, a different kind of magic begins. The stage is lit with oil lamps, and the sound of chende drums fills the air. Yakshagana — the ancient night drama of Karnataka — is about to begin.

Yakshagana is a unique art form that blends dance, music, dialogue, and elaborate costumes. The performers wear towering headdresses, painted faces, and silk costumes that shimmer in the lamplight. The stories are drawn from the Mahabharata, Ramayana, and Puranas — tales of gods, demons, and heroes.

What makes Yakshagana extraordinary is its improvisational nature. While the songs and basic story are fixed, the dialogue is improvised by the performers, who engage in witty exchanges that can last for hours. The audience participates actively, cheering for heroes and booing villains.

The performance begins at dusk and continues until dawn — an all-night affair that tests the endurance of both performers and audience. Yet no one leaves. The combination of music, dance, and storytelling creates a trance-like atmosphere that holds the crowd spellbound.

The Yakshagana troupe that performs at the Jatre has been doing so for four generations. The lead performer, now in his sixties, learned the art from his father, who learned it from his father before him. The tradition continues, unbroken.""",
        imageUrl = "",
        category = "Performing Arts",
        readTimeMinutes = 4
    ),
    CulturalStory(
        id = "story_4",
        title = "The Flavours of the Fair — Traditional Foods",
        content = """No Jatre is complete without food. The fair grounds are transformed into a vast open-air kitchen, where the air is thick with the aroma of spices, jaggery, and ghee.

The most iconic fair food is the obbattu — a sweet flatbread stuffed with a mixture of chana dal and jaggery, cooked on a griddle with generous amounts of ghee. The preparation is an art form: the dough must be rolled paper-thin without tearing, and the filling must be perfectly balanced between sweet and nutty.

Vendors set up their stalls days before the fair begins, bringing with them recipes that have been in their families for generations. The churumuri seller mixes puffed rice with onions, tomatoes, and a secret spice blend that no one will reveal. The sugarcane juice vendor feeds stalks through a hand-cranked press, producing a sweet, green liquid that is the perfect antidote to the summer heat.

For the children, the fair means one thing: the candy floss seller. Watching the pink sugar transform from a spinning drum into a cloud of sweetness is a kind of magic that never grows old.

But the most important meal of the fair is the community feast — the prasada. Cooked in enormous vessels over wood fires, the rice, sambar, and payasam are served on banana leaves to thousands of people simultaneously. Rich and poor sit side by side, eating the same food. For a few hours, the fair erases all distinctions.""",
        imageUrl = "",
        category = "Food & Culture",
        readTimeMinutes = 3
    ),
    CulturalStory(
        id = "story_5",
        title = "Wrestling at the Jatre — The Ancient Sport",
        content = """In a cleared patch of earth near the edge of the fair grounds, a crowd gathers around a wrestling pit. The soil has been specially prepared — softened with water and mixed with turmeric, which is said to have healing properties. This is the kushti arena, and the wrestlers who compete here are continuing a tradition that is thousands of years old.

The wrestlers, called malla, train year-round for this moment. Their bodies are sculpted by daily exercise, a strict diet, and the discipline of the akhara — the traditional wrestling school. They wake before dawn to practice, eat simple food, and live by a code of conduct that emphasises respect, humility, and dedication.

The matches at the Jatre are not just competitions; they are performances. The wrestlers enter the pit with elaborate rituals — touching the earth, offering prayers, and performing warm-up exercises that are themselves a kind of dance. The crowd watches in respectful silence as the wrestlers circle each other, looking for an opening.

When the match begins, it is a display of strength, technique, and strategy. The goal is to pin the opponent's shoulders to the ground. But the real victory, the wrestlers say, is in the discipline of the training, not the outcome of the match.

The champion of the Jatre wrestling competition receives a silk shawl and a coconut — simple prizes that carry enormous prestige. His name will be remembered in the village for years.""",
        imageUrl = "",
        category = "Sports & Tradition",
        readTimeMinutes = 3
    )
)
