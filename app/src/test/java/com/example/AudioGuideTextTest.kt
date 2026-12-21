package com.example

import com.example.audio.buildPlaceNarrationText
import com.example.audio.chunkNarrationText
import com.example.data.catalog.IndiaPlacesPart1
import com.example.data.model.AppLanguage
import com.example.data.model.BilingualUi
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AudioGuideTextTest {
    @Test
    fun narrationMatchesSelectedLanguageAndIncludesOverviewAndHistory() {
        val samplePlace = IndiaPlacesPart1.places.first()

        val enScript = buildPlaceNarrationText(samplePlace, AppLanguage.ENGLISH)
        assertTrue(enScript.contains(samplePlace.name.en))
        assertTrue(enScript.contains(BilingualUi.overviewSection.en))
        assertTrue(enScript.contains(BilingualUi.historySection.en))
        assertFalse(enScript.contains("Entry Fee", ignoreCase = true))

        val hiScript = buildPlaceNarrationText(samplePlace, AppLanguage.HINDI)
        assertTrue(hiScript.contains(samplePlace.name.hi))
        assertTrue(hiScript.contains(BilingualUi.overviewSection.hi))
        assertTrue(hiScript.contains(BilingualUi.historySection.hi))
    }

    @Test
    fun chunkNarrationRespectsMaxLengthWithoutDroppingText() {
        val sentence = "Historic heritage site nestled in the mountains. "
        val longText = sentence.repeat(120)
        val chunks = chunkNarrationText(longText, maxChunkLength = 800)

        assertTrue("Long narration should split into multiple chunks", chunks.size > 1)
        assertTrue("Every chunk must stay under max length", chunks.all { it.length <= 800 })
        val rejoinedLength = chunks.sumOf { it.length }
        assertTrue(
            "Rejoined chunks should preserve narration content",
            rejoinedLength >= longText.trim().length - chunks.size * 2
        )
    }
}
