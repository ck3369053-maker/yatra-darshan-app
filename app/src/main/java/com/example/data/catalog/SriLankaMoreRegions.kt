package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object SriLankaMoreRegions {
    val places: List<TouristPlace> = listOf(
        // ================= NORTHERN PROVINCE (lk_northern) =================
        TouristPlace(
            id = "lk_jaffna_fort",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "lk_northern",
            name = LocalizedText("Jaffna Dutch Fort", "जाफना डच किला"),
            region = LocalizedText("Jaffna, Northern Province", "जाफना, उत्तरी प्रांत"),
            tagline = LocalizedText(
                "Star-shaped coral-stone coastal bastion overlooking Jaffna Lagoon",
                "जाफना लैगून के तट पर स्थित तारकीय आकार का विशाल प्रवाल-पाषाण दुर्ग"
            ),
            overview = LocalizedText(
                "Stretching gracefully across the shimmering northern edge of Jaffna Lagoon, Jaffna Fort is one of Sri Lanka's grandest surviving European colonial coastal fortresses. Constructed from pale fossilized coral stone arranged in a dramatic pentagon of arrow-shaped bastions ringed by wide water moats, its elevated grass ramparts welcome sweeping ocean breezes and golden sunsets over fishing boats.\n\n" +
                    "Inside the vast quadrangle stand restored historic governor vaults, the Queen's House ruins, and tranquil shaded sea-walks opening directly into Jaffna's warm Tamil hospitality.",
                "जाफना लैगून के उत्तरी तट पर फैला जाफना किला श्रीलंका के सबसे विशाल और सुंदर तटीय दुर्गों में से एक है। मूंगे के पत्थरों से पंचभुज तारे के आकार में बने इस किले की मोटी प्राचीरें और चौड़ी खाइयाँ अद्भुत स्थापत्य कौशल दिखाती हैं।\n\n" +
                    "इसकी हरियाली भरी प्राचीर से लैगून में तैरती नौकाओं और डूबते सूर्य का दृश्य अत्यंत शांत व मनमोहक प्रतीत होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally built by the Portuguese in 1618 CE after capturing the Jaffna Kingdom, the fortress was seized and dramatically rebuilt in 1680 by the Dutch East India Company into its present grand star-shaped design using coral masonry, before passing to British control in 1795 and undergoing meticulous heritage restoration since 2010.",
                "1618 ई. में पुर्तगालियों द्वारा निर्मित इस किले को 1680 में डच ईस्ट इंडिया कंपनी ने आधुनिक तारे के आकार में पुनर्निर्मित किया, जिसके बाद 1795 में यह ब्रिटिश नियंत्रण में आया और आधुनिक काल में इसका सुंदर संरक्षण किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Jaffna Fort thrives as a peaceful public promenade where local families fly kites, stroll past centuries-old coral walls, and admire revitalized northern Sri Lankan life.",
                "आज जाफना किला स्थानीय परिवारों और पर्यटकों के लिए शांत समुद्री सैरगाह, पतंगबाजी और उत्तरी श्रीलंका की जीवंत संस्कृति को देखने का प्रमुख स्थल है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk along the southern seaward ramparts around 5:15 PM for glowing lagoon sunset panoramas.\n• Inspect the thick fossilized coral blocks embedded across the outer Dutch bastions.\n• Combine easily with nearby Jaffna Public Library and colourful Jaffna Market.",
                "• शाम 5 बजे के आसपास दक्षिणी समुद्री प्राचीर पर टहलते हुए लैगून में सूर्यास्त निहारें।\n• दीवारों में प्रयुक्त जीवाश्म प्रवाल पत्थरों की अनूठी बनावट को करीब से देखें।\n• पास ही स्थित प्रसिद्ध जाफना पब्लिक लाइब्रेरी और स्थानीय बाज़ार की सैर करें।"
            ),
            bestTimeToVisit = LocalizedText("January to September", "जनवरी से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Jaffna Railway Station (1.5 km) connects via the scenic Yal Devi express line from Colombo Fort.", "जाफना रेलवे स्टेशन (1.5 किमी) कोलंबो से प्रसिद्ध 'याल देवी' एक्सप्रेस ट्रेन द्वारा जुड़ा है।"),
                flight = LocalizedText("Jaffna International Airport, Palaly (19 km).", "जाफना अंतरराष्ट्रीय हवाई अड्डा, पलाली (19 किमी)।"),
                bus = LocalizedText("Direct express and AC coaches ply A9 Highway from Colombo, Kandy, and Anuradhapura.", "कोलंबो, कैंडी और अनुराधापुरा से A9 राजमार्ग द्वारा नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jaffna Public Library (600 m)", "जाफना पब्लिक लाइब्रेरी (600 मीटर)"),
                LocalizedText("Nallur Kandaswamy Kovil (3 km)", "नल्लूर कंदस्वामी कोविल (3 किमी)"),
                LocalizedText("Nagadipa / Nainativu Island Ferry (38 km)", "नैनतिवु / नागद्वीप नौका केंद्र (38 किमी)")
            ),
            latitude = 9.6622,
            longitude = 80.0085,
            rating = 4.7,
            wikiTitle = "Jaffna_Fort",
            commonsQuery = "Jaffna Fort Sri Lanka ramparts"
        ),
        TouristPlace(
            id = "lk_nallur_kandaswamy",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "lk_northern",
            name = LocalizedText("Nallur Kandaswamy Kovil", "नल्लूर कंदस्वामी कोविल, जाफना"),
            region = LocalizedText("Nallur, Jaffna, Northern Province", "नल्लूर, जाफना, उत्तरी प्रांत"),
            tagline = LocalizedText(
                "Soaring golden-ochre Dravidian gopuram temple standing as the spiritual heart of Jaffna",
                "स्वर्णिम-गेरुआ द्रविड़ गोपुरम वाला जाफना का सबसे भव्य और पावन हिंदू आध्यात्मिक धाम"
            ),
            overview = LocalizedText(
                "Rising radiantly in red-and-white striped walls topped by a soaring nine-story golden-ochre gopuram, Nallur Kandaswamy Kovil is Sri Lanka's grandest and most revered Hindu temple. Dedicated to Lord Murugan (Skanda), its immaculate granite courtyards, shimmering brass lamp towers, and four towering cardinal gateways immerse every visitor in timeless Tamil Saivite devotion.\n\n" +
                    "Resounding every evening with hypnotic nadaswaram flutes and thavil drums during daily puja rituals, the sanctuary exemplifies purity, discipline, and vibrant cultural heritage.",
                "लाल-सफेद धारियों वाली भव्य दीवारों और नौ मंजिला स्वर्ण-आभा वाले गोपुरम से सुशोभित नल्लूर कंदस्वामी कोविल श्रीलंका का सबसे विशाल और पूजनीय हिंदू मंदिर है। भगवान मुरुगन (कार्तिकेय) को समर्पित इसके स्वच्छ प्रांगण, पीतल के दीपस्तंभ और चार भव्य प्रवेश द्वार अद्भुत आध्यात्मिक ऊर्जा बिखेरते हैं।\n\n" +
                    "प्रतिदिन सायंकाल नादस्वरम और थविल वाद्ययंत्रों की मंगल ध्वनि के बीच होने वाली पूजा दर्शनीय होती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally founded in 948 CE and rebuilt royally in the 15th century by Prince Sapumal when Nallur served as the historic capital of the Jaffna Kingdom, the ancient temple was destroyed during Portuguese rule in 1621 before being reconstructed in its present revered form in 1734 CE.",
                "मूलतः 948 ई. में स्थापित और 15वीं सदी में जाफना साम्राज्य की राजधानी में पुनर्निर्मित इस मंदिर के 1621 में नष्ट होने के बाद 1734 ई. में वर्तमान पावन स्थान पर इसका भव्य पुनरुद्धार हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every August, the magnificent 25-day Nallur Festival transforms Jaffna into an ocean of saffron devotion—featuring ornate silver chariot processions, kavadi dances, and classical Carnatic concerts uniting hundreds of thousands.",
                "प्रतिवर्ष अगस्त में 25 दिनों तक चलने वाले विश्वप्रसिद्ध 'नल्लूर महोत्सव' में भव्य रथ यात्रा, कावड़ी नृत्य और लाखों श्रद्धालुओं का भक्ति सागर उमड़ता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Time your visit with the morning or 5:00 PM golden-hour puja when nadaswaram music fills the halls.\n• Observe temple dress etiquette: men are traditionally requested to enter the inner hall bare-chested, while women wear modest attire covering shoulders and knees.\n• Walk out into Nallur's quiet heritage lanes afterward for authentic Jaffna vegetarian snacks or famous Rio ice cream.",
                "• सुबह या शाम 5 बजे की पूजा के समय जाएँ जब नादस्वरम संगीत वातावरण को दिव्य बना देता है।\n• मंदिर के पारंपरिक नियमों का सम्मान करते हुए शालीन वस्त्र धारण करें (मुख्य गर्भगृह में पुरुष पारंपरिक रूप से ऊपरी वस्त्र उतारते हैं)।\n• दर्शन के बाद नल्लूर की शांत गलियों में जाफना के पारंपरिक स्वाद का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("Year-round (July–August Nallur Festival is extraordinary)", "साल भर (जुलाई-अगस्त नल्लूर महोत्सव अद्वितीय होता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Jaffna Railway Station (2.5 km).", "जाफना रेलवे स्टेशन (2.5 किमी)।"),
                flight = LocalizedText("Jaffna International Airport, Palaly (17 km).", "जाफना हवाई अड्डा, पलाली (17 किमी)।"),
                bus = LocalizedText("Short 10-minute tuk-tuk or municipal bus ride east from Jaffna city centre.", "जाफना शहर केंद्र से मात्र 10 मिनट की दूरी पर।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sangiliyan Statue & Palace Ruin Arch (400 m)", "संगिलियन प्रतिमा व महल द्वार (400 मीटर)"),
                LocalizedText("Jaffna Archaeological Museum (500 m)", "जाफना पुरातत्व संग्रहालय (500 मीटर)"),
                LocalizedText("Jaffna Dutch Fort (3 km)", "जाफना डच किला (3 किमी)")
            ),
            latitude = 9.6744,
            longitude = 80.0294,
            rating = 4.9,
            wikiTitle = "Nallur_Kandaswamy_temple",
            commonsQuery = "Nallur Kandaswamy Kovil Jaffna Sri Lanka"
        ),
        TouristPlace(
            id = "lk_casuarina_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            stateId = "lk_northern",
            name = LocalizedText("Casuarina Beach, Karainagar", "कैसुआरीना बीच, करईनगर"),
            region = LocalizedText("Karainagar Island, Jaffna", "करईनगर द्वीप, जाफना"),
            tagline = LocalizedText(
                "Whispering casuarina pines bordering northern Sri Lanka's calmest knee-deep turquoise bay",
                "हवा में झूमते कैसुआरीना वृक्षों से घिरा उत्तरी श्रीलंका का अत्यंत शांत व उथला नीला समुद्र तट"
            ),
            overview = LocalizedText(
                "Gracing the serene western tip of Karainagar Island just northwest of Jaffna across picturesque ocean causeways, Casuarina Beach earns universal affection as northern Sri Lanka's finest sandy beach. Named after the graceful casuarina pine groves whispering along its clean white shoreline, the crescent bay features remarkably shallow, crystal-clear waters where swimmers can wade hundreds of meters outward across flat golden sand.\n\n" +
                    "With gentle surf and unspoiled rural stillness, Casuarina glows magically as sunset dyes the Palk Strait crimson.",
                "जाफना से समुद्री पुलों द्वारा जुड़े करईनगर द्वीप के शांत पश्चिमी तट पर स्थित कैसुआरीना बीच उत्तरी श्रीलंका का सबसे खूबसूरत रेतीला समुद्र तट माना जाता है। किनारे पर हवा में झूमते कैसुआरीना पेड़ों के नाम पर प्रसिद्ध इस तट का पानी इतना शांत व उथला है कि सैकड़ों मीटर अंदर तक सुरक्षित रूप से चला जा सकता है।\n\n" +
                    "बिना तेज लहरों वाला यह शांत तट पाल्क जलडमरूमध्य के सुनहरे सूर्यास्त के लिए बेहद मनमोहक है।"
            ),
            historyAndOrigin = LocalizedText(
                "Facing ancient seafaring corridors between northern Sri Lanka and South India—guarded offshore by historic Portuguese/Dutch sea Fort Hammenhiel perched on a tiny rock island nearby—Karainagar remained largely sheltered before opening cleanly via upgraded island causeways after 2009.",
                "उत्तरी श्रीलंका और दक्षिण भारत के प्राचीन समुद्री मार्ग के सामने स्थित करईनगर द्वीप के निकट प्रसिद्ध समुद्री किला 'फोर्ट हैमेनहील' भी स्थित है। 2009 के बाद बेहतर सेतु संपर्क से यह शांत तट सबके लिए सुलभ हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today families picnic beneath shaded casuarina trees, savor fresh palmyra toddy and sweet jaggery along island roads, and gaze out toward historic Fort Hammenhiel guarding the nearby channel.",
                "आज परिवार कैसुआरीना पेड़ों की छाया में विश्राम करते हैं, ताड़ (पामीरा) से बने स्थानीय उत्पादों का स्वाद लेते हैं और सामने स्थित समुद्री किले का दृश्य निहारते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive late afternoon to enjoy calm wading in warm turquoise shallows followed by golden sunset.\n• Pause along the scenic Ponnalai Causeway connecting the mainland to Karainagar for flamingo and lagoon birdwatching.\n• Taste seasonal palmyra fruit treats (panampalam / odiyal) along rural Karainagar roadside stalls.",
                "• दोपहर बाद पहुँचें ताकि शांत उथले नीले पानी में आनंद लेने के बाद शानदार सूर्यास्त देख सकें।\n• करईनगर को जोड़ने वाले पोन्नालाई कॉजवे पर फ्लेमिंगो व लैगून पक्षियों का अवलोकन करें।\n• रास्ते में जाफना के प्रसिद्ध पामीरा ताड़ से बने पारंपरिक व्यंजनों का स्वाद चखें।"
            ),
            bestTimeToVisit = LocalizedText("January to September", "जनवरी से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Jaffna Railway Station (22 km) via Ponnalai Causeway.", "जाफना रेलवे स्टेशन (22 किमी) पोन्नालाई कॉजवे होकर।"),
                flight = LocalizedText("Jaffna International Airport, Palaly (28 km).", "जाफना हवाई अड्डा, पलाली (28 किमी)।"),
                bus = LocalizedText("Regular CTB buses and tuk-tuks run 35 minutes from Jaffna Central Bus Stand across Karainagar Causeway.", "जाफना बस स्टैंड से करईनगर कॉजवे होकर नियमित बसें व टुक-टुक चलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Fort Hammenhiel Sea Fortress View (4 km)", "फोर्ट हैमेनहील समुद्री किला (4 किमी)"),
                LocalizedText("Keerimalai Sacred Freshwater Spring (14 km)", "कीरीमलाई पावन मीठा जल स्रोत (14 किमी)"),
                LocalizedText("Jaffna Dutch Fort (22 km)", "जाफना डच किला (22 किमी)")
            ),
            latitude = 9.7611,
            longitude = 79.8836,
            rating = 4.7,
            wikiTitle = "Casuarina_Beach,_Sri_Lanka",
            commonsQuery = "Casuarina Beach Karainagar Jaffna Sri Lanka"
        ),

        // ================= NORTH WESTERN PROVINCE (lk_north_western) =================
        TouristPlace(
            id = "lk_wilpattu_park",
            country = Country.SRI_LANKA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "lk_north_western",
            name = LocalizedText("Wilpattu National Park", "विलपट्टु राष्ट्रीय उद्यान"),
            region = LocalizedText("Puttalam / Anuradhapura border, North Western Province", "पुट्टलम सीमा, उत्तर पश्चिमी प्रांत"),
            tagline = LocalizedText(
                "Sri Lanka's largest and oldest wilderness famed for hidden villu lakes and elusive leopards",
                "प्राकृतिक 'विल्लु' झीलों और जंगली तेंदुओं के लिए प्रसिद्ध श्रीलंका का सबसे बड़ा व प्राचीन राष्ट्रीय उद्यान"
            ),
            overview = LocalizedText(
                "Covering over 1,300 square kilometers of ancient dry-zone monsoon forest along Sri Lanka's quiet northwest, Wilpattu National Park is the island's largest and oldest national park. Its defining magic lies in dozens of 'villus'—natural sand-rimmed rainwater lakes shimmering like hidden forest mirrors where spotted deer, mugger crocodiles, wild elephants, and sloth bears gather quietly to drink.\n\n" +
                    "Far less crowded than southern parks, Wilpattu offers unhurried safari drives through dappled forest glades renowned globally for serene sightings of the elusive Sri Lankan leopard.",
                "श्रीलंका के उत्तर-पश्चिम में 1,300 वर्ग किमी से अधिक क्षेत्र में फैला विलपट्टु देश का सबसे बड़ा और सबसे पुराना राष्ट्रीय उद्यान है। इसकी अनूठी पहचान दर्जनों प्राकृतिक 'विल्लु' झीलें हैं—रेतीले किनारों वाली शांत वर्षा-जल झीलें, जहाँ चीतल, हाथी, स्लॉथ भालू और मगरमच्छ पानी पीने आते हैं।\n\n" +
                    "दक्षिणी उद्यानों की तुलना में शांत इस जंगल में श्रीलंकाई तेंदुए को करीब से देखने का अवसर अद्वितीय होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Meaning 'Land of Natural Lakes' in Sinhala, Wilpattu also harbors sacred archaeological legends around Kudiramalai Point—associated with Queen Kuveni and Prince Vijaya's ancient landing in 543 BCE—before earning protected sanctuary status in 1905 and National Park designation in 1938.",
                "सिंहली में 'प्राकृतिक झीलों की भूमि' कहलाने वाले विलपट्टु का क्षेत्र प्राचीन किंवदंतियों में 543 ईसा पूर्व की ऐतिहासिक कथाओं से जुड़ा है। 1905 में अभयारण्य बनने के बाद 1938 में इसे राष्ट्रीय उद्यान घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today safari jeeps enter smoothly via Hunuwilagama main gate, guiding wildlife photographers quietly around Kumbuk-lined villus while supporting sustainable community conservation across Puttalam and Anuradhapura.",
                "आज हुनूविलागामा प्रवेश द्वार से सफारी जीपें प्रकृति प्रेमियों को शांत विल्लु झीलों तक ले जाती हैं, जिससे स्थानीय समुदाय आधारित वन्यजीव संरक्षण को बल मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Choose a full-day dawn-to-dusk 4x4 safari to explore deeper interior villus where leopards bask on warm tracks.\n• Watch closely along sandy lakeside clearings for Sri Lankan sloth bears and painted storks.\n• Easily paired with Anuradhapura Sacred City just 35 km east.",
                "• तेंदुओं और शांत अंदरूनी झीलों को देखने के लिए सुबह से शाम तक की पूर्ण-दिवस सफारी चुनें।\n• रेतीली पगडंडियों और झील किनारों पर स्लॉथ भालू और रंगीन पक्षियों का ध्यान से अवलोकन करें।\n• मात्र 35 किमी दूर स्थित अनुराधापुरा पावन नगरी को इसी यात्रा में जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("February to October (May–September dry season brings animals to villus)", "फरवरी से अक्टूबर (मई-सितंबर में झीलों पर सर्वाधिक वन्यजीव दिखते हैं)"),
            howToReach = HowToReach(
                train = LocalizedText("Anuradhapura Railway Station (38 km east of Hunuwilagama Park Gate).", "अनुराधापुरा रेलवे स्टेशन (पार्क गेट से 38 किमी पूर्व)।"),
                flight = LocalizedText("Bandaranaike International Airport, Colombo (155 km south via Puttalam).", "बंदरानायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (155 किमी दक्षिण)।"),
                bus = LocalizedText("Buses along the Puttalam–Anuradhapura A12 road pass directly near Hunuwilagama entrance.", "पुट्टलम-अनुराधापुरा A12 राजमार्ग की बसें मुख्य प्रवेश द्वार के पास रुकती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Anuradhapura Ancient Sacred City (35 km)", "अनुराधापुरा प्राचीन नगरी (35 किमी)"),
                LocalizedText("Kalpitiya Peninsula & Lagoon (65 km southwest)", "कलपिटिया प्रायद्वीप व लैगून (65 किमी)"),
                LocalizedText("Kudiramalai Point Coastal Cliffs (inside west sector)", "कुदिरमलाई तटीय चट्टानें")
            ),
            latitude = 8.4590,
            longitude = 80.0258,
            rating = 4.9,
            wikiTitle = "Wilpattu_National_Park",
            commonsQuery = "Wilpattu National Park villu leopard Sri Lanka"
        ),
        TouristPlace(
            id = "lk_yapahuwa_fortress",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "lk_north_western",
            name = LocalizedText("Yapahuwa Rock Fortress", "यापाहुवा चट्टानी दुर्ग"),
            region = LocalizedText("Kurunegala, North Western Province", "कुरुनेगाला, उत्तर पश्चिमी प्रांत"),
            tagline = LocalizedText(
                "13th-century medieval citadel famed for its soaring lion-guarded ceremonial stone staircase",
                "सिंहों की मूर्तियों से सजी भव्य खड़ी पत्थर की सीढ़ियों वाला 13वीं सदी का मध्यकालीन पर्वतीय दुर्ग"
            ),
            overview = LocalizedText(
                "Rising dramatically 90 meters sheer out of Kurunegala's verdant coconut plains like a miniature Sigiriya, Yapahuwa served briefly as Sri Lanka's glittering 13th-century royal capital. Approaching across double moats and fortified outer ramparts reveals Yapahuwa's crowning masterpiece: an extraordinarily steep ceremonial stone staircase soaring upward between finely chiseled granite lions, rhythmic dancers, and celestial guardian friezes.\n\n" +
                    "Climbing past the ornate Porch Portal atop the boulder rewards visitors with serene cave shrines, tranquil lotus ponds, and sweeping 360-degree views across peaceful North Western farmland.",
                "कुरुनेगाला के नारियल वनों और हरे मैदानों से 90 मीटर ऊपर सीधी खड़ी चट्टान पर स्थित यापाहुवा 13वीं सदी में थोड़े समय के लिए श्रीलंका की वैभवशाली राजधानी रहा। दोहरी खाइयों और परकोटे के बाद इसका मुख्य आकर्षण आता है—शेरों, नर्तकों और द्वारपालों की उत्कृष्ट नक्काशी से सजी अत्यंत खड़ी और भव्य पत्थर की सीढ़ियाँ।\n\n" +
                    "शीर्ष चट्टान पर पहुँचने पर प्राचीन गुफा मंदिर, कमल तालाब और चारों ओर के मैदानों का मनोरम दृश्य मिलता है।"
            ),
            historyAndOrigin = LocalizedText(
                "First fortified in the early 13th century by General Subha, Yapahuwa reached royal glory under King Bhuvanekabahu I (1272–1284 CE), who moved Sri Lanka's capital and the sacred Tooth Relic of the Buddha here for eleven years to guard it against South Indian Pandyan invasions—immortalizing the lion staircase later featured on Sri Lanka's 10-rupee banknote.",
                "13वीं सदी में सेनापति सुभ द्वारा सुरक्षित इस दुर्ग को राजा भुवनैकबाहु प्रथम (1272-1284 ई.) ने अपनी राजधानी बनाया और रक्षा हेतु भगवान बुद्ध के पावन दंत-अवशेष को यहाँ ग्यारह वर्षों तक रखा। इसकी सिंह-सीढ़ी श्रीलंका के मुद्रा नोट पर भी अंकित रही है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Yapahuwa enchants travelers seeking uncrowded heritage—combining peaceful hillside ascents with a thoughtful on-site museum housing medieval coins, Chinese celadon ceramics, and stone sculptures.",
                "आज भीड़भाड़ से दूर शांत ऐतिहासिक यात्रा के शौकीनों के लिए यापाहुवा एक छिपा हुआ रत्न है, जहाँ स्थल संग्रहालय में मध्यकालीन सिक्के और पाषाण कलाकृतियाँ देखी जा सकती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pause halfway up the monumental third stone staircase to admire the expressive granite lion sculptures.\n• Continue past the ornamental porch gateway right onto the flat boulder summit for breezy views.\n• Visit the adjacent Yapahuwa Archaeological Museum and ancient Rajamaha Vihara caves at the base.",
                "• प्रसिद्ध तीसरी पत्थर की सीढ़ी पर रुककर भव्य ग्रेनाइट सिंह मूर्तियों और नर्तकों की नक्काशी को बारीकी से देखें।\n• प्रवेश द्वार से ऊपर चट्टान के शिखर तक चढ़कर चारों ओर के शांत दृश्य का आनंद लें।\n• आधार पर स्थित पुरातत्व संग्रहालय और प्राचीन गुफा मंदिर का भ्रमण भी करें।"
            ),
            bestTimeToVisit = LocalizedText("January to September", "जनवरी से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Maho Junction Railway Station (4 km) on the Northern Colombo–Jaffna/Anuradhapura line.", "माहो जंक्शन रेलवे स्टेशन (4 किमी) कोलंबो-अनुराधापुरा रेलमार्ग पर स्थित है।"),
                flight = LocalizedText("Bandaranaike International Airport, Colombo (122 km).", "बंदरानायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (122 किमी)।"),
                bus = LocalizedText("Frequent buses connect Kurunegala (45 km) and Anuradhapura to Maho and Yapahuwa.", "कुरुनेगाला (45 किमी) और अनुराधापुरा से माहो व यापाहुवा के लिए नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Panduwasnuwara Ancient Ruins (42 km)", "पंडुवासनुवारा प्राचीन खंडहर (42 किमी)"),
                LocalizedText("Dambulla Cave Temple (55 km east)", "दांबुला गुफा मंदिर (55 किमी पूर्व)"),
                LocalizedText("Yapahuwa Museum (at site entrance)", "यापाहुवा पुरातत्व संग्रहालय (प्रवेश द्वार पर)")
            ),
            latitude = 7.8300,
            longitude = 80.3125,
            rating = 4.7,
            wikiTitle = "Yapahuwa",
            commonsQuery = "Yapahuwa Rock Fortress lion staircase Sri Lanka"
        ),
        TouristPlace(
            id = "lk_kalpitiya_lagoon",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            stateId = "lk_north_western",
            name = LocalizedText("Kalpitiya Peninsula & Lagoon", "कलपिटिया प्रायद्वीप और लैगून"),
            region = LocalizedText("Puttalam, North Western Province", "पुट्टलम, उत्तर पश्चिमी प्रांत"),
            tagline = LocalizedText(
                "Wild sandbar peninsula renowned for spinner dolphin pods, Bar Reef snorkeling, and kitesurfing",
                "स्पिनर डॉल्फिन के झुंडों, बार रीफ स्नॉर्कलिंग और काइटसर्फिंग के लिए प्रसिद्ध अनूठा रेतीला प्रायद्वीप"
            ),
            overview = LocalizedText(
                "Stretching like a slender golden finger between the Indian Ocean and calm Puttalam Lagoon, Kalpitiya is Sri Lanka's premier marine wilderness frontier. Out beyond its palm-lined sandbars and tranquil fishing villages, massive pods of hundreds of acrobatic spinner dolphins leap playfully alongside early morning boats from November through April.\n\n" +
                    "Inside the glassy lagoon, steady monsoon breezes turn Kalpitiya into South Asia's top kitesurfing haven, while offshore Bar Reef shelters vibrant coral gardens and seasonal blue whales.",
                "हिंद महासागर और शांत पुट्टलम लैगून के बीच एक पतली सुनहरी पट्टी की तरह फैला कलपिटिया श्रीलंका का प्रमुख समुद्री प्रकृति क्षेत्र है। नवंबर से अप्रैल के बीच यहाँ की सुबह की नाव यात्रा में सैकड़ों स्पिनर डॉल्फिन मछलियों को पानी से छलाँग लगाते देखना जादुई अनुभव होता है।\n\n" +
                    "शांत लैगून में तेज हवाओं के कारण यह दक्षिण एशिया का प्रमुख काइटसर्फिंग केंद्र है, और पास स्थित 'बार रीफ' रंगीन प्रवाल भित्तियों से भरा है।"
            ),
            historyAndOrigin = LocalizedText(
                "Anchored along ancient pearl and spice trade coves—evidenced by the well-preserved 17th-century Dutch Fort and historic Dutch Reformed Church in Kalpitiya town—the remote fourteen-island archipelago stayed largely untouched until sustainable marine eco-resorts highlighted its extraordinary cetacean biodiversity.",
                "प्राचीन मोती व मसाला व्यापार से जुड़े कलपिटिया में 17वीं सदी का डच किला और ऐतिहासिक चर्च आज भी सुरक्षित हैं। बाद में यहाँ के चौदह द्वीपों और डॉल्फिन आवास ने इसे विश्वप्रसिद्ध इको-पर्यटन केंद्र बना दिया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today travelers balance sunrise dolphin boat excursions and Bar Reef snorkeling with peaceful lagoon kayaking through mangroves, visiting St. Anne's Basilica at Talawila, and watching colorful kites fill the horizon.",
                "आज पर्यटक सुबह डॉल्फिन दर्शन और बार रीफ स्नॉर्कलिंग के बाद मैंग्रोव लैगून में कयाकिंग, तलविला चर्च दर्शन और रंग-बिरंगी काइटसर्फिंग का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take an early 6:30 AM boat safari from Kudawa beach for thrilling spinner dolphin sightings.\n• Explore the historic 1667 Dutch Fort & Church in Kalpitiya town and watch traditional catamarans launch.\n• Visit during May–September or December–March depending on whether you seek calmer snorkeling or breezy kitesurfing.",
                "• स्पिनर डॉल्फिन के विशाल झुंड देखने के लिए सुबह 6:30 बजे कुडवा बीच से नाव सफारी लें।\n• कलपिटिया कस्बे में 1667 ई. के ऐतिहासिक डच किले और चर्च का भ्रमण करें।\n• शांत स्नॉर्कलिंग के लिए नवंबर-अप्रैल और काइटसर्फिंग के लिए मई-सितंबर उत्तम है।"
            ),
            bestTimeToVisit = LocalizedText("November to April (marine/dolphins); May to September (kitesurfing wind)", "नवंबर से अप्रैल (डॉल्फिन); मई से सितंबर (काइटसर्फिंग)"),
            howToReach = HowToReach(
                train = LocalizedText("Puttalam Railway Station (40 km) or Palavi Station connecting from Colombo Fort.", "पुट्टलम रेलवे स्टेशन (40 किमी) कोलंबो से जुड़ा है।"),
                flight = LocalizedText("Bandaranaike International Airport, Colombo (140 km north via Negombo–Chilaw).", "बंदरानायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (140 किमी उत्तर)।"),
                bus = LocalizedText("Buses run regularly from Colombo and Puttalam up the coastal road to Kalpitiya.", "कोलंबो और पुट्टलम से कलपिटिया के लिए नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kalpitiya Dutch Fort (2 km)", "कलपिटिया डच किला (2 किमी)"),
                LocalizedText("Bar Reef Marine Sanctuary (offshore boat)", "बार रीफ समुद्री अभयारण्य"),
                LocalizedText("Wilpattu National Park (65 km northeast)", "विलपट्टु राष्ट्रीय उद्यान (65 किमी)")
            ),
            latitude = 8.2347,
            longitude = 79.7664,
            rating = 4.7,
            wikiTitle = "Kalpitiya",
            commonsQuery = "Kalpitiya Lagoon beach Sri Lanka"
        ),

        // ================= NORTH CENTRAL & EASTERN & SABARAGAMUWA EXTRAS =================
        TouristPlace(
            id = "lk_anuradhapura_sacred",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "lk_north_central",
            name = LocalizedText("Anuradhapura Sacred City", "अनुराधापुरा पावन प्राचीन नगरी"),
            region = LocalizedText("Anuradhapura, North Central Province", "अनुराधापुरा, उत्तर मध्य प्रांत"),
            tagline = LocalizedText(
                "UNESCO World Heritage ancient capital guarding the 2,300-year-old Jaya Sri Maha Bodhi tree",
                "2,300 वर्ष पुराने पावन 'जया श्री महाबोधि वृक्ष' और विशाल स्तूपों वाली यूनेस्को विश्व धरोहर प्राचीन नगरी"
            ),
            overview = LocalizedText(
                "Spanning a vast park-like sacred precinct dotted with towering sky-piercing white brick stupas, tranquil monasteries, and gleaming irrigation reservoirs, Anuradhapura is the spiritual cradle of Sri Lankan Buddhism. At its living heart flourishes the Jaya Sri Maha Bodhi—grown from a southern sapling of the very Bodhi tree in Bodh Gaya under which Siddhartha Gautama attained Enlightenment, making it the oldest historically documented tree on Earth.\n\n" +
                    "Cycling slowly past the colossal Ruwanwelisaya Dagoba, Abhayagiri ruins, Isurumuniya rock carvings, and Twin Ponds immerses travelers in two millennia of unbroken devotion.",
                "विशाल श्वेत ईंटों के स्तूपों, प्राचीन मठों और शांत सरोवरों से सजी अनुराधापुरा नगरी श्रीलंकाई बौद्ध धर्म का आध्यात्मिक केंद्र है। इसके हृदय में विश्व का सबसे पुराना ऐतिहासिक वृक्ष 'जया श्री महाबोधि' लहराता है, जिसे सम्राट अशोक की पुत्री संघमित्रा ने बोधगया के मूल बोधिवृक्ष की शाखा से यहाँ रोपा था।\n\n" +
                    "विशाल रुवानवेलिसाया महास्तूप, अभयगिरि, थूपारामया और ट्विन पॉन्ड्स के बीच साइकिल या पैदल सैर दो सहस्राब्दियों की जीवंत भक्ति का अनुभव कराती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Established as Sri Lanka's first major kingdom capital in the 4th century BCE by King Pandukabhaya and flourishing for over 1,300 years, Anuradhapura pioneered monumental hydraulic tanks (wewas) and soaring brick dagobas after Arahat Mahinda and Sanghamitta introduced Buddhism during the reign of King Devanampiya Tissa in the 3rd century BCE.",
                "चौथी शताब्दी ईसा पूर्व राजा पांडुकाभय द्वारा स्थापित और 1,300 वर्षों से अधिक राजधानी रहे अनुराधापुरा में तीसरी शताब्दी ईसा पूर्व अर्हत महिंद और संघमित्रा द्वारा बौद्ध धर्म के आगमन के बाद विशाल स्तूपों और सिंचाई जलाशयों का अद्वितीय निर्माण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Inscribed as a UNESCO World Heritage Site in 1982, Anuradhapura remains vibrantly alive—white-clad pilgrims offer lotus blossoms every evening around Ruwanwelisaya as golden lights illuminate the gigantic dome.",
                "1982 में यूनेस्को विश्व धरोहर घोषित अनुराधापुरा आज भी जीवंत तीर्थ है, जहाँ प्रतिदिन संध्या को श्वेत वस्त्रधारी श्रद्धालु कमल पुष्प अर्पित कर विशाल रुवानवेलिसाया स्तूप की वंदना करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Rent a bicycle early morning to explore the expansive Sacred City peacefully before midday warmth.\n• Offer quiet reverence beneath the ancient Jaya Sri Maha Bodhi tree and walk around Ruwanwelisaya at dusk.\n• Dress modestly covering shoulders and knees and remove footwear when stepping onto sacred stone terraces.",
                "• दोपहर की धूप से पहले सुबह के समय साइकिल द्वारा विशाल प्राचीन नगरी का आराम से भ्रमण करें।\n• पावन जया श्री महाबोधि वृक्ष और संध्या समय रोशनी से दमकते रुवानवेलिसाया स्तूप का दर्शन करें।\n• पावन स्तूप प्रांगण में कंधे व घुटने ढकने वाले शालीन वस्त्र पहनें और चप्पल बाहर उतारें।"
            ),
            bestTimeToVisit = LocalizedText("January to September", "जनवरी से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Anuradhapura Railway Station (2.5 km) connects directly via express trains from Colombo and Jaffna.", "अनुराधापुरा रेलवे स्टेशन (2.5 किमी) कोलंबो और जाफना से सीधी एक्सप्रेस ट्रेनों द्वारा जुड़ा है।"),
                flight = LocalizedText("Bandaranaike International Airport, Colombo (175 km) or Sigiriya domestic strip (72 km).", "बंदरानायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (175 किमी)।"),
                bus = LocalizedText("Major regional hub with continuous highway buses from Colombo, Kandy, and Dambulla.", "कोलंबो, कैंडी और दांबुला से निरंतर बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Mihintale Sacred Mountain (14 km east)", "मिहिंतले पावन पर्वत (14 किमी पूर्व)"),
                LocalizedText("Isurumuniya Rock Temple (2 km)", "इसुरुमुनिया चट्टानी मंदिर (2 किमी)"),
                LocalizedText("Wilpattu National Park (35 km west)", "विलपट्टु राष्ट्रीय उद्यान (35 किमी पश्चिम)")
            ),
            latitude = 8.3448,
            longitude = 80.3964,
            rating = 4.9,
            wikiTitle = "Anuradhapura",
            commonsQuery = "Ruwanwelisaya Anuradhapura Sacred City Sri Lanka"
        ),
        TouristPlace(
            id = "lk_mihintale_hill",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "lk_north_central",
            name = LocalizedText("Mihintale Sacred Mountain", "मिहिंतले पावन पर्वत"),
            region = LocalizedText("Mihintale, North Central Province", "मिहिंतले, उत्तर मध्य प्रांत"),
            tagline = LocalizedText(
                "1,840 ancient granite steps ascending the hilltop where Buddhism first took root in Sri Lanka",
                "1,840 प्राचीन ग्रेनाइट सीढ़ियों वाला पावन पर्वत जहाँ श्रीलंका में बौद्ध धर्म का प्रथम उपदेश हुआ"
            ),
            overview = LocalizedText(
                "Rising peacefully out of Anuradhapura's forest plains 14 kilometers east of the ancient capital, Mihintale is revered across Sri Lanka as the birthplace of Sinhalese Buddhism. Ascending 1,840 broad, cool granite steps shaded by fragrant frangipani trees takes pilgrims past ruins of an ancient monastic hospital, massive stone rice-troughs, and the luminous Ambasthala Dagoba.\n\n" +
                    "Climbing gently up Aradhana Gala—the breezy white rock pinnacle beside the white Maha Stupa—opens breathtaking 360-degree vistas over emerald lakes and jungle horizons glowing gold at sunset.",
                "अनुराधापुरा से 14 किमी पूर्व में घने जंगलों से ऊपर उठा मिहिंतले पर्वत श्रीलंका में बौद्ध धर्म की जन्मभूमि के रूप में अत्यंत पूजनीय है। चंपा वृक्षों की छाया में 1,840 चौड़ी प्राचीन ग्रेनाइट सीढ़ियाँ चढ़ते हुए प्राचीन चिकित्सालय के अवशेष, विशाल पाषाण पात्र और सुंदर अंबस्थला स्तूप दिखाई देते हैं।\n\n" +
                    "सफेद महास्तूप के पास 'आराधना गला' चट्टान के शिखर से हरे जंगलों और झीलों के बीच सूर्यास्त का अद्भुत दृश्य दिखता है।"
            ),
            historyAndOrigin = LocalizedText(
                "On Poson Full Moon Day in 247 BCE, Arahat Mahinda—son of Indian Emperor Ashoka—met King Devanampiya Tissa atop this very mountain peak, sparking the peaceful conversion of Sri Lanka to Buddhism and transforming Mihintale into a vibrant sanctuary of 68 monk cave dwellings and stone water systems.",
                "247 ईसा पूर्व पोसोन पूर्णिमा के दिन सम्राट अशोक के पुत्र अर्हत महिंद की भेंट यहीं राजा देवानंपिय तिस्स से हुई थी, जिसके बाद पूरे श्रीलंका में बौद्ध धर्म का प्रसार हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Mihintale shines brightest during June's Poson Poya pilgrimage while offering quiet contemplative twilight walks for visitors throughout the year.",
                "आज जून की पोसोन पूर्णिमा पर यहाँ लाखों श्रद्धालु उमड़ते हैं और वर्ष भर पर्यटक शांत संध्याकालीन आरोहण का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Begin the 1,840-step climb around 4:00 PM so you reach the summit boulders comfortably for golden sunset.\n• Pause along the lower terrace to see the remarkably preserved 9th-century monastic hospital ruins.\n• Climb carefully up the carved footholds of Aradhana Gala rock alongside Maha Stupa for unmatched views.",
                "• सूर्यास्त का सुनहरा दृश्य पाने के लिए शाम लगभग 4 बजे सीढ़ियाँ चढ़ना प्रारंभ करें।\n• निचले स्तर पर स्थित 9वीं सदी के प्राचीन मठ चिकित्सालय के अवशेष अवश्य देखें।\n• महास्तूप के पास आराधना गला चट्टान से चारों ओर का विहंगम दृश्य निहारें।"
            ),
            bestTimeToVisit = LocalizedText("January to September", "जनवरी से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Anuradhapura Railway Station (14 km west).", "अनुराधापुरा रेलवे स्टेशन (14 किमी पश्चिम)।"),
                flight = LocalizedText("Colombo Bandaranaike Airport (188 km).", "कोलंबो अंतरराष्ट्रीय हवाई अड्डा (188 किमी)।"),
                bus = LocalizedText("Frequent buses linking Anuradhapura and Trincomalee stop directly at Mihintale junction.", "अनुराधापुरा-त्रिंकोमाली मार्ग की नियमित बसें मिहिंतले मोड़ पर रुकती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kantaka Cetiya Stone Carvings (mid-slope)", "कंतक चेतिया शिल्पकला"),
                LocalizedText("Kaludiya Pokuna Forest Pond (2 km)", "कलुदिया पोकुना वन तालाब (2 किमी)"),
                LocalizedText("Anuradhapura Sacred City (14 km)", "अनुराधापुरा प्राचीन नगरी (14 किमी)")
            ),
            latitude = 8.3506,
            longitude = 80.5103,
            rating = 4.8,
            wikiTitle = "Mihintale",
            commonsQuery = "Mihintale Sacred Mountain Stupa Sri Lanka"
        ),
        TouristPlace(
            id = "lk_koneswaram_trincomalee",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "lk_eastern",
            name = LocalizedText("Thirukoneswaram Temple & Swami Rock", "थिरुकोनेश्वरम मंदिर और स्वामी रॉक, त्रिंकोमाली"),
            region = LocalizedText("Trincomalee, Eastern Province", "त्रिंकोमाली, पूर्वी प्रांत"),
            tagline = LocalizedText(
                "Clifftop Pancha Ishwaram Shiva sanctuary poised 130 meters sheer above the turquoise Indian Ocean",
                "हिंद महासागर से 130 मीटर ऊँची खड़ी चट्टान 'स्वामी रॉक' पर विराजमान पावन शिव धाम"
            ),
            overview = LocalizedText(
                "Dramatically crowning the sheer granite promontory of Swami Rock inside historic Fort Frederick in Trincomalee, Thirukoneswaram Kovil—affectionately celebrated as the Temple of the Thousand Pillars—Commands one of Asia's most breathtaking coastal settings. Towering above crashing azure waves where blue whales migrate right past the deep natural harbor, its brilliantly painted Dravidian gopuram and golden Shiva statue shine vividly under eastern sunshine.\n\n" +
                    "Inside the peaceful hilltop courtyard, gentle spotted deer wander freely among stone shrines overlooking the legendary Lover's Leap cliff drop.",
                "त्रिंकोमाली के ऐतिहासिक फोर्ट फ्रेडरिक के भीतर 130 मीटर ऊँची 'स्वामी रॉक' चट्टान के शिखर पर विराजमान थिरुकोनेश्वरम मंदिर (हजार स्तंभों वाला मंदिर) एशिया के सबसे नाटकीय तटीय मंदिरों में से एक है। गहरे नीले हिंद महासागर की लहरों के ठीक ऊपर स्थित इसका रंगीन गोपुरम और विशाल स्वर्णिम शिव प्रतिमा दूर से ही दमकती है।\n\n" +
                    "मंदिर के शांत प्रांगण में विचरते चीतल हिरण और 'लवर्स लीप' चट्टान का समुद्री दृश्य मन को अभिभूत कर देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Honored as one of Sri Lanka's five sacred Pancha Ishwarams (ancient coastal Shiva abodes) and praised in 7th-century Tamil Tevaram hymns, the massive original cliff complex was demolished during colonial Portuguese construction of Fort Frederick in 1622—while devotees hid priceless ancient Chola bronze idols safely underground until the temple's radiant modern restoration in 1952.",
                "श्रीलंका के पाँच पावन 'पंच ईश्वरम' शिव तीर्थों में प्रमुख इस मंदिर का उल्लेख 7वीं सदी के तमिल भक्ति साहित्य में मिलता है। 1622 में पुर्तगाली आक्रमण के समय भक्तों ने प्राचीन चोल कांस्य मूर्तियों को भूमि में सुरक्षित छिपा दिया था, जिन्हें 1952 के पुनर्निर्माण में पुनः स्थापित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today pilgrims climb up through Fort Frederick's shaded banyan avenues alongside friendly spotted deer, linking deep Saivite devotion with panoramic ocean dolphin and whale spotting straight from the rocky cape.",
                "आज श्रद्धालु फोर्ट फ्रेडरिक के बरगद वृक्षों और शांत हिरणों के बीच से मंदिर पहुँचते हैं और चट्टानी कगार से गहरे समुद्र का विहंगम दृश्य निहारते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk slowly up Fort Frederick's tree-lined lane past free-roaming spotted deer to Swami Rock summit.\n• Gaze straight down the dramatic 130-meter Lover's Leap cliff into clear turquoise ocean depths.\n• Combine easily with nearby Kanniya Hot Water Wells and golden Uppuveli / Nilaveli beaches.",
                "• फोर्ट फ्रेडरिक के हरियाली भरे मार्ग पर विचरते चीतल हिरणों के बीच से स्वामी रॉक तक पैदल जाएं।\n• 'लवर्स लीप' कगार से नीचे गहरे फिरोजी समुद्र का अद्भुत नजारा देखें।\n• पास स्थित कन्निया गर्म जल कुंड और उप्पुवेली / नीलावेली समुद्र तट की सैर साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("April to October (calm dry season along the east coast)", "अप्रैल से अक्टूबर (पूर्वी तट का शांत व शुष्क मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Trincomalee Railway Station (3.5 km) connects overnight and daily from Colombo Fort.", "त्रिंकोमाली रेलवे स्टेशन (3.5 किमी) कोलंबो से जुड़ा है।"),
                flight = LocalizedText("China Bay Domestic Airfield (14 km) or Colombo International Airport (255 km).", "चाइना बे एयरफील्ड (14 किमी) या कोलंबो एयरपोर्ट (255 किमी)।"),
                bus = LocalizedText("Regular express buses run from Colombo, Kandy, Dambulla, and Anuradhapura to Trincomalee.", "कोलंबो, कैंडी, दांबुला और अनुराधापुरा से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Fort Frederick Ramparts (surrounding complex)", "फोर्ट फ्रेडरिक प्राचीर"),
                LocalizedText("Uppuveli Beach (5 km north)", "उप्पुवेली बीच (5 किमी उत्तर)"),
                LocalizedText("Kanniya Seven Hot Springs (9 km west)", "कन्निया गर्म जल कुंड (9 किमी पश्चिम)")
            ),
            latitude = 8.5825,
            longitude = 81.2456,
            rating = 4.9,
            wikiTitle = "Koneswaram_Temple",
            commonsQuery = "Koneswaram Temple Trincomalee Swami Rock Sri Lanka"
        ),
        TouristPlace(
            id = "lk_sinharaja_rainforest",
            country = Country.SRI_LANKA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "lk_sabaragamuwa",
            name = LocalizedText("Sinharaja Forest Reserve", "सिंहराजा वर्षावन अभयारण्य"),
            region = LocalizedText("Ratnapura / Deniyaya border, Sabaragamuwa", "रत्नपुरा सीमा, सबरागामुवा प्रांत"),
            tagline = LocalizedText(
                "UNESCO World Heritage primeval lowland rainforest home to over half of Sri Lanka's endemic wildlife",
                "श्रीलंका की आधे से अधिक स्थानीय दुर्लभ प्रजातियों को आश्रय देने वाला यूनेस्को विश्व धरोहर प्राचीन वर्षावन"
            ),
            overview = LocalizedText(
                "Blanketing emerald ridges along Sri Lanka's wet southwest border, Sinharaja Forest Reserve stands as the island's last extensive stretch of virgin tropical lowland rainforest. Beneath towering 45-meter dipterocarp canopies draped in wild orchids, moss, and cascading waterfalls, the air hums with nature's oldest symphony.\n\n" +
                    "With over 60 percent of its trees and more than half of Sri Lanka's endemic mammals, butterflies, and vibrant bird species found nowhere else on Earth, walking silently with a tracker brings astonishing sightings of rare mixed-species bird flocks, purple-faced langurs, and iridescent green pit vipers.",
                "श्रीलंका के नम दक्षिण-पश्चिम क्षेत्र में फैला सिंहराजा वन अभयारण्य देश का अंतिम विशाल अछूता उष्णकटिबंधीय वर्षावन है। 45 मीटर ऊँचे वृक्षों की छतरी, जंगली ऑर्किड, काई और झरनों के बीच प्रकृति का प्राचीनतम पारिस्थितिकी तंत्र जीवंत है।\n\n" +
                    "यहाँ के 60 प्रतिशत से अधिक वृक्ष और आधी से अधिक दुर्लभ पक्षी व तितली प्रजातियाँ विश्व में केवल श्रीलंका में ही पाई जाती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Literally translating as 'Lion King' in Sinhala lore, Sinharaja escaped widespread highland tea clearing due to steep wet valleys—earning UNESCO Biosphere Reserve recognition in 1978 and inscription as Sri Lanka's first natural UNESCO World Heritage Site in 1988.",
                "शाब्दिक अर्थ 'सिंहों का राजा' रखने वाला यह सघन वन अपनी दुर्गम घाटियों के कारण औपनिवेशिक चाय बागानों की कटाई से बच गया। 1988 में यह श्रीलंका का प्रथम प्राकृतिक यूनेस्को विश्व धरोहर स्थल बना।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today guided small-group foot treks depart respectfully from Kudawa (northwest) and Pitadeniya (Deniyaya) gates, turning birdwatchers and botanists into lifelong ambassadors for rainforest conservation.",
                "आज कुडवा और पितादेनिया प्रवेश द्वारों से प्रमाणित गाइडों के साथ छोटे समूहों में पैदल प्रकृति ट्रेक आयोजित होते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hire an official forest tracker at Kudawa or Pitadeniya gate to spot camouflaged owls, frogs, and endemic birds.\n• Wear long breathable trousers and leech socks comfortably for humid rainforest paths.\n• Combine a refreshing cool waterfall dip inside the reserve with an eco-lodge morning chorus.",
                "• छिपे हुए दुर्लभ पक्षियों और वन्यजीवों को पहचानने के लिए प्रवेश द्वार पर आधिकारिक वन गाइड अवश्य लें।\n• वर्षावन की नम पगडंडियों के लिए लंबी पैंट और लीच-सॉक्स पहनना उपयोगी रहता है।\n• सुबह के समय पक्षियों के सामूहिक झुंड देखने का सर्वोत्तम अवसर मिलता है।"
            ),
            bestTimeToVisit = LocalizedText("December to April & August to September (drier windows)", "दिसंबर से अप्रैल तथा अगस्त से सितंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Matara or Galle southern coastal railheads (~75 km from Deniyaya gate).", "मातरा या गॉल रेलवे स्टेशन (देनियाया प्रवेश द्वार से 75 किमी)।"),
                flight = LocalizedText("Colombo Bandaranaike Airport (155 km to Kudawa gate via Ratnapura).", "कोलंबो अंतरराष्ट्रीय हवाई अड्डा (रत्नपुरा होकर कुडवा गेट 155 किमी)।"),
                bus = LocalizedText("Buses run to Kalawana / Weddagala (for Kudawa gate) or Deniyaya (for southern entrance).", "कालावाना / वेड्डगला (कुडवा गेट) या देनियाया के लिए नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kekuna & Pathan Oya Waterfalls (inside reserve)", "केकुना जलप्रपात (अभयारण्य के भीतर)"),
                LocalizedText("Ratnapura Gem Museum (65 km)", "रत्नपुरा रत्न संग्रहालय (65 किमी)"),
                LocalizedText("Udawalawe National Park (85 km east)", "उडावलावे राष्ट्रीय उद्यान (85 किमी पूर्व)")
            ),
            latitude = 6.4050,
            longitude = 80.4995,
            rating = 4.8,
            wikiTitle = "Sinharaja_Forest_Reserve",
            commonsQuery = "Sinharaja Forest Reserve rainforest Sri Lanka"
        ),

        // ================= WESTERN PROVINCE EXTRAS (lk_western) =================
        TouristPlace(
            id = "lk_kelaniya_temple",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "lk_western",
            name = LocalizedText("Kelaniya Raja Maha Vihara", "केलानिया राजा महा विहार"),
            region = LocalizedText("Kelaniya, Colombo, Western Province", "केलानिया, कोलंबो, पश्चिमी प्रांत"),
            tagline = LocalizedText(
                "Hallowed Buddhist temple beside the Kelani River blessed by the Buddha's third visit and iconic Solias Mendis murals",
                "बुद्ध के पावन आगमन से धन्य केलाणी नदी तट का प्रसिद्ध बौद्ध मंदिर और अद्वितीय भित्तिचित्र"
            ),
            overview = LocalizedText(
                "Resting gracefully on the leafy banks of the wide Kelani River just northeast of Colombo, Kelaniya Raja Maha Vihara ranks among Sri Lanka's sixteen most sacred Solosmasthana pilgrimage temples. Its gleaming white paddy-heap stupa rises serene beside a spacious shrine complex adorned with exquisite granite moonstones and sculpted guardian pillars.\n\n" +
                    "Inside the historic image house glow master artist Solias Mendis's breathtaking 20th-century murals—capturing pivotal chapters of Sri Lanka's Buddhist history in luminous jewel tones.",
                "कोलंबो के उत्तर-पूर्व में चौड़ी केलाणी नदी के शांत तट पर स्थित केलाणिया राजा महा विहार श्रीलंका के सोलह परम पावन बौद्ध तीर्थों (सोलोस्मस्थान) में प्रमुख है। इसका चमकता श्वेत स्तूप, नक्काशीदार अर्धचंद्राकार मूनस्टोन और विशाल बोधिवृक्ष अपार शांति प्रदान करते हैं।\n\n" +
                    "मंदिर के भीतर 20वीं सदी के महान कलाकार सोलियास मेंडिस द्वारा बनाए गए अद्वितीय भित्तिचित्र श्रीलंका के बौद्ध इतिहास को सजीव रूप में दर्शाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Revered in Sri Lanka's ancient Mahavamsa chronicle as the sacred spot where Gautama Buddha visited in the 8th year after Enlightenment at King Maniakkhika's invitation, the temple was destroyed during 16th-century colonial invasions before being royally rebuilt by Kandyan King Kirti Sri Rajasinha in 1767 and enriched with Solias Mendis murals in the 1930s–40s.",
                "प्राचीन महावंश ग्रंथ के अनुसार ज्ञान प्राप्ति के आठवें वर्ष में भगवान बुद्ध ने स्वयं यहाँ पधारकर उपदेश दिया था। 16वीं सदी में क्षतिग्रस्त होने के बाद 1767 में कैंडी के राजा कीर्ति श्री राजसिंह ने इसका पुनर्निर्माण कराया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every January during the grand Duruthu Maha Perahera, illuminated elephant pageants, fire-dancers, and Kandyan drummers wind gloriously around Kelaniya's riverfront precincts under warm coastal starlight.",
                "प्रतिवर्ष जनवरी में आयोजित 'दुरुथु महा पेराहेरा' उत्सव में सजे हुए हाथियों, पारंपरिक नर्तकों और ढोल वादकों की भव्य शोभायात्रा निकलती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take time inside the Image House to study Solias Mendis's extraordinary chronological history paintings.\n• Admire the intricately carved stone Makara archways and reclining Buddha image.\n• Arrive late afternoon on Poya full-moon evenings when rows of oil lamps glow softly across the courtyard.",
                "• मुख्य गर्भगृह के भीतर सोलियास मेंडिस की विश्वप्रसिद्ध ऐतिहासिक चित्रकला को ध्यानपूर्वक देखें।\n• नक्काशीदार मकर तोरण और शयन मुद्रा में बुद्ध प्रतिमा के दर्शन करें।\n• पूर्णिमा (पोया) की संध्या को प्रांगण में जलते हजारों दीपों की रोशनी अत्यंत दिव्य दिखती है।"
            ),
            bestTimeToVisit = LocalizedText("Year-round (January Duruthu Perahera is spectacular)", "साल भर (जनवरी में दुरुथु पेराहेरा विशेष भव्य होता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Kelaniya Railway Station (2.5 km) or Colombo Fort Station (11 km).", "केलानिया रेलवे स्टेशन (2.5 किमी) या कोलंबो फोर्ट (11 किमी)।"),
                flight = LocalizedText("Bandaranaike International Airport, Colombo (32 km).", "बंदरानायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (32 किमी)।"),
                bus = LocalizedText("Frequent municipal buses and quick rideshares run 25 minutes from central Colombo.", "कोलंबो शहर केंद्र से बसों व टैक्सियों द्वारा मात्र 25 मिनट की दूरी पर।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Galle Face Green Promenade, Colombo (12 km)", "गॉल फेस ग्रीन, कोलंबो (12 किमी)"),
                LocalizedText("Gangaramaya Temple, Colombo (11 km)", "गंगारामया मंदिर, कोलंबो (11 किमी)"),
                LocalizedText("Colombo National Museum (11 km)", "कोलंबो राष्ट्रीय संग्रहालय (11 किमी)")
            ),
            latitude = 6.9522,
            longitude = 79.9183,
            rating = 4.8,
            wikiTitle = "Kelaniya_Raja_Maha_Vihara",
            commonsQuery = "Kelaniya Raja Maha Vihara Colombo Sri Lanka"
        ),
        TouristPlace(
            id = "lk_negombo_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            stateId = "lk_western",
            name = LocalizedText("Negombo Lagoon & Golden Beach", "नेगोम्बो लैगून और गोल्डन बीच"),
            region = LocalizedText("Negombo, Western Province", "नेगोम्बो, पश्चिमी प्रांत"),
            tagline = LocalizedText(
                "Breezy palm-fringed coast famous for traditional wooden oruwa sailboats and historic Dutch canals",
                "पारंपरिक तिकोने पाल वाली ओरुवा नौकाओं, डच नहरों और सुनहरे सूर्यास्त वाला शांत तटीय शहर"
            ),
            overview = LocalizedText(
                "Stretching gracefully north of Colombo only fifteen minutes from Sri Lanka's international airport, Negombo combines wide golden Indian Ocean beaches with the tranquil, mangrove-lined waters of Negombo Lagoon. Every dawn and dusk, traditional outrigger wooden sailboats—handcrafted 'oruwa' dhows sporting tall triangular terracotta sails—glide memorably across crimson horizons.\n\n" +
                    "Inland, the century-old Hamilton Canal built during Dutch rule winds calmly past pastel St. Mary's Church, bustling waterfront fish markets, and welcoming beachside promenades.",
                "कोलंबो अंतरराष्ट्रीय हवाई अड्डे से मात्र 15 मिनट की दूरी पर बसा नेगोम्बो चौड़े सुनहरे समुद्र तट और शांत मैंग्रोव लैगून का अद्भुत संगम है। भोर और संध्या के समय गहरे भूरे-लाल तिकोने पाल वाली पारंपरिक 'ओरुवा' लकड़ी की नौकाओं को क्षितिज पर तैरते देखना यादगार दृश्य होता है।\n\n" +
                    "शहर के भीतर ऐतिहासिक डच हैमिल्टन नहर, सेंट मैरी चर्च और जीवंत मछली बाज़ार तटीय संस्कृति को दर्शाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated since medieval Arab spice traders prized its cinnamon estates as 'Little Rome,' Negombo flourished under Portuguese and Dutch spice fleets who constructed the fortified gateway and century-long canal network linking southern ports smoothly northward to Puttalam.",
                "मध्यकालीन दालचीनी व्यापार के केंद्र रहे नेगोम्बो को इसकी भव्य चर्च परंपरा के कारण 'लिटिल रोम' भी कहा जाता है। पुर्तगाली और डच शासनकाल में यहाँ प्रसिद्ध नहर प्रणाली व तटीय किलेबंद द्वार का निर्माण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Negombo serves as Sri Lanka's warmest first-and-last coastal stop—ideal for sunset lagoon boat safaris past Muthurajawela marshlands, strolling breezy beach lanes, and relaxing after international flights.",
                "आज नेगोम्बो यात्रियों के लिए श्रीलंका यात्रा की शुरुआत और समापन का सबसे सुविधाजनक व सुकून भरा तटीय पड़ाव है, जहाँ मुथुराजावेला लैगून बोटिंग का आनंद मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Watch traditional triangular-sailed Oruwa boats return across the surf near Negombo Beach Park.\n• Take a serene afternoon boat tour through Muthurajawela Marsh and the Dutch Hamilton Canal.\n• Visit colorful St. Mary's Church ceiling frescoes and the 17th-century Dutch Fort Gate.",
                "• नेगोम्बो बीच पार्क के पास पारंपरिक तिकोने पाल वाली ओरुवा नौकाओं को लहरों पर लौटते देखें।\n• डच हैमिल्टन नहर और मुथुराजावेला आर्द्रभूमि में शांत नाव सैर का आनंद लें।\n• सेंट मैरी चर्च के भित्तिचित्र और प्राचीन डच किला द्वार देखना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("December to April (pleasant all year as an arrival coast)", "दिसंबर से अप्रैल (सुविधाजनक आगमन तट के रूप में साल भर उपयुक्त)"),
            howToReach = HowToReach(
                train = LocalizedText("Negombo Railway Station (2.5 km) on the Colombo–Puttalam line.", "नेगोम्बो रेलवे स्टेशन (2.5 किमी) कोलंबो-पुट्टलम रेलमार्ग पर।"),
                flight = LocalizedText("Bandaranaike International Airport, Katunayake is just 10 km away.", "बंदरानायके अंतरराष्ट्रीय हवाई अड्डा मात्र 10 किमी दूर है।"),
                bus = LocalizedText("Expressway buses link Colombo Fort (38 km) and Airport directly with Negombo.", "कोलंबो फोर्ट (38 किमी) और एयरपोर्ट से एक्सप्रेस बसें सीधे उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Muthurajawela Marsh Eco-Lagoon (8 km south)", "मुथुराजावेला लैगून (8 किमी दक्षिण)"),
                LocalizedText("St. Mary's Church, Negombo (3 km)", "सेंट मैरी चर्च (3 किमी)"),
                LocalizedText("Angurukaramulla Buddhist Temple (4 km)", "अंगुरुकारमुल्ला मंदिर (4 किमी)")
            ),
            latitude = 7.2328,
            longitude = 79.8414,
            rating = 4.6,
            wikiTitle = "Negombo",
            commonsQuery = "Negombo Beach oruwa sailboat lagoon Sri Lanka"
        )
    )
}
