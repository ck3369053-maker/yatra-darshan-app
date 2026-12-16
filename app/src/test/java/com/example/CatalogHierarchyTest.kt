package com.example

import com.example.data.catalog.BhutanMoreRegions
import com.example.data.catalog.BhutanPlacesPart1
import com.example.data.catalog.BhutanPlacesPart2
import com.example.data.catalog.IndiaCentralPlaces
import com.example.data.catalog.IndiaEastPlaces
import com.example.data.catalog.IndiaNorthPlaces
import com.example.data.catalog.IndiaNorthUTsPlaces
import com.example.data.catalog.IndiaNortheastPart1
import com.example.data.catalog.IndiaNortheastPart2
import com.example.data.catalog.IndiaPlacesPart1
import com.example.data.catalog.IndiaPlacesPart2
import com.example.data.catalog.IndiaSouthPart1
import com.example.data.catalog.IndiaSouthPart2
import com.example.data.catalog.IndiaWestPlaces
import com.example.data.catalog.NepalMoreRegions
import com.example.data.catalog.NepalPlacesPart1
import com.example.data.catalog.NepalPlacesPart2
import com.example.data.catalog.SriLankaMoreRegions
import com.example.data.catalog.SriLankaPlacesPart1
import com.example.data.catalog.SriLankaPlacesPart2
import com.example.data.catalog.StateDirectory
import com.example.data.model.Country
import com.example.data.model.RegionType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogHierarchyTest {

    private val combinedPlaces =
        IndiaPlacesPart1.places +
            IndiaPlacesPart2.places +
            IndiaNorthPlaces.places +
            IndiaNorthUTsPlaces.places +
            IndiaCentralPlaces.places +
            IndiaEastPlaces.places +
            IndiaNortheastPart1.places +
            IndiaNortheastPart2.places +
            IndiaWestPlaces.places +
            IndiaSouthPart1.places +
            IndiaSouthPart2.places +
            NepalPlacesPart1.places +
            NepalPlacesPart2.places +
            NepalMoreRegions.places +
            BhutanPlacesPart1.places +
            BhutanPlacesPart2.places +
            BhutanMoreRegions.places +
            SriLankaPlacesPart1.places +
            SriLankaPlacesPart2.places +
            SriLankaMoreRegions.places

    @Test
    fun allCountriesAndIndianStatesAndUtsExistInDirectory() {
        val indiaRegions = StateDirectory.getStatesForCountry(Country.INDIA)
        assertEquals(28, indiaRegions.count { it.type == RegionType.STATE })
        assertEquals(8, indiaRegions.count { it.type == RegionType.UNION_TERRITORY })
        assertEquals(7, StateDirectory.getStatesForCountry(Country.NEPAL).size)
        assertEquals(9, StateDirectory.getStatesForCountry(Country.BHUTAN).size)
        assertEquals(9, StateDirectory.getStatesForCountry(Country.SRI_LANKA).size)
    }

    @Test
    fun everyStateAndTerritoryHasAtLeastThreePlacesAndUniqueIds() {
        val ids = combinedPlaces.map { it.id }
        assertEquals("Duplicate place IDs found!", ids.size, ids.toSet().size)

        val byState = combinedPlaces.groupBy { StateDirectory.resolveStateId(it) }
        val validStateIds = StateDirectory.allStates.map { it.id }.toSet()

        combinedPlaces.forEach { place ->
            val resolved = StateDirectory.resolveStateId(place)
            assertTrue("Unknown stateId $resolved for ${place.id}", resolved in validStateIds)
            assertTrue(place.overview.en.isNotBlank() && place.overview.hi.isNotBlank())
            assertTrue(place.historyAndOrigin.en.isNotBlank() && place.historyAndOrigin.hi.isNotBlank())
            assertTrue(place.currentScenarioAndCulture.en.isNotBlank() && place.currentScenarioAndCulture.hi.isNotBlank())
            assertTrue(place.travelTipsAndHighlights.en.isNotBlank() && place.travelTipsAndHighlights.hi.isNotBlank())
        }

        StateDirectory.allStates.forEach { state ->
            val count = byState[state.id]?.size ?: 0
            assertTrue("State ${state.id} (${state.name.en}) has only $count places", count >= 3)
        }
    }
}
