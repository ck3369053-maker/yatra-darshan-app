package com.example.data.model

import androidx.annotation.DrawableRes

enum class AppLanguage(val code: String) {
    ENGLISH("en"),
    HINDI("hi");

    fun toggle(): AppLanguage = if (this == ENGLISH) HINDI else ENGLISH
}

enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    fun next(): ThemeMode = when (this) {
        SYSTEM -> DARK
        DARK -> LIGHT
        LIGHT -> SYSTEM
    }
}

data class LocalizedText(
    val en: String,
    val hi: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.ENGLISH -> en
        AppLanguage.HINDI -> hi
    }
}

enum class Country(
    val code: String,
    val label: LocalizedText,
    val badge: String
) {
    INDIA("IN", LocalizedText("India", "भारत"), "IN"),
    NEPAL("NP", LocalizedText("Nepal", "नेपाल"), "NP"),
    BHUTAN("BT", LocalizedText("Bhutan", "भूटान"), "BT"),
    SRI_LANKA("LK", LocalizedText("Sri Lanka", "श्रीलंका"), "LK")
}

enum class PlaceCategory(
    val id: String,
    val label: LocalizedText
) {
    NATIONAL_PARKS("national_parks", LocalizedText("National Parks", "राष्ट्रीय उद्यान")),
    RELIGIOUS_PLACES("religious_places", LocalizedText("Religious Places", "धार्मिक स्थल")),
    HILL_STATIONS("hill_stations", LocalizedText("Hill Stations", "हिल स्टेशन")),
    BEACHES("beaches", LocalizedText("Beaches", "समुद्र तट")),
    HISTORICAL_MONUMENTS("historical_monuments", LocalizedText("Historical Monuments", "ऐतिहासिक स्मारक")),
    WATERFALLS("waterfalls", LocalizedText("Waterfalls", "जलप्रपात")),
    MUSEUMS("museums", LocalizedText("Museums", "संग्रहालय"))
}

data class HowToReach(
    val train: LocalizedText,
    val flight: LocalizedText,
    val bus: LocalizedText
)

data class GalleryItem(
    @DrawableRes val fallbackDrawable: Int,
    val remoteUrl: String,
    val caption: LocalizedText
)

data class TouristPlace(
    val id: String,
    val country: Country,
    val category: PlaceCategory,
    val name: LocalizedText,
    val region: LocalizedText,
    val tagline: LocalizedText,
    val description: LocalizedText,
    val history: LocalizedText,
    val bestTimeToVisit: LocalizedText,
    val timings: LocalizedText,
    val entryFee: LocalizedText,
    val howToReach: HowToReach,
    val nearbyAttractions: List<LocalizedText>,
    val latitude: Double,
    val longitude: Double,
    val rating: Double,
    @DrawableRes val heroDrawable: Int,
    val gallery: List<GalleryItem>
)

data class UserCoordinates(
    val latitude: Double,
    val longitude: Double
)

object BilingualUi {
    val appTitle = LocalizedText("YatraDarshan", "यात्रादर्शन")
    val appSubtitle = LocalizedText(
        "Discover sacred heritage & natural wonders of South Asia",
        "दक्षिण एशिया की पावन धरोहर और प्राकृतिक सौंदर्य की खोज करें"
    )
    val navHome = LocalizedText("Home", "होम")
    val navMap = LocalizedText("Map", "मानचित्र")
    val navFavorites = LocalizedText("Favorites", "पसंदीदा")

    val allCountries = LocalizedText("All", "सभी")
    val allCategories = LocalizedText("All Categories", "सभी श्रेणियाँ")
    val searchPlaceholder = LocalizedText(
        "Search place, state, or country...",
        "स्थान, राज्य या देश खोजें..."
    )
    val placesCount = LocalizedText("destinations", "पर्यटन स्थल")
    val clearFilters = LocalizedText("Reset Filters", "फ़िल्टर हटाएँ")

