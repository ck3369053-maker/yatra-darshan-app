package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.NearMe
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.BilingualUi
import com.example.data.model.Country
import com.example.data.model.TouristPlace
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.PlacePhotoImage
import com.example.ui.components.categoryIcon
import com.example.ui.theme.LocalYatraColors
import com.example.ui.theme.categoryColor
import com.example.ui.viewmodel.YatraUiState
import com.example.util.LocationHelper
import kotlin.math.roundToInt

// Geographic bounding box for South Asia (India, Nepal, Bhutan, Sri Lanka + Andaman)
private const val MIN_LAT = 4.2
private const val MAX_LAT = 36.8
private const val MIN_LNG = 67.0
private const val MAX_LNG = 97.2

private val INDIA_MAINLAND_POLY = listOf(
    35.5 to 74.5, 34.8 to 77.8, 32.5 to 78.6, 30.8 to 79.8, 29.0 to 80.2,
    27.3 to 88.0, 27.6 to 89.0, 27.9 to 91.8, 28.8 to 95.8, 27.2 to 96.8,
    24.5 to 94.6, 22.2 to 92.8, 23.6 to 91.3, 25.2 to 90.0, 26.2 to 89.2,
    22.0 to 88.8, 21.5 to 87.2, 19.6 to 85.4, 17.6 to 83.2, 15.8 to 80.9,
    13.0 to 80.3, 10.3 to 79.8, 8.1 to 77.5, 9.8 to 76.2, 12.8 to 74.8,
    15.4 to 73.8, 19.0 to 72.8, 21.4 to 72.6, 20.8 to 70.5, 22.8 to 68.7,
    24.2 to 68.8, 26.8 to 70.2, 29.8 to 73.7, 32.8 to 74.6, 35.5 to 74.5
)

private val ANDAMAN_ISLANDS_POLY = listOf(
    13.5 to 92.8, 13.0 to 93.1, 11.6 to 92.9, 10.6 to 92.5, 11.5 to 92.4, 13.5 to 92.8
)

private val NEPAL_POLY = listOf(
    30.2 to 80.2, 29.7 to 82.0, 28.7 to 84.5, 27.8 to 86.8, 27.6 to 88.1,
    26.5 to 88.1, 26.6 to 85.4, 27.5 to 83.2, 28.4 to 80.9, 29.0 to 80.1, 30.2 to 80.2
)

private val BHUTAN_POLY = listOf(
    28.2 to 89.0, 28.3 to 90.5, 27.9 to 91.9, 26.8 to 92.0, 26.7 to 90.4,
    26.9 to 88.9, 27.5 to 88.8, 28.2 to 89.0
)

private val SRI_LANKA_POLY = listOf(
    9.8 to 80.1, 9.2 to 80.8, 7.8 to 81.7, 6.2 to 81.5, 5.9 to 80.4,
    6.9 to 79.8, 8.4 to 79.8, 9.8 to 80.1
)

