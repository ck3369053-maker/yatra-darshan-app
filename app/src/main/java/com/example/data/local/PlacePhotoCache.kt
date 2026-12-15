package com.example.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

@Entity(tableName = "place_photo_cache")
data class PlacePhotoCacheEntity(
    @PrimaryKey val placeId: String,
    val urlsSerialized: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Dao
interface PlacePhotoCacheDao {
    @Query("SELECT * FROM place_photo_cache WHERE placeId = :placeId")
    suspend fun getCachedPhotos(placeId: String): PlacePhotoCacheEntity?

    @Query("SELECT * FROM place_photo_cache")
    suspend fun getAllCachedPhotos(): List<PlacePhotoCacheEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCache(entity: PlacePhotoCacheEntity)
}
