package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.BilingualUi
import com.example.data.model.PlaceCategory
import com.example.data.model.RegionType
import com.example.data.model.StateRegion
import com.example.data.model.TouristPlace
import com.example.ui.components.DestinationCard
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.categoryIcon
import com.example.ui.theme.LocalYatraColors
import com.example.ui.theme.categoryColor
import com.example.ui.viewmodel.YatraUiState

@Composable
fun StatePlacesScreen(
    stateRegion: StateRegion,
    statePlaces: List<TouristPlace>,
    uiState: YatraUiState,
    onBack: () -> Unit,
    onToggleLanguage: () -> Unit,
    onPlaceClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRequestHeroPhoto: (TouristPlace) -> Unit,
    modifier: Modifier = Modifier
) {
    val language = uiState.language
    val yatraColors = LocalYatraColors.current
    var selectedCategory by remember(stateRegion.id) { mutableStateOf<PlaceCategory?>(null) }

    val availableCategories = remember(statePlaces) {
        PlaceCategory.entries.filter { cat -> statePlaces.any { it.category == cat } }
    }

    val filteredPlaces = remember(statePlaces, selectedCategory) {
        if (selectedCategory == null) statePlaces
        else statePlaces.filter { it.category == selectedCategory }
    }

    val groupedByCategory = remember(filteredPlaces) {
        PlaceCategory.entries
            .mapNotNull { category ->
                val list = filteredPlaces.filter { it.category == category }
                if (list.isEmpty()) null else category to list
            }
    }

    val regionTypeLabel = when (stateRegion.type) {
        RegionType.STATE -> BilingualUi.stateBadge.get(language)
        RegionType.UNION_TERRITORY -> BilingualUi.unionTerritoryBadge.get(language)
        RegionType.PROVINCE -> BilingualUi.provinceBadge.get(language)
        RegionType.REGION -> BilingualUi.regionBadge.get(language)
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val isWide = maxWidth >= 680.dp

        LazyColumn(
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            // Gradient Header Banner for the State / UT
            item(key = "state_header") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                        .background(yatraColors.heroGradient)
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            IconButton(
                                onClick = onBack,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.16f))
                                    .testTag("state_back_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = stringResource(R.string.cd_back),
                                    tint = Color.White
                                )
                            }

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.White.copy(alpha = 0.18f)
                                ) {
                                    Text(
                                        text = "${statePlaces.size} ${BilingualUi.placesCount.get(language)}",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                                LanguageTogglePill(
                                    language = language,
                                    onToggle = onToggleLanguage,
                                    onDarkSurface = true
                                )
                            }
                        }

                        Spacer(Modifier.height(14.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.tertiary
                            ) {
                                Text(
                                    text = regionTypeLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.18f)
                            ) {
                                Text(
                                    text = stateRegion.country.label.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = stateRegion.name.get(language),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = BilingualUi.statePlacesSubtitle.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.86f)
                        )
                    }
                }
            }

            // Category Filter Chips (All + every category in this state)
            item(key = "state_category_filters") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item(key = "cat_all") {
                        val allSelected = selectedCategory == null
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (allSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                1.dp,
                                if (allSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.28f)
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { selectedCategory = null }
                                .testTag("state_cat_all")
                        ) {
                            Text(
                                text = "${BilingualUi.allCategoriesLabel.get(language)} (${statePlaces.size})",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = if (allSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                            )
                        }
                    }

                    items(availableCategories, key = { it.id }) { category ->
                        val isSelected = selectedCategory == category
                        val catColor = categoryColor(category)
                        val count = statePlaces.count { it.category == category }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) catColor else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) catColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.28f)
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable {
                                    selectedCategory = if (isSelected) null else category
                                }
                                .testTag("state_cat_${category.id}")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Icon(
                                    imageVector = categoryIcon(category),
                                    contentDescription = null,
                                    tint = if (isSelected) Color.White else catColor,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "${category.label.get(language)} ($count)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            if (groupedByCategory.isEmpty()) {
                item(key = "state_empty") {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Explore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = BilingualUi.noResultsTitle.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            } else {
                groupedByCategory.forEach { (category, categoryPlaces) ->
                    val catColor = categoryColor(category)
                    item(key = "group_header_${category.id}") {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 4.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = catColor.copy(alpha = 0.16f)
                            ) {
                                Icon(
                                    imageVector = categoryIcon(category),
                                    contentDescription = null,
                                    tint = catColor,
                                    modifier = Modifier
                                        .padding(7.dp)
                                        .size(18.dp)
                                )
                            }
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = category.label.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = categoryPlaces.size.toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    val rows = if (isWide) categoryPlaces.chunked(2) else categoryPlaces.map { listOf(it) }
                    items(
                        items = rows,
                        key = { row -> "${category.id}_${row.joinToString("_") { it.id }}" }
                    ) { rowPlaces ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp)
                        ) {
                            rowPlaces.forEach { place ->
                                DestinationCard(
                                    place = place,
                                    language = language,
                                    isFavorite = uiState.favoriteIds.contains(place.id),
                                    distanceKm = uiState.distanceKmFor(place),
                                    heroPhotoUrl = uiState.placePhotos[place.id]?.firstOrNull()?.url,
                                    onRequestHeroPhoto = { onRequestHeroPhoto(place) },
                                    onClick = { onPlaceClick(place.id) },
                                    onToggleFavorite = { onToggleFavorite(place.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (isWide && rowPlaces.size == 1) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}
