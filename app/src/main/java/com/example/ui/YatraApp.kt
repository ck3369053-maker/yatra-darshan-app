package com.example.ui

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.BilingualUi
import com.example.data.model.LocalizedText
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MapScreen
import com.example.ui.screens.PlaceDetailScreen
import com.example.ui.theme.YatraDarshanTheme
import com.example.ui.viewmodel.YatraViewModel

object YatraRoutes {
    const val HOME = "home"
    const val MAP = "map"
    const val FAVORITES = "favorites"
    const val DETAIL_PATTERN = "place_detail/{placeId}"

    fun detail(placeId: String): String = "place_detail/$placeId"
}

private enum class TopLevelTab(
    val route: String,
    val label: LocalizedText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    HOME(
        route = YatraRoutes.HOME,
        label = BilingualUi.navHome,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_home"
    ),
    MAP(
        route = YatraRoutes.MAP,
        label = BilingualUi.navMap,
        selectedIcon = Icons.Rounded.Map,
        unselectedIcon = Icons.Outlined.Map,
        testTag = "nav_map"
    ),
    FAVORITES(
        route = YatraRoutes.FAVORITES,
        label = BilingualUi.navFavorites,
        selectedIcon = Icons.Rounded.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_favorites"
    )
}

@Composable
fun YatraDarshanApp(
    viewModel: YatraViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: YatraRoutes.HOME
    val isTopLevel = currentRoute in TopLevelTab.entries.map { it.route }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        viewModel.onLocationPermissionResult(granted)
    }

    val requestLocation: () -> Unit = {
        if (uiState.hasLocationPermission) {
            viewModel.refreshLocation()
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            )
        }
    }

    YatraDarshanTheme(
        themeMode = uiState.themeMode,
        language = uiState.language
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 680.dp

            Row(modifier = Modifier.fillMaxSize()) {
                if (useNavRail && isTopLevel) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(navController, tab.route) },
                                icon = {
                                    TabIconWithBadge(
                                        tab = tab,
                                        selected = selected,
                                        favoritesCount = uiState.favoriteIds.size
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label.get(uiState.language),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    bottomBar = {
                        if (!useNavRail && isTopLevel) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 4.dp
                            ) {
                                TopLevelTab.entries.forEach { tab ->
                                    val selected = currentRoute == tab.route
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateToTab(navController, tab.route) },
                                        icon = {
                                            TabIconWithBadge(
                                                tab = tab,
                                                selected = selected,
                                                favoritesCount = uiState.favoriteIds.size
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = tab.label.get(uiState.language),
                                                style = MaterialTheme.typography.labelMedium
                                            )
                                        },
                                        modifier = Modifier.testTag(tab.testTag)
                                    )
                                }
                            }
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = innerPadding.calculateBottomPadding())
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = YatraRoutes.HOME,
                            enterTransition = { fadeIn() },
                            exitTransition = { fadeOut() }
                        ) {
                            composable(YatraRoutes.HOME) {
                                HomeScreen(
                                    uiState = uiState,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onSelectCountry = viewModel::selectCountry,
                                    onSelectCategory = viewModel::selectCategory,
                                    onResetFilters = viewModel::resetHomeFilters,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onToggleTheme = viewModel::cycleThemeMode,
                                    onRequestLocationPermission = requestLocation,
                                    onRefreshLocation = viewModel::refreshLocation,
                                    onPlaceClick = { placeId ->
                                        navController.navigate(YatraRoutes.detail(placeId))
                                    },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onRequestHeroPhoto = viewModel::ensureHeroPhotoLoaded
                                )
                            }

                            composable(YatraRoutes.MAP) {
                                MapScreen(
                                    uiState = uiState,
                                    onSelectPlace = viewModel::selectMapPlace,
                                    onSelectCountry = viewModel::selectMapCountry,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onOpenPlaceDetail = { placeId ->
                                        navController.navigate(YatraRoutes.detail(placeId))
                                    },
                                    onRequestLocation = requestLocation,
                                    onRequestHeroPhoto = viewModel::ensureHeroPhotoLoaded
                                )
                            }

                            composable(YatraRoutes.FAVORITES) {
                                FavoritesScreen(
                                    uiState = uiState,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onPlaceClick = { placeId ->
                                        navController.navigate(YatraRoutes.detail(placeId))
                                    },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onExploreClick = {
                                        navigateToTab(navController, YatraRoutes.HOME)
                                    },
                                    onRequestHeroPhoto = viewModel::ensureHeroPhotoLoaded
                                )
                            }

                            composable(
                                route = YatraRoutes.DETAIL_PATTERN,
                                arguments = listOf(navArgument("placeId") { type = NavType.StringType })
                            ) { entry ->
                                val placeId = entry.arguments?.getString("placeId").orEmpty()
                                val place = viewModel.getPlaceById(placeId)
                                if (place != null) {
                                    PlaceDetailScreen(
                                        place = place,
                                        language = uiState.language,
                                        isFavorite = uiState.favoriteIds.contains(place.id),
                                        distanceKm = uiState.distanceKmFor(place),
                                        hasLocationPermission = uiState.hasLocationPermission,
                                        photos = uiState.placePhotos[place.id].orEmpty(),
                                        isLoadingGallery = uiState.loadingGalleryPlaceIds.contains(place.id),
                                        onRequestFullGallery = { viewModel.ensureFullGalleryLoaded(place) },
                                        onBack = { navController.popBackStack() },
                                        onToggleLanguage = viewModel::toggleLanguage,
                                        onToggleFavorite = { viewModel.toggleFavorite(place.id) },
                                        onRequestLocationPermission = requestLocation
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabIconWithBadge(
    tab: TopLevelTab,
    selected: Boolean,
    favoritesCount: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    if (tab == TopLevelTab.FAVORITES && favoritesCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary
                ) {
                    Text(favoritesCount.toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = null)
        }
    } else {
        Icon(imageVector = icon, contentDescription = null)
    }
}

private fun navigateToTab(navController: NavHostController, route: String) {
    navController.navigate(route) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
