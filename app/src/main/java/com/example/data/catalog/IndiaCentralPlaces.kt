package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaCentralPlaces {
    val places: List<TouristPlace> = listOf(
        // ================= UTTAR PRADESH EXTRAS (in_up) =================
        TouristPlace(
            id = "in_ayodhya_ram_mandir",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_up",
            name = LocalizedText("Shri Ram Janmabhoomi, Ayodhya", "श्री राम जन्मभूमि मंदिर, अयोध्या"),
            region = LocalizedText("Ayodhya, Uttar Pradesh", "अयोध्या, उत्तर प्रदेश"),
            tagline = LocalizedText(
                "Grand Nagara-style sandstone sanctuary along the sacred Saryu River",
                "पावन सरयू नदी के तट पर निर्मित भव्य नागर शैली का श्री राम जन्मभूमि मंदिर"
            ),
            overview = LocalizedText(
                "Rising gracefully in warm pink Bansi Paharpur sandstone across the ancient temple city of Ayodhya, Shri Ram Janmabhoomi Mandir is one of India's most monumental modern spiritual landmarks. Built completely using traditional interlocking stone craftsmanship without iron or steel, its three-tiered Nagara shikharas, 392 intricately carved pillars, and serene Garbhagriha sanctuary draw millions of devotees.\n\n" +
                    "Along the peaceful Saryu River nearby, Ram Ki Paidi's stone ghats glow during golden evening aarti and record-breaking Deepotsav lamp celebrations.",
                "पावन सरयू नदी के तट पर बसी प्राचीन नगरी अयोध्या में गुलाबी बंसी पहाड़पुर बलुआ पत्थर से निर्मित भव्य 'श्री राम जन्मभूमि मंदिर' आधुनिक भारत की ऐतिहासिक आध्यात्मिक धरोहर है। बिना लोहे या स्टील के पारंपरिक शिल्प से निर्मित 392 नक्काशीदार स्तंभ और भव्य गर्भगृह करोड़ों श्रद्धालुओं की आस्था का केंद्र हैं।\n\n" +
                    "पास ही सरयू नदी के राम की पैड़ी घाटों पर संध्या आरती और विश्व-प्रसिद्ध दीपोत्सव का दिव्य दृश्य मन को मोह लेता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated across millennia as the ancient Kosala capital of Lord Rama in Valmiki's Ramayana, Ayodhya saw renewed temple architecture inaugurated in January 2024 following the historic Supreme Court verdict, designed by master temple architects of the Sompura lineage.",
                "महर्षि वाल्मीकि की रामायण में कोसल की राजधानी के रूप में वर्णित अयोध्या में ऐतिहासिक न्यायालय निर्णय के पश्चात सोमपुरा वास्तुकार परंपरा द्वारा निर्मित भव्य मंदिर का लोकार्पण जनवरी 2024 में हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Ayodhya seamlessly pairs ancient ghats, Hanuman Garhi, and Kanak Bhawan with clean pedestrian heritage corridors, Vedic chants, and vibrant festival spirit year-round.",
                "आज अयोध्या में प्राचीन हनुमानगढ़ी, कनक भवन और सरयू घाटों के साथ स्वच्छ धरोहर गलियारे और उत्सवमय आध्यात्मिक वातावरण देखने को मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Ram Ki Paidi at sunset for peaceful Saryu Aarti and glowing ghat reflections.\n• Include nearby Hanuman Garhi and Kanak Bhawan on your heritage walk.\n• Carry minimal bags as electronic lockers are strictly checked at temple entry.",
                "• सूर्यास्त के समय राम की पैड़ी पर पावन सरयू आरती का दर्शन अवश्य करें।\n• दर्शन मार्ग में पास के हनुमानगढ़ी और कनक भवन मंदिर भी जाएँ।\n• मंदिर प्रवेश हेतु कम से कम सामान साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and Ram Navami / Deepotsav)", "अक्टूबर से मार्च (तथा रामनवमी व दीपोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Ayodhya Dham Junction (AY) connects with Vande Bharat and express trains from Delhi, Lucknow, and Varanasi.", "अयोध्या धाम जंक्शन (AY) से वंदे भारत व एक्सप्रेस ट्रेनें दिल्ली, लखनऊ और वाराणसी से जुड़ी हैं।"),
                flight = LocalizedText("Maharishi Valmiki International Airport, Ayodhya (8 km).", "महर्षि वाल्मीकि अंतरराष्ट्रीय हवाई अड्डा, अयोध्या (8 किमी)।"),
                bus = LocalizedText("Well connected via Lucknow–Gorakhpur NH-27 expressways by UPSRTC buses.", "लखनऊ-गोरखपुर NH-27 से नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Hanuman Garhi & Kanak Bhawan (1 km)", "हनुमानगढ़ी और कनक भवन (1 किमी)"),
                LocalizedText("Ram Ki Paidi Saryu Ghats (2 km)", "राम की पैड़ी सरयू घाट (2 किमी)")
            ),
            latitude = 26.7956,
            longitude = 82.1943,
            rating = 4.9,
            wikiTitle = "Ram_Mandir",
            commonsQuery = "Ayodhya Ram Mandir temple Uttar Pradesh"
        ),
        TouristPlace(
            id = "in_fatehpur_sikri",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_up",
            name = LocalizedText("Fatehpur Sikri", "फ़तेहपुर सीकरी"),
            region = LocalizedText("Agra District, Uttar Pradesh", "आगरा जिला, उत्तर प्रदेश"),
            tagline = LocalizedText(
                "Abandoned 16th-century UNESCO red sandstone imperial capital of Emperor Akbar",
                "सम्राट अकबर द्वारा बसाई गई लाल बलुआ पत्थर की यूनेस्को विश्व धरोहर शाही राजधानी"
            ),
            overview = LocalizedText(
                "Crowning a red sandstone ridge 38 kilometers west of Agra, Fatehpur Sikri stands remarkably preserved exactly as its Mughal court left it over four centuries ago. Entering beneath the soaring 54-meter Buland Darwaza—among the tallest gateways on Earth—visitors wander through serene white marble courtyards of Salim Chishti's Dargah into Emperor Akbar's imperial palace.\n\n" +
                    "Inside the royal enclave, the five-tiered Panch Mahal, sculpted lotus-pillar Diwan-i-Khas, and Jodhabai's Palace fuse Rajput, Gujarati, and Persian stonework into breathtaking harmony.",
                "आगरा से 38 किमी पश्चिम में ऊँचे पठार पर बसी फ़तेहपुर सीकरी चार शताब्दियों बाद भी लगभग अपने मूल वैभव में सुरक्षित है। विश्व के सबसे ऊँचे द्वारों में से एक 54 मीटर ऊँचे बुलंद दरवाज़े से प्रवेश कर यात्री शेख सलीम चिश्ती की सफेद संगमरमर दरगाह और सम्राट अकबर के शाही महलों में पहुँचते हैं।\n\n" +
                    "पंच महल, कमल-स्तंभ वाला दीवान-ए-खास और जोधाबाई महल राजपूत, गुजराती और मुगल स्थापत्य कला के अद्भुत संगम को दर्शाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1571 by Mughal Emperor Akbar to honor Sufi saint Sheikh Salim Chishti—who foretold the birth of his heir Jahangir—Sikri served as the vibrant Mughal capital until 1585 when strategic shifts toward Lahore and acute water shortages led to its abandonment.",
                "1571 में मुगल सम्राट अकबर ने सूफी संत शेख सलीम चिश्ती के सम्मान में इस नगर की स्थापना की। 1585 तक यह मुगल साम्राज्य की राजधानी रही, जिसके बाद जल की कमी और रणनीतिक कारणों से राजधानी स्थानांतरित हो गई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today a UNESCO World Heritage Site, Fatehpur Sikri enchants travelers with hushed courtyard breezes, qawwali echoes near the dargah, and warm sandstone reflections against golden sunsets.",
                "आज यूनेस्को विश्व धरोहर फ़तेहपुर सीकरी शांत आँगनों, दरगाह की आध्यात्मिक गूँज और सूर्यास्त की लाल आभा के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb through Buland Darwaza to Jama Masjid courtyard and Panch Mahal.\n• Look inside Diwan-i-Khas at the single central carved lotus column.\n• Combine easily as a morning or afternoon excursion from Agra.",
                "• बुलंद दरवाज़ा, जामा मस्जिद और पंच महल के पाँचों स्तरों की वास्तुकला देखें।\n• दीवान-ए-खास के मध्य स्थित अनूठे नक्काशीदार कमल-स्तंभ को अवश्य निहारें।\n• आगरा यात्रा के साथ आधे दिन के भ्रमण में इसे आसानी से शामिल किया जा सकता है।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Agra Cantt (38 km) or Fatehpur Sikri Station (1.5 km).", "आगरा कैंट (38 किमी) या फ़तेहपुर सीकरी स्टेशन (1.5 किमी)।"),
                flight = LocalizedText("Agra Airport (33 km) or Jaipur Airport (200 km).", "आगरा हवाई अड्डा (33 किमी) या जयपुर हवाई अड्डा (200 किमी)।"),
                bus = LocalizedText("Frequent UPSRTC buses and taxis run from Agra Idgah Bus Stand via NH-21.", "आगरा ईदगाह बस स्टैंड से NH-21 द्वारा नियमित बसें और टैक्सी उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Keoladeo National Park, Bharatpur (22 km)", "केवलादेव राष्ट्रीय उद्यान, भरतपुर (22 किमी)"),
                LocalizedText("Taj Mahal & Agra Fort (38 km)", "ताजमहल व आगरा किला (38 किमी)")
            ),
            latitude = 27.0945,
            longitude = 77.6679,
            rating = 4.8,
            wikiTitle = "Fatehpur_Sikri",
            commonsQuery = "Fatehpur Sikri Buland Darwaza Panch Mahal"
        ),

        // ================= RAJASTHAN EXTRAS (in_rj) =================
        TouristPlace(
            id = "in_udaipur_city_palace",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_rj",
            name = LocalizedText("City Palace & Lake Pichola, Udaipur", "सिटी पैलेस और पिछोला झील, उदयपुर"),
            region = LocalizedText("Udaipur, Rajasthan", "उदयपुर, राजस्थान"),
            tagline = LocalizedText(
                "Glowing honey-marble Mewar palace complex mirrored on the tranquil waters of Lake Pichola",
                "पिछोला झील के शांत जल में प्रतिबिंबित मेवाड़ का भव्य संगमरमर राजप्रासाद"
            ),
            overview = LocalizedText(
                "Rising majestically along the eastern shore of shimmeringly blue Lake Pichola, the City Palace of Udaipur is Rajasthan's largest and most romantic royal palace complex. Overlooking the floating marble Lake Palace and Jag Mandir island, its sprawling facades unite fortified bastions with delicate jharokha balconies, mirrored peacock courtyards (Mor Chowk), and cool inlaid marble halls.\n\n" +
                    "Gliding across Lake Pichola by boat at sunset while the golden Aravalli hills glow behind the illuminated palace creates one of India's most unforgettable scenes.",
                "नीली पिछोला झील के पूर्वी तट पर भव्यता से खड़ा उदयपुर का 'सिटी पैलेस' राजस्थान का सबसे बड़ा और सुंदर राजप्रासाद परिसर है। झील के बीच स्थित लेक पैलेस और जग मंदिर द्वीपों की ओर निहारते इसके झरोखे, मोर चौक की शीशे की कलाकारी और संगमरमर के आँगन मेवाड़ की गौरवगाथा सुनाते हैं।\n\n" +
                    "सूर्यास्त के समय पिछोला झील में नौका विहार करते हुए जगमगाते महल और अरावली पहाड़ियों का दृश्य अत्यंत स्वप्निल होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Begun in 1559 by Maharana Udai Singh II after shifting the Mewar capital from Chittorgarh to the serene valley of lakes, successive Maharanas expanded the palace over four centuries while preserving unwavering Mewar heritage.",
                "1559 में महाराणा उदय सिंह द्वितीय द्वारा मेवाड़ की राजधानी के रूप में स्थापित इस महल का विस्तार चार शताब्दियों तक मेवाड़ के उत्तराधिकारी महाराणाओं द्वारा किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today its museum wings display royal Mewar armor, miniature paintings, and crystal collections, surrounded by artisan lanes, lakeside cafés, and folk music performances at Bagore Ki Haveli.",
                "आज इसके संग्रहालय में मेवाड़ के शाही शस्त्र, लघु चित्रकला और क्रिस्टल संग्रह सुरक्षित हैं, जबकि पास ही बागोर की हवेली में राजस्थानी लोक नृत्य का आनंद लिया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take an afternoon boat ride from Rameshwar Ghat to visit Jag Mandir Island.\n• Admire the mosaic peacocks inside Mor Chowk and Sunset views from Karni Mata hill or Ambrai Ghat.\n• Visit nearby Saheliyon-ki-Bari and Monsoon Palace (Sajjangarh).",
                "• रमेश्वर घाट से नौका द्वारा जग मंदिर द्वीप की सैर अवश्य करें।\n• मोर चौक के मोज़ेक मयूर और अंबराई घाट से महल का सूर्यास्त प्रतिबिंब निहारें।\n• पास स्थित सहेलियों की बाड़ी और सज्जनगढ़ मानसून पैलेस भी देखें।"
            ),
            bestTimeToVisit = LocalizedText("September to March", "सितंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Udaipur City Railway Station (UDZ) is 3 km from City Palace.", "उदयपुर सिटी रेलवे स्टेशन (UDZ) महल से मात्र 3 किमी दूर है।"),
                flight = LocalizedText("Maharana Pratap Airport, Dabok (UDR) is 22 km away.", "महाराणा प्रताप हवाई अड्डा, डबोक (UDR) 22 किमी दूर है।"),
                bus = LocalizedText("Frequent sleeper and RSRTC luxury buses link Udaipur with Jaipur, Ahmedabad, Jodhpur, and Delhi.", "जयपुर, अहमदाबाद, जोधपुर और दिल्ली से नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jag Mandir & Lake Pichola Boat Jetty (0.5 km)", "जग मंदिर और पिछोला झील (0.5 किमी)"),
                LocalizedText("Sajjangarh Monsoon Palace (9 km)", "सज्जनगढ़ मानसून पैलेस (9 किमी)")
            ),
            latitude = 24.5764,
            longitude = 73.6835,
            rating = 4.9,
            wikiTitle = "City_Palace,_Udaipur",
            commonsQuery = "City Palace Udaipur Lake Pichola Rajasthan"
        ),
        TouristPlace(
            id = "in_mehrangarh_jodhpur",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_rj",
            name = LocalizedText("Mehrangarh Fort, Jodhpur", "मेहरानगढ़ दुर्ग, जोधपुर"),
            region = LocalizedText("Jodhpur, Rajasthan", "जोधपुर, राजस्थान"),
            tagline = LocalizedText(
                "Formidable 120 m hilltop sandstone citadel towering above the iconic Blue City of Marwar",
                "मारवाड़ के प्रसिद्ध 'ब्लू सिटी' के ऊपर 120 मीटर ऊँची पहाड़ी पर खड़ा अजेय दुर्ग"
            ),
            overview = LocalizedText(
                "Rising sheer from a 120-meter perpendicular cliff directly above the indigo-painted houses of Jodhpur's Old City, Mehrangarh Fort is one of India's most awe-inspiring citadels. Entering through seven massive battle-scarred gates leads into exquisite sandstone palaces—Phool Mahal, Sheesh Mahal, and Moti Mahal—filled with delicate latticework and priceless Marwar treasures.\n\n" +
                    "From its sweeping cannon ramparts unfolds the surreal sea of blue rooftops stretching toward the Thar edge.",
                "जोधपुर के नीले रंग में रँगे पुराने शहर के ऊपर 120 मीटर ऊँची खड़ी चट्टान पर स्थित 'मेहरानगढ़ दुर्ग' भारत के सबसे भव्य और अजेय किलों में से एक है। सात विशाल प्रवेश द्वारों से भीतर जाने पर फूल महल, शीश महल और मोती महल की बारीक नक्काशी व जालीदार झरोखे अचंभित कर देते हैं।\n\n" +
                    "किले की विशाल प्राचीर से नीचे फैले नीले मकानों का विहंगम दृश्य अत्यंत मनमोहक दिखाई देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1459 CE by Rao Jodha, the founder of Jodhpur and chieftain of the Rathore clan, Mehrangarh was strengthened over generations into an unconquered royal bastion preserving centuries of Marwar court heritage.",
                "1459 ईस्वी में जोधपुर के संस्थापक राव जोधा द्वारा निर्मित मेहरानगढ़ दुर्ग पीढ़ियों तक राठौड़ वंश की अजेय शक्ति और समृद्ध राजस्थानी कला का केंद्र रहा।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Renowned worldwide as one of India's finest curated heritage museums, Mehrangarh hosts the acclaimed Rajasthan International Folk Festival (RIFF) beneath autumn full moons.",
                "भारत के सर्वश्रेष्ठ संरक्षित दुर्ग संग्रहालयों में शामिल मेहरानगढ़ प्रतिवर्ष विश्व-प्रसिद्ध राजस्थान अंतरराष्ट्रीय लोक महोत्सव (RIFF) की मेजबानी करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Use the detailed museum audio guide while walking through the royal palaces.\n• Step out onto the Chamunda Mata rampart for iconic Blue City views.\n• Visit the gleaming white marble Jaswant Thada cenotaph just down the hillside road.",
                "• महलों का इतिहास गहराई से जानने के लिए संग्रहालय के ऑडियो गाइड का उपयोग करें।\n• ब्लू सिटी के विहंगम नजारे हेतु चामुंडा माता प्राचीर पर अवश्य जाएँ।\n• पहाड़ी मार्ग पर नीचे स्थित श्वेत संगमरमर के जसवंत थड़ा का भी भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Jodhpur Junction (JU) is 4 km away with direct trains from Delhi, Jaipur, and Mumbai.", "जोधपुर जंक्शन (JU) 4 किमी दूर है।"),
                flight = LocalizedText("Jodhpur Airport (JDH) is 7 km away.", "जोधपुर हवाई अड्डा (JDH) 7 किमी दूर है।"),
                bus = LocalizedText("Frequent buses connect Jaipur, Udaipur, Jaisalmer, and Bikaner to Jodhpur.", "जयपुर, उदयपुर, जैसलमेर और बीकानेर से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jaswant Thada (1 km)", "जसवंत थड़ा (1 किमी)"),
                LocalizedText("Umaid Bhawan Palace Museum (6 km)", "उम्मेद भवन पैलेस (6 किमी)")
            ),
            latitude = 26.2986,
            longitude = 73.0185,
            rating = 4.9,
            wikiTitle = "Mehrangarh",
            commonsQuery = "Mehrangarh Fort Jodhpur Blue City"
        ),
        TouristPlace(
            id = "in_jaisalmer_fort",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_rj",
            name = LocalizedText("Jaisalmer Golden Fort & Sam Dunes", "जैसलमेर सोनार दुर्ग और सैम के टीले"),
            region = LocalizedText("Jaisalmer, Rajasthan", "जैसलमेर, राजस्थान"),
            tagline = LocalizedText(
                "Living UNESCO honey-gold sandcastle citadel rising like a mirage from the Thar Desert",
                "थार मरुस्थल में सुनहरी रेत के बीच बसा जीवंत यूनेस्को 'सोनार किला'"
            ),
            overview = LocalizedText(
                "Emerging from the golden plains of the Thar Desert on Trikuta Hill, Jaisalmer Fort—affectionately called Sonar Quila ('Golden Fort')—is one of the very few living inhabited forts left on Earth. Built of warm yellow sandstone that glows like molten gold at sunset, its winding lanes shelter ornate Jain temples, carved havelis, heritage homes, and rooftop cafés.\n\n" +
                    "West of town, the sweeping Sam and Khuri desert dunes invite camel safaris, Manganiyar folk music, and crystal starlight nights.",
                "त्रिकुटा पहाड़ी पर थार मरुस्थल की सुनहरी भूमि से उभरा जैसलमेर का 'सोनार किला' विश्व के उन गिने-चुने जीवंत दुर्गों में से एक है जहाँ आज भी हजारों परिवार निवास करते हैं। पीले बलुआ पत्थर से बना यह दुर्ग सूर्यास्त के समय पिघले सोने सा चमक उठता है, जिसके भीतर प्राचीन जैन मंदिर और नक्काशीदार हवेलियाँ स्थित हैं।\n\n" +
                    "नगर के पश्चिम में सैम और खुरी के विशाल रेतीले टीलों पर ऊँट सफारी, मांगणियार लोक संगीत और तारों भरी रातें अद्भुत अनुभव देती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 1156 CE by Bhati Rajput ruler Rawal Jaisal along lucrative Silk Route spice-and-silk trails, Jaisalmer grew fabulously wealthy, inspiring merchants to carve intricate yellow-stone mansions like Patwon Ki Haveli.",
                "1156 ईस्वी में भाटी राजपूत शासक रावल जैसल द्वारा सिल्क रूट व्यापार मार्ग पर निर्मित यह दुर्ग अद्वितीय समृद्धि का केंद्र रहा, जिसकी झलक पटवों की हवेली जैसी कलात्मक हवेलियों में दिखती है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Recognized among the UNESCO Hill Forts of Rajasthan, Sonar Quila thrives as a living desert community celebrated during the vibrant winter Desert Festival.",
                "राजस्थान के यूनेस्को पहाड़ी दुर्गों में शामिल सोनार किला आज भी जीवंत मरुस्थलीय संस्कृति और शीतकालीन 'मरु महोत्सव' के लिए विश्व प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Explore the intricately carved 12th–15th century Jain temples inside the fort and Patwon Ki Haveli below.\n• Watch sunrise over Gadisar Lake before sunset on Sam Sand Dunes.\n• Walk gently through living fort lanes respecting local heritage structures.",
                "• किले के भीतर प्राचीन जैन मंदिरों और बाहर स्थित पटवों की हवेली की अद्भुत नक्काशी देखें।\n• गड़ीसर झील पर सूर्योदय और शाम को सैम के रेतीले टीलों पर सूर्यास्त का आनंद लें।\n• जीवंत दुर्ग की संकरी गलियों में स्थानीय निवासियों की संस्कृति का सम्मान करें।"
            ),
            bestTimeToVisit = LocalizedText("November to February (cool desert sunshine & Desert Festival)", "नवंबर से फरवरी (सुहावना मरुस्थलीय मौसम और मरु महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Jaisalmer Railway Station (JSM) connects directly with Jodhpur, Jaipur, and Delhi.", "जैसलमेर रेलवे स्टेशन (JSM) जोधपुर, जयपुर व दिल्ली से सीधा जुड़ा है।"),
                flight = LocalizedText("Jaisalmer Airport (JSA) seasonal flights; Jodhpur Airport (280 km).", "जैसलमेर हवाई अड्डा (JSA) या जोधपुर हवाई अड्डा (280 किमी)।"),
                bus = LocalizedText("Overnight sleeper and RSRTC buses run from Jodhpur, Bikaner, and Jaipur.", "जोधपुर, बीकानेर और जयपुर से रात्रिकालीन बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Patwon Ki Haveli & Gadisar Lake (1.5 km)", "पटवों की हवेली व गड़ीसर झील (1.5 किमी)"),
                LocalizedText("Sam Sand Dunes (40 km)", "सैम के रेतीले टीले (40 किमी)")
            ),
            latitude = 26.9124,
            longitude = 70.9128,
            rating = 4.9,
            wikiTitle = "Jaisalmer_Fort",
            commonsQuery = "Jaisalmer Fort Sonar Quila Rajasthan"
        ),

        // ================= MADHYA PRADESH EXTRAS (in_mp) =================
        TouristPlace(
            id = "in_sanchi_stupa",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_mp",
            name = LocalizedText("Great Stupa at Sanchi", "साँची का महान स्तूप"),
            region = LocalizedText("Raisen District, Madhya Pradesh", "रायसेन जिला, मध्य प्रदेश"),
            tagline = LocalizedText(
                "India's oldest surviving stone Buddhist sanctuary crowned by Mauryan gateways and Ashokan pillar",
                "मौर्यकालीन अशोक स्तंभ और नक्काशीदार तोरण द्वारों से सजा भारत का प्राचीनतम पाषाण बौद्ध स्तूप"
            ),
            overview = LocalizedText(
                "Crowning a serene sandstone hilltop above rolling Malwa plains, the Buddhist Monuments at Sanchi preserve India's earliest surviving monumental stone architecture and stand as a UNESCO World Heritage Site. Towering at the center is the Great Stupa (Stupa No. 1), a massive hemispherical dome surrounded by four breathtakingly carved sandstone gateways (Toranas) illustrating Jataka tales and episodes from the Buddha's life without a single human figure of the Buddha himself.\n\n" +
                    "Beside the southern gateway stands the polished stump of Emperor Ashoka's Lion Capital pillar, echoing India's national emblem.",
                "मालवा के शांत पठार के ऊपर पहाड़ी पर स्थित 'साँची के बौद्ध स्मारक' भारत की प्राचीनतम सुरक्षित पाषाण वास्तुकला और यूनेस्को विश्व धरोहर स्थल हैं। केंद्र में स्थित महान स्तूप (स्तूप संख्या 1) के चारों ओर चार भव्य तोरण द्वार हैं, जिन पर जातक कथाओं और बुद्ध के जीवन के प्रसंगों को सूक्ष्मता से उकेरा गया है।\n\n" +
                    "दक्षिणी द्वार के पास सम्राट अशोक के सिंह-स्तंभ का मूल आधार आज भी भारत के राष्ट्रीय चिह्न के गौरव को दर्शाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally commissioned in brick by Mauryan Emperor Ashoka in the 3rd century BCE after embracing peace, the stupa was encased in stone and enriched with its extraordinary sculpted Toranas under the Shunga and Satavahana rulers in the 2nd–1st centuries BCE.",
                "तीसरी शताब्दी ईसा पूर्व में मौर्य सम्राट अशोक द्वारा निर्मित इस स्तूप को शुंग और सातवाहन काल में विशाल पाषाण आवरण व अद्वितीय नक्काशीदार तोरण द्वारों से अलंकृत किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Sanchi's hillside lawns welcome contemplative pilgrims from Sri Lanka, Japan, and Thailand alongside heritage travelers admiring timeless Indian sculptural storytelling.",
                "आज साँची का शांत परिसर विश्व भर के बौद्ध तीर्थयात्रियों और भारतीय शिल्पकला के प्रशंसकों का प्रमुख केंद्र है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Examine all four intricately carved Torana gateways clockwise along the circumambulatory path.\n• Visit the Archaeological Museum at the hill base to see the original four-lion Ashokan capital.\n• Combine easily with nearby Udayagiri Caves and Vidisha.",
                "• चारों तोरण द्वारों की अद्भुत नक्काशी को घड़ी की दिशा में परिक्रमा करते हुए ध्यान से देखें।\n• तलहटी स्थित पुरातत्व संग्रहालय में मूल अशोक सिंह-स्तंभ शीर्ष का दर्शन अवश्य करें।\n• पास की उदयगिरि गुफाओं और विदिशा की सैर भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Bhopal Junction / Rani Kamalapati (48 km) or Vidisha Station (10 km).", "भोपाल जंक्शन (48 किमी) या विदिशा स्टेशन (10 किमी)।"),
                flight = LocalizedText("Raja Bhoj Airport, Bhopal (55 km).", "राजा भोज हवाई अड्डा, भोपाल (55 किमी)।"),
                bus = LocalizedText("Frequent buses and cabs run from Bhopal and Vidisha directly to Sanchi.", "भोपाल और विदिशा से साँची के लिए नियमित बसें व टैक्सी चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Udayagiri Rock-Cut Caves (11 km)", "उदयगिरि गुफाएँ (11 किमी)"),
                LocalizedText("Bhimbetka Rock Shelters (90 km)", "भीमबेटका शैलाश्रय (90 किमी)")
            ),
            latitude = 23.4793,
            longitude = 77.7399,
            rating = 4.9,
            wikiTitle = "Sanchi",
            commonsQuery = "Great Stupa Sanchi Madhya Pradesh Torana"
        ),
        TouristPlace(
            id = "in_kanha_national_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_mp",
            name = LocalizedText("Kanha Tiger Reserve", "कान्हा टाइगर रिज़र्व"),
            region = LocalizedText("Mandla & Balaghat, Madhya Pradesh", "मंडला व बालाघाट, मध्य प्रदेश"),
            tagline = LocalizedText(
                "Sal forest meadows that inspired Kipling's Jungle Book and saved the hardground Barasingha",
                "रूडयार्ड किपलिंग की 'जंगल बुक' का प्रेरणास्रोत और बारहसिंगा संरक्षण की सफल भूमि"
            ),
            overview = LocalizedText(
                "Blanketing nearly 940 square kilometers of towering sal forests, golden bamboo thickets, and lush sunlit meadows (maidans) across the Maikal Hills, Kanha Tiger Reserve is celebrated as one of Asia's finest wildlife sanctuaries. Its emerald valleys shelter thriving Bengal tigers, leopards, packs of Indian wild dogs (dholes), sloth bears, and the world's only surviving population of hardground Barasingha—the 'Jewel of Kanha.'",
                "मैकल पहाड़ियों में 940 वर्ग किलोमीटर में फैले साल वनों, बाँस के झुरमुटों और सुनहरे घास के मैदानों से सजा 'कान्हा टाइगर रिज़र्व' एशिया के सर्वश्रेष्ठ वन्यजीव उद्यानों में से एक है। यहाँ की हरी-भरी घाटियाँ बंगाल टाइगर, तेंदुए, जंगली कुत्ते (ढोल), भालू और विश्व के एकमात्र 'हार्डग्राउंड बारहसिंगा' का सुरक्षित आवास हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Protected as a reserve forest since 1879 and declared a National Park in 1955 before joining Project Tiger in 1973, Kanha achieved one of global conservation's greatest triumphs by rescuing the Barasingha from just 66 individuals to over a thousand today.",
                "1879 में संरक्षित वन, 1955 में राष्ट्रीय उद्यान और 1973 में प्रोजेक्ट टाइगर में शामिल हुए कान्हा ने मात्र 66 बचे बारहसिंगों की आबादी को एक हजार से अधिक तक पहुँचाकर विश्व-स्तरीय संरक्षण की मिसाल कायम की।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Kanha sets India's gold standard for well-managed safari zones—Kanha, Kisli, Mukki, and Sarhi—supported by tribal Baiga and Gond naturalists.",
                "आज कान्हा, किसली, मुक्की और सरही सफारी ज़ोन स्थानीय बैगा व गोंड प्रकृति-गाइडों के सहयोग से भारत में उत्कृष्ट वन्यजीव पर्यटन का आदर्श हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book morning safaris in Kisli, Kanha, or Mukki zones through the MP Forest portal ahead of travel.\n• Look out for Barasingha herds grazing beside misty meadows and tiger alarm calls along bamboo ridges.\n• Dress in layered earth tones for chilly dawn jeep rides.",
                "• यात्रा से पहले MP वन पोर्टल से किसली, कान्हा या मुक्की ज़ोन की सुबह की सफारी बुक करें।\n• कोहरे भरी सुबह में मैदानों में चरते बारहसिंगों और बाँस के जंगलों में वन्यजीवों का अवलोकन करें।\n• भोर की ठंडी सफारी के लिए हल्के प्राकृतिक रंगों के गर्म कपड़े पहनें।"
            ),
            bestTimeToVisit = LocalizedText("November to June (closed during monsoon July–September)", "नवंबर से जून (मानसून जुलाई-सितंबर में बंद)"),
            howToReach = HowToReach(
                train = LocalizedText("Jabalpur Junction (160 km) or Gondia Junction (145 km).", "जबलपुर जंक्शन (160 किमी) या गोंदिया जंक्शन (145 किमी)।"),
                flight = LocalizedText("Jabalpur Airport (JLR) is 160 km; Nagpur Airport is 250 km.", "जबलपुर हवाई अड्डा (160 किमी) या नागपुर हवाई अड्डा (250 किमी)।"),
                bus = LocalizedText("Connected via Mandla and Balaghat highways to Khatia/Kisli and Mukki safari gates.", "मंडला और बालाघाट मार्ग से खटिया/किसली व मुक्की गेट तक सड़क सुविधा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bamni Dadar Sunset Point (inside park)", "बामनी दादर सनसेट पॉइंट (उद्यान के भीतर)"),
                LocalizedText("Mandla Ramnagar Fort (55 km)", "रामनगर किला, मंडला (55 किमी)")
            ),
            latitude = 22.3345,
            longitude = 80.6115,
            rating = 4.9,
            wikiTitle = "Kanha_Tiger_Reserve",
            commonsQuery = "Kanha National Park tiger Barasingha"
        ),
        TouristPlace(
            id = "in_bhedaghat_dhuandhar",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_mp",
            name = LocalizedText("Bhedaghat & Dhuandhar Falls", "भेड़ाघाट और धुआँधार जलप्रपात"),
            region = LocalizedText("Jabalpur, Madhya Pradesh", "जबलपुर, मध्य प्रदेश"),
            tagline = LocalizedText(
                "Mighty Narmada plunging through towering 30 m white-and-blue Marble Rocks gorge",
                "30 मीटर ऊँची सफेद संगमरमर की चट्टानों के बीच गरजती नर्मदा और धुआँधार जलप्रपात"
            ),
            overview = LocalizedText(
                "Along the sacred Narmada River 22 kilometers west of Jabalpur unfolds one of India's most startling geological wonders: Bhedaghat. Here the broad river narrows suddenly to plunge 30 meters into a thunderous cloud of silver mist aptly named Dhuandhar Falls ('Smoke Cascade'), before gliding silently between soaring vertical walls of gleaming white, pink, and sky-blue marble stretching for kilometers.",
                "जबलपुर से 22 किमी पश्चिम में पावन नर्मदा नदी भारत के सबसे अनूठे प्राकृतिक चमत्कारों में से एक 'भेड़ाघाट' का निर्माण करती है। यहाँ विशाल नदी अचानक संकरी होकर 30 मीटर नीचे गिरती है और जल-कणों के धुएँ जैसा बादल बनाती है—जिसे 'धुआँधार जलप्रपात' कहा जाता है। इसके बाद नदी ऊँची सफेद और हल्की नीली संगमरमर चट्टानों की अद्भुत घाटी से होकर बहती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Carved over millions of years through ancient magnesium-limestone marble formations, the gorge overlooks the nearby 10th-century circular Chausath Yogini Temple erected during the Kalachuri dynasty.",
                "लाखों वर्षों में मैग्नीशियम-चूना पत्थर की चट्टानों को काटकर बनी इस घाटी के पास पहाड़ी पर 10वीं शताब्दी का कलचुरी कालीन भव्य 'चौसठ योगिनी मंदिर' स्थित है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today boatmen row visitors smoothly past glittering moonlit marble cliffs while reciting folk couplets, paired with a scenic cable-car ride spanning right over roaring Dhuandhar Falls.",
                "आज नाव चालक लोक दोहे सुनाते हुए पर्यटकों को चाँदनी में चमकती संगमरमर की चट्टानों के बीच ले जाते हैं और धुआँधार जलप्रपात के ऊपर रोपवे की सवारी अद्भुत दृश्य दिखाती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Experience both the roaring Dhuandhar Falls cable car and a serene rowboat ride inside the Marble Rocks gorge.\n• Climb the steps to nearby 10th-century Chausath Yogini Temple for panoramic river views.\n• Visit during Sharad Purnima if possible for famed moonlight boating.",
                "• धुआँधार जलप्रपात के ऊपर रोपवे और संगमरमर की चट्टानों के बीच शांत नौका विहार दोनों का आनंद लें।\n• नर्मदा के विहंगम नजारे हेतु पास के 10वीं सदी के चौसठ योगिनी मंदिर अवश्य जाएँ।\n• शरद पूर्णिमा पर चाँदनी में नौका विहार का विशेष आकर्षण रहता है।"
            ),
            bestTimeToVisit = LocalizedText("October to April (clear emerald river for boating)", "अक्टूबर से अप्रैल (नौका विहार हेतु शांत निर्मल जल)"),
            howToReach = HowToReach(
                train = LocalizedText("Jabalpur Junction (JBP) is 23 km away.", "जबलपुर जंक्शन (JBP) 23 किमी दूर है।"),
                flight = LocalizedText("Jabalpur Airport (JLR) is 35 km away.", "जबलपुर हवाई अड्डा (JLR) 35 किमी दूर है।"),
                bus = LocalizedText("Frequent autos, cabs, and local buses run directly from Jabalpur town to Bhedaghat.", "जबलपुर शहर से भेड़ाघाट के लिए ऑटो, टैक्सी व बसें आसानी से मिलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chausath Yogini Temple (1.5 km)", "चौसठ योगिनी मंदिर (1.5 किमी)"),
                LocalizedText("Madan Mahal Fort (18 km)", "मदन महल किला (18 किमी)")
            ),
            latitude = 23.1303,
            longitude = 79.8015,
            rating = 4.8,
            wikiTitle = "Bhedaghat",
            commonsQuery = "Bhedaghat Marble Rocks Dhuandhar Falls Jabalpur"
        ),

        // ================= CHHATTISGARH (in_cg) =================
        TouristPlace(
            id = "in_chitrakote_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_cg",
            name = LocalizedText("Chitrakote Falls", "चित्रकोट जलप्रपात"),
            region = LocalizedText("Bastar, Chhattisgarh", "बस्तर, छत्तीसगढ़"),
            tagline = LocalizedText(
                "India's widest horseshoe waterfall roaring 300 meters across the Indravati River",
                "इंद्रावती नदी पर 300 मीटर चौड़ा भारत का सबसे चौड़ा घोड़े की नाल जैसा जलप्रपात"
            ),
            overview = LocalizedText(
                "Often celebrated as the 'Niagara of India', Chitrakote Falls thunders gracefully across a sweeping 300-meter horseshoe cliff along the Indravati River in verdant Bastar. Plunging nearly 30 meters into a deep misty amphitheater ringed by lush forests and tiny riverside shrines, the cascade shifts dramatically with the seasons—from a colossal foaming brown monsoon curtain to serene split silver streams glowing turquoise under winter skies.",
                "'भारत के नियाग्रा' के रूप में प्रसिद्ध बस्तर का चित्रकोट जलप्रपात इंद्रावती नदी पर 300 मीटर चौड़ी अर्धचंद्राकार चट्टान से लगभग 30 मीटर नीचे गिरता है। हरे-भरे जंगलों से घिरा यह भारत का सबसे चौड़ा जलप्रपात मानसून में विकराल और भव्य रूप धारण कर लेता है, जबकि शीतकाल में अनेक शांत चाँदी-सी जलधाराओं में बँटकर फिरोज़ी आभा बिखेरता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Carved through Vindhyan sandstone shelves of the Dandakaranya plateau by the Indravati River, the falls anchor a sacred cultural heartland revered by Bastar's indigenous Gond and Halba communities.",
                "दंडकारण्य पठार की बलुआ पत्थर चट्टानों को काटती इंद्रावती नदी से निर्मित यह प्रपात बस्तर की समृद्ध जनजातीय संस्कृति और लोक आस्था का पावन केंद्र रहा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today visitors enjoy breathtaking cliff-rim viewpoints, evening waterfall lighting, and tranquil seasonal rowboat trips right toward the cool mist spray at the base.",
                "आज यात्री ऊँचे व्यूपॉइंट, संध्याकालीन रंगीन रोशनी और शांत मौसम में प्रपात के आधार तक सुरक्षित नौका विहार का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• View the sweeping horseshoe curve from the main upper terrace at sunrise and after dusk illumination.\n• Walk down carefully via stone steps to the boat landing during dry months.\n• Pair with nearby Tirathgarh Falls inside Kanger Valley.",
                "• सूर्योदय और शाम की रोशनी में ऊपर के व्यूपॉइंट से पूरे अर्धचंद्राकार प्रपात का दृश्य देखें।\n• शुष्क मौसम में नीचे नदी तट से शांत नौका विहार का अनुभव करें।\n• कांगेर घाटी स्थित तीरथगढ़ जलप्रपात की सैर भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("July to February (monsoon power July–Oct; turquoise streams Nov–Feb)", "जुलाई से फरवरी (मानसून में भव्य प्रवाह; शीतकाल में स्वच्छ जल)"),
            howToReach = HowToReach(
                train = LocalizedText("Jagdalpur Railway Station (JDB) is 38 km away.", "जगदलपुर रेलवे स्टेशन (JDB) 38 किमी दूर है।"),
                flight = LocalizedText("Maa Danteshwari Airport, Jagdalpur (40 km); Raipur Airport (290 km).", "माँ दंतेश्वरी हवाई अड्डा, जगदलपुर (40 किमी)।"),
                bus = LocalizedText("Connected via frequent buses and taxis from Jagdalpur town.", "जगदलपुर शहर से नियमित बस व टैक्सी सुविधा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tirathgarh Falls (48 km)", "तीरथगढ़ जलप्रपात (48 किमी)"),
                LocalizedText("Danteshwari Temple, Dantewada (75 km)", "दंतेश्वरी मंदिर, दंतेवाड़ा (75 किमी)")
            ),
            latitude = 19.2071,
            longitude = 81.7001,
            rating = 4.9,
            wikiTitle = "Chitrakote_Falls",
            commonsQuery = "Chitrakote Falls Bastar Chhattisgarh"
        ),
        TouristPlace(
            id = "in_kanger_valley_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_cg",
            name = LocalizedText("Kanger Valley National Park & Tirathgarh", "कांगेर घाटी राष्ट्रीय उद्यान और तीरथगढ़"),
            region = LocalizedText("Bastar, Chhattisgarh", "बस्तर, छत्तीसगढ़"),
            tagline = LocalizedText(
                "Subterranean stalactite caves, limestone gorges, and multi-tiered Tirathgarh Falls",
                "अद्भुत भूमिगत चूना पत्थर गुफाएँ, घने वन और बहु-स्तरीय तीरथगढ़ जलप्रपात"
            ),
            overview = LocalizedText(
                "Tucked across a breathtaking 200-square-kilometer biosphere along the Kanger River near Jagdalpur, Kanger Valley National Park protects some of Central India's richest mixed deciduous and sal forests. Beyond vibrant Bastar hill mynas (the state bird), leopards, and giant squirrels, the park conceals dazzling subterranean limestone caves—Kutumsar and Kailash Caves—adorned with ancient stalactites and stalagmites.\n\n" +
                    "On its southwestern edge tumbles Tirathgarh Falls, cascading down 91 meters of white sandstone steps amidst lush jungle mist.",
                "जगदलपुर के पास कांगेर नदी की घाटी में 200 वर्ग किलोमीटर में फैला 'कांगेर घाटी राष्ट्रीय उद्यान' मध्य भारत के सबसे समृद्ध वनों में से एक है। यहाँ राजकीय पक्षी पहाड़ी मैना और वन्यजीवों के साथ-साथ कुतुमसर व कैलाश जैसी रहस्यमयी भूमिगत चूना-पत्थर गुफाएँ हैं।\n\n" +
                    "उद्यान के छोर पर 'तीरथगढ़ जलप्रपात' 91 मीटर की ऊँचाई से सफेद सीढ़ीदार चट्टानों पर अत्यंत मनमोहक रूप से गिरता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Declared a National Park in 1982 to preserve Bastar's unique karst cave ecosystem and untouched Kanger canyon forests, the valley has also nurtured centuries-old tribal stewardship.",
                "बस्तर की अनूठी भूगर्भीय गुफाओं और घने वनों के संरक्षण हेतु 1982 में इसे राष्ट्रीय उद्यान घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today visitors join trained local eco-guides into illuminated chambers of Kailash and Kutumsar caves, paddle bamboo rafts at Kanger Dhara, and admire Tirathgarh's misty steps.",
                "आज यात्री प्रशिक्षित स्थानीय गाइडों के साथ कैलाश व कुतुमसर गुफाओं की सैर करते हैं और तीरथगढ़ की शांत फुहारों का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Tirathgarh Falls alongside Kailash or Kutumsar Cave (caves open post-monsoon from November).\n• Wear sturdy non-slip shoes for damp cave stairs and waterfall steps.\n• Look carefully in forest canopies for the glossy black Bastar Hill Myna.",
                "• तीरथगढ़ जलप्रपात के साथ कैलाश या कुतुमसर गुफा का भ्रमण करें (गुफाएँ नवंबर से ग्रीष्मकाल तक खुलती हैं)।\n• नमी भरी गुफा व झरने की सीढ़ियों के लिए अच्छी पकड़ वाले जूते पहनें।\n• पेड़ों की ऊँची डालियों में बस्तर पहाड़ी मैना देखने का प्रयास करें।"
            ),
            bestTimeToVisit = LocalizedText("November to April (caves open and pleasant forest weather)", "नवंबर से अप्रैल (गुफा भ्रमण व सुहावना मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Jagdalpur Railway Station (27 km).", "जगदलपुर रेलवे स्टेशन (27 किमी)।"),
                flight = LocalizedText("Jagdalpur Airport (28 km).", "जगदलपुर हवाई अड्डा (28 किमी)।"),
                bus = LocalizedText("Accessible via NH-30 south of Jagdalpur by hired cabs or tour buses.", "जगदलपुर से NH-30 द्वारा टैक्सी व स्थानीय वाहनों से सीधी पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chitrakote Falls (50 km)", "चित्रकोट जलप्रपात (50 किमी)"),
                LocalizedText("Bastar Palace & Anthropological Museum (28 km)", "बस्तर पैलेस और संग्रहालय (28 किमी)")
            ),
            latitude = 18.8744,
            longitude = 81.9301,
            rating = 4.8,
            wikiTitle = "Kanger_Ghati_National_Park",
            commonsQuery = "Tirathgarh Falls Kanger Valley Bastar"
        ),
        TouristPlace(
            id = "in_bhoramdeo_temple",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_cg",
            name = LocalizedText("Bhoramdeo Temple Complex", "भोरमदेव मंदिर परिसर"),
            region = LocalizedText("Kabirdham, Chhattisgarh", "कबीरधाम, छत्तीसगढ़"),
            tagline = LocalizedText(
                "11th-century stone temple nestled in lush Maikal hills known as the 'Khajuraho of Chhattisgarh'",
                "मैकल पहाड़ियों की गोद में बसा 11वीं सदी का कलात्मक मंदिर—'छत्तीसगढ़ का खजुराहो'"
            ),
            overview = LocalizedText(
                "Cradled peacefully beside an emerald mountain lake inside the Maikal ranges near Kawardha, Bhoramdeo Temple is an architectural masterpiece of 11th-century Nagara stone carving. Its gracefully stepped shikhara and mandapa walls are covered with rhythmic sculptures of dancing celestial maidens, musicians, elephants, and sacred Shiva imagery.\n\n" +
                    "Quiet surroundings of bamboo forests and nearby Madwa Mahal give Bhoramdeo an intimate, unhurried charm far off major tourist crowds.",
                "कवर्धा के पास मैकल पर्वत श्रृंखलाओं की हरी तलहटी में शांत सरोवर के किनारे स्थित 'भोरमदेव मंदिर' 11वीं शताब्दी की नागर शिल्पकला का उत्कृष्ट नमूना है। इसके शिखर और मंडप की दीवारों पर नृत्य करती अप्सराओं, वादकों और भगवान शिव से जुड़ी सजीव मूर्तियाँ उकेरी गई हैं।\n\n" +
                    "बाँस के वनों और पास के मड़वा महल के बीच स्थित यह स्थल भीड़भाड़ से दूर अत्यंत शांत आध्यात्मिक अनुभव देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed between the 7th and 11th centuries CE—principally under King Ramachandra of the Nagavanshi dynasty in 1089 CE—and named after the Gond deity Bhoramdeo (a form of Lord Shiva), the temple reflects remarkable Nagara continuity.",
                "नागवंशी राजा रामचंद्र के शासनकाल (लगभग 1089 ईस्वी) में निर्मित और भगवान शिव के गोंड स्वरूप 'भोरमदेव' को समर्पित यह मंदिर प्राचीन मध्य भारतीय शिल्पकला का गौरवशाली प्रतीक है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Protected amidst serene hills, Bhoramdeo celebrates its colorful annual Bhoramdeo Mahotsav festival every spring while neighboring tribal eco-resorts showcase local Baiga folk arts.",
                "आज प्रतिवर्ष वसंत ऋतु में यहाँ भव्य 'भोरमदेव महोत्सव' का आयोजन होता है और आसपास के इको-रिज़ॉर्ट स्थानीय बैगा संस्कृति से परिचित कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk around the sculpted outer walls in morning sunlight to admire the fine stone relief details.\n• Visit the nearby 14th-century Madwa Mahal and tranquil Saroda Reservoir.\n• Pair with Kanha or Achanakmar forest circuits nearby.",
                "• सुबह की सुनहरी धूप में मंदिर की बाहरी दीवारों की सूक्ष्म नक्काशी का अवलोकन करें।\n• पास स्थित 14वीं सदी के मड़वा महल और शांत सरोदा सरोवर को भी देखें।\n• कान्हा या अचानकमार वन्यजीव अभयारण्यों के साथ इसे जोड़ा जा सकता है।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Raipur Junction (125 km) or Bilaspur Junction (130 km).", "रायपुर जंक्शन (125 किमी) या बिलासपुर जंक्शन (130 किमी)।"),
                flight = LocalizedText("Swami Vivekananda Airport, Raipur (140 km).", "स्वामी विवेकानंद हवाई अड्डा, रायपुर (140 किमी)।"),
                bus = LocalizedText("Regular buses connect Raipur and Bilaspur to Kawardha (18 km from Bhoramdeo).", "रायपुर और बिलासपुर से कवर्धा (18 किमी दूर) तक नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Madwa Mahal & Chherki Mahal (1 km)", "मड़वा महल व छेरकी महल (1 किमी)"),
                LocalizedText("Chilpi Ghati Scenic Viewpoint (35 km)", "चिल्पी घाटी व्यूपॉइंट (35 किमी)")
            ),
            latitude = 22.1157,
            longitude = 81.1494,
            rating = 4.7,
            wikiTitle = "Bhoramdeo_Temple",
            commonsQuery = "Bhoramdeo Temple Kawardha Chhattisgarh"
        )
    )
}
