package com.example.util

import android.Manifest
import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import androidx.core.content.ContextCompat
import com.example.data.model.AppLanguage
import com.example.data.model.TouristPlace
import com.example.data.model.UserCoordinates
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

object LocationHelper {

    fun hasLocationPermission(context: Context): Boolean {
        val coarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val fine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        return coarse || fine
    }

    /**
     * Computes great-circle distance in kilometers using the Haversine formula.
     */
    fun calculateDistanceKm(
        originLat: Double,
        originLng: Double,
        destLat: Double,
        destLng: Double
    ): Int {
        val earthRadiusKm = 6371.0
        val dLat = Math.toRadians(destLat - originLat)
        val dLng = Math.toRadians(destLng - originLng)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(originLat)) * cos(Math.toRadians(destLat)) *
            sin(dLng / 2) * sin(dLng / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return (earthRadiusKm * c).roundToInt().coerceAtLeast(1)
    }

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation(
        context: Context,
        onResult: (UserCoordinates?) -> Unit
    ) {
        if (!hasLocationPermission(context)) {
            onResult(null)
            return
        }
        val client = LocationServices.getFusedLocationProviderClient(context)
        client.lastLocation
            .addOnSuccessListener { lastLoc: Location? ->
                if (lastLoc != null) {
                    onResult(UserCoordinates(lastLoc.latitude, lastLoc.longitude))
                } else {
                    val cts = CancellationTokenSource()
                    client.getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, cts.token)
                        .addOnSuccessListener { freshLoc: Location? ->
                            if (freshLoc != null) {
                                onResult(UserCoordinates(freshLoc.latitude, freshLoc.longitude))
                            } else {
                                onResult(null)
                            }
                        }
                        .addOnFailureListener { onResult(null) }
                }
            }
            .addOnFailureListener { onResult(null) }
    }

    fun openGoogleMapsDirections(
        context: Context,
        place: TouristPlace,
        language: AppLanguage
    ) {
        val label = Uri.encode(place.name.get(language))
        val geoUri = Uri.parse(
            "geo:${place.latitude},${place.longitude}?q=${place.latitude},${place.longitude}($label)"
        )
        val mapsIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
            setPackage("com.google.android.apps.maps")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(mapsIntent)
        } catch (_: ActivityNotFoundException) {
            val genericGeoIntent = Intent(Intent.ACTION_VIEW, geoUri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                context.startActivity(genericGeoIntent)
            } catch (_: ActivityNotFoundException) {
                val webUri = Uri.parse(
                    "https://www.google.com/maps/dir/?api=1&destination=${place.latitude},${place.longitude}"
                )
                val browserIntent = Intent(Intent.ACTION_VIEW, webUri).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                runCatching { context.startActivity(browserIntent) }
            }
        }
    }
}
