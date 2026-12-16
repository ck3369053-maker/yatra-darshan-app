package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaNortheastPart2 {
    val places: List<TouristPlace> = listOf(
        // ================= MEGHALAYA (in_ml) =================
        TouristPlace(
            id = "in_nohkalikai_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_ml",
            name = LocalizedText("Nohkalikai Falls, Sohra (Cherrapunji)", "नोहकलिकाई जलप्रपात, चेरापूंजी"),
            region = LocalizedText("East Khasi Hills, Meghalaya", "पूर्वी खासी हिल्स, मेघालय"),
            tagline = LocalizedText(
                "India's tallest plunge waterfall leaping 340 m straight into a jewel-turquoise cliff pool",
                "340 मीटर की ऊँचाई से सीधे फिरोज़ी कुंड में छलांग लगाता भारत का सबसे ऊँचा प्लंज जलप्रपात"
            ),
            overview = LocalizedText(
                "Plunging straight off a verdant vertical sandstone cliff near Sohra (Cherrapunji) into a luminous turquoise canyon basin 340 meters (1,115 feet) below, Nohkalikai Falls is India's tallest plunge waterfall. Surrounded by emerald Khasi hills where drifting clouds part suddenly to unveil the silver ribbon of falling water, the vista from the cliffside gallery is sheer drama.\n\n" +
                    "Just nearby stretch Mawsmai limestone caves, Seven Sisters Falls, and rolling misty grasslands.",
                "सोहरा (चेरापूंजी) के पास हरे-भरे पठार की सीधी खड़ी चट्टान से 340 मीटर (1,115 फीट) नीचे चमकीले फिरोज़ी कुंड में गिरता 'नोहकलिकाई जलप्रपात' भारत का सबसे ऊँचा प्लंज जलप्रपात है। खासी पहाड़ियों पर तैरते बादलों के बीच अचानक प्रकट होती यह चाँदी जैसी जलधारा अद्भुत दृश्य रचती है।\n\n" +
                    "पास ही मॉसमाई चूना-पत्थर गुफाएँ और सेवन सिस्टर्स जलप्रपात स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Named in poignant Khasi folklore after Ka Likai ('Jump of Ka Likai'), a grieving village mother, the cascade owes its roaring volume purely to seasonal rainwater draining the wettest highlands on Earth.",
                "खासी लोककथा में 'का लिकाई' के नाम पर प्रसिद्ध इस जलप्रपात को पृथ्वी के सर्वाधिक वर्षा वाले क्षेत्रों में से एक के वर्षा-जल से निरंतर शक्ति मिलती है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Local Khasi craft stalls beside the viewpoint offer aromatic wild Lakadong turmeric, cinnamon bark, and bamboo baskets while misty canyon winds frame photography year-round.",
                "आज व्यूपॉइंट के पास स्थानीय खासी शिल्प केंद्रों पर प्रसिद्ध लकाडोंग हल्दी, दालचीनी और बाँस के उत्पाद मिलते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in the morning before thick afternoon mist hides the waterfall canyon.\n• Explore nearby Seven Sisters Falls, Wei Sawdong Falls, and Mawsmai Cave.\n• Carry a lightweight rain jacket in every season.",
                "• दोपहर की घनी धुंध घिरने से पहले सुबह के समय जलप्रपात देखें।\n• पास स्थित सेवन सिस्टर्स फॉल्स, वेई सॉडोंग झरना और मॉसमाई गुफा भी अवश्य जाएँ।\n• हर मौसम में हल्का रेनकोट साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("September to December (crystal turquoise pool & booming mist) and March to May", "सितंबर से दिसंबर और मार्च से मई"),
            howToReach = HowToReach(
                train = LocalizedText("Guwahati Junction (145 km) is the nearest broad-gauge railhead.", "गुवाहाटी जंक्शन (145 किमी) निकटतम प्रमुख रेलवे स्टेशन है।"),
                flight = LocalizedText("Shillong Airport, Umroi (85 km) or Guwahati Airport (165 km).", "शिलॉन्ग एयरपोर्ट (85 किमी) या गुवाहाटी एयरपोर्ट (165 किमी)।"),
                bus = LocalizedText("58 km south of Shillong along the scenic Sohra highway by taxis and tourist vans.", "शिलॉन्ग से 58 किमी दक्षिण में टैक्सी व स्थानीय वाहनों द्वारा सीधी पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Mawsmai Limestone Cave (8 km)", "मॉसमाई गुफा (8 किमी)"),
                LocalizedText("Double-Decker Living Root Bridge, Nongriat (22 km)", "डबल-डेकर लिविंग रूट ब्रिज (22 किमी)")
            ),
            latitude = 25.2762,
            longitude = 91.6868,
            rating = 4.9,
            wikiTitle = "Nohkalikai_Falls",
            commonsQuery = "Nohkalikai Falls Cherrapunji Meghalaya"
        ),
        TouristPlace(
            id = "in_living_root_bridges_nongriat",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_ml",
            name = LocalizedText("Living Root Bridges, Nongriat", "लिविंग रूट ब्रिज, नोंग्रियाट"),
            region = LocalizedText("East Khasi Hills, Meghalaya", "पूर्वी खासी हिल्स, मेघालय"),
            tagline = LocalizedText(
                "Centuries-old living suspension bridges hand-woven from aerial roots of rubber fig trees",
                "रबर अंजीर वृक्षों की जीवंत जड़ों से सदियों में बुने गए अद्भुत प्राकृतिक झूला पुल"
            ),
            overview = LocalizedText(
                "Hidden deep inside emerald rainforest gorges reached down 3,500 stone steps from Tyrna village, the Living Root Bridges (Jingkieng Jri) of Nongriat rank among humanity's most astonishing feats of living bio-engineering. Hand-guided across roaring monsoon rivers using the supple aerial roots of Ficus elastica trees, the famous Double-Decker Umshiang Bridge grows stronger with every passing decade.\n\n" +
                    "Further along the forest path glimmers the crystalline turquoise pool of Rainbow Falls.",
                "तिर्ना गाँव से 3,500 सीढ़ियों नीचे घने वर्षावन में छिपे नोंग्रियाट के 'लिविंग रूट ब्रिज' (जिंगकिएंग ज्री) प्रकृति और मानव सह-अस्तित्व का अद्भुत चमत्कार हैं। 'फाइकस इलास्टिका' पेड़ों की जीवित हवाई जड़ों को आपस में गूँथकर बनाए गए ये पुल—विशेषकर दो-मंजिला डबल-डेकर रूट ब्रिज—समय के साथ और अधिक मजबूत होते जाते हैं।\n\n" +
                    "जंगल के भीतर आगे चलने पर रेनबो फॉल्स का पारदर्शी नीला कुंड मिलता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Nurtured over generations by Khasi and Jaintia villagers using hollowed betel-nut trunks to guide young roots across flood-prone streams where wooden bridges would rot during monsoon deluges, some bridges span over 200 years old and sit on UNESCO's Tentative List.",
                "मानसून की बाढ़ में लकड़ी के पुल टूट जाने से बचाने हेतु खासी-जयंतिया ग्रामीणों ने पीढ़ियों तक जड़ों को दिशा देकर ये 200+ वर्ष पुराने जीवंत पुल तैयार किए, जो आज यूनेस्को की संभावित सूची में हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today friendly Nongriat villagers run clean bamboo homestays beside the streams, guiding trekkers respectfully across living roots and blue waterfall pools.",
                "आज नोंग्रियाट गाँव के आत्मीय निवासी स्वच्छ होमस्टे चलाते हैं और यात्रियों को सुरक्षित ट्रेकिंग कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Start descending from Tyrna early morning with sturdy shoes, trekking poles, and light daypacks.\n• Stay overnight in Nongriat village if you plan to hike onward to Rainbow Falls.\n• Walk calmly across the root decks to preserve the living bark.",
                "• तिर्ना गाँव से सुबह जल्दी शुरुआत करें और मजबूत ग्रिप वाले जूते व हल्का बैग रखें।\n• रेनबो फॉल्स तक जाने हेतु नोंग्रियाट गाँव में एक रात्रि विश्राम उत्तम रहता है।\n• जीवित जड़ों की सुरक्षा हेतु पुल पर सावधानी व सम्मान से चलें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (pleasant dry stairs and turquoise pools)", "अक्टूबर से अप्रैल (सुखद ट्रेकिंग व स्वच्छ फिरोज़ी कुंड)"),
            howToReach = HowToReach(
                train = LocalizedText("Guwahati Junction (160 km) via Shillong & Sohra.", "गुवाहाटी जंक्शन (160 किमी) शिलॉन्ग व सोहरा होकर।"),
                flight = LocalizedText("Shillong Airport (100 km) or Guwahati Airport (180 km).", "शिलॉन्ग एयरपोर्ट (100 किमी) या गुवाहाटी एयरपोर्ट (180 किमी)।"),
                bus = LocalizedText("Hire a taxi from Shillong or Sohra (Cherrapunji) to Tyrna trailhead village (20 km from Sohra).", "सोहरा से 20 किमी दूर तिर्ना गाँव तक टैक्सी द्वारा पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rainbow Falls (3 km trek beyond Nongriat)", "रेनबो फॉल्स (नोंग्रियाट से 3 किमी ट्रेक)"),
                LocalizedText("Dawki Crystal Umngot River & Mawlynnong (95 km)", "डॉकी उमंगोट नदी व मावलिनोंग (95 किमी)")
            ),
            latitude = 25.2508,
            longitude = 91.6715,
            rating = 4.9,
            wikiTitle = "Living_root_bridge",
            commonsQuery = "Double Decker Living Root Bridge Nongriat Meghalaya"
        ),
        TouristPlace(
            id = "in_dawki_mawlynnong",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_ml",
            name = LocalizedText("Dawki Umngot River & Mawlynnong", "डॉकी उमंगोट नदी और मावलिनोंग"),
            region = LocalizedText("West Jaintia & East Khasi Hills, Meghalaya", "मेघालय"),
            tagline = LocalizedText(
                "Crystal-clear transparent river where wooden boats float on air beside Asia's cleanest village",
                "शीशे-जैसी पारदर्शी उमंगोट नदी और 'एशिया के सबसे स्वच्छ गाँव' मावलिनोंग की सुंदरता"
            ),
            overview = LocalizedText(
                "Gliding silently through green Jaintia Hills gorges along the southern border of Meghalaya, the Umngot River at Dawki is celebrated across the world for water so extraordinarily transparent that boats appear suspended in mid-air above smooth river pebbles. Nearby, the pristine Khasi hamlet of Mawlynnong—honored as 'Asia's Cleanest Village'—charms visitors with bamboo litter baskets, flowering orchid fences, and hilltop bamboo skywalks.",
                "मेघालय की दक्षिणी सीमा पर जयंतिया पहाड़ियों से बहती डॉकी की 'उमंगोट नदी' अपने काँच-जैसे पारदर्शी जल के लिए विश्व प्रसिद्ध है, जहाँ चलती नावें हवा में तैरती प्रतीत होती हैं। पास ही 'एशिया का सबसे स्वच्छ गाँव' कहलाने वाला मावलिनोंग फूलों की बाड़, बाँस की टोकरियों और हरे-भरे ट्री-हाउस स्काईवॉक से मन मोह लेता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Spanning the river stands the iconic 1932 Dawki single-span suspension bridge built during the British era, while Mawlynnong cultivated its century-old civic cleanliness ethos passed down from Khasi elders.",
                "नदी पर बना 1932 का ऐतिहासिक झूला पुल और मावलिनोंग के खासी बुजुर्गों द्वारा पीढ़ियों से पोषित स्वच्छता संस्कृति पूरे विश्व के लिए प्रेरणा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today boatmen in Shnongpdeng and Dawki offer serene kayaking, cliff jumping, and winter riverside camping right beside spotless village lanes.",
                "आज श्नॉन्गपडेंग और डॉकी में शांत नौका विहार, कयाकिंग और शीतकालीन रिवर कैंपिंग यात्रियों का प्रिय आकर्षण है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit between November and March when Umngot River clarity reaches peak glass-like perfection.\n• Walk up Shnongpdeng (8 km upstream from Dawki) for quieter turquoise pools.\n• Keep Mawlynnong spotless by following zero-plastic village rules.",
                "• नदी के सर्वाधिक पारदर्शी स्वरूप के लिए नवंबर से मार्च के बीच जाएँ।\n• अधिक शांत वातावरण हेतु डॉकी से 8 किमी ऊपर श्नॉन्गपडेंग अवश्य जाएँ।\n• मावलिनोंग में शून्य-प्लास्टिक स्वच्छता नियमों का पूर्ण पालन करें।"
            ),
            bestTimeToVisit = LocalizedText("November to March (peak transparent water season)", "नवंबर से मार्च (सर्वाधिक पारदर्शी जल का समय)"),
            howToReach = HowToReach(
                train = LocalizedText("Guwahati Junction (185 km via Shillong).", "गुवाहाटी जंक्शन (शिलॉन्ग होकर 185 किमी)।"),
                flight = LocalizedText("Shillong Airport (110 km) or Guwahati Airport (205 km).", "शिलॉन्ग एयरपोर्ट (110 किमी) या गुवाहाटी एयरपोर्ट (205 किमी)।"),
                bus = LocalizedText("82 km south of Shillong along the scenic Pynursla road by taxis and day tours.", "शिलॉन्ग से पिनुर्सला मार्ग द्वारा 82 किमी दक्षिण में टैक्सी द्वारा पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Krang Suri Turquoise Falls (30 km)", "क्रांग सुरी जलप्रपात (30 किमी)"),
                LocalizedText("Riwai Living Root Bridge (2 km from Mawlynnong)", "रिवाई लिविंग रूट ब्रिज (2 किमी)")
            ),
            latitude = 25.1846,
            longitude = 92.0185,
            rating = 4.9,
            wikiTitle = "Dawki",
            commonsQuery = "Dawki Umngot River transparent boat Meghalaya"
        ),

        // ================= MANIPUR (in_mn) =================
        TouristPlace(
            id = "in_loktak_keibul_lamjao",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_mn",
            name = LocalizedText("Loktak Lake & Keibul Lamjao Park", "लोकटक झील और केइबुल लामजाओ उद्यान"),
            region = LocalizedText("Bishnupur, Manipur", "बिष्णुपुर, मणिपुर"),
            tagline = LocalizedText(
                "World's only floating National Park made of circular phumdis and home to the rare Sangai deer",
                "तैरती हुई 'फुमडी' घास पर बसा विश्व का एकमात्र तैरता राष्ट्रीय उद्यान और संगाई हिरण का निवास"
            ),
            overview = LocalizedText(
                "Sprawling across southern Manipur like an emerald mirror dotted with circular floating islands of vegetation called phumdis, Loktak Lake is the largest freshwater lake in Northeast India. Anchored on its southern shore floats Keibul Lamjao National Park—the only floating national park anywhere on Earth and the sole natural sanctuary of Manipur's graceful brow-antlered Sangai ('dancing deer').\n\n" +
                    "From Sendra Hilltop rise breathtaking panoramas of wooden dugouts drifting silently between floating fishing huts.",
                "मणिपुर में पन्ना-हरे जल पर तैरते घास के गोलाकार द्वीपों ('फुमडी') से सजी 'लोकटक झील' पूर्वोत्तर भारत की सबसे बड़ी मीठे पानी की झील है। इसी झील के दक्षिणी हिस्से में स्थित 'केइबुल लामजाओ राष्ट्रीय उद्यान' पृथ्वी का एकमात्र तैरता राष्ट्रीय उद्यान है, जहाँ मणिपुर का दुर्लभ राजकीय पशु 'संगाई' (डांसिंग डियर) निवास करता है।\n\n" +
                    "सेंद्रा पहाड़ी से झील पर तैरती मछुआरा झोपड़ियों और शांत नावों का विहंगम नजारा मन मोह लेता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated in ancient Meitei folklore and Moirang Khamba-Thoibi ballads, Keibul Lamjao was declared a Sanctuary in 1966 and upgraded to a National Park in 1977 to save the Sangai from extinction.",
                "प्राचीन मैतेई लोकगाथाओं से जुड़े इस क्षेत्र को दुर्लभ संगाई हिरण के संरक्षण हेतु 1966 में अभयारण्य और 1977 में विश्व के एकमात्र तैरते राष्ट्रीय उद्यान के रूप में घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Designated a Ramsar Wetland, Loktak supports traditional canoe fishers alongside INA Museum in nearby Moirang honoring Netaji Subhas Chandra Bose's historic 1944 milestone.",
                "रामसर आर्द्रभूमि के रूप में संरक्षित लोकटक पारंपरिक नाव चालकों की जीवनरेखा है; पास ही मोइरंग में नेताजी सुभाष चंद्र बोस से जुड़ा INA स्मारक संग्रहालय स्थित है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb Sendra Island Hillock for panoramic views of circular phumdi rings across the lake.\n• Visit Keibul Lamjao watchtowers right at dawn to spot Sangai deer grazing over floating grass.\n• Stop at Moirang INA Memorial Museum en route from Imphal.",
                "• झील पर तैरते गोलाकार फुमडी द्वीपों के विहंगम दर्शन हेतु सेंद्रा पहाड़ी व्यूपॉइंट जाएँ।\n• संगाई हिरण देखने के लिए भोर के समय केइबुल लामजाओ के वॉचटावरों पर पहुँचें।\n• मोइरंग स्थित ऐतिहासिक INA युद्ध संग्रहालय का भी भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("November to March (cool misty dawns and migratory birds)", "नवंबर से मार्च (सुहावनी सुबह व प्रवासी पक्षी)"),
            howToReach = HowToReach(
                train = LocalizedText("Dimapur (260 km) or Jiribam railhead in Manipur.", "दीमापुर (260 किमी) या जिरीबाम रेलवे स्टेशन।"),
                flight = LocalizedText("Bir Tikendrajit International Airport, Imphal (IMF) is 42 km away.", "इम्फाल अंतरराष्ट्रीय हवाई अड्डा (IMF) 42 किमी दूर है।"),
                bus = LocalizedText("Connected cleanly via Tiddim Road (NH-2) from Imphal to Moirang (48 km).", "इम्फाल से टिड्डिम रोड (NH-2) द्वारा मोइरंग (48 किमी) तक बस व टैक्सी सुविधा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("INA Memorial Museum, Moirang (6 km)", "INA स्मारक संग्रहालय, मोइरंग (6 किमी)"),
                LocalizedText("Sendra Tourist Island (4 km)", "सेंद्रा द्वीप (4 किमी)")
            ),
            latitude = 24.5135,
            longitude = 93.7985,
            rating = 4.9,
            wikiTitle = "Loktak_Lake",
            commonsQuery = "Loktak Lake phumdis Keibul Lamjao Manipur"
        ),
        TouristPlace(
            id = "in_kangla_fort_imphal",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_mn",
            name = LocalizedText("Kangla Fort & Palace, Imphal", "कांगला दुर्ग और महल, इम्फाल"),
            region = LocalizedText("Imphal, Manipur", "इम्फाल, मणिपुर"),
            tagline = LocalizedText(
                "Sacred ancient royal seat of Manipur's Ningthouja kings guarded by mythical Kangla-Sha dragons",
                "पौराणिक कांगला-शा मूर्तियों से रक्षित मणिपुर के प्राचीन राजवंश का पावन राजसी केंद्र"
            ),
            overview = LocalizedText(
                "Encircled by serene lotus-filled moats right along the Imphal River in the center of Manipur's capital, Kangla Fort was the historic royal seat and spiritual heart of the ancient Kangleipak Kingdom for nearly two millennia. Guarded by the iconic twin horned-lion Kangla-Sha statues, its sprawling green grounds shelter the sacred Shri Govindajee heritage site, coronation stone enclosures, the Kangla Museum, and lush bamboo groves.",
                "इम्फाल नदी के किनारे शांत खाइयों से घिरा 'कांगला दुर्ग' लगभग दो सहस्राब्दियों तक प्राचीन मणिपुर (कांगलैपाक) साम्राज्य की राजसी और आध्यात्मिक राजधानी रहा है। प्रसिद्ध जुड़वाँ 'कांगला-शा' मूर्तियों से सजे इसके विस्तृत हरे परिसर में प्राचीन राज्याभिषेक स्थल, मंदिर, कांगला संग्रहालय और पावन उद्यान स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Anchored in royal chronicles since 33 CE under King Nongda Lairen Pakhangba, Kangla flourished as the sacred political capital of Manipur until the Anglo-Manipur War of 1891, before being gracefully returned to Manipur's citizens in 2004 as a cherished heritage park.",
                "33 ईस्वी से मणिपुर के राजवंशों का केंद्र रहा कांगला 1891 के एंग्लो-मणिपुर युद्ध के बाद ब्रिटिश नियंत्रण में रहा और 2004 में इसे ऐतिहासिक धरोहर के रूप में राज्य की जनता को पुनः समर्पित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today families, joggers, and cultural visitors walk peacefully beneath ancient trees, admiring the adjacent Ima Keithel (world's largest all-women market) just across the moat.",
                "आज यात्री इसके शांत वृक्षों की छाया में इतिहास का अनुभव करते हैं और किले के पास ही विश्व प्रसिद्ध 'इमा कैथेल' (महिलाओं द्वारा संचालित एशिया के सबसे बड़े बाज़ार) की सैर करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit the Kangla Museum and twin Kangla-Sha Gate sculptures.\n• Walk just 500 meters outside to experience Ima Keithel, Imphal's vibrant all-women heritage market.\n• Pair with nearby Shri Govindajee Temple.",
                "• कांगला संग्रहालय और प्रसिद्ध कांगला-शा द्वार मूर्तियों को अवश्य देखें।\n• पास ही मात्र 500 मीटर दूर विश्व-प्रसिद्ध महिला बाज़ार 'इमा कैथेल' का भ्रमण करें।\n• निकटवर्ती श्री गोविंदजी मंदिर के दर्शन भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Dimapur Railway Station (215 km) or Jiribam railhead.", "दीमापुर (215 किमी) या जिरीबाम रेलवे स्टेशन।"),
                flight = LocalizedText("Bir Tikendrajit International Airport, Imphal (8 km).", "इम्फाल अंतरराष्ट्रीय हवाई अड्डा (8 किमी)।"),
                bus = LocalizedText("Located right in central Imphal with easy auto and e-rickshaw access.", "इम्फाल के मुख्य केंद्र में स्थित होने से सहज स्थानीय पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Ima Keithel All-Women Market (0.6 km)", "इमा कैथेल महिला बाज़ार (0.6 किमी)"),
                LocalizedText("Shri Govindajee Temple (1.2 km)", "श्री गोविंदजी मंदिर (1.2 किमी)")
            ),
            latitude = 24.8081,
            longitude = 93.9428,
            rating = 4.7,
            wikiTitle = "Kangla_Palace",
            commonsQuery = "Kangla Fort Imphal Kangla Sha Manipur"
        ),
        TouristPlace(
            id = "in_govindajee_imphal",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_mn",
            name = LocalizedText("Shri Govindajee Temple, Imphal", "श्री गोविंदजी मंदिर, इम्फाल"),
            region = LocalizedText("Palace Compound, Imphal, Manipur", "पैलेस कंपाउंड, इम्फाल, मणिपुर"),
            tagline = LocalizedText(
                "Twin gold-domed Vaishnavite shrine celebrating Manipur's divine Raas Leela heritage",
                "स्वर्ण गुंबदों और मणिपुरी रासलीला परंपरा का परम पावन वैष्णव मंदिर"
            ),
            overview = LocalizedText(
                "Shining gracefully with twin gilded domes over a serene whitewashed courtyard beside the former Royal Palace in Imphal, Shri Govindajee Temple is the spiritual soul of Manipuri Vaishnavism. Inside its quiet paved hall stand revered shrines of Radha-Govinda flanked by Balaram, Krishna, Jagannath, Balabhadra, and Subhadra—resonating each morning and evening with soulful sankirtana drums and classical Manipuri devotional hymns.",
                "इम्फाल में राजमहल परिसर के पास दो सुनहरे गुंबदों के साथ सुशोभित 'श्री गोविंदजी मंदिर' मणिपुरी वैष्णव भक्ति परंपरा का मुख्य केंद्र है। इसके शांत प्रांगण में राधा-गोविंद, बलराम-कृष्ण और भगवान जगन्नाथ की पावन प्रतिमाएँ प्रतिष्ठित हैं, जहाँ प्रातः और संध्या मधुर संकीर्तन व मृदंग वादन से वातावरण भक्तिमय हो उठता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Consecrated during the reign of Maharaja Bhagyachandra in the 18th century—who also codified classical Manipuri Raas Leela dance—and rebuilt beside the Palace Compound in 1846 under Maharaja Nara Singh.",
                "18वीं सदी में महाराजा भाग्यचंद्र (जिन्होंने शास्त्रीय मणिपुरी रासलीला को स्वरूप दिया) के समय प्रतिष्ठित इस मंदिर को 1846 में महाराजा नर सिंह द्वारा वर्तमान स्थान पर निर्मित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "During Kang Chingba (Rath Yatra) and Yaoshang (Holi), the courtyard becomes a radiant stage of classical Ras dances, Pung Cholom drum acrobatics, and community harmony.",
                "रथ यात्रा (कांग चिंगबा) और याओशांग (होली) के दौरान मंदिर प्रांगण शास्त्रीय रास नृत्य और पुंग चोलोम ढोल प्रस्तुतियों से जीवंत हो उठता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit during early-morning or dusk arati to experience traditional Manipuri devotional singing and pung drum music.\n• Dress modestly with clean temple attire.\n• Combine easily with Kangla Fort and Imphal War Cemetery nearby.",
                "• पारंपरिक मणिपुरी भक्ति संगीत और पुंग ढोल वादन सुनने के लिए प्रातः या संध्या आरती के समय जाएँ।\n• मंदिर दर्शन हेतु शालीन वस्त्र पहनें।\n• पास के कांगला दुर्ग और इम्फाल वार सिमेट्री की सैर भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Dimapur (215 km) or Jiribam railheads.", "दीमापुर (215 किमी) या जिरीबाम रेलवे स्टेशन।"),
                flight = LocalizedText("Bir Tikendrajit International Airport, Imphal (9 km).", "इम्फाल अंतरराष्ट्रीय हवाई अड्डा (9 किमी)।"),
                bus = LocalizedText("Located in Imphal Palace Compound, 2 km east of Kangla Fort.", "कांगला दुर्ग से मात्र 2 किमी पूर्व में पैलेस कंपाउंड में स्थित।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kangla Fort (1.2 km)", "कांगला दुर्ग (1.2 किमी)"),
                LocalizedText("Manipur State Museum (2 km)", "मणिपुर राज्य संग्रहालय (2 किमी)")
            ),
            latitude = 24.8016,
            longitude = 93.9522,
            rating = 4.8,
            wikiTitle = "Shree_Govindajee_Temple",
            commonsQuery = "Shri Govindajee Temple Imphal Manipur"
        ),

        // ================= MIZORAM (in_mz) =================
        TouristPlace(
            id = "in_vantawng_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_mz",
            name = LocalizedText("Vantawng Falls, Thenzawl", "वनतांग जलप्रपात, थेंज़ोल"),
            region = LocalizedText("Serchhip District, Mizoram", "सेरछिप जिला, मिज़ोरम"),
            tagline = LocalizedText(
                "Mizoram's highest two-tiered cascade plunging 229 m amidst untouched bamboo valleys",
                "हरे-भरे बाँस के जंगलों के बीच 229 मीटर की ऊँचाई से गिरता मिज़ोरम का सबसे ऊँचा जलप्रपात"
            ),
            overview = LocalizedText(
                "Cascading dramatically in two slender white tiers down a steep 229-meter (750-foot) tropical cliff along the Vanva River near Thenzawl, Vantawng Falls is the tallest uninterrupted waterfall in Mizoram. Surrounded by dense untouched bamboo forests echoing with gibbons and hornbills, a distant cliffside viewing tower lets travelers marvel at the full vertical ribbon framed by rolling lush Mizo hills.",
                "थेंज़ोल के पास वनवा नदी पर 229 मीटर (750 फीट) ऊँची खड़ी चट्टान से दो सुंदर चरणों में गिरता 'वनतांग जलप्रपात' मिज़ोरम का सबसे ऊँचा और भव्य जलप्रपात है। सघन बाँस वनों और हरी मिज़ो पहाड़ियों से घिरे इस झरने का पूरा दृश्य पहाड़ी व्यू-टावर से अत्यंत मनोरम दिखाई देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Named after legendary Mizo swimmer Vantawnga, who could glide effortlessly through surging waterfalls like a fish, the site stands amidst Thenzawl's celebrated handloom weaving heartland.",
                "प्रसिद्ध स्थानीय तैराक वनतांगा के नाम पर नामित यह प्रपात मिज़ोरम की पारंपरिक बुनाई नगरी थेंज़ोल के पास स्थित है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today visitors pair the serene waterfall lookout with Thenzawl's traditional Puan handloom weaving centers, Tuirihiau Falls nearby, and rolling green pine meadows.",
                "आज पर्यटक इस झरने के साथ थेंज़ोल के प्रसिद्ध 'पुआन' हथकरघा केंद्रों और पास स्थित तुइरिहियाउ जलप्रपात की सैर का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit right after monsoon (September–December) when the two-tiered plume shines brightest.\n• Stop at nearby Tuirihiau Falls where visitors can walk behind the curtain of water.\n• Explore Thenzawl handloom shops for authentic Mizo woven fabrics.",
                "• भरपूर जल प्रवाह देखने हेतु मानसून के ठीक बाद (सितंबर-दिसंबर) यात्रा करें।\n• पास के तुइरिहियाउ झरने को भी देखें जहाँ पानी की धारा के पीछे से गुजरा जा सकता है।\n• थेंज़ोल में पारंपरिक मिज़ो हथकरघा वस्त्र अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("September to March", "सितंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Bairabi or Silchar Railway Station in Assam (~210 km via Aizawl).", "बैराबी या सिलचर (असम) रेलवे स्टेशन।"),
                flight = LocalizedText("Lengpui Airport, Aizawl (AJL) is 125 km away.", "लेंगपुई हवाई अड्डा, आइजोल (AJL) 125 किमी दूर है।"),
                bus = LocalizedText("Located 90 km south of Aizawl via Thenzawl by Mizoram state buses and sumo cabs.", "आइजोल से थेंज़ोल होकर 90 किमी दक्षिण में बस व टैक्सी से पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tuirihiau Waterfall (4 km)", "तुइरिहियाउ जलप्रपात (4 किमी)"),
                LocalizedText("Thenzawl Deer Park & Handloom Centre (6 km)", "थेंज़ोल हिरण पार्क व हथकरघा केंद्र (6 किमी)")
            ),
            latitude = 23.2554,
            longitude = 92.7528,
            rating = 4.7,
            wikiTitle = "Vantawng_Falls",
            commonsQuery = "Vantawng Falls Thenzawl Mizoram"
        ),
        TouristPlace(
            id = "in_reiek_tlang",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_mz",
            name = LocalizedText("Reiek Tlang & Heritage Village", "रीएक त्लांग पहाड़ी और धरोहर गाँव"),
            region = LocalizedText("Mamit, near Aizawl, Mizoram", "मामित, आइजोल के पास, मिज़ोरम"),
            tagline = LocalizedText(
                "Cloud-rimmed 1,465 m mountain peak showcasing authentic Mizo tribal architecture and valley mist",
                "1,465 मीटर ऊँची पर्वतीय चोटी और पारंपरिक मिज़ो जनजातीय जीवन का जीवंत धरोहर गाँव"
            ),
            overview = LocalizedText(
                "Rising sharply to 1,465 meters just 29 kilometers west of Aizawl, Reiek Tlang is Mizoram's beloved mountain ridge of swirling clouds and sweeping green valleys. At the hill base stands the thoughtfully curated Mizo Heritage Village with traditional thatched Zawlbuk youth dormitories and chief homes, leading upward via a forest trail to a thrilling rocky summit overlooking endless misty Mizo ranges.",
                "आइजोल से मात्र 29 किमी पश्चिम में 1,465 मीटर की ऊँचाई पर स्थित 'रीएक त्लांग' बादलों और हरी घाटियों का अत्यंत सुंदर पर्वतीय स्थल है। इसकी तलहटी में स्थित 'मिज़ो हेरिटेज विलेज' में पारंपरिक झोपड़ियाँ और जीवनशैली देखी जा सकती है, जहाँ से जंगल का रास्ता आपको चट्टानी शिखर पर ले जाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Reiek forest has been protected for generations by community elders under strict traditional Mizo forest stewardship, preserving rare orchids and peregrine falcon nesting cliffs.",
                "रीएक वन को स्थानीय मिज़ो बुजुर्गों द्वारा पीढ़ियों से पारंपरिक संरक्षण नियमों के तहत सुरक्षित रखा गया है, जिससे यहाँ दुर्लभ ऑर्किड और पक्षी सुरक्षित हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every autumn, Reiek hosts the festive Anthurium Festival celebrating Mizo folk dances, traditional bamboo Cheraw dance, and crimson greenhouse blooms.",
                "प्रत्येक शरद ऋतु में रीएक में प्रसिद्ध 'एंथुरियम महोत्सव' आयोजित होता है, जिसमें मिज़ो लोक नृत्य और प्रसिद्ध बाँस (चेराव) नृत्य प्रस्तुत किए जाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hike the easy 45-minute trail from the Heritage Village to Reiek summit for morning cloud inversions.\n• Explore all traditional Mizo huts inside the Heritage Village first.\n• Arrange your Mizoram Inner Line Permit online or at Lengpui Airport.",
                "• बादलों के समुद्र का दृश्य देखने हेतु सुबह हेरिटेज विलेज से 45 मिनट की पहाड़ी चढ़ाई करें।\n• मिज़ो धरोहर गाँव के सभी पारंपरिक आवासों का अवलोकन करें।\n• मिज़ोरम प्रवेश हेतु ILP ऑनलाइन या लेंगपुई हवाई अड्डे से प्राप्त करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (and September Anthurium Festival)", "अक्टूबर से अप्रैल (तथा सितंबर में एंथुरियम महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Bairabi or Silchar Railway Station via Aizawl.", "आइजोल होकर बैराबी या सिलचर रेलवे स्टेशन।"),
                flight = LocalizedText("Lengpui Airport, Aizawl (AJL) is 35 km away.", "लेंगपुई हवाई अड्डा, आइजोल (AJL) 35 किमी दूर है।"),
                bus = LocalizedText("Just a 1-hour scenic drive (29 km) west of Aizawl by hired cab or local sumo.", "आइजोल से मात्र 29 किमी पश्चिम में एक घंटे की सुंदर सड़क यात्रा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Aizawl Solomon's Temple & Museum (28 km)", "आइजोल सोलोमन टेम्पल व संग्रहालय (28 किमी)"),
                LocalizedText("Durtlang Hills Viewpoint (35 km)", "दुरत्लांग हिल्स (35 किमी)")
            ),
            latitude = 23.6797,
            longitude = 92.6033,
            rating = 4.8,
            wikiTitle = "Reiek",
            commonsQuery = "Reiek Tlang Mizoram Aizawl hills"
        ),
        TouristPlace(
            id = "in_phawngpui_blue_mountain",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_mz",
            name = LocalizedText("Phawngpui (Blue Mountain) National Park", "फावंगपुई (ब्लू माउंटेन) राष्ट्रीय उद्यान"),
            region = LocalizedText("Lawngtlai, Southeastern Mizoram", "लांगतलाई, दक्षिण-पूर्वी मिज़ोरम"),
            tagline = LocalizedText(
                "Mizoram's highest sacred peak (2,157 m) crowned with rhododendron groves and sheer cliffs",
                "रोडोडेंड्रोन वनों और खड़ी चट्टानों से सजी मिज़ोरम की सर्वोच्च चोटी (2,157 मीटर)"
            ),
            overview = LocalizedText(
                "Towering to 2,157 meters near the Chhimtuipui River valley in southeastern Mizoram, Phawngpui—poetically known as the Blue Mountain—is the highest peak in the state and a serene biodiversity sanctuary. Draped in constant blue haze, its breezy alpine ridges burst into crimson and white rhododendrons every spring, sheltering rare Blyth's tragopan pheasants, serows, and clouded leopards.",
                "दक्षिण-पूर्वी मिज़ोरम में 2,157 मीटर की ऊँचाई पर स्थित 'फावंगपुई' (ब्लू माउंटेन) राज्य की सर्वोच्च पर्वत चोटी और अत्यंत शांत राष्ट्रीय उद्यान है। नीली धुंध से ढकी इसकी पहाड़ियाँ वसंत में लाल व सफेद रोडोडेंड्रोन फूलों से भर जाती हैं और दुर्लभ पक्षियों व वन्यजीवों को आश्रय देती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Revered for centuries in Lai and Mizo lore as the sacred abode of local guardian spirits, Phawngpui was gazetted as a National Park in 1992 to safeguard its delicate sub-alpine grasslands and bamboo peaks.",
                "सदियों से स्थानीय लोक आस्था में पावन पर्वत के रूप में पूजित फावंगपुई को 1992 में इसके दुर्लभ पर्वतीय वनों के संरक्षण हेतु राष्ट्रीय उद्यान घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Eco-trekkers camp quietly near Sangau and Thaltlang villages before ascending the dramatic half-circular Thlazuang Kham cliff wall overlooking Myanmar's Chin Hills.",
                "आज प्रकृति प्रेमी संगाऊ और थलत्लांग गाँवों से चढ़ाई कर म्यांमार की चिन पहाड़ियों की ओर निहारती खड़ी चट्टानों का अद्भुत दृश्य देखते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit between November and April for crisp skies and spring rhododendron blossoms.\n• Hire a local community guide from Sangau or Thaltlang.\n• Respect sacred quiet zones atop the summit meadow.",
                "• स्वच्छ आसमान और खिलते रोडोडेंड्रोन फूलों हेतु नवंबर से अप्रैल के बीच यात्रा करें।\n• संगाऊ या थलत्लांग गाँव से स्थानीय गाइड अवश्य साथ लें।\n• शिखर के पावन घास के मैदानों की स्वच्छता व शांति बनाए रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to April", "नवंबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Silchar or Bairabi railhead via Aizawl.", "आइजोल होकर सिलचर या बैराबी रेलवे स्टेशन।"),
                flight = LocalizedText("Lengpui Airport, Aizawl (~230 km road journey south via Serchhip & Sangau).", "लेंगपुई हवाई अड्डा, आइजोल (लगभग 230 किमी सड़क मार्ग)।"),
                bus = LocalizedText("Reached from Aizawl via Sangau by hired 4x4 SUVs or Mizoram sumo services.", "आइजोल से संगाऊ तक सुमो या जीप सेवा द्वारा पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sangau Village Lookouts (12 km)", "संगाऊ ग्राम व्यूपॉइंट (12 किमी)"),
                LocalizedText("Palak Dil Natural Lake (90 km)", "पलक दिल झील (90 किमी)")
            ),
            latitude = 22.6317,
            longitude = 93.0389,
            rating = 4.8,
            wikiTitle = "Phawngpui",
            commonsQuery = "Phawngpui Blue Mountain Mizoram"
        ),

        // ================= NAGALAND (in_nl) =================
        TouristPlace(
            id = "in_dzukou_valley",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_nl",
            name = LocalizedText("Dzukou Valley", "ज़ुकोऊ घाटी"),
            region = LocalizedText("Kohima Border, Nagaland", "कोहिमा सीमा, नागालैंड"),
            tagline = LocalizedText(
                "Emerald-carpeted amphitheater of rolling dwarf bamboo hills and rare seasonal Dzukou lilies",
                "बौने बाँस की मखमली हरी पहाड़ियों और दुर्लभ मौसमी ज़ुकोऊ लिली से सजी स्वप्निल घाटी"
            ),
            overview = LocalizedText(
                "Cradled at 2,452 meters along the misty Nagaland–Manipur border south of Kohima, Dzukou Valley looks unlike any other landscape in India. Rolling velvet-green hillocks carpeted entirely with emerald dwarf bamboo wrap around meandering silver streams—bursting suddenly every monsoon with rare pale-pink and white Dzukou lilies.",
                "कोहिमा के दक्षिण में नागालैंड-मणिपुर सीमा पर 2,452 मीटर की ऊँचाई पर बसी 'ज़ुकोऊ घाटी' भारत के सबसे अद्भुत परिदृश्यों में से एक है। बौने हरे बाँस की मखमली चादर ओढ़े गोलाकार पहाड़ियों और चाँदी-सी चमकती धाराओं के बीच मानसून में दुर्लभ गुलाबी व सफेद 'ज़ुकोऊ लिली' खिल उठती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Guarded fiercely by the Southern Angami Youth Organization (SAYO) out of nearby Viswema and Jakhama villages, Dzukou's fragile valley remains plastic-free and pristine.",
                "विस्वेमा और जखामा गाँवों के दक्षिणी अंगामी युवा संगठन (SAYO) द्वारा संरक्षित ज़ुकोऊ घाटी आज भी पूर्णतः प्लास्टिक-मुक्त और अछूती है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Trekkers ascend from Viswema or Zakhama to spend unforgettable nights in the cliffside wooden dormitory gazing at endless bamboo ridges glowing gold at dawn.",
                "आज पदयात्री विस्वेमा या जखामा से ट्रेक कर पहाड़ी विश्रामगृह से सूर्योदय की सुनहरी रोशनी में नहाई हरी घाटी का दर्शन करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the Viswema approach for a smoother trail and descend via Jakhama if desired.\n• Obtain your Nagaland ILP online before arriving and carry warm sleeping layers.\n• Respect the strict plastic-free rule inside the valley.",
                "• आसान चढ़ाई के लिए विस्वेमा मार्ग से जाएँ और जखामा मार्ग से वापसी करें।\n• नागालैंड के लिए ऑनलाइन ILP पहले से बनवाएँ और रात की ठंड हेतु गर्म कपड़े रखें।\n• घाटी के भीतर शून्य-प्लास्टिक नियम का पूरी तरह पालन करें।"
            ),
            bestTimeToVisit = LocalizedText("June to September (Dzukou lily bloom) and November to February (crisp skies)", "जून से सितंबर (लिली के फूल) और नवंबर से फरवरी (स्वच्छ आकाश)"),
            howToReach = HowToReach(
                train = LocalizedText("Dimapur Railway Station (DMV) is 95 km from Viswema base.", "दीमापुर रेलवे स्टेशन (DMV) विस्वेमा आधार से 95 किमी दूर है।"),
                flight = LocalizedText("Dimapur Airport (DMU) is 95 km away (~3 hours via Kohima).", "दीमापुर हवाई अड्डा (DMU) 95 किमी दूर है।"),
                bus = LocalizedText("25 km south of Kohima along NH-2 toward Viswema village, followed by a scenic mountain trek.", "कोहिमा से 25 किमी दक्षिण में विस्वेमा तक टैक्सी, फिर पैदल ट्रेक।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kisama Naga Heritage Village (10 km)", "किसामा नागा धरोहर ग्राम (10 किमी)"),
                LocalizedText("Kohima War Cemetery (25 km)", "कोहिमा युद्ध स्मारक (25 किमी)")
            ),
            latitude = 25.5546,
            longitude = 94.0757,
            rating = 4.9,
            wikiTitle = "Dzüko_Valley",
            commonsQuery = "Dzukou Valley Nagaland bamboo hills"
        ),
        TouristPlace(
            id = "in_kohima_war_cemetery",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_nl",
            name = LocalizedText("Kohima War Cemetery & Naga Heritage", "कोहिमा युद्ध स्मारक और नागा विरासत"),
            region = LocalizedText("Kohima, Nagaland", "कोहिमा, नागालैंड"),
            tagline = LocalizedText(
                "Poignant hillside terraces overlooking Kohima and Kisama village where Naga tribes unite",
                "कोहिमा की शांत पहाड़ी पर स्थित ऐतिहासिक स्मारक और नागा जनजातियों का किसामा धरोहर केंद्र"
            ),
            overview = LocalizedText(
                "Stepping silently across terraced emerald lawns in the heart of Kohima on Garrison Hill, the Kohima War Cemetery commemorates one of the most decisive turning points of the Second World War in Asia. Centered around the historic Battle of the Tennis Court marker, bronze plaques and the world-famous Kohima Epitaph remind visitors of extraordinary courage amidst peaceful hill breezes.\n\n" +
                    "Just 12 kilometers south sits Kisama Naga Heritage Village, showcasing authentic carved Morungs of all major Naga tribes.",
                "कोहिमा की हरी पहाड़ी पर सीढ़ीदार उद्यानों के रूप में सजा 'कोहिमा युद्ध स्मारक' द्वितीय विश्व युद्ध के सबसे निर्णायक मोड़ की स्मृति संजोए है। प्रसिद्ध टेनिस कोर्ट युद्ध स्थल और कोहिमा शिलालेख शांत पर्वतीय हवा के बीच अद्भुत गंभीरता का अनुभव कराते हैं।\n\n" +
                    "मात्र 12 किमी दक्षिण में स्थित 'किसामा नागा हेरिटेज विलेज' नागालैंड की प्रमुख जनजातियों के पारंपरिक 'मोरुंग' घरों और संस्कृति को जीवंत करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Honoring over 1,400 Allied soldiers who halted the 1944 advance across Assam and Burma in intense close-quarter combat around the Deputy Commissioner's bungalow tennis court, the site is carefully maintained by the Commonwealth War Graves Commission.",
                "1944 के भीषण कोहिमा युद्ध में अदम्य साहस दिखाने वाले सैनिकों की स्मृति में निर्मित यह शांत स्मारक आज राष्ट्रमंडल युद्ध कब्र आयोग द्वारा अत्यंत सुंदर ढंग से संरक्षित है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every December 1–10, neighboring Kisama Heritage Village hosts the spectacular Hornbill Festival—celebrated worldwide as the 'Festival of Festivals' with traditional warriors' chants, folk music, and indigenous Naga cuisine.",
                "प्रत्येक वर्ष 1 से 10 दिसंबर के बीच पास का किसामा हेरिटेज विलेज विश्व प्रसिद्ध 'हॉर्नबिल महोत्सव' की मेजबानी करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Read the moving Kohima Epitaph carved on the 2nd British Division memorial.\n• Pair your morning visit with Kohima State Museum and Kisama Heritage Village.\n• Plan early if visiting during the December Hornbill Festival.",
                "• स्मारक पर अंकित प्रसिद्ध कोहिमा शिलालेख अवश्य पढ़ें।\n• पास के कोहिमा राज्य संग्रहालय और किसामा धरोहर ग्राम की सैर भी जोड़ें।\n• दिसंबर के हॉर्नबिल महोत्सव हेतु पहले से बुकिंग व ILP सुनिश्चित करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (and December 1–10 Hornbill Festival)", "अक्टूबर से अप्रैल (तथा 1-10 दिसंबर हॉर्नबिल महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Dimapur Railway Station (74 km) connects directly with Guwahati.", "दीमापुर रेलवे स्टेशन (74 किमी) गुवाहाटी से सीधा जुड़ा है।"),
                flight = LocalizedText("Dimapur Airport (DMU) is 72 km away.", "दीमापुर हवाई अड्डा (DMU) 72 किमी दूर है।"),
                bus = LocalizedText("Regular NST buses and shared taxis climb from Dimapur via NH-29 to Kohima.", "दीमापुर से NH-29 द्वारा कोहिमा के लिए नियमित बसें व टैक्सी चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kisama Naga Heritage Village (12 km)", "किसामा नागा धरोहर ग्राम (12 किमी)"),
                LocalizedText("Khonoma Green Conservation Village (20 km)", "खोनोमा हरित गाँव (20 किमी)")
            ),
            latitude = 25.6672,
            longitude = 94.1037,
            rating = 4.8,
            wikiTitle = "Kohima_War_Cemetery",
            commonsQuery = "Kohima War Cemetery Nagaland"
        ),
        TouristPlace(
            id = "in_khonoma_green_village",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_nl",
            name = LocalizedText("Khonoma Green Village & Tragopan Sanctuary", "खोनोमा हरित ग्राम और अभयारण्य"),
            region = LocalizedText("Kohima District, Nagaland", "कोहिमा जिला, नागालैंड"),
            tagline = LocalizedText(
                "Asia's pioneering community-run green conservation village ringed by terraced Angami hills",
                "अंगामी नागा समुदाय द्वारा संचालित एशिया का पहला हरित संरक्षण गाँव और पक्षी अभयारण्य"
            ),
            overview = LocalizedText(
                "Nestled in an emerald amphitheater of ancient stepped paddy terraces just 20 kilometers west of Kohima, Khonoma is celebrated across Asia as India's first 'Green Village.' Centuries-old stone ceremonial gates, traditional Angami slate-and-timber cottages, and tranquil alder-tree forests frame a breathtaking highland sanctuary where the entire community banned hunting and logging forever.\n\n" +
                    "Inside the adjacent Khonoma Nature Conservation & Tragopan Sanctuary flourish rare Blyth's tragopans and over 200 Himalayan bird species.",
                "कोहिमा से मात्र 20 किमी पश्चिम में सीढ़ीदार धान के खेतों से घिरा 'खोनोमा' भारत के प्रथम 'ग्रीन विलेज' (हरित गाँव) के रूप में पूरे एशिया में प्रसिद्ध है। यहाँ के स्थानीय अंगामी नागा समुदाय ने शिकार और वृक्ष कटाई पर पूर्ण प्रतिबंध लगाकर अद्भुत संरक्षण की मिसाल कायम की है।\n\n" +
                    "पास के खोनोमा ट्रैगोपैन अभयारण्य में दुर्लभ ब्लाईथ ट्रैगोपैन और 200 से अधिक हिमालयी पक्षी प्रजातियाँ पाई जाती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically famed as a resilient Angami warrior village that defended its hills in the 19th century, Khonoma made history again in 1998 when elders established a 20 sq. km community-owned Tragopan wildlife sanctuary.",
                "19वीं सदी में अपनी वीरता के लिए प्रसिद्ध खोनोमा ने 1998 में 20 वर्ग किमी क्षेत्र में सामुदायिक ट्रैगोपैन वन्यजीव अभयारण्य स्थापित कर नया इतिहास रचा।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today travelers stay in warm Angami stone homestays, learn nitrogen-fixing alder farming, and walk forest trails with local conservation guides.",
                "आज पर्यटक आत्मीय अंगामी होमस्टे में ठहरते हैं, पारंपरिक जैविक खेती देखते हैं और स्थानीय संरक्षण गाइडों के साथ वन्यजीव सैर करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hire a local Khonoma youth guide to learn the history behind every carved ceremonial village gate.\n• Walk up to the tranquil terraced rice viewpoints above the village.\n• Carry your Nagaland Inner Line Permit and support local woven handicrafts.",
                "• पारंपरिक ग्राम द्वारों का इतिहास जानने के लिए स्थानीय गाइड की मदद लें।\n• गाँव के ऊपर स्थित सीढ़ीदार धान के खेतों के व्यूपॉइंट तक सैर अवश्य करें।\n• नागालैंड के लिए ILP साथ रखें और स्थानीय हस्तशिल्प को प्रोत्साहित करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Dimapur Railway Station (90 km via Kohima).", "दीमापुर रेलवे स्टेशन (कोहिमा होकर 90 किमी)।"),
                flight = LocalizedText("Dimapur Airport (DMU) is 90 km away.", "दीमापुर हवाई अड्डा (DMU) 90 किमी दूर है।"),
                bus = LocalizedText("20 km scenic hillside drive west of Kohima by hired taxis or local cabs.", "कोहिमा से 20 किमी पश्चिम में टैक्सी द्वारा सुंदर पहाड़ी यात्रा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kohima War Cemetery (20 km)", "कोहिमा युद्ध स्मारक (20 किमी)"),
                LocalizedText("Dzukou Valley Trailhead (32 km)", "ज़ुकोऊ घाटी (32 किमी)")
            ),
            latitude = 25.6525,
            longitude = 94.0227,
            rating = 4.9,
            wikiTitle = "Khonoma",
            commonsQuery = "Khonoma Green Village terraces Nagaland"
        ),

        // ================= TRIPURA (in_tr) =================
        TouristPlace(
            id = "in_ujjayanta_palace",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            stateId = "in_tr",
            name = LocalizedText("Ujjayanta Palace & Tripura State Museum", "उज्जयंत पैलेस और राज्य संग्रहालय"),
            region = LocalizedText("Agartala, Tripura", "अगरतला, त्रिपुरा"),
            tagline = LocalizedText(
                "Dazzling white Neo-Classical Manikya royal palace reflected across twin Mughal gardens",
                "मुगल उद्यानों और शांत जलाशयों के बीच प्रतिबिंबित माणिक्य राजवंश का भव्य श्वेत राजप्रासाद"
            ),
            overview = LocalizedText(
                "Standing regally in the heart of Agartala amidst lush Mughal-style lawns and symmetric water pools, Ujjayanta Palace is Tripura's architectural crown jewel. Built in sparkling white Indo-Saracenic and Neo-Classical elegance with three sweeping domes rising 26 meters high, its grand arched verandas house the Tripura State Museum—preserving Northeast India's finest collections of terracotta sculptures, royal Manikya coins, tribal textiles, and silk-and-bamboo heritage.",
                "अगरतला के हृदय में मुगल शैली के हरे-भरे उद्यानों और शांत सरोवरों के बीच खड़ा 'उज्जयंत पैलेस' त्रिपुरा का स्थापत्य मुकुटमणि है। तीन भव्य सफेद गुंबदों से सुशोभित इस महल में आज 'त्रिपुरा राज्य संग्रहालय' संचालित है, जहाँ पूर्वोत्तर भारत की टेराकोटा कला, माणिक्य राजवंश के सिक्के, पारंपरिक वस्त्र और बाँस शिल्प प्रदर्शित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed between 1899 and 1901 by Maharaja Radha Kishore Manikya—poetically named 'Ujjayanta' by Nobel Laureate Rabindranath Tagore, who shared close ties with Tripura's royal house—the palace served as Tripura's State Legislative Assembly until 2011 before becoming a grand public museum.",
                "1899 से 1901 के बीच महाराजा राधा किशोर माणिक्य द्वारा निर्मित इस महल को गुरुदेव रवींद्रनाथ टैगोर ने 'उज्जयंत' नाम दिया था। 2011 तक विधानसभा के रूप में कार्यरत रहने के बाद इसे भव्य राज्य संग्रहालय में रूपांतरित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Evening illumination casts shimmering mirror reflections across the palace fountains while nearby Jagannath Bari and Heritage Park showcase Tripura's tranquil charm.",
                "संध्या की रंगीन रोशनी में महल के फव्वारों का प्रतिबिंब अत्यंत मनमोहक लगता है, और पास स्थित जगन्नाथ बाड़ी व हेरिटेज पार्क यात्रियों को आकर्षित करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk through both wings of the Tripura State Museum to explore tribal weaving and archaeological galleries.\n• Return at dusk to photograph the glowing white palace reflected in the main pool.\n• Pair with nearby Jagannath Temple and Heritage Park.",
                "• संग्रहालय के दोनों खंडों में जनजातीय वस्त्र व पुरातत्व दीर्घाओं का अवलोकन करें।\n• शाम को रोशनी में झिलमिलाते महल का सरोवर में प्रतिबिंब अवश्य देखें।\n• पास के जगन्नाथ मंदिर और हेरिटेज पार्क की सैर भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Agartala Railway Station (AGTL) is 6 km away.", "अगरतला रेलवे स्टेशन (AGTL) 6 किमी दूर है।"),
                flight = LocalizedText("Maharaja Bir Bikram Airport, Agartala (IXA) is 12 km away.", "महाराजा वीर विक्रम हवाई अड्डा, अगरतला (IXA) 12 किमी दूर है।"),
                bus = LocalizedText("Located right in central Agartala with convenient e-rickshaws and city buses.", "अगरतला शहर के केंद्र में स्थित होने से सहज स्थानीय परिवहन उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jagannath Bari Temple (0.4 km)", "जगन्नाथ बाड़ी मंदिर (0.4 किमी)"),
                LocalizedText("Neermahal Water Palace (53 km)", "नीरमहल जल प्रासाद (53 किमी)")
            ),
            latitude = 23.8371,
            longitude = 91.2827,
            rating = 4.8,
            wikiTitle = "Ujjayanta_Palace",
            commonsQuery = "Ujjayanta Palace Agartala Tripura"
        ),
        TouristPlace(
            id = "in_neermahal_palace",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_tr",
            name = LocalizedText("Neermahal Water Palace", "नीरमहल जल प्रासाद"),
            region = LocalizedText("Melaghar, Sipahijala, Tripura", "मेलाघर, सिपाहीजला, त्रिपुरा"),
            tagline = LocalizedText(
                "Romantic white-and-crimson royal summer palace floating amidst Rudrasagar Lake",
                "रुद्रसागर झील के शांत जल के मध्य तैरता लाल व सफेद रंग का अद्भुत राजसी जल-महल"
            ),
            overview = LocalizedText(
                "Rising magically out of the center of tranquil Rudrasagar Lake near Melaghar, Neermahal ('Water Palace') is the largest water palace in India and one of only two lakeshore palaces of its kind in the country. Reached by serene wooden motorboats gliding across lotus-strewn waters, its sandstone domes, jharokha pavilions, and hanging gardens blend Hindu temple motifs with Mughal elegance.",
                "मेलाघर के पास शांत रुद्रसागर झील के ठीक मध्य से उभरा 'नीरमहल' (जल महल) भारत का सबसे बड़ा जल-प्रासाद है। कमल के फूलों से सजी झील में नाव द्वारा पहुँचने पर इसके लाल व सफेद गुंबद, झरोखे और छत के उद्यान हिंदू व मुगल वास्तुकला का अनूठा संगम दिखाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Commissioned in 1930 and completed in 1938 by Maharaja Bir Bikram Kishore Manikya Bahadur as an enchanting summer retreat, Neermahal sits at the heart of Ramsar-listed Rudrasagar wetland.",
                "1930 से 1938 के बीच महाराजा वीर विक्रम किशोर माणिक्य बहादुर द्वारा ग्रीष्मकालीन विश्राम महल के रूप में निर्मित नीरमहल आज रामसर आर्द्रभूमि रुद्रसागर झील का केंद्रबिंदु है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Rudrasagar hosts the vibrant annual Neermahal Water Festival featuring boat races, while morning visitors watch migratory waterfowl lift off against the palace domes.",
                "आज रुद्रसागर झील पर प्रतिवर्ष 'नीरमहल जल महोत्सव' में नौका दौड़ आयोजित होती है और सुबह प्रवासी पक्षी महल के चारों ओर उड़ान भरते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the short wooden boat crossing from Rajghat jetty across Rudrasagar Lake.\n• Climb to the open rooftop pavilions for sweeping 360-degree lake vistas.\n• Combine easily with nearby Sepahijala Wildlife Sanctuary.",
                "• राजघाट जेट्टी से नाव द्वारा रुद्रसागर झील पार कर महल तक जाएँ।\n• झील के 360-डिग्री दृश्य के लिए महल की खुली छत वाले मंडपों पर अवश्य चढ़ें।\n• पास के सिपाहीजला वन्यजीव अभयारण्य की सैर भी साथ जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (plus Neermahal Water Festival in August/December)", "अक्टूबर से मार्च (तथा नीरमहल जल महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Agartala Railway Station (53 km) or Udaipur Tripura Station (35 km).", "अगरतला रेलवे स्टेशन (53 किमी) या उदयपुर स्टेशन (35 किमी)।"),
                flight = LocalizedText("Maharaja Bir Bikram Airport, Agartala (60 km).", "अगरतला हवाई अड्डा (60 किमी)।"),
                bus = LocalizedText("Regular buses and taxis run from Agartala via Bishramganj to Melaghar (53 km).", "अगरतला से विश्रामगंज होकर मेलाघर (53 किमी) तक नियमित बस व टैक्सी सुविधा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tripura Sundari Temple, Udaipur (35 km)", "त्रिपुरा सुंदरी मंदिर, उदयपुर (35 किमी)"),
                LocalizedText("Sepahijala Clouded Leopard Sanctuary (28 km)", "सिपाहीजला वन्यजीव अभयारण्य (28 किमी)")
            ),
            latitude = 23.4959,
            longitude = 91.3152,
            rating = 4.8,
            wikiTitle = "Neermahal",
            commonsQuery = "Neermahal Water Palace Rudrasagar Lake Tripura"
        ),
        TouristPlace(
            id = "in_unakoti_rock_carvings",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_tr",
            name = LocalizedText("Unakoti Ancient Rock Carvings", "उनाकोटी प्राचीन शैल प्रतिमाएँ"),
            region = LocalizedText("Unakoti District, Northern Tripura", "उनाकोटी जिला, उत्तरी त्रिपुरा"),
            tagline = LocalizedText(
                "Colossal forest-cliff Shaivite bas-reliefs and waterfalls dating back to the 7th–9th centuries",
                "घने जंगल और झरनों के बीच चट्टानों पर तराशी गई 7वीं-9वीं सदी की विशाल शैव मूर्तियाँ"
            ),
            overview = LocalizedText(
                "Tucked inside the lush Raghunandan Hills forest near Kailashahar, Unakoti ('One Less Than a Crore') is an astonishing archaeological open-air Shaivite sanctuary. Towering up to 30 feet straight out of moss-covered sandstone cliffs stand monumental bas-relief carvings of Lord Shiva (Unakotiswara Kal Bhairava), Goddess Durga, and Ganesha bathed softly by forest waterfalls.",
                "कैलाशहर के पास रघुनंदन पहाड़ियों के हरे जंगल में छिपा 'उनाकोटी' (एक करोड़ से एक कम) भारत का अद्भुत प्राचीन शैल-निर्मित शैव तीर्थ है। काई से ढकी पहाड़ी चट्टानों पर 30 फीट तक ऊँची उनाकोटीश्वर काल भैरव, देवी दुर्गा और भगवान गणेश की विशाल प्रतिमाएँ और बहते झरने विस्मित कर देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Dated stylistically to the 7th–9th centuries CE, Unakoti is wrapped in charming folklore of Lord Shiva resting overnight en route to Kashi with ninety-nine lakh ninety-nine thousand nine hundred ninety-nine gods—transformed into stone at dawn.",
                "7वीं से 9वीं शताब्दी ईस्वी की इस धरोहर से लोककथा जुड़ी है कि काशी जाते समय भगवान शिव के साथ एक करोड़ से एक कम देवगण रात्रि विश्राम के पश्चात सूर्योदय होने पर शिला रूप में यहीं प्रतिष्ठित हो गए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Included on UNESCO's Tentative Heritage List, Unakoti celebrates Ashokastami Mela each spring amidst serene forest stairs and misty cascades.",
                "यूनेस्को की संभावित विश्व धरोहर सूची में शामिल उनाकोटी में प्रत्येक वसंत 'अशोकाष्टमी मेला' बड़े उत्साह से मनाया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk the shaded stone steps between the colossal Shiva head and Ganesha trio carved above the stream.\n• Visit morning hours when slanted sunlight highlights every weathered granite relief.",
                "• जलधारा के किनारे विशाल शिव मुख और गणेश प्रतिमाओं के बीच की छायादार सीढ़ियों पर चलें।\n• प्रातःकाल के समय जाएँ जब तिरछी धूप शैल-नक्काशी को उभारती है।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Kumarghat Railway Station (25 km) or Dharmanagar Station (30 km).", "कुमारघाट रेलवे स्टेशन (25 किमी) या धर्मनगर स्टेशन (30 किमी)।"),
                flight = LocalizedText("Maharaja Bir Bikram Airport, Agartala (155 km).", "अगरतला हवाई अड्डा (155 किमी)।"),
                bus = LocalizedText("8 km from Kailashahar town and easily reached from Kumarghat by local autos or cabs.", "कैलाशहर से 8 किमी तथा कुमारघाट से टैक्सी व ऑटो द्वारा सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kailashahar Heritage Town (8 km)", "कैलाशहर (8 किमी)"),
                LocalizedText("Jampui Hills Orange Ridge (65 km)", "जम्पुई हिल्स (65 किमी)")
            ),
            latitude = 24.3168,
            longitude = 92.0672,
            rating = 4.9,
            wikiTitle = "Unakoti",
            commonsQuery = "Unakoti rock carvings Shiva Tripura"
        )
    )
}
