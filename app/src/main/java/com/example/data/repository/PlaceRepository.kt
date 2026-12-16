package com.example.data.repository

import com.example.data.catalog.BhutanMoreRegions
import com.example.data.catalog.BhutanPlacesPart1
import com.example.data.catalog.BhutanPlacesPart2
import com.example.data.catalog.IndiaCentralPlaces
import com.example.data.catalog.IndiaEastPlaces
import com.example.data.catalog.IndiaNorthPlaces
import com.example.data.catalog.IndiaNorthUTsPlaces
import com.example.data.catalog.IndiaNortheastPart1
import com.example.data.catalog.IndiaNortheastPart2
import com.example.data.catalog.IndiaPlacesPart1
import com.example.data.catalog.IndiaPlacesPart2
import com.example.data.catalog.IndiaSouthPart1
import com.example.data.catalog.IndiaSouthPart2
import com.example.data.catalog.IndiaWestPlaces
import com.example.data.catalog.NepalMoreRegions
import com.example.data.catalog.NepalPlacesPart1
import com.example.data.catalog.NepalPlacesPart2
import com.example.data.catalog.SriLankaMoreRegions
import com.example.data.catalog.SriLankaPlacesPart1
import com.example.data.catalog.SriLankaPlacesPart2
import com.example.data.catalog.StateDirectory
import com.example.data.local.FavoriteDao
import com.example.data.local.FavoritePlaceEntity
import com.example.data.model.Country
import com.example.data.model.StateRegion
import com.example.data.model.TouristPlace
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaceRepository(private val favoriteDao: FavoriteDao) {

    val allPlaces: List<TouristPlace> = (
        IndiaPlacesPart1.places +
            IndiaPlacesPart2.places +
            IndiaNorthPlaces.places +
            IndiaNorthUTsPlaces.places +
            IndiaCentralPlaces.places +
            IndiaEastPlaces.places +
            IndiaNortheastPart1.places +
            IndiaNortheastPart2.places +
            IndiaWestPlaces.places +
            IndiaSouthPart1.places +
            IndiaSouthPart2.places +
            NepalPlacesPart1.places +
            NepalPlacesPart2.places +
            NepalMoreRegions.places +
            BhutanPlacesPart1.places +
            BhutanPlacesPart2.places +
            BhutanMoreRegions.places +
            SriLankaPlacesPart1.places +
            SriLankaPlacesPart2.places +
            SriLankaMoreRegions.places
        ).map { place ->
        val resolvedId = StateDirectory.resolveStateId(place)
        if (place.stateId == resolvedId) place else place.copy(stateId = resolvedId)
    }

    private val placesByState: Map<String, List<TouristPlace>> =
        allPlaces.groupBy { StateDirectory.resolveStateId(it) }

    val statePlaceCounts: Map<String, Int> =
        placesByState.mapValues { it.value.size }

    val countryPlaceCounts: Map<Country, Int> =
        allPlaces.groupingBy { it.country }.eachCount()

    val favoritePlaceIds: Flow<Set<String>> = favoriteDao
        .observeFavorites()
        .map { list -> list.mapTo(LinkedHashSet()) { it.placeId } }

    fun getPlaceById(id: String): TouristPlace? = allPlaces.find { it.id == id }

    fun getPlacesForState(stateId: String): List<TouristPlace> =
        placesByState[stateId].orEmpty()

    fun getStatesForCountry(country: Country): List<StateRegion> =
        StateDirectory.getStatesForCountry(country)

    fun getStateById(stateId: String): StateRegion? =
        StateDirectory.getStateById(stateId)

    suspend fun toggleFavorite(placeId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            favoriteDao.removeFavorite(placeId)
        } else {
            favoriteDao.addFavorite(FavoritePlaceEntity(placeId = placeId))
        }
    }
}
