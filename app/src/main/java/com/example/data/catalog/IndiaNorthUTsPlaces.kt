package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaNorthUTsPlaces {
    val places: List<TouristPlace> = listOf(
        // ================= JAMMU & KASHMIR (in_jk) =================
        TouristPlace(
            id = "in_dal_lake_srinagar",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_jk",
            name = LocalizedText("Dal Lake & Mughal Gardens, Srinagar", "डल झील और मुगल उद्यान, श्रीनगर"),
            region = LocalizedText("Srinagar, Jammu & Kashmir", "श्रीनगर, जम्मू और कश्मीर"),
            tagline = LocalizedText(
                "Mirror of Kashmir framed by cedar houseboats, floating flower markets, and Zabarwan peaks",
                "देवदार के हाउसबोट, तैरते बाज़ारों और ज़बरवान पर्वतों से घिरा कश्मीर का रत्न"
            ),
            overview = LocalizedText(
                "Cradled at 1,583 meters in the heart of Srinagar amidst snow-dusted Zabarwan mountains, Dal Lake is the timeless jewel of Kashmir. Across its glassy 18-square-kilometer expanse glide hand-carved wooden shikaras past ornate walnut-wood houseboats, blooming pink lotus patches, and centuries-old floating vegetable gardens.\n\n" +
                    "Along its eastern shore descend the celebrated terraced Mughal gardens of Shalimar Bagh, Nishat Bagh, and Chashme Shahi—alive with chinar trees, cascading stone fountains, and vibrant autumn crimson.",
                "श्रीनगर के हृदय में 1,583 मीटर की ऊँचाई पर बर्फीली ज़बरवान पहाड़ियों से घिरी डल झील कश्मीर का अनुपम रत्न है। इसकी 18 वर्ग किलोमीटर शांत जलराशि पर नक्काशीदार लकड़ी के शिकारे, अखरोट की लकड़ी के भव्य हाउसबोट, खिलते कमल और तैरते उद्यान स्वर्गिक दृश्य रचते हैं।\n\n" +
                    "झील के पूर्वी तट पर शालीमार बाग, निशांत बाग और चश्म-ए-शाही जैसे विश्व-प्रसिद्ध मुगल उद्यान चिनार के वृक्षों और झरते फव्वारों से शोभित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated since ancient Kashmiri chronicles of Kalhana's Rajatarangini, Dal Lake achieved iconic splendor in the 17th century when Emperors Jahangir and Shah Jahan laid out Shalimar and Nishat Bagh along its terraced banks.",
                "कल्हण की राजतरंगिणी से प्रसिद्ध डल झील को 17वीं सदी में सम्राट जहाँगीर और शाहजहाँ ने शालीमार व निशांत बाग बनाकर अनुपम शाही वैभव प्रदान किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Dal Lake sustains a living amphibious community where dawn floating flower-and-vegetable markets, saffron tea (Kahwa) vendors on boats, and warm Kashmiri hospitality enchant travelers year-round.",
                "आज डल झील पर तड़के सुबह लगने वाला तैरता फूल-सब्ज़ी बाज़ार, नाव पर केसर कहवा और आत्मीय कश्मीरी आतिथ्य यात्रियों को अनूठा अनुभव देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take a sunrise shikara ride to the Floating Vegetable Market around 6:00 AM.\n• Stroll through Nishat Bagh and Shalimar Bagh for chinar shade and Zabarwan views.\n• Sip warm Kashmiri Kahwa topped with saffron and almonds.",
                "• सुबह लगभग 6 बजे शिकारे से तैरते सब्ज़ी बाज़ार का अद्भुत दृश्य अवश्य देखें।\n• चिनार के वृक्षों और झील दर्शन हेतु निशांत बाग व शालीमार बाग घूमने जाएँ।\n• केसर व बादाम युक्त पारंपरिक कश्मीरी कहवा का स्वाद लें।"
            ),
            bestTimeToVisit = LocalizedText("April to November (plus snowy winter magic Dec–Feb)", "अप्रैल से नवंबर (तथा दिसंबर-फरवरी में हिमपात का सौंदर्य)"),
            howToReach = HowToReach(
                train = LocalizedText("Srinagar Railway Station (14 km) connects across Kashmir Valley; Jammu Tawi / Katra link to national rail.", "श्रीनगर रेलवे स्टेशन (14 किमी) घाटी को जोड़ता है; जम्मू तवी व कटरा से राष्ट्रीय रेल संपर्क।"),
                flight = LocalizedText("Sheikh ul-Alam International Airport, Srinagar (18 km).", "शेख उल-आलम अंतरराष्ट्रीय हवाई अड्डा, श्रीनगर (18 किमी)।"),
                bus = LocalizedText("Connected via NH-44 from Jammu and Banihal by JKSRTC buses and cabs.", "जम्मू और बनिहाल से NH-44 द्वारा नियमित बसें और टैक्सी उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Shankaracharya Hill Temple (5 km)", "शंकराचार्य पर्वत मंदिर (5 किमी)"),
                LocalizedText("Hazratbal Shrine (6 km)", "हज़रतबल दरगाह (6 किमी)")
            ),
            latitude = 34.1106,
            longitude = 74.8683,
            rating = 4.9,
            wikiTitle = "Dal_Lake",
            commonsQuery = "Dal Lake Srinagar shikara houseboats"
        ),
        TouristPlace(
            id = "in_vaishno_devi",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_jk",
            name = LocalizedText("Shri Mata Vaishno Devi Shrine", "श्री माता वैष्णो देवी तीर्थ"),
            region = LocalizedText("Katra, Reasi, Jammu & Kashmir", "कटरा, रियासी, जम्मू और कश्मीर"),
            tagline = LocalizedText(
                "Revered mountain cave shrine nestled at 5,200 ft inside the sacred Trikuta peaks",
                "पवित्र त्रिकुटा पर्वत में 5,200 फीट की ऊँचाई पर स्थित परम पावन गुफा तीर्थ"
            ),
            overview = LocalizedText(
                "Tucked high within a gleaming limestone cave inside the three-peaked Trikuta mountain overlooking Katra, Shri Mata Vaishno Devi is one of India's most beloved pilgrimage sanctuaries. Millions of devotees ascend the scenic 12-kilometer stone pathway—echoing with joyful chants of 'Jai Mata Di'—to offer prayers before the three natural rock manifestations (Pindies) of Mata Maha Kali, Maha Lakshmi, and Maha Saraswati.\n\n" +
                    "Along the winding trail through Banganga, Ardhkuwari, and Sanjichhat unfold sweeping vistas of misty Shivalik valleys and starlit mountain ridges.",
                "कटरा के ऊपर पावन त्रिकुटा पर्वत में 5,200 फीट की ऊँचाई पर स्थित श्री माता वैष्णो देवी तीर्थ भारत के सर्वाधिक श्रद्धेय आध्यात्मिक केंद्रों में से एक है। लाखों भक्त 'जय माता दी' के जयकारों के साथ 12 किलोमीटर के सुंदर पर्वतीय मार्ग से चढ़ाई कर पवित्र गुफा में महाकाली, महालक्ष्मी और महासरस्वती की पावन पिंडियों के दर्शन करते हैं।\n\n" +
                    "बाणगंगा, अर्धकुंवारी और सांझीछत से होते हुए पूरे मार्ग पर पर्वतीय घाटियों और मेघों का दिव्य दृश्य दिखाई देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Rooted in deep Shakta tradition and legend recounting Mata Vaishnavi's meditation inside Ardhkuwari cave and triumph over Bhairon Nath, the shrine gained universal pilgrim access in 1986 with the formation of the Shri Mata Vaishno Devi Shrine Board.",
                "पावन शाक्त परंपरा और अर्धकुंवारी गुफा में माता वैष्णवी की तपस्या से जुड़ा यह तीर्थ 1986 में श्री माता वैष्णो देवी श्राइन बोर्ड के गठन के बाद विश्व भर के यात्रियों के लिए अत्यंत सुगम एवं सुव्यवस्थित बना।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Well-maintained covered tracks, battery cars, Bhawan ropeway up to Bhairon Temple, and clean pilgrim facilities make this mountain yatra welcoming for pilgrims of every age year-round.",
                "सुव्यवस्थित मार्ग, बैटरी कार, भैरव मंदिर तक रोपवे और स्वच्छ यात्री सुविधाओं ने इस पर्वतीय यात्रा को हर आयु वर्ग के श्रद्धालुओं के लिए सुगम बना दिया है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Obtain your complimentary Yatra Registration Slip / RFID card at Katra before starting the trek.\n• Continue via the ropeway from Bhawan to Bhairon Temple to complete the traditional pilgrimage.\n• Carry light woolens year-round as mountain evenings turn brisk.",
                "• चढ़ाई प्रारंभ करने से पहले कटरा में अपना निःशुल्क यात्रा पंजीकरण / RFID कार्ड अवश्य प्राप्त करें।\n• पारंपरिक यात्रा पूर्ण करने हेतु भवन से भैरव मंदिर के लिए रोपवे का उपयोग करें।\n• पर्वतीय मौसम के कारण हल्के ऊनी वस्त्र साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("March to October (and Navratri seasons)", "मार्च से अक्टूबर (तथा नवरात्रि पर्व)"),
            howToReach = HowToReach(
                train = LocalizedText("Shri Mata Vaishno Devi Katra (SVDK) Railway Station sits right at the base town.", "श्री माता वैष्णो देवी कटरा (SVDK) रेलवे स्टेशन सीधे आधार नगर में स्थित है।"),
                flight = LocalizedText("Jammu Airport (IXJ) is 50 km away via modern express road.", "जम्मू हवाई अड्डा (IXJ) 50 किमी दूर है।"),
                bus = LocalizedText("Frequent buses connect Jammu, Delhi, and Chandigarh directly to Katra Bus Stand.", "जम्मू, दिल्ली और चंडीगढ़ से कटरा के लिए सीधी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bhairon Temple Ropeway Summit (2 km from Bhawan)", "भैरव मंदिर रोपवे (भवन से 2 किमी)"),
                LocalizedText("Patnitop Pine Ridge (85 km)", "पत्नीटॉप हिल स्टेशन (85 किमी)")
            ),
            latitude = 33.0308,
            longitude = 74.9490,
            rating = 4.9,
            wikiTitle = "Vaishno_Devi",
            commonsQuery = "Vaishno Devi Katra Trikuta Jammu Kashmir"
        ),
        TouristPlace(
            id = "in_gulmarg_kashmir",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_jk",
            name = LocalizedText("Gulmarg Gondola & Alpine Meadows", "गुलमर्ग गोंडोला और अल्पाइन घास के मैदान"),
            region = LocalizedText("Baramulla, Jammu & Kashmir", "बारामूला, जम्मू और कश्मीर"),
            tagline = LocalizedText(
                "Wildflower alpine bowl home to one of the world's highest cable cars soaring to 3,980 m",
                "3,980 मीटर ऊँचाई तक जाने वाले विश्व के सर्वोच्च केबल कार और अल्पाइन मैदानों का स्वर्ग"
            ),
            overview = LocalizedText(
                "Spread across a cup-shaped alpine meadow at 2,650 meters amidst towering silver fir forests, Gulmarg—the 'Meadow of Flowers'—blossoms with buttercups and wild daisies in summer and transforms into Asia's premier powdery ski bowl every winter.\n\n" +
                    "Its celebrated two-stage Gulmarg Gondola carries visitors swiftly through the clouds up to Apharwat Peak at nearly 4,000 meters, opening staggering close-up panoramas across the Pir Panjal glaciers.",
                "देवदार और सनोबर के वनों के बीच 2,650 मीटर की ऊँचाई पर कटोरेनुमा अल्पाइन घाटी में बसा 'गुलमर्ग' (फूलों की घाटी) गर्मियों में रंग-बिरंगे जंगली फूलों और सर्दियों में एशिया के सर्वश्रेष्ठ स्कीइंग स्वर्ग में बदल जाता है।\n\n" +
                    "यहाँ का प्रसिद्ध दो-चरणीय 'गुलमर्ग गोंडोला' केबल कार यात्रियों को बादलों को चीरते हुए लगभग 4,000 मीटर ऊँचे अफरवत शिखर तक ले जाता है, जहाँ से पीर पंजाल हिमशिखरों का अद्भुत नजारा दिखता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Named 'Gaurimarg' in antiquity after Goddess Parvati and renamed 'Gulmarg' in the 16th century by Sultan Yusuf Shah Chak, the valley later welcomed the world's highest 18-hole golf course and India's premier ski heritage.",
                "प्राचीन काल में देवी पार्वती के नाम पर 'गौरीमर्ग' कहलाने वाली इस घाटी को 16वीं सदी में सुल्तान यूसुफ शाह चक ने 'गुलमर्ग' नाम दिया। बाद में यहाँ विश्व का सर्वोच्च गोल्फ कोर्स और भारतीय स्कीइंग परंपरा विकसित हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Gulmarg draws powder skiers for winter sports, summer trekkers bound for Alpather Frozen Lake, and families marveling at snow walls even in late spring.",
                "आज गुलमर्ग शीतकालीन स्कीइंग, गर्मियों में अल्पाथर झील की ट्रेकिंग और हर मौसम में हिमालयी रोमांच के लिए विश्व प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book Gulmarg Gondola Phase I & II passes ahead during peak travel months.\n• Carry warm windproof jackets and sunglasses even in summer at Apharwat summit.\n• Visit historic St. Mary's Church and Maharani Temple right on the green meadow.",
                "• पर्यटन सीजन में गुलमर्ग गोंडोला (फेज़ 1 व 2) के टिकट पहले से सुनिश्चित कर लें।\n• गर्मियों में भी अफरवत शिखर के लिए गर्म जैकेट और धूप का चश्मा साथ रखें।\n• हरे मैदान में स्थित ऐतिहासिक महारानी मंदिर और सेंट मेरी चर्च भी देखें।"
            ),
            bestTimeToVisit = LocalizedText("December to March (snow) and May to September (meadows)", "दिसंबर से मार्च (बर्फबारी) और मई से सितंबर (हरियाली)"),
            howToReach = HowToReach(
                train = LocalizedText("Srinagar Railway Station (58 km) or Jammu Tawi / Katra railheads.", "श्रीनगर रेलवे स्टेशन (58 किमी) या जम्मू तवी/कटरा।"),
                flight = LocalizedText("Srinagar International Airport (56 km, ~1.5 hours via Tangmarg).", "श्रीनगर अंतरराष्ट्रीय हवाई अड्डा (56 किमी, टंगमर्ग होकर लगभग 1.5 घंटे)।"),
                bus = LocalizedText("Regular shared cabs and buses operate from Srinagar to Tangmarg, then 13 km uphill to Gulmarg.", "श्रीनगर से टंगमर्ग होकर गुलमर्ग तक नियमित टैक्सी व बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Alpather Frozen Lake (13 km via Gondola)", "अल्पाथर जमी हुई झील (13 किमी)"),
                LocalizedText("Drung Cascading Waterfall (16 km)", "द्रंग जलप्रपात (16 किमी)")
            ),
            latitude = 34.0484,
            longitude = 74.3805,
            rating = 4.9,
            wikiTitle = "Gulmarg",
            commonsQuery = "Gulmarg Gondola snow meadow Kashmir"
        ),
        TouristPlace(
            id = "in_martand_sun_temple",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_jk",
            name = LocalizedText("Martand Sun Temple", "मार्तंड सूर्य मंदिर"),
            region = LocalizedText("Anantnag, Jammu & Kashmir", "अनंतनाग, जम्मू और कश्मीर"),
            tagline = LocalizedText(
                "Colossal 8th-century Karkota sandstone temple ruins commanding views over Kashmir Valley",
                "कश्मीर घाटी के विहंगम दृश्य पर खड़ा 8वीं शताब्दी का विशाल कार्कोटा पाषाण सूर्य मंदिर"
            ),
            overview = LocalizedText(
                "Perched atop a sunlit plateau near Mattan overlooking the sweeping Anantnag plains and Lidder river valley, the Martand Sun Temple is one of South Asia's grandest monuments of ancient Hindu architecture. Built of gigantic interlocking limestone blocks framed by 84 graceful fluted colonnades, its soaring trefoil arches echo Gandharan, Gupta, and Classical Greek influences.\n\n" +
                    "Standing in hushed grandeur against snowy peaks, Martand captures the golden architectural peak of medieval Kashmir.",
                "मट्टन के पास अनंतनाग मैदान और लिद्दर घाटी की ओर निहारते ऊँचे पठार पर स्थित 'मार्तंड सूर्य मंदिर' प्राचीन कश्मीरी हिंदू वास्तुकला का सबसे भव्य स्मारक है। विशाल चूना-पत्थर शिलाओं और 84 कलात्मक स्तंभों से घिरा इसका प्रांगण गांधार, गुप्त और शास्त्रीय शिल्पकला का अद्भुत संगम प्रस्तुत करता है।\n\n" +
                    "बर्फीली चोटियों की पृष्ठभूमि में खड़े इसके विशाल मेहराब मध्यकालीन कश्मीर के स्वर्ण युग की गाथा कहते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Built in the 8th century CE by the legendary Karkota dynasty emperor Lalitaditya Muktapida (c. 724–760 CE) and dedicated to Surya (Martand), the temple stood as one of the largest stone complexes of its era before later medieval damage.",
                "8वीं शताब्दी ईस्वी में कार्कोटा राजवंश के प्रतापी सम्राट ललितादित्य मुक्तापीड (724–760 ईस्वी) द्वारा भगवान सूर्य (मार्तंड) को समर्पित इस भव्य मंदिर का निर्माण कराया गया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Protected by the Archaeological Survey of India, Martand draws history scholars, heritage photographers, and travelers en route to Pahalgam for serene walks among its monumental colonnades.",
                "भारतीय पुरातत्व सर्वेक्षण द्वारा संरक्षित मार्तंड मंदिर आज पहलगाम जाने वाले यात्रियों और इतिहास प्रेमियों का प्रमुख शांत धरोहर स्थल है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit during golden hour before sunset when warm sunlight ignites the pale limestone arches.\n• Stop at nearby Mattan sacred spring shrine along the way to Pahalgam.",
                "• सूर्यास्त से पहले सुनहरी रोशनी में जाएँ जब मंदिर के प्राचीन मेहराब चमक उठते हैं।\n• पहलगाम मार्ग पर स्थित पास के मट्टन पावन कुंड तीर्थ का भी दर्शन करें।"
            ),
            bestTimeToVisit = LocalizedText("April to November", "अप्रैल से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Anantnag Railway Station (11 km) on the Srinagar–Banihal line.", "अनंतनाग रेलवे स्टेशन (11 किमी)।"),
                flight = LocalizedText("Srinagar International Airport (64 km).", "श्रीनगर अंतरराष्ट्रीय हवाई अड्डा (64 किमी)।"),
                bus = LocalizedText("Located 9 km east of Anantnag along the scenic road toward Pahalgam.", "अनंतनाग से पहलगाम जाने वाले सुंदर मार्ग पर मात्र 9 किमी पूर्व में स्थित।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pahalgam & Betaab Valley (35 km)", "पहलगाम और बेताब घाटी (35 किमी)"),
                LocalizedText("Awantipora Ancient Temples (32 km)", "अवंतीपोरा प्राचीन मंदिर (32 किमी)")
            ),
            latitude = 33.7456,
            longitude = 75.2206,
            rating = 4.7,
            wikiTitle = "Martand_Sun_Temple",
            commonsQuery = "Martand Sun Temple Anantnag Kashmir"
        ),

        // ================= LADAKH (in_la) =================
        TouristPlace(
            id = "in_pangong_tso",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_la",
            name = LocalizedText("Pangong Tso Lake", "पैंगोंग त्सो झील"),
            region = LocalizedText("Changthang, Ladakh", "चांगथांग, लद्दाख"),
            tagline = LocalizedText(
                "Hypnotic 4,225 m Himalayan endorheic lake famed for shifting sapphire, turquoise, and emerald hues",
                "4,225 मीटर की ऊँचाई पर नीले, फिरोज़ी और पन्ना रंग बदलने वाली अद्भुत हिमालयी झील"
            ),
            overview = LocalizedText(
                "Stretching 134 kilometers across the stark, windswept Changthang plateau at an astonishing 4,225 meters, Pangong Tso is one of Earth's highest brackish lakes. Ringed by rugged rust-and-ochre Trans-Himalayan mountains completely devoid of trees, the lake astonishes every visitor as shifting sunlight transforms its crystalline surface through dozens of shades—from deep cobalt to dazzling turquoise and pale jade.\n\n" +
                    "Reaching it via the breathtaking 5,360-meter Chang La pass makes the first glimpse of that impossible blue ribbon on the horizon feel unforgettable.",
                "4,225 मीटर की ऊँचाई पर चांगथांग पठार में 134 किलोमीटर लंबी फैली पैंगोंग त्सो पृथ्वी की सर्वोच्च खारी झीलों में से एक है। पेड़ों से रहित भूरे-सुनहरे ट्रांस-हिमालयी पहाड़ों से घिरी इस झील का पानी सूर्य की रोशनी के साथ नीले, फिरोज़ी और पन्ना के अद्भुत रंगों में बदलता रहता है।\n\n" +
                    "5,360 मीटर ऊँचे चांग ला दर्रे को पार करके जब क्षितिज पर इस झील की पहली नीली झलक दिखती है, तो वह दृश्य जीवन भर के लिए अंकित हो जाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Geologically a remnant of the ancient Tethys Sea uplifted during the Himalayan collision, Pangong ('High Grassland Lake' in Tibetan/Ladakhi) has served for centuries as summer pasture and breeding habitat for rare black-necked cranes and bar-headed geese along the Changpa nomad routes.",
                "भूवैज्ञानिक रूप से प्राचीन टेथिस सागर का अवशेष मानी जाने वाली पैंगोंग झील सदियों से चांगपा खानाबदोशों और दुर्लभ काली गर्दन वाले सारसों का प्राकृतिक आवास रही है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today eco-friendly seasonal camps along Spangmik and Man villages offer travelers crisp Himalayan stargazing under pristine dark skies, while strict conservation rules protect the fragile wetland shore.",
                "आज स्पंगमिक और मान गाँवों के पास पर्यावरण-अनुकूल शिविर यात्रियों को निर्मल आकाशगंगा व तारों भरी रातों का अद्भुत अनुभव कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Acclimatize in Leh for at least two full days before ascending Chang La pass to Pangong.\n• Watch the water color transform from sunrise silver to noon turquoise and sunset indigo.\n• Carry heavy windproof layers, lip balm, sunscreen, and stay well hydrated.",
                "• चांग ला दर्रा पार करने से पहले लेह में कम से कम दो दिन जलवायु अनुकूलन अवश्य करें।\n• सूर्योदय से सूर्यास्त तक झील के बदलते नीले-फिरोज़ी रंगों का आनंद लें।\n• तेज ठंडी हवाओं से बचाव हेतु गर्म कपड़े, सनस्क्रीन और पर्याप्त पानी साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("May to September (clear high passes and vivid blue waters)", "मई से सितंबर (खुले दर्रे और चमकीला नीला जल)"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest broad-gauge railhead is Jammu Tawi or Chandigarh (~700+ km via Manali/Srinagar highways).", "निकटतम प्रमुख रेलवे स्टेशन जम्मू तवी या चंडीगढ़ हैं।"),
                flight = LocalizedText("Kushok Bakula Rimpochee Airport, Leh (IXL) is 160 km away (~5 hours via Chang La).", "कुशोक बकुला रिम्पोछे हवाई अड्डा, लेह (IXL) 160 किमी दूर है।"),
                bus = LocalizedText("Accessible from Leh via private taxis, shared SUVs, or J&K/Ladakh road buses via Karu and Chang La.", "लेह से कारू और चांग ला दर्रे होकर टैक्सी या स्थानीय बसों से सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chang La Mountain Pass (68 km)", "चांग ला दर्रा (68 किमी)"),
                LocalizedText("Hemis & Thiksey Monasteries (en route to Leh)", "हेमिस और थिकसे मठ (लेह मार्ग पर)")
            ),
            latitude = 33.7595,
            longitude = 78.6674,
            rating = 4.9,
            wikiTitle = "Pangong_Tso",
            commonsQuery = "Pangong Tso lake Ladakh blue"
        ),
        TouristPlace(
            id = "in_thiksey_monastery",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_la",
            name = LocalizedText("Thiksey Monastery", "थिकसे मठ"),
            region = LocalizedText("Thiksey, Leh, Ladakh", "थिकसे, लेह, लद्दाख"),
            tagline = LocalizedText(
                "Twelve-story hilltop Tibetan Buddhist gompa resembling Lhasa's Potala Palace above the Indus Valley",
                "सिंधु घाटी के ऊपर ल्हासा के पोताला पैलेस जैसा दिखने वाला बारह मंजिला भव्य बौद्ध मठ"
            ),
            overview = LocalizedText(
                "Cascading dramatically in twelve whitewashed and ochre tiers down a rocky hilltop overlooking the emerald Indus floodplain, Thiksey Monastery is Ladakh's most photogenic monastic complex. Often compared to the Potala Palace in Lhasa, its courtyards echo with morning conch shells and deep monastic horns.\n\n" +
                    "Inside the Maitreya Temple sits a luminous 15-meter gold-and-clay statue of Maitreya (the Future Buddha) spanning two stories in tranquil perfection, alongside priceless thankas, ancient manuscripts, and gilded stupas.",
                "सिंधु नदी की हरी घाटी के ऊपर एक चट्टानी पहाड़ी पर बारह श्वेत और गेरुए स्तरों में बना 'थिकसे मठ' लद्दाख का सबसे भव्य और आकर्षक बौद्ध मठ है। तिब्बत के पोताला पैलेस से समानता रखने वाले इस मठ में भोर के समय शंख और लामा-तुरही की गम्भीर ध्वनि गूँजती है।\n\n" +
                    "मठ के मैत्रेय मंदिर कक्ष में दो मंजिल ऊँची, 15 मीटर विशाल स्वर्ण-मढ़ित मैत्रेय बुद्ध (भावी बुद्ध) प्रतिमा अत्यंत शांत और दिव्य आभा बिखेरती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in the mid-15th century by Palden Zangpo, a disciple of Je Tsongkhapa's lineage of the Gelug (Yellow Hat) school of Tibetan Buddhism, Thiksey grew into one of central Ladakh's premier centers of monastic scholarship.",
                "15वीं शताब्दी के मध्य में गेलुग परंपरा के संत पाल्देन जांगपो द्वारा स्थापित थिकसे मठ सदियों से मध्य लद्दाख में बौद्ध शिक्षा और साधना का प्रमुख केंद्र रहा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Visitors today attend peaceful dawn morning prayers (Chanting Assembly) with resident monks on rooftop courtyards before gazing across snow-capped Stok Kangri peaks bathed in sunrise pink.",
                "आज यात्री सूर्योदय के समय मठ की छतों से भिक्षुओं की प्रातःकालीन प्रार्थना सुनते हैं और गुलाबी धूप में नहाए स्तोक कांगड़ी शिखरों का दर्शन करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive at 6:30 AM to witness the moving morning prayer assembly and rooftop horn calls.\n• Spend quiet moments inside the two-story Maitreya Buddha hall.\n• Respect prayer etiquette—walk clockwise around stupas and ask before photographing inside prayer rooms.",
                "• सुबह 6:30 बजे भिक्षुओं की प्रातःकालीन प्रार्थना और मठ की छत से तुरही वादन देखने पहुँचें।\n• दो मंजिला मैत्रेय बुद्ध कक्ष में शांत ध्यान अवश्य लगाएँ।\n• स्तूपों की परिक्रमा घड़ी की दिशा में करें और पूजा कक्ष में मर्यादा बनाए रखें।"
            ),
            bestTimeToVisit = LocalizedText("May to October (pleasant days and annual Gustor festival)", "मई से अक्टूबर (सुहावना मौसम और गुस्तोर उत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest railheads are Jammu Tawi or Chandigarh; road links via Manali or Srinagar.", "निकटतम प्रमुख रेलवे स्टेशन जम्मू या चंडीगढ़ हैं।"),
                flight = LocalizedText("Kushok Bakula Rimpochee Airport, Leh (22 km).", "कुशोक बकुला रिम्पोछे हवाई अड्डा, लेह (22 किमी)।"),
                bus = LocalizedText("Just 19 km east of Leh town on the Leh–Manali highway via frequent local buses and cabs.", "लेह शहर से मात्र 19 किमी पूर्व में लेह-मनाली राजमार्ग पर स्थित।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Shey Palace & Monastery (4 km)", "शे पैलेस और मठ (4 किमी)"),
                LocalizedText("Hemis Monastery (25 km)", "हेमिस मठ (25 किमी)")
            ),
            latitude = 34.0566,
            longitude = 77.6673,
            rating = 4.9,
            wikiTitle = "Thikse_Monastery",
            commonsQuery = "Thiksey Monastery Ladakh Maitreya"
        ),
        TouristPlace(
            id = "in_nubra_valley_ladakh",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_la",
            name = LocalizedText("Nubra Valley & Diskit Sand Dunes", "नुब्रा घाटी और डिस्किट रेत के टीले"),
            region = LocalizedText("Diskit & Hunder, Ladakh", "डिस्किट और हुंडर, लद्दाख"),
            tagline = LocalizedText(
                "High-altitude desert of Bactrian double-humped camels and silver dunes beneath Karakoram giants",
                "कराकोरम शिखरों के नीचे दो कूबड़ वाले ऊँटों और चाँदी जैसे रेतीले टीलों वाली उच्च हिमालयी घाटी"
            ),
            overview = LocalizedText(
                "Reached by crossing the legendary high mountain pass of Khardung La, Nubra Valley unfolds where the Shyok and Siachen rivers carve a startling green-and-silver oasis between the Ladakh and Karakoram ranges. At Hunder, surreal undulating white sand dunes shimmer beside snow-capped peaks—inhabited by rare double-humped Bactrian camels descended from ancient Silk Route caravans.\n\n" +
                    "Towering above Diskit stands a radiant 32-meter outdoor statue of Maitreya Buddha gazing peacefully across the broad Shyok Valley.",
                "प्रसिद्ध खारदुंग ला दर्रे को पार करके पहुँचने वाली नुब्रा घाटी श्योक और सियाचिन नदियों के संगम पर बसा अद्भुत रेगिस्तानी नखलिस्तान है। यहाँ के हुंडर में बर्फीली चोटियों के बीच चमकते सफेद रेत के टीले और प्राचीन सिल्क रूट की धरोहर दो कूबड़ वाले बैक्ट्रियन ऊँट यात्रियों को विस्मित कर देते हैं।\n\n" +
                    "पास के डिस्किट में 32 मीटर ऊँची भव्य मैत्रेय बुद्ध प्रतिमा पूरी श्योक घाटी को शांति का संदेश देती दिखाई देती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Known historically as Ldumra ('Valley of Flowers'), Nubra served for centuries as a vital caravan corridor linking Leh across the Karakoram Pass to Yarkand and Central Asia's Silk Road.",
                "ऐतिहासिक रूप से 'ल्दुमरा' (फूलों की घाटी) कहलाने वाली नुब्रा घाटी सदियों तक लेह को कराकोरम दर्रे से मध्य एशिया के सिल्क रूट से जोड़ने वाला प्रमुख व्यापार मार्ग रही है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today orchards of apricots and sea-buckthorn berries flourish beside cozy Ladakhi homestays in Diskit, Hunder, and historic Balti village Turtuk further down the Shyok gorge.",
                "आज डिस्किट, हुंडर और सुंदर तुर्तुक गाँव में खुबानी व सी-बकथॉर्न के बागान तथा आत्मीय लद्दाखी होमस्टे यात्रियों की मेजबानी करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Hunder Sand Dunes near sunset when golden light carves dramatic shadows across the desert ridges.\n• Ascend to Diskit Monastery and its towering Maitreya statue for sweeping valley views.\n• Spend an extra day exploring cultural Balti heritage in Turtuk.",
                "• सूर्यास्त के समय हुंडर के रेतीले टीलों पर जाएँ जब सुनहरी धूप अद्भुत परछाइयाँ बनाती है।\n• घाटी के विहंगम दृश्य हेतु डिस्किट मठ और विशाल मैत्रेय बुद्ध प्रतिमा पर अवश्य जाएँ।\n• समय हो तो आगे स्थित सुंदर तुर्तुक गाँव की सैर भी करें।"
            ),
            bestTimeToVisit = LocalizedText("May to September", "मई से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest broad-gauge railheads are Jammu Tawi or Chandigarh via Leh highways.", "निकटतम प्रमुख रेलवे स्टेशन जम्मू या चंडीगढ़ हैं।"),
                flight = LocalizedText("Kushok Bakula Rimpochee Airport, Leh (120 km via Khardung La).", "लेह हवाई अड्डा (खारदुंग ला दर्रे होकर 120 किमी)।"),
                bus = LocalizedText("Connected from Leh by daily taxis, shared cabs, and state buses over Khardung La.", "लेह से खारदुंग ला दर्रे से होते हुए टैक्सी व बस सेवा उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Khardung La Pass (80 km)", "खारदुंग ला दर्रा (80 किमी)"),
                LocalizedText("Turtuk Heritage Village (82 km)", "तुर्तुक धरोहर गाँव (82 किमी)")
            ),
            latitude = 34.5440,
            longitude = 77.5600,
            rating = 4.9,
            wikiTitle = "Nubra_Valley",
            commonsQuery = "Nubra Valley Hunder dunes Diskit Ladakh"
        ),
        TouristPlace(
            id = "in_hemis_national_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_la",
            name = LocalizedText("Hemis National Park", "हेमिस राष्ट्रीय उद्यान"),
            region = LocalizedText("Leh District, Ladakh", "लेह जिला, लद्दाख"),
            tagline = LocalizedText(
                "India's largest high-altitude national park and the global capital of wild snow leopards",
                "भारत का सबसे बड़ा उच्च-हिमालयी राष्ट्रीय उद्यान और हिम तेंदुओं (स्नो लेपर्ड) की विश्व राजधानी"
            ),
            overview = LocalizedText(
                "Spanning a colossal 4,400 square kilometers of dramatic alpine gorges, high mountain passes, and sparse juniper valleys south of the Indus River, Hemis National Park is the largest national park in India and a globally celebrated sanctuary for the elusive snow leopard.\n\n" +
                    "Along rugged valleys like Rumbak and Markha roam herds of Himalayan bharal (blue sheep), Ladakh urial, Tibetan wolves, golden eagles, and red foxes amidst stark, timeless mountain silence.",
                "सिंधु नदी के दक्षिण में 4,400 वर्ग किलोमीटर के विशाल उच्च-पर्वतीय क्षेत्र में फैला 'हेमिस राष्ट्रीय उद्यान' भारत का सबसे बड़ा राष्ट्रीय उद्यान और दुर्लभ हिम तेंदुए (स्नो लेपर्ड) का विश्व-प्रसिद्ध सुरक्षित आवास है।\n\n" +
                    "रुम्बक और मरखा जैसी दुर्गम घाटियों में हिमालयी नीली भेड़ (भरल), लद्दाखी यूरियल, तिब्बती भेड़िये और सुनहरे बाज स्वच्छंद विचरण करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Established in 1981 around the catchment of Rumbak and Markha streams and named after the centuries-old Hemis Monastery nearby, the park pioneered community-led snow leopard conservation with local Ladakhi villagers.",
                "1981 में स्थापित और निकटवर्ती प्राचीन हेमिस मठ के नाम पर नामित इस उद्यान ने स्थानीय लद्दाखी ग्रामीणों के सहयोग से हिम तेंदुआ संरक्षण का विश्व-प्रसिद्ध मॉडल विकसित किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Hemis is world-renowned for ethical winter snow leopard tracking hosted in Rumbak homestays and exhilarating summer treks along the classic Markha Valley trail.",
                "आज हेमिस सर्दियों में रुम्बक गाँव से नैतिक हिम तेंदुआ ट्रैकिंग और गर्मियों में प्रसिद्ध मरखा घाटी ट्रेक के लिए विश्व भर के प्रकृति प्रेमियों को आकर्षित करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hire trained local spotter-guides from Rumbak or Leh for responsible wildlife observation.\n• Trek the dramatic Markha Valley trail during summer months through stone villages and passes.\n• Carry high-zoom binoculars and sub-zero layered gear if visiting for winter wildlife tracking.",
                "• जिम्मेदार वन्यजीव दर्शन के लिए रुम्बक या लेह से प्रशिक्षित स्थानीय गाइड की सेवा लें।\n• गर्मियों में पारंपरिक गाँवों से गुजरते हुए प्रसिद्ध मरखा वैली ट्रेक का अनुभव करें।\n• सर्दियों की ट्रैकिंग के लिए उच्च क्षमता की दूरबीन और अत्यधिक गर्म वस्त्र साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("June to September (trekking) & Jan to March (snow leopard tracking)", "जून से सितंबर (ट्रेकिंग) व जनवरी से मार्च (हिम तेंदुआ दर्शन)"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest railheads are Jammu Tawi or Chandigarh; road access via Leh highways.", "निकटतम रेलवे स्टेशन जम्मू या चंडीगढ़ हैं।"),
                flight = LocalizedText("Kushok Bakula Rimpochee Airport, Leh (25 km to trailhead).", "लेह हवाई अड्डा (ट्रेक प्रारंभ स्थल से 25 किमी)।"),
                bus = LocalizedText("Reached from Leh via Spituk–Zingchen road by 4x4 taxis or trekking trails.", "लेह से स्पितुक-ज़िंगचेन मार्ग द्वारा जीप या पैदल मार्ग से पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Hemis Monastery (40 km)", "हेमिस मठ (40 किमी)"),
                LocalizedText("Indus–Zanskar Confluence, Nimmu (25 km)", "सिंधु-ज़ांस्कर संगम, निम्मू (25 किमी)")
            ),
            latitude = 33.9114,
            longitude = 77.3917,
            rating = 4.9,
            wikiTitle = "Hemis_National_Park",
            commonsQuery = "Hemis National Park Ladakh snow leopard"
        ),

        // ================= HIMACHAL EXTRAS (in_hp) =================
        TouristPlace(
            id = "in_dharamshala_mcleodganj",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_hp",
            name = LocalizedText("Dharamshala & McLeod Ganj", "धर्मशाला और मैक्लोडगंज"),
            region = LocalizedText("Kangra, Himachal Pradesh", "कांगड़ा, हिमाचल प्रदेश"),
            tagline = LocalizedText(
                "Pine-scented Dhauladhar hillside sanctuary, Tibetan monasteries, and lush Kangra tea estates",
                "धौलाधार पर्वतों की गोद में बसा तिब्बती मठों, देवदार वनों और कांगड़ा चाय बागानों का सुरम्य स्थल"
            ),
            overview = LocalizedText(
                "Set dramatically on forested ridges beneath the towering snow-clad wall of the Dhauladhar range, Dharamshala and upper McLeod Ganj blend serene Himalayan beauty with vibrant Indo-Tibetan spiritual culture. Crimson-robed monks spin brass prayer wheels around Tsuglagkhang Complex—the residence of His Holiness the Dalai Lama—while cascading Bhagsu Falls, cedar paths to St. John in the Wilderness, and rolling Kangra tea gardens soothe every traveler.",
                "धौलाधार पर्वत श्रृंखला की ऊँची बर्फीली दीवार के नीचे देवदार वनों में बसे धर्मशाला और मैक्लोडगंज हिमालयी सौंदर्य व तिब्बती आध्यात्मिक संस्कृति का अनूठा संगम प्रस्तुत करते हैं। दलाई लामा जी के निवास चुगलगखांग मठ में प्रार्थना चक्र घुमाते भिक्षु, भागसू जलप्रपात और कांगड़ा के हरे चाय बागान हर यात्री का मन मोह लेते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Developed as a tranquil British hill cantonment in the 1850s in Kangra Valley, McLeod Ganj transformed globally in 1960 when the 14th Dalai Lama established the Tibetan spiritual and cultural headquarters here.",
                "1850 के दशक में कांगड़ा घाटी में पहाड़ी बस्ती के रूप में विकसित मैक्लोडगंज को 1960 में विश्व प्रसिद्ध पहचान मिली जब 14वें दलाई लामा जी ने यहाँ तिब्बती सांस्कृतिक व आध्यात्मिक केंद्र की स्थापना की।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today 'Little Lhasa' welcomes spiritual seekers, Triund ridge trekkers, and cricket fans visiting the breathtaking high-altitude HPCA Stadium overlooking snowy mountain peaks.",
                "आज 'लिटिल ल्हासा' कहलाने वाला यह नगर ध्यान साधकों, त्रियुंड ट्रेक करने वालों और बर्फीले पहाड़ों के सामने स्थित सुंदर HPCA क्रिकेट स्टेडियम देखने आने वाले यात्रियों का प्रिय केंद्र है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk the peaceful Kora prayer path around Tsuglagkhang Temple and visit Norbulingka Institute.\n• Hike up to Triund ridge for sunset views over Kangra Valley.\n• Savor hot Tibetan thukpa, steamed momos, and fresh Kangra green tea.",
                "• चुगलगखांग मंदिर के शांत कोरा पथ की परिक्रमा करें और नॉर्बुलिंग्का संस्थान भी देखें।\n• कांगड़ा घाटी के विहंगम दृश्य के लिए त्रियुंड ट्रेक का आनंद लें।\n• गरमागरम तिब्बती थुकपा, मोमोज़ और प्रसिद्ध कांगड़ा चाय का स्वाद अवश्य लें।"
            ),
            bestTimeToVisit = LocalizedText("March to June and September to December", "मार्च से जून और सितंबर से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Pathankot Cantt (88 km) connects directly from Delhi; Kangra narrow-gauge rail runs through the valley.", "पठानकोट कैंट (88 किमी) प्रमुख रेलवे स्टेशन है।"),
                flight = LocalizedText("Kangra Airport, Gaggal (DHM) is just 15 km away.", "कांगड़ा हवाई अड्डा, गग्गल (DHM) मात्र 15 किमी दूर है।"),
                bus = LocalizedText("Overnight Volvo and HRTC buses run directly from Delhi ISBT Kashmere Gate and Chandigarh.", "दिल्ली कश्मीरी गेट और चंडीगढ़ से सीधी वोल्वो व HRTC बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bhagsu Waterfall (2 km)", "भागसू जलप्रपात (2 किमी)"),
                LocalizedText("Triund Trek Summit (9 km trail)", "त्रियुंड शिखर (9 किमी ट्रेक)")
            ),
            latitude = 32.2426,
            longitude = 76.3213,
            rating = 4.8,
            wikiTitle = "McLeod_Ganj",
            commonsQuery = "McLeod Ganj Dharamshala Dhauladhar monastery"
        ),
        TouristPlace(
            id = "in_spiti_key_monastery",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_hp",
            name = LocalizedText("Spiti Valley & Key Monastery", "स्पीति घाटी और की मठ"),
            region = LocalizedText("Lahaul & Spiti, Himachal Pradesh", "लाहुल और स्पीति, हिमाचल प्रदेश"),
            tagline = LocalizedText(
                "Thousand-year-old whitewashed Tibetan hilltop citadel rising above cold-desert Spiti River canyons",
                "शीत मरुस्थल स्पीति नदी घाटी के ऊपर खड़ा एक सहस्राब्दी पुराना श्वेत बौद्ध मठ"
            ),
            overview = LocalizedText(
                "Perched dramatically atop a 4,166-meter conical hill above the braided silver waters of the Spiti River, Key Monastery (Ki Gompa) is the spiritual icon of India's remote 'Middle Land' between Tibet and India. Clustered white monastic chambers stack organically up the rugged cliffside, housing ancient murals, sacred thankas, and butter-lamp prayer halls.\n\n" +
                    "Surrounding Spiti reveals surreal high-altitude wonders—fossil villages like Langza, the world's highest post office at Hikkim, and mirror-blue Chandratal Lake.",
                "स्पीति नदी की चाँदी जैसी धाराओं के ऊपर 4,166 मीटर ऊँची शंक्वाकार पहाड़ी पर बसा 'की मठ' (की गोंपा) तिब्बत और भारत की मध्य भूमि स्पीति का आध्यात्मिक रत्न है। चट्टान पर सीढ़ीदार सफेद कक्षों में सजे इस मठ में प्राचीन भित्तिचित्र, थांका कलाकृतियाँ और शांत प्रार्थना सभागार सुरक्षित हैं।\n\n" +
                    "आसपास की स्पीति घाटी में जीवाश्म गाँव लांगजा, विश्व का सर्वोच्च डाकघर हिक्किम और नीली चंद्रताल झील अद्भुत अनुभव देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in the 11th century CE by Dromton, chief disciple of the great Bengali Buddhist master Atisha Dipankara, Key Monastery survived centuries of border raids and earthquakes to remain Spiti's largest monastic center.",
                "11वीं शताब्दी ईस्वी में महान बौद्ध आचार्य अतीश दीपंकर के प्रमुख शिष्य द्रोमतोन द्वारा स्थापित की मठ सदियों के प्राकृतिक व ऐतिहासिक उतार-चढ़ाव के बाद भी स्पीति का सबसे बड़ा मठ बना हुआ है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today over 250 Gelug monks study and chant inside Key Gompa while welcoming travelers warmly with butter tea and panoramic balcony views over Kaza Valley.",
                "आज यहाँ 250 से अधिक भिक्षु अध्ययन करते हैं और यात्रियों का बटर टी व काज़ा घाटी के विहंगम दृश्य के साथ आत्मीय स्वागत करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Acclimatize gradually via Kinnaur/Kalpa before entering Spiti above 3,800 meters.\n• Visit nearby Kibber, Chicham Bridge (Asia's highest bridge), and Langza Buddha statue.\n• Respect local cold-desert ecology by minimizing plastic.",
                "• 3,800 मीटर से अधिक ऊँचाई पर जाने के लिए किन्नौर/कल्पा मार्ग से धीरे-धीरे ऊँचाई के अनुकूलन करें।\n• पास के किब्बर, चिचम ब्रिज और लांगजा बुद्ध प्रतिमा की सैर अवश्य करें।\n• संवेदनशील हिमालयी पर्यावरण की रक्षा हेतु प्लास्टिक का उपयोग न करें।"
            ),
            bestTimeToVisit = LocalizedText("May to October", "मई से अक्टूबर"),
            howToReach = HowToReach(
                train = LocalizedText("Shimla (420 km) or Joginder Nagar / Chandigarh railheads.", "शिमला (420 किमी) या चंडीगढ़ निकटतम प्रमुख रेल केंद्र।"),
                flight = LocalizedText("Bhuntar Airport, Kullu (250 km via Atal Tunnel & Kunzum Pass in summer) or Shimla Airport.", "भुंतर हवाई अड्डा, कुल्लू (गर्मियों में अटल टनल होकर 250 किमी) या शिमला।"),
                bus = LocalizedText("HRTC buses run year-round via Shimla–Rampur–Reckong Peo–Kaza and in summer via Manali–Kunzum Pass.", "शिमला-किन्नौर मार्ग से वर्ष भर तथा गर्मियों में मनाली-कुंजुम दर्रे से HRTC बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chicham Bridge & Kibber Village (12 km)", "चिचम ब्रिज और किब्बर गाँव (12 किमी)"),
                LocalizedText("Tabo 1000-Year-Old Monastery (60 km)", "ताबो प्राचीन मठ (60 किमी)")
            ),
            latitude = 32.2979,
            longitude = 78.0120,
            rating = 4.9,
            wikiTitle = "Key_Monastery",
            commonsQuery = "Key Monastery Spiti Valley Himachal Pradesh"
        ),

        // ================= UTTARAKHAND EXTRAS (in_uk) =================
        TouristPlace(
            id = "in_rishikesh_laxman_jhula",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_uk",
            name = LocalizedText("Rishikesh & Triveni Ghat", "ऋषिकेश और त्रिवेणी घाट"),
            region = LocalizedText("Dehradun & Tehri, Uttarakhand", "देहरादून व टिहरी, उत्तराखंड"),
            tagline = LocalizedText(
                "World Capital of Yoga where the emerald Ganga emerges from Himalayan foothills",
                "योग की विश्व राजधानी जहाँ हिमालय की तलहटी से निर्मल पावन गंगा मैदानों में उतरती है"
            ),
            overview = LocalizedText(
                "Nestled along steep wooded Himalayan gorges where the swift emerald Ganga flows past white sandy banks and ancient riverside ashrams, Rishikesh radiates both serene spirituality and exhilarating outdoor spirit. Iconic suspension bridges like Ram Jhula and Janaki Setu link bustling meditation centers, Beatles Ashram's forest murals, and riverside temple steps.\n\n" +
                    "At dusk, Parmarth Niketan and Triveni Ghat burst into soulful Ganga Aarti as conch shells, Vedic hymns, and hundreds of leaf-boat lamps drift across the sacred current.",
                "हिमालय की हरी पहाड़ियों के बीच पन्ना-जैसे निर्मल जल के साथ बहती गंगा के दोनों तटों पर बसा ऋषिकेश योग, ध्यान और आध्यात्मिक ऊर्जा का विश्वप्रसिद्ध केंद्र है। राम झूला और जानकी सेतु जैसे झूला पुल आश्रमों, प्राचीन मंदिरों और शांत रेतीले घाटों को जोड़ते हैं।\n\n" +
                    "संध्या होते ही त्रिवेणी घाट और परमार्थ निकेतन में वेद मंत्रों, शंखनाद और गंगा में तैरते दीपों के साथ भव्य गंगा आरती पूरे वातावरण को आलोकित कर देती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Mentioned in ancient Puranas as Hrishikesha—the land where sage Raibhya performed austere penance—Rishikesh grew for centuries as the sacred gateway to the Himalayan Char Dham pilgrimage before achieving global yoga acclaim in the 20th century.",
                "पुराणों में ऋषि रैभ्य की तपोभूमि के रूप में वर्णित 'हृषीकेश' सदियों से हिमालयी चारधाम यात्रा का प्रमुख प्रवेश द्वार रहा है और बीसवीं सदी में योग की विश्व राजधानी बना।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Rishikesh welcomes yoga students worldwide alongside river rafters gliding over Shivpuri's sparkling rapids and seekers meditating quietly beneath Neelkanth forest hills.",
                "आज ऋषिकेश विश्व भर से आने वाले योग साधकों, शिवपुरी में रिवर राफ्टिंग करने वाले युवाओं और नीलकंठ की पहाड़ियों में शांति खोजने वाले यात्रियों का प्रिय स्थल है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Attend the soulful evening Ganga Aarti at Triveni Ghat or Parmarth Niketan.\n• Walk across Janaki Setu and explore the mural-painted meditation domes of Chaurasi Kutia (Beatles Ashram).\n• Maintain vegetarian, mindful temple etiquette throughout the sacred riverfront.",
                "• त्रिवेणी घाट या परमार्थ निकेतन की संध्याकालीन गंगा आरती में अवश्य शामिल हों।\n• जानकी सेतु पार कर चौरासी कुटिया (बीटल्स आश्रम) के शांत वन आश्रम की सैर करें।\n• पावन तीर्थ की मर्यादा और सात्विक वातावरण का सम्मान करें।"
            ),
            bestTimeToVisit = LocalizedText("September to April (pleasant weather & International Yoga Festival in March)", "सितंबर से अप्रैल (तथा मार्च में अंतरराष्ट्रीय योग महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Yog Nagari Rishikesh (YNRK) and Haridwar Junction (25 km) link directly across India.", "योग नगरी ऋषिकेश (YNRK) और हरिद्वार जंक्शन (25 किमी) देश भर से जुड़े हैं।"),
                flight = LocalizedText("Jolly Grant Airport, Dehradun (DED) is just 20 km away.", "जॉली ग्रांट हवाई अड्डा, देहरादून (DED) मात्र 20 किमी दूर है।"),
                bus = LocalizedText("Frequent Volvo and UPSRTC/UTC buses run from Delhi ISBT Kashmiri Gate (240 km).", "दिल्ली कश्मीरी गेट से ऋषिकेश के लिए निरंतर वोल्वो व सरकारी बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Neelkanth Mahadev Temple (32 km)", "नीलकंठ महादेव मंदिर (32 किमी)"),
                LocalizedText("Har Ki Pauri, Haridwar (25 km)", "हर की पौड़ी, हरिद्वार (25 किमी)")
            ),
            latitude = 30.1033,
            longitude = 78.2948,
            rating = 4.9,
            wikiTitle = "Rishikesh",
            commonsQuery = "Rishikesh Ganga Aarti Ram Jhula Uttarakhand"
        ),
        TouristPlace(
            id = "in_nainital_lake",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_uk",
            name = LocalizedText("Nainital & Naini Lake", "नैनीताल और नैनी झील"),
            region = LocalizedText("Nainital, Kumaon, Uttarakhand", "नैनीताल, कुमाऊँ, उत्तराखंड"),
            tagline = LocalizedText(
                "Crescent emerald mountain lake cradled in lush Kumaon hills beside sacred Naina Devi",
                "कुमाऊँ की हरी-भरी पहाड़ियों में बसी अर्धचंद्राकार नैनी झील और पावन नैना देवी शक्तिपीठ"
            ),
            overview = LocalizedText(
                "Set inside a steep green mountain bowl at 2,084 meters in Kumaon, Nainital revolves gracefully around the shimmering eye-shaped Naini Lake. Colorful wooden rowboats glide across mirror reflections of willow-lined Mall Road, heritage colonial cottages, and the sacred Naina Devi Temple resting along its northern shore.\n\n" +
                    "High above the basin rise Snow View Point and Naina Peak, revealing breathtaking Himalayan skylines extending toward Nanda Devi on crisp mornings.",
                "कुमाऊँ की 2,084 मीटर ऊँची हरी-भरी पहाड़ियों के बीच बसा नैनीताल अपनी नेत्र-आकार वाली शांत 'नैनी झील' के चारों ओर पनपा है। विलो वृक्षों से सजी मॉल रोड, औपनिवेशिक कॉटेज और उत्तरी तट पर स्थित पावन नैना देवी मंदिर झील के दर्पण-जैसे जल में प्रतिबिंबित होते हैं।\n\n" +
                    "ऊँचाई पर स्थित स्नो व्यू पॉइंट और नैना पीक से स्वच्छ मौसम में नंदा देवी सहित विशाल हिमालय श्रृंखला के भव्य दर्शन होते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Revered in the Skanda Purana as Tri-Rishi-Sarovar—linked to sages Atri, Pulastya, and Pulaha and sacred as a Shakti Peetha where Devi Sati's eyes fell—Nainital gained prominence as a beloved summer retreat after explorer Peter Barron documented the hidden lake in 1841.",
                "स्कंद पुराण में 'त्रि-ऋषि-सरोवर' के रूप में वर्णित और देवी सती के नेत्र गिरने से पावन शक्तिपीठ बना नैनीताल 1841 में पीटर बैरन के विवरण के बाद उत्तर भारत का प्रमुख पर्वतीय विश्राम स्थल बना।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Nainital buzzes cheerfully with lakeside yachting, Tibetan market crafts, heritage boarding schools, and easy day trips to nearby Bhimtal, Sattal, and Naukuchiatal lakes.",
                "आज नैनीताल नौका विहार, तिब्बती बाज़ार, ऐतिहासिक विद्यालयों और पास की भीमताल, सातताल व नौकुचियाताल झीलों के भ्रमण का प्रमुख केंद्र है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the aerial cable car from Mallital to Snow View Point for panoramic Kumaon Himalayan peaks.\n• Enjoy calm sunset boating on Naini Lake and pay homage at Naina Devi Temple.\n• Visit nearby Bhimtal and peaceful pine-fringed Sattal lakes.",
                "• हिमालयी चोटियों के भव्य दर्शन के लिए मल्लीताल से स्नो व्यू पॉइंट तक रोपवे की सवारी करें।\n• सूर्यास्त के समय नैनी झील में नौका विहार और नैना देवी मंदिर के दर्शन करें।\n• पास स्थित शांत भीमताल और सातताल झीलों की भी सैर अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("March to June and October to December", "मार्च से जून और अक्टूबर से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Kathgodam Railway Station (KGM) is 35 km downhill with Shatabdi and Sampark Kranti trains from Delhi.", "काठगोदाम रेलवे स्टेशन (KGM) मात्र 35 किमी नीचे स्थित है।"),
                flight = LocalizedText("Pantnagar Airport (PGH) is 70 km away.", "पंतनगर हवाई अड्डा (PGH) 70 किमी दूर है।"),
                bus = LocalizedText("Direct UTC and Volvo buses run regularly from Delhi Anand Vihar ISBT (300 km) and Dehradun.", "दिल्ली आनंद विहार और देहरादून से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bhimtal & Sattal Lakes (22 km)", "भीमताल और सातताल झीलें (22 किमी)"),
                LocalizedText("Kainchi Dham Ashram (19 km)", "कैंची धाम आश्रम (19 किमी)")
            ),
            latitude = 29.3919,
            longitude = 79.4542,
            rating = 4.8,
            wikiTitle = "Nainital",
            commonsQuery = "Nainital Naini Lake Uttarakhand"
        ),
        TouristPlace(
            id = "in_valley_of_flowers",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_uk",
            name = LocalizedText("Valley of Flowers National Park", "फूलों की घाटी राष्ट्रीय उद्यान"),
            region = LocalizedText("Chamoli, Garhwal Himalayas, Uttarakhand", "चमोली, गढ़वाल हिमालय, उत्तराखंड"),
            tagline = LocalizedText(
                "UNESCO alpine paradise carpeted with 500+ wild Himalayan blossoms beside Pushpawati River",
                "पुष्पावती नदी के किनारे 500 से अधिक जंगली हिमालयी फूलों से सजा यूनेस्को विश्व धरोहर उद्यान"
            ),
            overview = LocalizedText(
                "Tucked high at 3,658 meters where the Zanskar and Great Himalayan ranges converge in Chamoli, the Valley of Flowers is a UNESCO World Heritage Site of almost mythical beauty. Every monsoon, snowmelt awakens a living tapestry of over 500 wildflower species—blue Himalayan poppies, Brahma Kamal, cobra lilies, and golden marsh marigolds—stretching across misty green meadows ringed by waterfalls and glaciers.\n\n" +
                    "Above the valley trail sits the serene high-altitude Sikh pilgrimage lake of Hemkund Sahib at 4,329 meters.",
                "चमोली में 3,658 मीटर की ऊँचाई पर ज़ांस्कर और बृहद हिमालय के संगम पर बसी 'फूलों की घाटी' यूनेस्को विश्व धरोहर स्थल है। मानसून आते ही यहाँ 500 से अधिक प्रजातियों के दुर्लभ जंगली फूल—नीला पॉपी, ब्रह्मकमल, कोबरा लिली और मैरीगोल्ड—बर्फीले झरनों और ग्लेशियरों के बीच मखमली कालीन बिछा देते हैं।\n\n" +
                    "यहीं के आधार गाँव घांघरिया से ऊँचाई पर पावन सिख तीर्थ श्री हेमकुंड साहिब (4,329 मीटर) स्थित है।"
            ),
            historyAndOrigin = LocalizedText(
                "Revered for millennia in Hindu tradition as Nandan Kanan, the valley gained global botanical fame in 1931 when British mountaineer Frank S. Smythe stumbled upon its blooming sea of alpine flowers and authored 'The Valley of Flowers'. Declared a National Park in 1982, it earned UNESCO status alongside Nanda Devi.",
                "प्राचीन परंपरा में 'नंदन कानन' कहलाने वाली इस घाटी को 1931 में ब्रिटिश पर्वतारोही फ्रैंक एस. स्माइथ ने विश्व के सामने प्रस्तुत किया। 1982 में राष्ट्रीय उद्यान और बाद में नंदा देवी के साथ यूनेस्को विश्व धरोहर घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Open strictly during summer-monsoon bloom months with daytime entry only from Ghangaria base camp, the valley safeguards rare musk deer, snow leopards, and Himalayan monal pheasants untouched by overnight camping.",
                "प्राकृतिक संतुलन बनाए रखने हेतु यहाँ केवल ग्रीष्म-मानसून महीनों में घांघरिया से दिन के समय प्रवेश की अनुमति होती है, जिससे कस्तूरी मृग और मोनाल जैसे दुर्लभ जीव सुरक्षित रहते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Base yourself at Ghangaria (reached via a scenic 13 km trek from Govindghat) and enter the valley early morning.\n• Carry lightweight waterproof rain gear, warm fleece, and trekking poles.\n• Combine with the sacred ascent to nearby Hemkund Sahib lake.",
                "• गोविंदघाट से 13 किमी की सुंदर पैदल यात्रा कर घांघरिया में ठहरें और सुबह जल्दी घाटी में प्रवेश करें।\n• हल्का रेनकोट, गर्म कपड़े और ट्रेकिंग स्टिक साथ रखें।\n• समय हो तो पास ही स्थित पावन हेमकुंड साहिब की यात्रा भी अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("Mid-July to Early September (peak alpine wildflower bloom)", "जुलाई मध्य से सितंबर प्रारंभ (फूलों के खिलने का सर्वोच्च समय)"),
            howToReach = HowToReach(
                train = LocalizedText("Yog Nagari Rishikesh or Haridwar Junction (~280 km to Govindghat trailhead).", "योग नगरी ऋषिकेश या हरिद्वार जंक्शन (गोविंदघाट से लगभग 280 किमी)।"),
                flight = LocalizedText("Jolly Grant Airport, Dehradun (295 km via Joshimath highway).", "देहरादून हवाई अड्डा (जोशीमठ मार्ग से 295 किमी)।"),
                bus = LocalizedText("Buses and shared jeeps run from Rishikesh/Haridwar via Joshimath to Govindghat, followed by a 13 km trek to Ghangaria.", "ऋषिकेश/हरिद्वार से जोशीमठ होकर गोविंदघाट तक बस/जीप और फिर 13 किमी पैदल ट्रेक।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Hemkund Sahib Lake (6 km from Ghangaria)", "हेमकुंड साहिब झील (घांघरिया से 6 किमी)"),
                LocalizedText("Badrinath Temple (24 km from Govindghat)", "बद्रीनाथ मंदिर (गोविंदघाट से 24 किमी)")
            ),
            latitude = 30.7280,
            longitude = 79.6053,
            rating = 4.9,
            wikiTitle = "Valley_of_Flowers_National_Park",
            commonsQuery = "Valley of Flowers Uttarakhand India"
        )
    )
}
