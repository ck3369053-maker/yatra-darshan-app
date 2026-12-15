package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object NepalPlacesPart1 {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "np_pashupatinath",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Pashupatinath Temple", "पशुपतिनाथ मंदिर"),
            region = LocalizedText("Kathmandu, Nepal", "काठमांडू, नेपाल"),
            tagline = LocalizedText(
                "Sacred golden-roofed pagoda of Lord Shiva rising beside the holy Bagmati River",
                "पावन बागमती तट पर स्थित भगवान शिव का स्वर्ण-शिखर पगोडा मंदिर"
            ),
            overview = LocalizedText(
                "Sprawling across both banks of the sacred Bagmati River in eastern Kathmandu, Pashupatinath Temple is Nepal's most revered Hindu shrine and one of the holiest sanctuaries of Lord Shiva in the entire world. At its heart stands a magnificent two-tiered Nepalese pagoda crowned with gilded copper roofs, four intricately chased silver doors, and a colossal golden statue of Nandi the bull.\n\n" +
                    "Surrounding the inner courtyard are over 500 stone chaityas, shivalingas, meditation caves, and the forested deer sanctuary of Mrigasthali Hill. Saffron-robed sadhus, chanting pilgrims, and ancient stone bridges create an atmosphere charged with timeless devotion.\n\n" +
                    "As twilight descends, the eastern riverside terrace comes alive with the deeply stirring Bagmati Sandhya Aarati—brass lamps, rhythmic drums, incense clouds, and devotional hymns echoing across the river.",
                "काठमांडू के पूर्वी छोर पर पावन बागमती नदी के दोनों तटों पर फैला पशुपतिनाथ मंदिर नेपाल का सर्वोच्च हिंदू तीर्थ और विश्व के सर्वाधिक पावन शिवालयों में से एक है। परिसर के केंद्र में सुनहरी तांबे की दो-मंजिला पगोडा छत, नक्काशीदार चांदी के चार द्वार और विशाल स्वर्ण नंदी प्रतिमा शोभायमान है।\n\n" +
                    "मुख्य मंदिर के चारों ओर 500 से अधिक पाषाण शिवालय, प्राचीन गुफाएँ और मृगस्थली वन फैला हुआ है। साधु-संतों, मंत्रोच्चार करते श्रद्धालुओं और ऐतिहासिक पाषाण पुलों के बीच यहाँ अलौकिक आध्यात्मिक शांति का अनुभव होता है।\n\n" +
                    "संध्या के समय पूर्वी घाट पर होने वाली भव्य बागमती गंगा आरती दीपों, शंखनाद और भक्ति संगीत से हर यात्री के हृदय को भावविभोर कर देती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Honoring Shiva as 'Pashupati' (Lord of All Beings), inscriptions from the Licchavi period prove a grand sanctuary stood here as early as the 5th century CE, with scriptures tracing its spiritual lineage far earlier. After termites damaged an earlier timber edifice, King Bhupatindra Malla rebuilt the present exquisite pagoda in 1692, adding gilded roofs and fine Newari woodcarvings.",
                "भगवान शिव के 'पशुपति' (समस्त जीवों के स्वामी) स्वरूप को समर्पित इस धाम का उल्लेख लिच्छवी काल (5वीं शताब्दी ईस्वी) के अभिलेखों में मिलता है। प्राचीन काष्ठ भवन को क्षति पहुँचने के बाद 1692 में राजा भूपतींद्र मल्ल ने वर्तमान भव्य दो-मंजिला पगोडा मंदिर का पुनर्निर्माण कराया और नेवारी काष्ठकला से इसे अलंकृत किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Inscribed as a UNESCO World Heritage Site within the Kathmandu Valley, Pashupatinath hosts hundreds of thousands of devotees from Nepal and India every Maha Shivaratri. Daily rituals follow ancient Vedic traditions led by Bhatta priests, while the riverfront Arya Ghat reflects Nepal's profound philosophy on life, devotion, and spiritual liberation.",
                "यूनेस्को विश्व धरोहर में शामिल पशुपतिनाथ में महाशिवरात्रि के अवसर पर भारत और नेपाल से लाखों श्रद्धालु दर्शन हेतु पहुँचते हैं। यहाँ प्राचीन वैदिक परंपरा से नित्य पूजा-अर्चना होती है और बागमती तट का आर्यघाट जीवन व आध्यात्मिक परंपरा की गहराई को दर्शाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Cross the stone footbridge to the eastern hillside terrace for the finest panoramic view of the gilded pagoda and the evening Bagmati Aarati.\n• Explore the peaceful Pandra Shivalaya (Fifteen Shrines), Gorakhnath Temple, and nearby Guhyeshwari Shakti Peeth.\n• Dress modestly, remove leather articles before entering the inner sanctum zone, and be mindful of respectful photography along the riverfront ghats.\n• Morning visits offer tranquil prayer melodies before afternoon crowds gather.",
                "• स्वर्ण-शिखर मंदिर के भव्य दृश्य और संध्या बागमती आरती के लिए पाषाण पुल पार कर पूर्वी घाट की सीढ़ियों पर बैठें।\n• परिसर में स्थित पंद्रह शिवालय, गोरखनाथ मंदिर और समीप ही गुह्येश्वरी शक्तिपीठ के दर्शन अवश्य करें।\n• शालीन वस्त्र पहनें, मुख्य गर्भगृह क्षेत्र में चमड़े की वस्तुएँ न ले जाएँ और घाटों की मर्यादा का सम्मान करें।\n• शांत मंत्रोच्चार और आध्यात्मिक वातावरण के लिए प्रातःकाल दर्शन करना सर्वोत्तम है।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Maha Shivaratri in Feb/Mar)", "अक्टूबर से अप्रैल (महाशिवरात्रि विशेष)"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest Indian railheads are Raxaul (135 km) and Gorakhpur (350 km), connected to Kathmandu by highway or flight.", "निकटतम भारतीय रेलवे स्टेशन रक्सौल (135 किमी) और गोरखपुर हैं, जहाँ से सड़क या उड़ान द्वारा काठमांडू पहुँचें।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is just 3 km (10 minutes) from the temple gates.", "त्रिभुवन अंतरराष्ट्रीय हवाई अड्डा (KTM) मंदिर द्वार से मात्र 3 किमी (10 मिनट) दूर है।"),
                bus = LocalizedText("Local taxis, city buses, and direct tourist coaches from Pokhara, Delhi, and Varanasi reach Kathmandu smoothly.", "काठमांडू शहर से टैक्सी व स्थानीय बसें सीधे मंदिर तक जाती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Guhyeshwari Shakti Peeth (1 km)", "गुह्येश्वरी शक्तिपीठ (1 किमी)"),
                LocalizedText("Boudhanath Great Stupa (2.5 km)", "बौद्धनाथ महास्तूप (2.5 किमी)"),
                LocalizedText("Kathmandu Durbar Square (5 km)", "काठमांडू दरबार स्क्वायर (5 किमी)")
            ),
            latitude = 27.7104,
            longitude = 85.3487,
            rating = 4.9,
            wikiTitle = "Pashupatinath_Temple",
            commonsQuery = "Pashupatinath Temple Kathmandu Nepal Bagmati"
        ),
        TouristPlace(
            id = "np_boudhanath",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Boudhanath Stupa", "बौद्धनाथ महास्तूप"),
            region = LocalizedText("Kathmandu, Nepal", "काठमांडू, नेपाल"),
            tagline = LocalizedText(
                "Colossal whitewashed mandala dome watched over by serene all-seeing Buddha eyes",
                "करुणामय बुद्ध नेत्रों और लहराते प्रार्थना ध्वजों से सुशोभित विशाल महास्तूप"
            ),
            overview = LocalizedText(
                "Rising like a gleaming white mountain above the vibrant Tibetan-Nepali quarter of northeastern Kathmandu, Boudhanath is one of the largest spherical Buddhist stupas on Earth. Crowned by a golden spire adorned with the compassionate all-seeing eyes of the Buddha and thousands of fluttering five-color prayer flags, its colossal circular mandala radiates extraordinary serenity.\n\n" +
                    "From pre-dawn until dusk, maroon-robed monks, Tibetan elders, and visitors walk clockwise in meditative 'kora' around the base, spinning rows of brass prayer wheels while murmuring 'Om Mani Padme Hum'.\n\n" +
                    "Over fifty monasteries (gompas), thangka painting ateliers, and peaceful rooftop cafés encircle the pedestrian plaza, offering unforgettable twilight views.",
                "काठमांडू के उत्तर-पूर्व में स्थित बौद्धनाथ महास्तूप विश्व के सबसे बड़े गोलाकार बौद्ध स्तूपों में से एक है। इसके विशाल श्वेत गुंबद के ऊपर स्वर्ण शिखर पर अंकित भगवान बुद्ध के करुणामय नेत्र और चारों ओर लहराते पंचरंगी प्रार्थना ध्वज अद्वितीय शांति का संचार करते हैं।\n\n" +
                    "भोर से लेकर संध्या तक बौद्ध भिक्षु और श्रद्धालु 'ॐ मणि पद्मे हुम्' के मंत्रोच्चार के साथ पीतल के प्रार्थना चक्र घुमाते हुए स्तूप की दक्षिणावर्त परिक्रमा (कोरा) करते हैं।\n\n" +
                    "स्तूप के चारों ओर पचास से अधिक बौद्ध मठ, थंगका चित्रकला केंद्र और शांत रूफटॉप कैफे स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Positioned historically along the ancient trans-Himalayan trade trail linking Lhasa in Tibet with Kathmandu Valley, Boudhanath was likely founded during the 5th-century reign of Licchavi King Manadeva or King Shivadeva. According to revered Tibetan chronicle, a humble poultry woman named Jadzima consecrated the great monument with her four sons. Rebuilt gracefully after the 2015 earthquake through remarkable community devotion, its gilded pinnacle gleams anew.",
                "तिब्बत के ल्हासा और काठमांडू घाटी के प्राचीन व्यापार मार्ग पर स्थित इस महास्तूप का निर्माण 5वीं शताब्दी में लिच्छवी शासनकाल के दौरान माना जाता है। 2015 के भूकंप के बाद स्थानीय समुदाय की अगाध श्रद्धा से इसका भव्य और मूल स्वरूप में जीर्णोद्धार किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A UNESCO World Heritage Site and the vibrant heart of Himalayan Buddhism in Nepal, Boudhanath comes alive during Lhosar (Tibetan New Year) and Buddha Jayanti with thousands of glowing butter lamps, ceremonial horn music, and monastic cham dances. Visitors experience warm hospitality, authentic butter tea, and timeless spiritual rhythm.",
                "यूनेस्को विश्व धरोहर बौद्धनाथ नेपाल में हिमालयी बौद्ध संस्कृति का सबसे जीवंत केंद्र है। लोसार और बुद्ध जयंती पर हजारों मक्खन के दीपों और पारंपरिक संगीत से पूरा परिसर जगमगा उठता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Always walk clockwise around the stupa and spin prayer wheels gently in the same clockwise direction.\n• Climb up onto the lower circular terrace to look closely at the towering dome and prayer flags overhead.\n• Pause at dusk in a rooftop café overlooking the plaza as butter lamps flicker and monks chant evening prayers.\n• Visit nearby Shechen Monastery and watch master artisans paint intricate silk thangkas in surrounding alleys.",
                "• स्तूप की परिक्रमा सदैव दक्षिणावर्त (घड़ी की दिशा में) करें और प्रार्थना चक्रों को भी उसी दिशा में घुमाएँ।\n• स्तूप के निचले गोलाकार चबूतरे पर चढ़कर विशाल गुंबद और प्रार्थना ध्वजों का निकट से अवलोकन करें।\n• संध्या के समय किसी रूफटॉप कैफे से दीपों की रोशनी में नहाए महास्तूप का शांत दृश्य निहारें।\n• आसपास की गलियों में थंगका चित्रकला और शेचेन मठ अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Lhosar in Feb/Mar)", "अक्टूबर से अप्रैल (फरवरी-मार्च लोसार विशेष)"),
            howToReach = HowToReach(
                train = LocalizedText("Connect via Indian border railheads Raxaul or Gorakhpur onward to Kathmandu.", "रक्सौल या गोरखपुर रेलवे स्टेशन से सड़क या उड़ान द्वारा काठमांडू पहुँचें।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is just 4.5 km away (~15 min drive).", "त्रिभुवन अंतरराष्ट्रीय हवाई अड्डा (KTM) मात्र 4.5 किमी (15 मिनट) दूर है।"),
                bus = LocalizedText("Frequent microbuses, taxis, and ride-hailing cabs link Thamel and Pashupatinath to Boudha.", "थामेल और पशुपतिनाथ से टैक्सी व स्थानीय बसें सीधे बौद्धनाथ तक आती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kopan Monastery Hilltop (3 km)", "कोपन मठ (3 किमी)"),
                LocalizedText("Pashupatinath Temple (2.5 km)", "पशुपतिनाथ मंदिर (2.5 किमी)"),
                LocalizedText("Shechen Monastery (500 m)", "शेचेन मठ (500 मीटर)")
            ),
            latitude = 27.7215,
            longitude = 85.3620,
            rating = 4.9,
            wikiTitle = "Boudhanath",
            commonsQuery = "Boudhanath Stupa Kathmandu Nepal"
        ),
        TouristPlace(
            id = "np_swayambhunath",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Swayambhunath Stupa", "स्वयंभूनाथ स्तूप"),
            region = LocalizedText("Kathmandu, Nepal", "काठमांडू, नेपाल"),
            tagline = LocalizedText(
                "Ancient hilltop golden-spired shrine overlooking the entire Kathmandu Valley",
                "काठमांडू घाटी के ऊपर पहाड़ी पर बसा प्राचीन स्वर्ण-शिखर स्वयंभूनाथ धाम"
            ),
            overview = LocalizedText(
                "Crowning a wooded conical hillock west of Kathmandu, Swayambhunath—popularly called the Monkey Temple for the playful resident macaques inhabiting its trees—is one of Nepal's oldest and most poetic religious landmarks. Ascending its dramatic 365 stone steps rewards visitors with sweeping 360-degree panoramas over Kathmandu Valley framed by distant Himalayan peaks.\n\n" +
                    "At the summit gleams the ancient whitewashed stupa topped by a 13-tier gilded spire symbolizing stages toward enlightenment, surrounded by a massive bronze Vajra thunderbolt, Hindu Harati Devi shrine, shrines, and fluttering prayer banners.\n\n" +
                    "In the serene harmony of morning mist, Buddhist chants and Hindu temple bells blend seamlessly across the hilltop.",
                "काठमांडू के पश्चिम में हरी-भरी पहाड़ी की चोटी पर विराजमान स्वयंभूनाथ स्तूप नेपाल के सबसे प्राचीन और पवित्र धार्मिक स्थलों में से एक है। इसकी 365 पाषाण सीढ़ियाँ चढ़कर शीर्ष पर पहुँचने पर पूरी काठमांडू घाटी और दूर स्थित हिमालयी चोटियों का अद्भुत दृश्य दिखाई देता है।\n\n" +
                    "शिखर पर स्थित प्राचीन श्वेत स्तूप का 13-स्तरीय स्वर्ण शिखर ज्ञान के सोपानों का प्रतीक है। परिसर में विशाल कांस्य वज्र, हारती देवी मंदिर और अनगिनत प्रार्थना चक्र आध्यात्मिक सौंदर्य बिखेरते हैं।\n\n" +
                    "यहाँ हिंदू और बौद्ध धर्मों की अद्भुत सद्भावना प्रातःकालीन मंत्रोच्चार और घंटियों की ध्वनि में जीवंत हो उठती है।"
            ),
            historyAndOrigin = LocalizedText(
                "According to the revered Swayambhu Purana, Kathmandu Valley was once a primordial lake upon which a miraculous radiant lotus blossomed ('Swayambhu' meaning 'Self-Created'). Bodhisattva Manjushri sliced open the southern Chobhar Gorge with his flaming sword to drain the waters, turning the lotus into the sacred hill. Historical stone inscriptions confirm active royal patronage by King Manadeva in 460 CE.",
                "प्राचीन स्वयंभू पुराण के अनुसार काठमांडू घाटी कभी एक विशाल सरोवर थी, जिसके मध्य एक दिव्य कमल स्वतः प्रकट ('स्वयंभू') हुआ। बोधिसत्व मंजुश्री ने चोभार पर्वत को काटकर जल निकाला, जिससे यह कमल पावन पहाड़ी बन गया। ऐतिहासिक अभिलेख 460 ईस्वी में राजा मानदेव द्वारा इसके संरक्षण की पुष्टि करते हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A cornerstone of Kathmandu Valley's UNESCO World Heritage ensemble, Swayambhunath is revered equally by Newar Buddhists and Hindus. Devotees climb before sunrise to light butter lamps and offer prayers at Harati Ajima Temple, while travelers pause on the western balustrade for golden sunset views across the valley.",
                "यूनेस्को विश्व धरोहर में शामिल स्वयंभूनाथ हिंदू और बौद्ध दोनों समुदायों के लिए समान रूप से पूजनीय है। श्रद्धालु भोर में दीप प्रज्वलित करने आते हैं और यात्री संध्या के समय घाटी के मनोरम सूर्यास्त का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb the classic eastern 365-step stone staircase flanked by ancient mossy Buddha statues, or use the gentler western hilltop approach.\n• Admire the colossal gilded Vajra (Dorje), the intricately carved Harati Devi shrine, and the hilltop Dewa Dharma Monastery.\n• Visit around sunrise or late afternoon when soft light illuminates Kathmandu Valley and the Langtang peaks beyond.\n• Keep loose snacks and sunglasses tucked safely away from curious hilltop monkeys.",
                "• प्राचीन बुद्ध प्रतिमाओं से सजी 365 पूर्वी पाषाण सीढ़ियाँ चढ़ें या पश्चिमी मार्ग से सहजता से ऊपर पहुँचें।\n• विशाल स्वर्ण वज्र, हारती देवी मंदिर और देवा धर्म मठ के दर्शन अवश्य करें।\n• सूर्योदय या शाम के समय आएँ जब घाटी और दूर के लांगटांग पर्वत सुनहरी रोशनी में चमकते हैं।\n• पहाड़ी के बंदरों से बचाव हेतु खाने-पीने की वस्तुएँ व चश्मा सुरक्षित रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Reach Kathmandu via Raxaul or Gorakhpur border corridors.", "रक्सौल या गोरखपुर सीमा मार्ग से काठमांडू पहुँचें।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is 9 km east (~25 min by cab).", "त्रिभुवन हवाई अड्डा (KTM) 9 किमी पूर्व में स्थित है।"),
                bus = LocalizedText("Only 2.5 km west of Thamel—easily reached by a 10-minute taxi or scenic 30-minute walk.", "थामेल से मात्र 2.5 किमी दूर—टैक्सी से 10 मिनट में आसानी से पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Natural History Museum of Nepal (500 m)", "नेपाल प्राकृतिक इतिहास संग्रहालय (500 मीटर)"),
                LocalizedText("Kathmandu Durbar Square (2.5 km)", "काठमांडू दरबार स्क्वायर (2.5 किमी)"),
                LocalizedText("White Monastery / Seto Gumba (4 km)", "सेतो गुम्बा (4 किमी)")
            ),
            latitude = 27.7149,
            longitude = 85.2903,
            rating = 4.8,
            wikiTitle = "Swayambhunath",
            commonsQuery = "Swayambhunath Stupa Kathmandu Nepal"
        ),
        TouristPlace(
            id = "np_lumbini",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Lumbini & Maya Devi Temple", "लुम्बिनी एवं माया देवी मंदिर"),
            region = LocalizedText("Rupandehi, Southern Nepal", "रूपंदेही, दक्षिणी नेपाल"),
            tagline = LocalizedText(
                "UNESCO Sacred Garden and birthplace of Siddhartha Gautama, the Buddha",
                "भगवान गौतम बुद्ध की पावन जन्मस्थली और विश्व शांति का यूनेस्को तीर्थ"
            ),
            overview = LocalizedText(
                "Set across peaceful emerald plains in southern Nepal near the Indian border, Lumbini is one of the world's supreme spiritual sanctuaries—the exact birthplace of Prince Siddhartha Gautama, who became the Buddha. At the tranquil heart of the Sacred Garden stands the minimalist white Maya Devi Temple enclosing the exact Marker Stone where Queen Maya Devi gave birth in 623 BCE.\n\n" +
                    "Right beside the shrine rises the ancient inscribed sandstone Ashoka Pillar, reflected in the still waters of the Puskarini Sacred Pond shaded by a sprawling Bodhi tree draped in colorful prayer flags.\n\n" +
                    "Extending north along a serene central reflection canal lies the International Monastic Zone, where over 30 nations—including India, Japan, Thailand, Germany, Myanmar, and Sri Lanka—have built exquisite monasteries in their own architectural traditions.",
                "दक्षिणी नेपाल के शांत हरे-भरे मैदानों में स्थित लुम्बिनी विश्व के सर्वोच्च आध्यात्मिक तीर्थों में से एक है—यहीं राजकुमार सिद्धार्थ गौतम (भगवान बुद्ध) का जन्म हुआ था। पावन उद्यान के मध्य स्थित श्वेत माया देवी मंदिर के भीतर वह ऐतिहासिक चिह्न-शिला सुरक्षित है जहाँ 623 ईसा पूर्व महारानी माया देवी ने बुद्ध को जन्म दिया था।\n\n" +
                    "मंदिर के ठीक पास सम्राट अशोक द्वारा स्थापित ऐतिहासिक पाषाण स्तंभ और पवित्र पुष्करिणी सरोवर स्थित है, जिसके किनारे विशाल बोधि वृक्ष के नीचे श्रद्धालु ध्यान लगाते हैं।\n\n" +
                    "उत्तर दिशा में शांति नहर के दोनों ओर अंतरराष्ट्रीय मठ क्षेत्र है, जहाँ भारत, जापान, थाईलैंड, श्रीलंका और म्यांमार सहित 30 से अधिक देशों के भव्य बौद्ध विहार बने हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "In 249 BCE, Mauryan Emperor Ashoka made a historic pilgrimage to Lumbini and erected a towering Chunar sandstone pillar bearing a Brahmi inscription confirming 'Here the Buddha, Sage of the Sakyas, was born'. Rediscovered in 1896 by archaeologist General Khadga Shamsher and Dr. Alois Führer, the Sacred Garden was later master-planned by renowned Japanese architect Kenzo Tange as a global symbol of peace.",
                "249 ईसा पूर्व में मौर्य सम्राट अशोक ने लुम्बिनी की तीर्थयात्रा की और ब्राह्मी लिपि में उत्कीर्ण अशोक स्तंभ स्थापित किया, जो प्रमाणित करता है कि शाक्यमुनि बुद्ध का जन्म यहीं हुआ था। 1896 में इसकी पुरातात्विक पुनः खोज हुई और बाद में प्रसिद्ध जापानी वास्तुकार केंजो टांगे ने विश्व शांति के प्रतीक रूप में इस पावन उद्यान का मास्टर प्लान तैयार किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Inscribed as a UNESCO World Heritage Site in 1997, Lumbini welcomes pilgrims, meditators, and history seekers from across Asia and the globe. Visitors cycle or glide along peaceful canals past the glowing Eternal Peace Flame, golden Myanmar Pagoda, Royal Thai Monastery, and gleaming white World Peace Pagoda while listening to soft monastic chants.",
                "1997 में यूनेस्को विश्व धरोहर घोषित लुम्बिनी आज विश्व भर के श्रद्धालुओं और साधकों का शांति केंद्र है। यात्री साइकिल या ई-रिक्शा से शाश्वत शांति ज्योति, स्वर्ण म्यांमार पगोडा, रॉयल थाई मठ और विश्व शांति स्तूप के दर्शन करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Spend quiet contemplative moments beneath the ancient Bodhi Tree beside Puskarini Pond and inspect Emperor Ashoka's inscribed pillar.\n• Rent a bicycle or electric rickshaw to tour the East (Theravada) and West (Mahayana) International Monastic Zones.\n• Walk up to the gleaming World Peace Pagoda at the northern tip and pause beside the Eternal Peace Flame.\n• Carry a sun hat and water bottle—the expansive Sacred Garden stretches across 3 kilometers of tranquil pathways.",
                "• पुष्करिणी सरोवर के किनारे प्राचीन बोधि वृक्ष के नीचे ध्यान लगाएँ और सम्राट अशोक के ऐतिहासिक स्तंभ का अवलोकन करें।\n• पूर्वी और पश्चिमी अंतरराष्ट्रीय मठ क्षेत्रों के भव्य विहारों को देखने के लिए साइकिल या ई-रिक्शा लें।\n• उत्तरी छोर पर स्थित भव्य विश्व शांति स्तूप और शाश्वत शांति ज्योति अवश्य देखें।\n• विस्तृत उद्यान में भ्रमण हेतु धूप से बचाव और पानी की बोतल साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Buddha Jayanti in May)", "अक्टूबर से मार्च (मई में बुद्ध जयंती)"),
            howToReach = HowToReach(
                train = LocalizedText("Gorakhpur Junction (India, 120 km) and Nautanwa (38 km) are the nearest railheads via Sunauli border.", "भारत का गोरखपुर जंक्शन (120 किमी) और नौतनवा (38 किमी) निकटतम रेलवे स्टेशन हैं।"),
                flight = LocalizedText("Gautam Buddha International Airport, Bhairahawa (BWA) is only 18 km (25 min) from Lumbini.", "गौतम बुद्ध अंतरराष्ट्रीय हवाई अड्डा, भैरहवा (BWA) मात्र 18 किमी दूर है।"),
                bus = LocalizedText("Direct buses run regularly from Kathmandu (280 km), Pokhara (200 km), and Sunauli border (25 km).", "काठमांडू, पोखरा और सुनौली सीमा (25 किमी) से सीधी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("World Peace Pagoda Lumbini (3 km)", "विश्व शांति स्तूप लुम्बिनी (3 किमी)"),
                LocalizedText("Tilaurakot Ancient Kapilavastu (27 km)", "तिलौराकोट प्राचीन कपिलवस्तु (27 किमी)"),
                LocalizedText("Lumbini Crane Sanctuary (2 km)", "लुम्बिनी सारस अभयारण्य (2 किमी)")
            ),
            latitude = 27.4698,
            longitude = 83.2757,
            rating = 4.9,
            wikiTitle = "Lumbini",
            commonsQuery = "Lumbini Maya Devi Temple Ashoka Pillar Nepal"
        ),
        TouristPlace(
            id = "np_muktinath",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Muktinath Temple", "मुक्तिनाथ धाम"),
            region = LocalizedText("Mustang, Annapurna Himalayas", "मुस्तांग, अन्नपूर्णा हिमालय"),
            tagline = LocalizedText(
                "Sacred 3,800-meter Himalayan shrine of 108 bull-headed water spouts & eternal flame",
                "3,800 मीटर की ऊँचाई पर 108 पवित्र जलधाराओं और अखंड ज्वाला का मोक्षधाम"
            ),
            overview = LocalizedText(
                "Nestled at an awe-inspiring 3,800 meters beneath the snowy Thorong La pass in Nepal's dramatic Mustang valley, Muktinath ('Lord of Liberation') is one of the world's highest and most revered pilgrimage shrines, cherished jointly by both Hindus and Buddhists. Surrounded by rugged wind-carved cliffs and glittering Himalayan giants like Dhaulagiri and Nilgiri, the pagoda temple honors Lord Vishnu alongside Avalokiteshvara.\n\n" +
                    "Curving behind the main sanctum are the legendary 108 cast-bronze Muktidhara bull-headed spouts pouring icy sacred glacial spring water, plus two purifying temple ponds (Mukti Kunda) where pilgrims take a ceremonial dip.\n\n" +
                    "Steps away inside the Jwala Mai monastery burns a miraculous eternal blue flame fueled by natural subterranean gas beside a living spring.",
                "नेपाल की भव्य मुस्तांग घाटी में 3,800 मीटर की ऊँचाई पर धौलागिरि और नीलगिरि हिमशिखरों की गोद में बसा मुक्तिनाथ धाम हिंदू और बौद्ध दोनों धर्मों का अत्यंत पावन तीर्थ है। यहाँ भगवान विष्णु की मुक्तिनाथ रूप में और बौद्ध परंपरा में अवलोकितेश्वर रूप में आराधना होती है।\n\n" +
                    "मुख्य मंदिर के पीछे अर्धवृत्ताकार दीवार में लगी 108 कांस्य 'मुक्तिधारा' (गोमुख/बैल मुख आकृति) से निरंतर शीतल हिमालयी जल प्रवाहित होता है, साथ ही दो पवित्र मुक्ति कुंड स्थित हैं।\n\n" +
                    "समीप ही ज्वाला माई मंदिर में धरती से प्रवाहित प्राकृतिक गैस द्वारा जलती अखंड दिव्य ज्योति और उसके पास बहता जलस्रोत अद्भुत चमत्कार प्रस्तुत करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated in the ancient Divya Desam canon of Vaishnavism as one of the 108 sacred abodes of Lord Vishnu—and the only one outside India—Muktinath is known in Tibetan Buddhism as Chumig Gyatsa ('Hundred Waters'), revered as a sacred site blessed by Guru Rinpoche (Padmasambhava) during his journey to Tibet. The nearby Kali Gandaki River is the sole source of sacred Shaligram ammonite fossils revered across South Asia.",
                "वैष्णव परंपरा के 108 दिव्य देशम तीर्थों में शामिल मुक्तिनाथ भारत से बाहर स्थित एकमात्र दिव्य देशम है। तिब्बती बौद्ध धर्म में इसे 'चुमिग ग्यात्सा' (सौ जलधाराएँ) कहा जाता है और मान्यता है कि गुरु पद्मसंभव ने तिब्बत यात्रा के दौरान यहाँ ध्यान किया था। समीप की काली गंडकी नदी पावन शालिग्राम शिलाओं का एकमात्र प्राकृतिक स्रोत है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Muktinath unites devout Indian and Nepali pilgrims with international trekkers completing the legendary Annapurna Circuit. Tibetan-influenced Mustang stone villages, apple orchards of Marpha, prayer-wheel alleys, and dramatic trans-Himalayan desert plateaus make the journey itself unforgettable.",
                "आज मुक्तिनाथ भारत-नेपाल के श्रद्धालुओं और विश्व प्रसिद्ध अन्नपूर्णा सर्किट के ट्रेकर्स का पावन संगम है। मुस्तांग के पारंपरिक पाषाण गाँव, मार्फा के सेब बागान और हिमालयी पठार इस यात्रा को जीवन का अनूठा अनुभव बनाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Acclimatize overnight at Jomsom or Kagbeni before ascending to 3,800 m, and dress warmly against brisk Mustang afternoon winds.\n• Walk beneath the 108 Muktidhara spouts, visit the eternal gas flame at Jwala Mai Temple, and admire the monumental hilltop Buddha statue.\n• Pause in picturesque Kagbeni village and apple-famous Marpha along the Kali Gandaki Valley.\n• Look for natural ammonite fossils (Shaligram) displayed by local heritage custodians along the river corridor.",
                "• 3,800 मीटर की ऊँचाई के अनुकूलन हेतु जोमसोम या कागबेनी में रात्रि विश्राम करें और तेज पहाड़ी हवा के लिए गर्म वस्त्र रखें।\n• 108 मुक्तिधारा जलधाराओं, ज्वाला माई अखंड ज्योति और विशाल बुद्ध प्रतिमा के दर्शन अवश्य करें।\n• काली गंडकी घाटी में स्थित सुंदर कागबेनी गाँव और सेबों के लिए प्रसिद्ध मार्फा में अवश्य रुकें।\n• प्रातःकाल आकाश स्वच्छ रहता है—इसलिए दर्शन व फोटोग्राफी सुबह करना सर्वोत्तम है।"
            ),
            bestTimeToVisit = LocalizedText("March to June & September to November", "मार्च से जून और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Travel via Gorakhpur / Sunauli to Pokhara, then continue up Mustang Valley.", "गोरखपुर व सुनौली मार्ग से पोखरा पहुँचकर मुस्तांग घाटी की ओर बढ़ें।"),
                flight = LocalizedText("Scenic 20-minute mountain flight from Pokhara to Jomsom (JMO), followed by a 1-hr drive (22 km) to Muktinath.", "पोखरा से जोमसोम (JMO) तक 20 मिनट की पहाड़ी उड़ान लें, फिर 22 किमी जीप से मुक्तिनाथ पहुँचें।"),
                bus = LocalizedText("4x4 jeeps and highland buses travel directly from Pokhara (175 km) via Beni, Tatopani, and Jomsom.", "पोखरा (175 किमी) से बेनी और जोमसोम होते हुए 4x4 जीप व पहाड़ी बसें सीधे मुक्तिनाथ तक जाती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kagbeni Medieval Mustang Village (12 km)", "कागबेनी प्राचीन गाँव (12 किमी)"),
                LocalizedText("Jomsom & Kali Gandaki Gorge (22 km)", "जोमसोम व काली गंडकी घाटी (22 किमी)"),
                LocalizedText("Marpha Apple Orchard Village (28 km)", "मार्फा सेब ग्राम (28 किमी)")
            ),
            latitude = 28.8167,
            longitude = 83.8713,
            rating = 4.9,
            wikiTitle = "Muktinath",
            commonsQuery = "Muktinath Temple Mustang Nepal Himalayas"
        ),
        TouristPlace(
            id = "np_bhaktapur",
            country = Country.NEPAL,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Bhaktapur Durbar Square", "भक्तपुर दरबार स्क्वायर"),
            region = LocalizedText("Bhaktapur, Kathmandu Valley", "भक्तपुर, काठमांडू घाटी"),
            tagline = LocalizedText(
                "Living medieval Newari city of brick courtyards, ornate woodcarvings & pottery squares",
                "मध्यकालीन नेवारी काष्ठकला, लाल ईंट प्रांगणों और कुम्हार चौक का जीवंत शहर"
            ),
            overview = LocalizedText(
                "Stepping into Bhaktapur Durbar Square feels like entering a timeless medieval open-air museum where centuries-old Newari heritage continues seamlessly in everyday life. Largely pedestrian-only, its brick-paved plazas link masterpieces such as the ornate Golden Gate (Lu Dhwaka), the intricately carved 55-Window Palace, and Vatsala Stone Temple.\n\n" +
                    "A short walk east leads to Taumadhi Square dominated by Nepal's tallest pagoda—the five-story Nyatapola Temple—and onward to Pottery Square, where artisans still spin terracotta bowls on traditional wooden wheels and dry rows of clay vessels in the sun.\n\n" +
                    "Sampling creamy sweet clay-pot 'Juju Dhau' (King Curd) beneath carved peacock windows completes one of South Asia's richest heritage days.",
                "भक्तपुर दरबार स्क्वायर में कदम रखते ही ऐसा अनुभव होता है मानो आप किसी जीवंत मध्यकालीन कला नगरी में प्रवेश कर गए हों। पैदल यात्रियों के लिए सुरक्षित ईंटों से बने इसके विशाल चौकों में भव्य स्वर्ण द्वार, नक्काशीदार 55-खिड़की महल और वत्सला दुर्गा मंदिर अद्वितीय स्थापत्य दर्शाते हैं।\n\n" +
                    "थोड़ी ही दूरी पर तौमढ़ी चौक में नेपाल का सबसे ऊँचा पाँच-मंजिला न्यातापोला मंदिर और कुम्हार चौक स्थित है, जहाँ पारंपरिक चाक पर आज भी मिट्टी के बर्तन बनाए व धूप में सुखाए जाते हैं।\n\n" +
                    "प्रसिद्ध मयूर खिड़की और मिट्टी के कुल्हड़ में मिलने वाले स्वादिष्ट 'जुजु धौ' (शाही दही) का स्वाद इस यात्रा को अविस्मरणीय बनाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in the 12th century by King Ananda Malla, Bhaktapur ('City of Devotees') served as the flourishing capital of the united Malla Kingdom until 1482 and remained an independent royal city-state until 1769. King Bhupatindra Malla commissioned both the iconic 55-Window Palace and the earthquake-resilient Nyatapola Temple in 1702, establishing the golden age of Newari craftsmanship.",
                "12वीं शताब्दी में राजा आनंद मल्ल द्वारा स्थापित भक्तपुर ('भक्तों का नगर') 1482 तक वृहद मल्ल साम्राज्य की राजधानी रहा। 1702 में राजा भूपतींद्र मल्ल ने प्रसिद्ध 55-खिड़की महल और भूकंप-रोधी पाँच-मंजिला न्यातापोला मंदिर का निर्माण कराकर नेवारी कला के स्वर्ण युग की स्थापना की।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A prized UNESCO World Heritage Site, Bhaktapur stands out for its remarkably preserved community culture, woodcarving guilds, lokta paper craft workshops, and joyous Bisket Jatra (Nepali New Year) chariot festival every April. Carefully restored monuments blend gracefully with living markets and neighborhood courtyards.",
                "यूनेस्को विश्व धरोहर भक्तपुर अपनी संरक्षित लोकसंस्कृति, काष्ठकला शालाओं, हस्तनिर्मित कागज और अप्रैल में होने वाले भव्य बिस्केट जात्रा रथ उत्सव के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Wander slowly through all four interconnected heritage squares: Durbar Square, Taumadhi Square, Pottery Square, and Dattatreya Square.\n• Search for the famous 15th-century carved wooden Peacock Window tucked in a quiet lane near Dattatreya Square.\n• Taste authentic Juju Dhau (sweet King Curd) served in fresh earthenware cups and crisp Newari bara pancakes.\n• Stay overnight inside a restored traditional brick guesthouse to enjoy the quiet plazas at dawn.",
                "• दरबार स्क्वायर, तौमढ़ी चौक, कुम्हार चौक और दत्तात्रेय चौक—इन चारों ऐतिहासिक चौकों की पैदल सैर करें।\n• दत्तात्रेय चौक के पास की गली में स्थित 15वीं सदी की प्रसिद्ध लकड़ी की 'मयूर खिड़की' अवश्य देखें।\n• मिट्टी के सकोरे में प्रसिद्ध 'जुजु धौ' दही और पारंपरिक नेवारी व्यंजनों का आनंद लें।\n• प्रातःकालीन शांत सौंदर्य देखने के लिए पुराने शहर के पारंपरिक अतिथिगृह में एक रात ठहरना बेहद सुंदर अनुभव है।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Bisket Jatra in mid-April)", "अक्टूबर से अप्रैल (अप्रैल में बिस्केट जात्रा)"),
            howToReach = HowToReach(
                train = LocalizedText("Accessible via Kathmandu from Indian railheads Raxaul and Gorakhpur.", "काठमांडू होते हुए रक्सौल और गोरखपुर रेलवे स्टेशनों से जुड़ा है।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is only 11 km (~30 min) west.", "त्रिभुवन हवाई अड्डा (KTM) मात्र 11 किमी (30 मिनट) दूर है।"),
                bus = LocalizedText("Frequent buses and cabs run from Kathmandu Ratna Park along the wide Araniko Highway.", "काठमांडू रत्नपार्क से अरनिको राजमार्ग द्वारा नियमित बसें और टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Nyatapola Five-Tier Pagoda (300 m)", "न्यातापोला मंदिर (300 मीटर)"),
                LocalizedText("Changu Narayan UNESCO Temple (6 km)", "चाँगुनारायण मंदिर (6 किमी)"),
                LocalizedText("Nagarkot Sunrise Ridge (17 km)", "नगरकोट सूर्योदय बिंदु (17 किमी)")
            ),
            latitude = 27.6722,
            longitude = 85.4285,
            rating = 4.9,
            wikiTitle = "Bhaktapur_Durbar_Square",
            commonsQuery = "Bhaktapur Durbar Square Nyatapola Nepal"
        ),
        TouristPlace(
            id = "np_patan_durbar",
            country = Country.NEPAL,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Patan Durbar Square", "पाटन दरबार स्क्वायर"),
            region = LocalizedText("Lalitpur, Kathmandu Valley", "ललितपुर, काठमांडू घाटी"),
            tagline = LocalizedText(
                "City of Fine Arts famed for Krishna Mandir, gilded courtyards & bronze sculptors",
                "कृष्ण मंदिर, स्वर्ण प्रांगणों और कांस्य मूर्तिकारों की 'ललित कलाओं की नगरी'"
            ),
            overview = LocalizedText(
                "Just south of Kathmandu across the Bagmati River lies Lalitpur—'City of Beauty'—whose UNESCO-listed Patan Durbar Square holds the densest concentration of classic Newari temples and royal courtyards in all of Nepal. Brick-and-timber pagodas face the magnificent royal palace complex of Sundari Chowk, Mul Chowk, and Keshav Narayan Chowk.\n\n" +
                    "Standing serenely across the brick square is the 17th-century shikhara-style Krishna Mandir, carved entirely from dark stone with delicate friezes narrating episodes of the Ramayana and Mahabharata.\n\n" +
                    "Radiating outward from the square, quiet labyrinthine courtyards (bahals) echo with the rhythmic tapping of master bronze sculptors crafting lost-wax statues just as their ancestors did five centuries ago.",
                "बागमती नदी के दक्षिण में स्थित ललितपुर ('सौंदर्य की नगरी') का पाटन दरबार स्क्वायर नेपाल में पारंपरिक नेवारी मंदिरों और शाही प्रांगणों का सबसे समृद्ध केंद्र है। सुंदरी चौक, मूल चौक और केशव नारायण चौक के सामने भव्य ईंट और काष्ठ मंदिर सुशोभित हैं।\n\n" +
                    "चौक के मध्य 17वीं सदी का अद्वितीय शिखर-शैली 'कृष्ण मंदिर' स्थित है, जो पूरी तरह काले पत्थर से तराशा गया है और इसकी दीवारों पर रामायण व महाभारत के प्रसंग उकेरे गए हैं।\n\n" +
                    "आसपास की गलियों (बहाल) में आज भी पारंपरिक शिल्पकार कांस्य और पीतल की दुर्लभ मूर्तियाँ गढ़ते दिखाई देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Tradition credits Mauryan Emperor Ashoka with visiting Patan in the 3rd century BCE and founding four great corner stupas that still mark the old city perimeter. The royal square attained its architectural splendor during the 16th to 18th centuries under Malla kings Siddhi Narsingh Malla—who built the stone Krishna Mandir in 1637—and Yoga Narendra Malla.",
                "परंपरा के अनुसार तीसरी सदी ईसा पूर्व में सम्राट अशोक ने पाटन की यात्रा कर नगर के चारों कोनों पर चार स्तूप बनवाए थे। 16वीं से 18वीं शताब्दी के बीच मल्ल राजाओं—विशेषकर राजा सिद्धि नरसिंह मल्ल (जिन्होंने 1637 में कृष्ण मंदिर बनवाया)—ने इस दरबार स्क्वायर को स्थापत्य कला के शिखर पर पहुँचाया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Patan blends serene heritage conservation with Kathmandu Valley's most creative contemporary art cafés, boutique courtyards, and the acclaimed Patan Museum inside the palace. Nearby Hiranya Varna Mahavihar (Golden Temple) continues vibrant daily Buddhist rituals, while the grand Rato Machhindranath chariot festival unites the entire city every spring.",
                "आज पाटन पारंपरिक विरासत और आधुनिक कला संस्कृति का सुंदर संगम है। महल के भीतर स्थित पाटन संग्रहालय, समीपवर्ती स्वर्ण मंदिर (हिरण्यवर्ण महाविहार) और वसंत में निकलने वाली भव्य रातो मत्स्येंद्रनाथ रथयात्रा इस नगर की जीवंत आत्मा हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Admire the carved stone balconies of Krishna Mandir, the royal sunken stone bath (Tusha Hiti) inside Sundari Chowk, and the Taleju Bell.\n• Walk five minutes north to the gleaming Golden Temple (Hiranya Varna Mahavihar) and onward to Mahaboudha Temple of 9,000 terracotta Buddhas.\n• Explore artisan metalcraft workshops in Oku Bahal and relax in a hidden courtyard garden café.\n• Visit late afternoon when golden sunlight hits the carved palace windows and locals gather on temple steps.",
                "• कृष्ण मंदिर की पाषाण नक्काशी, सुंदरी चौक का ऐतिहासिक राजसी स्नानकुंड (तुषा हिती) और तलेजु घंटा अवश्य देखें।\n• पाँच मिनट पैदल चलकर स्वर्ण मंदिर (हिरण्यवर्ण महाविहार) और 9,000 टेराकोटा बुद्ध मूर्तियों वाले महाबौद्ध मंदिर के दर्शन करें।\n• ओकु बहाल की गलियों में कांस्य शिल्पकारों की कला देखें और शांत प्रांगण कैफे में विश्राम करें।\n• संध्या के सुनहरे प्रकाश में मंदिर की सीढ़ियों से चौक का जीवंत दृश्य निहारें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Connected via Kathmandu from Raxaul and Gorakhpur Indian railheads.", "काठमांडू होते हुए रक्सौल व गोरखपुर रेलवे स्टेशनों से जुड़ा है।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is just 7 km (~20 min drive).", "त्रिभुवन हवाई अड्डा (KTM) मात्र 7 किमी (20 मिनट) दूर है।"),
                bus = LocalizedText("Only 5 km south of central Kathmandu (Thamel)—a quick 15-minute taxi ride across the Bagmati.", "काठमांडू केंद्र (थामेल) से मात्र 5 किमी दूर टैक्सी या बस से 15 मिनट में पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Golden Temple / Hiranya Varna Mahavihar (400 m)", "स्वर्ण मंदिर पाटन (400 मीटर)"),
                LocalizedText("Patan Museum Palace Wing (100 m)", "पाटन संग्रहालय (100 मीटर)"),
                LocalizedText("Mahaboudha Terracotta Temple (600 m)", "महाबौद्ध मंदिर (600 मीटर)")
            ),
            latitude = 27.6727,
            longitude = 85.3253,
            rating = 4.9,
            wikiTitle = "Patan_Durbar_Square",
            commonsQuery = "Patan Durbar Square Lalitpur Krishna Mandir Nepal"
        ),
        TouristPlace(
            id = "np_kathmandu_durbar",
            country = Country.NEPAL,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Kathmandu Durbar Square", "काठमांडू दरबार स्क्वायर"),
            region = LocalizedText("Basantapur, Kathmandu", "बसंतपुर, काठमांडू"),
            tagline = LocalizedText(
                "Historic Hanuman Dhoka royal complex, Taleju spire & house of the Living Goddess Kumari",
                "हनुमान ढोका राजमहल, तलेजु भवानी मंदिर और जीवित देवी 'कुमारी घर' का ऐतिहासिक केंद्र"
            ),
            overview = LocalizedText(
                "Situated at the bustling heart of old Kathmandu, Basantapur Durbar Square—also known as Hanuman Dhoka—was for centuries the ceremonial seat of Nepal's Malla and Shah monarchs. Across its sprawling brick plazas rise dozens of tiered wooden pagodas, sculpted stone shrines, the nine-story Basantapur Tower, and the towering white Taleju Bhawani Temple.\n\n" +
                    "On the square's southern edge stands the exquisitely wood-carved Kumari Ghar, home of Kathmandu's revered Living Goddess (Kumari), who occasionally glances down from her ornate balcony to bless gathered admirers.\n\n" +
                    "Right beside the palace gates, lively spice alleys of Ason Bazaar and Indra Chowk hum with incense, brassware, and marigold garlands.",
                "पुराने काठमांडू के जीवंत केंद्र में स्थित बसंतपुर (हनुमान ढोका) दरबार स्क्वायर सदियों तक नेपाल के मल्ल और शाह राजाओं का राजकीय केंद्र रहा है। विशाल ईंट प्रांगणों में बहुमंजिला काष्ठ पगोडा मंदिर, नौ-मंजिला बसंतपुर मीनार और भव्य तलेजु भवानी मंदिर सुशोभित हैं।\n\n" +
                    "दक्षिणी छोर पर बारीक काष्ठ नक्काशी से सजा 'कुमारी घर' स्थित है, जहाँ काठमांडू की पूजनीय जीवित देवी (कुमारी) निवास करती हैं।\n\n" +
                    "दरबार के बाहर असन बाजार और इंद्र चौक की ऐतिहासिक गलियाँ मसालों, पीतल के बर्तनों और गेंदे के फूलों की मालाओं से सजी रहती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "While royal foundations date back to the Licchavi era, the square's iconic skyline took shape in the 16th–18th centuries under Malla rulers like King Mahendra Malla (who erected Taleju Temple in 1564) and King Pratap Malla. After unifying Nepal in 1769, King Prithvi Narayan Shah made Hanuman Dhoka the royal palace of the Shah dynasty and built the towering nine-story Basantapur Palace.",
                "यद्यपि इसकी जड़ें लिच्छवी काल तक जाती हैं, किंतु वर्तमान भव्य रूप 16वीं से 18वीं शताब्दी के बीच राजा महेंद्र मल्ल (जिन्होंने 1564 में तलेजु मंदिर बनवाया) और प्रताप मल्ल के काल में निखरा। 1769 में नेपाल के एकीकरण के बाद राजा पृथ्वी नारायण शाह ने यहीं नौ-मंजिला बसंतपुर दरबार का निर्माण कराया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A UNESCO World Heritage Site lovingly restored after the 2015 earthquake—including the iconic Kasthamandap timber pavilion that gave Kathmandu its name—the square remains the dramatic stage for Indra Jatra, Gai Jatra, and Holi celebrations. Locals gather every evening around the massive Kal Bhairav shrine and palace steps.",
                "यूनेस्को विश्व धरोहर इस परिसर का 2015 के भूकंप के बाद ऐतिहासिक काष्ठमंडप सहित भव्य पुनर्निर्माण किया गया है। आज भी यह इंद्र जात्रा, गाई जात्रा और होली जैसे प्रमुख उत्सवों का भव्य मंच है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit the intricately carved courtyard of Kumari Ghar, the colossal stone Kal Bhairav statue, and the restored Kasthamandap pavilion.\n• Walk inside Hanuman Dhoka Palace Museum to explore Nassal Chowk and view the nine-story Basantapur Tower.\n• Follow the historic walking route northeast from the square through Indra Chowk and Ason Market to Thamel.\n• Enjoy traditional Newari tea and pastries on Freak Street (Jhochhen), famed from the 1960s overland trail.",
                "• कुमारी घर के नक्काशीदार प्रांगण, विशाल काल भैरव प्रतिमा और पुनर्निर्मित काष्ठमंडप का अवलोकन करें।\n• हनुमान ढोका महल के भीतर नासल चौक और नौ-मंजिला बसंतपुर दरबार अवश्य देखें।\n• दरबार स्क्वायर से इंद्र चौक और असन बाजार की जीवंत ऐतिहासिक गलियों में पैदल भ्रमण करें।\n• समीप की झोछें (फ्रीक स्ट्रीट) में पारंपरिक चाय और स्थानीय व्यंजनों का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Indra Jatra in September)", "अक्टूबर से अप्रैल (सितंबर में इंद्र जात्रा)"),
            howToReach = HowToReach(
                train = LocalizedText("Connect via Raxaul or Gorakhpur railheads onward to Kathmandu.", "रक्सौल या गोरखपुर रेलवे स्टेशनों से काठमांडू पहुँचें।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is 6.5 km east (~25 min drive).", "त्रिभुवन हवाई अड्डा (KTM) 6.5 किमी दूर है।"),
                bus = LocalizedText("Located right in central Kathmandu—a pleasant 15-minute heritage walk south from Thamel.", "थामेल से मात्र 15 मिनट की पैदल दूरी पर काठमांडू के केंद्र में स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Ason Traditional Spice Market (600 m)", "असन पारंपरिक बाजार (600 मीटर)"),
                LocalizedText("Swayambhunath Hilltop Stupa (2.5 km)", "स्वयंभूनाथ स्तूप (2.5 किमी)"),
                LocalizedText("Garden of Dreams, Kaiser Mahal (1.5 km)", "गार्डन ऑफ ड्रीम्स (1.5 किमी)")
            ),
            latitude = 27.7042,
            longitude = 85.3067,
            rating = 4.8,
            wikiTitle = "Kathmandu_Durbar_Square",
            commonsQuery = "Kathmandu Durbar Square Hanuman Dhoka Nepal"
        ),
        TouristPlace(
            id = "np_chitwan",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Chitwan National Park", "चितवन राष्ट्रीय उद्यान"),
            region = LocalizedText("Sauraha, Terai Nepal", "सौराहा, तराई नेपाल"),
            tagline = LocalizedText(
                "UNESCO subtropical jungle of one-horned rhinos, dugout canoes & Tharu heritage",
                "एक सींग वाले गैंडों, कैनो सफारी और जीवंत थारू संस्कृति का यूनेस्को अभयारण्य"
            ),
            overview = LocalizedText(
                "Resting in Nepal's warm southern Terai lowlands where the Rapti, Narayani, and Reu rivers weave through tall elephant grass and cathedral-like sal forests, Chitwan National Park is one of Asia's premier wildlife sanctuaries. It is a dramatic tropical contrast to Nepal's snowbound Himalayan peaks.\n\n" +
                    "Gliding silently down the misty Rapti River in a hand-carved wooden dugout canoe, travelers spot critically endangered gharial crocodiles basking on sandbanks, vibrant stork-billed kingfishers, and armored greater one-horned rhinoceroses cooling off along reedy shores.\n\n" +
                    "Open-top 4x4 jeep trails deeper into the park reveal Bengal tigers, sloth bears, spotted deer, gaur bison, and over 540 dazzling bird species.",
                "नेपाल के दक्षिणी तराई क्षेत्र में राप्ती और नारायणी नदियों के संगम पर बसा चितवन राष्ट्रीय उद्यान एशिया के सर्वश्रेष्ठ वन्यजीव अभयारण्यों में से एक है। ऊँची हाथी घास और घने साल वनों से भरा यह उष्णकटिबंधीय जंगल नेपाल के बर्फीले पहाड़ों से एकदम अलग रोमांचक संसार प्रस्तुत करता है।\n\n" +
                    "प्रातःकालीन धुंध में राप्ती नदी पर पारंपरिक लकड़ी की नाव (कैनो) में तैरते हुए रेत पर धूप सेकते दुर्लभ घड़ियाल, रंग-बिरंगे पक्षी और शांत विचरण करते एक सींग वाले गैंडे दिखाई देते हैं।\n\n" +
                    "घने जंगल में 4x4 जीप सफारी के दौरान रॉयल बंगाल टाइगर, भालू, चीतल, गौर और 540 से अधिक पक्षी प्रजातियों के दर्शन होते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Protected exclusively as a royal big-game hunting reserve by Nepal's Rana rulers from 1846 until 1951, Chitwan's dense jungles remained remarkably intact. When settlement pressures later threatened wildlife, King Mahendra and conservation pioneers established Chitwan as Nepal's very first National Park in 1973; UNESCO inscribed it as a World Heritage Site in 1984.",
                "1846 से 1951 तक राणा शासकों के शाही शिकार आरक्षित क्षेत्र के रूप में सुरक्षित रहने के कारण चितवन के जंगल अछूते बचे रहे। वन्यजीवों के संरक्षण हेतु 1973 में इसे नेपाल का पहला राष्ट्रीय उद्यान घोषित किया गया और 1984 में यूनेस्को विश्व धरोहर में शामिल किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Chitwan is celebrated worldwide for pioneering zero-poaching conservation years and community buffer-zone forestry that shares tourism benefits with indigenous Tharu villagers. Evenings in Sauraha come alive with rhythmic Tharu stick dances, riverfront sunsets over the Rapti, and conservation visits to the Kasara Gharial Breeding Center.",
                "आज चितवन शून्य-शिकार संरक्षण और स्थानीय थारू समुदाय के साथ सामुदायिक इको-टूरिज्म के लिए विश्व भर में सराहा जाता है। सौराहा में राप्ती नदी के सूर्यास्त और संध्याकालीन थारू लाठी नृत्य का अनुभव अविस्मरणीय होता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pair an early-morning dugout canoe float on the Rapti River with a guided forest walk and full afternoon 4x4 jeep safari.\n• Visit the Gharial Conservation Breeding Center in Kasara to learn how Nepal safeguards its rarest river crocodilian.\n• Explore a traditional mud-walled Tharu village and attend an evening cultural stick-dance performance in Sauraha.\n• Pack neutral forest-toned clothing, binoculars, and light layers for cool misty Terai mornings.",
                "• प्रातःकालीन राप्ती नदी कैनो राइड के साथ गाइडेड फॉरेस्ट वॉक और 4x4 जीप सफारी का आनंद लें।\n• दुर्लभ घड़ियालों के संरक्षण को समझने के लिए कसारा घड़ियाल प्रजनन केंद्र अवश्य जाएँ।\n• सौराहा के पास पारंपरिक थारू गाँव की सैर करें और शाम को थारू सांस्कृतिक नृत्य देखें।\n• जंगल के अनुकूल हल्के रंग के कपड़े, दूरबीन और सुबह की ठंडक के लिए हल्की जैकेट साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Dry grasslands & clear river sightings)", "अक्टूबर से मार्च (स्पष्ट वन्यजीव दर्शन का सर्वोत्तम समय)"),
            howToReach = HowToReach(
                train = LocalizedText("Raxaul Junction (India) is 115 km south; cross Birgunj border smoothly toward Sauraha.", "भारत का रक्सौल जंक्शन 115 किमी दक्षिण में है जहाँ से बीरगंज सीमा होकर सौराहा पहुँचें।"),
                flight = LocalizedText("Bharatpur Airport (BHR) is 18 km away with 20-minute daily flights from Kathmandu and Pokhara.", "भरतपुर हवाई अड्डा (BHR) 18 किमी दूर है; काठमांडू व पोखरा से 20 मिनट की सीधी उड़ानें हैं।"),
                bus = LocalizedText("Daily tourist coaches run from Kathmandu (155 km, 5 hrs) and Pokhara (145 km, 4.5 hrs).", "काठमांडू (5 घंटे) और पोखरा (4.5 घंटे) से प्रतिदिन टूरिस्ट बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bishazari Tal Twenty-Thousand Lakes (10 km)", "बीसहजारी ताल आर्द्रभूमि (10 किमी)"),
                LocalizedText("Kasara Gharial Breeding Center (16 km)", "कसारा घड़ियाल प्रजनन केंद्र (16 किमी)"),
                LocalizedText("Devghat Sacred River Confluence (24 km)", "देवघाट पावन संगम (24 किमी)")
            ),
            latitude = 27.5291,
            longitude = 84.3542,
            rating = 4.8,
            wikiTitle = "Chitwan_National_Park",
            commonsQuery = "Chitwan National Park Nepal rhinoceros Rapti"
        ),
        TouristPlace(
            id = "np_sagarmatha",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Sagarmatha National Park (Everest)", "सगरमाथा राष्ट्रीय उद्यान (एवरेस्ट)"),
            region = LocalizedText("Solukhumbu, Khumbu Himalayas", "सोलुखुम्बु, खुम्बु हिमालय"),
            tagline = LocalizedText(
                "UNESCO roof-of-the-world alpine sanctuary cradling Mount Everest & Sherpa monasteries",
                "माउंट एवरेस्ट, गोक्यो झीलों और शेरपा मठों की 'विश्व की छत' यूनेस्को धरोहर"
            ),
            overview = LocalizedText(
                "Crowning northeastern Nepal from 2,845 meters up to the 8,848.86-meter summit of Mount Everest (Sagarmatha in Nepali, Chomolungma in Sherpa), Sagarmatha National Park is one of the most dramatic mountain wildernesses on Earth. Razor-sharp glaciers, turquoise alpine Gokyo Lakes, roaring Dudh Koshi gorges, and towering peaks including Lhotse, Nuptse, and Ama Dablam define every horizon.\n\n" +
                    "Vibrant Sherpa mountain towns like Namche Bazaar and Khumjung cling to terraced amphitheaters, linked by suspension bridges festooned with prayer flags and ancient carved mani stone walls.\n\n" +
                    "Amid silver birch, rhododendron, and juniper slopes live elusive snow leopards, Himalayan tahrs, musk deer, and iridescent Danphe (Himalayan Monal) pheasants.",
                "2,845 मीटर से लेकर विश्व के सर्वोच्च शिखर माउंट एवरेस्ट (सगरमाथा—8,848.86 मीटर) तक फैला सगरमाथा राष्ट्रीय उद्यान पृथ्वी का सबसे भव्य पर्वतीय अभयारण्य है। विशाल हिमनद, फ़िरोज़ी गोक्यो झीलें, दूध कोसी नदी की घाटियाँ और ल्होत्से व अमा दबलाम जैसी चमचमाती चोटियाँ हर मोड़ पर रोमांच भर देती हैं।\n\n" +
                    "नामचे बाजार और खुमजुंग जैसे जीवंत शेरपा नगर प्रार्थना ध्वजों से सजे झूलते पुलों और नक्काशीदार मणि दीवारों से जुड़े हुए हैं।\n\n" +
                    "यहाँ के अल्पाइन वनों में दुर्लभ हिम तेंदुए, हिमालयी तहर, कस्तूरी मृग और नेपाल के राष्ट्रीय पक्षी रंगीन डाँफे (मोनल) निवास करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Settled over 500 years ago by Sherpa communities migrating across the high Himalayan passes from Tibet, the Khumbu region gained global renown in May 1953 when Tenzing Norgay Sherpa and Sir Edmund Hillary achieved the first historic ascent of Mount Everest. Recognizing its fragile alpine ecology and unique culture, Nepal established Sagarmatha National Park in 1976; UNESCO inscribed it among the world's very first Natural World Heritage Sites in 1979.",
                "पाँच सौ वर्ष से अधिक पहले तिब्बत से आए शेरपा समुदाय द्वारा बसाया गया खुम्बु क्षेत्र मई 1953 में तब विश्व प्रसिद्ध हुआ जब तेनजिंग नोर्गे शेरपा और सर एडमंड हिलेरी ने माउंट एवरेस्ट पर प्रथम ऐतिहासिक विजय प्राप्त की। इसकी नाजुक हिमालयी पारिस्थितिकी की रक्षा हेतु 1976 में इसे राष्ट्रीय उद्यान और 1979 में यूनेस्को विश्व धरोहर घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Sagarmatha balances bucket-list Himalayan trekking—from moderate Namche & Tengboche panoramas to full Everest Base Camp and Gokyo Ri expeditions—with deep Buddhist reverence for sacred mountains. Cozy solar-powered Sherpa teahouses serve steaming dal-bhat and ginger tea while monasteries like Tengboche ring with morning horns against the silhouette of Ama Dablam.",
                "आज सगरमाथा उद्यान नामचे बाजार व तेंगबोचे मठ की सुगम पदयात्रा से लेकर एवरेस्ट बेस कैंप और गोक्यो री जैसे रोमांचक अभियानों का विश्व केंद्र है। पारंपरिक शेरपा टी-हाउसों का आतिथ्य और अमा दबलाम के सामने गूँजते तेंगबोचे मठ के मंत्र इस यात्रा को आध्यात्मिक ऊँचाई देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Even non-mountaineers can enjoy unforgettable Everest panoramas on a well-paced hike to Namche Bazaar, Hotel Everest View, and Tengboche Monastery.\n• Build mandatory acclimatization rest days at Namche Bazaar (3,440 m) and walk slowly ('bistari, bistari') while staying hydrated.\n• Visit the Sherpa Culture Museum and Khumjung School built by Sir Edmund Hillary's Himalayan Trust.\n• Respect local Buddhist custom by always walking to the left of carved mani walls and stupas.",
                "• बिना कठिन पर्वतारोहण के भी नामचे बाजार, एवरेस्ट व्यू पॉइंट और तेंगबोचे मठ तक की सुगम पदयात्रा से माउंट एवरेस्ट के भव्य दर्शन किए जा सकते हैं।\n• 3,440 मीटर ऊँचे नामचे बाजार में ऊँचाई के अनुकूलन हेतु विश्राम दिवस अवश्य रखें और धीरे-धीरे ('बिस्तारै-बिस्तारै') चलें।\n• शेरपा संस्कृति संग्रहालय और सर एडमंड हिलेरी द्वारा स्थापित खुमजुंग विद्यालय अवश्य देखें।\n• बौद्ध परंपरा का सम्मान करते हुए मणि दीवारों और स्तूपों के बाईं ओर से चलें।"
            ),
            bestTimeToVisit = LocalizedText("March to May (Rhododendrons) & October to November (Crystal Skies)", "मार्च से मई और अक्टूबर से नवंबर (स्वच्छ हिमालयी आकाश)"),
            howToReach = HowToReach(
                train = LocalizedText("No direct rail link into high Khumbu; travel via Kathmandu.", "खुम्बु क्षेत्र में रेल मार्ग नहीं है; काठमांडू होकर यात्रा करें।"),
                flight = LocalizedText("Thrilling 35-minute mountain flight from Kathmandu or Ramechhap to Tenzing–Hillary Airport, Lukla (LUA), then trek north.", "काठमांडू या रामेछाप से लुक्ला (LUA) तक 35 मिनट की रोमांचक पर्वतीय उड़ान लें और वहाँ से पदयात्रा प्रारंभ करें।"),
                bus = LocalizedText("Overland jeeps run from Kathmandu to Salleri or Tham Danda for travelers preferring a multi-day approach trek.", "सड़क मार्ग से काठमांडू से सल्लेरी या थामडाँडा तक जीप द्वारा पहुँचकर पैदल मार्ग पकड़ा जा सकता है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Namche Bazaar Sherpa Capital (3,440 m)", "नामचे बाजार (3,440 मीटर)"),
                LocalizedText("Tengboche Monastery Panorama (3,867 m)", "तेंगबोचे मठ (3,867 मीटर)"),
                LocalizedText("Gokyo Turquoise Glacial Lakes (4,790 m)", "गोक्यो हिमझीलें (4,790 मीटर)")
            ),
            latitude = 27.9320,
            longitude = 86.7000,
            rating = 5.0,
            wikiTitle = "Sagarmatha_National_Park",
            commonsQuery = "Sagarmatha National Park Everest Namche Tengboche"
        )
    )
}
