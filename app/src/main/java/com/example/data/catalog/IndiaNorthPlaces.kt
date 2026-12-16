package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaNorthPlaces {
    val places: List<TouristPlace> = listOf(
        // ================= HARYANA (in_hr) =================
        TouristPlace(
            id = "in_kurukshetra_brahma_sarovar",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_hr",
            name = LocalizedText("Brahma Sarovar, Kurukshetra", "ब्रह्म सरोवर, कुरुक्षेत्र"),
            region = LocalizedText("Kurukshetra, Haryana", "कुरुक्षेत्र, हरियाणा"),
            tagline = LocalizedText(
                "Sacred ancient bathing tank at the cradle of the Bhagavad Gita and Mahabharata",
                "श्रीमद्भगवद्गीता और महाभारत की पावन भूमि पर स्थित विशाल प्राचीन सरोवर"
            ),
            overview = LocalizedText(
                "Stretching gracefully across nearly half a kilometer of tranquil shimmering water, Brahma Sarovar in Kurukshetra is one of Asia's largest and most revered man-made sacred tanks. Surrounded by clean sandstone ghats, classical colonnaded corridors, and the Sarveshwar Mahadev Temple resting on a central island linked by a stone bridge, the sarovar glows with timeless spiritual calm.\n\n" +
                    "Every evening during sunset, temple bells chime across the water as priests perform rhythmic Maha Aarti and floating earthen lamps illuminate the steps. Paired with nearby Jyotisar—where the timeless dialogue of the Bhagavad Gita was spoken—Kurukshetra offers travelers a deeply moving journey into India's civilizational philosophy.",
                "लगभग आधे किलोमीटर में फैले शांत और निर्मल जल से सुशोभित कुरुक्षेत्र का ब्रह्म सरोवर एशिया के सबसे विशाल और पावन मानव-निर्मित सरोवरों में से एक है। स्वच्छ लाल बलुआ पत्थर के घाटों, स्तंभयुक्त गलियारों और मध्य द्वीप पर पत्थर के पुल से जुड़े सर्वेश्वर महादेव मंदिर से सजा यह तीर्थ स्थल गहन आध्यात्मिक शांति प्रदान करता है।\n\n" +
                    "प्रत्येक संध्या सूर्यास्त के समय मंदिर की घंटियों के बीच महाआरती और जल में तैरते दीपों की ज्योति पूरे वातावरण को दिव्य बना देती है। पास ही स्थित ज्योतिसर—जहाँ श्रीकृष्ण ने अर्जुन को गीता का उपदेश दिया—के साथ कुरुक्षेत्र भारतीय दर्शन की पावन अनुभूति कराता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Mentioned extensively in the Mahabharata, Vamana Purana, and Al-Biruni's 11th-century chronicles, Brahma Sarovar is believed in tradition to have been consecrated by Lord Brahma himself at the dawn of creation and later deepened by the Kuru kings. Across millennia, sages, emperors, and seekers gathered along its shores during sacred solar eclipses for spiritual purification.",
                "महाभारत, वामन पुराण और 11वीं सदी में अल-बरूनी के यात्रा-वृत्तांत में वर्णित ब्रह्म सरोवर के बारे में मान्यता है कि इसकी स्थापना स्वयं सृष्टिकर्ता ब्रह्मा जी ने की थी और कुरु वंश के राजाओं ने इसे भव्य रूप दिया। सहस्राब्दियों से सूर्यग्रहण और पावन पर्वों पर लाखों श्रद्धालु यहाँ स्नान हेतु एकत्र होते रहे हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Kurukshetra comes brilliantly alive during the International Gita Mahotsav every winter, featuring classical music, folk arts, spiritual discourses, and thousands of illuminated diyas circling the reservoir. Neighboring attractions like the Sri Krishna Museum and Sheikh Chilli's Tomb showcase the region's layered heritage.",
                "आज प्रतिवर्ष शीतकाल में आयोजित होने वाले 'अंतरराष्ट्रीय गीता महोत्सव' के दौरान ब्रह्म सरोवर हजारों दीपों, शास्त्रीय संगीत और सांस्कृतिक कलाओं से जगमगा उठता है। पास स्थित श्रीकृष्ण संग्रहालय और शेख चिल्ली का मकबरा कुरुक्षेत्र की समृद्ध विरासत को दर्शाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit during late afternoon to enjoy peaceful lakeside walks followed by the evening Maha Aarti.\n• Combine with nearby Jyotisar Banyan Tree shrine and the Sri Krishna Museum.\n• Walk across the bridge to Sarveshwar Mahadev Temple for panoramic sarovar views.",
                "• शांत परिक्रमा और संध्या महाआरती का आनंद लेने के लिए दोपहर बाद सरोवर पर पहुँचें।\n• पास स्थित ज्योतिसर वटवृक्ष तीर्थ और श्रीकृष्ण संग्रहालय का भ्रमण अवश्य करें।\n• सरोवर के विहंगम दृश्य के लिए मध्य द्वीप स्थित सर्वेश्वर महादेव मंदिर जाएँ।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Kurukshetra Junction (KKDE) is 4 km away on the Delhi–Ambala mainline.", "कुरुक्षेत्र जंक्शन (KKDE) दिल्ली-अंबाला मुख्य रेलमार्ग पर मात्र 4 किमी दूर है।"),
                flight = LocalizedText("Chandigarh International Airport (95 km) or Delhi IGI Airport (170 km).", "चंडीगढ़ अंतरराष्ट्रीय हवाई अड्डा (95 किमी) या दिल्ली एयरपोर्ट (170 किमी)।"),
                bus = LocalizedText("Frequent buses run via NH-44 from Delhi, Chandigarh, Panipat, and Ambala.", "दिल्ली, चंडीगढ़, पानीपत और अंबाला से NH-44 द्वारा नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jyotisar Gita Birthplace (7 km)", "ज्योतिसर गीता स्थली (7 किमी)"),
                LocalizedText("Sri Krishna Museum (1.5 km)", "श्रीकृष्ण संग्रहालय (1.5 किमी)"),
                LocalizedText("Sheikh Chilli's Tomb (2.5 km)", "शेख चिल्ली का मकबरा (2.5 किमी)")
            ),
            latitude = 29.9616,
            longitude = 76.8277,
            rating = 4.7,
            wikiTitle = "Brahma_Sarovar",
            commonsQuery = "Brahma Sarovar Kurukshetra Haryana"
        ),
        TouristPlace(
            id = "in_sultanpur_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_hr",
            name = LocalizedText("Sultanpur National Park", "सुल्तानपुर राष्ट्रीय उद्यान"),
            region = LocalizedText("Gurugram, Haryana", "गुरुग्राम, हरियाणा"),
            tagline = LocalizedText(
                "Ramsar wetland paradise hosting over 250 migratory and resident bird species near Delhi NCR",
                "दिल्ली एनसीआर के पास 250 से अधिक देशी-प्रवासी पक्षियों का रमणीय रामसर आर्द्रभूमि अभयारण्य"
            ),
            overview = LocalizedText(
                "A tranquil oasis of shallow freshwater jheels, reed beds, and acacia islands just outside bustling Gurugram, Sultanpur National Park is one of North India's finest birdwatching sanctuaries. Every winter, tens of thousands of winged travelers arrive from Siberia, Central Asia, and Europe to rest and feed along its sunlit marshes.\n\n" +
                    "Shaded circular walking trails lined with wooden watchtowers allow nature lovers to observe painted storks, greater flamingos, sarus cranes, bar-headed geese, and colorful kingfishers in serene quietude far removed from urban traffic.",
                "गुरुग्राम के पास उथली मीठे पानी की झीलों, सरकंडों और बबूल के द्वीपों से सजा सुल्तानपुर राष्ट्रीय उद्यान उत्तर भारत के सर्वश्रेष्ठ पक्षी अभयारण्यों में से एक है। प्रत्येक शीत ऋतु में साइबेरिया, मध्य एशिया और यूरोप से हजारों प्रवासी पक्षी यहाँ विश्राम और भोजन के लिए आते हैं।\n\n" +
                    "वृक्षों से आच्छादित गोलाकार पगडंडियों और लकड़ी के वॉचटावरों से प्रकृति प्रेमी पेंटेड स्टॉर्क, राजहंस (फ्लेमिंगो), सारस क्रेन और किंगफिशर पक्षियों का शांत अवलोकन कर सकते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Long valued by ornithologists, the wetland gained protected status as a bird sanctuary in 1971 largely through the tireless efforts of renowned ornithologist Peter Jackson and Prime Minister Indira Gandhi. Elevated to National Park status in 1991, it was designated a Ramsar Wetland of International Importance in 2021.",
                "प्रसिद्ध पक्षी विज्ञानी पीटर जैक्सन और तत्कालीन प्रधानमंत्री इंदिरा गांधी के प्रयासों से 1971 में इसे पक्षी अभयारण्य घोषित किया गया। 1991 में इसे राष्ट्रीय उद्यान का दर्जा मिला और 2021 में यह अंतरराष्ट्रीय महत्व की 'रामसर आर्द्रभूमि' के रूप में मान्यता प्राप्त हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Sultanpur serves as a vital ecological classroom and weekend escape for families, wildlife photographers, and students across Haryana and Delhi NCR. Educational signage and serene hides foster respectful low-impact birding.",
                "आज सुल्तानपुर हरियाणा और दिल्ली-एनसीआर के परिवारों, वन्यजीव फोटोग्राफरों व विद्यार्थियों के लिए प्रमुख प्रकृति-शिक्षा और सप्ताहांत भ्रमण केंद्र है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Carry binoculars and visit right after sunrise when flocks take flight across the misty lake.\n• Climb all four watchtowers along the 4-kilometer loop trail for sweeping marsh views.\n• Keep voices low and wear muted earthy clothing for close bird sightings.",
                "• सुबह सूर्योदय के तुरंत बाद दूरबीन के साथ पहुँचें जब पक्षियों के झुंड कोहरे के बीच उड़ान भरते हैं।\n• झील के विहंगम दृश्य के लिए 4 किमी के मार्ग पर बने चारों वॉचटावरों पर अवश्य चढ़ें।\n• पक्षियों के शांत अवलोकन हेतु हल्के रंग के कपड़े पहनें और शांति बनाए रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to February (peak winter migratory bird season)", "नवंबर से फरवरी (शीतकालीन प्रवासी पक्षियों का मुख्य मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Gurugram Railway Station (15 km) or Garhi Harsaru Junction (6 km).", "गुरुग्राम रेलवे स्टेशन (15 किमी) या गढ़ी हरसरू जंक्शन (6 किमी)।"),
                flight = LocalizedText("Indira Gandhi International Airport, New Delhi (32 km).", "इंदिरा गांधी अंतरराष्ट्रीय हवाई अड्डा, नई दिल्ली (32 किमी)।"),
                bus = LocalizedText("Easily reached via Gurugram–Farrukhnagar road by city buses or cabs.", "गुरुग्राम-फर्रुखनगर मार्ग से स्थानीय बसों व टैक्सी द्वारा सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Damdama Lake (34 km)", "दमदमा झील (34 किमी)"),
                LocalizedText("Museum of Folk & Tribal Art, Gurugram (16 km)", "लोक एवं जनजातीय कला संग्रहालय (16 किमी)")
            ),
            latitude = 28.4631,
            longitude = 76.8907,
            rating = 4.6,
            wikiTitle = "Sultanpur_National_Park",
            commonsQuery = "Sultanpur National Park birds Haryana"
        ),
        TouristPlace(
            id = "in_pinjore_gardens",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_hr",
            name = LocalizedText("Yadavindra Gardens, Pinjore", "यादविंद्र गार्डन (पिंजौर गार्डन)"),
            region = LocalizedText("Pinjore, Panchkula, Haryana", "पिंजौर, पंचकूला, हरियाणा"),
            tagline = LocalizedText(
                "Seven-tiered 17th-century Mughal terraced garden nestled in the Shivalik foothills",
                "शिवालिक की तलहटी में स्थित सात सीढ़ीदार स्तरों वाला 17वीं सदी का भव्य मुगल उद्यान"
            ),
            overview = LocalizedText(
                "Sprawled gracefully down a gentle slope of the Shivalik foothills near Kalka, Yadavindra Gardens—popularly known as Pinjore Gardens—is one of North India's finest surviving examples of classical Mughal terraced garden architecture. Across seven descending levels, cascading water channels, central fountains, cypress trees, and flowering mango orchards align along a dramatic central axis.\n\n" +
                    "Ornate sandstone pavilions such as Sheesh Mahal, Rang Mahal, and Jal Mahal punctuate the terraces, glowing softly at dusk when garden lights mirror across the fountains.",
                "कालका के पास शिवालिक पहाड़ियों की सुंदर ढलान पर फैला 'यादविंद्र गार्डन' (पिंजौर गार्डन) उत्तर भारत में शास्त्रीय मुगल सीढ़ीदार उद्यान वास्तुकला का उत्कृष्ट उदाहरण है। सात उतरते स्तरों में फैले फव्वारे, जलधाराएँ, आम के बागान और रंग-बिरंगे फूल इसे अत्यंत मनमोहक बनाते हैं।\n\n" +
                    "उद्यान के बीच स्थित शीश महल, रंग महल और जल महल जैसे कलात्मक मंडप शाम की रोशनी में जलधाराओं पर जगमगा उठते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Designed in the 17th century under Mughal governor Fidai Khan Koka—foster brother of Emperor Aurangzeb—on an ancient site linked in local lore to the Pandavas, the gardens later fell into neglect before being magnificently restored by Maharaja Yadavindra Singh of Patiala, after whom the complex is named today.",
                "17वीं शताब्दी में मुगल सूबेदार फिदाई खान कोका द्वारा निर्मित और लोकमान्यता में पांडवों की तपोभूमि से जुड़े इस उद्यान का बाद में पटियाला के महाराजा यादविंद्र सिंह ने भव्य जीर्णोद्धार कराया, जिनके नाम पर इसे यादविंद्र गार्डन कहा जाता है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Pinjore Gardens hosts Haryana's beloved annual Mango Mela and Baisakhi cultural festivals, drawing travelers en route to Shimla and Kasauli for breezy evening walks and photography.",
                "आज पिंजौर गार्डन हरियाणा के प्रसिद्ध वार्षिक आम मेला और बैसाखी उत्सव का केंद्र है और शिमला-कसौली मार्ग के यात्रियों का पसंदीदा पड़ाव है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk all seven terraces down to the lower Jal Mahal and watch the fountains illuminate at dusk.\n• Visit during the summer Mango Festival if traveling in June–July.\n• Stop en route to Morni Hills or Kasauli.",
                "• सभी सात स्तरों की सैर करते हुए निचले जल महल तक जाएँ और संध्या रोशनी का आनंद लें।\n• जून-जुलाई में आने पर प्रसिद्ध आम मेला उत्सव देखना न भूलें।\n• मोरनी हिल्स या कसौली की यात्रा के साथ इसे आसानी से जोड़ा जा सकता है।"
            ),
            bestTimeToVisit = LocalizedText("October to March (plus June–July for Mango Mela)", "अक्टूबर से मार्च (तथा जून-जुलाई आम मेले के लिए)"),
            howToReach = HowToReach(
                train = LocalizedText("Kalka Railway Station (5 km) or Chandigarh Junction (20 km).", "कालका रेलवे स्टेशन (5 किमी) या चंडीगढ़ जंक्शन (20 किमी)।"),
                flight = LocalizedText("Chandigarh International Airport (26 km).", "चंडीगढ़ अंतरराष्ट्रीय हवाई अड्डा (26 किमी)।"),
                bus = LocalizedText("Located right on the Chandigarh–Shimla highway (NH-5) with continuous bus access.", "चंडीगढ़-शिमला राजमार्ग (NH-5) पर स्थित होने से बसों की सीधी सुविधा है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Morni Hills (30 km)", "मोरनी हिल्स (30 किमी)"),
                LocalizedText("Kalka–Shimla Toy Train Heritage Station (5 km)", "कालका-शिमला टॉय ट्रेन स्टेशन (5 किमी)")
            ),
            latitude = 30.7938,
            longitude = 76.9154,
            rating = 4.5,
            wikiTitle = "Pinjore_Gardens",
            commonsQuery = "Pinjore Gardens Yadavindra Haryana"
        ),

        // ================= PUNJAB EXTRAS (in_pb) =================
        TouristPlace(
            id = "in_jallianwala_bagh",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_pb",
            name = LocalizedText("Jallianwala Bagh & Partition Museum", "जलियाँवाला बाग और विभाजन संग्रहालय"),
            region = LocalizedText("Amritsar, Punjab", "अमृतसर, पंजाब"),
            tagline = LocalizedText(
                "Sacred national memorial of India's freedom struggle beside Amritsar's heritage square",
                "अमृतसर के पावन हृदय में स्थित भारतीय स्वतंत्रता संग्राम का अमर राष्ट्रीय स्मारक"
            ),
            overview = LocalizedText(
                "Located just steps away from the Golden Temple in Amritsar's historic heart, Jallianwala Bagh is a solemn landscaped memorial garden preserving one of the most defining turning points of India's freedom movement. Visitors enter through the same narrow brick alleyway before reaching lush lawns centered around the towering Flame of Liberty obelisk and the historic Martyrs' Well.\n\n" +
                    "Nearby at Town Hall, the Partition Museum houses deeply moving personal artifacts, letters, and oral histories chronicling 1947, making this precinct unforgettable for every traveler seeking living Indian history.",
                "अमृतसर में स्वर्ण मंदिर से कुछ ही कदम की दूरी पर स्थित जलियाँवाला बाग भारतीय स्वतंत्रता संग्राम के सबसे मार्मिक और निर्णायक अध्याय को संजोए एक पावन राष्ट्रीय स्मारक है। उसी संकरी गली से प्रवेश कर यात्री आज भी अमर ज्योति, शहीदी कुएँ और गोलियों के निशान वाली ऐतिहासिक दीवार के दर्शन करते हैं।\n\n" +
                    "पास ही टाउन हॉल में स्थित 'पार्टीशन म्यूज़ियम' 1947 की मानवीय गाथाओं और दुर्लभ स्मृति-चिह्नों को अत्यंत संवेदनशीलता से प्रस्तुत करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "On 13 April 1919 (Baisakhi), thousands of peaceful citizens gathered inside Jallianwala Bagh when British troops under Brigadier-General Reginald Dyer blocked the narrow exit and opened fire without warning. Preserved bullet-scarred walls and the well stand as permanent witness, inspiring generations of Indian freedom fighters including Shaheed Udham Singh and Bhagat Singh.",
                "13 अप्रैल 1919 (बैसाखी) के दिन जब हजारों निर्दोष नागरिक शांतिपूर्ण सभा के लिए जलियाँवाला बाग में एकत्र थे, तब ब्रिगेडियर जनरल डायर ने एकमात्र संकरे मार्ग को बंद कर अंधाधुंध गोलीबारी का आदेश दिया। यहाँ की दीवारों पर गोलियों के निशान और शहीदी कुआँ आज भी देशभक्तों के बलिदान की अमर गवाही देते हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Thoughtfully upgraded memorial galleries, evening light-and-sound commemorations, and dignified garden walkways create a reflective atmosphere filled with reverence from visitors across India and the world.",
                "आधुनिक स्मारक दीर्घाएँ, संध्याकालीन प्रकाश एवं ध्वनि कार्यक्रम और शांत उद्यान पथ यहाँ आने वाले हर भारतीय व विदेशी यात्री को भावविभोर कर देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk slowly past the preserved bullet marks on the eastern wall and the Eternal Flame.\n• Pair your visit with the Partition Museum at Town Hall (5 minutes' walk) and Heritage Street.",
                "• पूर्वी दीवार पर सुरक्षित गोलियों के निशानों और अमर ज्योति स्मारक को ध्यान से देखें।\n• 5 मिनट की पैदल दूरी पर स्थित पार्टीशन म्यूज़ियम और हेरिटेज स्ट्रीट की सैर भी अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Amritsar Junction (ASR) is 2.5 km away.", "अमृतसर जंक्शन (ASR) मात्र 2.5 किमी दूर है।"),
                flight = LocalizedText("Sri Guru Ram Dass Jee International Airport, Amritsar (13 km).", "श्री गुरु रामदास जी अंतरराष्ट्रीय हवाई अड्डा, अमृतसर (13 किमी)।"),
                bus = LocalizedText("Amritsar ISBT is 2 km away with e-rickshaws connecting to Heritage Street.", "अमृतसर ISBT से 2 किमी दूर, ई-रिक्शा की सहज सुविधा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Harmandir Sahib / Golden Temple (0.4 km)", "स्वर्ण मंदिर (0.4 किमी)"),
                LocalizedText("Gobindgarh Fort (2.5 km)", "गोबिंदगढ़ किला (2.5 किमी)")
            ),
            latitude = 31.6206,
            longitude = 74.8801,
            rating = 4.9,
            wikiTitle = "Jallianwala_Bagh",
            commonsQuery = "Jallianwala Bagh Amritsar memorial"
        ),
        TouristPlace(
            id = "in_anandpur_sahib",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_pb",
            name = LocalizedText("Anandpur Sahib & Virasat-e-Khalsa", "आनंदपुर साहिब और विरासत-ए-खालसा"),
            region = LocalizedText("Rupnagar, Punjab", "रूपनगर, पंजाब"),
            tagline = LocalizedText(
                "Sacred birthplace of the Khalsa and Moshe Safdie's iconic riverside heritage museum",
                "खालसा पंथ की पावन जन्मभूमि और विश्व-प्रसिद्ध विरासत-ए-खालसा संग्रहालय"
            ),
            overview = LocalizedText(
                "Framed by the gentle Shivalik hills and the Sutlej River valley, Sri Anandpur Sahib—the 'City of Bliss'—is one of Sikhism's five Takhts and a radiant beacon of courage and spirituality. Anchoring the town is the gleaming white Takht Sri Kesgarh Sahib, where Guru Gobind Singh Ji founded the Khalsa in 1699.\n\n" +
                    "Rising dramatically nearby like five soaring silver-and-sandstone petals is Virasat-e-Khalsa, a breathtaking architectural museum designed by Moshe Safdie that brings 500 years of Punjab's spiritual and cultural heritage vividly to life.",
                "शिवालिक की पहाड़ियों और सतलुज घाटी के बीच बसा 'श्री आनंदपुर साहिब'—अर्थात आनंद की नगरी—सिख धर्म के पाँच तख्तों में से एक प्रमुख पावन तीर्थ है। यहाँ स्थित भव्य श्वेत तख्त श्री केसगढ़ साहिब में 1699 में गुरु गोबिंद सिंह जी ने खालसा पंथ की स्थापना की थी।\n\n" +
                    "पास ही प्रसिद्ध वास्तुकार मोशे सफ़दी द्वारा निर्मित विश्व-प्रसिद्ध 'विरासत-ए-खालसा' संग्रहालय पंजाब और सिख इतिहास के 500 गौरवशाली वर्षों को अत्यंत आधुनिक कलात्मक रूप में दर्शाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1665 by the ninth Sikh Guru, Guru Tegh Bahadur Ji, Anandpur Sahib became the spiritual fortress of Guru Gobind Singh Ji, culminating on Baisakhi 1699 with the historic creation of the Khalsa brotherhood of Saint-Soldiers.",
                "1665 में नौवें सिख गुरु श्री गुरु तेग बहादुर जी द्वारा स्थापित आनंदपुर साहिब, गुरु गोबिंद सिंह जी की कर्मभूमि बना और 1699 की बैसाखी पर यहीं खालसा पंथ का ऐतिहासिक प्राकट्य हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the town welcomes devotees year-round for peaceful Kirtan and vibrant Langar, surging with extraordinary color and martial-arts displays (Gatka) during the annual Hola Mohalla festival each spring.",
                "आज वर्ष भर श्रद्धालु यहाँ शांत कीर्तन और लंगर में भाग लेते हैं, जबकि वसंत में 'होला मोहल्ला' उत्सव के दौरान गतका और घुड़सवारी का अद्भुत दृश्य देखने को मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pair your serene visit to Takht Sri Kesgarh Sahib with an unhurried tour through Virasat-e-Khalsa.\n• Cover your head and remove footwear inside Gurdwara precincts.\n• Enjoy traditional Guru ka Langar served with warmth to every visitor.",
                "• तख्त श्री केसगढ़ साहिब के दर्शन के साथ विरासत-ए-खालसा की कला दीर्घाएँ अवश्य देखें।\n• गुरुद्वारा परिसर में प्रवेश करते समय सिर ढकें और जूते उतारें।\n• सभी आगंतुकों के लिए उपलब्ध पावन 'गुरु का लंगर' अवश्य ग्रहण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and Hola Mohalla in March)", "अक्टूबर से मार्च (और मार्च में होला मोहल्ला)"),
            howToReach = HowToReach(
                train = LocalizedText("Anandpur Sahib Railway Station (ANSB) connects directly with Chandigarh, Delhi, and Amritsar.", "आनंदपुर साहिब रेलवे स्टेशन चंडीगढ़, दिल्ली और अमृतसर से सीधा जुड़ा है।"),
                flight = LocalizedText("Chandigarh International Airport (85 km).", "चंडीगढ़ अंतरराष्ट्रीय हवाई अड्डा (85 किमी)।"),
                bus = LocalizedText("Frequent buses run from Chandigarh (80 km), Rupnagar, and Nangal.", "चंडीगढ़ (80 किमी), रूपनगर और नंगल से लगातार बसें मिलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bhakra Nangal Dam (22 km)", "भाखड़ा नंगल बाँध (22 किमी)"),
                LocalizedText("Naina Devi Temple (20 km)", "नैना देवी मंदिर (20 किमी)")
            ),
            latitude = 31.2356,
            longitude = 76.4988,
            rating = 4.9,
            wikiTitle = "Anandpur_Sahib",
            commonsQuery = "Takht Sri Kesgarh Sahib Virasat-e-Khalsa Anandpur Sahib"
        ),

        // ================= CHANDIGARH (in_ch) =================
        TouristPlace(
            id = "in_rock_garden_chandigarh",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            stateId = "in_ch",
            name = LocalizedText("Rock Garden of Chandigarh", "रॉक गार्डन, चंडीगढ़"),
            region = LocalizedText("Sector 1, Chandigarh", "सेक्टर 1, चंडीगढ़"),
            tagline = LocalizedText(
                "40-acre wonderland of mosaic sculptures, waterfalls, and courtyards crafted entirely from recycled art",
                "पुनर्नवीनीकरण सामग्री, मोज़ेक शिल्प और जलप्रपातों से निर्मित 40 एकड़ का अद्भुत कला उद्यान"
            ),
            overview = LocalizedText(
                "Spread across 40 lush forested acres between Capitol Complex and Sukhna Lake, the Rock Garden of Chandigarh is one of the world's most extraordinary outdoor sculpture parks. Wandering along winding stone canyons and arched mosaics feels like stepping into a whimsical dreamland where thousands of dancing figures, musicians, birds, and temple-like pavilions are sculpted from broken bangles, ceramic tiles, electrical insulators, and river stones.\n\n" +
                    "Shaded waterfalls, sunken amphitheaters, swinging rope bridges, and peaceful koi ponds make it endlessly captivating for art lovers and families alike.",
                "कैपिटल कॉम्प्लेक्स और सुखना झील के बीच 40 एकड़ में फैला चंडीगढ़ का 'रॉक गार्डन' दुनिया के सबसे अनूठे ओपन-एयर शिल्प उद्यानों में से एक है। पत्थर की संकरी घाटियों, मेहराबों और मोज़ेक आँगनों से गुजरते हुए टूटी चूड़ियों, सिरेमिक टाइल्स, मिट्टी के बर्तनों और नदी के पत्थरों से बनी हजारों अद्भुत मूर्तियाँ मन मोह लेती हैं।\n\n" +
                    "छोटे झरने, झूला-पुल, एम्फीथिएटर और सुंदर गलियारे हर उम्र के यात्रियों को मंत्रमुग्ध कर देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Begun secretly in 1957 by visionary road inspector Nek Chand Saini in a wild forest clearing using urban demolition waste from Chandigarh's construction, the site grew silently for nearly two decades until authorities discovered and celebrated his genius, officially inaugurating the Rock Garden in 1976.",
                "1957 में सड़क निरीक्षक नेक चंद सैनी ने चंडीगढ़ निर्माण के दौरान निकले कचरे और पत्थरों से जंगल के भीतर गुप्त रूप से इस अद्भुत कला संसार की रचना शुरू की। लगभग दो दशकों बाद उनकी इस असाधारण प्रतिभा को पहचान मिली और 1976 में रॉक गार्डन का आधिकारिक उद्घाटन हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Rock Garden welcomes over 5,000 visitors daily as an international icon of sustainable upcycled outsider art, celebrating Nek Chand's lifelong imagination across Phases I, II, and III.",
                "आज रॉक गार्डन सतत पुनर्चक्रण कला का विश्व-प्रसिद्ध प्रतीक है, जहाँ प्रतिदिन हजारों पर्यटक नेक चंद की अद्भुत कल्पनाशीलता का अनुभव करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Explore all three interconnected phases—Phase III features dramatic waterfalls, swings, and canyon courtyards.\n• Walk next door to Sukhna Lake for a serene evening sunset stroll.\n• Wear comfortable walking shoes for stone steps and winding paths.",
                "• उद्यान के तीनों चरणों को देखें—तीसरे चरण में भव्य झरने, झूले और विशाल आँगन स्थित हैं।\n• सैर के बाद पास ही स्थित सुखना झील पर शांत सूर्यास्त का आनंद अवश्य लें।\n• पथरीले रास्तों और सीढ़ियों के लिए आरामदायक जूते पहनें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Chandigarh Railway Station (CDG) is 8 km away.", "चंडीगढ़ रेलवे स्टेशन (CDG) 8 किमी दूर है।"),
                flight = LocalizedText("Chandigarh International Airport (18 km).", "चंडीगढ़ अंतरराष्ट्रीय हवाई अड्डा (18 किमी)।"),
                bus = LocalizedText("CTU local buses, autos, and cabs connect Sector 17 ISBT directly to Sector 1.", "सेक्टर 17 बस स्टैंड से स्थानीय बसों और टैक्सी द्वारा सीधी पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sukhna Lake (1 km)", "सुखना झील (1 किमी)"),
                LocalizedText("Capitol Complex UNESCO Site (1.5 km)", "कैपिटल कॉम्प्लेक्स यूनेस्को स्थल (1.5 किमी)"),
                LocalizedText("Zakir Hussain Rose Garden (3 km)", "ज़ाकिर हुसैन रोज़ गार्डन (3 किमी)")
            ),
            latitude = 30.7525,
            longitude = 76.8101,
            rating = 4.7,
            wikiTitle = "Rock_Garden_of_Chandigarh",
            commonsQuery = "Rock Garden Chandigarh Nek Chand"
        ),
        TouristPlace(
            id = "in_capitol_complex_chandigarh",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_ch",
            name = LocalizedText("Capitol Complex & Open Hand", "कैपिटल कॉम्प्लेक्स और ओपन हैंड स्मारक"),
            region = LocalizedText("Sector 1, Chandigarh", "सेक्टर 1, चंडीगढ़"),
            tagline = LocalizedText(
                "UNESCO World Heritage modernist civic masterpiece designed by Le Corbusier against the Shivaliks",
                "शिवालिक की पृष्ठभूमि में ली कार्बुज़िए द्वारा निर्मित यूनेस्को विश्व धरोहर आधुनिक स्थापत्य परिसर"
            ),
            overview = LocalizedText(
                "Set dramatically against the blue silhouette of the Shivalik foothills in Sector 1, the Capitol Complex of Chandigarh is a UNESCO World Heritage landmark representing the pinnacle of 20th-century modernist urban architecture. Anchored by the monumental Open Hand Sculpture—symbolizing peace, reconciliation, and 'open to give, open to receive'—the plaza unites three extraordinary concrete edifices: the Palace of Assembly, the Secretariat, and the High Court.\n\n" +
                    "Vast sun-washed plazas, geometric brise-soleil facades, and poetic light towers showcase how modern architecture embraced India's climate and democratic spirit.",
                "सेक्टर 1 में शिवालिक पहाड़ियों की सुंदर पृष्ठभूमि में फैला चंडीगढ़ का 'कैपिटल कॉम्प्लेक्स' 20वीं सदी की आधुनिक नगर वास्तुकला का यूनेस्को विश्व धरोहर शिखर है। शांति और सौहार्द के प्रतीक विशाल 'ओपन हैंड स्मारक' के साथ यहाँ विधानसभा भवन, सचिवालय और उच्च न्यायालय की भव्य इमारतें एक साथ सुशोभित हैं।\n\n" +
                    "खुले चौड़े प्रांगण, ज्यामितीय कंक्रीट संरचनाएँ और प्राकृतिक प्रकाश का अद्भुत उपयोग भारत के आधुनिक लोकतांत्रिक स्वप्न को दर्शाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Commissioned by Prime Minister Jawaharlal Nehru after 1947 as the proud new capital of Punjab, Chandigarh was master-planned by Swiss-French architect Le Corbusier in the 1950s alongside Pierre Jeanneret, Maxwell Fry, and Jane Drew.",
                "1947 के बाद प्रधानमंत्री जवाहरलाल नेहरू की परिकल्पना पर आधुनिक भारत के प्रतीक रूप में स्विस-फ्रांसीसी वास्तुकार ली कार्बुज़िए और उनके सहयोगियों ने 1950 के दशक में चंडीगढ़ और इस कैपिटल कॉम्प्लेक्स का निर्माण किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Inscribed as a UNESCO World Heritage Site in 2016, the Capitol Complex remains an active seat of governance for Punjab and Haryana while hosting guided architecture tours for design enthusiasts worldwide.",
                "2016 में यूनेस्को विश्व धरोहर घोषित यह परिसर आज भी पंजाब व हरियाणा के प्रशासनिक केंद्र के रूप में कार्यरत है और विश्व भर के वास्तुकला प्रेमियों के लिए गाइडेड टूर आयोजित करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Join a guided heritage walk via the Chandigarh Tourist Information Centre inside the complex.\n• Photograph the towering 26-meter Open Hand Monument turning gently in the mountain breeze.\n• Combine with the nearby Government Museum and Art Gallery in Sector 10.",
                "• परिसर स्थित पर्यटन सूचना केंद्र के माध्यम से गाइडेड हेरिटेज वॉक में भाग लें।\n• हवा के साथ घूमते 26 मीटर ऊँचे 'ओपन हैंड' स्मारक की भव्यता अवश्य देखें।\n• पास के सेक्टर 10 स्थित सरकारी संग्रहालय और कला दीर्घा का भी भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Chandigarh Railway Station (8 km).", "चंडीगढ़ रेलवे स्टेशन (8 किमी)।"),
                flight = LocalizedText("Chandigarh International Airport (19 km).", "चंडीगढ़ अंतरराष्ट्रीय हवाई अड्डा (19 किमी)।"),
                bus = LocalizedText("Directly accessible via Sector 17 ISBT by city buses and cabs.", "सेक्टर 17 बस स्टैंड से स्थानीय बसों व टैक्सी द्वारा सीधी पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rock Garden (1 km)", "रॉक गार्डन (1 किमी)"),
                LocalizedText("Sukhna Lake (2 km)", "सुखना झील (2 किमी)")
            ),
            latitude = 30.7604,
            longitude = 76.8053,
            rating = 4.7,
            wikiTitle = "Chandigarh_Capitol_Complex",
            commonsQuery = "Chandigarh Capitol Complex Open Hand Monument"
        ),
        TouristPlace(
            id = "in_sukhna_lake_chandigarh",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_ch",
            name = LocalizedText("Sukhna Lake & Wildlife Sanctuary", "सुखना झील और वन्यजीव अभयारण्य"),
            region = LocalizedText("Sector 1, Chandigarh", "सेक्टर 1, चंडीगढ़"),
            tagline = LocalizedText(
                "Mirror-calm rainfed reservoir and green Shivalik wetland haven for migratory waterbirds",
                "शिवालिक की गोद में बसी शांत सुखना झील और प्रवासी जलपक्षियों का हरा-भरा अभयारण्य"
            ),
            overview = LocalizedText(
                "Stretching gracefully across three square kilometers along the northeastern edge of Chandigarh, Sukhna Lake is the city's serene natural soul. Backed by the rolling Shivalik hills and adjacent Sukhna Wildlife Sanctuary, its peaceful promenade invites morning joggers, boaters, and birdwatchers to breathe fresh mountain air.\n\n" +
                    "Behind the lake's northern regulator end stretches the protected sanctuary forest—home to sambar deer, peacocks, golden jackals, and winter flocks of cranes and Siberian ducks.",
                "चंडीगढ़ के उत्तर-पूर्वी छोर पर तीन वर्ग किलोमीटर में फैली सुखना झील शहर की शांत प्राकृतिक आत्मा है। शिवालिक की पहाड़ियों और निकटवर्ती सुखना वन्यजीव अभयारण्य से सटा इसका सुंदर परिपथ सुबह की सैर, नौका विहार और पक्षी दर्शन के लिए प्रसिद्ध है।\n\n" +
                    "झील के उत्तरी छोर से सटे संरक्षित वन में सांभर हिरण, मोर, सियार और सर्दियों में प्रवासी बत्तख व सारस दिखाई देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Created in 1958 by damming the seasonal Sukhna Choe stream under the supervision of Le Corbusier and Chief Engineer P. L. Verma, Sukhna Lake was specifically envisioned as a motorized-vehicle-free sanctuary of stillness for citizens.",
                "1958 में ली कार्बुज़िए और मुख्य अभियंता पी.एल. वर्मा के मार्गदर्शन में मौसमी सुखना चोई धारा पर बाँध बनाकर इस झील का निर्माण किया गया, जिसे शांति के केंद्र के रूप में वाहनों से मुक्त रखा गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Sukhna Lake serves as Chandigarh's favorite cultural promenade—offering quiet shikara rowing, art kiosks, golden sunsets, and tranquil nature trails along the wildlife sanctuary boundary.",
                "आज सुखना झील चंडीगढ़ का सबसे प्रिय सांस्कृतिक व प्राकृतिक सैरगाह है, जहाँ शांत नौका विहार, कला स्टॉल और सुनहरे सूर्यास्त का आनंद लिया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk the peaceful 3-kilometer lakeside promenade at sunrise or sunset.\n• Enjoy pedal-boating or shikara rides on the mirror-like water.\n• Watch migratory waterfowl gather near the quieter northern island sanctuary.",
                "• सूर्योदय या सूर्यास्त के समय 3 किमी लंबे झील परिपथ पर शांत पैदल सैर करें।\n• शांत जल में पैडल बोट या शिकारा नौका विहार का आनंद लें।\n• झील के शांत उत्तरी छोर पर प्रवासी जलपक्षियों का दर्शन करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Chandigarh Railway Station (7 km).", "चंडीगढ़ रेलवे स्टेशन (7 किमी)।"),
                flight = LocalizedText("Chandigarh International Airport (17 km).", "चंडीगढ़ अंतरराष्ट्रीय हवाई अड्डा (17 किमी)।"),
                bus = LocalizedText("Direct local buses and autos connect from Sector 17 and Sector 43 ISBT.", "सेक्टर 17 और सेक्टर 43 बस अड्डे से सीधी स्थानीय बस व ऑटो सुविधा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rock Garden (1 km)", "रॉक गार्डन (1 किमी)"),
                LocalizedText("Government Museum & Art Gallery (3.5 km)", "सरकारी संग्रहालय व आर्ट गैलरी (3.5 किमी)")
            ),
            latitude = 30.7421,
            longitude = 76.8188,
            rating = 4.7,
            wikiTitle = "Sukhna_Lake",
            commonsQuery = "Sukhna Lake Chandigarh sunrise"
        ),

        // ================= DELHI EXTRAS (in_dl) =================
        TouristPlace(
            id = "in_red_fort_delhi",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_dl",
            name = LocalizedText("Red Fort (Lal Qila)", "लाल किला, दिल्ली"),
            region = LocalizedText("Old Delhi, Delhi", "पुरानी दिल्ली, दिल्ली"),
            tagline = LocalizedText(
                "Majestic UNESCO red sandstone Mughal citadel and site of India's Independence Day address",
                "लाल बलुआ पत्थर से निर्मित यूनेस्को विश्व धरोहर मुगल दुर्ग और स्वतंत्रता दिवस समारोह का ऐतिहासिक स्थल"
            ),
            overview = LocalizedText(
                "Rising powerfully with 2.4-kilometer crenellated red sandstone ramparts above Old Delhi, the Red Fort (Lal Qila) stands as one of India's grandest imperial palaces and a UNESCO World Heritage Site. Passing through the towering Lahori Gate and vaulted Chatta Chowk bazaar opens onto sweeping Mughal gardens and exquisite marble pavilions—including the Diwan-i-Am, Diwan-i-Khas, Moti Masjid, and Rang Mahal.\n\n" +
                    "Every August 15th, the Prime Minister hoists the Indian tricolour from its Lahori Gate ramparts, binding Mughal artistic grandeur forever with modern Indian democracy.",
                "पुरानी दिल्ली में 2.4 किलोमीटर लंबी लाल बलुआ पत्थर की विशाल प्राचीरों के साथ खड़ा 'लाल किला' भारत के सबसे भव्य राजसी दुर्गों में से एक और यूनेस्को विश्व धरोहर स्थल है। भव्य लाहौरी गेट और छत्ता चौक बाज़ार से प्रवेश करते ही दीवान-ए-आम, दीवान-ए-खास, मोती मस्जिद और रंग महल जैसे अनुपम संगमरमर मंडप प्रकट होते हैं।\n\n" +
                    "प्रत्येक 15 अगस्त को इसकी प्राचीर से भारतीय तिरंगा फहराया जाता है, जो इसे आधुनिक भारत की अस्मिता का सर्वोच्च प्रतीक बनाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed between 1639 and 1648 under Emperor Shah Jahan as the centerpiece of his new walled capital Shahjahanabad, the palace was designed by Ustad Ahmad Lahori blending Persian, Timurid, and Indian architectural traditions.",
                "1639 से 1648 के बीच मुगल सम्राट शाहजहाँ ने अपनी नई राजधानी शाहजहानाबाद के केंद्र के रूप में उस्ताद अहमद लाहौरी के मार्गदर्शन में लाल किले का निर्माण कराया, जिसमें फारसी और भारतीय स्थापत्य शैलियों का सुंदर समन्वय है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today its inner museums—such as the 1857 Freedom Struggle Museum and Netaji Subhas Chandra Bose Museum—preserve priceless historical records alongside atmospheric evening Sound and Light shows.",
                "आज किले के भीतर 1857 स्वतंत्रता संग्राम संग्रहालय और नेताजी सुभाष चंद्र बोस संग्रहालय सहित आधुनिक दीर्घाएँ और संध्याकालीन लाइट-एंड-साउंड शो यात्रियों को आकर्षित करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk through vaulted Chatta Chowk to Diwan-i-Khas and Moti Masjid.\n• Visit the Freedom Struggle Museums housed inside the heritage barracks.\n• Pair with Jama Masjid and Chandni Chowk just across Netaji Subhash Marg.",
                "• छत्ता चौक से होकर दीवान-ए-खास, रंग महल और मोती मस्जिद की शिल्पकला अवश्य देखें।\n• परिसर के भीतर स्थित स्वतंत्रता संग्राम संग्रहालयों का भ्रमण करें।\n• पास ही स्थित जामा मस्जिद और चाँदनी चौक की सैर को भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Old Delhi Junction (1.5 km) or New Delhi Railway Station (4 km).", "पुरानी दिल्ली जंक्शन (1.5 किमी) या नई दिल्ली स्टेशन (4 किमी)।"),
                flight = LocalizedText("Indira Gandhi International Airport (22 km via Airport Express Metro).", "इंदिरा गांधी अंतरराष्ट्रीय हवाई अड्डा (22 किमी, एयरपोर्ट एक्सप्रेस मेट्रो द्वारा सुलभ)।"),
                bus = LocalizedText("Directly served by Lal Qila Metro Station (Violet Line) and Chandni Chowk Metro (Yellow Line).", "दिल्ली मेट्रो की वायलेट लाइन (लाल किला स्टेशन) से सीधी पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jama Masjid (0.9 km)", "जामा मस्जिद (0.9 किमी)"),
                LocalizedText("Chandni Chowk Heritage Bazaar (0.5 km)", "चाँदनी चौक (0.5 किमी)")
            ),
            latitude = 28.6562,
            longitude = 77.2410,
            rating = 4.8,
            wikiTitle = "Red_Fort",
            commonsQuery = "Red Fort Lal Qila Delhi Lahori Gate"
        ),
        TouristPlace(
            id = "in_qutub_minar_delhi",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_dl",
            name = LocalizedText("Qutub Minar Complex", "कुतुब मीनार परिसर"),
            region = LocalizedText("Mehrauli, New Delhi", "महरौली, नई दिल्ली"),
            tagline = LocalizedText(
                "Soaring 72.5 m UNESCO victory tower standing beside the 1,600-year-old rustless Iron Pillar",
                "1,600 वर्ष पुराने जंग-रहित लौह स्तंभ के साथ खड़ी 72.5 मीटर ऊँची यूनेस्को विश्व धरोहर मीनार"
            ),
            overview = LocalizedText(
                "Towering 72.5 meters above leafy archaeological gardens in Mehrauli, Qutub Minar is the tallest brick minaret in the world and a UNESCO World Heritage treasure of Indo-Islamic stone artistry. Its five tapering storeys of fluted red sandstone and white marble are encircled by projecting stone balconies and intricate Kufic calligraphy.\n\n" +
                    "Standing right inside the Quwwat-ul-Islam courtyard is the legendary 4th-century Iron Pillar of Chandragupta II—an astonishing metallurgical marvel that has resisted rust for over 1,600 years under open sky.",
                "महरौली के हरे-भरे पुरातत्व उद्यान में 72.5 मीटर की ऊँचाई तक उठी कुतुब मीनार विश्व की सबसे ऊँची ईंटों की मीनार और यूनेस्को विश्व धरोहर स्थल है। लाल बलुआ पत्थर और सफेद संगमरमर से बनी इसकी पाँच मंजिलें बारीक नक्काशी और सुलेख से सजी हैं।\n\n" +
                    "इसी परिसर में चौथी शताब्दी का प्रसिद्ध 'लौह स्तंभ' खड़ा है, जो 1,600 वर्षों से खुले आकाश के नीचे रहने के बावजूद आज भी जंग-रहित रहकर प्राचीन भारतीय धातु-विज्ञान का चमत्कार दिखाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Commissioned in 1199 CE by Qutb-ud-din Aibak and completed by his successor Iltutmish, with later marble restorations under Firoz Shah Tughlaq, the complex also incorporates sculptural sandstone pillars from twenty-seven earlier temples and the 1311 Alai Darwaza gateway.",
                "1199 ईस्वी में कुतुबुद्दीन ऐबक द्वारा आरंभ और इल्तुतमिश द्वारा पूर्ण की गई इस मीनार में फिरोज शाह तुगलक ने ऊपरी संगमरमर मंजिल जोड़ी। परिसर में चौथी सदी के गुप्तकालीन लौह स्तंभ सहित अनेक ऐतिहासिक शिल्प अवशेष सुरक्षित हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Qutub Minar shines peacefully amidst Mehrauli Archaeological Park, illuminated golden every evening and hosting classical cultural festivals against its carved arches.",
                "आज कुतुब मीनार महरौली पुरातत्व उद्यान के शांत वातावरण में हर संध्या स्वर्णिम रोशनी से जगमगाती है और शास्त्रीय सांस्कृतिक उत्सवों की मेजबानी करती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Inspect the Sanskrit Brahmi inscription on the Gupta-era rustless Iron Pillar.\n• Admire the intricate geometric latticework of the 1311 Alai Darwaza and the unfinished Alai Minar.\n• Arrive via Qutab Minar Metro Station and walk through the adjacent Mehrauli Archaeological Park.",
                "• गुप्तकालीन जंग-रहित लौह स्तंभ पर अंकित प्राचीन ब्राह्मी लिपि का अभिलेख ध्यान से देखें।\n• अलाई दरवाज़ा की सूक्ष्म जालीदार नक्काशी और अलाई मीनार को अवश्य निहारें।\n• पास ही स्थित महरौली पुरातत्व उद्यान की सैर भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("New Delhi Railway Station (16 km); Hazrat Nizamuddin (14 km).", "नई दिल्ली रेलवे स्टेशन (16 किमी) या हज़रत निज़ामुद्दीन (14 किमी)।"),
                flight = LocalizedText("Indira Gandhi International Airport (13 km).", "इंदिरा गांधी अंतरराष्ट्रीय हवाई अड्डा (13 किमी)।"),
                bus = LocalizedText("Just 1.5 km from Qutab Minar Metro Station (Yellow Line) with abundant e-rickshaws.", "येलो लाइन के कुतुब मीनार मेट्रो स्टेशन से मात्र 1.5 किमी की दूरी।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Mehrauli Archaeological Park (0.5 km)", "महरौली पुरातत्व उद्यान (0.5 किमी)"),
                LocalizedText("Lotus Temple (9 km)", "लोटस टेम्पल (9 किमी)")
            ),
            latitude = 28.5245,
            longitude = 77.1855,
            rating = 4.8,
            wikiTitle = "Qutb_Minar",
            commonsQuery = "Qutub Minar complex Delhi Iron Pillar"
        ),
        TouristPlace(
            id = "in_lotus_temple_delhi",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_dl",
            name = LocalizedText("Lotus Temple (Bahá'í House of Worship)", "लोटस टेम्पल (बहाई उपासना मंदिर)"),
            region = LocalizedText("Kalkaji, New Delhi", "कालकाजी, नई दिल्ली"),
            tagline = LocalizedText(
                "Luminous 27-petal white marble lotus sanctuary dedicated to universal peace and silent meditation",
                "27 श्वेत संगमरमर की पंखुड़ियों वाला विश्व-शांति और मौन ध्यान का अनुपम उपासना मंदिर"
            ),
            overview = LocalizedText(
                "Blooming serenely out of nine emerald reflecting pools across 26 acres of manicured gardens in South Delhi, the Lotus Temple is celebrated worldwide as an icon of contemporary sacred architecture. Composed of 27 free-standing white marble-clad petals arranged in clusters of three to form nine dramatic sides, the sanctuary welcomes people of every faith and background into pure silent contemplation.\n\n" +
                    "Inside the soaring 34-meter central hall, natural sunlight filters softly through the apex dome onto quiet wooden benches free of idols or rituals.",
                "दक्षिण दिल्ली के 26 एकड़ में फैले हरे-भरे उद्यानों और नौ निर्मल जलाशयों के बीच खिले कमल की भाँति सुशोभित 'लोटस टेम्पल' आधुनिक पावन वास्तुकला का विश्वप्रसिद्ध चमत्कार है। ग्रीक श्वेत संगमरमर की 27 स्वतंत्र पंखुड़ियों से निर्मित यह नौ-द्वारी मंदिर प्रत्येक धर्म और परंपरा के लोगों का मौन ध्यान के लिए स्वागत करता है।\n\n" +
                    "34 मीटर ऊँचे मुख्य कक्ष में बिना किसी मूर्ति या कर्मकांड के केवल शांत प्रकाश और मौन प्रार्थना का दिव्य अनुभव प्राप्त होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Designed by Iranian-Canadian architect Fariborz Sahba and consecrated in December 1986, the temple won international architectural honors for adapting India's sacred lotus motif into dramatic precast structural engineering.",
                "ईरानी-कनाडाई वास्तुकार फरीबोरज़ सहबा द्वारा डिज़ाइन किया गया यह मंदिर दिसंबर 1986 में लोकार्पित हुआ और इसने भारतीय पवित्र कमल प्रतीक को आधुनिक अभियांत्रिकी में ढालने के लिए अनेक अंतरराष्ट्रीय सम्मान प्राप्त किए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the Lotus Temple ranks among India's most visited architectural wonders, hosting serene multi-faith scripture readings and drawing travelers at dusk when subtle uplighting turns the marble petals luminous against twilight skies.",
                "आज लोटस टेम्पल भारत के सर्वाधिक देखे जाने वाले स्थलों में से एक है, जहाँ संध्या की रोशनी में संगमरमर की पंखुड़ियाँ जादुई आभा बिखेरती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Maintain complete silence inside the central prayer hall to savor the extraordinary acoustic stillness.\n• Arrive late afternoon to witness the marble glow softly as sunset reflections dance across the pools.\n• Visit the adjacent Information Centre exhibition on universal harmony.",
                "• मुख्य प्रार्थना कक्ष में पूर्ण मौन बनाए रखें ताकि अद्भुत शांति का अनुभव हो सके।\n• जलाशयों में संगमरमर का सुनहरा प्रतिबिंब देखने के लिए शाम के समय जाएँ।\n• पास स्थित सूचना केंद्र की प्रदर्शनी का भी अवलोकन करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Hazrat Nizamuddin Railway Station (7 km) or New Delhi Station (13 km).", "हज़रत निज़ामुद्दीन रेलवे स्टेशन (7 किमी) या नई दिल्ली स्टेशन (13 किमी)।"),
                flight = LocalizedText("Indira Gandhi International Airport (21 km via Magenta Line Metro).", "इंदिरा गांधी अंतरराष्ट्रीय हवाई अड्डा (21 किमी, मजेंटा लाइन मेट्रो द्वारा)।"),
                bus = LocalizedText("Walkable 500 meters from Kalkaji Mandir Metro Station (Violet & Magenta Lines).", "कालकाजी मंदिर मेट्रो स्टेशन (वायलेट और मजेंटा लाइन) से मात्र 500 मीटर पैदल दूरी।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("ISKCON Temple East of Kailash (1 km)", "इस्कॉन मंदिर (1 किमी)"),
                LocalizedText("Humayun's Tomb UNESCO Site (7 km)", "हुमायूँ का मकबरा (7 किमी)")
            ),
            latitude = 28.5535,
            longitude = 77.2588,
            rating = 4.8,
            wikiTitle = "Lotus_Temple",
            commonsQuery = "Lotus Temple New Delhi Bahai"
        )
    )
}
