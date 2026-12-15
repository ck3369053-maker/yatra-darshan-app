package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [FavoritePlaceEntity::class, PlacePhotoCacheEntity::class],
    version = 2,
    exportSchema = false
)
abstract class YatraDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
    abstract fun placePhotoCacheDao(): PlacePhotoCacheDao

    companion object {
        @Volatile
        private var INSTANCE: YatraDatabase? = null

        fun getInstance(context: Context): YatraDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    YatraDatabase::class.java,
                    "yatradarshan_db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = false)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
