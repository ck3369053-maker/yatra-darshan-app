package com.example.data.repository

import com.example.data.catalog.BhutanPlacesPart1
import com.example.data.catalog.BhutanPlacesPart2
import com.example.data.catalog.IndiaPlacesPart1
import com.example.data.catalog.IndiaPlacesPart2
import com.example.data.catalog.NepalPlacesPart1
import com.example.data.catalog.NepalPlacesPart2
import com.example.data.catalog.SriLankaPlacesPart1
import com.example.data.catalog.SriLankaPlacesPart2
import com.example.data.local.FavoriteDao
import com.example.data.local.FavoritePlaceEntity
import com.example.data.model.TouristPlace
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaceRepository(private val favoriteDao: FavoriteDao) {

    val allPlaces: List<TouristPlace> =
        IndiaPlacesPart1.places +
            IndiaPlacesPart2.places +
            NepalPlacesPart1.places +
            NepalPlacesPart2.places +
            BhutanPlacesPart1.places +
            BhutanPlacesPart2.places +
            SriLankaPlacesPart1.places +
            SriLankaPlacesPart2.places

    val favoritePlaceIds: Flow<Set<String>> = favoriteDao
        .observeFavorites()
        .map { list -> list.mapTo(LinkedHashSet()) { it.placeId } }

    fun getPlaceById(id: String): TouristPlace? = allPlaces.find { it.id == id }

    suspend fun toggleFavorite(placeId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            favoriteDao.removeFavorite(placeId)
        } else {
            favoriteDao.addFavorite(FavoritePlaceEntity(placeId = placeId))
        }
    }
}
