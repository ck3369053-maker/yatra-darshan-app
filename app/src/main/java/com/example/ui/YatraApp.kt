package com.example.ui

import android.Manifest
import android.app.Activity
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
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
import com.example.ads.AdMobManager
import com.example.data.model.BilingualUi
import com.example.data.model.Country
import com.example.data.model.LocalizedText
import com.example.ui.components.ExitRatingDialog
import com.example.ui.components.RateUsDialog
import com.example.ui.components.YatraNavDrawerContent
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MapScreen
import com.example.ui.screens.PlaceDetailScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.StatePlacesScreen
import com.example.ui.theme.YatraDarshanTheme
import com.example.ui.viewmodel.YatraViewModel
import kotlinx.coroutines.launch

object YatraRoutes {
    const val HOME = "home"
    const val MAP = "map"
    const val FAVORITES = "favorites"
    const val DETAIL_PATTERN = "place_detail/{placeId}"
    const val STATE_PLACES_PATTERN = "state_places/{stateId}"
    const val PRIVACY_POLICY = "privacy_policy"

    fun detail(placeId: String): String = "place_detail/$placeId"
    fun statePlaces(stateId: String): String = "state_places/$stateId"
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

    val context = LocalContext.current
    val activity = context as? Activity
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    var drawerSelectedCountry by remember { mutableStateOf<Country?>(null) }
    var showRateUsDialog by remember { mutableStateOf(false) }
    var showExitRateDialog by remember { mutableStateOf(false) }
    var lastBackPressTimeMs by remember { mutableLongStateOf(0L) }

    val openPlaceDetail: (String) -> Unit = { placeId ->
        AdMobManager.onPlaceClicked(activity) {
            navController.navigate(YatraRoutes.detail(placeId))
        }
    }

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
        // Close navigation drawer when back is pressed while open
        BackHandler(enabled = drawerState.isOpen) {
            scope.launch { drawerState.close() }
        }

        // Handle back press on root Home screen -> show Exit Rating Popup + double-back-press exit
        BackHandler(
            enabled = currentRoute == YatraRoutes.HOME &&
                !drawerState.isOpen &&
                !showExitRateDialog &&
                !showRateUsDialog
        ) {
            val now = System.currentTimeMillis()
            if (now - lastBackPressTimeMs <= 2000L) {
                activity?.finish()
            } else {
                lastBackPressTimeMs = now
                Toast.makeText(
                    context,
                    BilingualUi.pressBackAgainToExit.get(uiState.language),
                    Toast.LENGTH_SHORT
                ).show()
                showExitRateDialog = true
            }
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = isTopLevel && currentRoute != YatraRoutes.MAP,
            drawerContent = {
                YatraNavDrawerContent(
                    language = uiState.language,
                    selectedCountry = drawerSelectedCountry,
                    countryPlaceCounts = uiState.countryPlaceCounts,
                    statePlaceCounts = uiState.statePlaceCounts,
                    onSelectCountry = { country ->
                        drawerSelectedCountry = if (drawerSelectedCountry == country) null else country
                    },
                    onSelectState = { stateRegion ->
                        scope.launch { drawerState.close() }
                        navController.navigate(YatraRoutes.statePlaces(stateRegion.id))
                    },
                    onRateUsClick = {
                        scope.launch { drawerState.close() }
                        showRateUsDialog = true
                    },
                    onPrivacyPolicyClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate(YatraRoutes.PRIVACY_POLICY)
                    },
                    onCloseDrawer = {
                        scope.launch { drawerState.close() }
                    }
                )
            }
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
                                        onOpenMenu = {
                                            scope.launch { drawerState.open() }
                                        },
                                        onSearchQueryChange = viewModel::updateSearchQuery,
                                        onSelectCountry = viewModel::selectCountry,
                                        onSelectCategory = viewModel::selectCategory,
                                        onResetFilters = viewModel::resetHomeFilters,
                                        onToggleLanguage = viewModel::toggleLanguage,
                                        onToggleTheme = viewModel::cycleThemeMode,
                                        onRequestLocationPermission = requestLocation,
                                        onRefreshLocation = viewModel::refreshLocation,
                                        onPlaceClick = openPlaceDetail,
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
                                        onOpenPlaceDetail = openPlaceDetail,
                                        onRequestLocation = requestLocation,
                                        onRequestHeroPhoto = viewModel::ensureHeroPhotoLoaded
                                    )
                                }

                                composable(YatraRoutes.FAVORITES) {
                                    FavoritesScreen(
                                        uiState = uiState,
                                        onToggleLanguage = viewModel::toggleLanguage,
                                        onPlaceClick = openPlaceDetail,
                                        onToggleFavorite = viewModel::toggleFavorite,
                                        onExploreClick = {
                                            navigateToTab(navController, YatraRoutes.HOME)
                                        },
                                        onRequestHeroPhoto = viewModel::ensureHeroPhotoLoaded
                                    )
                                }

                                composable(
                                    route = YatraRoutes.STATE_PLACES_PATTERN,
                                    arguments = listOf(navArgument("stateId") { type = NavType.StringType })
                                ) { entry ->
                                    val stateId = entry.arguments?.getString("stateId").orEmpty()
                                    val stateRegion = viewModel.getStateById(stateId)
                                    if (stateRegion != null) {
                                        val statePlaces = viewModel.getPlacesForState(stateId)
                                        StatePlacesScreen(
                                            stateRegion = stateRegion,
                                            statePlaces = statePlaces,
                                            uiState = uiState,
                                            onBack = { navController.popBackStack() },
                                            onToggleLanguage = viewModel::toggleLanguage,
                                            onPlaceClick = openPlaceDetail,
                                            onToggleFavorite = viewModel::toggleFavorite,
                                            onRequestHeroPhoto = viewModel::ensureHeroPhotoLoaded
                                        )
                                    }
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

                                composable(YatraRoutes.PRIVACY_POLICY) {
                                    PrivacyPolicyScreen(
                                        language = uiState.language,
                                        onBack = { navController.popBackStack() }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showRateUsDialog) {
            RateUsDialog(
                language = uiState.language,
                onDismiss = { showRateUsDialog = false }
            )
        }

        if (showExitRateDialog) {
            ExitRatingDialog(
                language = uiState.language,
                onRateNow = {
                    showExitRateDialog = false
                    showRateUsDialog = true
                },
                onLater = {
                    showExitRateDialog = false
                },
                onDoubleBackExit = {
                    val now = System.currentTimeMillis()
                    if (now - lastBackPressTimeMs <= 2000L) {
                        showExitRateDialog = false
                        activity?.finish()
                    } else {
                        showExitRateDialog = false
                    }
                }
            )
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