    val enableGpsTitle = LocalizedText(
        "See live distance to every destination",
        "हर स्थान की सटीक दूरी जानें"
    )
    val enableGpsSubtitle = LocalizedText(
        "Enable location to show how far each place is from you",
        "अपने वर्तमान स्थान से दूरी देखने के लिए लोकेशन चालू करें"
    )
    val enableGpsAction = LocalizedText("Enable GPS", "GPS चालू करें")
    val gpsActiveLabel = LocalizedText("GPS Active", "GPS सक्रिय")
    val gpsLocating = LocalizedText("Locating...", "स्थान खोजा जा रहा है...")

    fun distanceAway(km: Int, language: AppLanguage): String {
        return when (language) {
            AppLanguage.ENGLISH -> "You are ${formatNumber(km)} km away"
            AppLanguage.HINDI -> "आपसे ${formatNumber(km)} किमी दूर"
        }
    }

    fun distanceShort(km: Int, language: AppLanguage): String {
        return when (language) {
            AppLanguage.ENGLISH -> "${formatNumber(km)} km away"
            AppLanguage.HINDI -> "${formatNumber(km)} किमी दूर"
        }
    }

    private fun formatNumber(value: Int): String =
        java.text.NumberFormat.getIntegerInstance().format(value)

    // Detail screen labels
    val aboutSection = LocalizedText("About This Place", "इस स्थान के बारे में")
    val historySection = LocalizedText("History & Heritage", "इतिहास और विरासत")
    val bestTimeLabel = LocalizedText("Best Time", "सर्वोत्तम समय")
    val timingsLabel = LocalizedText("Timings", "खुलने का समय")
    val entryFeeLabel = LocalizedText("Entry Fee", "प्रवेश शुल्क")
    val howToReachSection = LocalizedText("How to Reach", "यहाँ कैसे पहुँचें")
    val byTrainLabel = LocalizedText("By Train", "रेल मार्ग")
    val byFlightLabel = LocalizedText("By Flight", "हवाई मार्ग")
    val byBusLabel = LocalizedText("By Bus / Road", "बस / सड़क मार्ग")
    val nearbySection = LocalizedText("Nearby Attractions", "आसपास के आकर्षण")
    val getDirections = LocalizedText("Get Directions in Google Maps", "Google Maps से रास्ता देखें")
    val navigateShort = LocalizedText("Directions", "रास्ता")
    val viewDetails = LocalizedText("View Details", "विवरण देखें")
    val offlineSavedBadge = LocalizedText("Saved for Offline", "ऑफ़लाइन के लिए सहेजा गया")

    // Map screen labels
    val mapTitle = LocalizedText("South Asia Explorer Map", "दक्षिण एशिया पर्यटन मानचित्र")
    val mapHint = LocalizedText(
        "Pinch to zoom · Drag to pan · Tap any pin",
        "ज़ूम करने के लिए पिंच करें · किसी भी पिन पर टैप करें"
    )
    val youAreHere = LocalizedText("You", "आप")

    // Favorites screen labels
    val favoritesTitle = LocalizedText("Offline Favorites", "ऑफ़लाइन पसंदीदा")
    val favoritesSubtitle = LocalizedText(
        "Bookmarked places saved on your device for offline travel",
        "ऑफ़लाइन यात्रा के लिए आपके डिवाइस पर सहेजे गए स्थान"
    )
    val emptyFavoritesTitle = LocalizedText(
        "No saved destinations yet",
        "अभी कोई पसंदीदा स्थान नहीं है"
    )
    val emptyFavoritesMessage = LocalizedText(
        "Tap the heart icon on any place card or detail page to bookmark it for instant offline reading.",
        "किसी भी स्थान को ऑफ़लाइन पढ़ने के लिए हार्ट आइकन पर टैप करके सहेजें।"
    )
    val exploreNow = LocalizedText("Explore Destinations", "स्थान खोजें")

    // Empty search
    val noResultsTitle = LocalizedText("No matching places found", "कोई मिलता-जुलता स्थान नहीं मिला")
    val noResultsMessage = LocalizedText(
        "Try searching another monument, hill station, or country.",
        "कृपया किसी अन्य स्मारक, हिल स्टेशन या देश का नाम खोजें।"
    )
}
