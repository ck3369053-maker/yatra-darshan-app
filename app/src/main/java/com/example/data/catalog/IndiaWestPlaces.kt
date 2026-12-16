package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaWestPlaces {
    val places: List<TouristPlace> = listOf(
        // ================= GUJARAT (in_gj) =================
        TouristPlace(
            id = "in_gir_national_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_gj",
            name = LocalizedText("Gir National Park", "गिर राष्ट्रीय उद्यान"),
            region = LocalizedText("Junagadh, Gujarat", "जूनागढ़, गुजरात"),
            tagline = LocalizedText(
                "The sole natural habitat of the wild Asiatic lion across dry teak forests",
                "शुष्क सागौन वनों में जंगली एशियाई शेरों का विश्व का एकमात्र प्राकृतिक निवास स्थान"
            ),
            overview = LocalizedText(
                "Tucked across the rugged hills and seasonal river valleys of Saurashtra, Gir National Park & Wildlife Sanctuary stands as one of the world's greatest wildlife conservation triumphs. Across its golden grasslands, rocky ridges, and dry deciduous teak and acacia forests roams the majestic Asiatic lion—nowhere else on Earth does this regal big cat survive in the wild.\n\n" +
                    "Alongside nearly 700 lions, the sanctuary shelters leopards, chital deer, sambar, nilgai, striped hyenas, marsh crocodiles in the Kamleshwar Dam reservoir, and over 300 vibrant bird species. Guided morning jeep safaris along dusty forest tracks offer unforgettable encounters with wild pride territories.",
                "सौराष्ट्र की पथरीली पहाड़ियों और मौसमी नदी घाटियों में फैला गिर राष्ट्रीय उद्यान विश्व के सबसे सफल वन्यजीव संरक्षण अभियानों का प्रतीक है। इसके सुनहरे घास के मैदानों और सागौन-बबूल के वनों में राजसी एशियाई शेर विचरण करते हैं—पृथ्वी पर कहीं और यह प्रजाति प्राकृतिक जंगल में नहीं पाई जाती।\n\n" +
                    "शेरों के अलावा यहाँ तेंदुए, चीतल, सांभर, नीलगाय, कमलेश्वर बांध में मगरमच्छ और 300 से अधिक पक्षी प्रजातियाँ निवास करती हैं। सुबह की जीप सफारी में जंगल की पगडंडियों पर इन वन्यजीवों को करीब से देखना अविस्मरणीय अनुभव होता है।"
            ),
            historyAndOrigin = LocalizedText(
                "By the late 19th century, indiscriminate royal hunting had pushed the Asiatic lion to near extinction with fewer than twenty individuals surviving. Recognizing the crisis, the Nawab of Junagadh banned lion hunting in 1900 and established protected reserves, laying the foundation for Gir Wildlife Sanctuary in 1965 and the core National Park in 1975.",
                "19वीं सदी के अंत तक अत्यधिक शिकार के कारण एशियाई शेर विलुप्ति की कगार पर पहुँच गए थे और लगभग बीस से भी कम शेर बचे थे। संकट को देखते हुए जूनागढ़ के नवाब ने 1900 में शिकार पर प्रतिबंध लगाया, जिसके परिणामस्वरूप 1965 में गिर अभयारण्य और 1975 में राष्ट्रीय उद्यान की स्थापना हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Gir exemplifies harmonious coexistence between wildlife and the pastoral Maldhari communities living in traditional forest settlements called nesses. Eco-tourism, modern veterinary rescue centers, and strict habitat monitoring have helped the Asiatic lion population rebound steadily across Saurashtra.",
                "आज गिर वन्यजीवों और जंगल में रहने वाले मालधारी पशुपालक समुदाय के बीच अद्भुत सह-अस्तित्व का उदाहरण है। पर्यावरण-पर्यटन और संरक्षण प्रयासों से सौराष्ट्र में एशियाई शेरों की संख्या निरंतर बढ़ी है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book official jeep safari permits well in advance through Gujarat Forest Department.\n• Sunrise trails near Kamleshwar Dam offer great sightings of both lions and crocodiles.\n• Carry neutral-toned layers for crisp winter early-morning drives.",
                "• गुजरात वन विभाग के माध्यम से सफारी परमिट पहले से आरक्षित कराएँ।\n• कमलेश्वर बांध के आसपास सूर्योदय की सफारी में शेर और मगरमच्छ दोनों देखने के उत्तम अवसर मिलते हैं।\n• सर्दियों की सुबह की ठंड के लिए हल्के गर्म और प्रकृति से मेल खाते कपड़े साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("December to March (park closed mid-June to mid-October)", "दिसंबर से मार्च (मानसून में बंद रहता है)"),
            howToReach = HowToReach(
                train = LocalizedText("Junagadh Junction (60 km) or Veraval Railway Station (45 km).", "जूनागढ़ जंक्शन (60 किमी) या वेरावल रेलवे स्टेशन (45 किमी)।"),
                flight = LocalizedText("Rajkot Airport (160 km) or Diu Airport (110 km).", "राजकोट हवाई अड्डा (160 किमी) या दीव हवाई अड्डा (110 किमी)।"),
                bus = LocalizedText("Regular GSRTC buses connect Sasan Gir with Junagadh, Somnath, and Rajkot.", "सासन गिर के लिए जूनागढ़, सोमनाथ और राजकोट से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Somnath Jyotirlinga Temple (45 km)", "सोमनाथ ज्योतिर्लिंग मंदिर (45 किमी)"),
                LocalizedText("Devalia Safari Park (13 km)", "देवलिया सफारी पार्क (13 किमी)"),
                LocalizedText("Uparkot Fort, Junagadh (62 km)", "ऊपरकोट किला, जूनागढ़ (62 किमी)")
            ),
            latitude = 21.1243,
            longitude = 70.8242,
            rating = 4.8,
            wikiTitle = "Gir_National_Park",
            commonsQuery = "Gir National Park Asiatic Lion Gujarat"
        ),
        TouristPlace(
            id = "in_rann_of_kutch",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_gj",
            name = LocalizedText("Great Rann of Kutch", "कच्छ का महान रण"),
            region = LocalizedText("Kutch, Gujarat", "कच्छ, गुजरात"),
            tagline = LocalizedText(
                "Endless blinding-white salt desert glowing beneath full-moon skies and Kutch folk culture",
                "पूर्णिमा की चाँदनी में चमकता अनंत श्वेत नमक का रेगिस्तान और कच्छ की लोक संस्कृति"
            ),
            overview = LocalizedText(
                "Stretching to the horizon like a frozen silver ocean, the Great Rann of Kutch is the largest salt desert on Earth. Submerged beneath shallow Arabian Sea waters during the monsoon, the vast flatland crystallizes every autumn into geometric salt polygons that shimmer vividly under golden sunsets and brilliant starlit skies.\n\n" +
                    "Nearby archaeological marvels such as Harappan Dholavira, centuries-old Bhunga mud cottages adorned with mirror work in Hodka and Dhordo, and vibrant handicraft bazaars transform the arid frontier into an extraordinary canvas of heritage, music, and desert hospitality.",
                "क्षितिज तक फैले जमे हुए चाँदी के सागर जैसा प्रतीत होने वाला कच्छ का रण विश्व का सबसे बड़ा श्वेत नमक का रेगिस्तान है। मानसून में उथले समुद्री जल से ढकने के बाद शरद ऋतु में यहाँ नमक के चमकते क्रिस्टल की अनंत चादर बिछ जाती है।\n\n" +
                    "निकटवर्ती हड़प्पाकालीन धोलावीरा, आईना कला से सजे पारंपरिक भुंगा घर और लोक संगीत-शिल्प इस मरुभूमि को इतिहास, संस्कृति और अद्भुत अतिथि-सत्कार का जीवंत संगम बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Geologically formed when tectonic uplift sealed off an ancient arm of the Arabian Sea, Kutch flourished five thousand years ago as a major Indus Valley civilization hub centered at Dholavira. Later ruled by Jadeja Rajput kings from Bhuj, the region evolved iconic embroidery, Rogan painting, copper-bell crafting, and distinctive circular earthquake-resilient Bhunga architecture.",
                "भूगर्भीय हलचल से अरब सागर के एक भाग के ऊपर उठने से बना कच्छ पाँच हजार वर्ष पूर्व धोलावीरा के रूप में सिंधु घाटी सभ्यता का प्रमुख केंद्र था। बाद में भुज के जडेजा शासकों के संरक्षण में यहाँ कशीदाकारी, रोगन चित्रकला और भूकंपरोधी गोलाकार भुंगा वास्तुकला का विकास हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every winter from November to February, Rann Utsav brings folk musicians, Kutchi artisans, camel carts, and tent cities to Dhordo, welcoming travelers from around the world. Nearby Kala Dungar (Black Hill) offers sweeping elevated panoramas where desert meets the sky.",
                "प्रतिवर्ष नवंबर से फरवरी तक आयोजित होने वाला 'रण उत्सव' धोरडो में लोक कलाकारों, कच्छी शिल्पकारों और तंबू नगरी के साथ विश्व भर के पर्यटकों को आकर्षित करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Plan a visit around a full moon night when the white salt flats glow naturally silver.\n• Drive up to Kala Dungar (Black Hill) for sunset views over the Rann and magnetic hill phenomena.\n• Explore artisan villages like Bhujodi and Nirona to watch handloom weaving and Rogan art.",
                "• पूर्णिमा की रात के आसपास यात्रा की योजना बनाएँ जब सफेद नमक का मैदान चाँदनी में चमक उठता है।\n• सूर्यास्त के विहंगम दृश्य के लिए काला डूंगर (ब्लैक हिल) अवश्य जाएँ।\n• कच्छ की प्रसिद्ध हस्तकला और रोगन आर्ट देखने के लिए भुजोडी और निरोना गाँव जाएँ।"
            ),
            bestTimeToVisit = LocalizedText("November to February (especially full-moon nights during Rann Utsav)", "नवंबर से फरवरी (रण उत्सव और पूर्णिमा की रातें सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("Bhuj Railway Station (85 km from Dhordo White Rann).", "भुज रेलवे स्टेशन (धोरडो श्वेत रण से 85 किमी)।"),
                flight = LocalizedText("Bhuj Airport (82 km) with connections to Mumbai and Ahmedabad.", "भुज हवाई अड्डा (82 किमी), जहाँ से मुंबई व अहमदाबाद के लिए उड़ानें हैं।"),
                bus = LocalizedText("Buses and private taxis connect Bhuj with Dhordo, Hodka, and Kala Dungar.", "भुज से धोरडो, होड़का और काला डूंगर के लिए बसें व टैक्सियाँ उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kala Dungar / Black Hill (45 km)", "काला डूंगर (45 किमी)"),
                LocalizedText("Aina Mahal & Prag Mahal, Bhuj (85 km)", "आईना महल और प्राग महल, भुज (85 किमी)"),
                LocalizedText("Dholavira Harappan UNESCO Site (125 km)", "धोलावीरा हड़प्पा स्थल (125 किमी)")
            ),
            latitude = 23.7337,
            longitude = 69.8597,
            rating = 4.9,
            wikiTitle = "Great_Rann_of_Kutch",
            commonsQuery = "White Rann of Kutch Gujarat"
        ),
        TouristPlace(
            id = "in_somnath_temple",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_gj",
            name = LocalizedText("Somnath Jyotirlinga Temple", "सोमनाथ ज्योतिर्लिंग मंदिर"),
            region = LocalizedText("Prabhas Patan, Gujarat", "प्रभास पाटण, गुजरात"),
            tagline = LocalizedText(
                "First of the twelve sacred Jyotirlingas standing majestically beside crashing Arabian Sea waves",
                "अरब सागर की लहरों के तट पर भव्य रूप से विराजमान बारह ज्योतिर्लिंगों में प्रथम पावन धाम"
            ),
            overview = LocalizedText(
                "Rising in golden carved sandstone along the dramatic Triveni coast of Prabhas Patan, Somnath Temple holds preeminent reverence as the Adhya Jyotirlinga—the very first among Lord Shiva's twelve sacred light shrines. Framed by the roaring expanse of the Arabian Sea with no landmass straight south until Antarctica, its Chalukya-style shikhara commands awe from afar.\n\n" +
                    "Inside, the luminous garbhagriha resonates with Vedic chants and deep temple bells while the sea breeze sweeps across the open courtyard promenade. Nearby Triveni Sangam, Bhalka Tirth, and the evening sound-and-light narration create an unforgettable spiritual pilgrimage.",
                "प्रभास पाटण के समुद्र तट पर सुनहरे नक्काशीदार बलुआ पत्थर से निर्मित सोमनाथ मंदिर भगवान शिव के द्वादश ज्योतिर्लिंगों में प्रथम आदि ज्योतिर्लिंग के रूप में पूजनीय है। मंदिर के ठीक दक्षिण में अंटार्कटिका तक कोई भूभाग नहीं है और अरब सागर की विशाल लहरें इसके प्रांगण से टकराती हैं।\n\n" +
                    "गर्भगृह में गूँजते वैदिक मंत्र, सागर की शीतल पवन, पास स्थित त्रिवेणी संगम और संध्याकालीन लाइट एंड साउंड शो श्रद्धालुओं को गहन भक्ति से भर देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Rebuilt multiple times across centuries after repeated medieval invasions—including the famed 1026 CE raid by Mahmud of Ghazni—Somnath stands as a timeless emblem of civilizational resilience. Following India's independence, Sardar Vallabhbhai Patel championed its modern reconstruction in classical Kailash Mahameru Prasada stone architecture, consecrated in 1951.",
                "सदियों के इतिहास में अनेक बार ध्वस्त होने और पुनर्निर्मित होने वाला सोमनाथ मंदिर अदम्य आस्था और सांस्कृतिक पुनरुत्थान का प्रतीक है। स्वतंत्रता के बाद सरदार वल्लभभाई पटेल के संकल्प से इसका भव्य पत्थर का पुनर्निर्माण हुआ और 1951 में इसकी प्राण-प्रतिष्ठा की गई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the Somnath boardwalk promenade allows pilgrims to stroll along the crashing waves while admiring traditional Gujarati stone masonry and sculptures. Shravan month, Kartik Purnima, and Maha Shivaratri bring hundreds of thousands of devotees for sea-side rituals and illumination.",
                "आज मंदिर के पीछे बना समुद्री वॉकवे पर्यटकों को लहरों के बीच टहलने और मंदिर की उत्कृष्ट नक्काशी निहारने का अवसर देता है। महाशिवरात्रि और श्रावण मास में यहाँ लाखों भक्त उमड़ते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Stay for the evening Aarti and the impressive Sea-facing Promenade illumination.\n• Inspect the Ban Stambha (Arrow Pillar) behind the temple pointing unobstructed to the South Pole.\n• Combine your visit with Triveni Sangam Ghat and Bhalka Tirth nearby.",
                "• संध्या आरती और समुद्र तट पर स्थित वॉकवे की रात्रि रोशनी का आनंद अवश्य लें।\n• मंदिर के पीछे स्थित ऐतिहासिक 'बाण स्तंभ' देखें जो दक्षिण ध्रुव तक अबाधित समुद्री मार्ग दर्शाता है।\n• पास स्थित त्रिवेणी संगम और भालका तीर्थ का दर्शन करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Veraval Junction (7 km) connects directly to Ahmedabad, Rajkot, and Pune.", "वेरावल जंक्शन (7 किमी) अहमदाबाद, राजकोट व पुणे से जुड़ा है।"),
                flight = LocalizedText("Diu Airport (85 km) or Keshod Airport (55 km).", "दीव हवाई अड्डा (85 किमी) या केशोद हवाई अड्डा (55 किमी)।"),
                bus = LocalizedText("Direct GSRTC and private luxury coaches run from Ahmedabad, Rajkot, and Dwarka.", "अहमदाबाद, राजकोट और द्वारका से सीधी बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Triveni Sangam Ghat (1.5 km)", "त्रिवेणी संगम घाट (1.5 किमी)"),
                LocalizedText("Bhalka Tirth (4 km)", "भालका तीर्थ (4 किमी)"),
                LocalizedText("Gir National Park (45 km)", "गिर राष्ट्रीय उद्यान (45 किमी)")
            ),
            latitude = 20.8880,
            longitude = 70.4012,
            rating = 4.9,
            wikiTitle = "Somnath_temple",
            commonsQuery = "Somnath Temple Gujarat"
        ),
        TouristPlace(
            id = "in_rani_ki_vav",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_gj",
            name = LocalizedText("Rani ki Vav, Patan", "रानी की वाव, पाटण"),
            region = LocalizedText("Patan, Gujarat", "पाटण, गुजरात"),
            tagline = LocalizedText(
                "UNESCO World Heritage subterranean seven-story stepwell sculpted like an inverted temple",
                "सात मंजिला भूमिगत बावड़ी जिसे उलटे मंदिर की भव्य स्थापत्य कला के रूप में तराशा गया है"
            ),
            overview = LocalizedText(
                "Descending gracefully seven levels into the earth beneath Patan, Rani ki Vav is one of India's supreme masterpieces of subterranean stone engineering and sculpture. Built not merely to harvest precious semi-arid groundwater, this Maru-Gurjara stepwell was conceived as a sacred inverted temple honoring the sanctity of water.\n\n" +
                    "More than 500 grand principal sculptures and a thousand delicate carvings of Vishnu's avatars, celestial apsaras, yoginis, and intricate geometric motifs line its cool pillared pavilions, drawing visitors downward in stunned silence.",
                "पाटण की धरती के भीतर सात स्तरों तक उतरती रानी की वाव भारतीय भूमिगत स्थापत्य और शिल्पकला का अद्वितीय चमत्कार है। अर्ध-शुष्क क्षेत्र में जल संरक्षण के साथ इसे जल की पवित्रता को समर्पित एक उलटे मंदिर के रूप में निर्मित किया गया था।\n\n" +
                    "इसके शीतल स्तंभयुक्त मंडपों की दीवारों पर भगवान विष्णु के दशावतार, अप्सराओं और ज्यामितीय आकृतियों की 500 से अधिक मुख्य व हजारों सूक्ष्म मूर्तियाँ उकेरी गई हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Commissioned in the 11th century CE by Queen Udayamati in loving memory of her husband King Bhima I of the Chaulukya (Solanki) dynasty, the stepwell was later silted over by floods of the Saraswati River—ironically preserving its delicate sandstone carvings intact until the Archaeological Survey of India excavated it in the late 20th century.",
                "11वीं सदी में सोलंकी (चालुक्य) वंश के राजा भीमदेव प्रथम की स्मृति में उनकी रानी उदयमती ने इसका निर्माण कराया था। सरस्वती नदी की बाढ़ की गाद में दब जाने के कारण इसकी नाजुक नक्काशी सदियों तक सुरक्षित रही, जिसे 20वीं सदी में पुरातत्व विभाग ने उत्खनन कर बाहर निकाला।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Inscribed as a UNESCO World Heritage Site in 2014 and proudly featured on India's ₹100 currency note, Rani ki Vav anchors Patan's living heritage alongside the world-famous Patola silk weaving tradition.",
                "2014 में यूनेस्को विश्व धरोहर घोषित और भारत के ₹100 के नोट पर अंकित रानी की वाव आज पाटण की विश्वप्रसिद्ध पटोला रेशम बुनाई परंपरा के साथ संस्कृति प्रेमियों का प्रमुख आकर्षण है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in morning light when soft sunshine illuminates the carved western pavilion walls.\n• Walk down through each pavilion level to observe shifting architectural perspectives.\n• Combine with a Patan Patola Heritage Museum visit just nearby.",
                "• सुबह के समय भ्रमण करें जब कोमल धूप नक्काशीदार दीवारों पर पड़ती है।\n• प्रत्येक तल पर उतरते हुए स्थापत्य के बदलते दृष्टिकोण का अवलोकन करें।\n• पास ही स्थित पाटण पटोला हेरिटेज संग्रहालय देखना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Patan Railway Station (3 km) or Mehsana Junction (52 km).", "पाटण रेलवे स्टेशन (3 किमी) या मेहसाणा जंक्शन (52 किमी)।"),
                flight = LocalizedText("Sardar Vallabhbhai Patel International Airport, Ahmedabad (125 km).", "सरदार वल्लभभाई पटेल अंतरराष्ट्रीय हवाई अड्डा, अहमदाबाद (125 किमी)।"),
                bus = LocalizedText("Frequent GSRTC buses and cabs run from Ahmedabad and Mehsana to Patan.", "अहमदाबाद और मेहसाणा से पाटण के लिए नियमित बसें व टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Patan Patola Heritage Museum (2 km)", "पाटण पटोला संग्रहालय (2 किमी)"),
                LocalizedText("Modhera Sun Temple (36 km)", "मोढेरा सूर्य मंदिर (36 किमी)"),
                LocalizedText("Sahasralinga Talav (2 km)", "सहस्रलिंग तालाब (2 किमी)")
            ),
            latitude = 23.8589,
            longitude = 72.1016,
            rating = 4.9,
            wikiTitle = "Rani_ki_vav",
            commonsQuery = "Rani ki Vav Patan stepwell Gujarat"
        ),

        // ================= DADRA & NAGAR HAVELI AND DAMAN & DIU (in_dn) =================
        TouristPlace(
            id = "in_diu_fort",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_dn",
            name = LocalizedText("Diu Fort & Naida Caves", "दीव किला और नाइडा गुफाएँ"),
            region = LocalizedText("Diu, DNH & Daman and Diu", "दीव, दादरा एवं नगर हवेली और दमन एवं दीव"),
            tagline = LocalizedText(
                "16th-century seaside Portuguese stone citadel flanked by surreal honeycombed rock caverns",
                "अरब सागर से घिरा 16वीं सदी का भव्य पुर्तगाली दुर्ग और रहस्यमयी चट्टानी नाइडा गुफाएँ"
            ),
            overview = LocalizedText(
                "Commanding the eastern tip of tranquil Diu Island, the mighty basalt sea fortress of Diu Fort rises straight out of emerald Arabian Sea waters. Framed by ancient iron cannons, double sea-moats, a towering white lighthouse, and tranquil palm-lined courtyards, the fort delivers sweeping panoramic views across crashing surf and fishing boats.\n\n" +
                    "Just outside its fortified walls lie the enchanting Naida Caves—an atmospheric labyrinth of sunlit underground rock chambers carved over centuries for limestone blocks, where shafts of golden sunlight slice diagonally onto damp stone corridors.",
                "दीव द्वीप के पूर्वी छोर पर अरब सागर की लहरों से घिरा विशाल दीव किला पुर्तगाली समुद्री स्थापत्य का बेजोड़ उदाहरण है। प्राचीन तोपों, दोहरी खाइयों, सफेद लाइटहाउस और ताड़ के वृक्षों से सजे प्रांगणों से समुद्र का विहंगम दृश्य दिखाई देता है।\n\n" +
                    "किले के ठीक बाहर नाइडा गुफाओं का अद्भुत भूलभुलैया तंत्र है, जहाँ चट्टानों की दरारों से छनकर आती सुनहरी धूप जादुई दृश्य रचती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 1535 CE under a strategic treaty between Sultan Bahadur Shah of Gujarat and Portuguese Governor Nuno da Cunha—and further fortified in 1546 after dramatic naval sieges—Diu Fort anchored Portuguese maritime control over the Gulf of Khambhat for over four centuries until liberation in 1961.",
                "1535 ई. में गुजरात के सुल्तान बहादुर शाह और पुर्तगाली गवर्नर नूनो दा कुन्हा के बीच हुए समझौते के बाद निर्मित यह किला खंभात की खाड़ी में पुर्तगाली नौसैनिक शक्ति का प्रमुख केंद्र था, जिसे 1961 में भारत में शामिल किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Diu blends laid-back Gujarati island warmth with pastel Indo-Portuguese churches like St. Paul's Church, quiet cycling promenades, and clean heritage parks where locals and travelers gather at sunset.",
                "आज दीव शांत तटीय जीवनशैली, सेंट पॉल चर्च जैसी इंडो-पुर्तगाली धरोहर और स्वच्छ समुद्री किनारों के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb to the Diu Fort lighthouse viewpoint for breezy afternoon ocean vistas.\n• Explore Naida Caves late morning when sunbeams dramatically illuminate the cavern passages.\n• Rent a bicycle or scooter to loop effortlessly between the Fort, St. Paul's Church, and the beaches.",
                "• समुद्री नजारों के लिए किले के लाइटहाउस व्यूपॉइंट तक अवश्य जाएँ।\n• नाइडा गुफाओं में सुबह के अंतिम घंटों में जाएँ जब सूर्य की किरणें सीधी अंदर आती हैं।\n• साइकिल या स्कूटर किराए पर लेकर पूरे द्वीप का सुकून से भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Veraval Junction (90 km) or Delvada Railway Station (9 km).", "वेरावल जंक्शन (90 किमी) या देलवाड़ा स्टेशन (9 किमी)।"),
                flight = LocalizedText("Diu Airport (8 km) connects directly with Mumbai and Ahmedabad.", "दीव हवाई अड्डा (8 किमी) मुंबई और अहमदाबाद से सीधा जुड़ा है।"),
                bus = LocalizedText("Overnight and daytime buses connect Diu with Una, Somnath, and Ahmedabad.", "ऊना, सोमनाथ और अहमदाबाद से दीव के लिए नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("St. Paul's Church (1.2 km)", "सेंट पॉल चर्च (1.2 किमी)"),
                LocalizedText("Ghoghla Beach (4 km)", "घोघला बीच (4 किमी)"),
                LocalizedText("INS Khukri Memorial (3 km)", "आईएनएस खुकरी स्मारक (3 किमी)")
            ),
            latitude = 20.7145,
            longitude = 70.9963,
            rating = 4.7,
            wikiTitle = "Diu_Fort",
            commonsQuery = "Diu Fort Gujarat Naida Caves"
        ),
        TouristPlace(
            id = "in_nagoa_beach_diu",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            stateId = "in_dn",
            name = LocalizedText("Nagoa Beach, Diu", "नागोआ बीच, दीव"),
            region = LocalizedText("Nagoa, Diu", "नागोआ, दीव"),
            tagline = LocalizedText(
                "Crescent-shaped turquoise cove fringed by rare branching Hoka palm trees",
                "दुर्लभ शाखाओं वाले होका ताड़ के पेड़ों से घिरा अर्धचंद्राकार शांत नीला समुद्र तट"
            ),
            overview = LocalizedText(
                "Curving gracefully into a sheltered two-kilometer horseshoe bay, Nagoa Beach is the jewel of Diu's coastline. Gentle, shallow turquoise waves lap softly onto golden sand, making it unusually calm and inviting compared with rougher western Indian shores.\n\n" +
                    "What makes Nagoa botanically unique in India is its canopy of branching Hyphaene thebaica—locally cherished as Hoka palms—which were introduced centuries ago from East Africa and today sway gently beside shaded beach walkways.",
                "लगभग दो किलोमीटर लंबे अर्धचंद्राकार खाड़ी क्षेत्र में फैला नागोआ बीच दीव के तटीय सौंदर्य का मुकुट है। यहाँ की शांत और उथली नीली लहरें सुनहरी रेत को कोमलता से छूती हैं, जो इसे सुरक्षित तैराकी के लिए आदर्श बनाती हैं।\n\n" +
                    "यहाँ के किनारे सदियों पहले पूर्वी अफ्रीका से लाए गए दुर्लभ शाखाओं वाले 'होका' ताड़ के पेड़ों से सजे हैं, जो भारत में केवल इसी क्षेत्र में विशेष रूप से पाए जाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically anchored along ancient maritime spice routes linking Gujarat's ports with East Africa and the Gulf, Nagoa's sheltered cove sheltered dhows before evolving during Portuguese administration into a quiet coastal retreat.",
                "प्राचीन काल में गुजरात और पूर्वी अफ्रीका के बीच समुद्री व्यापार मार्ग का हिस्सा रही यह सुरक्षित खाड़ी पुर्तगाली शासनकाल में शांत तटीय विश्राम स्थल के रूप में विकसित हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Nagoa Beach thrives as a clean, family-friendly coastal sanctuary offering parasailing, jet-skiing, banana boat rides, camel strolls along the tide line, and freshly prepared coastal snacks beneath swaying palms.",
                "आज नागोआ बीच परिवारों के लिए स्वच्छ समुद्री आकर्षण है, जहाँ पैरासेलिंग, जेट-स्कीइंग, ऊँट की सवारी और ताड़ के वृक्षों के नीचे शांतिपूर्ण विश्राम का आनंद मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk along the southern rocky headland at sunrise for peaceful tide pools and shorebirds.\n• Look closely at the forked trunks of the rare Hoka palm trees lining the shore.\n• Combine with Sunset Point at Chakratirth Beach just a short coastal drive away.",
                "• सूर्योदय के समय दक्षिणी चट्टानी छोर पर टहलें जहाँ समुद्री पक्षी और शांत दृश्य मिलते हैं।\n• किनारे लगे दुर्लभ शाखायुक्त होका ताड़ के पेड़ों को अवश्य निहारें।\n• पास स्थित चक्रतीर्थ बीच के सनसेट पॉइंट पर सूर्यास्त देखें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Delvada Station (16 km) or Veraval Junction (82 km).", "देलवाड़ा स्टेशन (16 किमी) या वेरावल जंक्शन (82 किमी)।"),
                flight = LocalizedText("Diu Airport is situated right beside Nagoa Village (2.5 km).", "दीव हवाई अड्डा नागोआ गाँव से मात्र 2.5 किमी दूर है।"),
                bus = LocalizedText("Local auto-rickshaws and municipal buses connect Diu Town to Nagoa Beach.", "दीव शहर से नागोआ बीच के लिए स्थानीय बसें व ऑटो सहज उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gangeshwar Mahadev Sea Temple (5 km)", "गंगेश्वर महादेव समुद्र मंदिर (5 किमी)"),
                LocalizedText("Chakratirth Sunset Point (6 km)", "चक्रतीर्थ सनसेट पॉइंट (6 किमी)"),
                LocalizedText("Shell Museum Diu (2 km)", "शेल म्यूज़ियम दीव (2 किमी)")
            ),
            latitude = 20.7037,
            longitude = 70.9036,
            rating = 4.6,
            wikiTitle = "Nagoa_Beach",
            commonsQuery = "Nagoa Beach Diu Hoka palm"
        ),
        TouristPlace(
            id = "in_vanganga_silvassa",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_dn",
            name = LocalizedText("Vanganga Lake Garden & Silvassa Wildlife", "वनगंगा झील उद्यान और सिलवासा वन्यजीव"),
            region = LocalizedText("Silvassa, Dadra & Nagar Haveli", "सिलवासा, दादरा एवं नगर हवेली"),
            tagline = LocalizedText(
                "Serene island gardens, Daman Ganga riverfront, and lush Dadra woodland sanctuary",
                "दमन गंगा नदी तट के पास शांत द्वीप उद्यान, नौकायन झील और हरियाली से भरा वन अभयारण्य"
            ),
            overview = LocalizedText(
                "Surrounded by lush emerald Sahyadri foothills in Dadra & Nagar Haveli, Vanganga Lake Garden in Dadra near Silvassa is an idyllic botanical retreat where a tranquil central island sits mirrored across still water. Linked by quaint Japanese-style wooden bridges, flower-decked stone paths, and shaded picnic gazebos, the garden breathes calm into every visit.\n\n" +
                    "Combined with the nearby Vasona Lion Safari and Satmalia Deer Park amid rich deciduous teak woodlands, Silvassa gives travelers an easy, green immersion into western India's forested tribal heartland.",
                "दादरा एवं नगर हवेली की हरी-भरी सह्याद्री पहाड़ियों की गोद में बसा वनगंगा झील उद्यान एक मनमोहक प्राकृतिक विश्राम स्थल है। शांत झील के बीच स्थित द्वीप तक जाने वाले लकड़ी के पुल, पुष्प-वाटिकाएँ और छायादार कुंज इसे बेहद आकर्षक बनाते हैं।\n\n" +
                    "पास ही स्थित वासोना लायन सफारी और सतमालिया हिरण पार्क के साथ सिलवासा क्षेत्र प्रकृति और वन्यजीव प्रेमियों को सघन हरियाली का आनंद प्रदान करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Long inhabited by indigenous Warli, Kokna, and Dhodia tribes famed for geometric white rice-paste Warli folk art, Dadra & Nagar Haveli was liberated from Portuguese governance in 1954 before merging into India's union territory network and developing lush ecological parks.",
                "अपनी विश्वप्रसिद्ध ज्यामितीय वारली लोक कला के लिए जानी जाने वाली वारली और कोकणा जनजातियों की यह पावन भूमि 1954 में पुर्तगाली शासन से मुक्त हुई और तब से यहाँ सुंदर पर्यावरणीय उद्यान विकसित किए गए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Silvassa is treasured by nature-seeking families from Gujarat and Mumbai for paddle-boating at Vanganga, strolling riverside trails along Dudhni Lake, and exploring traditional Warli tribal crafts.",
                "आज गुजरात और मुंबई के पर्यटक वनगंगा में नौकायन, दुधनी झील की सैर और पारंपरिक वारली हस्तशिल्प के लिए सिलवासा की यात्रा करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Enjoy relaxed paddle-boating around Vanganga's wooded central islands in late afternoon.\n• Drive onwards to Dudhni Lake waterfront for misty morning reflections across Madhuban Dam.\n• Look for authentic Warli paintings crafted by local Silvassa artisans.",
                "• दोपहर बाद वनगंगा झील के हरियाली भरे द्वीपों के चारों ओर पैडल बोटिंग का आनंद लें।\n• मधुबन बांध से बनी दुधनी झील के तट पर सुबह का शांत दृश्य देखें।\n• स्थानीय शिल्पकारों द्वारा निर्मित पारंपरिक वारली चित्रकला को देखना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and lush monsoon months July–September)", "अक्टूबर से मार्च (व मानसून जुलाई-सितंबर)"),
            howToReach = HowToReach(
                train = LocalizedText("Vapi Railway Station (17 km) on the Mumbai–Ahmedabad Western line.", "वापी रेलवे स्टेशन (17 किमी) मुंबई-अहमदाबाद मुख्य रेलमार्ग पर स्थित है।"),
                flight = LocalizedText("Daman Airport (28 km) or Surat Airport (130 km).", "दमन हवाई अड्डा (28 किमी) या सूरत हवाई अड्डा (130 किमी)।"),
                bus = LocalizedText("Frequent buses and shared cabs ply between Vapi, Daman, and Silvassa.", "वापी, दमन और सिलवासा के बीच नियमित बसें और टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Satmalia Deer Park (16 km)", "सतमालिया हिरण पार्क (16 किमी)"),
                LocalizedText("Dudhni Lake / Madhuban Dam (35 km)", "दुधनी झील / मधुबन बांध (35 किमी)"),
                LocalizedText("Swaminarayan Temple, Silvassa (6 km)", "स्वामीनारायण मंदिर, सिलवासा (6 किमी)")
            ),
            latitude = 20.3081,
            longitude = 72.9718,
            rating = 4.5,
            wikiTitle = "Silvassa",
            commonsQuery = "Vanganga Lake Garden Silvassa Dadra"
        ),

        // ================= MAHARASHTRA EXTRAS (in_mh) =================
        TouristPlace(
            id = "in_ajanta_ellora",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_mh",
            name = LocalizedText("Ajanta & Ellora Caves", "अजंता और एलोरा की गुफाएँ"),
            region = LocalizedText("Chhatrapati Sambhajinagar, Maharashtra", "छत्रपति संभाजीनगर, महाराष्ट्र"),
            tagline = LocalizedText(
                "Twin UNESCO rock-cut wonders spanning Buddhist murals and the monolithic Kailasa Temple",
                "बौद्ध भित्तिचित्रों और एकाश्म कैलास मंदिर की अद्वितीय चट्टानी शिल्पकला वाले युगल यूनेस्को विश्व धरोहर स्थल"
            ),
            overview = LocalizedText(
                "Chiseled painstakingly by hand out of sheer Deccan volcanic basalt cliffs, the twin complexes of Ajanta and Ellora represent the pinnacle of ancient Indian rock-cut architecture. Ajanta's 30 horseshoe-curved caves preserve luminous frescoes and serene Jataka tale paintings illuminating Buddha's life inside dark viharas.\n\n" +
                    "Ninety kilometers away, Ellora's 34 sanctuaries showcase astonishing religious harmony—Buddhist, Hindu, and Jain shrines carved side by side. At their heart stands Cave 16, the stupendous Kailasa Temple: carved top-down from a single colossal rock ridge with towering elephants, pillared halls, and celestial friezes.",
                "दक्कन की विशाल बेसाल्ट चट्टानों को हाथों से तराशकर बनाई गई अजंता और एलोरा की गुफाएँ प्राचीन भारतीय स्थापत्य का सर्वोच्च शिखर हैं। अजंता की घोड़े की नाल जैसी आकार की 30 गुफाओं में भगवान बुद्ध और जातक कथाओं के जीवंत भित्तिचित्र आज भी चमकते हैं।\n\n" +
                    "वहीं एलोरा की 34 गुफाएँ बौद्ध, हिंदू और जैन धर्मों के अद्भुत सह-अस्तित्व को दर्शाती हैं, जिनके केंद्र में एक ही चट्टान को ऊपर से नीचे काटकर बनाया गया विश्वप्रसिद्ध 'कैलास मंदिर' (गुफा 16) स्थित है।"
            ),
            historyAndOrigin = LocalizedText(
                "Ajanta was carved across two phases—from the 2nd century BCE under Satavahana patronage and the 5th century CE golden era under Emperor Harishena of the Vakataka dynasty. Ellora flourished between the 6th and 10th centuries CE under Kalachuri, Chalukya, and Rashtrakuta monarchs, notably Krishna I who commissioned the monolithic Kailasa Temple.",
                "अजंता की गुफाओं का निर्माण दो चरणों (द्वितीय शताब्दी ईसा पूर्व सातवाहन काल तथा 5वीं सदी ई. वाकाटक सम्राट हरिषेण काल) में हुआ। एलोरा 6वीं से 10वीं सदी के बीच कलचुरि, चालुक्य व राष्ट्रकूट शासकों (विशेषकर कृष्ण प्रथम) के संरक्षण में विकसित हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Both inscribed as UNESCO World Heritage Sites in 1983, Ajanta and Ellora continue to astonish architects, art historians, and travelers worldwide with the sheer audacity of top-down stone excavation and mineral pigment artistry.",
                "1983 में यूनेस्को विश्व धरोहर घोषित अजंता और एलोरा आज भी अपनी बिना जोड़ वाली चट्टानी नक्काशी और प्राकृतिक खनिज रंगों के लिए विश्व भर के शोधकर्ताओं और पर्यटकों को विस्मित करती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Dedicate one full morning to Ajanta Viewpoint and the painted caves, and another day to Ellora's Kailasa Temple.\n• Carry a gentle flashlight or check guided commentary to appreciate subtle ceiling murals at Ajanta.\n• Climb the side steps overlooking Cave 16 (Kailasa) at Ellora for an unforgettable aerial perspective.",
                "• अजंता की चित्रित गुफाओं और एलोरा के कैलास मंदिर के लिए अलग-अलग दिन निर्धारित करें।\n• अजंता के भित्तिचित्रों की बारीकियाँ देखने के लिए गाइड का सहयोग लेना उपयोगी होता है।\n• एलोरा में गुफा 16 (कैलास मंदिर) के ऊपरी चट्टानी छोर पर जाकर पूरा विहंगम दृश्य अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (plus misty green Waghora gorge in August–September)", "अक्टूबर से मार्च (और मानसून में हरा-भरा वाघोरा क्षेत्र)"),
            howToReach = HowToReach(
                train = LocalizedText("Chhatrapati Sambhajinagar (Aurangabad) Railway Station (30 km from Ellora, 100 km from Ajanta).", "छत्रपति संभाजीनगर रेलवे स्टेशन (एलोरा से 30 किमी, अजंता से 100 किमी)।"),
                flight = LocalizedText("Chhatrapati Sambhajinagar Airport (IXU) connects to Mumbai, Delhi, and Hyderabad.", "छत्रपति संभाजीनगर हवाई अड्डा मुंबई, दिल्ली और हैदराबाद से जुड़ा है।"),
                bus = LocalizedText("MSRTC tourist buses and cabs run regularly from Chhatrapati Sambhajinagar and Jalgaon.", "छत्रपति संभाजीनगर और जलगाँव से नियमित बसें व टैक्सियाँ उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bibi Ka Maqbara (30 km from Ellora)", "बीबी का मकबरा (एलोरा से 30 किमी)"),
                LocalizedText("Daulatabad (Devagiri) Fort (14 km from Ellora)", "दौलताबाद / देवगिरी किला (एलोरा से 14 किमी)"),
                LocalizedText("Grishneshwar Jyotirlinga Temple (1 km from Ellora)", "घृष्णेश्वर ज्योतिर्लिंग मंदिर (एलोरा से 1 किमी)")
            ),
            latitude = 20.0268,
            longitude = 75.1771,
            rating = 4.9,
            wikiTitle = "Ellora_Caves",
            commonsQuery = "Ellora Caves Kailasa Temple Ajanta Maharashtra"
        ),
        TouristPlace(
            id = "in_mahabaleshwar",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_mh",
            name = LocalizedText("Mahabaleshwar", "महाबलेश्वर"),
            region = LocalizedText("Satara, Maharashtra", "सातारा, महाराष्ट्र"),
            tagline = LocalizedText(
                "Verdant Sahyadri plateau of mist-draped valleys, ancient Krishna temple, and fresh strawberries",
                "धुंध से ढकी सह्याद्री की घाटियों, प्राचीन पंचगंगा मंदिर और ताज़ी स्ट्रॉबेरी के बागानों का हिल स्टेशन"
            ),
            overview = LocalizedText(
                "Crowning a dramatic forested tableland in the Western Ghats at 1,353 meters, Mahabaleshwar is Maharashtra's most beloved mountain sanctuary. Overlooking precipitous valleys carved by the Savitri and Krishna rivers, its scenic cliff viewpoints—Arthur's Seat, Elephant's Head Point, and Wilson Point—frame endless horizons of layered green ridges and cascading monsoon mists.\n\n" +
                    "Between forest walks and serene boating on Venna Lake, the town's cool soil produces India's finest ruby-red strawberries, enjoyed fresh with whipped cream along lively hillside farms and winding market lanes.",
                "पश्चिमी घाट की 1,353 मीटर ऊँची हरियाली भरी पहाड़ियों पर बसा महाबलेश्वर महाराष्ट्र का सबसे लोकप्रिय पर्वतीय स्थल है। आर्थर सीट, एलिफेंट हेड पॉइंट और विल्सन पॉइंट जैसे व्यूपॉइंट से गहरी घाटियों और बादलों के अद्भुत दृश्य दिखाई देते हैं।\n\n" +
                    "वेन्ना झील में नौकायन और प्राचीन पंचगंगा मंदिर के दर्शन के साथ यहाँ के प्रसिद्ध स्ट्रॉबेरी फार्म पर्यटकों को ताज़गी से भर देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Named after the revered 16th-century Mahabaleshwar Shiva shrine where five sacred rivers—including the Krishna—symbolically originate inside the Panchganga Temple, the hill station entered colonial records when Sir John Malcolm established it as the summer capital of the Bombay Presidency in 1828, while nearby Pratapgad Fort remains forever etched in Maratha history from Chhatrapati Shivaji Maharaj's 1659 victory.",
                "प्राचीन महाबलेश्वर शिव मंदिर और पाँच नदियों (कृष्णा आदि) के उद्गम स्थल पंचगंगा के नाम पर प्रसिद्ध यह स्थान 1828 में बॉम्बे प्रेसीडेंसी की ग्रीष्मकालीन राजधानी बना। पास स्थित प्रतापगढ़ किला छत्रपति शिवाजी महाराज के शौर्य का ऐतिहासिक साक्षी है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Mahabaleshwar delights visitors year-round with Mapro Garden strawberry harvests in winter, emerald cloud blankets during the rains, and heritage horseback trails around colonial stone bungalows.",
                "आज शीतकाल में स्ट्रॉबेरी महोत्सव और मानसून में बादलों से घिरी घाटियाँ महाबलेश्वर को वर्षभर का प्रिय पर्यटन स्थल बनाती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Catch sunrise at Wilson Point and panoramic valley cliffs at Arthur's Seat.\n• Hike or drive up to historic Pratapgad Fort towering amid lush ridges.\n• Taste farm-fresh strawberries and mulberries around Panchgani–Mahabaleshwar road.",
                "• विल्सन पॉइंट से सूर्योदय और आर्थर सीट से गहरी घाटियों के दृश्य अवश्य देखें।\n• ऐतिहासिक प्रतापगढ़ किले की यात्रा करके मराठा इतिहास को करीब से जानें।\n• महाबलेश्वर-पंचगनी मार्ग पर ताज़ी स्ट्रॉबेरी व शहतूत का स्वाद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to June (July–September for dramatic mist and waterfalls)", "अक्टूबर से जून (जुलाई-सितंबर झरनों व कोहरे के लिए)"),
            howToReach = HowToReach(
                train = LocalizedText("Satara Railway Station (55 km) or Pune Junction (120 km).", "सातारा रेलवे स्टेशन (55 किमी) या पुणे जंक्शन (120 किमी)।"),
                flight = LocalizedText("Pune International Airport (130 km).", "पुणे अंतरराष्ट्रीय हवाई अड्डा (130 किमी)।"),
                bus = LocalizedText("Frequent state and Volvo buses operate from Pune and Mumbai via NH-48 and Wai.", "पुणे और मुंबई से वाई मार्ग द्वारा नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pratapgad Fort (24 km)", "प्रतापगढ़ किला (24 किमी)"),
                LocalizedText("Panchgani Table Land (19 km)", "पंचगनी टेबल लैंड (19 किमी)"),
                LocalizedText("Venna Lake & Panchganga Temple (5 km)", "वेन्ना झील व पंचगंगा मंदिर (5 किमी)")
            ),
            latitude = 17.9307,
            longitude = 73.6477,
            rating = 4.7,
            wikiTitle = "Mahabaleshwar",
            commonsQuery = "Mahabaleshwar Western Ghats Venna Lake"
        ),
        TouristPlace(
            id = "in_thoseghar_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_mh",
            name = LocalizedText("Thoseghar Waterfalls", "ठोसेघर जलप्रपात"),
            region = LocalizedText("Satara, Maharashtra", "सातारा, महाराष्ट्र"),
            tagline = LocalizedText(
                "Dramatic 200-meter series of roaring Sahyadri monsoon cascades framed by wildflower plateaus",
                "सह्याद्री की हरी वादियों में 200 मीटर की ऊँचाई से गिरते झरनों की शानदार शृंखला"
            ),
            overview = LocalizedText(
                "Nestled in a deep emerald gorge near Satara on the edge of the Konkan escarpment, Thoseghar Waterfalls bursts into roaring majesty every monsoon. Instead of a single drop, the Tarali stream plunges down a dramatic stepped cliff in multiple silver cascades culminating in a thunderous 200-meter plunge into the forested canyon below.\n\n" +
                    "Well-laid concrete viewing decks allow families and photographers to take in the misty panorama safely, while the nearby Kaas Plateau—Maharashtra's UNESCO-listed Valley of Flowers—erupts in thousands of wild blooms right nearby.",
                "सातारा के पास कोंकण कगार की गहरी हरित घाटी में स्थित ठोसेघर जलप्रपात मानसून के दिनों में अद्भुत गर्जना के साथ बहता है। यहाँ जलधारा कई सीढ़ीदार चट्टानों से होते हुए लगभग 200 मीटर की ऊँचाई से नीचे सघन वन घाटी में गिरती है।\n\n" +
                    "सुव्यवस्थित व्यूइंग डेक से धुंध भरे इस झरने का सुरक्षित दृश्य दिखता है, और पास ही महाराष्ट्र की 'फूलों की घाटी' कास पठार स्थित है।"
            ),
            historyAndOrigin = LocalizedText(
                "Named after nearby Thoseghar village, the gorge served as a quiet seasonal watershed for rural Satara farming hamlets for generations before Maharashtra's eco-tourism board constructed safe stone railings, walkways, and elevated galleries to protect both visitors and the fragile Western Ghats slope.",
                "निकटवर्ती ठोसेघर गाँव के नाम पर प्रसिद्ध यह जलप्रपात सदियों से स्थानीय कृषि क्षेत्र की जीवनरेखा रहा है। बाद में वन एवं पर्यटन विभाग ने पर्यटकों की सुरक्षा और पर्यावरण संरक्षण हेतु व्यवस्थित प्लेटफॉर्म विकसित किए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every July through October, Thoseghar draws weekend nature lovers from Pune, Kolhapur, and Mumbai alongside the adjacent Chalkewadi wind-farm plateau, where giant white windmills spin dreamily through rolling monsoon clouds.",
                "जुलाई से अक्टूबर के बीच पुणे, कोल्हापुर और मुंबई से प्रकृति प्रेमी ठोसेघर और पास के चाळकेवाड़ी पवनचक्की पठार की धुंध भरी सुंदरता निहारने आते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit between August and October for thunderous waterfall volume and blooming wildflower meadows.\n• Combine your trip with Kaas Plateau (Valley of Flowers) and Sajjangad Fort on the same route.\n• Wear sturdy non-slip footwear as viewing walkways stay delightfully misty.",
                "• झरनों के पूरे वेग और हरियाली के लिए अगस्त से अक्टूबर के बीच यात्रा करें।\n• इसी मार्ग पर स्थित कास पठार (फूलों की घाटी) और सज्जनगढ़ किले की सैर अवश्य जोड़ें।\n• फिसलन से बचने के लिए अच्छी पकड़ वाले जूते पहनें।"
            ),
            bestTimeToVisit = LocalizedText("July to November (peak monsoon & post-monsoon bloom)", "जुलाई से नवंबर (मानसून और उसके तुरंत बाद)"),
            howToReach = HowToReach(
                train = LocalizedText("Satara Railway Station (28 km) connects to Pune, Kolhapur, and Mumbai.", "सातारा रेलवे स्टेशन (28 किमी) पुणे, कोल्हापुर और मुंबई से जुड़ा है।"),
                flight = LocalizedText("Pune Airport (140 km) or Kolhapur Airport (130 km).", "पुणे हवाई अड्डा (140 किमी) या कोल्हापुर हवाई अड्डा (130 किमी)।"),
                bus = LocalizedText("Local MSRTC buses and hired cabs run smoothly from Satara city via Sajjangad.", "सातारा शहर से सज्जनगढ़ मार्ग द्वारा बसें व टैक्सियाँ उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kaas Plateau Valley of Flowers (22 km)", "कास पठार (फूलों की घाटी) (22 किमी)"),
                LocalizedText("Sajjangad Fort (14 km)", "सज्जनगढ़ किला (14 किमी)"),
                LocalizedText("Chalkewadi Windmill Plateau (6 km)", "चाळकेवाड़ी पवनचक्की पठार (6 किमी)")
            ),
            latitude = 17.5966,
            longitude = 73.8447,
            rating = 4.6,
            wikiTitle = "Thoseghar_Waterfalls",
            commonsQuery = "Thoseghar Waterfalls Satara Maharashtra"
        ),

        // ================= GOA EXTRAS (in_ga) =================
        TouristPlace(
            id = "in_basilica_bom_jesus",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_ga",
            name = LocalizedText("Basilica of Bom Jesus, Old Goa", "बेसिलिका ऑफ़ बॉम जीसस, ओल्ड गोवा"),
            region = LocalizedText("Old Goa, Goa", "ओल्ड गोवा, गोवा"),
            tagline = LocalizedText(
                "UNESCO World Heritage baroque church housing the sacred relics of St. Francis Xavier",
                "संत फ्रांसिस ज़ेवियर के पावन अवशेषों को संजोए यूनेस्को विश्व धरोहर बारोक गिरजाघर"
            ),
            overview = LocalizedText(
                "Standing in commanding unplastered laterite red stone amidst the manicured palm lawns of Old Goa, the Basilica of Bom Jesus is one of Christianity's most revered monuments in Asia. Its towering triple-tiered façade blends Renaissance geometry with intricate Baroque carvings, while its gilded high altar glows in quiet majesty inside.\n\n" +
                    "Inside a richly carved Florentine marble-and-silver mausoleum rest the incorrupt mortal remains of St. Francis Xavier, drawing pilgrims and heritage admirers of all faiths across peaceful cloistered courtyards and galleries.",
                "ओल्ड गोवा के हरियाली भरे उद्यानों के बीच गहरे लाल लेटेराइट पत्थर से निर्मित बेसिलिका ऑफ़ बॉम जीसस एशिया के सबसे पावन और प्रसिद्ध ईसाई स्मारकों में से एक है। इसका त्रि-स्तरीय अग्रभाग पुनर्जागरण और बारोक स्थापत्य कला का अद्भुत संगम प्रस्तुत करता है।\n\n" +
                    "गिरजाघर के भीतर संगमरमर और चाँदी से सजे कलात्मक मकबरे में संत फ्रांसिस ज़ेवियर के पावन अवशेष सुरक्षित हैं, जहाँ विश्व भर से श्रद्धालु व इतिहास प्रेमी दर्शन के लिए आते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Consecrated in 1605 CE by the Jesuit Order during Old Goa's zenith as the 'Rome of the East,' the church was designed by Father Domingos Fernandes. It received the revered body of St. Francis Xavier in 1622 and was elevated to a Minor Basilica by Pope Pius XII in 1946 before earning UNESCO World Heritage status in 1986.",
                "1605 ई. में जेसुइट संघ द्वारा प्रतिष्ठित इस गिरजाघर में 1622 में संत फ्रांसिस ज़ेवियर का पार्थिव शरीर रखा गया। 1946 में इसे 'माइनर बेसिलिका' का दर्जा मिला और 1986 में यह यूनेस्को विश्व धरोहर स्थल घोषित हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the Basilica anchors Old Goa's tranquil heritage precinct alongside the soaring Se Cathedral directly across the road. Every decade, the solemn Exposition of St. Francis Xavier's relics unites millions of pilgrims in celebration and devotion.",
                "आज यह गिरजाघर ठीक सामने स्थित भव्य 'से कैथेड्रल' के साथ ओल्ड गोवा के शांत धरोहर परिसर का केंद्र है। प्रत्येक दस वर्ष में यहाँ संत के अवशेषों की विशेष दर्शन प्रदर्शनी आयोजित होती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Cross the heritage square immediately opposite to explore Asia's grand Se Cathedral and St. Catherine's Chapel.\n• Step into the upper art gallery inside the Basilica compound to admire Goan sacred paintings.\n• Dress modestly out of respect when entering the active prayer sanctuary.",
                "• सड़क पार स्थित विशाल 'से कैथेड्रल' और सेंट कैथरीन चैपल का भ्रमण भी अवश्य करें।\n• परिसर के भीतर स्थित कला दीर्घा में प्राचीन धार्मिक चित्र देखें।\n• सक्रिय प्रार्थना स्थल होने के कारण शालीन वस्त्र धारण करें।"
            ),
            bestTimeToVisit = LocalizedText("November to March (and Feast of St. Francis Xavier in early December)", "नवंबर से मार्च (दिसंबर में विशेष पर्व)"),
            howToReach = HowToReach(
                train = LocalizedText("Karmali Railway Station (3 km) or Madgaon Junction (33 km).", "करमाली रेलवे स्टेशन (3 किमी) या मडगाँव जंक्शन (33 किमी)।"),
                flight = LocalizedText("Goa International Airport, Dabolim (26 km) or Manohar International Airport, Mopa (38 km).", "डाबोलिम एयरपोर्ट (26 किमी) या मोपा एयरपोर्ट (38 किमी)।"),
                bus = LocalizedText("Frequent Kadamba buses connect Panaji Bus Stand (10 km) directly with Old Goa.", "पणजी बस स्टैंड (10 किमी) से ओल्ड गोवा के लिए नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Se Cathedral, Old Goa (150 m)", "से कैथेड्रल, ओल्ड गोवा (150 मीटर)"),
                LocalizedText("Church of St. Augustine Ruins (900 m)", "सेंट ऑगस्टीन खंडहर (900 मीटर)"),
                LocalizedText("Fontainhas Latin Quarter, Panaji (10 km)", "फ़ॉन्टेनहास लैटिन क्वार्टर, पणजी (10 किमी)")
            ),
            latitude = 15.5009,
            longitude = 73.9116,
            rating = 4.8,
            wikiTitle = "Basilica_of_Bom_Jesus",
            commonsQuery = "Basilica of Bom Jesus Old Goa"
        ),
        TouristPlace(
            id = "in_aguada_fort_goa",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_ga",
            name = LocalizedText("Fort Aguada & Sinquerim Point", "फोर्ट अगुआड़ा और सिंक्वेरिम पॉइंट"),
            region = LocalizedText("Candolim, North Goa", "कैंडोलिम, उत्तरी गोवा"),
            tagline = LocalizedText(
                "Mighty 17th-century coastal rampart overlooking the Mandovi estuary and historic lighthouse",
                "मांडोवी नदी के मुहाने और अरब सागर की निगरानी करता 17वीं सदी का भव्य तटीय दुर्ग व लाइटहाउस"
            ),
            overview = LocalizedText(
                "Perched dramatically atop a rocky laterite headland where the Mandovi River meets the Arabian Sea, Fort Aguada stands as North Goa's proudest maritime sentinel. Its sweeping circular bastions, deep dry moat, and iconic four-story whitewashed lighthouse—one of the oldest in Asia—frame breathtaking ocean sunsets and endless views curving southward toward Panaji and Dona Paula.\n\n" +
                    "Named after the Portuguese word for 'water' because of natural freshwater springs inside its compound that replenished ocean galleons, the fort's lower sea-wall at Sinquerim meets golden waves beneath swaying palms.",
                "जहाँ मांडोवी नदी अरब सागर से मिलती है, उस ऊँचे चट्टानी मुहाने पर स्थित फोर्ट अगुआड़ा उत्तरी गोवा का गौरवशाली समुद्री प्रहरी है। इसके मजबूत लेटेराइट परकोटे, गहरी खाई और एशिया के सबसे पुराने प्रकाशस्तंभों (लाइटहाउस) में से एक से अरब सागर के सूर्यास्त का अद्भुत दृश्य दिखता है।\n\n" +
                    "परिसर के भीतर स्थित मीठे पानी के प्राकृतिक झरनों से समुद्री जहाजों को पेयजल मिलने के कारण इसे 'अगुआड़ा' (जल स्थान) नाम दिया गया।"
            ),
            historyAndOrigin = LocalizedText(
                "Completed in 1612 CE by the Portuguese to defend Old Goa's river approach against Dutch and Maratha fleets, Fort Aguada boasted 79 cannons and a massive vaulted underground cistern storing over ten million liters of freshwater. Its famous central lighthouse tower was added in 1864.",
                "डच और मराठा नौसेनाओं से रक्षा हेतु पुर्तगालियों ने 1612 ई. में इस दुर्ग का निर्माण पूरा किया था। इसमें 79 तोपें और लाखों लीटर मीठे जल का विशाल भूमिगत जलाशय था; प्रसिद्ध लाइटहाउस 1864 में जोड़ा गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Fort Aguada is a vibrant heritage landmark linking Sinquerim, Candolim, and Calangute beaches—frequented by sunset walkers, photographers, and history lovers exploring Goa's coastal defense line alongside nearby Chapora Fort.",
                "आज फोर्ट अगुआड़ा सिंक्वेरिम, कैंडोलिम और कलंगुट समुद्र तटों के पास सूर्यास्त और समुद्री इतिहास के शौकीनों का प्रमुख केंद्र है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive around 5:00 PM to walk the seaward ramparts as golden sunlight paints the Arabian Sea.\n• Walk down toward the lower Sinquerim Fort bastion jutting directly into crashing waves.\n• Combine with Chapora Fort and Anjuna cliffside views across North Goa.",
                "• शाम लगभग 5 बजे पहुँचें जब डूबते सूरज की सुनहरी किरणें समुद्र और किले को रंग देती हैं।\n• लहरों से सटे निचले सिंक्वेरिम किले के हिस्से तक भी अवश्य जाएँ।\n• उत्तरी गोवा में चपोरा किला और अंजुना बीच की सैर भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Thivim Railway Station (22 km) or Karmali Station (23 km).", "थिवीम रेलवे स्टेशन (22 किमी) या करमाली स्टेशन (23 किमी)।"),
                flight = LocalizedText("Goa Dabolim Airport (38 km) or Manohar Mopa Airport (34 km).", "डाबोलिम एयरपोर्ट (38 किमी) या मोपा एयरपोर्ट (34 किमी)।"),
                bus = LocalizedText("Buses and taxis run frequently from Panaji (16 km) and Mapusa to Candolim–Sinquerim.", "पणजी (16 किमी) और मापुसा से कैंडोलिम-सिंक्वेरिम के लिए नियमित वाहन मिलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sinquerim & Candolim Beach (1.5 km)", "सिंक्वेरिम व कैंडोलिम बीच (1.5 किमी)"),
                LocalizedText("Reis Magos Fort (9 km)", "रीस मागोस किला (9 किमी)"),
                LocalizedText("Chapora Fort (14 km)", "चपोरा किला (14 किमी)")
            ),
            latitude = 15.4920,
            longitude = 73.7737,
            rating = 4.6,
            wikiTitle = "Fort_Aguada",
            commonsQuery = "Fort Aguada Lighthouse Goa"
        )
    )
}
