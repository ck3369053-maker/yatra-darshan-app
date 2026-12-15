package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.BeachAccess
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Forest
import androidx.compose.material.icons.rounded.Landscape
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Museum
import androidx.compose.material.icons.rounded.NearMe
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material.icons.rounded.Water
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.BilingualUi
import com.example.data.model.PlaceCategory
import com.example.data.model.ThemeMode
import com.example.data.model.TouristPlace
import com.example.ui.theme.LocalYatraColors
import com.example.ui.theme.categoryColor

fun categoryIcon(category: PlaceCategory): ImageVector = when (category) {
    PlaceCategory.NATIONAL_PARKS -> Icons.Rounded.Forest
    PlaceCategory.RELIGIOUS_PLACES -> Icons.Rounded.TempleHindu
    PlaceCategory.HILL_STATIONS -> Icons.Rounded.Landscape
    PlaceCategory.BEACHES -> Icons.Rounded.BeachAccess
    PlaceCategory.HISTORICAL_MONUMENTS -> Icons.Rounded.AccountBalance
    PlaceCategory.WATERFALLS -> Icons.Rounded.Water
    PlaceCategory.MUSEUMS -> Icons.Rounded.Museum
}

/**
 * Renders a verified destination photo from Wikimedia/Wikipedia over an atmospheric
 * category-themed scenic backdrop. Never substitutes another landmark photo on error.
 */
@Composable
fun PlacePhotoImage(
    photoUrl: String?,
    category: PlaceCategory,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val baseColor = categoryColor(category)
    val deepColor = Color(
        red = (baseColor.red * 0.42f).coerceIn(0f, 1f),
        green = (baseColor.green * 0.46f).coerceIn(0f, 1f),
        blue = (baseColor.blue * 0.55f).coerceIn(0f, 1f),
        alpha = 1f
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.background(
            Brush.linearGradient(
                colors = listOf(deepColor, baseColor.copy(alpha = 0.85f))
            )
        )
    ) {
        // Subtle stylized topographic horizon behind loading/offline state
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                color = Color.White.copy(alpha = 0.08f),
                radius = w * 0.32f,
                center = Offset(w * 0.82f, h * 0.24f)
            )
            val ridge = Path().apply {
                moveTo(0f, h * 0.78f)
                lineTo(w * 0.28f, h * 0.56f)
                lineTo(w * 0.56f, h * 0.72f)
                lineTo(w * 0.80f, h * 0.48f)
                lineTo(w, h * 0.66f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(path = ridge, color = Color.Black.copy(alpha = 0.16f))
        }

        Icon(
            imageVector = categoryIcon(category),
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.36f),
            modifier = Modifier.size(44.dp)
        )

        if (!photoUrl.isNullOrBlank()) {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(photoUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun LanguageTogglePill(
    language: AppLanguage,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    onDarkSurface: Boolean = true
) {
    val containerColor = if (onDarkSurface) {
        Color.White.copy(alpha = 0.16f)
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val activeBg = if (onDarkSurface) Color.White else MaterialTheme.colorScheme.primary
    val activeText = if (onDarkSurface) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onPrimary
    val inactiveText = if (onDarkSurface) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant

    Surface(
        shape = RoundedCornerShape(50),
        color = containerColor,
        border = BorderStroke(
            width = 1.dp,
            color = if (onDarkSurface) Color.White.copy(alpha = 0.25f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
        ),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onToggle)
            .testTag("language_toggle_button")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(3.dp)
        ) {
            val enSelected = language == AppLanguage.ENGLISH
            val enBg by animateColorAsState(
                targetValue = if (enSelected) activeBg else Color.Transparent,
                label = "enBg"
            )
            val hiBg by animateColorAsState(
                targetValue = if (!enSelected) activeBg else Color.Transparent,
                label = "hiBg"
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(enBg)
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "EN",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (enSelected) activeText else inactiveText
                )
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(hiBg)
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "हिं",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (!enSelected) activeText else inactiveText
                )
            }
        }
    }
}

@Composable
fun ThemeToggleButton(
    themeMode: ThemeMode,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    onDarkSurface: Boolean = true
) {
    val icon = when (themeMode) {
        ThemeMode.SYSTEM -> Icons.Rounded.BrightnessAuto
        ThemeMode.DARK -> Icons.Rounded.DarkMode
        ThemeMode.LIGHT -> Icons.Rounded.LightMode
    }
    val bgColor = if (onDarkSurface) {
        Color.White.copy(alpha = 0.16f)
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val tint = if (onDarkSurface) Color.White else MaterialTheme.colorScheme.onSurface

    IconButton(
        onClick = onToggle,
        modifier = modifier
            .size(44.dp)
            .minimumInteractiveComponentSize()
            .clip(CircleShape)
            .background(bgColor)
            .testTag("theme_toggle_button")
    ) {
        Icon(
            imageVector = icon,
            contentDescription = stringResource(R.string.cd_theme_toggle),
            tint = tint,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun BookmarkHeartButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isFavorite) 1.15f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "heartScale"
    )
    val heartColor = LocalYatraColors.current.heartColor

    Surface(
        shape = CircleShape,
        color = Color.Black.copy(alpha = 0.42f),
        modifier = modifier
            .size(44.dp)
            .minimumInteractiveComponentSize()
    ) {
        IconButton(onClick = onClick) {
            Icon(
                imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = stringResource(
                    if (isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                ),
                tint = if (isFavorite) heartColor else Color.White,
                modifier = Modifier
                    .size(22.dp)
                    .scale(scale)
            )
        }
    }
}

@Composable
fun DestinationCard(
    place: TouristPlace,
    language: AppLanguage,
    isFavorite: Boolean,
    distanceKm: Int?,
    heroPhotoUrl: String?,
    onRequestHeroPhoto: () -> Unit,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier
) {
    val catColor = categoryColor(place.category)

    LaunchedEffect(place.id, heroPhotoUrl) {
        if (heroPhotoUrl == null) {
            onRequestHeroPhoto()
        }
    }

    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.22f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("place_card_${place.id}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
            ) {
                PlacePhotoImage(
                    photoUrl = heroPhotoUrl,
                    category = place.category,
                    contentDescription = place.name.get(language),
                    modifier = Modifier.fillMaxSize()
                )

                // Subtle bottom & top scrim for crisp badge legibility
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.0f to Color.Black.copy(alpha = 0.30f),
                                0.45f to Color.Transparent,
                                1.0f to Color.Black.copy(alpha = 0.70f)
                            )
                        )
                )

                // Top-left Country & Category badge
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = catColor.copy(alpha = 0.92f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = categoryIcon(place.category),
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = place.category.label.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.Black.copy(alpha = 0.50f)
                    ) {
                        Text(
                            text = place.country.label.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                        )
                    }
                }

                // Top-right Favorite heart
                BookmarkHeartButton(
                    isFavorite = isFavorite,
                    onClick = onToggleFavorite,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .testTag("favorite_btn_${place.id}")
                )

                // Bottom overlay: Rating + GPS Distance pill
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.Black.copy(alpha = 0.55f)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(3.dp))
                            Text(
                                text = place.rating.toString(),
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    if (distanceKm != null) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.92f)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.NearMe,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = BilingualUi.distanceShort(distanceKm, language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = place.name.get(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = place.region.get(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = place.tagline.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
