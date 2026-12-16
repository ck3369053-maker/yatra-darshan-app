package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object BhutanMoreRegions {
    val places: List<TouristPlace> = listOf(
        // ================= WANGDUE PHODRANG (bt_wangdue) =================
        TouristPlace(
            id = "bt_wangdue_phodrang_dzong",
            country = Country.BHUTAN,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "bt_wangdue",
            name = LocalizedText("Wangdue Phodrang Dzong", "वांगदुए फोडरंग ज़ोंग"),
            region = LocalizedText("Wangdue Phodrang, Bhutan", "वांगदुए फोडरंग, भूटान"),
            tagline = LocalizedText(
                "Dramatic ridge-top fortress overlooking the confluence of Puna Tsang Chu and Dang Chu rivers",
                "पुना त्सांग छू और दांग छू नदियों के संगम पर ऊँची चट्टानी कगार पर स्थित भव्य दुर्ग"
            ),
            overview = LocalizedText(
                "Commands a narrow rocky promontory where two rushing turquoise Himalayan rivers merge into the Puna Tsang Chu, Wangdue Phodrang Dzong is one of Bhutan's most strategically sited fortresses. Rising in bright whitewashed rammed-earth walls crowned by golden crimson roofs, the rebuilt fortress gazes majestically down lush terraced valleys toward southern passes.\n\n" +
                    "Inside its tranquil slate courtyards, monastic assembly halls and vibrant guardian murals carry forward nearly four centuries of western Bhutanese spiritual heritage.",
                "दो हिमालयी नदियों (पुना त्सांग छू और दांग छू) के संगम के ठीक ऊपर एक संकीर्ण चट्टानी पहाड़ी पर स्थित वांगदुए फोडरंग ज़ोंग भूटान के सबसे ऐतिहासिक दुर्गों में से एक है। सफेद दीवारों और सुनहरी-लाल छतों से सुसज्जित यह भव्य किला नीचे की हरी सीढ़ीदार घाटियों की निगरानी करता है।\n\n" +
                    "इसके शांत आंगन, मठ कक्ष और रंगीन भित्तिचित्र भूटान की लगभग चार सदियों की आध्यात्मिक परंपरा को जीवंत रखते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1638 CE by Bhutan's unifier Zhabdrung Ngawang Namgyal—guided according to legend by four ravens flying south from Punakha—Wangdue was the third major dzong guarding western passes. Following a tragic fire in 2012, master Bhutanese artisans painstakingly reconstructed the entire fortress in traditional carpentry and rammed earth, rededicating it in 2022.",
                "1638 ई. में भूटान के एकीकरणकर्ता ज़बद्रुंग नगावांग नामग्याल द्वारा स्थापित यह भूटान का तीसरा प्रमुख ज़ोंग था। 2012 में भीषण अग्निकांड के बाद पारंपरिक भूटानी शिल्पकारों ने कील रहित काष्ठ कला से इसका भव्य पुनर्निर्माण किया और 2022 में पुनः लोकार्पण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every autumn during Wangdue Tshechu, villagers gather joyfully for sacred mask dances and the famous Raksha Mangcham (Ox Dance), while nearby Bajo town and bamboo weavers preserve rural craft traditions.",
                "प्रत्येक शरद ऋतु में वांगदुए त्सेचु उत्सव के दौरान यहाँ पवित्र मुखौटा नृत्य और प्रसिद्ध 'रक्षा मांगछम' देखने स्थानीय समुदाय एकत्र होते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pause at the suspension-bridge viewpoint across the river for dramatic ridge photographs of the dzong.\n• Combine easily on the scenic highway linking Punakha Valley and Phobjikha Valley.\n• Observe fine slate carving craft at nearby Rinchengang village across the valley.",
                "• नदी के पार स्थित झूला पुल व्यूपॉइंट से पहाड़ी पर खड़े ज़ोंग की शानदार तस्वीर लें।\n• पुनाखा और फोबजिका घाटी की यात्रा के मध्य इसे आसानी से शामिल करें।\n• पास के रिंचेंगांग गाँव में पारंपरिक स्लेट नक्काशी कला को निहारें।"
            ),
            bestTimeToVisit = LocalizedText("September to May", "सितंबर से मई"),
            howToReach = HowToReach(
                train = LocalizedText("No railways in Bhutan; nearest Indian railhead is Hasimara / New Alipurduar.", "भूटान में रेल सेवा नहीं है; निकटतम भारतीय स्टेशन हासीमारा है।"),
                flight = LocalizedText("Paro International Airport (130 km east via Dochu La Pass).", "पारो अंतरराष्ट्रीय हवाई अड्डा (दोचू ला दर्रे होकर 130 किमी पूर्व)।"),
                bus = LocalizedText("Situated directly along Bhutan's East-West Lateral Highway 20 minutes south of Punakha.", "पुनाखा से मात्र 20 मिनट दक्षिण में मुख्य राष्ट्रीय राजमार्ग पर स्थित।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Punakha Dzong (21 km north)", "पुनाखा ज़ोंग (21 किमी उत्तर)"),
                LocalizedText("Rinchengang Traditional Stone Village (4 km)", "रिंचेंगांग पारंपरिक गाँव (4 किमी)"),
                LocalizedText("Phobjikha Glacial Valley (68 km east)", "फोबजिका घाटी (68 किमी पूर्व)")
            ),
            latitude = 27.4862,
            longitude = 89.8992,
            rating = 4.7,
            wikiTitle = "Wangdue_Phodrang_Dzong",
            commonsQuery = "Wangdue Phodrang Dzong Bhutan"
        ),
        TouristPlace(
            id = "bt_gangtey_monastery",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "bt_wangdue",
            name = LocalizedText("Gangtey Goemba Monastery", "गांगते गोएम्बा मठ"),
            region = LocalizedText("Phobjikha, Wangdue Phodrang", "फोबजिका, वांगदुए फोडरंग"),
            tagline = LocalizedText(
                "17th-century Nyingma hilltop monastery overlooking the winter roosting marsh of black-necked cranes",
                "काले गले वाले सारसों की शीतकालीन फोबजिका घाटी के ऊपर स्थित 17वीं सदी का पावन न्यिंग्मा मठ"
            ),
            overview = LocalizedText(
                "Crowning a forested hillock at 3,000 meters above the sweeping glacial bowl of Phobjikha Valley, Gangtey Goemba stands as the largest Nyingmapa monastery in western Bhutan. Framed by snow-dusted peaks and whispering pine trails, its sprawling golden-roofed temple complex and monastic college radiate timeless Himalayan serenity.\n\n" +
                    "Every November, arriving flocks of rare endangered black-necked cranes gracefully circle Gangtey Goemba three times before descending into the valley marshes—and circle it once again upon spring departure.",
                "फोबजिका की विशाल हिमनद घाटी के ऊपर 3,000 मीटर की ऊँचाई पर एक हरित पहाड़ी पर बसा गांगते गोएम्बा पश्चिम भूटान का सबसे बड़ा न्यिंग्मा बौद्ध मठ है। सुनहरी छतों से सजा यह शांत मठ परिसर चारों ओर से देवदार के वनों और बर्फीली चोटियों से घिरा है।\n\n" +
                    "हर नवंबर में तिब्बत से आने वाले दुर्लभ काले गले वाले सारस घाटी में उतरने से पहले श्रद्धावश इस मठ की तीन परिक्रमा करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Prophesied by famed treasure-revealer Pema Lingpa and founded in 1613 CE by his grandson Gyalse Pema Thinley, Gangtey Monastery expanded around its grand central Lhakhang featuring 104 monumental wooden columns and enduring lineages of Bhutan's Pema Lingpa spiritual masters.",
                "प्रसिद्ध संत पेमा लिंग्पा की भविष्यवाणी के अनुरूप 1613 ई. में उनके पौत्र ग्याल्से पेमा थिनले ने इसकी स्थापना की थी। इसका मुख्य सभागार 104 विशाल काष्ठ स्तंभों पर टिका है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today travelers walk the scenic 5-kilometer Gangtey Nature Trail winding down from the monastery through flower-dotted blue pine slopes straight toward the Black-Necked Crane Centre in Phobjikha.",
                "आज पर्यटक मठ से शुरू होने वाले 5 किमी लंबे मनोरम 'गांगते नेचर ट्रेल' पर देवदार के वनों के बीच पैदल चलकर नीचे सारस संरक्षण केंद्र तक जाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Begin the scenic Gangtey Nature Trail directly beside the monastery courtyard toward Phobjikha marsh.\n• Attend the colorful annual Black-Necked Crane Festival held every November 11 in the monastery courtyard.\n• Observe the sacred wooden pillars and intricate thangka artworks inside the main prayer hall.",
                "• मठ परिसर से शुरू होकर फोबजिका मैदान तक जाने वाले गांगते नेचर ट्रेल पर अवश्य चलें।\n• 11 नवंबर को मठ के प्रांगण में आयोजित होने वाला वार्षिक सारस उत्सव अत्यंत रंगीन होता है।\n• मुख्य प्रार्थना कक्ष में प्राचीन थंगका चित्र और नक्काशीदार काष्ठ स्तंभ निहारें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (cranes arrive late October–February)", "अक्टूबर से मार्च (सारस अक्टूबर से फरवरी तक रहते हैं)"),
            howToReach = HowToReach(
                train = LocalizedText("No domestic rail network; enter overland via Phuentsholing or Paro airport.", "भूटान में रेल नहीं है; पारो हवाई अड्डे से सड़क मार्ग द्वारा पहुँच।"),
                flight = LocalizedText("Paro International Airport (~5.5 hours drive via Thimphu and Lawala Pass).", "पारो अंतरराष्ट्रीय हवाई अड्डा (लगभग 5.5 घंटे का सुंदर पहाड़ी सफर)।"),
                bus = LocalizedText("Tourist coaches and hired Bhutanese cars ascend cleanly off the lateral highway past Lawala Pass.", "मुख्य राष्ट्रीय राजमार्ग से लावाला दर्रा पार कर सहज वाहन मार्ग।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Phobjikha Valley & Crane Information Centre (4 km)", "फोबजिका घाटी और सारस सूचना केंद्र (4 किमी)"),
                LocalizedText("Lawala Pass Rhododendron Ridge (14 km)", "लावाला दर्रा (14 किमी)"),
                LocalizedText("Wangdue Phodrang Dzong (65 km west)", "वांगदुए फोडरंग ज़ोंग (65 किमी पश्चिम)")
            ),
            latitude = 27.4932,
            longitude = 90.1843,
            rating = 4.9,
            wikiTitle = "Gangteng_Monastery",
            commonsQuery = "Gangtey Monastery Phobjikha Valley Bhutan"
        ),

        // ================= HAA VALLEY EXTRAS (bt_haa) =================
        TouristPlace(
            id = "bt_lhakhang_karpo_haa",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "bt_haa",
            name = LocalizedText("Lhakhang Karpo & Nagpo (White & Black Temples)", "ल्हाखांग कार्पो और नागपो (श्वेत व कृष्ण मंदिर)"),
            region = LocalizedText("Haa Valley, Bhutan", "हा घाटी, भूटान"),
            tagline = LocalizedText(
                "Twin 7th-century twin temples nestled beneath Haa's sacred Three Hills (Miri Punsum)",
                "हा घाटी की तीन पावन पहाड़ियों (मिरी पुनसुम) के नीचे बसे 7वीं सदी के प्रसिद्ध श्वेत और कृष्ण मंदिर"
            ),
            overview = LocalizedText(
                "Resting serenely beneath the dramatic triple ridges of Miri Punsum in western Bhutan's secluded Haa Valley, the twin sanctuaries of Lhakhang Karpo (White Temple) and Lhakhang Nagpo (Black Temple) rank among the oldest sacred sites in the Himalayan kingdom. Framed by emerald barley fields and crystal-clear Haa Chu river waters, their peaceful whitewashed walls exude quiet devotion.\n\n" +
                    "Visited by gentle local pilgrims spinning brass prayer wheels, these temples anchor the spiritual rhythm of Haa far off the main tourist trail.",
                "पश्चिम भूटान की शांत हा घाटी में तीन पावन पहाड़ियों (मिरी पुनसुम) की छाया में स्थित ल्हाखांग कार्पो (श्वेत मंदिर) और ल्हाखांग नागपो (कृष्ण मंदिर) भूटान के प्राचीनतम तीर्थ स्थलों में शामिल हैं। जौ के हरे खेतों और निर्मल हा छू नदी के पास बसे इन मंदिरों में गहन शांति व्याप्त रहती है।\n\n" +
                    "प्रार्थना चक्र घुमाते स्थानीय श्रद्धालुओं के बीच यहाँ आकर भूटान की प्राचीन आध्यात्मिक परंपरा का साक्षात अनुभव होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Legend credits 7th-century Tibetan Dharma King Songtsen Gampo with releasing two pigeons—one white and one black—to choose auspicious sites among 108 Himalayan temples built to subdue a giant ogress, marking the exact spots where Lhakhang Karpo and nearby Lhakhang Nagpo stand today.",
                "मान्यता के अनुसार 7वीं सदी में तिब्बती धर्म राजा सोंगत्सेन गाम्पो ने हिमालय में 108 पावन मंदिरों के निर्माण हेतु एक सफेद और एक काला कबूतर छोड़ा था—जहाँ वे दोनों उतरे, वहीं क्रमशः ल्हाखांग कार्पो और ल्हाखांग नागपो स्थापित किए गए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Lhakhang Karpo hosts the annual Haa Tshechu festival and overlooks traditional Bhutanese farmhouses offering warm buckwheat pancake (hoentay) hospitality during summer trekking months.",
                "आज ल्हाखांग कार्पो वार्षिक हा त्सेचु उत्सव का केंद्र है और ग्रीष्मकाल में यहाँ पारंपरिक 'होएंटे' (कुट्टू पकवान) परोसने वाले शांत ग्रामीण होमस्टे आकर्षण का केंद्र रहते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk the peaceful 15-minute meadow footpath linking Lhakhang Karpo (White) to Lhakhang Nagpo (Black).\n• Sample Haa's signature steamed buckwheat dumplings called hoentay at a local farmhouse.\n• Arrive via scenic Chele La Pass (3,988 m) on a crystal-clear morning from Paro.",
                "• हरे मैदानों से होते हुए श्वेत मंदिर से कृष्ण मंदिर तक 15 मिनट की शांत पैदल सैर करें।\n• हा घाटी के प्रसिद्ध पारंपरिक व्यंजन 'होएंटे' (बकव्हीट डम्पलिंग) का स्वाद अवश्य चखें।\n• पारो से चेले ला दर्रे (3,988 मीटर) के सुंदर मार्ग से प्रातः यात्रा करें।"
            ),
            bestTimeToVisit = LocalizedText("March to June & September to November", "मार्च से जून तथा सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Reached overland via Paro / Thimphu road network.", "पारो या थिम्पू से सड़क मार्ग द्वारा पहुँच।"),
                flight = LocalizedText("Paro International Airport (68 km via Chele La Pass).", "पारो अंतरराष्ट्रीय हवाई अड्डा (चेले ला दर्रे होकर 68 किमी)।"),
                bus = LocalizedText("Drive 2–2.5 hours southwest from Paro across Chele La Pass or via Chuzom.", "पारो से चेले ला दर्रा या चुज़ोम होकर लगभग 2.5 घंटे का सफर।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chele La Mountain Pass (26 km)", "चेले ला दर्रा (26 किमी)"),
                LocalizedText("Miri Punsum Sacred Hills (1 km)", "मिरी पुनसुम पावन पहाड़ियाँ (1 किमी)"),
                LocalizedText("Juneydrak Cliff Hermitage (10 km)", "जुनेयद्राक आश्रम (10 किमी)")
            ),
            latitude = 27.3676,
            longitude = 90.2852,
            rating = 4.7,
            wikiTitle = "Haa_District",
            commonsQuery = "Lhakhang Karpo Haa Valley Bhutan"
        ),
        TouristPlace(
            id = "bt_kaa_chhu_haa_village",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "bt_haa",
            name = LocalizedText("Haa Valley Alpine Villages & Damthang", "हा घाटी और दमथांग अल्पाइन ग्राम"),
            region = LocalizedText("Haa District, Bhutan", "हा जिला, भूटान"),
            tagline = LocalizedText(
                "Pristine wooden farmhouses, icy glacier streams, and Bhutan's quietest mountain paradise",
                "लकड़ी के पारंपरिक घरों, बर्फीली नदियों और शांत अल्पाइन वादियों से सजी भूटान की अनछुई घाटी"
            ),
            overview = LocalizedText(
                "Bordered by soaring dark pine ridges, terraced potato fields, and sparkling icy streams of the Haa Chhu river, the upper hamlets of Haa Valley—extending from Haa town toward lush Damthang meadows—offer an unspoiled portrait of rural Bhutan. Opened to international visitors only in 2002, the valley retains traditional mud-and-timber farmhouses adorned with vibrant painted windows.\n\n" +
                    "Cycling or strolling between quiet water-driven prayer wheels and cedar bridges feels like stepping effortlessly back through centuries.",
                "घने देवदार के पर्वतों, सीढ़ीदार खेतों और हा छू नदी की ठंडी धाराओं के किनारे बसे हा घाटी के ऊपरी गाँव और दमथांग के मैदान भूटान के अछूते ग्रामीण जीवन की झलक दिखाते हैं। 2002 में विदेशी पर्यटकों के लिए खुली यह घाटी आज भी अपने पारंपरिक चित्रित काष्ठ-भवनों के लिए जानी जाती है।\n\n" +
                    "पानी से चलने वाले प्रार्थना चक्रों और लकड़ी के पुलों के बीच टहलना समय में पीछे लौटने जैसा अनुभव कराता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically linking western Bhutan to Tibet's Chumbi Valley via mountain yak trails, Haa's pastoral families traded salt, butter, and timber across mountain passes while preserving one of the kingdom's purest traditional agrarian lifestyles.",
                "ऐतिहासिक रूप से पहाड़ी याक मार्गों के द्वारा पश्चिम भूटान को तिब्बत की चुम्बी घाटी से जोड़ने वाली हा घाटी के पशुपालक और कृषक परिवार सदियों से शुद्ध पारंपरिक जीवनशैली संजोए हुए हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every July, the lively Haa Summer Festival celebrates nomadic yak herders, traditional archery matches, folk songs, and organic mountain cuisine right beside the riverside meadows.",
                "हर वर्ष जुलाई में आयोजित 'हा समर फेस्टिवल' में खानाबदोश याक चरवाहों की संस्कृति, पारंपरिक तीरंदाजी और लोकगीतों का उत्सव मनाया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Stay in a certified Haa village heritage farmhouse to enjoy traditional hot-stone baths.\n• Hike gentle riverside paths from Haa Town toward serene Damthang pine clearings.\n• Experience Bhutan's beloved Haa Summer Festival if visiting in mid-summer.",
                "• पारंपरिक 'हॉट स्टोन बाथ' का आनंद लेने के लिए हा गाँव के किसी प्रमाणित होमस्टे में रुकें।\n• हा शहर से दमथांग के देवदार जंगलों तक शांत नदी तटीय पदयात्रा करें।\n• यदि जुलाई में जाएँ तो हा समर फेस्टिवल में शामिल होना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("April to October", "अप्रैल से अक्टूबर"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest border gateway via Hasimara / Phuentsholing overland route.", "सीमावर्ती फुएंटशोलिंग सड़क मार्ग द्वारा।"),
                flight = LocalizedText("Paro International Airport (65 km).", "पारो अंतरराष्ट्रीय हवाई अड्डा (65 किमी)।"),
                bus = LocalizedText("Accessible via Chuzom river highway or high Chele La mountain road from Paro.", "पारो से चेले ला दर्रे या चुज़ोम राजमार्ग द्वारा वाहन संपर्क।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Haa Wangchuk Lo Dzong (1.5 km)", "हा वांगचुक लो ज़ोंग (1.5 किमी)"),
                LocalizedText("Kila Goemba Nunnery (on Chele La slope)", "किला गोएम्बा मठ"),
                LocalizedText("Lhakhang Karpo Twin Temples (3 km)", "ल्हाखांग कार्पो मंदिर (3 किमी)")
            ),
            latitude = 27.3875,
            longitude = 90.2806,
            rating = 4.7,
            wikiTitle = "Haa,_Bhutan",
            commonsQuery = "Haa Valley Bhutan river farmhouses"
        ),

        // ================= TRONGSA & BUMTHANG EXTRAS =================
        TouristPlace(
            id = "bt_ta_dzong_trongsa_museum",
            country = Country.BHUTAN,
            category = PlaceCategory.MUSEUMS,
            stateId = "bt_trongsa",
            name = LocalizedText("Ta Dzong Royal Heritage Museum", "ता ज़ोंग शाही धरोहर संग्रहालय, ट्रोंगसा"),
            region = LocalizedText("Trongsa, Bhutan", "ट्रोंगसा, भूटान"),
            tagline = LocalizedText(
                "17th-century cylindrical watchtower perched above Trongsa Dzong showcasing royal Bhutanese relics",
                "ट्रोंगसा ज़ोंग के ऊपर पहाड़ी पर स्थित 17वीं सदी का गोलाकार बुर्ज जो भूटान के शाही इतिहास को संजोता है"
            ),
            overview = LocalizedText(
                "Standing guard high on a steep slope directly above monumental Trongsa Dzong, the cylindrical stone watchtower of Ta Dzong looks like a fairy-tale medieval turret overlooking the plunging Mangde Chhu gorge. Carefully restored into Bhutan's acclaimed Royal Heritage Museum, its five multi-level galleries narrate the inspiring century-long story of Bhutan's Wangchuck monarchy.\n\n" +
                    "Exhibits include the sacred Raven Crown worn by the First King, century-old bronze armor, antique royal robes, and meditative Buddhist chapels at the tower summit.",
                "भव्य ट्रोंगसा ज़ोंग के ठीक ऊपर खड़ी पहाड़ी पर स्थित गोलाकार पत्थर का बुर्ज 'ता ज़ोंग' आज भूटान के प्रतिष्ठित 'शाही धरोहर संग्रहालय' के रूप में प्रसिद्ध है। मांगदे छू घाटी को निहारते इस पाँच मंजिला बुर्ज की दीर्घाएँ भूटान के वांगचुक राजवंश के गौरवशाली इतिहास को दर्शाती हैं।\n\n" +
                    "यहाँ प्रथम राजा द्वारा धारण किया गया ऐतिहासिक 'रेवेन क्राउन', प्राचीन कवच, शाही वस्त्र और शीर्ष पर शांत बौद्ध पूजा कक्ष देखे जा सकते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 1652 CE by Chogyal Minjur Tenpa, the first Governor of Trongsa, Ta Dzong defended the fortress below against invasions across central Bhutan before being thoughtfully transformed with Austrian restoration support into a world-class museum opened in 2008.",
                "1652 ई. में ट्रोंगसा के प्रथम गवर्नर चोग्याल मिंजुर तेनपा द्वारा रक्षा बुर्ज के रूप में निर्मित इस भवन को 2008 में अंतरराष्ट्रीय मानकों वाले भव्य संग्रहालय के रूप में खोला गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today visitors enjoy both deeply informative historical galleries inside and sweeping aerial views of Trongsa Dzong's labyrinthine red roofs sprawling immediately beneath the watchtower's terrace.",
                "आज पर्यटक भीतर शाही इतिहास के दर्शन करने के साथ-साथ बुर्ज की छत से नीचे फैले विशाल ट्रोंगसा ज़ोंग के विहंगम दृश्य का आनंद उठाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb to the top floor chapel terrace for the single finest panoramic photo angle of Trongsa Dzong below.\n• Examine the historic Raven Crown and ceremonial swords preserved across the circular stone chambers.\n• Pair seamlessly with a walking tour through Trongsa Dzong right down the hillside path.",
                "• नीचे फैले ट्रोंगसा ज़ोंग की सर्वश्रेष्ठ तस्वीर के लिए संग्रहालय के शीर्ष कक्ष की छत तक अवश्य जाएँ।\n• गोलाकार कक्षों में सुरक्षित शाही मुकुट और ऐतिहासिक शिल्प कृतियों को ध्यान से देखें।\n• पैदल पगडंडी से नीचे जाकर ट्रोंगसा ज़ोंग का भ्रमण भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई तथा सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("No domestic railways; reach overland from Paro/Thimphu or Bumthang.", "भूटान में रेल नहीं; पारो/थिम्पू या बुमथांग से सड़क संपर्क।"),
                flight = LocalizedText("Bathpalathang Domestic Airport in Bumthang (68 km east) or Paro Airport (200 km west).", "बुमथांग घरेलू हवाई अड्डा (68 किमी पूर्व) या पारो हवाई अड्डा (200 किमी पश्चिम)।"),
                bus = LocalizedText("Directly accessible above Trongsa town on Bhutan's main central Lateral Highway.", "ट्रोंगसा कस्बे के ठीक ऊपर भूटान के मुख्य मध्य राजमार्ग पर स्थित।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Trongsa Dzong (500 m walk downhill)", "ट्रोंगसा ज़ोंग (500 मीटर नीचे)"),
                LocalizedText("Yotong La Mountain Pass (28 km east)", "योटोंग ला दर्रा (28 किमी पूर्व)"),
                LocalizedText("Kuenga Rabten Winter Palace (23 km south)", "कुएंगा राबटेन शीतकालीन महल (23 किमी दक्षिण)")
            ),
            latitude = 27.5032,
            longitude = 90.5091,
            rating = 4.8,
            wikiTitle = "Ta_Dzong,_Trongsa",
            commonsQuery = "Ta Dzong Museum Trongsa Bhutan"
        ),
        TouristPlace(
            id = "bt_jambay_lhakhang_bumthang",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "bt_bumthang",
            name = LocalizedText("Jambay Lhakhang, Bumthang", "जांबे ल्हाखांग मंदिर, बुमथांग"),
            region = LocalizedText("Jakar, Bumthang", "जकार, बुमथांग"),
            tagline = LocalizedText(
                "One of Bhutan's two oldest 7th-century Buddhist temples famed for midnight fire-blessing festival",
                "7वीं सदी में निर्मित भूटान के दो प्राचीनतम मंदिरों में से एक, प्रसिद्ध अग्नि उत्सव के लिए विख्यात"
            ),
            overview = LocalizedText(
                "Nestled quietly amid weeping willows and golden wheat fields in Bumthang's Chokhor Valley, Jambay Lhakhang stands as a living relic from the dawn of Buddhism in the Himalayas. Though modest in exterior compared to towering dzongs, its ancient timber pillars and serene sanctum house Jowo Jampa—the Future Buddha Maitreya—radiating 1,350 years of unbroken prayers.\n\n" +
                    "Inside, deeply worn stone floor slabs beneath elderly circumambulating pilgrims attest to countless generations of gentle Himalayan faith.",
                "बुमथांग की चोखोर घाटी में हरे खेतों के बीच स्थित जांबे ल्हाखांग हिमालय में बौद्ध धर्म के आरंभिक काल का जीवंत प्रमाण है। 7वीं सदी का यह मंदिर दिखने में शांत व सादगीपूर्ण है, लेकिन इसके भीतर भविष्य के बुद्ध 'जोवो जाम्पा' (मैत्रेय) की 1,350 वर्ष से अधिक पुरानी पावन आस्था विराजमान है।\n\n" +
                    "परिक्रमा करते श्रद्धालुओं के चरणों से घिसी हुई प्राचीन पत्थर की शिलाएँ इस स्थान की गहरी आध्यात्मिक परंपरा का साक्ष्य देती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Built in 659 CE on a single auspicious day by Tibetan King Songtsen Gampo—matching Kyichu Lhakhang in Paro—as part of the 108 border temples pinning down a mythical demoness, the temple was later visited and consecrated by Guru Padmasambhava in the 8th century.",
                "659 ई. में तिब्बती सम्राट सोंगत्सेन गाम्पो द्वारा एक ही शुभ दिन में निर्मित (पारो के क्यूचु ल्हाखांग के समकालीन) यह मंदिर बाद में 8वीं सदी में गुरु पद्मसंभव द्वारा भी प्रतिष्ठित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every autumn, Jambay Lhakhang Drup draws travelers from across the world for its dramatic Mewang fire blessing ceremony beneath towering flaming straw arches under starlit Bumthang skies.",
                "प्रत्येक शरद ऋतु में आयोजित होने वाले 'जांबे ल्हाखांग ड्रुप' उत्सव में रात्रि के समय भव्य 'मेवांग' अग्नि-शुद्धि अनुष्ठान विश्व भर से दर्शकों को आकर्षित करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk slowly from Jambay Lhakhang along scenic valley footpaths toward Kurjey Lhakhang and Tamzhing Monastery.\n• Feel the smooth ancient stone threshold worn over a millennium by devoted pilgrims.\n• Time a late-October/November journey if hoping to witness Jambay Lhakhang Drup fire festival.",
                "• जांबे ल्हाखांग से पैदल पगडंडी द्वारा पास स्थित कुरजे ल्हाखांग और तामझिंग मठ की यात्रा करें।\n• सदियों की परिक्रमा से चिकनी हुई प्राचीन पाषाण दहलीज को देखना न भूलें।\n• अक्टूबर-नवंबर में होने वाला जांबे ल्हाखांग ड्रुप अग्नि उत्सव अत्यंत दर्शनीय होता है।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई तथा सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("No domestic railway; reach via road or domestic flight into Jakar.", "भूटान में रेल नहीं; सड़क या बुमथांग घरेलू उड़ान द्वारा पहुँच।"),
                flight = LocalizedText("Bathpalathang Domestic Airport in Jakar (4 km away) links directly with Paro.", "जकार स्थित बथपालाथांग हवाई अड्डा (4 किमी) पारो से सीधा जुड़ा है।"),
                bus = LocalizedText("Easy 10-minute drive north of Jakar town square in Chokhor Valley.", "जकार बाजार से चोखोर घाटी में उत्तर की ओर मात्र 10 मिनट की दूरी पर स्थित।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kurjey Lhakhang Monastery (2 km north)", "कुरजे ल्हाखांग मठ (2 किमी उत्तर)"),
                LocalizedText("Tamzhing Lhakhang across footbridge (2.5 km)", "तामझिंग ल्हाखांग (2.5 किमी)"),
                LocalizedText("Jakar Dzong White Bird Fortress (3.5 km)", "जकार ज़ोंग (3.5 किमी)")
            ),
            latitude = 27.5886,
            longitude = 90.7379,
            rating = 4.9,
            wikiTitle = "Jambay_Lhakhang",
            commonsQuery = "Jambay Lhakhang Bumthang Bhutan"
        ),

        // ================= GASA & HIGHLANDS (bt_gasa) =================
        TouristPlace(
            id = "bt_gasa_dzong_hotsprings",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "bt_gasa",
            name = LocalizedText("Gasa Dzong & Gasa Tsachu Hot Springs", "गासा ज़ोंग और गासा त्साचू गर्म जल कुंड"),
            region = LocalizedText("Gasa, Northern Bhutan", "गासा, उत्तरी भूटान"),
            tagline = LocalizedText(
                "Circular northern guardian fortress and healing mineral hot springs beside the rushing Mo Chhu",
                "मो छू नदी के किनारे औषधीय गर्म जल के कुंड और उत्तरी सीमा की रक्षा करता गोलाकार गासा दुर्ग"
            ),
            overview = LocalizedText(
                "Tucked high amid misty glacial valleys in Bhutan's sparsely populated north, Gasa Dzong—formally Tashi Thongmon Dzong—stands unusually circular with three watchtowers guarding the approach from Tibet. Gaze across its crisp white parapets and you face the dazzling snow wall of Mount Gangboom and Mount Masang Kang towering over wild yak trails.\n\n" +
                    "Down along the forested bank of the Mo Chhu river bubble the celebrated Gasa Tsachu mineral hot springs, treasured nationwide for warm restorative soaking pools surrounded by prayer flags.",
                "भूटान के सुदूर उत्तरी बर्फीले पर्वतों के बीच बसा गासा ज़ोंग (ताशी थोंगमोन ज़ोंग) अपनी अनूठी गोलाकार बनावट और तीन प्रहरी मीनारों के लिए प्रसिद्ध है। इसकी सफेद प्राचीर से माउंट गांगबूम और मासांग कांग के हिमाच्छादित शिखरों का भव्य दृश्य दिखता है।\n\n" +
                    "नीचे मो छू नदी के हरित तट पर स्थित 'गासा त्साचू' प्राकृतिक गर्म पानी के औषधीय कुंड पूरे भूटान में स्वास्थ्य-लाभ और विश्राम के लिए अत्यंत लोकप्रिय हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in the 17th century under Tenzin Drukdra—Second Druk Desi—to defend Bhutan's northern frontier passes after Zhabdrung Ngawang Namgyal received prophetic blessings from protective mountain deity Gomo, Gasa Dzong remains the spiritual anchor of remote highland Layap communities.",
                "17वीं सदी में दूसरे ड्रुक देसी तेनज़िन ड्रुकड्रा द्वारा उत्तरी सीमाओं की रक्षा हेतु निर्मित गासा ज़ोंग सुदूर हिमालयी 'लायप' समुदाय की आस्था का केंद्र है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today a scenic paved mountain road links Punakha smoothly to Gasa, welcoming pilgrims soaking in the healing Tsachu pools alongside trekkers beginning epic Snowman and Laya journeys.",
                "आज पुनाखा से सुंदर पहाड़ी सड़क गासा तक जाती है, जहाँ यात्री गर्म जल कुंडों में स्नान कर शांति और स्वास्थ्य लाभ प्राप्त करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take in panoramic glacier views from Gasa Dzong's upper ramparts on crisp clear mornings.\n• Soak respectfully in the clean riverside mineral baths at Gasa Tsachu down beside the Mo Chhu.\n• Spot distinctive conical bamboo-hat attire worn by visiting nomadic Layap villagers in town.",
                "• स्वच्छ सुबह में गासा ज़ोंग के प्रांगण से ग्लेशियर चोटियों का अद्भुत दृश्य निहारें।\n• मो छू नदी के किनारे गासा त्साचू के प्राकृतिक गर्म जल कुंडों का लाभ लें।\n• स्थानीय लायप समुदाय की विशिष्ट शंकुनुमा बांस की टोपियों और संस्कृति से परिचित हों।"
            ),
            bestTimeToVisit = LocalizedText("October to April (peak hot-spring season in cool months)", "अक्टूबर से अप्रैल (शीतकाल में गर्म जल कुंड सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("No domestic railways; access via Punakha and Thimphu highways.", "भूटान में रेल नहीं; पुनाखा व थिम्पू मार्ग से पहुँच।"),
                flight = LocalizedText("Paro International Airport (~4.5 hours scenic drive via Punakha along the Mo Chhu gorge).", "पारो अंतरराष्ट्रीय हवाई अड्डा (पुनाखा होते हुए लगभग 4.5 घंटे की यात्रा)।"),
                bus = LocalizedText("Direct mountain buses and private SUVs climb north along the scenic Mo Chhu valley from Punakha (68 km).", "पुनाखा (68 किमी) से मो छू घाटी के सुंदर मार्ग से बसें और वाहन उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gasa Tsachu Mineral Hot Springs (5 km below dzong)", "गासा त्साचू गर्म जल कुंड (ज़ोंग से 5 किमी नीचे)"),
                LocalizedText("Jigme Dorji National Park Gateway (contiguous)", "जिग्मे दोरजी राष्ट्रीय उद्यान"),
                LocalizedText("Laya Highland Village Trailhead (Koina, 28 km)", "लाया उच्च-हिमालयी गाँव मार्ग (कोइना, 28 किमी)")
            ),
            latitude = 27.9037,
            longitude = 89.7269,
            rating = 4.8,
            wikiTitle = "Gasa_Dzong",
            commonsQuery = "Gasa Dzong Bhutan northern mountains"
        ),
        TouristPlace(
            id = "bt_laya_highland_village",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "bt_gasa",
            name = LocalizedText("Laya Highland Village", "लाया उच्च-हिमालयी ग्राम"),
            region = LocalizedText("Laya, Gasa District", "लाया, गासा जिला"),
            tagline = LocalizedText(
                "Bhutan's highest permanent settlement at 3,850 meters guarded by soaring Masang Kang peaks",
                "3,850 मीटर की ऊँचाई पर भूटान का सबसे ऊँचा स्थायी गाँव और याक संस्कृति की अद्भुत भूमि"
            ),
            overview = LocalizedText(
                "Perched at an exhilarating 3,850 meters beneath towering glaciated walls of Mount Masang Kang and Tsenda Kang, Laya is Bhutan's highest year-round mountain village. Framed by stone houses, fluttering white prayer flags, and grazing herds of shaggy black yaks, the alpine valley glows with crystalline Himalayan air.\n\n" +
                    "Home to the distinctive Layap indigenous highland people—instantly recognized by finely woven black yak-hair tunics and pointed conical bamboo hats studded with silver and turquoise—Laya radiates untouched nomadic warmth.",
                "मासांग कांग और त्सेंदा कांग की बर्फीली चोटियों के नीचे 3,850 मीटर की ऊँचाई पर बसा 'लाया' भूटान का सबसे ऊँचा स्थायी पर्वतीय गाँव है। पत्थर के घरों, फहराते सफेद प्रार्थना ध्वजों और चरते याक झुंडों से सजी यह घाटी शुद्ध हिमालयी सौंदर्य का प्रतीक है।\n\n" +
                    "यहाँ के मूल निवासी 'लायप' लोग अपनी काले याक-ऊन की पोशाक और चाँदी-फ़िरोज़ा जड़ित शंकुनुमा बांस की टोपियों के लिए प्रसिद्ध हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Settled centuries ago by hardy Tibetan-origin yak pastoralists along ancient trans-Himalayan routes, Laya also marks the historic gateway where Zhabdrung Ngawang Namgyal entered Bhutan in 1616 CE, commemorated by sacred hillside chortens.",
                "सदियों पहले याक पशुपालकों द्वारा बसे इस गाँव से ही 1616 ई. में भूटान के संस्थापक ज़बद्रुंग नगावांग नामग्याल ने भूटान में प्रवेश किया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every October, Laya bursts into joyous life during the Royal Highland Festival—celebrating yak beauty pageants, mastiff shows, traditional horse races, and alpine athletics beneath crystal autumn skies.",
                "प्रतिवर्ष अक्टूबर में आयोजित 'रॉयल हाईलैंड फेस्टिवल' में याक प्रतियोगिताएँ, पारंपरिक घुड़दौड़ और लोक नृत्य भव्य आकर्षण होते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Trek smoothly in one day along the scenic stone trail from Koina road-head up to Laya.\n• Acclimatize well in Gasa before ascending above 3,800 meters and carry warm windproof layers.\n• Visit during the October Royal Highland Festival for unmatched cultural immersion.",
                "• कोइना सड़क मार्ग से एक दिन की सुंदर पैदल यात्रा करके लाया गाँव पहुँचें।\n• 3,800 मीटर से अधिक ऊँचाई पर जाने से पहले गासा में शरीर को अनुकूलित करें और गर्म कपड़े रखें।\n• अक्टूबर में होने वाला 'रॉयल हाईलैंड फेस्टिवल' अद्वितीय सांस्कृतिक अनुभव देता है।"
            ),
            bestTimeToVisit = LocalizedText("April to June & September to November", "अप्रैल से जून तथा सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("No railways in Bhutan; connect overland via Punakha and Gasa.", "भूटान में रेल नहीं; पुनाखा व गासा होकर सड़क और ट्रेक मार्ग।"),
                flight = LocalizedText("Paro International Airport (~5.5 hours drive to Koina trailhead via Gasa, followed by a 4–6 hour hike).", "पारो हवाई अड्डे से गासा होते हुए कोइना तक वाहन मार्ग और आगे 4-6 घंटे की सुंदर पदयात्रा।"),
                bus = LocalizedText("Hired 4WD vehicles run from Punakha past Gasa to Koina bridge, starting point for Laya trek.", "पुनाखा से गासा होते हुए कोइना पुल तक जीप उपलब्ध होती है, जहाँ से पैदल मार्ग प्रारंभ होता है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Masang Kang Glacier Viewpoints (10 km north)", "मासांग कांग ग्लेशियर व्यूपॉइंट (10 किमी उत्तर)"),
                LocalizedText("Gasa Dzong & Hot Springs (32 km south)", "गासा ज़ोंग व गर्म जल कुंड (32 किमी दक्षिण)"),
                LocalizedText("Takila / Sinche La Alpine Pass Trail", "सिनचे ला अल्पाइन दर्रा मार्ग")
            ),
            latitude = 28.0592,
            longitude = 89.6797,
            rating = 4.9,
            wikiTitle = "Laya,_Bhutan",
            commonsQuery = "Laya Village Gasa Bhutan highlands"
        ),

        // ================= SOUTHERN & EASTERN BHUTAN (bt_southern_eastern) =================
        TouristPlace(
            id = "bt_trashigang_dzong",
            country = Country.BHUTAN,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "bt_southern_eastern",
            name = LocalizedText("Trashigang Dzong (Fortress of Auspicious Hill)", "त्राशीगांग ज़ोंग (शुभ पहाड़ी का दुर्ग)"),
            region = LocalizedText("Trashigang, Eastern Bhutan", "त्राशीगांग, पूर्वी भूटान"),
            tagline = LocalizedText(
                "17th-century eastern cliffside citadel crowning a towering spur above the Drangme Chhu gorge",
                "द्रांगमे छू नदी की गहरी घाटी के ऊपर खड़ी चट्टान पर बसा 17वीं सदी का पूर्वी भूटान का सबसे बड़ा दुर्ग"
            ),
            overview = LocalizedText(
                "Dramatically poised on a narrow rocky precipice plunging sheer on three sides down to the rushing Gamri and Drangme Chhu rivers, Trashigang Dzong commands the cultural crossroads of Eastern Bhutan. Protected from its hillside entrance solely by a single stone causeway, this monumental fortress-monastery gazes out across sweeping valleys stretching toward Tawang and Merak-Sakteng.\n\n" +
                    "Inside its sunlit courtyards, monks chant beside richly painted temples while Brokpa yak-herding tribes descend in distinctive red jackets and five-tailed felt hats to barter highland butter and cheese.",
                "तीन ओर से गामरी और द्रांगमे छू नदियों की गहरी खाई से घिरे एक संकीर्ण चट्टानी शिखर पर खड़ा त्राशीगांग ज़ोंग पूर्वी भूटान का प्रमुख ऐतिहासिक व सांस्कृतिक केंद्र है। पहाड़ी की ओर से केवल एक ही प्रवेश मार्ग वाला यह विशाल दुर्ग-मठ मेरक-साकतेंग की घाटियों पर नजर रखता है।\n\n" +
                    "इसके धूप से सजे प्रांगण में भिक्षुओं के मंत्रोच्चार के साथ पारंपरिक लाल जैकेट और अनोखी टोपी पहने 'ब्रोकपा' पशुपालक समुदाय के लोगों को देखना बेहद रोचक होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Built in 1659 CE by Trongsa Penlop Minjur Tenpa to consolidate eastern Bhutanese principalities and defend against Tibetan incursions, Trashigang Dzong became the eastern seat of Bhutan's administrative governance and still houses the region's supreme monastic body.",
                "1659 ई. में ट्रोंगसा पेनलोप मिंजुर तेनपा द्वारा पूर्वी भूटान के एकीकरण और सुरक्षा हेतु निर्मित त्राशीगांग ज़ोंग आज भी पूर्वी क्षेत्र के मुख्य प्रशासनिक व मठ केंद्र के रूप में कार्यरत है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Trashigang hosts the vibrant winter Trashigang Tshechu festival and welcomes travelers venturing onward to remote Brokpa villages in Merak and Sakteng.",
                "आज शीतकाल में आयोजित 'त्राशीगांग त्सेचु' उत्सव और मेरक-साकतेंग के ब्रोकपा गाँवों की यात्रा इसे पूर्वी भूटान का प्रमुख आकर्षण बनाती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Gaze at the dramatic three-sided cliff drop from the lower highway curve approaching the town.\n• Spot highland Brokpa visitors in Trashigang market wearing unique spider-legged rain-shedding hats.\n• Pair seamlessly with scenic excursions to Rangjung Monastery and Radhi silk-weaving villages.",
                "• कस्बे की ओर आते निचले राजमार्ग मोड़ से तीन ओर खाई से घिरे ज़ोंग का शानदार नजारा देखें।\n• बाज़ार में अपनी विशिष्ट काले रंग की टोपी पहने ब्रोकपा पर्वतीय जनजाति के लोगों से मिलें।\n• पास ही रंगजुंग मठ और राधी रेशम बुनाई गाँव की सैर अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest Indian railhead is Rangia / Guwahati in Assam, connecting via Samdrup Jongkhar border.", "असम के रंगिया / गुवाहाटी रेलवे स्टेशन से समद्रुप जोंगखार सीमा द्वारा सड़क पहुँच।"),
                flight = LocalizedText("Yonphula Domestic Airport (30 km south) connects with Paro, or Guwahati Airport overland.", "योंफुला घरेलू हवाई अड्डा (30 किमी दक्षिण) पारो से जुड़ा है।"),
                bus = LocalizedText("Coaches and taxis operate from Samdrup Jongkhar (180 km south) and Mongar along the Eastern Highway.", "समद्रुप जोंगखार (180 किमी) और मोंगर से पूर्वी राजमार्ग द्वारा बसें व टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rangjung Woesel Choeling Monastery (16 km)", "रंगजुंग वोएसेल चोलिंग मठ (16 किमी)"),
                LocalizedText("Radhi Silk Weaving Village (18 km)", "राधी रेशम बुनाई गाँव (18 किमी)"),
                LocalizedText("Merak & Sakteng Alpine Sanctuary (35 km)", "मेरक व साकतेंग अभयारण्य (35 किमी)")
            ),
            latitude = 27.3331,
            longitude = 91.5542,
            rating = 4.7,
            wikiTitle = "Trashigang_Dzong",
            commonsQuery = "Trashigang Dzong Eastern Bhutan"
        ),
        TouristPlace(
            id = "bt_chorten_kora_trashiyangtse",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "bt_southern_eastern",
            name = LocalizedText("Chorten Kora, Trashiyangtse", "चोर्टेन कोरा स्तूप, त्राशीयांगत्से"),
            region = LocalizedText("Trashiyangtse, Eastern Bhutan", "त्राशीयांगत्से, पूर्वी भूटान"),
            tagline = LocalizedText(
                "18th-century white dome stupa modeled directly after Nepal's iconic Boudhanath",
                "नेपाल के विश्वप्रसिद्ध बौद्धनाथ स्तूप की शैली पर 18वीं सदी में निर्मित पावन श्वेत स्तूप"
            ),
            overview = LocalizedText(
                "Standing peacefully beside the sparkling Kulong Chhu river in scenic Trashiyangtse valley, Chorten Kora instantly enchants visitors with its unmistakable resemblance to Kathmandu's Boudhanath Stupa—a gleaming white stepped dome crowned by gentle all-seeing eyes and a golden spire. Encircled by spinning prayer wheels and tranquil mountain slopes, it radiates profound Himalayan serenity.\n\n" +
                    "Its tranquil surroundings neighbor the Institute for Zorig Chusum, where young eastern Bhutanese artisans master sacred wood-turning, thangka painting, and traditional bamboo crafts.",
                "त्राशीयांगत्से की शांत घाटी में कुलोंग छू नदी के किनारे स्थित 'चोर्टेन कोरा' स्तूप अपनी बनावट में काठमांडू के प्रसिद्ध बौद्धनाथ स्तूप जैसा दिखाई देता है। विशाल श्वेत गुंबद, शांतिपूर्ण आँखों के चिह्न और स्वर्ण शिखर इसे पूर्वी भूटान का पावन केंद्र बनाते हैं।\n\n" +
                    "पास ही स्थित पारंपरिक कला संस्थान (ज़ोरिग चुसुम) में युवा शिल्पकार काष्ठ कला और थंगका चित्रकला की साधना करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed over twelve years between 1740 and 1752 CE by Lama Ngawang Lodroe—nephew of Zhabdrung Ngawang Namgyal—after carving a miniature model out of a radish on returning from Nepal, Chorten Kora was erected to subdue a troublesome local spirit and honors an eight-year-old Dakini princess from neighboring Tawang.",
                "1740 से 1752 ई. के बीच लामा नगावांग लोड्रो ने नेपाल के बौद्धनाथ की तर्ज पर (कहा जाता है कि उन्होंने मूली पर इसका प्रतिरूप तराश कर) बारह वर्षों में इस पावन स्तूप का निर्माण कराया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Twice every lunar spring (Dakpa Kora and Drukpa Kora), thousands of Buddhist pilgrims from Arunachal Pradesh's Tawang-Monpa valleys and all across Bhutan gather to circumambulate the stupa day and night with rhythmic prayers.",
                "प्रतिवर्ष वसंत ऋतु में डाकप कोरा और ड्रुकपा कोरा पर्वों के दौरान अरुणाचल प्रदेश (तवांग) और पूरे भूटान से हजारों श्रद्धालु दिन-रात इस स्तूप की परिक्रमा करने आते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Circumambulate clockwise while spinning the prayer wheels circling Chorten Kora's base.\n• Visit the nearby Trashiyangtse Institute for Zorig Chusum to watch traditional wooden bowl carving (dapa).\n• Pair with Rigsum Goenpa ridge viewpoint overlooking the entire valley.",
                "• स्तूप के आधार पर लगे प्रार्थना चक्रों को घुमाते हुए दक्षिणावर्त (घड़ी की दिशा में) परिक्रमा करें।\n• पास के ज़ोरिग चुसुम कला विद्यालय में पारंपरिक लकड़ी के कटोरे (दापा) और चित्रकला निर्माण देखें।\n• घाटी के विहंगम दृश्य के लिए रिगसुम गोएनपा पहाड़ी पर जाएँ।"
            ),
            bestTimeToVisit = LocalizedText("October to April (March Kora festivals are unforgettable)", "अक्टूबर से अप्रैल (मार्च का कोरा उत्सव विशेष होता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Approach via Guwahati/Rangia in Assam through Samdrup Jongkhar and Trashigang.", "असम सीमा से समद्रुप जोंगखार और त्राशीगांग होते हुए सड़क मार्ग।"),
                flight = LocalizedText("Yonphula Domestic Airport (78 km south) via Paro.", "योंफुला घरेलू हवाई अड्डा (78 किमी दक्षिण)।"),
                bus = LocalizedText("1.5-hour scenic drive north along the Kulong Chhu gorge from Trashigang (48 km).", "त्राशीगांग (48 किमी) से कुलोंग छू घाटी के सुंदर मार्ग से लगभग 1.5 घंटे की यात्रा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Zorig Chusum Craft Institute (1.5 km)", "ज़ोरिग चुसुम पारंपरिक कला संस्थान (1.5 किमी)"),
                LocalizedText("Bumdelling Black-Necked Crane Sanctuary (14 km)", "बुमडेलिंग सारस अभयारण्य (14 किमी)"),
                LocalizedText("Gom Kora Riverside Sacred Rock (24 km south)", "गोम कोरा पावन चट्टान (24 किमी दक्षिण)")
            ),
            latitude = 27.6114,
            longitude = 91.4981,
            rating = 4.8,
            wikiTitle = "Chorten_Kora",
            commonsQuery = "Chorten Kora Stupa Trashiyangtse Bhutan"
        )
    )
}