@Composable
fun MapScreen(
    uiState: YatraUiState,
    onSelectPlace: (String?) -> Unit,
    onSelectCountry: (Country?) -> Unit,
    onToggleLanguage: () -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenPlaceDetail: (String) -> Unit,
    onRequestLocation: () -> Unit,
    onRequestHeroPhoto: (TouristPlace) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val language = uiState.language
    val yatraColors = LocalYatraColors.current
    val density = LocalDensity.current

    var zoom by remember { mutableFloatStateOf(1f) }
    var panOffset by remember { mutableStateOf(Offset.Zero) }

    val visiblePlaces = uiState.mapPlaces
    val selectedPlace = remember(uiState.selectedMapPlaceId, visiblePlaces) {
        visiblePlaces.find { it.id == uiState.selectedMapPlaceId }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(yatraColors.mapOcean)
    ) {
        // 1. Interactive Zoomable / Pannable South Asia Vector Map + Pins
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, gestureZoom, _ ->
                        val nextZoom = (zoom * gestureZoom).coerceIn(1f, 4.5f)
                        val maxPanX = (size.width * (nextZoom - 1f)) / 2f
                        val maxPanY = (size.height * (nextZoom - 1f)) / 2f
                        zoom = nextZoom
                        panOffset = Offset(
                            x = (panOffset.x + pan.x).coerceIn(-maxPanX, maxPanX),
                            y = (panOffset.y + pan.y).coerceIn(-maxPanY, maxPanY)
                        )
                    }
                }
        ) {
            val canvasWidthPx = with(density) { maxWidth.toPx() }
            val canvasHeightPx = with(density) { maxHeight.toPx() }
            val mapTopInsetPx = with(density) { 124.dp.toPx() }
            val mapBottomInsetPx = with(density) { 28.dp.toPx() }

            fun project(lat: Double, lng: Double): Offset {
                val usableW = canvasWidthPx * 0.92f
                val usableH = (canvasHeightPx - mapTopInsetPx - mapBottomInsetPx).coerceAtLeast(240f)
                val originX = (canvasWidthPx - usableW) / 2f
                val originY = mapTopInsetPx

                val normX = ((lng - MIN_LNG) / (MAX_LNG - MIN_LNG)).toFloat()
                val normY = ((MAX_LAT - lat) / (MAX_LAT - MIN_LAT)).toFloat()
                val baseX = originX + normX * usableW
                val baseY = originY + normY * usableH

                val centerX = canvasWidthPx / 2f
                val centerY = canvasHeightPx / 2f
                return Offset(
                    x = centerX + (baseX - centerX) * zoom + panOffset.x,
                    y = centerY + (baseY - centerY) * zoom + panOffset.y
                )
            }

            val landColor = yatraColors.mapLand
            val borderColor = yatraColors.mapBorder
            val gridColor = borderColor.copy(alpha = 0.22f)
            val nepalFill = if (yatraColors.isDark) Color(0xFF1D434B) else Color(0xFFE7F5EF)
            val bhutanFill = if (yatraColors.isDark) Color(0xFF234D4A) else Color(0xFFEAF7E8)
            val sriLankaFill = if (yatraColors.isDark) Color(0xFF1A424D) else Color(0xFFE9F4F6)
            val accentPrimary = MaterialTheme.colorScheme.primary

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        interactionSource = null,
                        indication = null,
                        onClick = { onSelectPlace(null) }
                    )
            ) {
                // Graticule grid lines
                for (lat in 10..35 step 5) {
                    val p1 = project(lat.toDouble(), MIN_LNG)
                    val p2 = project(lat.toDouble(), MAX_LNG)
                    drawLine(gridColor, p1, p2, strokeWidth = 1f)
                }
                for (lng in 70..95 step 5) {
                    val p1 = project(MIN_LAT, lng.toDouble())
                    val p2 = project(MAX_LAT, lng.toDouble())
                    drawLine(gridColor, p1, p2, strokeWidth = 1f)
                }

                // Country landmasses
                drawGeoPolygon(INDIA_MAINLAND_POLY, ::project, landColor, borderColor, 2.2f)
                drawGeoPolygon(ANDAMAN_ISLANDS_POLY, ::project, landColor, borderColor, 1.8f)
                drawGeoPolygon(NEPAL_POLY, ::project, nepalFill, borderColor, 2.4f)
                drawGeoPolygon(BHUTAN_POLY, ::project, bhutanFill, borderColor, 2.4f)
                drawGeoPolygon(SRI_LANKA_POLY, ::project, sriLankaFill, borderColor, 2.2f)

                // User live GPS marker (if inside or near South Asia)
                uiState.userLocation?.let { loc ->
                    if (loc.latitude in 3.0..38.0 && loc.longitude in 65.0..99.0) {
                        val userPos = project(loc.latitude, loc.longitude)
                        drawCircle(
                            color = accentPrimary.copy(alpha = 0.22f),
                            radius = 22f,
                            center = userPos
                        )
                        drawCircle(
                            color = Color.White,
                            radius = 10f,
                            center = userPos
                        )
                        drawCircle(
                            color = accentPrimary,
                            radius = 7f,
                            center = userPos
                        )
                    }
                }
            }

            // Subtle country watermarks
            val countryAnchors = listOf(
                Triple(Country.INDIA, 22.3, 78.6),
                Triple(Country.NEPAL, 28.4, 83.9),
                Triple(Country.BHUTAN, 27.4, 90.4),
                Triple(Country.SRI_LANKA, 7.6, 80.7)
            )
            countryAnchors.forEach { (country, lat, lng) ->
                val pos = project(lat, lng)
                Text(
                    text = country.label.get(language).uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.offset {
                        IntOffset((pos.x - 30f).roundToInt(), (pos.y - 10f).roundToInt())
                    }
                )
            }

            // Interactive Destination Pins
            visiblePlaces.forEach { place ->
                val isSelected = place.id == uiState.selectedMapPlaceId
                val pinPos = project(place.latitude, place.longitude)
                val pinColor = categoryColor(place.category)
                val pinScale by animateFloatAsState(
                    targetValue = if (isSelected) 1.38f else 1.0f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessMedium
                    ),
                    label = "pinScale"
                )
                val halfSizePx = with(density) { 14.dp.toPx() }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .offset {
                            IntOffset(
                                x = (pinPos.x - halfSizePx).roundToInt(),
                                y = (pinPos.y - halfSizePx).roundToInt()
                            )
                        }
                        .scale(pinScale)
                        .size(28.dp)
                        .shadow(if (isSelected) 8.dp else 2.dp, CircleShape)
                        .clip(CircleShape)
                        .background(if (isSelected) MaterialTheme.colorScheme.tertiary else pinColor)
                        .clickable { onSelectPlace(place.id) }
                        .testTag("map_pin_${place.id}")
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(23.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = if (isSelected) 0.25f else 0.14f))
                    ) {
                        Icon(
                            imageVector = categoryIcon(place.category),
                            contentDescription = place.name.get(language),
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }

        // 2. Top Floating Header + Country Filter Chips
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .background(yatraColors.heroGradient)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = BilingualUi.mapTitle.get(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = BilingualUi.mapHint.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.84f)
                    )
                }
                Spacer(Modifier.width(8.dp))
                LanguageTogglePill(
                    language = language,
                    onToggle = onToggleLanguage,
                    onDarkSurface = true
                )
            }

            Spacer(Modifier.height(10.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    MapCountryPill(
                        label = "${BilingualUi.allCountries.get(language)} (${uiState.allPlaces.size})",
                        selected = uiState.mapCountryFilter == null,
                        onClick = { onSelectCountry(null) },
                        tag = "map_country_all"
                    )
                }
                items(Country.entries) { country ->
                    val count = uiState.allPlaces.count { it.country == country }
                    MapCountryPill(
                        label = "${country.label.get(language)} ($count)",
                        selected = uiState.mapCountryFilter == country,
                        onClick = { onSelectCountry(country) },
                        tag = "map_country_${country.code.lowercase()}"
                    )
                }
            }
        }

        // 3. Right-side Map Controls (Zoom In, Zoom Out, Reset, GPS)
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 14.dp)
        ) {
            MapControlIconButton(
                icon = Icons.Rounded.Add,
                contentDescription = "Zoom in",
                tag = "map_zoom_in",
                onClick = { zoom = (zoom + 0.6f).coerceAtMost(4.5f) }
            )
            MapControlIconButton(
                icon = Icons.Rounded.Remove,
                contentDescription = "Zoom out",
                tag = "map_zoom_out",
                onClick = {
                    val nextZoom = (zoom - 0.6f).coerceAtLeast(1f)
                    zoom = nextZoom
                    if (nextZoom == 1f) panOffset = Offset.Zero
                }
            )
            MapControlIconButton(
                icon = Icons.Rounded.CenterFocusStrong,
                contentDescription = stringResource(R.string.cd_map_reset),
                tag = "map_reset_button",
                onClick = {
                    zoom = 1f
                    panOffset = Offset.Zero
                }
            )
            MapControlIconButton(
                icon = Icons.Rounded.MyLocation,
                contentDescription = stringResource(R.string.cd_location_refresh),
                tag = "map_gps_button",
                onClick = onRequestLocation
            )
        }

        // 4. Bottom Slide-up Preview Card when a Pin is Tapped
        AnimatedVisibility(
            visible = selectedPlace != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            selectedPlace?.let { place ->
                val heroUrl = uiState.placePhotos[place.id]?.firstOrNull()?.url
                LaunchedEffect(place.id, heroUrl) {
                    if (heroUrl == null) {
                        onRequestHeroPhoto(place)
                    }
                }
                MapPlacePreviewCard(
                    place = place,
                    language = language,
                    isFavorite = uiState.favoriteIds.contains(place.id),
                    distanceKm = uiState.distanceKmFor(place),
                    heroPhotoUrl = heroUrl,
                    onClose = { onSelectPlace(null) },
                    onToggleFavorite = { onToggleFavorite(place.id) },
                    onViewDetails = { onOpenPlaceDetail(place.id) },
                    onNavigate = {
                        LocationHelper.openGoogleMapsDirections(context, place, language)
                    }
                )
            }
        }
    }
}

