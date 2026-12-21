package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import coil.Coil
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.example.ads.AdMobManager
import com.example.data.media.PlacePhotoService
import com.example.ui.YatraDarshanApp

private object YatraImageLoaderHolder {
    @Volatile
    private var initialized = false

    fun ensureInitialized(context: Context) {
        if (initialized) return
        synchronized(this) {
            if (initialized) return
            val appContext = context.applicationContext
            val imageLoader = ImageLoader.Builder(appContext)
                .okHttpClient { PlacePhotoService.createSharedOkHttpClient() }
                .memoryCache {
                    MemoryCache.Builder(appContext)
                        .maxSizePercent(0.25)
                        .build()
                }
                .diskCache {
                    DiskCache.Builder()
                        .directory(appContext.cacheDir.resolve("yatra_image_cache"))
                        .maxSizeBytes(100L * 1024L * 1024L)
                        .build()
                }
                .respectCacheHeaders(false)
                .crossfade(true)
                .build()
            Coil.setImageLoader(imageLoader)
            initialized = true
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        YatraImageLoaderHolder.ensureInitialized(this)
        AdMobManager.initialize(this)
        enableEdgeToEdge()
        setContent {
            YatraDarshanApp()
        }
    }
}
