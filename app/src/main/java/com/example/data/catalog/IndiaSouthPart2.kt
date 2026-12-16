package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaSouthPart2 {
    val places: List<TouristPlace> = listOf(
        // ================= KERALA EXTRAS (in_kl) =================
        TouristPlace(
            id = "in_periyar_tiger_reserve",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_kl",
            name = LocalizedText("Periyar Tiger Reserve, Thekkady", "पेरियार टाइगर रिज़र्व, थेक्कडी"),
            region = LocalizedText("Idukki, Kerala", "इडुक्की, केरल"),
            tagline = LocalizedText(
                "Emerald spice-scented wildlife sanctuary famous for boat safaris past wild elephant herds",
                "झील में नाव सफारी से जंगली हाथियों के झुंड देखने के लिए प्रसिद्ध केरल का हरित वन्यजीव अभयारण्य"
            ),
            overview = LocalizedText(
                "High in the mist-wrapped Cardamom and Pandalam hills of Kerala's Western Ghats lies Periyar Tiger Reserve—one of India's most enchanting biodiversity sanctuaries. At its heart gleams the serene 26-square-kilometer Periyar Lake, created a century ago by the Mullaperiyar Dam, where ancient submerged tree trunks stand like sculptures amid mirror-calm water.\n\n" +
                    "Gliding silently across the lake by boat lets visitors spot wild Asian elephant herds bathing along verdant shorelines alongside gaur (Indian bison), sambar deer, Nilgiri langurs, Malabar giant squirrels, and flocks of great Indian hornbills.",
                "केरल के पश्चिमी घाट की इलायची पहाड़ियों में बसा पेरियार टाइगर रिज़र्व भारत के सबसे सुंदर जैव-विविधता अभयारण्यों में से एक है। इसके केंद्र में स्थित शांत पेरियार झील में नाव सफारी करते हुए हरे-भरे किनारों पर जंगली एशियाई हाथियों के झुंड, गौर, सांभर, नीलगिरि लंगूर और विशाल हॉर्नबिल पक्षियों को सहज देखा जा सकता है।\n\n" +
                    "ठेक्कडी की इलायची, काली मिर्च और दालचीनी की सुगंध से महकता यह वन क्षेत्र प्रकृति प्रेमियों के लिए स्वर्ग समान है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally guarded as royal hunting reserves of the Maharajas of Travancore around the 1895 lake creation, the forests became the Nellikkampatty Sanctuary in 1934 and were elevated as a flagship Project Tiger reserve in 1978, pioneering community-led eco-tourism trails.",
                "1895 में बांध निर्माण के बाद त्रावणकोर के महाराजाओं द्वारा संरक्षित इस वन क्षेत्र को 1934 में अभयारण्य और 1978 में प्रोजेक्ट टाइगर रिज़र्व घोषित किया गया। यहाँ सामुदायिक इको-टूरिज्म का सफल मॉडल विकसित हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Thekkady pairs serene Periyar lake boating and guided bamboo rafting with spice garden tours, classical Kathakali & Kalaripayattu cultural performances, and sustainable local conservation programs.",
                "आज थेक्कडी झील में नौकायन, बांस की राफ्टिंग, मसाला बागानों की सैर तथा केरल की पारंपरिक कथकली व कलरीपायट्टु कलाओं के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the earliest morning boat cruise on Periyar Lake when elephants and bison gather along the shore.\n• Join a certified forest-guard nature walk or bamboo-rafting excursion inside the buffer zone.\n• Tour nearby organic Kumily spice plantations growing cardamom, black pepper, and vanilla.",
                "• सुबह की पहली नाव सफारी चुनें जब हाथी और बायसन पानी पीने किनारे पर आते हैं।\n• वन विभाग के गाइड के साथ प्रकृति पदयात्रा या बम्बू राफ्टिंग का अनुभव लें।\n• कुमिली के सुगंधित मसाला बागानों का भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Kottayam Railway Station (110 km) or Madurai Junction (138 km).", "कोट्टायम रेलवे स्टेशन (110 किमी) या मदुरै जंक्शन (138 किमी)।"),
                flight = LocalizedText("Madurai Airport (140 km) or Cochin International Airport (165 km).", "मदुरै हवाई अड्डा (140 किमी) या कोचीन हवाई अड्डा (165 किमी)।"),
                bus = LocalizedText("KSRTC buses connect Kumily (4 km from Periyar) directly with Kochi, Kottayam, and Madurai.", "कोच्चि, कोट्टायम और मदुरै से कुमिली (4 किमी) के लिए सीधी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kumily Spice Plantations (4 km)", "कुमिली मसाला बागान (4 किमी)"),
                LocalizedText("Chellarkovil Viewpoint (15 km)", "चेल्लारकोविल व्यूपॉइंट (15 किमी)"),
                LocalizedText("Gavi Eco-Tourism Forest (40 km)", "गावी इको-टूरिज्म वन (40 किमी)")
            ),
            latitude = 9.4622,
            longitude = 77.2368,
            rating = 4.8,
            wikiTitle = "Periyar_National_Park",
            commonsQuery = "Periyar Tiger Reserve Thekkady lake elephants Kerala"
        ),
        TouristPlace(
            id = "in_athirappilly_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_kl",
            name = LocalizedText("Athirappilly Waterfalls", "अथिरापल्ली जलप्रपात"),
            region = LocalizedText("Thrissur, Kerala", "त्रिशूर, केरल"),
            tagline = LocalizedText(
                "Kerala's mightiest 24-meter broad cascade roaring through ancient Sholayar rainforests",
                "शोलायार वर्षावनों के बीच 24 मीटर ऊँचाई से गिरता केरल का सबसे विशाल व राजसी जलप्रपात"
            ),
            overview = LocalizedText(
                "Celebrated as the 'Niagara of South India,' Athirappilly Waterfalls thunders down a sweeping 100-meter-wide basalt rock shelf along the Chalakudy River at the entrance to Kerala's Sholayar forest range. Four mighty silver curtains plunge 24 meters into misty emerald pools framed by towering evergreen trees, bamboo groves, and glistening moss.\n\n" +
                    "Trekkers can gaze over the roaring crest from top-edge overlooks before descending a shaded forest trail to stand beneath the cooling spray at the base—a wild, primal symphony beloved by nature photographers and filmmakers alike.",
                "'दक्षिण भारत का नियाग्रा' कहलाने वाला अथिरापल्ली जलप्रपात केरल के शोलायार वर्षावनों के प्रवेश द्वार पर चालकुडी नदी पर स्थित है। लगभग 100 मीटर चौड़ी चट्टानी कगार से 24 मीटर नीचे गिरती विशाल जलधाराएँ मनमोहक इंद्रधनुष और ठंडी फुहारें बिखेरती हैं।\n\n" +
                    "ऊपरी व्यूपॉइंट से विहंगम दृश्य देखने के बाद हरे-भरे वन मार्ग से नीचे जाकर झरने के आधार के पास खड़े होना अद्भुत रोमांच देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originating high in the Anamalai mountains of Tamil Nadu and winding through the ancient Vazhachal biodiversity corridor, the Chalakudy River supports rare endemic freshwater fish and all four South Indian hornbill species—turning Athirappilly into a crucial conservation symbol.",
                "तमिलनाडु की अनामलाई पहाड़ियों से निकलकर वाझाचल जैव-विविधता गलियारे से गुजरने वाली चालकुडी नदी दुर्लभ मीठे जल की मछलियों और दक्षिण भारत की चारों हॉर्नबिल प्रजातियों का प्राकृतिक घर है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Athirappilly anchors one of South India's most scenic rainforest drives leading eastward past Vazhachal Falls toward Valparai, delighting travelers with lush green canopies throughout the year.",
                "आज अथिरापल्ली से वाझाचल झरने होते हुए वालपराई तक का हरा-भरा वन मार्ग दक्षिण भारत के सबसे सुंदर रोड-ट्रिप रास्तों में गिना जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit right after monsoon (September–January) for powerful cascades paired with clear sunny skies.\n• Combine with Vazhachal Waterfalls located just 5 km upstream through hornbill habitat.\n• Respect forest boundaries and guardrails along slippery riverside boulders.",
                "• मानसून के तुरंत बाद (सितंबर-जनवरी) यात्रा करें जब जलधारा तेज और मौसम सुहावना होता है।\n• मात्र 5 किमी दूर स्थित वाझाचल जलप्रपात की सैर भी साथ करें।\n• नदी के फिसलन भरे पत्थरों पर सुरक्षा घेरे के भीतर ही रहें।"
            ),
            bestTimeToVisit = LocalizedText("September to January (and June–August for dramatic monsoon flow)", "सितंबर से जनवरी (मानसून में सर्वाधिक प्रवाह)"),
            howToReach = HowToReach(
                train = LocalizedText("Chalakudy Railway Station (30 km) or Thrissur Station (58 km).", "चालकुडी रेलवे स्टेशन (30 किमी) या त्रिशूर स्टेशन (58 किमी)।"),
                flight = LocalizedText("Cochin International Airport, Nedumbassery (40 km).", "कोचीन अंतरराष्ट्रीय हवाई अड्डा (40 किमी)।"),
                bus = LocalizedText("Regular KSRTC buses and cabs run directly from Chalakudy to Athirappilly.", "चालकुडी से अथिरापल्ली के लिए नियमित बसें व टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Vazhachal Waterfalls (5 km)", "वाझाचल जलप्रपात (5 किमी)"),
                LocalizedText("Charpa Falls (3 km)", "चर्पा जलप्रपात (3 किमी)"),
                LocalizedText("Malakkappara Tea Estates (52 km)", "मलक्कापारा चाय बागान (52 किमी)")
            ),
            latitude = 10.2851,
            longitude = 76.5698,
            rating = 4.8,
            wikiTitle = "Athirappilly_Falls",
            commonsQuery = "Athirappilly Waterfalls Kerala"
        ),

        // ================= TAMIL NADU EXTRAS (in_tn) =================
        TouristPlace(
            id = "in_mahabalipuram_shore",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_tn",
            name = LocalizedText("Mahabalipuram Shore Temple", "महाबलीपुरम तटीय मंदिर (शोर टेम्पल)"),
            region = LocalizedText("Chengalpattu, Tamil Nadu", "चेंगलपट्टू, तमिलनाडु"),
            tagline = LocalizedText(
                "UNESCO World Heritage 7th-century Pallava granite shrines beside Bay of Bengal surf",
                "बंगाल की खाड़ी की लहरों के तट पर स्थित 7वीं सदी का यूनेस्को विश्व धरोहर पल्लव ग्रेनाइट मंदिर"
            ),
            overview = LocalizedText(
                "Poised majestically on a granite promontory kissing the Bay of Bengal surf along the Coromandel Coast, the Shore Temple of Mamallapuram (Mahabalipuram) is one of South India's earliest surviving structural stone temples. Unlike cave temples, its twin stepped pyramidal vimanas rise crisply out of carved granite blocks framed by rows of kneeling Nandi bulls.\n\n" +
                    "Across town lie open-air masterworks of Pallava sculpture: the gigantic Descent of the Ganges bas-relief, the five monolithic Pancha Rathas chariots, and gravity-defying Krishna's Butterball balancing effortlessly on a smooth slope.",
                "बंगाल की खाड़ी की कोरोमंडल लहरों के ठीक तट पर ग्रेनाइट की चट्टानों पर खड़ा महाबलीपुरम का शोर टेम्पल दक्षिण भारत के प्राचीनतम पत्थर से बने संरचनात्मक मंदिरों में से एक है। इसकी दो पिरामिडनुमा मीनारें और चारों ओर विराजमान नंदी की पंक्तियाँ अनूठा दृश्य बनाती हैं।\n\n" +
                    "यहीं पास पल्लव शिल्प के अन्य चमत्कार—पंच रथ (पाँच एकाश्म मंदिर), अर्जुन की तपस्या शिला और ढलान पर टिका विशाल 'कृष्ण बटरबॉल' शिलाखंड स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Commissioned in the late 7th and early 8th centuries CE by Pallava monarch Narasimhavarman II (Rajasimha), the temple complex turned the ancient maritime port of Mamallapuram into an experimental crucible of Dravidian stone architecture whose influence reached Southeast Asia.",
                "7वीं-8वीं सदी में पल्लव सम्राट नरसिंहवर्मन द्वितीय (राजसिंह) द्वारा निर्मित इस परिसर ने ममल्लापुरम बंदरगाह को द्रविड़ स्थापत्य कला की प्रयोगशाला बना दिया, जिसकी शैली दक्षिण-पूर्व एशिया तक फैली।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Designated a UNESCO World Heritage Site in 1984, Mahabalipuram today thrives as a living stone-carving town where traditional sthapathi artisans still chisel granite by hand beside breezy seaside promenades and winter classical dance festivals.",
                "1984 में यूनेस्को विश्व धरोहर घोषित महाबलीपुरम आज भी जीवंत मूर्तिकला का केंद्र है, जहाँ स्थानीय शिल्पकार आज भी ग्रेनाइट तराशते हैं और शीतकाल में प्रसिद्ध नृत्य महोत्सव आयोजित होता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive at sunrise by the Shore Temple to watch golden dawn light reflect over the Bay of Bengal.\n• Walk the short heritage trail linking Pancha Rathas, Arjuna's Penance relief, and Krishna's Butterball.\n• Browse local stone-sculpting workshops along East Raja Street.",
                "• बंगाल की खाड़ी से उगते सूर्य की स्वर्णिम किरणों में शोर टेम्पल देखने के लिए सूर्योदय के समय पहुँचें।\n• पंच रथ, अर्जुन की तपस्या शिलाचित्र और कृष्ण बटरबॉल एक ही पैदल मार्ग पर अवश्य देखें।\n• स्थानीय मूर्तिकारों की कार्यशालाओं में पारंपरिक पाषाण शिल्प का अवलोकन करें।"
            ),
            bestTimeToVisit = LocalizedText("November to February", "नवंबर से फरवरी"),
            howToReach = HowToReach(
                train = LocalizedText("Chengalpattu Junction (29 km) or Chennai Egmore / Central (58 km).", "चेंगलपट्टू जंक्शन (29 किमी) या चेन्नई सेंट्रल (58 किमी)।"),
                flight = LocalizedText("Chennai International Airport (55 km) via scenic East Coast Road.", "चेन्नई अंतरराष्ट्रीय हवाई अड्डा (55 किमी) ईस्ट कोस्ट रोड द्वारा।"),
                bus = LocalizedText("Frequent MTC and TNSTC buses run along East Coast Road from Chennai and Puducherry.", "चेन्नई और पुदुचेरी से ईस्ट कोस्ट रोड द्वारा नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pancha Rathas Monoliths (1.5 km)", "पंच रथ एकाश्म मंदिर (1.5 किमी)"),
                LocalizedText("Krishna's Butterball & Arjuna's Penance (1 km)", "कृष्ण बटरबॉल व अर्जुन की तपस्या (1 किमी)"),
                LocalizedText("Alamparai Fort Ruins (48 km)", "अलमपराई किला खंडहर (48 किमी)")
            ),
            latitude = 12.6165,
            longitude = 80.1993,
            rating = 4.9,
            wikiTitle = "Shore_Temple",
            commonsQuery = "Shore Temple Mahabalipuram Tamil Nadu"
        ),
        TouristPlace(
            id = "in_ooty_nilgiris",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_tn",
            name = LocalizedText("Ooty (Udhagamandalam), Nilgiris", "ऊटी (उदगमंडलम), नीलगिरि"),
            region = LocalizedText("The Nilgiris, Tamil Nadu", "नीलगिरि, तमिलनाडु"),
            tagline = LocalizedText(
                "Queen of the Nilgiri Blue Mountains famed for UNESCO heritage toy train and tea slopes",
                "यूनेस्को हेरिटेज टॉय ट्रेन, चाय के बागानों और नीलगिरि पर्वतों की 'हिल स्टेशनों की रानी'"
            ),
            overview = LocalizedText(
                "Cradled high in Tamil Nadu's misty Blue Mountains at 2,240 meters elevation, Udhagamandalam—fondly called Ooty—enchants generations with rolling velvet tea gardens, towering eucalyptus groves, and crisp mountain air. Nowhere else can travelers board the historic UNESCO-listed Nilgiri Mountain Railway, a blue-and-cream rack-and-pinion toy train puffing slowly past waterfalls, stone viaducts, and 16 tunnels from Mettupalayam.\n\n" +
                    "Strolling through the lush Government Botanical Gardens, boating across peaceful Ooty Lake, and gazing down from Doddabetta Peak capture classic highland serenity.",
                "समुद्र तल से 2,240 मीटर की ऊँचाई पर नीलगिरि की नीली पहाड़ियों में बसा उदगमंडलम (ऊटी) मखमली चाय बागानों, नीलगिरि वृक्षों और सुहावने मौसम के लिए प्रसिद्ध है। यहाँ की यूनेस्को विश्व धरोहर 'नीलगिरि माउंटेन टॉय ट्रेन' झरनों, पुलों और 16 सुरंगों से गुजरती हुई यादगार सफर कराती है।\n\n" +
                    "शासकीय बॉटनिकल गार्डन में सैर, ऊटी झील में नौकायन और डोड्डाबेट्टा चोटी का विहंगम दृश्य इसकी प्रमुख पहचान हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally ancestral pastureland of the indigenous Toda, Kota, and Badaga communities, Ooty was developed by Madras Governor John Sullivan in the 1820s as a summer retreat. Completed in 1908, the engineering marvel of the Nilgiri Mountain Railway earned UNESCO World Heritage recognition in 2005.",
                "मूलतः टोडा, कोटा और बडगा जनजातियों की इस पर्वतीय भूमि को 1820 के दशक में जॉन सुलिवन ने ग्रीष्मकालीन विश्राम स्थल के रूप में विकसित किया। 1908 में पूर्ण हुई नीलगिरि माउंटेन रेलवे को 2005 में यूनेस्को विश्व धरोहर में शामिल किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Ooty balances heritage tea estates, homemade Nilgiri chocolates, seasonal flower shows at the 1848 Botanical Garden, and tranquil walks along neighboring Coonoor and Emerald Lake.",
                "आज ऊटी अपने प्रसिद्ध चाय बागानों, घर की बनी नीलगिरि चॉकलेट, 1848 में स्थापित बॉटनिकल गार्डन के पुष्प उत्सव और शांत कूनूर-एमराल्ड झील के लिए विख्यात है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book seats early on the scenic Nilgiri Mountain Railway stretch between Coonoor and Ooty.\n• Climb Doddabetta Peak (2,637 m)—the highest point in the Nilgiris—on clear mornings.\n• Drive out to quiet Emerald Lake and Avalanche valley beyond the main town.",
                "• कूनूर से ऊटी के बीच ऐतिहासिक टॉय ट्रेन की सवारी पहले से बुक करें।\n• स्वच्छ सुबह के समय नीलगिरि की सबसे ऊँची चोटी 'डोड्डाबेट्टा पीक' (2,637 मीटर) पर जाएँ।\n• शांत वातावरण के लिए शहर से बाहर एमराल्ड झील और कूनूर चाय बागान भी घूमें।"
            ),
            bestTimeToVisit = LocalizedText("October to June (May Summer Festival is vibrant)", "अक्टूबर से जून (मई में ग्रीष्म उत्सव प्रमुख होता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Udhagamandalam (Ooty) Station via Nilgiri Mountain Railway from Mettupalayam / Coimbatore.", "मेट्टुपालयम / कोयंबटूर से नीलगिरि माउंटेन रेलवे द्वारा ऊटी स्टेशन।"),
                flight = LocalizedText("Coimbatore International Airport (88 km).", "कोयंबटूर अंतरराष्ट्रीय हवाई अड्डा (88 किमी)।"),
                bus = LocalizedText("Frequent TNSTC and KSRTC buses ascend via Coonoor or Mudumalai from Coimbatore and Mysuru.", "कोयंबटूर और मैसूरु से कूनूर या मुदुमलाई मार्ग से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Government Botanical Garden (2 km)", "शासकीय बॉटनिकल गार्डन (2 किमी)"),
                LocalizedText("Doddabetta Peak Viewpoint (9 km)", "डोड्डाबेट्टा चोटी (9 किमी)"),
                LocalizedText("Coonoor & Sim's Park (19 km)", "कूनूर व सिम्स पार्क (19 किमी)")
            ),
            latitude = 11.4102,
            longitude = 76.6950,
            rating = 4.7,
            wikiTitle = "Ooty",
            commonsQuery = "Ooty Nilgiri Mountain Railway tea gardens Tamil Nadu"
        ),
        TouristPlace(
            id = "in_rameswaram_temple",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_tn",
            name = LocalizedText("Ramanathaswamy Temple, Rameswaram", "रामनाथस्वामी मंदिर, रामेश्वरम"),
            region = LocalizedText("Ramanathapuram, Tamil Nadu", "रामनाथपुरम, तमिलनाडु"),
            tagline = LocalizedText(
                "Sacred Char Dham island shrine famous for the world's longest pillared temple corridor",
                "विश्व के सबसे लंबे नक्काशीदार स्तंभयुक्त गलियारे वाला पावन चार धाम और ज्योतिर्लिंग द्वीप तीर्थ"
            ),
            overview = LocalizedText(
                "Resting on serene Pamban Island linked to mainland India across dramatic turquoise sea straits by the famed Pamban bridges, Sri Ramanathaswamy Temple in Rameswaram stands among Hinduism's holiest shrines—celebrated simultaneously as one of the twelve Jyotirlingas and one of India's sacred Char Dhams.\n\n" +
                    "Stepping inside unveils an awe-inspiring architectural wonder: the world's longest continuous pillared temple corridor spanning over 1,200 meters, lined with more than 1,200 intricately carved granite columns glowing in colorful symmetry.",
                "प्रसिद्ध पम्बन पुलों द्वारा मुख्य भूमि से जुड़े शांत पम्बन द्वीप पर स्थित रामेश्वरम का श्री रामनाथस्वामी मंदिर हिंदू धर्म के परम पावन तीर्थों में से एक है—यह एक साथ द्वादश ज्योतिर्लिंगों और भारत के चार धामों में सम्मिलित है।\n\n" +
                    "मंदिर के भीतर विश्व का सबसे लंबा लगभग 1,200 मीटर का स्तंभयुक्त गलियारा है, जिसमें 1,200 से अधिक नक्काशीदार ग्रेनाइट स्तंभ अद्भुत समरूपता में खड़े हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Revered in the Ramayana as the sacred shore where Lord Rama worshipped Lord Shiva after crossing back from Lanka—installing both the Ramalingam shaped by Goddess Sita and the Vishwalingam brought from Kailash by Hanuman—the monumental corridors and gopurams were richly expanded across centuries by Pandya, Jaffna, and Sethupathi rulers of Ramanathapuram.",
                "रामायण के अनुसार भगवान श्रीराम ने लंका विजय के उपरांत यहीं भगवान शिव की आराधना की थी, जहाँ माता सीता द्वारा निर्मित रामलिंगम और हनुमान जी द्वारा कैलाश से लाया गया विश्वलिंगम विराजमान हैं। पांड्य और सेतुपति शासकों ने इसके विशाल गलियारों का निर्माण कराया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today pilgrims begin with a serene dawn dip at Agnitheertham sea beach, bathe ritually across 22 sacred freshwater wells inside the temple, and journey eastward to Dhanushkodi—the ethereal sandbar tip where the Bay of Bengal meets the Indian Ocean.",
                "आज श्रद्धालु प्रातः अग्नितीर्थम समुद्र में स्नान कर मंदिर के भीतर 22 पावन कुओं के जल से स्नान करते हैं और पूर्वी छोर पर स्थित धनुषकोडी में बंगाल की खाड़ी व हिंद महासागर के संगम का दर्शन करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk slowly down the third corridor (Chokkatan Mandapam) early morning to marvel at the vanishing perspective of 1,200 carved pillars.\n• Drive out to Dhanushkodi's dramatic Arichal Munai sandspit where two oceans meet.\n• Pause safely along the Pamban road bridge viewpoint to admire trains crossing the open ocean.",
                "• प्रातः शांत समय में मंदिर के तीसरे स्तंभयुक्त गलियारे की अद्भुत शिल्प-रेखा को अवश्य निहारें।\n• दो महासागरों के संगम स्थल 'धनुषकोडी' (अरिचल मुनई) की यात्रा करना न भूलें।\n• पम्बन पुल से समुद्र के ऊपर गुजरती रेलगाड़ी का दृश्य अत्यंत मनमोहक होता है।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Rameswaram Railway Station (2 km) connects directly across Pamban Bridge to Madurai and Chennai.", "रामेश्वरम रेलवे स्टेशन (2 किमी) पम्बन पुल के माध्यम से मदुरै और चेन्नई से जुड़ा है।"),
                flight = LocalizedText("Madurai International Airport (175 km).", "मदुरै अंतरराष्ट्रीय हवाई अड्डा (175 किमी)।"),
                bus = LocalizedText("Frequent TNSTC buses operate from Madurai, Thanjavur, Kanniyakumari, and Chennai.", "मदुरै, तंजावुर, कन्याकुमारी और चेन्नई से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Dhanushkodi & Arichal Munai (20 km)", "धनुषकोडी और अरिचल मुनई (20 किमी)"),
                LocalizedText("Pamban Sea Bridge Viewpoint (12 km)", "पम्बन समुद्री पुल व्यूपॉइंट (12 किमी)"),
                LocalizedText("APJ Abdul Kalam National Memorial (4 km)", "डॉ. एपीजे अब्दुल कलाम राष्ट्रीय स्मारक (4 किमी)")
            ),
            latitude = 9.2881,
            longitude = 79.3174,
            rating = 4.9,
            wikiTitle = "Ramanathaswamy_Temple",
            commonsQuery = "Ramanathaswamy Temple Rameswaram corridor Tamil Nadu"
        ),

        // ================= PUDUCHERRY (in_py) =================
        TouristPlace(
            id = "in_promenade_beach_py",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            stateId = "in_py",
            name = LocalizedText("Promenade Beach & French Quarter", "प्रोमेनेड बीच और फ्रेंच क्वार्टर"),
            region = LocalizedText("Puducherry (White Town)", "पुदुचेरी (व्हाइट टाउन)"),
            tagline = LocalizedText(
                "Cobbled mustard-yellow bougainvillea lanes meeting a car-free seaside boulevard",
                "बोगनवेलिया से सजी पीली फ्रांसीसी गलियों और समुद्र किनारे पैदल सैरगाह का अनूठा संगम"
            ),
            overview = LocalizedText(
                "Hugging the Bay of Bengal along a 1.5-kilometer granite-boulder shoreline, Promenade Beach—also cherished as Rock Beach—forms the tranquil coastal front of Puducherry's historic White Town. Unlike crowded sandy shores, its wide paved promenade becomes wonderfully vehicle-free every evening, inviting locals and travelers to stroll past the Mahatma Gandhi statue, Old Lighthouse, and roaring ocean spray.\n\n" +
                    "One block inland unfolds the storybook grid of the French Quarter, where mustard-yellow colonial villas draped in crimson bougainvillea house quiet cafés, galleries, and the serene Sri Aurobindo Ashram.",
                "बंगाल की खाड़ी के किनारे 1.5 किलोमीटर लंबे चट्टानी तट के साथ फैला प्रोमेनेड बीच (रॉक बीच) पुदुचेरी के ऐतिहासिक व्हाइट टाउन का हृदय है। शाम के समय यहाँ की चौड़ी सड़क वाहनों के लिए बंद रहती है, जिससे पर्यटक महात्मा गांधी प्रतिमा और पुराने लाइटहाउस के पास समुद्री हवा का आनंद लेते हुए टहल सकते हैं।\n\n" +
                    "इसके ठीक पीछे फ्रेंच क्वार्टर की शांत गलियाँ पीली औपनिवेशिक इमारतों, बोगनवेलिया लताओं, कैफ़े और श्री अरबिंदो आश्रम से सजी हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Developed as France's primary Indian coastal settlement from 1674 CE onward, Pondicherry was meticulously laid out around perpendicular coastal boulevards separating the colonial Ville Blanche from the traditional Tamil Ville Noire before peacefully integrating into India in 1954.",
                "1674 ई. से भारत में प्रमुख फ्रांसीसी उपनिवेश रहे पुदुचेरी को ग्रिड प्रणाली के अनुसार बसाया गया था। 1954 में शांतिपूर्ण रूप से भारत में विलय के बाद भी इसने अपनी अनूठी इंडो-फ्रेंच वास्तुकला को संजोए रखा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Puducherry radiates unhurried coastal charm—blending Tamil temple heritage at Manakula Vinayagar Temple, Sri Aurobindo's spiritual silence, bicycle tours, and breezy sunrise chai on seaside rocks.",
                "आज पुदुचेरी साइकिल टूर, मनकुला विनायगर मंदिर की तमिल विरासत, श्री अरबिंदो आश्रम की शांति और समुद्र किनारे सूर्योदय की सैर के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Watch sunrise glow crimson behind the Old Lighthouse along the granite shore rocks.\n• Walk Rue Romain Rolland, Rue Suffren, and Rue Dumas in White Town on foot or bicycle.\n• Pause silently in the flower-filled courtyard of Sri Aurobindo Ashram nearby.",
                "• सूर्योदय के समय समुद्र की चट्टानों पर बैठकर उगते सूरज का दृश्य देखें।\n• व्हाइट टाउन की सुंदर गलियों (रियू रोमेन रोलां, रियू ड्यूमा) में पैदल या साइकिल से घूमें।\n• पास स्थित श्री अरबिंदो आश्रम के शांत प्रांगण का भ्रमण अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Puducherry Railway Station (1.2 km) connects to Chennai, Bengaluru, and Tirupati.", "पुदुचेरी रेलवे स्टेशन (1.2 किमी) चेन्नई, बेंगलुरु और तिरुपति से जुड़ा है।"),
                flight = LocalizedText("Puducherry Airport (6 km) or Chennai International Airport (145 km).", "पुदुचेरी हवाई अड्डा (6 किमी) या चेन्नई हवाई अड्डा (145 किमी)।"),
                bus = LocalizedText("Frequent PRTC and TNSTC Volvo buses run along East Coast Road from Chennai (3 hours).", "चेन्नई से ईस्ट कोस्ट रोड द्वारा हर समय बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sri Aurobindo Ashram (400 m)", "श्री अरबिंदो आश्रम (400 मीटर)"),
                LocalizedText("Arulmigu Manakula Vinayagar Temple (500 m)", "मनकुला विनायगर मंदिर (500 मीटर)"),
                LocalizedText("Bharathi Park & Botanical Garden (600 m)", "भारती पार्क (600 मीटर)")
            ),
            latitude = 11.9338,
            longitude = 79.8358,
            rating = 4.7,
            wikiTitle = "Promenade_Beach",
            commonsQuery = "Promenade Beach White Town Puducherry"
        ),
        TouristPlace(
            id = "in_auroville_matrimandir",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_py",
            name = LocalizedText("Auroville & Matrimandir", "ऑरोविल और मातृमंदिर"),
            region = LocalizedText("Auroville, Puducherry", "ऑरोविल, पुदुचेरी"),
            tagline = LocalizedText(
                "Iconic golden geodesic sphere symbolizing human unity amid serene reforested gardens",
                "हरियाली से भरे शांत उद्यान के बीच विश्व एकता और ध्यान का प्रतीक भव्य स्वर्ण गोला 'मातृमंदिर'"
            ),
            overview = LocalizedText(
                "Emerging through lush reforested tropical groves just north of Puducherry, Auroville stands as an extraordinary universal township dedicated to human unity beyond creed or nationality. At its tranquil geographic and spiritual center rises Matrimandir—a monumental 36-meter flattened golden sphere clad in gilded discs glistening like an earthly sun.\n\n" +
                    "Inside lies a hushed white-marble Inner Chamber illuminated solely by a single shaft of natural sunlight channeled through roof lenses onto a pure solid crystal globe, offering visitors an atmosphere of profound stillness.",
                "पुदुचेरी के उत्तर में हरियाली से सजे वनों के बीच बसा 'ऑरोविल' मानव एकता को समर्पित एक अद्वितीय अंतरराष्ट्रीय नगर है। इसके शांत केंद्र में 'मातृमंदिर' स्थित है—सोने की चमकीली डिस्क से ढका एक विशाल 36 मीटर का गोला जो उगते सूर्य जैसा प्रतीत होता है।\n\n" +
                    "इसके भीतर सफेद संगमरमर से बना अत्यंत शांत ध्यान कक्ष है, जहाँ छत से छनकर आने वाली सूर्य की एक प्राकृतिक किरण शुद्ध स्फटिक गोले को प्रकाशित करती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1968 by Mirra Alfassa ('The Mother'), spiritual collaborator of Sri Aurobindo, and designed architecturally by Roger Anger, Auroville began on barren eroded red earth where residents of dozens of nationalities planted over three million trees while building Matrimandir over three decades.",
                "1968 में श्री अरबिंदो की आध्यात्मिक सहयोगी मीरा अल्फासा ('द मदर') द्वारा स्थापित और वास्तुकार रोजर एंगर द्वारा डिज़ाइन किए गए ऑरोविल की बंजर भूमि पर विश्व भर से आए लोगों ने लाखों पेड़ लगाकर हरा-भरा वन तैयार किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Auroville inspires visitors with sustainable architecture, pottery studios, organic bakeries, handmade paper crafts, and the serene Matrimandir Viewing Point set beside a spreading banyan tree.",
                "आज ऑरोविल टिकाऊ वास्तुकला, मिट्टी के बर्तन कला, जैविक कैफ़े, हस्तनिर्मित कागज और विशाल बरगद के वृक्ष के पास बने मातृमंदिर व्यूइंग पॉइंट के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pick up a free viewing-point pass at the Auroville Visitors Centre and watch the orientation film first.\n• If wishing to enter the Inner Meditation Chamber, request a free booking pass several days ahead via Auroville's official portal.\n• Maintain complete silence around the Matrimandir Peace Area.",
                "• पहले ऑरोविल विजिटर्स सेंटर से निःशुल्क व्यूइंग पॉइंट पास प्राप्त करें और परिचय फिल्म देखें।\n• यदि आप भीतर ध्यान कक्ष में जाना चाहते हैं, तो कुछ दिन पहले ऑनलाइन पास आरक्षित करें।\n• मातृमंदिर शांति क्षेत्र में पूर्ण मौन बनाए रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Puducherry Railway Station (12 km) or Tindivanam (35 km).", "पुदुचेरी रेलवे स्टेशन (12 किमी) या तिंडीवनम (35 किमी)।"),
                flight = LocalizedText("Puducherry Airport (9 km) or Chennai International Airport (140 km).", "पुदुचेरी हवाई अड्डा (9 किमी) या चेन्नई हवाई अड्डा (140 किमी)।"),
                bus = LocalizedText("Easy auto-rickshaw, scooter, or cab ride 25 minutes north from Puducherry town.", "पुदुचेरी शहर से लगभग 25 मिनट की दूरी पर स्थानीय वाहनों से सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Serenity Beach (5 km)", "सेरेनिटी बीच (5 किमी)"),
                LocalizedText("Sadhana Forest Eco-Community (4 km)", "साधना फॉरेस्ट इको-कम्युनिटी (4 किमी)"),
                LocalizedText("Promenade Beach, White Town (11 km)", "प्रोमेनेड बीच, व्हाइट टाउन (11 किमी)")
            ),
            latitude = 12.0069,
            longitude = 79.8105,
            rating = 4.8,
            wikiTitle = "Matrimandir",
            commonsQuery = "Matrimandir Auroville Puducherry"
        ),
        TouristPlace(
            id = "in_paradise_beach_py",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            stateId = "in_py",
            name = LocalizedText("Paradise Beach & Chunnambar", "पैराडाइज़ बीच और चुन्नंबर बैकवाटर"),
            region = LocalizedText("Chunnambar, Puducherry", "चुन्नंबर, पुदुचेरी"),
            tagline = LocalizedText(
                "Boat-accessed golden sandbar island separating peaceful mangrove backwaters from azure surf",
                "मैंग्रोव बैकवाटर में नाव यात्रा द्वारा पहुँचने वाला शांत सुनहरी रेत वाला द्वीप समुद्र तट"
            ),
            overview = LocalizedText(
                "Tucked south of Puducherry where the serene Chunnambar River widens into lush mangrove-bordered backwaters, Paradise Beach feels genuinely worlds away from city highways. Reaching this isolated golden sandbar involves an enchanting twenty-minute boat glide across calm emerald creeks lined with palms and coastal herons.\n\n" +
                    "On arrival, soft untouched sand stretches beside gentle aquamarine Bay of Bengal rollers—ideal for peaceful barefoot walks, shaded thatched-hut relaxation, and beach volleyball.",
                "पुदुचेरी के दक्षिण में चुन्नंबर नदी के शांत मैंग्रोव बैकवाटर के पार स्थित पैराडाइज़ बीच शहर की हलचल से दूर एक अद्भुत द्वीप जैसा अनुभव देता है। यहाँ पहुँचने के लिए शांत बैकवाटर से होकर लगभग 20 मिनट की नाव की सैर करनी होती है।\n\n" +
                    "तट पर उतरते ही मुलायम सुनहरी रेत, नीला समुद्र और शांत वातावरण पैदल सैर व विश्राम के लिए स्वर्गीय अनुभूति कराते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Long known locally as Plage Paradiso along the historic Ariyankuppam coastal lagoon—near ancient Arikamedu where Roman Mediterranean ships traded two millennia ago—the sandbar was thoughtfully developed as an eco-friendly boat-access coastal reserve.",
                "प्राचीन काल में रोमन व्यापार केंद्र रहे अरिकामेडु और अरियानकुप्पम लैगून के पास स्थित इस तट को 'प्लेज पैराडिसो' के नाम से जाना जाता है और इसे शांत इको-तट के रूप में विकसित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Chunnambar Boathouse serves as the gateway for backwater kayaking, houseboat cruises, and ferry trips across to Paradise Beach, making it Puducherry's favorite sun-drenched day escape.",
                "आज चुन्नंबर बोटहाउस बैकवाटर कयाकिंग और पैराडाइज़ बीच फेरी यात्रा का प्रमुख केंद्र है, जहाँ परिवार और पर्यटक दिनभर आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take an early morning ferry from Chunnambar Boathouse to enjoy quiet sandbars before afternoon crowds.\n• Visit nearby Arikamedu archaeological ruins to see traces of 2,000-year-old Indo-Roman trade.\n• Carry hats, reef-safe sunscreen, and drinking water for the breezy open shoreline.",
                "• सुबह की शुरुआती नाव पकड़ें ताकि शांत और कम भीड़ वाले तट का आनंद मिल सके।\n• पास ही स्थित 2,000 वर्ष पुराने भारत-रोमन व्यापार स्थल 'अरिकामेडु' के अवशेष देखें।\n• खुले समुद्र तट के लिए टोपी और पीने का पानी साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Puducherry Railway Station (8 km from Chunnambar Boathouse).", "पुदुचेरी रेलवे स्टेशन (चुन्नंबर बोटहाउस से 8 किमी)।"),
                flight = LocalizedText("Puducherry Airport (13 km) or Chennai International Airport (152 km).", "पुदुचेरी हवाई अड्डा (13 किमी) या चेन्नई हवाई अड्डा (152 किमी)।"),
                bus = LocalizedText("Buses and autos along Cuddalore Road (NH-32) drop directly at Chunnambar Boathouse.", "कुड्डालोर रोड (NH-32) द्वारा चुन्नंबर बोटहाउस तक बसें व ऑटो आसानी से पहुँचते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Arikamedu Archaeological Site (4 km)", "अरिकामेडु पुरातात्विक स्थल (4 किमी)"),
                LocalizedText("Ousteri Lake Bird Sanctuary (13 km)", "औस्टेरी झील पक्षी अभयारण्य (13 किमी)"),
                LocalizedText("Promenade Beach, Puducherry (8 km)", "प्रोमेनेड बीच (8 किमी)")
            ),
            latitude = 11.8749,
            longitude = 79.8199,
            rating = 4.6,
            wikiTitle = "Paradise_Beach,_Pondicherry",
            commonsQuery = "Paradise Beach Chunnambar Puducherry"
        ),

        // ================= LAKSHADWEEP (in_ld) =================
        TouristPlace(
            id = "in_bangaram_atoll",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            stateId = "in_ld",
            name = LocalizedText("Bangaram Atoll Lagoon", "बंगाराम एटोल लैगून"),
            region = LocalizedText("Bangaram, Lakshadweep", "बंगाराम, लक्षद्वीप"),
            tagline = LocalizedText(
                "Teardrop coral island floating inside a crystal-clear turquoise lagoon ringed by live reefs",
                "जीवंत प्रवाल भित्तियों से घिरे काँच जैसे पारदर्शी नीले लैगून के बीच बसा अद्भुत कोरल द्वीप"
            ),
            overview = LocalizedText(
                "Ringed by powdery white coral sand and floating like a jewel inside a vast, shallow turquoise lagoon, Bangaram Atoll is the quintessential coral paradise of Lakshadweep. Protected from heavy ocean swells by an encircling barrier reef, its translucent waters glow in dazzling gradients of aquamarine, jade, and sapphire.\n\n" +
                    "Beneath the calm surface flourish vibrant coral gardens teeming with parrotfish, eagle rays, and green sea turtles, while at night bioluminescent plankton sometimes shimmer faintly along the wet shoreline.",
                "मोती जैसी सफेद कोरल रेत और विशाल पारदर्शी नीले लैगून से घिरा बंगाराम द्वीप लक्षद्वीप का अनुपम रत्न है। चारों ओर फैली प्रवाल भित्ति (कोरल रीफ) गहरे समुद्र की लहरों को रोकती है, जिससे यहाँ का जल काँच की तरह शांत और रंग-बिरंगा दिखाई देता है।\n\n" +
                    "पानी के भीतर रंगीन कोरल उद्यान, समुद्री कछुए और मछलियाँ स्नॉर्कलिंग को जादुई बनाती हैं, और कभी-कभी रात में किनारे की लहरों में जैव-चमक (बायोल्यूमिनेसेंस) भी दिखती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Part of an ancient volcanic-subsidence coral atoll archipelago along the Laccadive Sea—referenced by medieval Arab and Kerala seafarers along trade routes—Bangaram remained a secluded uninhabited coconut grove until eco-conscious island tourism opened selectively in the late 20th century.",
                "प्राचीन समुद्री व्यापार मार्गों के बीच स्थित लक्षद्वीप के इस प्रवाल द्वीप समूह का हिस्सा बंगाराम लंबे समय तक निर्जन नारियल उपवन था, जिसे 20वीं सदी के अंत में सीमित व पर्यावरण-अनुकूल पर्यटन के लिए खोला गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Bangaram offers eco-sensitive island cottages, kayaking toward neighboring uninhabited Thinnakara sandbars, guided scuba diving, and hushed stargazing far from urban light pollution.",
                "आज बंगाराम पर्यावरण के अनुकूल कॉटेज, थिन्नाकारा रेत द्वीप तक कयाकिंग, स्कूबा डाइविंग और शांत तारों भरे आकाश के अवलोकन के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Obtain mandatory Lakshadweep Entry Permits before travel through SPORTS or authorized island operators.\n• Snorkel along the calm lagoon shelf to spot sea turtles and colorful reef fish.\n• Walk or kayak at low tide toward the dreamy white sandbanks facing Thinnakara.",
                "• लक्षद्वीप यात्रा से पूर्व आधिकारिक SPORTS पोर्टल या अधिकृत एजेंसी से प्रवेश परमिट अवश्य प्राप्त करें।\n• शांत लैगून में स्नॉर्कलिंग कर समुद्री कछुओं और रंगीन मछलियों को देखें।\n• कम ज्वार के समय थिन्नाकारा की ओर उभरते सफेद रेत के टीलों का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to mid-May (calm lagoon sea conditions)", "अक्टूबर से मध्य मई (शांत समुद्री मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest mainland railheads are Ernakulam Junction / Kochi (connected to ship departures).", "निकटतम मुख्य भूमि रेलवे स्टेशन एर्नाकुलम जंक्शन / कोच्चि है।"),
                flight = LocalizedText("Fly from Kochi (COK) to Agatti Airport (AGX), followed by a 45-minute speedboat transfer to Bangaram.", "कोच्चि (COK) से अगाती हवाई अड्डे (AGX) की उड़ान, तत्पश्चात 45 मिनट की स्पीडबोट यात्रा।"),
                bus = LocalizedText("Inter-island passenger ships also operate from Kochi to Lakshadweep atolls.", "कोच्चि से लक्षद्वीप के द्वीपों के लिए यात्री जहाज भी चलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Thinnakara Island Sandbank (4 km by boat)", "थिन्नाकारा द्वीप (नाव से 4 किमी)"),
                LocalizedText("Parali I & II Islets (3 km)", "पराली द्वीप समूह (3 किमी)"),
                LocalizedText("Agatti Island Lagoon (14 km)", "अगाती द्वीप लैगून (14 किमी)")
            ),
            latitude = 10.9377,
            longitude = 72.2889,
            rating = 4.9,
            wikiTitle = "Bangaram_Atoll",
            commonsQuery = "Bangaram Island Lagoon Lakshadweep"
        ),
        TouristPlace(
            id = "in_agatti_island",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            stateId = "in_ld",
            name = LocalizedText("Agatti Island Lagoon", "अगाती द्वीप लैगून"),
            region = LocalizedText("Agatti, Lakshadweep", "अगाती, लक्षद्वीप"),
            tagline = LocalizedText(
                "Lakshadweep's breathtaking turquoise gateway famed for coral reefs, lagoons, and island hospitality",
                "लक्षद्वीप का खूबसूरत प्रवेश द्वार जो चमकीले नीले लैगून, कोरल रीफ और द्वीपीय संस्कृति के लिए जाना जाता है"
            ),
            overview = LocalizedText(
                "Even before landing on Agatti's dramatic airstrip stretching between azure sea and turquoise lagoon, travelers gaze down upon one of India's most extraordinary tropical panoramas. A slender eight-kilometer ribbon of coconut palms and gleaming white coral sand, Agatti sits cradled inside a vast shallow lagoon reflecting tropical skies.\n\n" +
                    "Gentle waves make its sheltered western lagoon ideal for glass-bottom boating, snorkeling, kayaking, and cycling along quiet island lanes beside warm Mahl and Malayalam-speaking island communities.",
                "अगाती की अनूठी हवाई पट्टी पर उतरते समय ही दोनों ओर फैले गहरे नीले समुद्र और फिरोजी लैगून का दृश्य अद्भुत रोमांच भर देता है। नारियल के पेड़ों और सफेद मूंगे की रेत की लगभग 8 किमी लंबी इस पट्टी के चारों ओर शांत उथला लैगून फैला है।\n\n" +
                    "यहाँ ग्लास-बॉटम बोटिंग, स्नॉर्कलिंग, कयाकिंग और द्वीप की शांत गलियों में साइकिल की सैर बेहद आनंददायक होती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Settled centuries ago by seafaring families from Kerala's Malabar coast, Agatti thrived historically on traditional pole-and-line tuna fishing and coir craftsmanship before its coral-ringed airport opened in 1988, becoming Lakshadweep's sole commercial aviation gateway.",
                "सदियों पहले केरल के मालाबार तट से आए नाविक परिवारों द्वारा बसे अगाती में पारंपरिक टूना मछली पकड़ने और नारियल जटा (कॉयर) उद्योग का गहरा इतिहास है। 1988 में इसके हवाई अड्डे के शुरू होने से यह लक्षद्वीप का प्रमुख प्रवेश द्वार बना।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Agatti welcomes travelers with peaceful beachfront eco-stays, local tuna dishes flavored with coconut, fresh lagoon cruises to Kalpitti Island, and golden sunsets melting into the Arabian Sea.",
                "आज अगाती शांत बीच स्टे, स्थानीय नारियल-आधारित व्यंजनों, कलपिट्टी द्वीप की नाव यात्रा और अरब सागर के सुनहरे सूर्यास्त के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrange your Lakshadweep Entry Permit well ahead along with confirmed island accommodation.\n• Take a shallow glass-bottom boat excursion over live coral beds off the western lagoon.\n• Walk or cycle to southern Kalpitti Islet tip at low tide for serene shell-strewn vistas.",
                "• लक्षद्वीप प्रवेश परमिट और आवास की बुकिंग यात्रा से पहले ही सुनिश्चित कर लें।\n• पश्चिमी लैगून में ग्लास-बॉटम बोट से जीवंत प्रवाल भित्तियों का नजारा देखें।\n• कम ज्वार के समय दक्षिणी छोर पर कलपिट्टी द्वीप की शांत सुंदरता निहारें।"
            ),
            bestTimeToVisit = LocalizedText("October to May", "अक्टूबर से मई"),
            howToReach = HowToReach(
                train = LocalizedText("Mainland rail connectivity via Ernakulam / Kochi before sea or air transfer.", "मुख्य भूमि से रेल संपर्क कोच्चि (एर्नाकुलम) तक है।"),
                flight = LocalizedText("Agatti Airport (AGX) connects directly with Kochi International Airport (COK).", "अगाती हवाई अड्डा (AGX) कोच्चि अंतरराष्ट्रीय हवाई अड्डे से सीधी उड़ान द्वारा जुड़ा है।"),
                bus = LocalizedText("Bicycle rentals and electric auto-rickshaws serve movement across the 8 km island.", "द्वीप पर घूमने के लिए साइकिल और ई-रिक्शा प्रमुख साधन हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kalpitti Islet Lagoon (2 km south)", "कलपिट्टी द्वीप (2 किमी दक्षिण)"),
                LocalizedText("Agatti Museum & Coral Craft Centre (2 km)", "अगाती संग्रहालय (2 किमी)"),
                LocalizedText("Bangaram Atoll (14 km by boat)", "बंगाराम एटोल (नाव से 14 किमी)")
            ),
            latitude = 10.8588,
            longitude = 72.1943,
            rating = 4.8,
            wikiTitle = "Agatti_Island",
            commonsQuery = "Agatti Island Lakshadweep Lagoon"
        ),
        TouristPlace(
            id = "in_minicoy_lighthouse",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_ld",
            name = LocalizedText("Minicoy Island & Lighthouse", "मिनिकॉय द्वीप और ऐतिहासिक लाइटहाउस"),
            region = LocalizedText("Minicoy (Maliku), Lakshadweep", "मिनिकॉय (मलिकू), लक्षद्वीप"),
            tagline = LocalizedText(
                "Southernmost crescent-shaped atoll famed for its 1885 white lighthouse and Mahl culture",
                "1885 में बने सफेद प्रकाशस्तंभ और अनूठी महल (Mahl) संस्कृति के लिए प्रसिद्ध दक्षिणी प्रवाल द्वीप"
            ),
            overview = LocalizedText(
                "Curling gracefully at the southernmost edge of Lakshadweep across the Nine Degree Channel, Minicoy—known locally as Maliku—combines serene turquoise waters with a richly distinctive cultural heritage. Towering above dense coconut groves at its southern tip stands the iconic 50-meter white Minicoy Lighthouse built in 1885, whose spiral climb opens onto sweeping 360-degree panoramas of reef-ringed ocean.\n\n" +
                    "Unlike northern islands, Minicoy's spotless villages (athiris) speak Mahl—closely linked to Divehi—and craft intricately painted racing snake-boats (Jahadhoni) launched joyously across the lagoon.",
                "नाइन डिग्री चैनल के पार लक्षद्वीप के सबसे दक्षिणी छोर पर अर्धचंद्राकार बसा मिनिकॉय (स्थानीय नाम 'मलिकू') अद्वितीय समुद्री सौंदर्य और विशिष्ट संस्कृति का धनी है। इसके दक्षिणी सिरे पर 1885 में निर्मित 50 मीटर ऊँचा सफेद लाइटहाउस खड़ा है, जिसके शीर्ष से प्रवाल भित्तियों व नीले सागर का 360-डिग्री दृश्य दिखता है।\n\n" +
                    "उत्तरी द्वीपों से अलग, यहाँ की स्वच्छ बस्तियों (अथिरी) में 'महल' भाषा बोली जाती है और रंग-बिरंगी 'जहाधोनी' नौकाओं का निर्माण होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Standing along busy Arabian Sea maritime lanes linking India with East Africa and the Red Sea, Minicoy saw the British Trinity House construct its majestic masonry lighthouse in 1885—later handed over to India in 1956—to guide vessels safely past treacherous coral reefs.",
                "भारत और पूर्वी अफ्रीका के व्यस्त समुद्री मार्ग पर स्थित होने के कारण नाविकों को खतरनाक प्रवाल चट्टानों से बचाने हेतु 1885 में ब्रिटिश काल में इस भव्य लाइटहाउस का निर्माण किया गया, जिसे 1956 में भारत को सौंपा गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today visitors enjoy serene lagoon kayaking, guided dives near historic shipwrecks, traditional Lava folk dances, and witnessing Minicoy's celebrated community village harmony.",
                "आज मिनिकॉय में शांत लैगून कयाकिंग, पारंपरिक लावा नृत्य, रंगीन नौका दौड़ और सामुदायिक स्वच्छता यात्रियों को गहराई से प्रभावित करती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb the historic 1885 lighthouse spiral staircase for unforgettable views of coral reefs and coconut palms.\n• Explore brightly painted village houses across traditional athiris and watch Jahadhoni boat craftsmanship.\n• Book multi-island ship cruises (like MV Kavaratti) or official Lakshadweep packages ahead with permit.",
                "• 1885 में बने लाइटहाउस की घुमावदार सीढ़ियों से ऊपर जाकर पूरे द्वीप व कोरल रीफ का नजारा अवश्य देखें।\n• पारंपरिक 'अथिरी' बस्तियों में रंग-बिरंगे घरों और जहाधोनी नौकाओं की कलाकारी निहारें।\n• कोच्चि से यात्री जहाज और आधिकारिक परमिट की व्यवस्था पहले से करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Kochi / Ernakulam Railway Station serves as the mainland boarding port.", "मुख्य भूमि पर कोच्चि / एर्नाकुलम रेलवे स्टेशन प्रमुख प्रस्थान केंद्र है।"),
                flight = LocalizedText("Fly to Kochi (COK) or Agatti (AGX), with helicopter/ship links connecting onward to Minicoy.", "कोच्चि या अगाती हवाई अड्डे के बाद यात्री जहाज या हेलीकॉप्टर संपर्क।"),
                bus = LocalizedText("Regular passenger ships operate from Kochi Port to Minicoy via SPORTS.", "कोच्चि बंदरगाह से मिनिकॉय के लिए नियमित यात्री जहाज चलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Viringili Island Lagoon (2 km across water)", "विरिंगिली द्वीप लैगून (2 किमी)"),
                LocalizedText("Tuna Canning Heritage Point (4 km)", "टूना कैनिंग प्वाइंट (4 किमी)"),
                LocalizedText("Minicoy Lagoon Jetty Promenade (5 km)", "मिनिकॉय लैगून जेटी (5 किमी)")
            ),
            latitude = 8.2738,
            longitude = 73.0496,
            rating = 4.7,
            wikiTitle = "Minicoy_Island",
            commonsQuery = "Minicoy Island Lighthouse Lakshadweep"
        ),

        // ================= ANDAMAN & NICOBAR EXTRAS (in_an) =================
        TouristPlace(
            id = "in_cellular_jail",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_an",
            name = LocalizedText("Cellular Jail National Memorial", "सेल्यूलर जेल राष्ट्रीय स्मारक (काला पानी)"),
            region = LocalizedText("Sri Vijaya Puram (Port Blair), A&N Islands", "श्री विजय पुरम (पोर्ट ब्लेयर), अंडमान एवं निकोबार"),
            tagline = LocalizedText(
                "Hallowed colonial-era panopticon prison honoring India's freedom fighters at Kala Pani",
                "'काला पानी' के रूप में प्रसिद्ध स्वतंत्रता सेनानियों के बलिदान का पावन राष्ट्रीय स्मारक"
            ),
            overview = LocalizedText(
                "Standing solemnly beside the turquoise waters of Port Blair (Sri Vijaya Puram), the Cellular Jail National Memorial—immortalized in Indian memory as Kala Pani—is a deeply moving pilgrimage into the nation's struggle for freedom. Built in radiating brick spokes around a central watchtower so prisoners could never communicate even across corridors, three of its seven massive wings survive today.\n\n" +
                    "Walking quietly past Veer Savarkar's solitary cell, Batukeshwar Dutt's wing, and the shaded photo galleries brings tears and reverence, culminating each evening in a powerful open-air Sound and Light narration beneath the giant peepal tree.",
                "श्री विजय पुरम (पोर्ट ब्लेयर) के नीले समुद्र के किनारे खड़ा सेल्यूलर जेल राष्ट्रीय स्मारक—जिसे इतिहास में 'काला पानी' के नाम से जाना जाता है—भारत के स्वतंत्रता संग्राम के अदम्य साहस और बलिदान का पावन तीर्थ है। एक केंद्रीय प्रहरी स्तंभ के चारों ओर साइकिल के पहिये की तीलियों जैसी सात शाखाओं में बनी इस जेल की तीन शाखाएँ आज स्मारक के रूप में सुरक्षित हैं।\n\n" +
                    "वीर सावरकर और बटुकेश्वर दत्त जैसी महान विभूतियों की कोठरियों, संग्रहालय दीर्घाओं और संध्याकालीन लाइट एंड साउंड शो को देखना प्रत्येक भारतीय के लिए भावुक कर देने वाला अनुभव होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed between 1896 and 1906 by the British colonial administration using brick shipped from Burma, Cellular Jail isolated hundreds of Indian revolutionaries—including Vinayak Damodar Savarkar, Barindra Kumar Ghosh, Ullaskar Dutta, and Yogendra Shukla—across tiny solitary 4.5-by-2.7-meter cells until the remaining political prisoners were repatriated by 1938.",
                "1896 से 1906 के बीच ब्रिटिश शासन द्वारा निर्मित इस जेल में विनायक दामोदर सावरकर, बारींद्र कुमार घोष और योगेंद्र शुक्ल जैसे अनेक क्रांतिकारियों को एकांत कोठरियों में अमानवीय यातनाएँ दी गईं। 1938 में राजनीतिक कैदियों की वापसी हुई और 1979 में इसे राष्ट्रीय स्मारक घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Declared a National Memorial in 1979, Cellular Jail welcomes visitors with meticulous historical exhibits, the Swatantraya Jyoti eternal flame, and bilingual evening light shows recounting the courage of Kala Pani heroes.",
                "1979 में राष्ट्रीय स्मारक घोषित होने के बाद आज यहाँ स्वतंत्रता ज्योति, ऐतिहासिक प्रदर्शनी और हिंदी व अंग्रेजी में लाइट एंड साउंड शो आयोजित होते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit the museum wing first in the afternoon, then stay for the stirring evening Sound & Light Show.\n• Walk up to the central watchtower dome for views across all radiating wings and the nearby sea.\n• Combine easily with a short ferry crossing to Ross Island (Netaji Subhas Chandra Bose Dweep).",
                "• दोपहर बाद संग्रहालय का भ्रमण करें और शाम को प्रांगण में होने वाला लाइट एंड साउंड शो अवश्य देखें।\n• केंद्रीय मीनार से जेल की बनावट और पास के समुद्र का दृश्य देखें।\n• पास की जेट्टी से नेताजी सुभाष चंद्र बोस द्वीप (रॉस आइलैंड) की नाव यात्रा भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("October to May", "अक्टूबर से मई"),
            howToReach = HowToReach(
                train = LocalizedText("No rail network on the islands; mainland departures connect via Chennai, Kolkata, and Visakhapatnam ports.", "द्वीपों पर रेल सेवा नहीं है; मुख्य भूमि से समुद्री जहाज चेन्नई, कोलकाता व विशाखापत्तनम से चलते हैं।"),
                flight = LocalizedText("Veer Savarkar International Airport, Sri Vijaya Puram (Port Blair) is just 4 km away.", "वीर सावरकर अंतरराष्ट्रीय हवाई अड्डा, श्री विजय पुरम मात्र 4 किमी दूर है।"),
                bus = LocalizedText("Local taxis, auto-rickshaws, and municipal buses connect Aberdeen Bazaar directly to Cellular Jail.", "एबरडीन बाज़ार से ऑटो, टैक्सी व स्थानीय बसें आसानी से उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Netaji Subhas Chandra Bose Island / Ross Island (2 km by ferry)", "नेताजी सुभाष चंद्र बोस द्वीप / रॉस आइलैंड (नाव से 2 किमी)"),
                LocalizedText("Marina Park & Aberdeen Clock Tower (500 m)", "मरीना पार्क (500 मीटर)"),
                LocalizedText("Chidiya Tapu Sunset Point (25 km)", "चिड़िया टापू सनसेट पॉइंट (25 किमी)")
            ),
            latitude = 11.6742,
            longitude = 92.7460,
            rating = 4.9,
            wikiTitle = "Cellular_Jail",
            commonsQuery = "Cellular Jail Port Blair Andaman"
        ),
        TouristPlace(
            id = "in_mahatma_gandhi_marine_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_an",
            name = LocalizedText("Mahatma Gandhi Marine National Park (Wandoor)", "महात्मा गांधी मरीन नेशनल पार्क (वंडूर)"),
            region = LocalizedText("Wandoor, South Andaman", "वंडूर, दक्षिण अंडमान"),
            tagline = LocalizedText(
                "Pristine sanctuary of 15 coral islands sheltering Jolly Buoy's luminous reef gardens",
                "जॉली बॉय द्वीप की जीवंत प्रवाल भित्तियों और 15 अछूते उष्णकटिबंधीय द्वीपों का समुद्री राष्ट्रीय उद्यान"
            ),
            overview = LocalizedText(
                "Spanning 281 square kilometers of emerald bays, mangrove creeks, and 15 uninhabited coral islands off Wandoor in South Andaman, Mahatma Gandhi Marine National Park is one of India's finest marine sanctuaries. Glass-bottom boats glide cleanly out from Wandoor Jetty toward celebrated Jolly Buoy and Red Skin islands, where zero-plastic conservation rules keep the underwater world astonishingly clear.\n\n" +
                    "Looking into crystalline shallows reveals sprawling brain corals, staghorn reefs, sea anemones, clownfish, and giant clams framed by dense tropical rainforests hugging powdery white shores.",
                "दक्षिण अंडमान के वंडूर के पास 281 वर्ग किमी में फैला महात्मा गांधी मरीन नेशनल पार्क 15 निर्जन द्वीपों और मैंग्रोव खाड़ियों का अद्भुत समुद्री अभयारण्य है। वंडूर जेटी से नाव द्वारा विश्वप्रसिद्ध जॉली बॉय और रेड स्किन द्वीपों तक पहुँचा जाता है, जहाँ सख्त प्लास्टिक-मुक्त नियम पानी को काँच जैसा स्वच्छ रखते हैं।\n\n" +
                    "उथले पारदर्शी जल में रंगीन कोरल, क्लॉउनफिश और समुद्री जीवों को ग्लास-बॉटम बोट या स्नॉर्कलिंग से करीब से देखा जा सकता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Established in 1983 under India's Wildlife Protection Act to safeguard fragile coral reefs and endangered hawksbill, green, and leatherback sea turtle nesting grounds, the park rotates visitor access seasonally between Jolly Buoy and Red Skin islands so reefs recover naturally.",
                "प्रवाल भित्तियों और संकटग्रस्त समुद्री कछुओं के प्रजनन स्थलों की रक्षा हेतु 1983 में स्थापित इस उद्यान में प्रवालों के प्राकृतिक संरक्षण के लिए जॉली बॉय और रेड स्किन द्वीपों को बारी-बारी से पर्यटकों के लिए खोला जाता है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Wandoor sets the gold standard for plastic-free marine eco-tourism in India—every bag is checked before boarding so pristine coral gardens endure for future generations.",
                "आज वंडूर भारत में प्लास्टिक-मुक्त समुद्री इको-टूरिज्म का आदर्श मॉडल है, जहाँ नाव में चढ़ने से पहले सख्त पर्यावरण जांच की जाती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book Jolly Buoy / Red Skin Island ferry and Forest Department permit early at Port Blair.\n• Avoid all single-use plastic (reusable steel bottles are provided/encouraged at Wandoor).\n• Enjoy Wandoor Beach sunset right beside the jetty before heading back to town.",
                "• जॉली बॉय / रेड स्किन द्वीप का परमिट और नाव बुकिंग एक दिन पहले करा लें।\n• किसी भी प्रकार का सिंगल-यूज प्लास्टिक साथ न ले जाएँ।\n• वापसी से पहले वंडूर समुद्र तट पर शांत सूर्यास्त का आनंद अवश्य लें।"
            ),
            bestTimeToVisit = LocalizedText("November to April (Jolly Buoy open Nov–May; Red Skin May–Oct)", "नवंबर से अप्रैल (जॉली बॉय नवंबर-मई में खुलता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Reached via flight/ship to Port Blair first (no rail line on Andaman Islands).", "अंडमान द्वीपों में रेल सेवा नहीं है; पहले पोर्ट ब्लेयर पहुँचना होता है।"),
                flight = LocalizedText("Veer Savarkar International Airport, Sri Vijaya Puram (26 km from Wandoor Jetty).", "वीर सावरकर अंतरराष्ट्रीय हवाई अड्डा (वंडूर जेटी से 26 किमी)।"),
                bus = LocalizedText("Regular STS public buses and hired cabs run 45 minutes southwest from Port Blair to Wandoor.", "पोर्ट ब्लेयर से वंडूर के लिए 45 मिनट की दूरी पर बसें व टैक्सियाँ उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Wandoor Beach (1 km)", "वंडूर बीच (1 किमी)"),
                LocalizedText("Chidiya Tapu Biological Park (34 km)", "चिड़िया टापू बायोलॉजिकल पार्क (34 किमी)"),
                LocalizedText("Samudrika Marine Museum, Port Blair (27 km)", "समुद्रिका मरीन म्यूज़ियम (27 किमी)")
            ),
            latitude = 11.5844,
            longitude = 92.6164,
            rating = 4.9,
            wikiTitle = "Mahatma_Gandhi_Marine_National_Park",
            commonsQuery = "Jolly Buoy Island Mahatma Gandhi Marine National Park Andaman"
        )
    )
}
