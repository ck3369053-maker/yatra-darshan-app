package com.example

import com.example.data.media.PlacePhotoService
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlacePhotoFilterTest {

    @Test
    fun acceptsRealWikimediaCommonsPhotoUrls() {
        assertTrue(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/d/da/Taj-Mahal.jpg/800px-Taj-Mahal.jpg"
            )
        )
        assertTrue(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/5/55/Jim_Corbett_National_Park_Nainital_district.jpg"
            )
        )
        assertTrue(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a9/Pashupatinath_Temple_Kathmandu.jpg/960px-Pashupatinath_Temple_Kathmandu.jpg"
            )
        )
        assertTrue(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/1/12/Nuwara_Eliya_tea_plantation.jpg/800px-Nuwara_Eliya_tea_plantation.jpg"
            )
        )
        assertTrue(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Iconic_Mirissa_Coconut_Tree_Hill.jpg/800px-Iconic_Mirissa_Coconut_Tree_Hill.jpg"
            )
        )
    }

    @Test
    fun rejectsMapsFlagsLogosAndVectorFiles() {
        assertFalse(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e4/India_locator_map.svg/500px-India_locator_map.svg.png"
            )
        )
        assertFalse(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/4/41/Flag_of_India.svg"
            )
        )
        assertFalse(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/8/88/Taj_Mahal_floor_plan.jpg/640px-Taj_Mahal_floor_plan.jpg"
            )
        )
        assertFalse(
            PlacePhotoService.isValidPhotoUrl(
                "https://upload.wikimedia.org/wikipedia/commons/4/4a/Commons-logo.svg"
            )
        )
    }
}