private fun DrawScope.drawGeoPolygon(
    points: List<Pair<Double, Double>>,
    projector: (Double, Double) -> Offset,
    fillColor: Color,
    strokeColor: Color,
    strokeWidth: Float
) {
    if (points.isEmpty()) return
    val path = Path().apply {
        val first = projector(points.first().first, points.first().second)
        moveTo(first.x, first.y)
        for (i in 1 until points.size) {
            val pt = projector(points[i].first, points[i].second)
            lineTo(pt.x, pt.y)
        }
        close()
    }
    drawPath(path = path, color = fillColor, style = Fill)
    drawPath(
        path = path,
        color = strokeColor,
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

@Composable
private fun MapCountryPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) Color.White else Color.White.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, if (selected) Color.White else Color.White.copy(alpha = 0.30f)),
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = if (selected) MaterialTheme.colorScheme.primary else Color.White,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        )
    }
}

@Composable
private fun MapControlIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = Modifier.size(44.dp)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier.testTag(tag)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun MapPlacePreviewCard(
    place: TouristPlace,
    language: AppLanguage,
    isFavorite: Boolean,
    distanceKm: Int?,
    heroPhotoUrl: String?,
    onClose: () -> Unit,
    onToggleFavorite: () -> Unit,
    onViewDetails: () -> Unit,
    onNavigate: () -> Unit
) {
    val heartColor = LocalYatraColors.current.heartColor
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("map_preview_card")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                PlacePhotoImage(
                    photoUrl = heroPhotoUrl,
                    category = place.category,
                    contentDescription = place.name.get(language),
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = categoryColor(place.category).copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = place.category.label.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = categoryColor(place.category),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        if (distanceKm != null) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.NearMe,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(Modifier.width(3.dp))
                                Text(
                                    text = BilingualUi.distanceShort(distanceKm, language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = place.name.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${place.region.get(language)} · ${place.country.label.get(language)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    IconButton(onClick = onClose, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close preview",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("map_preview_favorite_btn")
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = stringResource(
                                if (isFavorite) R.string.cd_favorite_remove else R.string.cd_favorite_add
                            ),
                            tint = if (isFavorite) heartColor else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = onViewDetails,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("map_view_details_button")
                ) {
                    Text(
                        text = BilingualUi.viewDetails.get(language),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                Button(
                    onClick = onNavigate,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    contentPadding = PaddingValues(vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("map_navigate_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Directions,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = BilingualUi.navigateShort.get(language),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
