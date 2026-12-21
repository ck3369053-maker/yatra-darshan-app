package com.example

import com.example.ads.InterstitialFrequencyTracker
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AdMobFrequencyTest {
    @Test
    fun showsInterstitialOnlyOnEveryThirdPlaceClick() {
        val tracker = InterstitialFrequencyTracker(frequency = 3)

        assertFalse("Click 1 should not show ad", tracker.recordPlaceClickAndShouldShow())
        assertFalse("Click 2 should not show ad", tracker.recordPlaceClickAndShouldShow())
        assertTrue("Click 3 should show ad", tracker.recordPlaceClickAndShouldShow())

        assertFalse("Click 4 should not show ad", tracker.recordPlaceClickAndShouldShow())
        assertFalse("Click 5 should not show ad", tracker.recordPlaceClickAndShouldShow())
        assertTrue("Click 6 should show ad", tracker.recordPlaceClickAndShouldShow())

        assertFalse("Click 7 should not show ad", tracker.recordPlaceClickAndShouldShow())
        assertFalse("Click 8 should not show ad", tracker.recordPlaceClickAndShouldShow())
        assertTrue("Click 9 should show ad", tracker.recordPlaceClickAndShouldShow())

        assertEquals(9, tracker.currentClickCount())
    }

    @Test
    fun buildConfigHasNonEmptyAdUnitIds() {
        assertTrue(BuildConfig.ADMOB_BANNER_AD_UNIT_ID.startsWith("ca-app-pub-"))
        assertTrue(BuildConfig.ADMOB_INTERSTITIAL_AD_UNIT_ID.startsWith("ca-app-pub-"))
    }
}
