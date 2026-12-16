package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.LocalizedText
import com.example.data.model.RegionType
import com.example.data.model.StateRegion
import com.example.data.model.TouristPlace

object StateDirectory {

    val allStates: List<StateRegion> = listOf(
        // ================= INDIA: 28 STATES =================
        StateRegion("in_ap", Country.INDIA, RegionType.STATE, LocalizedText("Andhra Pradesh", "आंध्र प्रदेश")),
        StateRegion("in_ar", Country.INDIA, RegionType.STATE, LocalizedText("Arunachal Pradesh", "अरुणाचल प्रदेश")),
        StateRegion("in_as", Country.INDIA, RegionType.STATE, LocalizedText("Assam", "असम")),
        StateRegion("in_br", Country.INDIA, RegionType.STATE, LocalizedText("Bihar", "बिहार")),
        StateRegion("in_cg", Country.INDIA, RegionType.STATE, LocalizedText("Chhattisgarh", "छत्तीसगढ़")),
        StateRegion("in_ga", Country.INDIA, RegionType.STATE, LocalizedText("Goa", "गोवा")),
        StateRegion("in_gj", Country.INDIA, RegionType.STATE, LocalizedText("Gujarat", "गुजरात")),
        StateRegion("in_hr", Country.INDIA, RegionType.STATE, LocalizedText("Haryana", "हरियाणा")),
        StateRegion("in_hp", Country.INDIA, RegionType.STATE, LocalizedText("Himachal Pradesh", "हिमाचल प्रदेश")),
        StateRegion("in_jh", Country.INDIA, RegionType.STATE, LocalizedText("Jharkhand", "झारखंड")),
        StateRegion("in_ka", Country.INDIA, RegionType.STATE, LocalizedText("Karnataka", "कर्नाटक")),
        StateRegion("in_kl", Country.INDIA, RegionType.STATE, LocalizedText("Kerala", "केरल")),
        StateRegion("in_mp", Country.INDIA, RegionType.STATE, LocalizedText("Madhya Pradesh", "मध्य प्रदेश")),
        StateRegion("in_mh", Country.INDIA, RegionType.STATE, LocalizedText("Maharashtra", "महाराष्ट्र")),
        StateRegion("in_mn", Country.INDIA, RegionType.STATE, LocalizedText("Manipur", "मणिपुर")),
        StateRegion("in_ml", Country.INDIA, RegionType.STATE, LocalizedText("Meghalaya", "मेघालय")),
        StateRegion("in_mz", Country.INDIA, RegionType.STATE, LocalizedText("Mizoram", "मिज़ोरम")),
        StateRegion("in_nl", Country.INDIA, RegionType.STATE, LocalizedText("Nagaland", "नागालैंड")),
        StateRegion("in_od", Country.INDIA, RegionType.STATE, LocalizedText("Odisha", "ओडिशा")),
        StateRegion("in_pb", Country.INDIA, RegionType.STATE, LocalizedText("Punjab", "पंजाब")),
        StateRegion("in_rj", Country.INDIA, RegionType.STATE, LocalizedText("Rajasthan", "राजस्थान")),
        StateRegion("in_sk", Country.INDIA, RegionType.STATE, LocalizedText("Sikkim", "सिक्किम")),
        StateRegion("in_tn", Country.INDIA, RegionType.STATE, LocalizedText("Tamil Nadu", "तमिलनाडु")),
        StateRegion("in_ts", Country.INDIA, RegionType.STATE, LocalizedText("Telangana", "तेलंगाना")),
        StateRegion("in_tr", Country.INDIA, RegionType.STATE, LocalizedText("Tripura", "त्रिपुरा")),
        StateRegion("in_up", Country.INDIA, RegionType.STATE, LocalizedText("Uttar Pradesh", "उत्तर प्रदेश")),
        StateRegion("in_uk", Country.INDIA, RegionType.STATE, LocalizedText("Uttarakhand", "उत्तराखंड")),
        StateRegion("in_wb", Country.INDIA, RegionType.STATE, LocalizedText("West Bengal", "पश्चिम बंगाल")),

        // ================= INDIA: 8 UNION TERRITORIES =================
        StateRegion("in_an", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Andaman & Nicobar Islands", "अंडमान और निकोबार द्वीप समूह")),
        StateRegion("in_ch", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Chandigarh", "चंडीगढ़")),
        StateRegion("in_dn", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Dadra & Nagar Haveli and Daman & Diu", "दादरा एवं नगर हवेली और दमन एवं दीव")),
        StateRegion("in_dl", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Delhi (NCT)", "दिल्ली")),
        StateRegion("in_jk", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Jammu & Kashmir", "जम्मू और कश्मीर")),
        StateRegion("in_la", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Ladakh", "लद्दाख")),
        StateRegion("in_ld", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Lakshadweep", "लक्षद्वीप")),
        StateRegion("in_py", Country.INDIA, RegionType.UNION_TERRITORY, LocalizedText("Puducherry", "पुदुचेरी")),

        // ================= NEPAL: 7 PROVINCES =================
        StateRegion("np_koshi", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Koshi Province", "कोशी प्रदेश")),
        StateRegion("np_madhesh", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Madhesh Province", "मधेश प्रदेश")),
        StateRegion("np_bagmati", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Bagmati Province", "बागमती प्रदेश")),
        StateRegion("np_gandaki", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Gandaki Province", "गंडकी प्रदेश")),
        StateRegion("np_lumbini", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Lumbini Province", "लुम्बिनी प्रदेश")),
        StateRegion("np_karnali", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Karnali Province", "कर्णाली प्रदेश")),
        StateRegion("np_sudurpashchim", Country.NEPAL, RegionType.PROVINCE, LocalizedText("Sudurpashchim Province", "सुदूरपश्चिम प्रदेश")),

        // ================= BHUTAN: REGIONS & DZONGKHAGS =================
        StateRegion("bt_thimphu", Country.BHUTAN, RegionType.REGION, LocalizedText("Thimphu", "थिम्पू")),
        StateRegion("bt_paro", Country.BHUTAN, RegionType.REGION, LocalizedText("Paro", "पारो")),
        StateRegion("bt_punakha", Country.BHUTAN, RegionType.REGION, LocalizedText("Punakha", "पुनाखा")),
        StateRegion("bt_wangdue", Country.BHUTAN, RegionType.REGION, LocalizedText("Wangdue Phodrang", "वांगदुए फोडरंग")),
        StateRegion("bt_haa", Country.BHUTAN, RegionType.REGION, LocalizedText("Haa Valley", "हा घाटी")),
        StateRegion("bt_trongsa", Country.BHUTAN, RegionType.REGION, LocalizedText("Trongsa & Black Mountains", "ट्रोंगसा और ब्लैक माउंटेन")),
        StateRegion("bt_bumthang", Country.BHUTAN, RegionType.REGION, LocalizedText("Bumthang", "बुमथांग")),
        StateRegion("bt_gasa", Country.BHUTAN, RegionType.REGION, LocalizedText("Gasa & Northern Highlands", "गासा और उत्तरी हिमालय")),
        StateRegion("bt_southern_eastern", Country.BHUTAN, RegionType.REGION, LocalizedText("Southern & Eastern Bhutan", "दक्षिणी और पूर्वी भूटान")),

        // ================= SRI LANKA: 9 PROVINCES =================
        StateRegion("lk_western", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Western Province", "पश्चिमी प्रांत")),
        StateRegion("lk_central", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Central Province", "मध्य प्रांत")),
        StateRegion("lk_southern", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Southern Province", "दक्षिणी प्रांत")),
        StateRegion("lk_uva", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Uva Province", "उवा प्रांत")),
        StateRegion("lk_north_central", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("North Central Province", "उत्तर मध्य प्रांत")),
        StateRegion("lk_eastern", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Eastern Province", "पूर्वी प्रांत")),
        StateRegion("lk_north_western", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("North Western Province", "उत्तर पश्चिमी प्रांत")),
        StateRegion("lk_sabaragamuwa", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Sabaragamuwa Province", "सबरागामुवा प्रांत")),
        StateRegion("lk_northern", Country.SRI_LANKA, RegionType.PROVINCE, LocalizedText("Northern Province", "उत्तरी प्रांत"))
    )

    private val stateById: Map<String, StateRegion> = allStates.associateBy { it.id }

    fun getStatesForCountry(country: Country): List<StateRegion> =
        allStates.filter { it.country == country }

    fun getStateById(stateId: String): StateRegion? = stateById[stateId]

    fun resolveStateId(place: TouristPlace): String {
        if (place.stateId.isNotBlank()) return place.stateId
        return EXISTING_PLACE_TO_STATE[place.id] ?: inferFallbackStateId(place)
    }

    private fun inferFallbackStateId(place: TouristPlace): String {
        val regionLower = place.region.en.lowercase()
        val matched = allStates.firstOrNull { state ->
            state.country == place.country && regionLower.contains(state.name.en.lowercase())
        }
        return matched?.id ?: allStates.first { it.country == place.country }.id
    }

    private val EXISTING_PLACE_TO_STATE: Map<String, String> = mapOf(
        // India (24 base places)
        "in_taj_mahal" to "in_up",
        "in_hampi" to "in_ka",
        "in_hawa_mahal" to "in_rj",
        "in_varanasi" to "in_up",
        "in_golden_temple" to "in_pb",
        "in_kedarnath" to "in_uk",
        "in_jim_corbett" to "in_uk",
        "in_kaziranga" to "in_as",
        "in_ranthambore" to "in_rj",
        "in_manali" to "in_hp",
        "in_darjeeling" to "in_wb",
        "in_munnar" to "in_kl",
        "in_radhanagar_beach" to "in_an",
        "in_palolem_beach" to "in_ga",
        "in_varkala_beach" to "in_kl",
        "in_kovalam_beach" to "in_kl",
        "in_jog_falls" to "in_ka",
        "in_dudhsagar_falls" to "in_ga",
        "in_national_museum_delhi" to "in_dl",
        "in_csmvs_mumbai" to "in_mh",
        "in_khajuraho" to "in_mp",
        "in_meenakshi_temple" to "in_tn",
        "in_sundarbans" to "in_wb",
        "in_shimla" to "in_hp",

        // Nepal (22 base places)
        "np_pashupatinath" to "np_bagmati",
        "np_boudhanath" to "np_bagmati",
        "np_swayambhunath" to "np_bagmati",
        "np_lumbini" to "np_lumbini",
        "np_muktinath" to "np_gandaki",
        "np_bhaktapur" to "np_bagmati",
        "np_patan_durbar" to "np_bagmati",
        "np_kathmandu_durbar" to "np_bagmati",
        "np_chitwan" to "np_bagmati",
        "np_sagarmatha" to "np_koshi",
        "np_bardia" to "np_lumbini",
        "np_rara_lake" to "np_karnali",
        "np_pokhara" to "np_gandaki",
        "np_nagarkot" to "np_bagmati",
        "np_bandipur" to "np_gandaki",
        "np_ilam" to "np_koshi",
        "np_devis_fall" to "np_gandaki",
        "np_rupse_waterfall" to "np_gandaki",
        "np_mountain_museum" to "np_gandaki",
        "np_patan_museum" to "np_bagmati",
        "np_hyatung_waterfall" to "np_koshi",
        "np_janaki_mandir" to "np_madhesh",

        // Bhutan (21 base places)
        "bt_tigers_nest" to "bt_paro",
        "bt_buddha_dordenma" to "bt_thimphu",
        "bt_kyichu_lhakhang" to "bt_paro",
        "bt_chimi_lhakhang" to "bt_punakha",
        "bt_punakha_dzong" to "bt_punakha",
        "bt_tashichho_dzong" to "bt_thimphu",
        "bt_rinpung_dzong" to "bt_paro",
        "bt_trongsa_dzong" to "bt_trongsa",
        "bt_dochula_pass" to "bt_thimphu",
        "bt_phobjikha_valley" to "bt_wangdue",
        "bt_bumthang" to "bt_bumthang",
        "bt_chele_la_haa" to "bt_haa",
        "bt_jigme_dorji_park" to "bt_gasa",
        "bt_royal_manas_park" to "bt_southern_eastern",
        "bt_jsw_park" to "bt_trongsa",
        "bt_mebar_tsho" to "bt_bumthang",
        "bt_lamperi_botanical" to "bt_punakha",
        "bt_national_museum" to "bt_paro",
        "bt_folk_heritage_museum" to "bt_thimphu",
        "bt_royal_textile_academy" to "bt_thimphu",
        "bt_memorial_chorten" to "bt_thimphu",

        // Sri Lanka (20 base places)
        "lk_mirissa_beach" to "lk_southern",
        "lk_unawatuna_beach" to "lk_southern",
        "lk_bentota_beach" to "lk_southern",
        "lk_arugam_bay" to "lk_eastern",
        "lk_nilaveli_beach" to "lk_eastern",
        "lk_hikkaduwa_beach" to "lk_southern",
        "lk_sigiriya" to "lk_central",
        "lk_galle_fort" to "lk_southern",
        "lk_polonnaruwa" to "lk_north_central",
        "lk_temple_of_tooth" to "lk_central",
        "lk_dambulla_cave" to "lk_central",
        "lk_adams_peak" to "lk_sabaragamuwa",
        "lk_yala_park" to "lk_southern",
        "lk_udawalawe_park" to "lk_sabaragamuwa",
        "lk_ella_nine_arches" to "lk_uva",
        "lk_nuwara_eliya" to "lk_central",
        "lk_ravana_falls" to "lk_uva",
        "lk_diyaluma_falls" to "lk_uva",
        "lk_colombo_museum" to "lk_western",
        "lk_kandy_museum" to "lk_central"
    )
}
