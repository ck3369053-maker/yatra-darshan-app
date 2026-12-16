package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaSouthPart1 {
    val places: List<TouristPlace> = listOf(
        // ================= TELANGANA (in_ts) =================
        TouristPlace(
            id = "in_charminar_hyderabad",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_ts",
            name = LocalizedText("Charminar & Golconda Fort", "चारमीनार और गोलकोंडा किला"),
            region = LocalizedText("Hyderabad, Telangana", "हैदराबाद, तेलंगाना"),
            tagline = LocalizedText(
                "Iconic four-minaret Indo-Islamic emblem and legendary diamond-trading hill citadel",
                "चार मीनारों वाला विश्वप्रसिद्ध स्मारक और कभी हीरों के व्यापार के लिए प्रसिद्ध गोलकोंडा दुर्ग"
            ),
            overview = LocalizedText(
                "Rising gracefully in limestone, granite, and pulverized marble stucco at the bustling heart of Hyderabad's Old City, Charminar is one of India's most instantly recognizable architectural monuments. Its four soaring 56-meter minarets topped by lotus domes crown grand pointed arches overlooking the glittering bangle stalls of Laad Bazaar and aromatic Irani tea houses.\n\n" +
                    "Ten kilometers west sprawls mighty Golconda Fort, a granite hill citadel renowned for astonishing acoustic engineering—a single handclap beneath the entry pavilion echoes crisp and clear a full kilometer uphill to the royal palace.",
                "हैदराबाद के पुराने शहर के जीवंत केंद्र में स्थित चारमीनार अपनी चार 56 मीटर ऊँची मीनारों और भव्य मेहराबों के साथ भारत के सबसे प्रसिद्ध स्मारकों में से एक है। इसके चारों ओर लाड बाज़ार की रंगीन चूड़ियों की दुकानें और ऐतिहासिक ईरानी चाय की खुशबू फैली रहती है।\n\n" +
                    "शहर के पश्चिम में स्थित विशाल गोलकोंडा किला अपनी अद्भुत ध्वनि-इंजीनियरिंग के लिए प्रसिद्ध है—प्रवेश द्वार पर ताली बजाने की गूँज पहाड़ी के शीर्ष महल तक सुनाई देती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Sultan Muhammad Quli Qutb Shah erected Charminar in 1591 CE to mark the founding of Hyderabad and celebrate the end of a devastating plague. Meanwhile, Golconda evolved from a Kakatiya mud fort into the impregnable 16th-century Qutb Shahi capital whose legendary mines gifted the world the Koh-i-Noor and Hope diamonds.",
                "सुल्तान मुहम्मद कुली कुतुब शाह ने 1591 ई. में हैदराबाद शहर की स्थापना और प्लेग की समाप्ति के उपलक्ष्य में चारमीनार का निर्माण कराया। गोलकोंडा किला काकतीय काल से विकसित होकर कुतुब शाही सल्तनत की राजधानी बना, जहाँ की खानों से विश्वप्रसिद्ध कोहिनूर हीरा निकला था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Hyderabad seamlessly fuses tech-hub dynamism with living Deccani warmth—from pearl bazaars and royal Chowmahalla courtyards to illuminated evening sound shows atop Golconda's ramparts.",
                "आज हैदराबाद आधुनिक तकनीक और दक्कनी तहज़ीब का अद्भुत संगम है, जहाँ मोतियों के बाज़ार, चौमहल्ला पैलेस और गोलकोंडा के शाम के लाइट एंड साउंड शो पर्यटकों को मंत्रमुग्ध करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Charminar at dusk when golden floodlights illuminate all four minarets beside Makkah Masjid.\n• Test the famous acoustic clap resonance inside Golconda Fort's Balahisar gate.\n• Explore Laad Bazaar for traditional lac bangles and nearby Chowmahalla Palace.",
                "• सूर्यास्त के बाद चारमीनार जाएँ जब रोशनी में नहाई चारों मीनारें और मक्का मस्जिद अद्भुत दिखती हैं।\n• गोलकोंडा किले के प्रवेश मंडप में ताली बजाकर ध्वनि-गूँज का चमत्कार अवश्य अनुभव करें।\n• पास स्थित लाड बाज़ार और चौमहल्ला पैलेस की सैर करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Hyderabad Deccan (Nampally), Secunderabad, and Kacheguda major rail hubs.", "हैदराबाद डेक्कन, सिकंदराबाद और काचीगुडा प्रमुख रेलवे स्टेशन हैं।"),
                flight = LocalizedText("Rajiv Gandhi International Airport, Shamshabad (22 km).", "राजीव गांधी अंतरराष्ट्रीय हवाई अड्डा, शमशाबाद (22 किमी)।"),
                bus = LocalizedText("Hyderabad Metro, TSRTC city buses, and cabs connect all heritage hubs.", "हैदराबाद मेट्रो और शहर की बसों से सहज परिवहन उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chowmahalla Palace (600 m from Charminar)", "चौमहल्ला पैलेस (चारमीनार से 600 मीटर)"),
                LocalizedText("Salar Jung Museum (2 km)", "सालार जंग संग्रहालय (2 किमी)"),
                LocalizedText("Qutb Shahi Tombs (2 km from Golconda)", "कुतुब शाही मकबरे (गोलकोंडा से 2 किमी)")
            ),
            latitude = 17.3616,
            longitude = 78.4747,
            rating = 4.8,
            wikiTitle = "Charminar",
            commonsQuery = "Charminar Hyderabad Golconda Fort Telangana"
        ),
        TouristPlace(
            id = "in_ramappa_temple",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_ts",
            name = LocalizedText("Ramappa UNESCO Temple", "रामप्पा मंदिर (यूनेस्को विश्व धरोहर)"),
            region = LocalizedText("Palampet, Mulugu, Telangana", "पालमपेट, मुलुगु, तेलंगाना"),
            tagline = LocalizedText(
                "800-year-old Kakatiya architectural marvel famous for floating bricks and musical stone pillars",
                "तैरने वाली हल्की ईंटों और संगीत की ध्वनि निकालने वाले नक्काशीदार स्तंभों वाला 800 वर्ष पुराना काकतीय मंदिर"
            ),
            overview = LocalizedText(
                "Set amid serene palm-fringed paddy fields near Ramappa Lake in Telangana's Mulugu district, the Rudreswara (Ramappa) Temple is a breathtaking triumph of medieval Kakatiya engineering and artistry. Built atop a distinctive star-shaped sandstone platform, its sanctuary shikhara uses miraculous porous 'floating bricks' light enough to float on water—reducing structural weight on the foundation.\n\n" +
                    "Inside the mandapa, black basalt pillars carved with graceful Perini dancers appear almost metallic in sheen, while sculpted bracket figures outside stand poised like living stone poetry.",
                "तेलंगाना के मुलुगु जिले में शांत रामप्पा झील के किनारे स्थित रुद्रेश्वर (रामप्पा) मंदिर काकतीय स्थापत्य कला का अद्वितीय चमत्कार है। तारे के आकार वाले ऊँचे चबूतरे पर निर्मित इस मंदिर के शिखर में ऐसी छिद्रयुक्त 'तैरने वाली ईंटों' का प्रयोग हुआ है जो पानी पर तैर सकती हैं ताकि नींव पर भार कम रहे।\n\n" +
                    "गर्भगृह के बाहर काले बेसाल्ट पत्थरों पर उकेरी गई नर्तकी मूर्तियाँ धातु जैसी चमक रखती हैं और कुछ स्तंभ थपथपाने पर मधुर संगीत उत्पन्न करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 1213 CE during the reign of Kakatiya monarch Ganapati Deva by his general Recherla Rudra, the temple uniquely takes its popular name not from its deity or king, but from its master sculptor Ramappa—an enduring tribute to craftsmanship across forty years of carving.",
                "1213 ई. में काकतीय सम्राट गणपति देव के शासनकाल में सेनापति रेचेरला रुद्र ने इसका निर्माण कराया था। विश्व के विरले मंदिरों में से एक यह मंदिर अपने मुख्य शिल्पकार 'रामप्पा' के नाम से जाना जाता है, जिन्होंने 40 वर्षों तक इस कला को गढ़ा।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Inscribed as a UNESCO World Heritage Site in 2021, Ramappa welcomes heritage travelers, art historians, and devotees during Maha Shivaratri while preserving the ancient sand-box seismic foundation technique beneath its stone floor.",
                "2021 में यूनेस्को विश्व धरोहर स्थल घोषित रामप्पा मंदिर आज अपनी भूकंपरोधी 'सैंड-बॉक्स' नींव तकनीक और शिल्प वैभव के कारण विश्व भर के पर्यटकों को आकर्षित करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Observe the bracket statues on the upper eave showcasing traditional Perini Shiva Tandavam dance poses.\n• Walk down to serene Ramappa Lake just beside the temple complex for breezy views.\n• Combine on a Warangal heritage trail with Thousand Pillar Temple and Warangal Fort.",
                "• मंदिर के ऊपरी छज्जों पर बनी नर्तकियों की अनूठी मूर्तियाँ और पेरिणी नृत्य मुद्राएँ अवश्य देखें।\n• मंदिर के पास ही स्थित शांत रामप्पा झील के किनारे समय बिताएँ।\n• वारंगल किला और हजार स्तंभ मंदिर को इसी यात्रा में शामिल करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Warangal Railway Station or Kazipet Junction (68 km).", "वारंगल रेलवे स्टेशन या काजीपेट जंक्शन (68 किमी)।"),
                flight = LocalizedText("Hyderabad Rajiv Gandhi International Airport (210 km).", "हैदराबाद अंतरराष्ट्रीय हवाई अड्डा (210 किमी)।"),
                bus = LocalizedText("TSRTC buses and cabs connect Warangal / Hanamkonda smoothly to Palampet.", "वारंगल और हनमकोंडा से पालमपेट के लिए बसें व टैक्सियाँ उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Ramappa Lake (1.5 km)", "रामप्पा झील (1.5 किमी)"),
                LocalizedText("Thousand Pillar Temple, Hanamkonda (65 km)", "हजार स्तंभ मंदिर, हनमकोंडा (65 किमी)"),
                LocalizedText("Laknavaram Hanging Bridge Lake (32 km)", "लकनावरम झील व झूला पुल (32 किमी)")
            ),
            latitude = 18.2593,
            longitude = 79.9433,
            rating = 4.9,
            wikiTitle = "Ramappa_Temple",
            commonsQuery = "Ramappa Temple Palampet Telangana"
        ),
        TouristPlace(
            id = "in_kuntala_waterfalls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_ts",
            name = LocalizedText("Kuntala Waterfalls", "कुंतला जलप्रपात"),
            region = LocalizedText("Adilabad, Telangana", "आदिलाबाद, तेलंगाना"),
            tagline = LocalizedText(
                "Telangana's highest cascade plunging 45 meters through Sahyadri deciduous forests",
                "सह्याद्री के सघन वनों के बीच 45 मीटर की ऊँचाई से गिरता तेलंगाना का सबसे ऊँचा जलप्रपात"
            ),
            overview = LocalizedText(
                "Hidden within the lush Sahyadri mountain range in northern Telangana, Kuntala Waterfalls is the highest natural waterfall in the state. Fed by the Kadam River rushing across stepped basalt bedrock, the stream bifurcates and thunders 45 meters down into a deep emerald pool flanked by shaded cliffs and thick woodland.\n\n" +
                    "Descending nearly 400 stone steps through forest canopy brings adventurers face-to-face with cooling mist spray and the serene Someshwara temple tucked beside the gorge.",
                "उत्तरी तेलंगाना की हरियाली भरी सह्याद्री पर्वत शृंखला में छिपा कुंतला जलप्रपात राज्य का सबसे ऊँचा प्राकृतिक झरना है। कदम नदी की जलधारा सीढ़ीदार काली बेसाल्ट चट्टानों से होते हुए 45 मीटर नीचे गहरे नीले कुंड में गिरती है।\n\n" +
                    "जंगल के बीच से होकर लगभग 400 सीढ़ियाँ उतरने पर शीतल जलफुहारों और चट्टानी घाटी के भीतर बने प्राचीन सोमेश्वर मंदिर के दर्शन होते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Local folklore connects Kuntala with Shakuntala—heroine of the Mahabharata and Kalidasa's epic—who is believed to have bathed in these forest waters while her husband King Dushyanta fell enchanted by the landscape. Surrounding Gond villages have revered the valley grove for generations.",
                "स्थानीय लोककथाओं के अनुसार महाभारत और कालिदास के नाटक की नायिका शकुंतला ने इसी वन क्षेत्र में निवास व स्नान किया था, जिससे इसका नाम 'कुंतला' पड़ा। आसपास के गोंड आदिवासी समुदाय सदियों से इस घाटी का सम्मान करते आए हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Kuntala stands as a cherished eco-tourism highlight across Adilabad alongside nearby Pochera and Gayatri waterfalls, drawing hikers and road-trippers throughout the lush post-monsoon season.",
                "आज मानसून के बाद कुंतला, पोचेरा और गायत्री झरनों के साथ आदिलाबाद क्षेत्र के सबसे लोकप्रिय प्राकृतिक पर्यटन मार्ग का हिस्सा है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit between August and December when the Kadam River flows strongly after the rains.\n• Wear sturdy walking shoes for the 400-step descent and climb back up to the plateau.\n• Pair with nearby Pochera Waterfalls and Kawal Tiger Reserve on an Adilabad nature circuit.",
                "• अगस्त से दिसंबर के बीच जाएँ जब झरने में भरपूर जलप्रवाह और चारों ओर हरियाली होती है।\n• लगभग 400 सीढ़ियाँ उतरने-चढ़ने के लिए आरामदायक और मजबूत जूते पहनें।\n• पास स्थित पोचेरा जलप्रपात भी अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("August to December", "अगस्त से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Adilabad Railway Station (48 km) or Nirmal / Nizamabad junctions.", "आदिलाबाद रेलवे स्टेशन (48 किमी) या निजामाबाद जंक्शन।"),
                flight = LocalizedText("Hyderabad Airport (275 km) or Nagpur Airport (220 km).", "हैदराबाद हवाई अड्डा (275 किमी) या नागपुर हवाई अड्डा (220 किमी)।"),
                bus = LocalizedText("Buses run along NH-44 to Neredigonda, followed by short local cab or auto rides.", "NH-44 से नेरेडिगोंडा तक बसें व वहाँ से स्थानीय वाहन उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pochera Waterfalls (36 km)", "पोचेरा जलप्रपात (36 किमी)"),
                LocalizedText("Kawal Tiger Reserve (68 km)", "कवल टाइगर रिज़र्व (68 किमी)"),
                LocalizedText("Kadam Dam Reservoir (42 km)", "कदम बांध जलाशय (42 किमी)")
            ),
            latitude = 19.2869,
            longitude = 78.5047,
            rating = 4.6,
            wikiTitle = "Kuntala_Waterfalls",
            commonsQuery = "Kuntala Waterfalls Adilabad Telangana"
        ),

        // ================= ANDHRA PRADESH (in_ap) =================
        TouristPlace(
            id = "in_tirumala_tirupati",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_ap",
            name = LocalizedText("Tirumala Venkateswara Temple", "तिरुमला वेंकटेश्वर मंदिर (तिरुपति)"),
            region = LocalizedText("Tirupati, Andhra Pradesh", "तिरुपति, आंध्र प्रदेश"),
            tagline = LocalizedText(
                "Sacred Seven Hills shrine of Lord Venkateswara overlooking the Eastern Ghats",
                "पूर्वी घाट की पावन सात पहाड़ियों (तिरुमला) पर विराजमान भगवान वेंकटेश्वर का विश्वप्रसिद्ध धाम"
            ),
            overview = LocalizedText(
                "Crowning the seventh sacred peak of the Seshachalam range at 853 meters above sea level, Sri Venkateswara Swami Temple in Tirumala is among the most visited and revered spiritual sanctuaries on Earth. Set within tranquil green Eastern Ghats forests, its golden Ananda Nilayam vimana shimmers above grand Dravidian gopurams and carved mandapams.\n\n" +
                    "Whether arriving via winding mountain ghats or ascending the ancient forested stone footpaths of Alipiri and Srivari Mettu, pilgrims experience profound devotion, timeless Vedic chanting, and the famed Tirupati Laddu prasadam.",
                "समुद्र तल से 853 मीटर ऊँची शेषाचलम की सातवीं पावन पहाड़ी पर स्थित श्री वेंकटेश्वर स्वामी मंदिर विश्व के सर्वाधिक श्रद्धालुओं वाले दिव्य तीर्थ स्थलों में से एक है। हरियाली से ढके पूर्वी घाट के बीच स्थित इस मंदिर का स्वर्ण मंडित 'आनंद निलयम' विमान और द्रविड़ शैली के गोपुरम अद्भुत आभा बिखेरते हैं।\n\n" +
                    "अलीपिरी या श्रीवारी मेट्टु की प्राचीन पैदल सीढ़ियों अथवा पहाड़ी मार्ग से पहुँचने वाले भक्त भक्तिमय भजन, सुव्यवस्थित दर्शन और विश्वप्रसिद्ध तिरुपति लड्डू प्रसाद का सौभाग्य प्राप्त करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Glorified in ancient Tamil Sangam hymns and Puranas, the shrine received major architectural endowments across centuries from Pallava, Chola, Pandya, and Vijayanagara rulers—most notably Emperor Krishnadevaraya, whose bronze statues with his queens still stand reverently inside the temple corridor alongside gold-plated roof donations.",
                "प्राचीन तमिल संगम साहित्य और पुराणों में वर्णित इस धाम को पल्लव, चोल, पांड्य और विजयनगर सम्राटों ने भव्य स्वरूप दिया। सम्राट कृष्णदेवराय ने मंदिर को अपार स्वर्ण और स्थापत्य दान किए, जिनकी कांस्य प्रतिमाएँ आज भी मंदिर प्रांगण में स्थित हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Tirumala Tirupati Devasthanams manages spotless eco-conscious hill facilities, free Annaprasadam community dining for tens of thousands daily, and verdant botanical trails leading to natural rock arches like Silathoranam.",
                "आज तिरुमला तिरुपति देवस्थानम स्वच्छ पर्यावरण, प्रतिदिन हजारों भक्तों के लिए निःशुल्क अन्नप्रसादम और शिलातोरणम जैसे प्राकृतिक स्थलों के संरक्षण का अनुकरणीय उदाहरण है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Reserve darshan passes online via official TTD channels before planning travel dates.\n• Explore natural geological marvel Silathoranam (Natural Arch) and Papavinasam Theertham atop the hills.\n• Traditional Indian attire is encouraged inside the sacred shrine precinct.",
                "• यात्रा से पूर्व आधिकारिक TTD पोर्टल के माध्यम से दर्शन बुकिंग कर लेना सुविधाजनक रहता है।\n• पहाड़ियों पर स्थित प्राकृतिक शिला-तोरण (Silathoranam) और पापविनाशनम तीर्थ भी देखें।\n• मुख्य मंदिर परिसर में पारंपरिक भारतीय परिधान पहनना शुभ माना जाता है।"
            ),
            bestTimeToVisit = LocalizedText("September to February (Brahmotsavam in autumn is grand)", "सितंबर से फरवरी (शरद ऋतु में ब्रह्मोत्सव विशेष भव्य होता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Tirupati Main Railway Station (22 km) or Renigunta Junction (35 km).", "तिरुपति मुख्य रेलवे स्टेशन (22 किमी) या रेनिगुंटा जंक्शन (35 किमी)।"),
                flight = LocalizedText("Tirupati International Airport, Renigunta (38 km).", "तिरुपति अंतरराष्ट्रीय हवाई अड्डा, रेनिगुंटा (38 किमी)।"),
                bus = LocalizedText("Dedicated APSRTC electric and express buses shuttle continuously up the ghat road from Tirupati.", "तिरुपति से तिरुमला पहाड़ियों के लिए निरंतर विशेष बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Silathoranam Natural Rock Arch (1.5 km)", "शिलातोरणम प्राकृतिक चट्टानी मेहराब (1.5 किमी)"),
                LocalizedText("Sri Padmavathi Ammavari Temple, Tiruchanur (26 km)", "पद्मावती मंदिर, तिरुचनूर (26 किमी)"),
                LocalizedText("Chandragiri Fort (32 km)", "चंद्रगिरि किला (32 किमी)")
            ),
            latitude = 13.6833,
            longitude = 79.3472,
            rating = 4.9,
            wikiTitle = "Venkateswara_Temple,_Tirumala",
            commonsQuery = "Tirumala Venkateswara Temple Andhra Pradesh"
        ),
        TouristPlace(
            id = "in_araku_valley",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_ap",
            name = LocalizedText("Araku Valley & Borra Caves", "अराकू घाटी और बोर्रा गुफाएँ"),
            region = LocalizedText("Alluri Sitharama Raju, Andhra Pradesh", "अल्लूरी सीताराम राजू, आंध्र प्रदेश"),
            tagline = LocalizedText(
                "Emerald coffee-scented Eastern Ghats hill valley with million-year-old limestone caves",
                "कॉफी के बागानों से महकती पूर्वी घाट की हरी-भरी घाटी और लाखों वर्ष पुरानी बोर्रा चूना पत्थर गुफाएँ"
            ),
            overview = LocalizedText(
                "Cradled by rolling peaks of the Eastern Ghats at 910 meters elevation, Araku Valley is Andhra Pradesh's refreshing mountain escape. Winding railway tracks pierce 58 tunnels and soar across mist-filled gorges from Visakhapatnam into cool valleys carpeted with silver oak shade, organic tribal coffee estates, and bright yellow niger flower fields in autumn.\n\n" +
                    "Along the scenic route await the gigantic Borra Caves—karstic limestone caverns sculpted over millions of years by the Gosthani River into towering stalactites and stalagmites bathed in gentle spectrum lighting.",
                "पूर्वी घाट के 910 मीटर ऊँचे पर्वतों में बसी अराकू घाटी आंध्र प्रदेश का बेहद मनमोहक हिल स्टेशन है। विशाखापत्तनम से 58 सुरंगों और गहरी घाटियों को पार करती रेल यात्रा पर्यटकों को कॉफी बागानों और पीले फूलों के खेतों से सजी शीतल वादियों तक ले जाती है।\n\n" +
                    "इसी मार्ग पर लाखों वर्षों में गोस्थानी नदी द्वारा निर्मित विशाल बोर्रा गुफाएँ स्थित हैं, जहाँ अद्भुत स्टैलेक्टाइट और स्टैलेग्माइट चट्टानी आकृतियाँ दिखती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Discovered geologically in 1807 by British surveyor William King George, Borra Caves carry deep sanctity among local Jatapu, Kondh, and Bagata tribal communities who worship a naturally formed limestone Shivalinga deep inside. Tribal cooperative coffee cultivation later transformed Araku into India's acclaimed 'Araku Emerald' organic coffee origin.",
                "1807 में भूवैज्ञानिक रूप से खोजी गई बोर्रा गुफाओं के भीतर प्राकृतिक रूप से निर्मित शिवलिंग की स्थानीय आदिवासी समुदाय सदियों से पूजा करते रहे हैं। आज यहाँ की जनजातीय सहकारी 'अराकू कॉफी' अंतरराष्ट्रीय पहचान रखती है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today travelers sip fresh hand-roasted tribal coffee at the Araku Coffee Museum, watch energetic Dhimsa folk dances, and explore cascading Chaparai and Katiki waterfalls nestled across the valley.",
                "आज पर्यटक अराकू कॉफी संग्रहालय में ताज़ा कॉफी का स्वाद लेते हैं, पारंपरिक 'ढिमसा' लोक नृत्य देखते हैं और कटिकी व चपराई झरनों का आनंद उठाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Ride the Vistadome scenic coach train from Visakhapatnam for unobstructed views of Eastern Ghats tunnels and bridges.\n• Visit the Araku Coffee Museum and Tribal Museum to learn indigenous craft traditions.\n• Stop at Katiki Waterfalls near Borra Caves and Ananthagiri viewpoints.",
                "• विशाखापत्तनम से विस्टाडोम कोच वाली ट्रेन से यात्रा कर सुरंगों और घाटियों के नजारों का आनंद लें।\n• अराकू कॉफी संग्रहालय और आदिवासी संग्रहालय अवश्य देखें।\n• बोर्रा गुफाओं के पास कटिकी जलप्रपात और अनंतगिरि व्यूपॉइंट पर रुकें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Araku Railway Station connects via one of India's most scenic lines from Visakhapatnam (115 km).", "अराकू रेलवे स्टेशन विशाखापत्तनम (115 किमी) से अत्यंत रमणीय रेलमार्ग द्वारा जुड़ा है।"),
                flight = LocalizedText("Visakhapatnam International Airport (110 km).", "विशाखापत्तनम अंतरराष्ट्रीय हवाई अड्डा (110 किमी)।"),
                bus = LocalizedText("APSRTC buses and taxis climb smoothly via Ananthagiri ghat roads from Visakhapatnam.", "विशाखापत्तनम से अनंतगिरि घाट मार्ग द्वारा बसें व टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Borra Caves (36 km)", "बोर्रा गुफाएँ (36 किमी)"),
                LocalizedText("Padmapuram Botanical Gardens (3 km)", "पद्मपुरम बॉटनिकल गार्डन (3 किमी)"),
                LocalizedText("Katiki Waterfalls (38 km)", "कटिकी जलप्रपात (38 किमी)")
            ),
            latitude = 18.3273,
            longitude = 82.8775,
            rating = 4.8,
            wikiTitle = "Araku_Valley",
            commonsQuery = "Araku Valley Borra Caves Andhra Pradesh"
        ),
        TouristPlace(
            id = "in_gandikota_canyon",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_ap",
            name = LocalizedText("Gandikota Fort & Pennar Gorge", "गंडिकोटा किला और पेन्नार घाटी"),
            region = LocalizedText("Kadapa, Andhra Pradesh", "कडपा, आंध्र प्रदेश"),
            tagline = LocalizedText(
                "India's own Grand Canyon where red sandstone ramparts tower over the emerald Pennar River",
                "लाल बलुआ पत्थर के किले के नीचे गहरी चट्टानी दरार में बहती पेन्नार नदी का अद्भुत 'ग्रैंड कैन्यन'"
            ),
            overview = LocalizedText(
                "Rising dramatically above a 90-meter sheer red-quartzite gorge carved by the Penna (Pennar) River in Kadapa district, Gandikota has earned renown across India as the 'Grand Canyon of India.' Towering medieval fort walls wind across dramatic cliff ledges while Ranganatha Swamy Temple, Madhavaraya Temple, and the grand Jamia Masjid stand weathered yet proud inside.\n\n" +
                    "Standing atop the cliffside boulders at sunrise or golden sunset as crimson canyon walls plunge straight into calm emerald waters far below delivers one of South India's most unforgettable geological panoramas.",
                "कडपा जिले में पेन्नार नदी द्वारा काटी गई 90 मीटर गहरी लाल क्वार्टजाइट घाटी के किनारे बसा गंडिकोटा भारत का 'ग्रैंड कैन्यन' कहलाता है। विशाल मध्यकालीन किले की प्राचीर के भीतर रंगनाथ स्वामी मंदिर, माधवराय मंदिर और जामा मस्जिद जैसी ऐतिहासिक इमारतें खड़ी हैं।\n\n" +
                    "सूर्योदय और सूर्यास्त के समय चट्टानी शिखर से नीचे हरी-नीली नदी और लाल खड़ी चट्टानों का दृश्य अद्वितीय रोमांच प्रदान करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1123 CE by Kapa Raja under the Western Chalukyas, Gandikota flourished under the Vijayanagara Empire—when Pemmasani Nayakas fortified its massive 5-mile perimeter wall and intricately sculpted temples—before later passing to the Qutb Shahi dynasty of Golconda.",
                "1123 ई. में पश्चिमी चालुक्यों के अधीन कापा राजा द्वारा स्थापित गंडिकोटा विजयनगर साम्राज्य के दौरान पेम्मासानी नायकों के शासन में अत्यधिक समृद्ध हुआ, जिन्होंने इसकी विशाल दीवारें और भव्य मंदिर बनवाए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Gandikota has emerged as an iconic road-tripper and stargazer haven, offering serene kayaking on the Pennar River below, scenic clifftop camping heritage hubs, and quiet exploration away from crowded tourist circuits.",
                "आज गंडिकोटा अपनी शांत चट्टानी छटा, पेन्नार नदी में कयाकिंग और तारों भरी रातों के लिए साहसिक व इतिहास प्रेमी यात्रियों का पसंदीदा स्थल बन चुका है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Reach the canyon viewpoint boulders early before sunrise for warm golden canyon photography.\n• Walk through Madhavaraya Temple, Ranganatha Swamy Temple, the royal granary, and Jamia Masjid inside the fort.\n• Pair easily with the vast underground limestone passages of Belum Caves just 60 km away.",
                "• लाल चट्टानों पर सुनहरी धूप देखने के लिए सूर्योदय से पहले व्यूपॉइंट पर पहुँचें।\n• किले के भीतर माधवराय मंदिर, रंगनाथ मंदिर, अन्न भंडार और जामा मस्जिद का अवलोकन करें।\n• मात्र 60 किमी दूर स्थित विशाल बेलम गुफाओं की यात्रा को भी साथ जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to February", "अक्टूबर से फरवरी"),
            howToReach = HowToReach(
                train = LocalizedText("Jammalamadugu (15 km) or Muddanuru / Tadipatri Railway Stations (35–55 km).", "जम्मलमडुगु (15 किमी) या मुद्दनूरु / ताडिपत्री रेलवे स्टेशन।"),
                flight = LocalizedText("Kadapa Airport (88 km) or Bengaluru International Airport (285 km).", "कडपा हवाई अड्डा (88 किमी) या बेंगलुरु हवाई अड्डा (285 किमी)।"),
                bus = LocalizedText("APSRTC buses connect Jammalamadugu with Kadapa, Tirupati, and Bengaluru.", "कडपा, तिरुपति और बेंगलुरु से जम्मलमडुगु तक बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Belum Underground Caves (60 km)", "बेलम भूमिगत गुफाएँ (60 किमी)"),
                LocalizedText("Mylavaram Dam (18 km)", "मायलावरम बांध (18 किमी)"),
                LocalizedText("Yaganti Uma Maheshwara Temple (82 km)", "यागंती उमा महेश्वर मंदिर (82 किमी)")
            ),
            latitude = 14.8153,
            longitude = 78.2869,
            rating = 4.8,
            wikiTitle = "Gandikota",
            commonsQuery = "Gandikota Gorge Fort Andhra Pradesh"
        ),

        // ================= KARNATAKA EXTRAS (in_ka) =================
        TouristPlace(
            id = "in_mysore_palace",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_ka",
            name = LocalizedText("Mysore Palace (Amba Vilas)", "मैसूर महल (अंबा विलास पैलेस)"),
            region = LocalizedText("Mysuru, Karnataka", "मैसूरु, कर्नाटक"),
            tagline = LocalizedText(
                "Opulent Indo-Saracenic royal residence aglow with nearly 100,000 golden evening lights",
                "लगभग एक लाख सुनहरी रोशनियों से जगमगाता भव्य इंडो-सारसेनिक शाही राजमहल"
            ),
            overview = LocalizedText(
                "Standing at the heart of the royal city of Mysuru, Amba Vilas—popularly celebrated as Mysore Palace—is one of India's grandest architectural treasures. Blending Hindu, Mughal, Rajput, and Gothic forms into harmonious Indo-Saracenic splendor, its domes rise skyward above sweeping stone arcades and manicured formal gardens.\n\n" +
                    "Inside, travelers step through gleaming stained-glass octagonal ceilings, carved rosewood doors inlaid with ivory, and the dazzling Kalyana Mantapa before stepping back outside on Sundays and festive evenings when nearly 100,000 bulbs ignite the entire facade in golden fire.",
                "शाही नगर मैसूरु के केंद्र में स्थित अंबा विलास (मैसूर महल) भारत की सबसे भव्य राजसी धरोहरों में से एक है। हिंदू, मुगल, राजपूत और गॉथिक शैलियों के अद्भुत इंडो-सारसेनिक मिश्रण से बने इसके गुंबद और विशाल उद्यान मन मोह लेते हैं।\n\n" +
                    "महल के भीतर रंगीन कांच की छतें, हाथीदांत जड़ित शीशम के द्वार और भव्य कल्याण मंडप हैं, और हर रविवार व उत्सव की शाम लगभग एक लाख बल्बों की रोशनी में पूरा महल स्वर्ण सा दमक उठता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Seat of the Wadiyar dynasty since the 14th century, the earlier wooden palace tragically burned in 1897 during a royal wedding. Maharani Regent Kempananjammanni Vani Vilasa Sannidhana commissioned acclaimed British architect Henry Irwin to craft this resilient stone-and-steel masterpiece, completed in 1912 for Maharaja Krishnaraja Wadiyar IV.",
                "14वीं सदी से वाडियार राजवंश के निवास रहे प्राचीन लकड़ी के महल के 1897 में अग्निकांड में नष्ट होने के बाद महारानी वाणी विलास ने ब्रिटिश वास्तुकार हेनरी इरविन से इस भव्य पाषाण महल का निर्माण करवाया, जो 1912 में पूर्ण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every autumn during Mysuru Dasara, the palace radiates across ten days of classical music concerts, royal processions, and illuminated grandeur, affirming Mysuru's reputation as Karnataka's cultural capital.",
                "प्रतिवर्ष शरद ऋतु में विश्वप्रसिद्ध मैसूर दशहरा के दौरान दस दिनों तक महल में शास्त्रीय संगीत, भव्य जुलूस और अद्वितीय रोशनी का उत्सव मनाया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Time your evening visit on Sunday or festival nights to witness the unforgettable 100,000-bulb palace illumination.\n• Admire the royal Dussehra golden howdah display and historic portraits in the Durbar Hall.\n• Head up Chamundi Hill right nearby for sweeping panoramas of Mysuru city.",
                "• रविवार या त्योहार की शाम को महल की लगभग एक लाख बल्बों वाली जगमगाती रोशनी अवश्य देखें।\n• दरबार हॉल और कल्याण मंडप की स्थापत्य बारीकियों का अवलोकन करें।\n• शहर के विहंगम दृश्य के लिए पास ही चामुंडी हिल मंदिर की यात्रा करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Dasara festival in autumn is iconic)", "अक्टूबर से मार्च (दशहरा उत्सव विशेष आकर्षण है)"),
            howToReach = HowToReach(
                train = LocalizedText("Mysuru Junction (2.5 km) connects frequently via express trains from Bengaluru.", "मैसूरु जंक्शन (2.5 किमी) बेंगलुरु से अनेक एक्सप्रेस ट्रेनों द्वारा जुड़ा है।"),
                flight = LocalizedText("Mysuru Airport (12 km) or Kempegowda International Airport, Bengaluru (170 km).", "मैसूरु हवाई अड्डा (12 किमी) या बेंगलुरु हवाई अड्डा (170 किमी)।"),
                bus = LocalizedText("KSRTC Volvo and express coaches run every 15 minutes from Bengaluru to Mysuru.", "बेंगलुरु से मैसूरु के लिए हर 15 मिनट में बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chamundeshwari Temple, Chamundi Hill (13 km)", "चामुंडेश्वरी मंदिर, चामुंडी हिल (13 किमी)"),
                LocalizedText("Brindavan Gardens, KRS Dam (20 km)", "वृंदावन गार्डन, केआरएस बांध (20 किमी)"),
                LocalizedText("St. Philomena's Cathedral (3 km)", "सेंट फिलोमेना कैथेड्रल (3 किमी)")
            ),
            latitude = 12.3052,
            longitude = 76.6552,
            rating = 4.9,
            wikiTitle = "Mysore_Palace",
            commonsQuery = "Mysore Palace illumination Karnataka"
        ),
        TouristPlace(
            id = "in_coorg_kodagu",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_ka",
            name = LocalizedText("Coorg (Kodagu) Mist Hills", "कूर्ग (कोडगु) की पहाड़ियाँ"),
            region = LocalizedText("Madikeri, Karnataka", "मडिकेरी, कर्नाटक"),
            tagline = LocalizedText(
                "Emerald coffee-planted Western Ghats highland home to Abbey Falls and Talacauvery",
                "कॉफी बागानों, एबी जलप्रपात और कावेरी उद्गम स्थल तलकावेरी से सजी पश्चिमी घाट की हरी वादियाँ"
            ),
            overview = LocalizedText(
                "Known affectionately as the 'Scotland of India,' Kodagu—popularly Coorg—unfolds across misty emerald hills of Karnataka's Western Ghats. Fragrant shade-grown coffee and cardamom estates blanket every slope, broken by silver waterfalls like Abbey Falls and Iruppu Falls, golden Tibetan monasteries at Bylakuppe, and dramatic ridge viewpoints like Raja's Seat in Madikeri.\n\n" +
                    "High atop Brahmagiri Hill lies Talacauvery, revered as the sacred birthplace of the life-giving Kaveri River amid sweeping cloud vistas.",
                "'भारत का स्कॉटलैंड' कहलाने वाला कोडगु (कूर्ग) कर्नाटक के पश्चिमी घाट की धुंध भरी हरित पहाड़ियों में बसा है। यहाँ की ढलानों पर महकते कॉफी और इलायची के बागान, एबी व इरुप्पु जलप्रपात, बायलाकुप्पे का स्वर्ण बौद्ध मठ और मडिकेरी का राजा सीट व्यूपॉइंट पर्यटकों को मंत्रमुग्ध कर देते हैं।\n\n" +
                    "ब्रह्मगिरि पहाड़ियों में स्थित 'तलकावेरी' पवित्र कावेरी नदी के उद्गम स्थल के रूप में अत्यंत पूजनीय है।"
            ),
            historyAndOrigin = LocalizedText(
                "Home to the proud martial Kodava community with distinct customs, attire, and rich forest reverence, Kodagu flourished under the Haleri dynasty kings who built Madikeri Fort and royal Omkareshwara Temple in the 17th–19th centuries before coffee planters introduced sprawling highland estates.",
                "अपनी गौरवशाली संस्कृति व प्रकृति प्रेम के लिए प्रसिद्ध कोडवा समुदाय की यह भूमि 17वीं-19वीं सदी में हलेरी राजाओं के अधीन विकसित हुई, जिन्होंने मडिकेरी किला और ओंकारेश्वर मंदिर बनवाए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Coorg invites travelers into quiet homestay coffee estates, guided spice plantation walks, Dubare riverside elephant conservation camps, and cool misty mornings far from metropolitan bustle.",
                "आज कूर्ग कॉफी एस्टेट होमस्टे, मसालों के बागानों की सैर, दुबारे हाथी संरक्षण शिविर और शांत प्राकृतिक विश्राम के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Watch sunset colors drift across valleys from Raja's Seat Garden in Madikeri.\n• Visit Dubare Elephant Camp along the Kaveri riverbank early in the morning.\n• Explore Talacauvery Brahmagiri viewpoints and the Namdroling Golden Temple at Bylakuppe.",
                "• मडिकेरी के 'राजा सीट' उद्यान से घाटियों में सूर्यास्त का दृश्य अवश्य देखें।\n• कावेरी तट पर स्थित दुबारे हाथी शिविर में सुबह के समय जाएँ।\n• तलकावेरी और बायलाकुप्पे के स्वर्ण मंदिर (तिब्बती मठ) का भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (and July–September for lush misty rains)", "अक्टूबर से अप्रैल (मानसून में हरियाली व झरनों के लिए)"),
            howToReach = HowToReach(
                train = LocalizedText("Mysuru Junction (118 km) or Hassan / Mangaluru railheads.", "मैसूरु जंक्शन (118 किमी) या हासन / मंगलुरु रेलवे स्टेशन।"),
                flight = LocalizedText("Kannur International Airport (90 km) or Mangaluru Airport (140 km).", "कन्नूर हवाई अड्डा (90 किमी) या मंगलुरु हवाई अड्डा (140 किमी)।"),
                bus = LocalizedText("KSRTC express and overnight buses run regularly from Bengaluru and Mysuru to Madikeri.", "बेंगलुरु और मैसूरु से मडिकेरी के लिए नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Abbey Falls (8 km from Madikeri)", "एबी जलप्रपात (मडिकेरी से 8 किमी)"),
                LocalizedText("Talacauvery Origin of Kaveri (44 km)", "तलकावेरी उद्गम स्थल (44 किमी)"),
                LocalizedText("Namdroling Golden Temple, Bylakuppe (35 km)", "नाम्ड्रोलिंग स्वर्ण मठ, बायलाकुप्पे (35 किमी)")
            ),
            latitude = 12.4244,
            longitude = 75.7382,
            rating = 4.8,
            wikiTitle = "Kodagu_district",
            commonsQuery = "Coorg Abbey Falls Madikeri Karnataka"
        )
    )
}
