package com.example.data.model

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

data class ResolvedPhoto(
    val url: String,
    val caption: String
)

enum class RegionType {
    STATE,
    UNION_TERRITORY,
    PROVINCE,
    REGION
}

data class StateRegion(
    val id: String,
    val country: Country,
    val type: RegionType,
    val name: LocalizedText
)

data class TouristPlace(
    val id: String,
    val country: Country,
    val category: PlaceCategory,
    val name: LocalizedText,
    val region: LocalizedText,
    val tagline: LocalizedText,
    val overview: LocalizedText,
    val historyAndOrigin: LocalizedText,
    val currentScenarioAndCulture: LocalizedText,
    val travelTipsAndHighlights: LocalizedText,
    val bestTimeToVisit: LocalizedText,
    val howToReach: HowToReach,
    val nearbyAttractions: List<LocalizedText>,
    val latitude: Double,
    val longitude: Double,
    val rating: Double,
    val wikiTitle: String,
    val commonsQuery: String,
    val stateId: String = ""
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

    // Detail screen long-form guide labels (No Timings or Entry Fee)
    val overviewSection = LocalizedText("Overview", "विस्तृत परिचय")
    val historySection = LocalizedText("Complete History & Origin", "संपूर्ण इतिहास और उत्पत्ति")
    val cultureSection = LocalizedText(
        "Current Scenario & Cultural Significance",
        "वर्तमान परिदृश्य और सांस्कृतिक महत्व"
    )
    val travelTipsSection = LocalizedText(
        "Travel Tips & What to See",
        "यात्रा सुझाव और प्रमुख दर्शनीय बिंदु"
    )
    val bestTimeLabel = LocalizedText("Best Time to Visit", "यात्रा का सर्वोत्तम समय")
    val howToReachSection = LocalizedText("How to Reach", "यहाँ कैसे पहुँचें")
    val byTrainLabel = LocalizedText("By Train", "रेल मार्ग")
    val byFlightLabel = LocalizedText("By Flight", "हवाई मार्ग")
    val byBusLabel = LocalizedText("By Bus / Road", "बस / सड़क मार्ग")
    val nearbySection = LocalizedText("Nearby Attractions", "आसपास के आकर्षण")
    val getDirections = LocalizedText("Get Directions in Google Maps", "Google Maps से रास्ता देखें")
    val navigateShort = LocalizedText("Directions", "रास्ता")
    val viewDetails = LocalizedText("View Details", "विवरण देखें")
    val offlineSavedBadge = LocalizedText("Saved for Offline", "ऑफ़लाइन के लिए सहेजा गया")
    val photoGalleryLabel = LocalizedText("Photo Gallery", "फ़ोटो गैलरी")
    val loadingGallery = LocalizedText("Loading verified destination photos...", "स्थान की प्रमाणित तस्वीरें लोड हो रही हैं...")

    // Map screen labels
    val mapTitle = LocalizedText("South Asia Explorer Map", "दक्षिण एशिया पर्यटन मानचित्र")
    val mapHint = LocalizedText(
        "Pinch to zoom · Drag to pan · Tap any pin",
        "ज़ूम करने के लिए पिंच करें · किसी भी पिन पर टैप करें"
    )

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
        "Try adjusting your country or category filter, or search another destination.",
        "कृपया देश या श्रेणी फ़िल्टर बदलें, या किसी अन्य पर्यटन स्थल का नाम खोजें।"
    )

    // Hamburger Menu & Location Hierarchy
    val drawerCountriesTitle = LocalizedText("Countries", "देश")
    val drawerStatesTitle = LocalizedText(
        "States & Union Territories",
        "राज्य और केंद्र शासित प्रदेश"
    )
    val drawerSelectCountryHint = LocalizedText(
        "Tap a country above to explore all its states & territories",
        "सभी राज्य और क्षेत्र देखने के लिए ऊपर किसी देश पर टैप करें"
    )
    val stateBadge = LocalizedText("State", "राज्य")
    val unionTerritoryBadge = LocalizedText("Union Territory", "केंद्र शासित प्रदेश")
    val provinceBadge = LocalizedText("Province", "प्रांत")
    val regionBadge = LocalizedText("Region", "क्षेत्र")
    val allCategoriesLabel = LocalizedText("All Categories", "सभी श्रेणियाँ")
    val statePlacesSubtitle = LocalizedText(
        "All famous & hidden tourist places",
        "सभी प्रसिद्ध और दर्शनीय पर्यटन स्थल"
    )

    // Rate Us & Exit Rating Dialogs
    val drawerRateUs = LocalizedText("Rate Us", "हमें रेटिंग दें")
    val drawerRateUsSubtitle = LocalizedText(
        "Share your stars & feedback on Play Store",
        "Play Store पर अपनी 5-स्टार रेटिंग व सुझाव साझा करें"
    )
    val rateDialogTitle = LocalizedText("Rate YatraDarshan", "YatraDarshan को रेट करें")
    val rateDialogSubtitle = LocalizedText(
        "Enjoying discovering heritage, nature & spiritual wonders across South Asia?",
        "क्या आपको भारत और दक्षिण एशिया के पर्यटन स्थलों की जानकारी पसंद आ रही है?"
    )
    val rateTapStars = LocalizedText("Tap stars to rate", "रेटिंग देने के लिए सितारे चुनें")
    val rateFeedbackHint = LocalizedText(
        "Optional feedback or destination suggestion...",
        "अपना सुझाव या पसंदीदा स्थान लिखें (वैकल्पिक)..."
    )
    val rateSubmitAndStore = LocalizedText("Rate on Play Store", "Play Store पर रेट करें")
    val rateSubmitLocal = LocalizedText("Submit Rating", "रेटिंग सबमिट करें")
    val rateThankYou = LocalizedText(
        "Thank you for rating YatraDarshan!",
        "YatraDarshan को रेटिंग देने के लिए धन्यवाद!"
    )

    val exitRateTitle = LocalizedText("Rate YatraDarshan", "YatraDarshan को रेट करें")
    val exitRateSubtitle = LocalizedText(
        "Before you go, would you like to rate your travel discovery experience? Your 5-star support helps us grow!",
        "जाने से पहले, क्या आप यात्रादर्शन ऐप को रेटिंग देना चाहेंगे? आपकी रेटिंग हमें और बेहतर बनने में मदद करती है!"
    )
    val exitRateNow = LocalizedText("Rate Now", "अभी रेट करें")
    val exitLater = LocalizedText("Later", "बाद में")
    val pressBackAgainToExit = LocalizedText(
        "Press back again to exit YatraDarshan",
        "ऐप से बाहर निकलने के लिए फिर से बैक दबाएँ"
    )

    // Audio Guide (Text-to-Speech)
    val audioGuideTitle = LocalizedText("Audio Guide", "ऑडियो गाइड")
    val audioListen = LocalizedText("Listen", "सुनें")
    val audioStop = LocalizedText("Stop", "रोकें")
    val audioPreparing = LocalizedText("Preparing...", "तैयार हो रहा है...")
    val audioReadingHint = LocalizedText(
        "Tap to hear overview & history",
        "परिचय और इतिहास सुनने के लिए टैप करें"
    )
    val audioPlayingHint = LocalizedText(
        "Speaking aloud · Tap to stop",
        "ऑडियो चल रहा है · रोकने के लिए टैप करें"
    )
    val audioUnavailable = LocalizedText(
        "Text-to-Speech audio guide is not available on this device.",
        "इस डिवाइस पर टेक्स्ट-टू-स्पीच ऑडियो गाइड उपलब्ध नहीं है।"
    )
    val audioHindiFallback = LocalizedText(
        "Hindi voice data not found; using device default voice.",
        "हिंदी आवाज़ डेटा उपलब्ध नहीं है; डिवाइस की डिफ़ॉल्ट आवाज़ उपयोग की जा रही है।"
    )

    // Privacy Policy & Ads Disclosure
    val drawerPrivacyPolicy = LocalizedText("Privacy Policy", "गोपनीयता नीति")
    val drawerPrivacyPolicySubtitle = LocalizedText(
        "Data safety, GPS & AdMob disclosure",
        "डेटा सुरक्षा, GPS व AdMob विज्ञापन जानकारी"
    )
    val privacyPolicyTitle = LocalizedText("Privacy Policy", "गोपनीयता नीति")
}
