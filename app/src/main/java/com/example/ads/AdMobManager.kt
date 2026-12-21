package com.example.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.example.BuildConfig
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

/**
 * Pure counter controlling how frequently an interstitial ad should be displayed.
 * Returns true on every [frequency]-th place click (e.g., 3rd, 6th, 9th).
 */
class InterstitialFrequencyTracker(
    private val frequency: Int = AdMobManager.INTERSTITIAL_FREQUENCY
) {
    init {
        require(frequency > 0) { "Interstitial frequency must be positive" }
    }

    private val clickCounter = AtomicInteger(0)

    fun recordPlaceClickAndShouldShow(): Boolean {
        val current = clickCounter.incrementAndGet()
        return current % frequency == 0
    }

    fun currentClickCount(): Int = clickCounter.get()

    fun reset() {
        clickCounter.set(0)
    }
}

object AdMobManager {
    private const val TAG = "AdMobManager"
    const val INTERSTITIAL_FREQUENCY = 3

    private val ioScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val mainScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val initStarted = AtomicBoolean(false)
    @Volatile
    private var isSdkInitialized = false
    @Volatile
    private var isLoadingInterstitial = false
    @Volatile
    private var interstitialAd: InterstitialAd? = null

    private val frequencyTracker = InterstitialFrequencyTracker(INTERSTITIAL_FREQUENCY)

    /**
     * Initializes Google Mobile Ads SDK off the main thread to avoid cold-start jank,
     * then preloads the first interstitial ad.
     */
    fun initialize(context: Context) {
        if (!initStarted.compareAndSet(false, true)) return
        val appContext = context.applicationContext
        ioScope.launch {
            runCatching {
                MobileAds.initialize(appContext) {
                    isSdkInitialized = true
                    Log.d(TAG, "MobileAds initialized (debug=${BuildConfig.DEBUG})")
                    mainScope.launch {
                        preloadInterstitial(appContext)
                    }
                }
            }.onFailure { error ->
                initStarted.set(false)
                Log.w(TAG, "MobileAds initialization failed: ${error.message}")
            }
        }
    }

    /**
     * Preloads an interstitial ad using the build-type-specific ad unit ID
     * (official Google test ID in debug builds, real ID in release builds).
     */
    fun preloadInterstitial(context: Context) {
        if (!isSdkInitialized || interstitialAd != null || isLoadingInterstitial) return
        val adUnitId = BuildConfig.ADMOB_INTERSTITIAL_AD_UNIT_ID
        if (adUnitId.isBlank()) return

        val appContext = context.applicationContext
        isLoadingInterstitial = true
        val request = AdRequest.Builder().build()

        InterstitialAd.load(
            appContext,
            adUnitId,
            request,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    isLoadingInterstitial = false
                    interstitialAd = ad
                    Log.d(TAG, "Interstitial ad loaded")
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    isLoadingInterstitial = false
                    interstitialAd = null
                    Log.w(TAG, "Interstitial failed to load: ${loadAdError.message}")
                }
            }
        )
    }

    /**
     * Call when the user taps a tourist place to open its detail page.
     * Shows an interstitial ad on every 3rd click (if loaded); otherwise proceeds immediately.
     */
    fun onPlaceClicked(activity: Activity?, onProceed: () -> Unit) {
        val shouldShowAd = frequencyTracker.recordPlaceClickAndShouldShow()
        val readyAd = interstitialAd

        if (!shouldShowAd || readyAd == null || activity == null || activity.isFinishing || activity.isDestroyed) {
            if (activity != null) {
                preloadInterstitial(activity)
            }
            onProceed()
            return
        }

        val proceeded = AtomicBoolean(false)
        val proceedOnce = {
            if (proceeded.compareAndSet(false, true)) {
                onProceed()
            }
        }

        interstitialAd = null
        readyAd.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                preloadInterstitial(activity)
                proceedOnce()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                Log.w(TAG, "Interstitial failed to show: ${adError.message}")
                preloadInterstitial(activity)
                proceedOnce()
            }
        }

        readyAd.show(activity)
    }
}
