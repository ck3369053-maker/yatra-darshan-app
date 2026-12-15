package com.example.data.repository

import com.example.data.catalog.IndiaPlacesCatalog
import com.example.data.catalog.SouthAsiaPlacesCatalog
import com.example.data.local.FavoriteDao
import com.example.data.local.FavoritePlaceEntity
import com.example.data.model.TouristPlace
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaceRepository(private val favoriteDao: FavoriteDao) {

    val allPlaces: List<TouristPlace> =
        IndiaPlacesCatalog.places + SouthAsiaPlacesCatalog.places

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
