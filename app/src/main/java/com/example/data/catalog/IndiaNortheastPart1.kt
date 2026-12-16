package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaNortheastPart1 {
    val places: List<TouristPlace> = listOf(
        // ================= SIKKIM (in_sk) =================
        TouristPlace(
            id = "in_rumtek_monastery",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_sk",
            name = LocalizedText("Rumtek Dharma Chakra Centre", "रुमटेक मठ, गंगटोक"),
            region = LocalizedText("Gangtok, Sikkim", "गंगटोक, सिक्किम"),
            tagline = LocalizedText(
                "Grand Kagyu Buddhist monastery nestled across misty green cardamom valleys facing Gangtok",
                "गंगटोक के सामने इलायची की हरी घाटियों में बसा भव्य काग्यू बौद्ध मठ"
            ),
            overview = LocalizedText(
                "Perched across a terraced mountain ridge 23 kilometers from Gangtok, Rumtek Monastery is Sikkim's largest and most magnificent seat of Tibetan Buddhism. Modeled after the historic Tsurphu Monastery in Tibet, its crimson-and-gold roofs gleam against swirling Himalayan mists while courtyard prayer wheels spin quietly beneath towering pines.\n\n" +
                    "Inside the main shrine hall shimmer intricate wall murals, priceless sacred thangkas, a four-meter golden Shakyamuni Buddha, and the jeweled Golden Stupa honoring the 16th Gyalwang Karmapa.",
                "गंगटोक से 23 किमी दूर हरी पहाड़ी पर स्थित 'रुमटेक मठ' सिक्किम का सबसे बड़ा और भव्य बौद्ध मठ है। तिब्बत के प्रसिद्ध त्सुरफू मठ की शैली में निर्मित इसकी लाल और स्वर्णिम छतें हिमालयी धुंध में अत्यंत मनमोहक दिखती हैं।\n\n" +
                    "मुख्य प्रार्थना कक्ष में सूक्ष्म भित्तिचित्र, अमूल्य थांका पेंटिंग, स्वर्ण बुद्ध प्रतिमा और 16वें करमापा का रत्नजटित स्वर्ण स्तूप आध्यात्मिक शांति का संचार करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally built in 1740 by the 12th Karmapa and magnificently rebuilt in the 1960s by the 16th Gyalwang Karmapa Rangjung Rigpe Dorje with patronage from the Chogyal of Sikkim, Rumtek became the global seat-in-exile of the Karma Kagyu lineage.",
                "मूल रूप से 1740 में 12वें करमापा द्वारा स्थापित और 1960 के दशक में 16वें करमापा व सिक्किम के चोग्याल द्वारा पुनर्निर्मित यह मठ कर्म काग्यू परंपरा का विश्व-प्रसिद्ध केंद्र बना।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today resident monks chant daily prayers beside Karma Shri Nalanda Institute, welcoming respectful travelers to witness serene monastic discipline and golden masked Tsechu dances.",
                "आज यहाँ भिक्षु प्रतिदिन प्रार्थना और अध्ययन करते हैं तथा शांत यात्रियों को मठ की अनुशासित परंपरा और उत्सव नृत्य देखने का सौभाग्य मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in the morning for clear Gangtok ridge panoramas before afternoon valley fog rises.\n• Explore both the main Dharma Chakra shrine hall and the neighboring Golden Stupa chamber.\n• Carry original photo ID for the peaceful heritage security check at the entrance.",
                "• दोपहर की धुंध से पहले स्पष्ट पर्वतीय दृश्य हेतु सुबह मठ पहुँचें।\n• मुख्य पूजा सभागार के साथ स्वर्ण स्तूप कक्ष के दर्शन अवश्य करें।\n• प्रवेश पर सामान्य पहचान जांच के लिए मूल पहचान पत्र साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("March to June and September to December", "मार्च से जून और सितंबर से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri Junction (NJP) is 125 km downhill.", "न्यू जलपाईगुड़ी जंक्शन (NJP) 125 किमी दूर है।"),
                flight = LocalizedText("Pakyong Airport (PYG) is 28 km away; Bagdogra Airport (IXB) is 125 km.", "पाक्योंग हवाई अड्डा (28 किमी) या बागडोगरा हवाई अड्डा (125 किमी)।"),
                bus = LocalizedText("Reached via shared taxis or private cabs from Gangtok SNT Stand (23 km).", "गंगटोक से टैक्सी व स्थानीय वाहनों द्वारा सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Ban Jhakri Waterfalls (18 km)", "बन झाकरी जलप्रपात (18 किमी)"),
                LocalizedText("MG Marg & Namgyal Institute of Tibetology (21 km)", "नामग्याल तिब्बतोलॉजी संस्थान (21 किमी)")
            ),
            latitude = 27.2886,
            longitude = 88.5618,
            rating = 4.8,
            wikiTitle = "Rumtek_Monastery",
            commonsQuery = "Rumtek Monastery Gangtok Sikkim"
        ),
        TouristPlace(
            id = "in_tsomgo_lake",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_sk",
            name = LocalizedText("Tsomgo (Changu) Lake", "त्सोमगो (चांगू) झील"),
            region = LocalizedText("East Sikkim, Sikkim", "पूर्वी सिक्किम, सिक्किम"),
            tagline = LocalizedText(
                "Sacred glacial emerald alpine lake at 3,753 m reflecting snow peaks along old Silk Route",
                "प्राचीन सिल्क रूट पर 3,753 मीटर की ऊँचाई पर बर्फीली चोटियों को प्रतिबिंबित करती पावन झील"
            ),
            overview = LocalizedText(
                "Cradled at an exhilarating 3,753 meters (12,313 feet) along the dramatic mountain highway climbing east from Gangtok toward Nathu La, Tsomgo Lake—locally revered as Changu Lake—is a breathtaking oval glacial waterbody fed by melting alpine snows. Completely frozen in midwinter and bordered by blooming rhododendrons and primulas in spring, its surface mirrors steep snow-dusted crags in crystal clarity.",
                "गंगटोक से नाथू ला की ओर जाने वाले रोमांचक पर्वतीय मार्ग पर 3,753 मीटर (12,313 फीट) की ऊँचाई पर स्थित 'त्सोमगो झील' (चांगू झील) हिमनदों से पोषित एक अद्भुत अल्पाइन झील है। सर्दियों में यह पूरी तरह बर्फ में जम जाती है और वसंत में रोडोडेंड्रोन व जंगली फूलों के बीच बर्फीली चोटियों का दर्पण बन जाती है।"
            ),
            historyAndOrigin = LocalizedText(
                "For centuries, Buddhist monks of Sikkim divined auspicious predictions from the shifting hues of Tsomgo ('Source of Water' in Bhutia), lying along the historic Kalimpong–Lhasa Silk Road caravan trail.",
                "भूटिया भाषा में 'जल का स्रोत' कहलाने वाली इस पावन झील से सदियों तक सिक्किम के लामा रंगों के परिवर्तन को देखकर शुभ संकेत पढ़ा करते थे; यह प्राचीन सिल्क रोड मार्ग का प्रमुख पड़ाव रही है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today visitors stroll along the snowy lakeside promenade, enjoy aerial cable car rides up to high ridges, and warm up with hot momos and ginger tea at mountain stalls.",
                "आज यात्री बर्फीले किनारों पर टहलते हैं, ऊँचाई तक जाने वाले केबल कार की सवारी करते हैं और पहाड़ी स्टालों पर गरमागरम चाय व मोमोज़ का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrange your Sikkim Protected Area Permit in advance through a registered Gangtok travel operator.\n• Dress in warm windproof layers and sturdy snow-friendly footwear.\n• Pair with Baba Harbhajan Singh Mandir and Nathu La (when open with permit).",
                "• गंगटोक के पंजीकृत टूर ऑपरेटर से पहले ही संरक्षित क्षेत्र परमिट (Permit) बनवा लें।\n• तेज ठंड से बचाव हेतु गर्म जैकेट, दस्ताने और ग्रिप वाले जूते पहनें।\n• परमिट के साथ पास के बाबा हरभजन सिंह मंदिर और नाथू ला की सैर भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("March to May (rhododendrons & snow) and October to December", "मार्च से मई (फूल व बर्फ) और अक्टूबर से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri Junction (NJP) is 160 km via Gangtok.", "न्यू जलपाईगुड़ी जंक्शन (NJP) गंगटोक होकर 160 किमी दूर है।"),
                flight = LocalizedText("Pakyong Airport (60 km) or Bagdogra Airport (160 km).", "पाक्योंग एयरपोर्ट (60 किमी) या बागडोगरा एयरपोर्ट (160 किमी)।"),
                bus = LocalizedText("Reached from Gangtok (38 km) via regulated permit tourist SUVs.", "गंगटोक (38 किमी) से परमिट युक्त पर्यटक वाहनों द्वारा पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Baba Harbhajan Singh Mandir (15 km)", "बाबा हरभजन सिंह मंदिर (15 किमी)"),
                LocalizedText("Nathu La Border Pass (18 km)", "नाथू ला दर्रा (18 किमी)")
            ),
            latitude = 27.3748,
            longitude = 88.7634,
            rating = 4.9,
            wikiTitle = "Lake_Tsomgo",
            commonsQuery = "Tsomgo Lake Changu Sikkim snow"
        ),
        TouristPlace(
            id = "in_khangchendzonga_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_sk",
            name = LocalizedText("Khangchendzonga National Park", "कंचनजंगा राष्ट्रीय उद्यान"),
            region = LocalizedText("North & West Sikkim", "उत्तरी व पश्चिमी सिक्किम"),
            tagline = LocalizedText(
                "India's sole UNESCO Mixed World Heritage sanctuary beneath the sacred 8,586 m Kanchenjunga",
                "पवित्र 8,586 मीटर कंचनजंगा शिखर के नीचे भारत की एकमात्र मिश्रित यूनेस्को विश्व धरोहर"
            ),
            overview = LocalizedText(
                "Cradling the towering 8,586-meter Mount Khangchendzonga—Earth's third-highest peak—along with twenty sparkling glaciers including Zemu Glacier, Khangchendzonga National Park spans one of the steepest ecological gradients on the planet, rising from lush subtropical orchids to stark glacial summits.\n\n" +
                    "Its pristine rhododendron forests and high meadows shelter red pandas, snow leopards, Himalayan tahrs, and sacred emerald lakes revered by Lepcha and Bhutia traditions.",
                "विश्व की तीसरी सर्वोच्च चोटी 8,586 मीटर ऊँचे कंचनजंगा पर्वत और विशाल ज़ेमू ग्लेशियर को समेटे 'कंचनजंगा राष्ट्रीय उद्यान' पृथ्वी की सबसे अनूठी जैव-विविधता और पवित्र सांस्कृतिक धरोहर है—जो भारत की एकमात्र यूनेस्को 'मिश्रित' विश्व धरोहर है।\n\n" +
                    "इसके सघन रोडोडेंड्रोन वनों और अल्पाइन चरागाहों में लाल पांडा, हिम तेंदुआ, हिमालयी थार और लेप्चा-भूटिया परंपरा में पूजनीय पावन झीलें विद्यमान हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Protected as a National Park in 1977 and revered for centuries as 'Beyul Demojong'—the sacred hidden valley blessed by Guru Padmasambhava—the park earned historic UNESCO Mixed World Heritage status in 2016.",
                "1977 में राष्ट्रीय उद्यान घोषित और सदियों से गुरु पद्मसंभव की पावन भूमि 'बेयुल देमोजोंग' के रूप में पूजित इस उद्यान को 2016 में यूनेस्को मिश्रित विश्व धरोहर घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "High-mountain trekkers starting from historic Yuksom follow the classic Goecha La trail past tranquil Dzongri meadows, while non-trekkers soak in stunning park vistas from Pelling and Khecheopalri Sacred Lake.",
                "युक्सोम से गोएचा ला और द्जोंगरी मार्ग पर जाने वाले ट्रेकर्स के साथ-साथ सामान्य यात्री पेलिंग व पवित्र खेचियोपालरी झील से इसकी दिव्य छटा निहारते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit historic Yuksom (Sikkim's first capital) and the serene Khecheopalri Wishing Lake along the buffer rim.\n• For Goecha La treks, join a certified Sikkim trekking guide with proper permits.\n• Respect local sacred traditions around all alpine lakes and ridges.",
                "• बफर क्षेत्र के पास स्थित ऐतिहासिक युक्सोम और पावन खेचियोपालरी झील के दर्शन अवश्य करें।\n• गोएचा ला ट्रेक के लिए प्रमाणित गाइड और आवश्यक परमिट के साथ यात्रा करें।\n• स्थानीय परंपरा के अनुसार पवित्र झीलों और पर्वतों की मर्यादा बनाए रखें।"
            ),
            bestTimeToVisit = LocalizedText("March to May and October to November", "मार्च से मई और अक्टूबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri Junction (NJP) is 150 km to Yuksom gateway.", "न्यू जलपाईगुड़ी जंक्शन (NJP) युक्सोम प्रवेश द्वार से 150 किमी दूर है।"),
                flight = LocalizedText("Bagdogra Airport (IXB) is 155 km; Pakyong Airport (130 km).", "बागडोगरा हवाई अड्डा (155 किमी) या पाक्योंग एयरपोर्ट (130 किमी)।"),
                bus = LocalizedText("Shared jeeps and cabs connect Siliguri, Pelling, and Gangtok to Yuksom.", "सिलीगुड़ी, पेलिंग और गंगटोक से युक्सोम तक जीप व टैक्सी उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Khecheopalri Sacred Lake (28 km from Pelling)", "खेचियोपालरी झील (पेलिंग से 28 किमी)"),
                LocalizedText("Dubdi Monastery, Yuksom (3 km)", "दुबदी मठ, युक्सोम (3 किमी)")
            ),
            latitude = 27.6000,
            longitude = 88.2000,
            rating = 4.9,
            wikiTitle = "Khangchendzonga_National_Park",
            commonsQuery = "Khangchendzonga National Park Sikkim mountain"
        ),

        // ================= ASSAM EXTRAS (in_as) =================
        TouristPlace(
            id = "in_kamakhya_guwahati",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_as",
            name = LocalizedText("Kamakhya Temple, Nilachal Hill", "कामाख्या शक्तिपीठ, गुवाहाटी"),
            region = LocalizedText("Guwahati, Assam", "गुवाहाटी, असम"),
            tagline = LocalizedText(
                "Ancient Nilachal hilltop Shakti Peetha overlooking the mighty Brahmaputra River",
                "ब्रह्मपुत्र नदी के ऊपर नीलांचल पर्वत पर प्रतिष्ठित भारत का परम पावन शक्तिपीठ"
            ),
            overview = LocalizedText(
                "Crowning wooded Nilachal Hill high above the broad currents of the Brahmaputra River in Guwahati, Kamakhya Temple is among the oldest and most revered Shakti Peethas in India. Its distinctive beehive-shaped Nilachala dome—surrounded by curved brick-and-stone panels of sculpted deities—shelters a quiet natural rock cleft fed by an eternal underground spring rather than a sculpted idol.",
                "गुवाहाटी में विशाल ब्रह्मपुत्र नदी के ऊपर नीलांचल पर्वत पर स्थित 'माँ कामाख्या मंदिर' भारत के प्राचीनतम और सर्वाधिक पूजनीय शक्तिपीठों में से एक है। इसकी विशिष्ट गुंबदाकार नीलांचल वास्तुकला के भीतर बिना किसी मूर्ति के एक पावन प्राकृतिक शिला-कुंड की पूजा होती है, जिसमें सदैव प्राकृतिक जलस्रोत बहता रहता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Referenced in ancient Kalika Purana and Yogini Tantra as Kamarupa's spiritual center, the present stone temple was reconstructed in 1565 CE by Koch Bihar king Naranarayana and his brother Chilarai after earlier 8th–10th century Kamarupa stone sanctuaries.",
                "कालिका पुराण में वर्णित कामरूप के इस पावन केंद्र में वर्तमान मंदिर का पुनर्निर्माण 1565 ईस्वी में कोच वंश के राजा नरनारायण और चिलाराय ने करवाया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every June during Ambubachi Mela, lakhs of devotees and sadhus gather peacefully across Nilachal Hill while panoramic Brahmaputra sunset views reward visitors year-round.",
                "प्रत्येक जून में प्रसिद्ध 'अंबुबाची मेला' के दौरान लाखों श्रद्धालु यहाँ एकत्र होते हैं, वहीं नीलांचल से ब्रह्मपुत्र का सूर्यास्त दृश्य अत्यंत मनोहारी होता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive early morning for serene hill breezes and peaceful temple courtyard darshan.\n• Walk up to the Brahmaputra viewpoint behind the complex for sweeping river vistas.\n• Pair with a river ferry to tiny Umananda Peacock Island temple in Guwahati.",
                "• शांत दर्शन और पर्वतीय वातावरण के लिए सुबह जल्दी मंदिर पहुँचें।\n• परिसर के पीछे स्थित व्यूपॉइंट से ब्रह्मपुत्र नदी का भव्य दृश्य अवश्य देखें।\n• ब्रह्मपुत्र के मध्य स्थित उमानंद द्वीप मंदिर की नौका यात्रा भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (and Ambubachi Mela in June)", "अक्टूबर से अप्रैल (तथा जून में अंबुबाची मेला)"),
            howToReach = HowToReach(
                train = LocalizedText("Kamakhya Junction (KYQ) is 4 km downhill; Guwahati Junction (GHY) is 8 km.", "कामाख्या जंक्शन (KYQ) 4 किमी और गुवाहाटी जंक्शन 8 किमी दूर है।"),
                flight = LocalizedText("Lokpriya Gopinath Bordoloi International Airport, Guwahati (GAU) is 18 km away.", "गुवाहाटी अंतरराष्ट्रीय हवाई अड्डा (GAU) 18 किमी दूर है।"),
                bus = LocalizedText("ASTC shuttle buses and taxis climb directly from Adabari/Kamakhya Gate to Nilachal Hill.", "अदाबारी और कामाख्या गेट से पहाड़ी मंदिर तक नियमित शटल व टैक्सी चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Umananda Peacock Island Temple (9 km)", "उमानंद द्वीप मंदिर (9 किमी)"),
                LocalizedText("Assam State Museum (8 km)", "असम राज्य संग्रहालय (8 किमी)")
            ),
            latitude = 26.1664,
            longitude = 91.7055,
            rating = 4.9,
            wikiTitle = "Kamakhya_Temple",
            commonsQuery = "Kamakhya Temple Guwahati Assam"
        ),
        TouristPlace(
            id = "in_majuli_island",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_as",
            name = LocalizedText("Majuli River Island & Satras", "माजुली नदी द्वीप और सत्र"),
            region = LocalizedText("Majuli, Upper Assam", "माजुली, ऊपरी असम"),
            tagline = LocalizedText(
                "World's largest river island in the Brahmaputra preserving Neo-Vaishnavite Satra monasteries",
                "ब्रह्मपुत्र के मध्य विश्व का सबसे बड़ा नदी द्वीप और नव-वैष्णव 'सत्र' मठों की पावन भूमि"
            ),
            overview = LocalizedText(
                "Surrounded by the vast shimmering currents of the Brahmaputra River in Upper Assam, Majuli stands as one of the world's largest inhabited river islands and the spiritual capital of Assamese Neo-Vaishnavite culture. Across tranquil bamboo villages, emerald wetlands, and mustard fields flourish historic Satra monasteries—such as Kamalabari, Auniati, and Samaguri—where monks preserve classical Sattriya dance, poetic Bhaona theater, and extraordinary handmade bamboo-and-clay masks.",
                "ऊपरी असम में विशाल ब्रह्मपुत्र नदी की धाराओं से घिरा 'माजुली' विश्व के सबसे बड़े आबाद नदी द्वीपों में से एक और असमिया नव-वैष्णव संस्कृति की आध्यात्मिक राजधानी है। बाँस से बने शांत गाँवों और झीलों के बीच कमलाबाड़ी, औनिआटी और समागुड़ी जैसे ऐतिहासिक 'सत्र' मठ स्थित हैं, जहाँ सदियों पुरानी सत्रिया नृत्य, भावना नाट्य और अनूठी मुखौटा निर्माण कला जीवित है।"
            ),
            historyAndOrigin = LocalizedText(
                "Transformed in the 16th century by Assamese saint-reformer Srimanta Sankardev and his disciple Madhavdev into a flourishing cradle of Ekasarana Vaishnavism, Majuli's Satras have safeguarded Assam's manuscripts, music, and egalitarian heritage for over 500 years.",
                "16वीं सदी में महान असमिया संत श्रीमंत शंकरदेव और माधवदेव द्वारा नव-वैष्णव आंदोलन के केंद्र के रूप में विकसित माजुली के सत्रों ने 500 वर्षों से असम की पांडुलिपियों, संगीत और समतामूलक संस्कृति को संजोया है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today travelers arrive via picturesque wooden ferry crossings from Jorhat's Nimati Ghat, cycling peacefully along green earthen embankments past Mishing stilt homes and colorful Samaguri mask workshops.",
                "आज यात्री जोरहाट के निमाती घाट से पारंपरिक नौका द्वारा माजुली पहुँचते हैं और साइकिल से मिशिंग जनजाति के सुंदर गाँवों व समागुड़ी मुखौटा कार्यशालाओं की सैर करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the scenic Brahmaputra ferry from Nimati Ghat (Jorhat) to Kamalabari Ghat.\n• Visit Samaguri Satra to meet master artisans crafting traditional Bhaona mythological masks.\n• Cycle through peaceful Mishing stilt villages and watch migratory birds along wetlands.",
                "• जोरहाट के निमाती घाट से कमलाबाड़ी घाट तक ब्रह्मपुत्र नौका यात्रा का आनंद लें।\n• पारंपरिक मुखौटा शिल्प देखने के लिए समागुड़ी सत्र अवश्य जाएँ।\n• मिशिंग गाँवों में साइकिल सैर करें और शांत झीलों में प्रवासी पक्षी देखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and Raas Mahotsav in November)", "अक्टूबर से मार्च (तथा नवंबर में रास महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Jorhat Town (JT) or Mariani Junction (~16 km from Nimati Ghat ferry).", "जोरहाट टाउन या मरियानी जंक्शन (निमाती घाट फेरी से लगभग 16 किमी)।"),
                flight = LocalizedText("Jorhat Airport (JRH) is 22 km from Nimati Ghat ferry terminal.", "जोरहाट हवाई अड्डा (JRH) निमाती घाट से 22 किमी दूर है।"),
                bus = LocalizedText("Regular ferries cross daily from Nimati Ghat (Jorhat) to Kamalabari Ghat in Majuli.", "निमाती घाट से माजुली के कमलाबाड़ी घाट तक प्रतिदिन नियमित फेरी चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Samaguri Mask-Making Satra (10 km)", "समागुड़ी मुखौटा सत्र (10 किमी)"),
                LocalizedText("Auniati & Dakshinpat Satras (12 km)", "औनिआटी व दक्षिणपाट सत्र (12 किमी)")
            ),
            latitude = 26.9504,
            longitude = 94.1669,
            rating = 4.8,
            wikiTitle = "Majuli",
            commonsQuery = "Majuli island Satra Brahmaputra Assam"
        ),

        // ================= ARUNACHAL PRADESH (in_ar) =================
        TouristPlace(
            id = "in_tawang_monastery",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_ar",
            name = LocalizedText("Tawang Monastery (Galden Namgey Lhatse)", "तवांग मठ"),
            region = LocalizedText("Tawang, Arunachal Pradesh", "तवांग, अरुणाचल प्रदेश"),
            tagline = LocalizedText(
                "India's largest Himalayan Buddhist monastery perched at 3,000 m above misty Monpa valleys",
                "3,000 मीटर की ऊँचाई पर मोनपा घाटियों के ऊपर स्थित भारत का सबसे बड़ा बौद्ध मठ"
            ),
            overview = LocalizedText(
                "Standing majestically like an ancient fortified citadel atop a 3,048-meter ridge overlooking the sweeping Tawang-Chu valley, Tawang Monastery is the largest Buddhist monastery in India and the second-largest in the world after Potala Palace. Inside its ochre-and-white walled enclosure stand sixty-five residential quarters, a three-story Dukhang assembly hall housing an 8-meter golden Buddha, and a priceless library of ancient gold-lettered Kangyur manuscripts.\n\n" +
                    "Along the mountain road up via 4,170-meter Sela Pass shimmer turquoise glacial lakes and fluttering prayer flags.",
                "तवांग-चू घाटी के ऊपर 3,048 मीटर ऊँची पहाड़ी पर किसी भव्य दुर्ग की भाँति खड़ा 'तवांग मठ' भारत का सबसे बड़ा और विश्व का दूसरा सबसे बड़ा बौद्ध मठ है। इसके विशाल प्रांगण में 65 आवासीय भवन, तीन मंजिला दुखांग सभाकक्ष में 8 मीटर ऊँची स्वर्ण बुद्ध प्रतिमा और स्वर्ण अक्षरों वाली प्राचीन पांडुलिपियों का अमूल्य पुस्तकालय सुरक्षित है।\n\n" +
                    "4,170 मीटर ऊँचे सेला दर्रे से गुजरता मार्ग बर्फीली झीलों और रंगीन प्रार्थना ध्वजों से सजा रहता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1680–1681 CE by Merak Lama Lodre Gyatso in accordance with the wishes of the 5th Dalai Lama, Tawang Monastery remains the spiritual heartland of the indigenous Monpa people and birthplace of the 6th Dalai Lama.",
                "1680–81 ईस्वी में पांचवें दलाई लामा के निर्देश पर मेराक लामा लोद्रे ग्यात्सो द्वारा स्थापित यह मठ मोनपा समुदाय की आस्था का केंद्र और छठे दलाई लामा की जन्मभूमि रहा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today over 400 monks reside and study at Tawang, celebrating vibrant Torgya and Losar festivals alongside serene excursions to nearby Nuranang (Jang) Falls and Madhuri Lake.",
                "आज यहाँ 400 से अधिक भिक्षु निवास व अध्ययन करते हैं; तोर्ग्या व लोसार उत्सवों के साथ पास के नूरानांग जलप्रपात और संगेतसर (माधुरी) झील यात्रियों को मंत्रमुग्ध करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Obtain your Inner Line Permit (ILP) online ahead of travel into Arunachal Pradesh.\n• Break your scenic road ascent across Sela Pass with a stop in Bomdila or Dirang.\n• Visit nearby Nuranang Falls and Tawang War Memorial.",
                "• अरुणाचल प्रदेश यात्रा से पूर्व ऑनलाइन इनर लाइन परमिट (ILP) अवश्य प्राप्त करें।\n• सेला दर्रा पार करते समय बोमडिला या दिरांग में विश्राम कर ऊँचाई के अनुकूलन करें।\n• पास स्थित नूरानांग जलप्रपात और तवांग युद्ध स्मारक भी अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("March to June and September to November", "मार्च से जून और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Rangapara North / Naharlagun or Guwahati railheads (~320–480 km mountain drive).", "गुवाहाटी या रंगापाड़ा नॉर्थ निकटतम प्रमुख रेलवे स्टेशन हैं।"),
                flight = LocalizedText("Tezpur Airport (325 km) or Guwahati International Airport (480 km).", "तेजपुर हवाई अड्डा (325 किमी) या गुवाहाटी हवाई अड्डा (480 किमी)।"),
                bus = LocalizedText("Connected from Guwahati and Tezpur via Bomdila and Sela Pass by APST buses and shared Sumos.", "गुवाहाटी और तेजपुर से बोमडिला व सेला दर्रे होकर नियमित वाहन चलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Nuranang (Jang) Waterfall (38 km)", "नूरानांग जलप्रपात (38 किमी)"),
                LocalizedText("Sela Pass & Glacial Lake (78 km)", "सेला दर्रा व झील (78 किमी)")
            ),
            latitude = 27.5861,
            longitude = 91.8579,
            rating = 4.9,
            wikiTitle = "Tawang_Monastery",
            commonsQuery = "Tawang Monastery Arunachal Pradesh"
        ),
        TouristPlace(
            id = "in_ziro_valley",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_ar",
            name = LocalizedText("Ziro Valley & Apatani Hills", "ज़ीरो घाटी और अपातानी पहाड़ियाँ"),
            region = LocalizedText("Lower Subansiri, Arunachal Pradesh", "निचला सुबनसिरी, अरुणाचल प्रदेश"),
            tagline = LocalizedText(
                "UNESCO-tentative pine-ringed plateau famed for wet paddy-fish cultivation and Ziro Music Festival",
                "चीड़ के जंगलों, धान-मत्स्य कृषि और प्रसिद्ध ज़ीरो संगीत उत्सव वाली रमणीय पर्वतीय घाटी"
            ),
            overview = LocalizedText(
                "Tucked gently at 1,500 meters amidst emerald pine-clad hills of Lower Subansiri, Ziro Valley is a breathtaking patchwork of terraced rice fields dotted with bamboo groves and traditional stilt villages of the Apatani tribe. Completely untouched by heavy industry, its crystal streams nourish one of the world's most ingenious sustainable farming systems—cultivating rice and fish together without chemical fertilizers or modern machinery.",
                "निचले सुबनसिरी की चीड़ से ढकी पहाड़ियों के बीच 1,500 मीटर की ऊँचाई पर बसी 'ज़ीरो घाटी' सीढ़ीदार धान के खेतों, बाँस के कुंजों और अपातानी जनजाति के पारंपरिक गाँवों का शांत स्वर्ग है। यहाँ बिना रासायनिक खाद या मशीनों के धान के साथ मछली पालन की विश्व-प्रसिद्ध सतत कृषि प्रणाली देखने को मिलती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Inhabited for centuries by the Apatani community—whose ecological stewardship earned Ziro placement on UNESCO's World Heritage Tentative List—the valley preserves distinct folk traditions, bamboo crafts, and oral heritage.",
                "सदियों से अपातानी समुदाय द्वारा संरक्षित इस घाटी की अद्भुत पारिस्थितिक कृषि पद्धति के कारण इसे यूनेस्को की संभावित विश्व धरोहर सूची में स्थान प्राप्त हुआ है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Ziro welcomes travelers to serene homestays in Hong and Hari villages, scenic walks in Talley Valley Wildlife Sanctuary nearby, and the celebrated eco-friendly Ziro Festival of Music each September.",
                "आज यात्री होंग और हरी गाँवों के शांत होमस्टे, टैली वैली अभयारण्य की सैर और प्रतिवर्ष सितंबर में आयोजित होने वाले इको-फ्रेंडली 'ज़ीरो म्यूज़िक फेस्टिवल' का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk politely through Hong Village to learn about Apatani bamboo groves and terraced paddy-fish ponds.\n• Arrange an Inner Line Permit (ILP) online before traveling.\n• Visit Meghna Cave Temple and Kile Pakho ridge for valley panoramas.",
                "• अपातानी कृषि और बाँस संस्कृति समझने हेतु होंग गाँव की शांत सैर करें।\n• यात्रा से पूर्व ऑनलाइन इनर लाइन परमिट (ILP) अवश्य बनवा लें।\n• मेघना गुफा मंदिर और किले पाखो व्यूपॉइंट का भी भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("March to October (and September for Ziro Music Festival)", "मार्च से अक्टूबर (तथा सितंबर में ज़ीरो संगीत उत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Naharlagun Railway Station (100 km) connects directly via overnight trains from Guwahati.", "नाहरलागुन रेलवे स्टेशन (100 किमी) गुवाहाटी से सीधा जुड़ा है।"),
                flight = LocalizedText("Donyi Polo Airport, Hollongi / Itanagar (125 km) or Lilabari Airport, Assam (120 km).", "डोनी पोलो हवाई अड्डा, ईटानगर (125 किमी) या लीलाबाड़ी एयरपोर्ट (120 किमी)।"),
                bus = LocalizedText("Daily APST buses and shared cabs climb from Itanagar/Naharlagun to Hapoli (Ziro).", "ईटानगर व नाहरलागुन से ज़ीरो (हापोली) के लिए नियमित बसें व कैब चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Talley Valley Wildlife Sanctuary (32 km)", "टैली वैली वन्यजीव अभयारण्य (32 किमी)"),
                LocalizedText("Hong Heritage Village (7 km)", "होंग धरोहर गाँव (7 किमी)")
            ),
            latitude = 27.5449,
            longitude = 93.8196,
            rating = 4.8,
            wikiTitle = "Ziro,_India",
            commonsQuery = "Ziro Valley Arunachal Pradesh Apatani rice fields"
        ),
        TouristPlace(
            id = "in_namdapha_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_ar",
            name = LocalizedText("Namdapha National Park", "नामदाफा राष्ट्रीय उद्यान"),
            region = LocalizedText("Changlang, Eastern Arunachal Pradesh", "चांगलांग, पूर्वी अरुणाचल प्रदेश"),
            tagline = LocalizedText(
                "Biodiversity hotspot in Eastern Himalayas harboring four big cat species from lowland jungle to snows",
                "पूर्वी हिमालय का जैव-विविधता स्वर्ग जहाँ निचले वर्षावन से हिमाच्छादित शिखरों तक चार बड़ी बिल्ली प्रजातियाँ मिलती हैं"
            ),
            overview = LocalizedText(
                "Spanning nearly 1,985 square kilometers across the remote Patkai Hills and Dapha Bum range along the Noa-Dihing River, Namdapha is India's easternmost and third-largest National Park. Remarkably, its elevation rises from 200 meters of steamy tropical rainforest to over 4,500 meters of snowy peaks—supporting one of Earth's richest concentrations of orchids, hornbills, Hoolock gibbons, and rare wild cats.",
                "पूर्वी अरुणाचल प्रदेश में 1,985 वर्ग किलोमीटर में फैला 'नामदाफा राष्ट्रीय उद्यान' भारत का सबसे पूर्वी और तीसरा सबसे बड़ा राष्ट्रीय उद्यान है। 200 मीटर के उष्णकटिबंधीय वर्षावन से 4,500 मीटर की बर्फीली चोटियों तक फैले इस उद्यान में दुर्लभ ऑर्किड, हॉर्नबिल, हूलॉक गिबन और चार प्रमुख वन्य बिल्ली प्रजातियाँ (बाघ, तेंदुआ, हिम तेंदुआ व क्लाउडेड लेपर्ड) पाई जाती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Declared a Wildlife Sanctuary in 1972 and elevated to a National Park and Tiger Reserve in 1983, Namdapha remains largely untouched wilderness where guided foot safaris follow trails carved beside emerald rivers.",
                "1972 में अभयारण्य और 1983 में राष्ट्रीय उद्यान व टाइगर रिज़र्व घोषित नामदाफा आज भी भारत के सबसे अछूते प्राकृतिक वनों में से एक है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Eco-lodges at Miao and Deban welcome botanists, birdwatchers, and adventurous trekkers guided by local Lisu and Singpho naturalists.",
                "मियाओ और देबन इको-कैंप में स्थानीय लिसु व सिंगफो गाइडों के साथ प्रकृति प्रेमी और पक्षी विज्ञानी पैदल जंगल सफारी का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Secure both your Arunachal ILP and Namdapha Park Entry Permit at Miao before entering Deban.\n• Listen at dawn for the echoing duet calls of India's only ape, the Western Hoolock Gibbon.\n• Carry leech socks, rain gear, and strong binoculars.",
                "• प्रवेश से पूर्व ILP और मियाओ से उद्यान प्रवेश परमिट अवश्य लें।\n• भोर के समय भारत के एकमात्र कपि 'हूलॉक गिबन' की मधुर आवाज़ सुनने का आनंद लें।\n• वर्षावन ट्रेकिंग हेतु लीच मोज़े, रेनकोट और दूरबीन साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Tinsukia / New Tinsukia Junction (140 km) in neighboring Assam.", "असम का तिनसुकिया जंक्शन (140 किमी) निकटतम प्रमुख रेल केंद्र है।"),
                flight = LocalizedText("Dibrugarh Airport (DIB) in Assam is 180 km from Miao gateway.", "डिब्रूगढ़ हवाई अड्डा (DIB) मियाओ प्रवेश द्वार से 180 किमी दूर है।"),
                bus = LocalizedText("Reached from Tinsukia and Dibrugarh via Margherita–Miao road by cabs and buses.", "तिनसुकिया व डिब्रूगढ़ से मार्गेरिटा-मियाओ मार्ग द्वारा सड़क संपर्क।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Deban Riverfront Forest Camp (inside park)", "देबन वन शिविर (उद्यान के भीतर)"),
                LocalizedText("Namsai Golden Pagoda (110 km)", "नामसाई गोल्डन पैगोडा (110 किमी)")
            ),
            latitude = 27.4932,
            longitude = 96.4047,
            rating = 4.8,
            wikiTitle = "Namdapha_National_Park",
            commonsQuery = "Namdapha National Park Arunachal Pradesh forest"
        )
    )
}
