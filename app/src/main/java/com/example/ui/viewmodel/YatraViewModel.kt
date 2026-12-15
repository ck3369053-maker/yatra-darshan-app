package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.YatraDatabase
import com.example.data.model.AppLanguage
import com.example.data.model.Country
import com.example.data.model.PlaceCategory
import com.example.data.model.ThemeMode
import com.example.data.model.TouristPlace
import com.example.data.model.UserCoordinates
import com.example.data.repository.PlaceRepository
import com.example.util.LocationHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class YatraUiState(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val searchQuery: String = "",
    val selectedCountry: Country? = null,
    val selectedCategory: PlaceCategory? = null,
    val allPlaces: List<TouristPlace> = emptyList(),
    val filteredPlaces: List<TouristPlace> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val favoritePlaces: List<TouristPlace> = emptyList(),
    val userLocation: UserCoordinates? = null,
    val hasLocationPermission: Boolean = false,
    val isLocating: Boolean = false,
    val selectedMapPlaceId: String? = null,
    val mapCountryFilter: Country? = null,
    val mapCategoryFilter: PlaceCategory? = null
) {
    fun distanceKmFor(place: TouristPlace): Int? {
        val loc = userLocation ?: return null
        return LocationHelper.calculateDistanceKm(
            originLat = loc.latitude,
            originLng = loc.longitude,
            destLat = place.latitude,
            destLng = place.longitude
        )
    }

    val mapPlaces: List<TouristPlace>
        get() = allPlaces.filter { place ->
            (mapCountryFilter == null || place.country == mapCountryFilter) &&
                (mapCategoryFilter == null || place.category == mapCategoryFilter)
        }
}

private data class FilterState(
    val searchQuery: String = "",
    val selectedCountry: Country? = null,
    val selectedCategory: PlaceCategory? = null,
    val selectedMapPlaceId: String? = null,
    val mapCountryFilter: Country? = null,
    val mapCategoryFilter: PlaceCategory? = null
)

private data class LocationState(
    val userLocation: UserCoordinates? = null,
    val hasLocationPermission: Boolean = false,
    val isLocating: Boolean = false
)

class YatraViewModel(application: Application) : AndroidViewModel(application) {

    private val database = YatraDatabase.getInstance(application)
    private val placeRepository = PlaceRepository(database.favoriteDao())
    private val preferencesRepository = UserPreferencesRepository(application)

    private val filterState = MutableStateFlow(FilterState())
    private val locationState = MutableStateFlow(
        LocationState(hasLocationPermission = LocationHelper.hasLocationPermission(application))
    )

    val uiState: StateFlow<YatraUiState> = combine(
        preferencesRepository.languageFlow,
        preferencesRepository.themeModeFlow,
        placeRepository.favoritePlaceIds,
        filterState,
        locationState
    ) { language, themeMode, favoriteIds, filters, location ->
        val all = placeRepository.allPlaces
        val query = filters.searchQuery.trim().lowercase()
        val filtered = all.filter { place ->
            val matchesCountry = filters.selectedCountry == null || place.country == filters.selectedCountry
            val matchesCategory = filters.selectedCategory == null || place.category == filters.selectedCategory
            val matchesQuery = query.isEmpty() ||
                place.name.en.lowercase().contains(query) ||
                place.name.hi.lowercase().contains(query) ||
                place.region.en.lowercase().contains(query) ||
                place.region.hi.lowercase().contains(query) ||
                place.country.label.en.lowercase().contains(query) ||
                place.country.label.hi.lowercase().contains(query) ||
                place.category.label.en.lowercase().contains(query) ||
                place.category.label.hi.lowercase().contains(query)
            matchesCountry && matchesCategory && matchesQuery
        }

        val favoritesOrdered = favoriteIds.mapNotNull { id -> all.find { it.id == id } }

        YatraUiState(
            language = language,
            themeMode = themeMode,
            searchQuery = filters.searchQuery,
            selectedCountry = filters.selectedCountry,
            selectedCategory = filters.selectedCategory,
            allPlaces = all,
            filteredPlaces = filtered,
            favoriteIds = favoriteIds,
            favoritePlaces = favoritesOrdered,
            userLocation = location.userLocation,
            hasLocationPermission = location.hasLocationPermission,
            isLocating = location.isLocating,
            selectedMapPlaceId = filters.selectedMapPlaceId,
            mapCountryFilter = filters.mapCountryFilter,
            mapCategoryFilter = filters.mapCategoryFilter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = YatraUiState(
            allPlaces = placeRepository.allPlaces,
            filteredPlaces = placeRepository.allPlaces,
            hasLocationPermission = LocationHelper.hasLocationPermission(application)
        )
    )

    init {
        if (LocationHelper.hasLocationPermission(application)) {
            refreshLocation()
        }
    }

    fun getPlaceById(placeId: String): TouristPlace? = placeRepository.getPlaceById(placeId)

    fun toggleLanguage() {
        val next = uiState.value.language.toggle()
        viewModelScope.launch { preferencesRepository.setLanguage(next) }
    }

    fun cycleThemeMode() {
        val next = uiState.value.themeMode.next()
        viewModelScope.launch { preferencesRepository.setThemeMode(next) }
    }

    fun updateSearchQuery(query: String) {
        filterState.value = filterState.value.copy(searchQuery = query)
    }

    fun selectCountry(country: Country?) {
        filterState.value = filterState.value.copy(selectedCountry = country)
    }

    fun selectCategory(category: PlaceCategory?) {
        val current = filterState.value.selectedCategory
        filterState.value = filterState.value.copy(
            selectedCategory = if (current == category) null else category
        )
    }

    fun resetHomeFilters() {
        filterState.value = filterState.value.copy(
            searchQuery = "",
            selectedCountry = null,
            selectedCategory = null
        )
    }

    fun selectMapPlace(placeId: String?) {
        filterState.value = filterState.value.copy(selectedMapPlaceId = placeId)
    }

    fun selectMapCountry(country: Country?) {
        filterState.value = filterState.value.copy(
            mapCountryFilter = country,
            selectedMapPlaceId = null
        )
    }

    fun selectMapCategory(category: PlaceCategory?) {
        val current = filterState.value.mapCategoryFilter
        filterState.value = filterState.value.copy(
            mapCategoryFilter = if (current == category) null else category,
            selectedMapPlaceId = null
        )
    }

    fun toggleFavorite(placeId: String) {
        val isFav = uiState.value.favoriteIds.contains(placeId)
        viewModelScope.launch {
            placeRepository.toggleFavorite(placeId, isFav)
        }
    }

    fun onLocationPermissionResult(granted: Boolean) {
        locationState.value = locationState.value.copy(hasLocationPermission = granted)
        if (granted) {
            refreshLocation()
        }
    }

    fun refreshLocation() {
        val app = getApplication<Application>()
        if (!LocationHelper.hasLocationPermission(app)) {
            locationState.value = locationState.value.copy(
                hasLocationPermission = false,
                isLocating = false
            )
            return
        }
        locationState.value = locationState.value.copy(
            hasLocationPermission = true,
            isLocating = true
        )
        LocationHelper.fetchCurrentLocation(app) { coords ->
            locationState.value = locationState.value.copy(
                userLocation = coords ?: locationState.value.userLocation,
                isLocating = false
            )
        }
    }
}
