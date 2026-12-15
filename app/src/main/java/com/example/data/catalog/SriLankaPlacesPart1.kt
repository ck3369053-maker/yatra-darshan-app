package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object SriLankaPlacesPart1 {
    val places: List<TouristPlace> = listOf(
        // 1. Mirissa Beach & Coconut Tree Hill
        TouristPlace(
            id = "lk_mirissa_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Mirissa Beach & Coconut Tree Hill", "मिरिसा बीच और कोकोनट ट्री हिल"),
            region = LocalizedText("Matara District, Southern Province", "मातारा जिला, दक्षिणी प्रांत"),
            tagline = LocalizedText(
                "Crescent golden bay famous for blue whale sightings and palm-crowned red cliffs",
                "नीली व्हेल के दर्शन और ताड़ से सजी लाल चट्टानों के लिए प्रसिद्ध अर्धचंद्राकार सुनहरा तट"
            ),
            overview = LocalizedText(
                "Mirissa is one of Sri Lanka's most captivating southern coastal bays, framed by a sweeping crescent of soft golden sand, gently rolling turquoise swells, and dense groves of leaning coconut palms. Located along the deep continental shelf of the Indian Ocean, this laid-back fishing village has blossomed into a beloved tropical haven without losing its warm southern island charm.\n\n" +
                    "On the eastern headland rises the iconic Coconut Tree Hill—a rust-red laterite promontory covered in dozens of slender palm trees overlooking crashing white surf and endless cobalt horizons. On the western end sits Parrot Rock, a small weathered sea-stack accessible across shallow turquoise tide pools at low water, offering panoramic views over the entire curving shoreline.\n\n" +
                    "Beyond its postcard beauty, Mirissa holds global renown as one of the world's premier marine wildlife corridors, where massive blue whales, sperm whales, and acrobatic pods of spinner dolphins glide close to shore along the deep submarine canyon south of the island.",
                "मिरिसा श्रीलंका के दक्षिणी तट की सबसे मनमोहक खाड़ियों में से एक है, जहाँ कोमल सुनहरी रेत का विस्तृत अर्धचंद्राकार तट, फिरोज़ी लहरें और झुके हुए नारियल के पेड़ों के घने कुंज यात्रियों का स्वागत करते हैं। हिंद महासागर के गहरे समुद्री किनारे पर बसा यह शांत मछुआरा गाँव आज एक प्रसिद्ध उष्णकटिबंधीय पर्यटन केंद्र बन गया है, फिर भी इसने अपनी पारंपरिक दक्षिणी द्वीपीय सादगी को संजोए रखा है।\n\n" +
                    "तट के पूर्वी छोर पर प्रसिद्ध 'कोकोनट ट्री हिल' स्थित है—लाल लेटराइट मिट्टी की एक उभरी हुई पहाड़ी, जिस पर दर्जनों ऊँचे नारियल के पेड़ और नीचे टकराती सफेद लहरें एक स्वप्निल दृश्य रचती हैं। पश्चिमी सिरे पर 'पैरट रॉक' नामक समुद्री चट्टान है, जहाँ कम ज्वार के समय उथले पानी से चलकर पहुँचा जा सकता है और पूरे समुद्र तट का विहंगम नजारा दिखाई देता है।\n\n" +
                    "अपनी प्राकृतिक सुंदरता के अलावा, मिरिसा दुनिया के सबसे प्रमुख समुद्री वन्यजीव गलियारों में से एक है। यहाँ तट से कुछ ही दूरी पर विशाल नीली व्हेल (ब्लू व्हेल), स्पर्म व्हेल और उछलती हुई स्पिनर डॉल्फ़िन के झुंड विचरण करते दिखाई देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "For centuries, Mirissa was a quiet traditional maritime settlement in Sri Lanka's historic Ruhuna kingdom, sustained by outrigger catamarans known as oruwa and cinnamon-and-coconut trade along the southern coast. Its natural deep-water harbour sheltered local skippers navigating the rough monsoon currents between Galle and Hambantota.\n\n" +
                    "Mirissa's transformation began in the late twentieth century when marine biologists documented a resident population of northern Indian Ocean blue whales migrating just a few nautical miles offshore where the ocean floor plunges sharply. Following the recovery after the 2004 Indian Ocean tsunami, local communities rebuilt eco-conscious guesthouses, surf schools, and regulated marine-watching cooperatives, turning Mirissa into a symbol of coastal resilience.",
                "सदियों तक मिरिसा श्रीलंका के ऐतिहासिक रुहुना साम्राज्य के अंतर्गत एक शांत पारंपरिक समुद्री बस्ती रहा, जहाँ का जीवन 'ओरुवा' नामक पारंपरिक नावों से मछली पकड़ने और दक्षिणी तट पर दालचीनी व नारियल के व्यापार पर निर्भर था। इसके प्राकृतिक गहरे बंदरगाह ने गाले और हंबनटोटा के बीच यात्रा करने वाले नाविकों को मानसूनी धाराओं से सुरक्षित आश्रय दिया।\n\n" +
                    "बीसवीं सदी के अंत में समुद्री जीवविज्ञानियों ने यहाँ तट से कुछ ही समुद्री मील दूर उत्तरी हिंद महासागर की ब्लू व्हेल की स्थायी आवाजाही की खोज की, क्योंकि यहाँ समुद्र तल अचानक बहुत गहरा हो जाता है। 2004 की सुनामी के बाद स्थानीय समुदायों ने पर्यावरण-अनुकूल अतिथिगृह, सर्फिंग स्कूल और सुरक्षित समुद्री भ्रमण सहकारी समितियाँ स्थापित कर मिरिसा को तटीय पुनरुत्थान का जीवंत प्रतीक बना दिया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Mirissa radiates a vibrant yet relaxed coastal rhythm. At dawn, colorful wooden fishing boats return to Mirissa Harbour with fresh yellowfin tuna and mahi-mahi while photographers gather atop Coconut Tree Hill to watch golden light pour across the palms. By midday, beginner and intermediate surfers ride smooth reef breaks along the western bay while swimmers relax beneath shaded beach cabanas.\n\n" +
                    "As twilight paints the sky in shades of tangerine and violet, beachfront eateries illuminate the sand with warm lanterns and lay out fresh seafood displays cooked with fragrant Sri Lankan spices, curry leaves, and coconut sambol. The local Sinhalese coastal community is renowned for gracious hospitality, blending traditional southern village life with a cosmopolitan surf-and-ocean culture.",
                "आज मिरिसा एक जीवंत किंतु सुकूनभरी तटीय लय से सराबोर है। भोर होते ही रंग-बिरंगी लकड़ी की मछुआरा नावें ताज़ी मछलियाँ लेकर मिरिसा बंदरगाह लौटती हैं, जबकि फोटोग्राफर कोकोनट ट्री हिल पर सुनहरे सूर्योदय को कैमरे में कैद करते हैं। दोपहर में सर्फिंग के शौकीन पश्चिमी खाड़ी की लहरों पर सवारी करते हैं और तैराक शांत पानी का आनंद लेते हैं।\n\n" +
                    "शाम ढलते ही जब आसमान नारंगी और बैंगनी रंगों में रँग जाता है, तब समुद्र तट के रेस्तरां लालटेन की रोशनी से जगमगा उठते हैं और स्थानीय श्रीलंकाई मसालों, करी पत्ता व नारियल संबोल के साथ ताज़ा समुद्री व्यंजन परोसते हैं। यहाँ का स्थानीय सिंहली तटीय समुदाय अपनी आत्मीय मेहमाननवाज़ी के लिए जाना जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk to Coconut Tree Hill shortly after sunrise for soft golden lighting and fewer crowds.\n" +
                    "• Explore Secret Beach tucked behind the western rocky headland for a secluded emerald cove.\n" +
                    "• Climb Parrot Rock carefully only during calm low tide while wearing grippy water sandals.\n" +
                    "• Choose certified, eco-responsible marine operators who keep respectful viewing distances from whales and dolphins.\n" +
                    "• Carry reef-safe sunscreen, light cotton wear, and hydration for the humid tropical sun.",
                "• सुनहरी रोशनी और कम भीड़ के लिए सूर्योदय के तुरंत बाद कोकोनट ट्री हिल की सैर करें।\n" +
                    "• पश्चिमी चट्टानी पहाड़ी के पीछे छिपे शांत 'सीक्रेट बीच' के पन्ना-हरे पानी का अनुभव अवश्य लें।\n" +
                    "• पैरट रॉक पर केवल शांत और कम ज्वार के समय अच्छी पकड़ वाले सैंडल पहनकर ही चढ़ें।\n" +
                    "• व्हेल और डॉल्फ़िन देखने के लिए हमेशा प्रमाणित व पर्यावरण-संवेदनशील नाव संचालकों का चुनाव करें।\n" +
                    "• उष्णकटिबंधीय धूप से बचाव के लिए रीफ-सेफ सनस्क्रीन, हल्के सूती कपड़े और पर्याप्त पानी साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "November to April (calm seas, clear skies, peak whale watching)",
                "नवंबर से अप्रैल (शांत समुद्र, साफ आसमान और व्हेल दर्शन का सर्वोत्तम समय)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Take the scenic Southern Coastal Railway from Colombo Fort to Weligama Station (7 km) or Mirissa Station (2 km).",
                    "कोलंबो फोर्ट से दर्शनीय दक्षिणी तटीय रेलवे द्वारा वेलीगामा स्टेशन (7 किमी) या मिरिसा स्टेशन (2 किमी) पहुँचें।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (175 km, ~2.5 hours via Southern Expressway E01).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (175 किमी, दक्षिणी एक्सप्रेसवे E01 से लगभग 2.5 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent expressway buses run from Colombo Makumbura Multimodal Center to Matara, followed by a short coastal ride to Mirissa.",
                    "कोलंबो के मकुंबुरा केंद्र से मातारा तक नियमित एक्सप्रेसवे बसें चलती हैं, जहाँ से मिरिसा कुछ ही मिनटों की दूरी पर है।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Weligama Surf Bay (7 km)", "वेलीगामा सर्फ बे (7 किमी)"),
                LocalizedText("Polhena Coral Reef Beach (10 km)", "पोलहेना कोरल रीफ बीच (10 किमी)"),
                LocalizedText("Dondra Head Lighthouse (18 km)", "डोंडरा हेड लाइटहाउस (18 किमी)"),
                LocalizedText("Galle Dutch Fort (34 km)", "गाले डच किला (34 किमी)")
            ),
            latitude = 5.9483,
            longitude = 80.4716,
            rating = 4.8,
            wikiTitle = "Mirissa",
            commonsQuery = "Mirissa beach Coconut Tree Hill Sri Lanka"
        ),

        // 2. Unawatuna Bay Beach
        TouristPlace(
            id = "lk_unawatuna_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Unawatuna Bay Beach", "उनावतुना बे बीच"),
            region = LocalizedText("Galle District, Southern Province", "गाले जिला, दक्षिणी प्रांत"),
            tagline = LocalizedText(
                "Reef-protected turquoise horseshoe bay framed by Rumassala jungle headland",
                "रुमस्साला जंगल की पहाड़ी और प्रवाल भित्ति से सुरक्षित फिरोज़ी अर्धचंद्राकार खाड़ी"
            ),
            overview = LocalizedText(
                "Tucked just south of historic Galle, Unawatuna is a dreamy horseshoe-shaped bay celebrated for its exceptionally calm, clear turquoise waters and golden palm-fringed shoreline. A natural offshore coral reef breaks the force of the Indian Ocean swells, making Unawatuna one of the safest and most inviting swimming bays in all of Sri Lanka.\n\n" +
                    "Rising dramatically along the western edge of the bay is Rumassala Hill, a lush biodiversity-rich coastal forest crowned by the gleaming white Japanese Peace Pagoda. Just beneath the headland lies the hidden crescent of Jungle Beach, where emerald jungle canopy meets crystalline snorkeling waters teeming with tropical reef fish.\n\n" +
                    "Combining easy swimming, coral reef snorkeling, hilltop Buddhist serenity, and charming café-lined lanes, Unawatuna appeals effortlessly to families, solo travelers, and ocean lovers alike.",
                "ऐतिहासिक गाले के ठीक दक्षिण में स्थित उनावतुना एक बेहद खूबसूरत घोड़े की नाल जैसी खाड़ी है, जो अपने शांत, स्वच्छ फिरोज़ी पानी और ताड़ के पेड़ों से घिरे सुनहरे तट के लिए विख्यात है। समुद्र में मौजूद प्राकृतिक प्रवाल भित्ति (कोरल रीफ) हिंद महासागर की तेज़ लहरों को रोकती है, जिससे यह पूरे श्रीलंका में तैराकी के लिए सबसे सुरक्षित तटों में से एक बन जाता है।\n\n" +
                    "खाड़ी के पश्चिमी छोर पर जैव-विविधता से भरपूर हरा-भरा रुमस्साला पर्वत स्थित है, जिसके शिखर पर सफेद रंग का भव्य जापानी शांति पैगोडा सुशोभित है। इसी पहाड़ी की तलहटी में छिपा है 'जंगल बीच', जहाँ घने हरे जंगल और क्रिस्टल जैसे साफ पानी में रंग-बिरंगी समुद्री मछलियों का अद्भुत संगम देखने को मिलता है।\n\n" +
                    "सुरक्षित तैराकी, स्नोर्कलिंग, पहाड़ी शांति और जीवंत तटीय कैफे संस्कृति का अनूठा मेल उनावतुना को परिवारों और समुद्र प्रेमियों का पसंदीदा गंतव्य बनाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Unawatuna holds a legendary place in the ancient Indian epic, the Ramayana. According to tradition, when Lord Hanuman carried a Himalayan mountain of healing herbs to save Lakshmana, a piece fell near the southern coast—forming Rumassala Hill—whose name 'Unawatuna' is popularly derived from the Sinhala phrase 'Onna watuna', meaning 'There it fell.' Even today, botanists note that Rumassala harbors rare medicinal flora distinct from surrounding lowlands.\n\n" +
                    "During the colonial maritime era from the sixteenth to nineteenth centuries, European merchant ships anchored outside Galle Harbour used Unawatuna's sheltered waters for freshwater provisioning. Several historic shipwrecks resting on the seabed nearby have since evolved into vibrant artificial coral reefs.",
                "उनावतुना का संबंध प्राचीन महाकाव्य रामायण की प्रसिद्ध कथा से जुड़ा माना जाता है। लोकमान्यता के अनुसार, जब भगवान हनुमान लक्ष्मण के प्राण बचाने हेतु संजीवनी बूटी वाला द्रोणागिरि पर्वत लेकर जा रहे थे, तब उसका एक हिस्सा दक्षिणी तट पर गिर गया, जिससे रुमस्साला पहाड़ी बनी। सिंहली वाक्यांश 'ओन्ना वतुना' (अर्थात 'वहाँ गिरा') से ही 'उनावतुना' नाम पड़ा। आज भी वनस्पति वैज्ञानिक यहाँ आसपास के क्षेत्रों से भिन्न दुर्लभ औषधीय पौधों की उपस्थिति पाते हैं।\n\n" +
                    "सोलहवीं से उन्नीसवीं सदी के औपनिवेशिक समुद्री युग में गाले बंदरगाह के बाहर लंगर डालने वाले यूरोपीय व्यापारिक जहाज़ मीठे पानी की आपूर्ति के लिए इस सुरक्षित खाड़ी का उपयोग करते थे। पास के समुद्र तल में डूबे कई ऐतिहासिक जहाज़ अब समृद्ध समुद्री प्रवाल आवास बन चुके हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Unawatuna blends tranquil beach life with rich cultural encounters. Along the western rocky point stands the Yatagala and Wella Devalaya temple shrines, where saffron-robed monks and local devotees light coconut-oil lamps against the sound of ocean surf. Up on Rumassala Hill, visitors stroll around the Japanese Peace Pagoda at sunset as golden rays illuminate Galle Fort across the bay.\n\n" +
                    "Down on the main crescent, cozy boutique stays, traditional Sri Lankan rice-and-curry kitchens, diving centers, and yoga shalas welcome travelers year-round. Nearby Dalawella and Mihiripenna beaches offer famous reef lagoons where green sea turtles frequently glide in shallow water.",
                "आज उनावतुना शांत समुद्र तटीय जीवन और समृद्ध सांस्कृतिक अनुभवों का संगम प्रस्तुत करता है। पश्चिमी चट्टानी छोर पर स्थित वेल्ला देवालय मंदिर में श्रद्धालु समुद्र की गर्जना के बीच नारियल तेल के दीप जलाते हैं। रुमस्साला पहाड़ी पर स्थित जापानी शांति पैगोडा से सूर्यास्त के समय खाड़ी के पार ऐतिहासिक गाले किले का भव्य दृश्य दिखाई देता है।\n\n" +
                    "मुख्य समुद्र तट पर बुटीक गेस्टहाउस, पारंपरिक श्रीलंकाई राइस-एंड-करी भोजनालय, डाइविंग केंद्र और योग शालाएँ वर्ष भर यात्रियों की मेजबानी करती हैं। पास के दलावेल्ला और मिहिरिपेन्ना तटों के उथले लगून में अक्सर हरे समुद्री कछुए तैरते हुए देखे जा सकते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hike or take a tuk-tuk up Rumassala Hill to the Japanese Peace Pagoda for sweeping sunset views over Galle Bay.\n" +
                    "• Descend the forested trail to Jungle Beach for serene snorkeling in sheltered turquoise water.\n" +
                    "• Visit nearby Dalawella Lagoon to spot wild green sea turtles swimming peacefully—observe without touching or feeding them.\n" +
                    "• Stroll to Wella Devalaya rock shrine at the western edge of the bay for dramatic wave photography.\n" +
                    "• Combine Unawatuna with an afternoon heritage walk inside UNESCO-listed Galle Dutch Fort just 15 minutes away.",
                "• गाले की खाड़ी पर सूर्यास्त के शानदार नजारे के लिए रुमस्साला पहाड़ी स्थित जापानी शांति पैगोडा अवश्य जाएँ।\n" +
                    "• शांत फिरोज़ी पानी में स्नोर्कलिंग के लिए जंगल के रास्ते 'जंगल बीच' तक की पैदल यात्रा करें।\n" +
                    "• पास के दलावेल्ला लगून में प्राकृतिक रूप से तैरते हरे समुद्री कछुओं को दूरी से देखें—उन्हें छूने या खाना देने से बचें।\n" +
                    "• सुंदर फोटोग्राफी के लिए खाड़ी के पश्चिमी छोर पर स्थित वेल्ला देवालय चट्टानी मंदिर जाएँ।\n" +
                    "• मात्र 15 मिनट की दूरी पर स्थित यूनेस्को धरोहर गाले डच किले की सैर को अपनी यात्रा में अवश्य जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText(
                "November to April (calmest swimming and clearest underwater visibility)",
                "नवंबर से अप्रैल (सबसे शांत तैराकी और स्वच्छ समुद्री दृश्यता)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Coastal train from Colombo Fort to Galle Railway Station (6 km) or Unawatuna Station (1.5 km).",
                    "कोलंबो फोर्ट से तटीय ट्रेन द्वारा गाले रेलवे स्टेशन (6 किमी) या उनावतुना स्टेशन (1.5 किमी) पहुँचें।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (152 km, ~2 hours via Southern Expressway E01).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (152 किमी, दक्षिणी एक्सप्रेसवे से लगभग 2 घंटे)।"
                ),
                bus = LocalizedText(
                    "Expressway buses from Colombo to Galle Central Bus Stand, followed by a 15-minute coastal bus or tuk-tuk.",
                    "कोलंबो से गाले सेंट्रल बस स्टैंड तक एक्सप्रेसवे बस, फिर 15 मिनट की स्थानीय बस या टुक-टुक यात्रा।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Japanese Peace Pagoda, Rumassala (2 km)", "जापानी शांति पैगोडा, रुमस्साला (2 किमी)"),
                LocalizedText("Jungle Beach (2.5 km)", "जंगल बीच (2.5 किमी)"),
                LocalizedText("Galle Dutch Fort (6 km)", "गाले डच किला (6 किमी)"),
                LocalizedText("Koggala Lake & Cinnamon Islands (10 km)", "कोग्गाला झील और दालचीनी द्वीप (10 किमी)")
            ),
            latitude = 6.0099,
            longitude = 80.2496,
            rating = 4.7,
            wikiTitle = "Unawatuna",
            commonsQuery = "Unawatuna beach Sri Lanka Rumassala"
        ),

        // 3. Bentota Golden Beach
        TouristPlace(
            id = "lk_bentota_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Bentota Golden Beach", "बेंटोटा गोल्डन बीच"),
            region = LocalizedText("Galle District, Southwest Coast", "गाले जिला, दक्षिण-पश्चिमी तट"),
            tagline = LocalizedText(
                "Expansive golden sandbar meeting the tranquil Bentota River lagoon and Geoffrey Bawa gardens",
                "शांत बेंटोटा नदी के लगून और जेफ्री बावा के उद्यानों से मिलती विशाल सुनहरी रेतीली तटरेखा"
            ),
            overview = LocalizedText(
                "Bentota is Sri Lanka's classic southwest coastal sanctuary, uniquely shaped by a long golden sand peninsula known as Paradise Island where the broad Bentota River meets the sparkling Indian Ocean. Stretching for kilometers with wide, uncrowded sands bordered by swaying palms, Bentota offers a refined sense of space and coastal elegance rarely matched elsewhere on the island.\n\n" +
                    "On one side, rolling ocean surf invites long sunset walks and tranquil sea bathing; on the other, the mirror-calm mangrove estuary of the Bentota River serves as Sri Lanka's premier arena for boat safaris, kayaking, jet-skiing, and birdwatching among tangled mangrove arches.\n\n" +
                    "Bentota is also celebrated as the artistic heartland of Sri Lankan tropical modernism, home to world-famous architectural estates designed by master architect Geoffrey Bawa and lush riverside spice-and-ayurveda retreats.",
                "बेंटोटा श्रीलंका के दक्षिण-पश्चिमी तट का एक भव्य समुद्र तटीय स्थल है, जिसकी अनूठी भौगोलिक संरचना में 'पैराडाइज़ आइलैंड' नामक एक लंबी सुनहरी रेतीली पट्टी शांत बेंटोटा नदी को विशाल हिंद महासागर से अलग करती है। कई किलोमीटर तक फैले चौड़े, शांत और नारियल के पेड़ों से घिरे इस तट की सुंदरता अत्यंत मनमोहक है।\n\n" +
                    "जहाँ एक ओर समुद्र की लयबद्ध लहरें सूर्यास्त की सैर और स्नान के लिए आमंत्रित करती हैं, वहीं दूसरी ओर बेंटोटा नदी का शांत मैंग्रोव मुहाना नौका सफारी, कयाकिंग, वाटर स्पोर्ट्स और पक्षी अवलोकन के लिए पूरे श्रीलंका में सर्वश्रेष्ठ माना जाता है।\n\n" +
                    "इसके अतिरिक्त बेंटोटा को श्रीलंकाई उष्णकटिबंधीय आधुनिक वास्तुकला का कलात्मक केंद्र भी कहा जाता है, जहाँ प्रसिद्ध वास्तुकार जेफ्री बावा द्वारा निर्मित विश्वविख्यात उद्यान और पारंपरिक आयुर्वेद केंद्र स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "In medieval Sinhalese chronicles and sandesha poetry, the town was known as Bhimatittha and stood as a vital river-ferry crossing on the royal coastal highway connecting Colombo to the southern provinces. Its name is also linked in folklore to a legendary guardian spirit named Bem who watched over the river mouth.\n\n" +
                    "During the seventeenth century, Portuguese and later Dutch administrators fortified the river crossing and built a colonial rest house overlooking the estuary. In the late 1960s, Sri Lanka selected Bentota to establish its first master-planned National Holiday Resort, collaborating with visionary architect Geoffrey Bawa, whose serene courtyard designs blended traditional Kandyan roofs with coastal gardens and set the aesthetic benchmark for tropical architecture across Asia.",
                "मध्यकालीन सिंहली ग्रंथों और संदेश काव्यों में इस नगर को 'भीमतीर्थ' कहा गया है, जो कोलंबो को दक्षिणी प्रांतों से जोड़ने वाले शाही तटीय मार्ग का प्रमुख नदी-पार केंद्र था। लोककथाओं में इसका नाम नदी के मुहाने के रक्षक 'बेम' से भी जोड़ा जाता है।\n\n" +
                    "सत्रहवीं शताब्दी में पुर्तगाली और बाद में डच शासकों ने नदी के मुहाने पर किलेबंदी और विश्रामगृह बनवाए। 1960 के दशक के अंत में श्रीलंका सरकार ने बेंटोटा को देश के पहले सुनियोजित राष्ट्रीय पर्यटन क्षेत्र के रूप में विकसित किया, जिसमें महान वास्तुकार जेफ्री बावा ने पारंपरिक कैंडियन शैली और तटीय उद्यानों के मेल से एशिया की आधुनिक ट्रॉपिकल वास्तुकला को नई पहचान दी।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Bentota offers a harmonious balance of coastal leisure, wildlife conservation, and architectural heritage. Along the nearby Kosgoda coastline, community-run marine turtle hatcheries work to protect endangered olive ridley, hawksbill, and green sea turtle nests along the sandy dunes. On the Bentota River, quiet wooden boats glide past water monitors, purple herons, and kingfishers resting on mangrove roots.\n\n" +
                    "Inland, travelers discover Lunuganga Estate—Geoffrey Bawa's lifelong country garden overlooking Dedduwa Lake—and Brief Garden, created by his brother Bevis Bawa. Traditional southern mask-carving workshops and authentic Ayurvedic wellness centers further enrich the cultural tapestry of the region.",
                "आज बेंटोटा तटीय विश्राम, वन्यजीव संरक्षण और स्थापत्य विरासत का अद्भुत संतुलन प्रस्तुत करता है। पास के कोसगोडा तट पर संचालित समुद्री कछुआ संरक्षण केंद्र संकटग्रस्त समुद्री कछुओं के अंडों और नन्हे कछुओं की सुरक्षा में जुटे हैं। बेंटोटा नदी में शांत नौकाएँ मैंग्रोव की जड़ों के बीच वाटर मॉनिटर, बगुलों और किंगफिशर पक्षियों के नजदीक से गुजरती हैं।\n\n" +
                    "भीतरी क्षेत्र में पर्यटक देद्दुवा झील के किनारे बने जेफ्री बावा के प्रसिद्ध 'लुनुगंगा एस्टेट' और उनके भाई बेविस बावा के 'ब्रीफ गार्डन' की सैर करते हैं। पारंपरिक लकड़ी के मुखौटे बनाने की कार्यशालाएँ और प्रामाणिक आयुर्वेद चिकित्सा केंद्र इस क्षेत्र की सांस्कृतिक समृद्धि को और बढ़ाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take an early-morning mangrove boat safari along the Bentota River when birdlife and water monitors are most active.\n" +
                    "• Walk along the vast northern stretch of Bentota Beach toward the river mouth for peaceful, uncrowded sunset photography.\n" +
                    "• Visit Lunuganga Estate and Brief Garden to experience world-renowned Sri Lankan landscape architecture.\n" +
                    "• Stop at a reputable sea turtle conservation project in nearby Kosgoda to learn about Indian Ocean turtle nesting ecology.\n" +
                    "• Try fresh king coconut (thambili) from roadside stalls and enjoy calm riverfront kayaking or paddleboarding.",
                "• पक्षियों और मैंग्रोव वन्यजीवों को देखने के लिए सुबह के समय बेंटोटा नदी की नौका सफारी अवश्य करें।\n" +
                    "• शांत और भीड़-रहित सूर्यास्त फोटोग्राफी के लिए बेंटोटा बीच के उत्तरी विस्तार से नदी के मुहाने तक पैदल सैर करें।\n" +
                    "• विश्व प्रसिद्ध श्रीलंकाई उद्यान वास्तुकला देखने के लिए लुनुगंगा एस्टेट और ब्रीफ गार्डन जाएँ।\n" +
                    "• समुद्री कछुओं के संरक्षण को समझने के लिए पास के कोसगोडा में स्थित कछुआ संरक्षण केंद्र का भ्रमण करें।\n" +
                    "• स्थानीय 'थंबिली' (नारंगी नारियल पानी) का स्वाद लें और शांत नदी में कयाकिंग या पैडलबोर्डिंग का आनंद उठाएँ।"
            ),
            bestTimeToVisit = LocalizedText(
                "November to April (dry sunny skies and calm Indian Ocean waters)",
                "नवंबर से अप्रैल (शुष्क धूप और शांत हिंद महासागर की लहरें)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Direct scenic coastal trains from Colombo Fort to Bentota or Aluthgama Station (~1.5 to 2 hours).",
                    "कोलंबो फोर्ट से बेंटोटा या अलुथगामा स्टेशन तक सीधी तटीय ट्रेनें (लगभग 1.5 से 2 घंटे)।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (108 km, ~1.5 hours via Southern Expressway E01).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (108 किमी, दक्षिणी एक्सप्रेसवे से लगभग 1.5 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent air-conditioned and highway buses along Galle Road (A2) or Southern Expressway via Welipenna exit.",
                    "गाले रोड (A2) या दक्षिणी एक्सप्रेसवे (वेलिपेन्ना निकास) से नियमित वातानुकूलित और सरकारी बसें उपलब्ध हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Lunuganga Estate (7 km)", "लुनुगंगा एस्टेट (7 किमी)"),
                LocalizedText("Brief Garden (11 km)", "ब्रीफ गार्डन (11 किमी)"),
                LocalizedText("Kosgoda Sea Turtle Sanctuary (12 km)", "कोसगोडा कछुआ अभयारण्य (12 किमी)"),
                LocalizedText("Galapata Vihara Ancient Temple (4 km)", "गलापाता विहार प्राचीन मंदिर (4 किमी)")
            ),
            latitude = 6.4211,
            longitude = 79.9958,
            rating = 4.7,
            wikiTitle = "Bentota",
            commonsQuery = "Bentota beach river Sri Lanka"
        ),

        // 4. Arugam Bay Surf Beach
        TouristPlace(
            id = "lk_arugam_bay",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Arugam Bay Surf Beach", "अरुगम बे सर्फ बीच"),
            region = LocalizedText("Ampara District, Eastern Province", "अम्पारा जिला, पूर्वी प्रांत"),
            tagline = LocalizedText(
                "World-renowned east coast right-hand point break surrounded by wild lagoons and elephants",
                "जंगली लगून और हाथियों से घिरा विश्व-प्रसिद्ध पूर्वी तटीय सर्फिंग समुद्र तट"
            ),
            overview = LocalizedText(
                "Curving gracefully along Sri Lanka's sun-drenched southeast coast, Arugam Bay—locally known as Ullae—is globally acclaimed as one of the top surfing destinations in Asia. Unlike the southwestern beaches that peak during winter, Arugam Bay shines brightly during the dry east-coast summer months, drawing wave riders, nature explorers, and bohemian travelers from every corner of the globe.\n\n" +
                    "The bay's signature Main Point delivers long, peeling right-hand waves that can carry surfers for hundreds of meters across warm turquoise water. Stretching north and south from the main crescent are legendary secondary surf breaks such as Whiskey Point, Peanut Farm, and Okanda, each backed by windswept sand dunes and untouched coastal wilderness.\n\n" +
                    "What makes Arugam Bay truly extraordinary is its wild backcountry: just minutes inland from the beach lie tranquil mangrove lagoons, ancient forest monasteries, and Kumana National Park, where wild Asian elephants, crocodiles, and flocks of painted storks roam freely.",
                "श्रीलंका के धूप से सराबोर दक्षिण-पूर्वी तट पर अर्धचंद्राकार रूप में फैला अरुगम बे—जिसे स्थानीय रूप से 'उल्लै' कहा जाता है—एशिया के सर्वश्रेष्ठ सर्फिंग गंतव्यों में गिना जाता है। दक्षिण-पश्चिमी तटों के विपरीत, अरुगम बे ग्रीष्मकालीन शुष्क मौसम में अपने पूरे निखार पर होता है और विश्व भर से सर्फर, प्रकृति प्रेमी और घुमक्कड़ यात्रियों को आकर्षित करता है।\n\n" +
                    "यहाँ का प्रसिद्ध 'मेन पॉइंट' लंबी और सुचारु लहरें पैदा करता है जो सर्फर को गर्म फिरोज़ी पानी में सैकड़ों मीटर तक ले जाती हैं। मुख्य खाड़ी के उत्तर और दक्षिण में व्हिस्की पॉइंट, पीनट फ़ार्म और ओकांडा जैसे शांत और प्राकृतिक समुद्र तट फैले हुए हैं।\n\n" +
                    "अरुगम बे को वास्तव में अनूठा बनाता है इसका वन्य परिवेश: समुद्र तट से मात्र कुछ ही मिनटों की दूरी पर शांत मैंग्रोव लगून, प्राचीन वन मठ और कुमाना राष्ट्रीय उद्यान स्थित हैं, जहाँ जंगली एशियाई हाथी, मगरमच्छ और प्रवासी पक्षी स्वच्छंद विचरण करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically, Arugam Bay belonged to the ancient eastern principality of Digamadulla, a fertile agrarian and coastal trading realm whose heritage is preserved in nearby ancient Buddhist cave shrines like Muhudu Maha Viharaya in Pottuvil and Kudumbigala Monastery. For generations, the coastal community thrived on artisanal fishing and rice cultivation around Pottuvil Lagoon.\n\n" +
                    "International surfers first discovered Arugam Bay's remarkably consistent Indian Ocean groundswells in the 1960s and 1970s, spreading word of its untouched point breaks across global surfing magazines. Today the bay hosts international World Surf League qualifying events while maintaining its warm, barefoot village soul.",
                "ऐतिहासिक रूप से अरुगम बे प्राचीन पूर्वी क्षेत्र 'दिगमदुल्ला' का हिस्सा था, जिसकी समृद्ध धरोहर पास के पोत्तुविल स्थित 'मुहुदु महा विहार' और कुडुम्बिगला वन मठ के अवशेषों में आज भी सुरक्षित है। पीढ़ियों से यहाँ का स्थानीय समुदाय पोत्तुविल लगून के आसपास पारंपरिक मछली पकड़ने और धान की खेती से जुड़ा रहा है।\n\n" +
                    "1960 और 1970 के दशक में अंतरराष्ट्रीय सर्फरों ने पहली बार अरुगम बे की निरंतर और उत्कृष्ट समुद्री लहरों की खोज की, जिसके बाद यह विश्व की प्रमुख सर्फिंग पत्रिकाओं में छा गया। आज यह खाड़ी अंतरराष्ट्रीय सर्फिंग प्रतियोगिताओं की मेजबानी करते हुए भी अपनी सादगीपूर्ण तटीय ग्राम-संस्कृति को जीवित रखे हुए है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "During the lively season, Arugam Bay's single palm-shaded main street hums with surfboards strapped to tuk-tuks, open-air roti shops, specialty cafés, and friendly multicultural camaraderie among Tamil, Muslim, Sinhalese, and visiting international communities. Sunrise sessions at Main Point and Elephant Rock fill the horizon with silhouettes of surfers gliding over glassy morning waves.\n\n" +
                    "Beyond surfing, visitors embark on serene dawn canoe trips across Pottuvil Lagoon to watch elephants drinking along the grassy banks, climb the weathered boulder of Elephant Rock for panoramic coastal vistas, and savor authentic eastern Sri Lankan crab curries and crisp kottu roti under star-filled skies.",
                "पर्यटन सीजन के दौरान अरुगम बे की ताड़ के पेड़ों से ढकी मुख्य सड़क टुक-टुक पर बंधे सर्फबोर्ड, ताज़ा रोटी व कैफे की खुशबू और तमिल, मुस्लिम, सिंहली व विदेशी यात्रियों के सौहार्द से जीवंत हो उठती है। सूर्योदय के समय मेन पॉइंट और एलीफेंट रॉक की शांत लहरों पर सर्फिंग का दृश्य अत्यंत मनमोहक होता है।\n\n" +
                    "सर्फिंग के अलावा यात्री सुबह पोत्तुविल लगून में शांत नौका विहार कर किनारे पर पानी पीते जंगली हाथियों को देखते हैं, तटीय नजारे के लिए एलीफेंट रॉक की चट्टान पर चढ़ते हैं और तारों भरे आकाश के नीचे पूर्वी श्रीलंका के स्वादिष्ट व्यंजनों का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Catch sunrise at Elephant Rock (3 km south)—climb the granite outcrop for breathtaking views of waves and jungle lagoons.\n" +
                    "• Take a peaceful early-morning canoe safari on Pottuvil Lagoon to spot wild elephants, peacocks, and sea eagles.\n" +
                    "• Visit the ancient sand-dune stupa ruins of Muhudu Maha Viharaya in Pottuvil for quiet coastal archaeology.\n" +
                    "• Beginners should practice in the gentler sandy bay near Baby Point or Peanut Farm before tackling Main Point's reef break.\n" +
                    "• Respect wildlife corridors when driving near Lahugala and Kumana roads around dusk.",
                "• शानदार सूर्योदय और समुद्र-जंगल के संयुक्त दृश्य के लिए एलीफेंट रॉक (3 किमी दक्षिण) की चट्टान पर अवश्य जाएँ।\n" +
                    "• जंगली हाथियों, मोरों और समुद्री बाज को देखने के लिए सुबह पोत्तुविल लगून में शांत नौका सफारी करें।\n" +
                    "• रेत के टीलों के बीच बसे प्राचीन बौद्ध स्तूप 'मुहुदु महा विहार' (पोत्तुविल) के ऐतिहासिक अवशेष देखें।\n" +
                    "• शुरुआती सर्फर मेन पॉइंट की रीफ लहरों से पहले बेबी पॉइंट या पीनट फ़ार्म के कोमल रेतीले तट पर अभ्यास करें।\n" +
                    "• शाम के समय लाहुगाला और कुमाना मार्ग पर यात्रा करते समय वन्यजीव गलियारों का विशेष ध्यान रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "May to September (sunny east-coast dry season and premier surf swells)",
                "मई से सितंबर (पूर्वी तट का शुष्क धूप वाला मौसम और सर्वश्रेष्ठ सर्फिंग लहरें)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Nearest railheads are Ella or Badulla in the highlands (~130 km), followed by a scenic mountain-to-coast drive via Monaragala.",
                    "निकटतम रेलवे स्टेशन पर्वतीय क्षेत्र में एला या बदुल्ला (लगभग 130 किमी) हैं, जहाँ से मोनारागाला होकर सुंदर सड़क मार्ग जाता है।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (~320 km via Ratnapura–Wellawaya) or Mattala Airport (~115 km).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (लगभग 320 किमी) या मट्टाला हवाई अड्डा (लगभग 115 किमी)।"
                ),
                bus = LocalizedText(
                    "Direct long-distance buses connect Colombo and Kandy to Pottuvil (4 km from Arugam Bay), plus frequent connections from Ella and Monaragala.",
                    "कोलंबो और कैंडी से पोत्तुविल (अरुगम बे से 4 किमी) के लिए सीधी बसें उपलब्ध हैं; एला और मोनारागाला से भी नियमित बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Elephant Rock Viewpoint (4 km)", "एलीफेंट रॉक व्यूपॉइंट (4 किमी)"),
                LocalizedText("Pottuvil Mangrove Lagoon (5 km)", "पोत्तुविल मैंग्रोव लगून (5 किमी)"),
                LocalizedText("Muhudu Maha Viharaya (5 km)", "मुहुदु महा विहार (5 किमी)"),
                LocalizedText("Kumana National Park (32 km)", "कुमाना राष्ट्रीय उद्यान (32 किमी)")
            ),
            latitude = 6.8407,
            longitude = 81.8364,
            rating = 4.8,
            wikiTitle = "Arugam_Bay",
            commonsQuery = "Arugam Bay beach Sri Lanka"
        ),

        // 5. Nilaveli & Pigeon Island Beach
        TouristPlace(
            id = "lk_nilaveli_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Nilaveli & Pigeon Island Beach", "निलावेली और पिजन आइलैंड बीच"),
            region = LocalizedText("Trincomalee District, Eastern Province", "त्रिंकोमाली जिला, पूर्वी प्रांत"),
            tagline = LocalizedText(
                "Powdery white northeast coastline facing Sri Lanka's celebrated marine coral island park",
                "श्रीलंका के प्रसिद्ध समुद्री प्रवाल द्वीप उद्यान के सामने फैला चमकीला सफेद उत्तर-पूर्वी समुद्र तट"
            ),
            overview = LocalizedText(
                "Stretching north of Trincomalee's deep natural harbour, Nilaveli Beach is a serene ribbon of pale, powdery sand bordered by casuarina trees, gentle aquamarine shallows, and warm Bay of Bengal breezes. Celebrated for its tranquil, unhurried atmosphere, Nilaveli offers calm glass-like seas throughout the mid-year months when much of Sri Lanka's southwest experiences monsoon rains.\n\n" +
                    "Just one kilometer offshore sits Pigeon Island Marine National Park—two rocky coral-ringed islets named after the wild rock pigeons that colonize their crevices. Its shallow crystalline reefs shelter over a hundred coral species, hundreds of dazzling reef fish, graceful hawksbill turtles, and harmless blacktip reef sharks patrolling the sunlit coral gardens.\n\n" +
                    "Paired with Trincomalee's dramatic clifftop Koneswaram Temple and natural Kanniya hot springs nearby, Nilaveli delivers an idyllic blend of marine wonder and historic northeastern culture.",
                "त्रिंकोमाली के गहरे प्राकृतिक बंदरगाह के उत्तर में फैला निलावेली बीच मुलायम सफेद रेत, कैसुरीना के पेड़ों और शांत नीले-हरे पानी की एक अद्भुत पट्टी है। अपनी बेहद शांत और सुकूनभरी आबोहवा के लिए मशहूर निलावेली में मध्य-वर्ष के महीनों के दौरान समुद्र शीशे जैसा शांत रहता है, जब श्रीलंका के दक्षिण-पश्चिम में मानसून सक्रिय होता है।\n\n" +
                    "तट से मात्र एक किलोमीटर दूर समुद्र में 'पिजन आइलैंड मरीन नेशनल पार्क' स्थित है—दो प्रवाल-युक्त द्वीप, जिनका नाम यहाँ की चट्टानों में बसने वाले जंगली कबूतरों के कारण पड़ा है। इसके स्वच्छ उथले जल में सौ से अधिक प्रकार के प्रवाल (कोरल), रंगीन समुद्री मछलियाँ, समुद्री कछुए और शांत ब्लैकटिप रीफ शार्क विचरण करती दिखाई देती हैं।\n\n" +
                    "पास स्थित चट्टानी कोनेश्वरम मंदिर और कन्निया के प्राकृतिक गर्म जल स्रोतों के साथ निलावेली समुद्री सौंदर्य और उत्तर-पूर्वी श्रीलंकाई संस्कृति का बेहतरीन संगम प्रस्तुत करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "The Trincomalee–Nilaveli coast has been one of the Indian Ocean's most strategic maritime crossroads for over two millennia, mentioned in ancient Tamil Sangam literature and classical maritime chronicles as Gokarna. Its Tamil name 'Nilaveli' translates evocatively to 'Open Land of the Moon' or 'Blue Horizon', reflecting how moonlight shimmers across its pale sandy expanse and salt pans.\n\n" +
                    "Pigeon Island was used during World War II by British naval forces stationed at Trincomalee Harbour for target observation before being recognized for its extraordinary marine biodiversity. Declared a sanctuary in 1963 and elevated to a Marine National Park in 2003, it remains one of only two marine national parks in Sri Lanka.",
                "त्रिंकोमाली-निलावेली तट दो हजार वर्षों से भी अधिक समय से हिंद महासागर का एक प्रमुख समुद्री व्यापार केंद्र रहा है, जिसका उल्लेख प्राचीन तमिल संगम साहित्य और ऐतिहासिक ग्रंथों में 'गोकर्ण' के रूप में मिलता है। तमिल शब्द 'निलावेली' का काव्यात्मक अर्थ 'चाँदनी की खुली भूमि' है, जो यहाँ की उजली रेत पर पड़ती चाँदनी के सौंदर्य को दर्शाता है।\n\n" +
                    "द्वितीय विश्व युद्ध के दौरान त्रिंकोमाली बंदरगाह में तैनात ब्रिटिश नौसेना ने पिजन आइलैंड का उपयोग किया था, लेकिन बाद में इसकी दुर्लभ समुद्री जैव-विविधता को पहचाना गया। 1963 में इसे अभयारण्य और 2003 में मरीन नेशनल पार्क घोषित किया गया; यह श्रीलंका के मात्र दो समुद्री राष्ट्रीय उद्यानों में से एक है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Nilaveli is cherished as a peaceful alternative to busier southern beaches. Traditional fishermen still haul cast nets along the shore at sunrise, spotted deer wander freely near Fort Frederick in neighboring Trincomalee, and small family-run eateries serve aromatic Jaffna-style seafood curries, crisp hoppers, and fresh lime juice.\n\n" +
                    "Boats depart regularly from Nilaveli's shoreline for half-day snorkeling excursions to Pigeon Island, while dolphin and whale watching trips head further out into the deep Trincomalee submarine canyon during the calm spring and summer seasons.",
                "आज निलावेली को दक्षिणी तटों की भीड़ से दूर एक शांत और निर्मल विकल्प के रूप में सराहा जाता है। सूर्योदय के समय पारंपरिक मछुआरे तट पर जाल फेंकते दिखते हैं, पास के त्रिंकोमाली स्थित फोर्ट फ्रेडरिक के आसपास चीतल हिरण स्वच्छंद घूमते हैं, और स्थानीय भोजनालय स्वादिष्ट जाफना शैली के समुद्री व्यंजन व ताज़े हॉपर्स परोसते हैं।\n\n" +
                    "निलावेली तट से पिजन आइलैंड में स्नोर्कलिंग के लिए नियमित नावें चलती हैं, जबकि शांत वसंत और गर्मियों में गहरे समुद्री कैन्यन में डॉल्फ़िन और व्हेल दर्शन के भ्रमण भी आयोजित होते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take a morning boat out to Pigeon Island Marine National Park for the clearest reef visibility and gentle waters.\n" +
                    "• Float calmly over coral reefs without standing on or touching living coral heads, and use mineral reef-safe sunscreen.\n" +
                    "• Combine your beach stay with a sunset visit to Thirukoneswaram Kovil perched high above Swami Rock in Trincomalee.\n" +
                    "• Explore the seven square stone wells of Kanniya Hot Springs just inland for a unique cultural stop.\n" +
                    "• Enjoy tranquil sunrise walks along the kilometer-long soft white sand beach before the tropical heat peaks.",
                "• सबसे साफ पानी और स्पष्ट प्रवाल दर्शन के लिए सुबह के समय पिजन आइलैंड की नाव यात्रा करें।\n" +
                    "• स्नोर्कलिंग के दौरान जीवित कोरल पर पैर न रखें और पर्यावरण-सुरक्षित सनस्क्रीन का उपयोग करें।\n" +
                    "• त्रिंकोमाली में स्वामी रॉक की ऊँची चट्टान पर स्थित प्राचीन तिरुकोनेश्वरम मंदिर का सूर्यास्त दर्शन अवश्य करें।\n" +
                    "• पास के कन्निया गर्म पानी के सात प्राचीन कुंडों की सैर को अपनी यात्रा में शामिल करें।\n" +
                    "• दोपहर की तेज़ धूप से पहले लंबी सफेद रेतीली तटरेखा पर प्रातःकालीन पैदल सैर का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText(
                "April to October (calm crystal seas and sunny northeast skies)",
                "अप्रैल से अक्टूबर (शांत स्वच्छ समुद्र और उत्तर-पूर्वी तट का सुहावना मौसम)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Direct intercity and overnight trains operate from Colombo Fort to Trincomalee Railway Station (16 km from Nilaveli).",
                    "कोलंबो फोर्ट से त्रिंकोमाली रेलवे स्टेशन (निलावेली से 16 किमी) तक सीधी इंटरसिटी और रात्रिकालीन ट्रेनें चलती हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (255 km via Habarana) or domestic flights to China Bay Airport, Trincomalee.",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (हबराना होकर 255 किमी) या त्रिंकोमाली के चाइना बे हवाई अड्डे के लिए घरेलू उड़ान।"
                ),
                bus = LocalizedText(
                    "Regular express buses run from Colombo, Kandy, and Dambulla to Trincomalee, with local buses continuing north to Nilaveli.",
                    "कोलंबो, कैंडी और दांबुला से त्रिंकोमाली तक नियमित एक्सप्रेस बसें और वहाँ से निलावेली तक स्थानीय बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pigeon Island Marine Park (1 km offshore)", "पिजन आइलैंड मरीन पार्क (तट से 1 किमी)"),
                LocalizedText("Koneswaram Temple & Fort Frederick (16 km)", "कोनेश्वरम मंदिर और फोर्ट फ्रेडरिक (16 किमी)"),
                LocalizedText("Uppuveli Beach (11 km)", "उप्पुवेली बीच (11 किमी)"),
                LocalizedText("Kanniya Hot Springs (14 km)", "कन्निया गर्म जल स्रोत (14 किमी)")
            ),
            latitude = 8.7024,
            longitude = 81.1956,
            rating = 4.7,
            wikiTitle = "Nilaveli",
            commonsQuery = "Nilaveli beach Pigeon Island Sri Lanka"
        ),

        // 6. Hikkaduwa Coral Beach
        TouristPlace(
            id = "lk_hikkaduwa_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Hikkaduwa Coral Beach", "हिक्कादुवा कोरल बीच"),
            region = LocalizedText("Galle District, Southern Province", "गाले जिला, दक्षिणी प्रांत"),
            tagline = LocalizedText(
                "Lively coral-reef marine park where giant sea turtles swim right beside golden surf sands",
                "जीवंत प्रवाल भित्ति समुद्री उद्यान जहाँ सुनहरे सर्फ तट के पास विशाल समुद्री कछुए तैरते हैं"
            ),
            overview = LocalizedText(
                "Hikkaduwa is Sri Lanka's original surf-and-reef coastal playground, stretching along a golden expanse of Indian Ocean shore famed for its vibrant coral sanctuary, reliable surf waves, and unforgettable encounters with wild green sea turtles. Just steps from the soft sand, shallow reef pools brim with staghorn and brain corals alongside schools of butterflyfish, parrotfish, and sergeant majors.\n\n" +
                    "Split naturally into two distinct zones, the northern stretch shelters the protected Hikkaduwa National Park coral garden and Turtle Beach, where gentle sea turtles glide through knee-deep turquoise water. Further south, Narigama Beach expands into a sweeping four-kilometer golden shoreline favored by surfers and sunset dreamers.\n\n" +
                    "Inland, tranquil Hikkaduwa Lake offers peaceful mangrove boat excursions and traditional cinnamon estates, creating a dynamic coastal town with something to delight every traveler.",
                "हिक्कादुवा श्रीलंका का सबसे पहला प्रसिद्ध सर्फिंग और प्रवाल तटीय केंद्र है, जो अपने जीवंत कोरल अभयारण्य, बेहतरीन सर्फिंग लहरों और जंगली हरे समुद्री कछुओं के नजदीकी दर्शन के लिए जाना जाता है। सुनहरी रेत से कुछ ही कदम की दूरी पर उथले समुद्री जल में रंग-बिरंगे प्रवाल और सैकड़ों उष्णकटिबंधीय मछलियाँ तैरती दिखाई देती हैं।\n\n" +
                    "यह तट स्वाभाविक रूप से दो क्षेत्रों में बँटा है: उत्तरी हिस्से में संरक्षित हिक्कादुवा मरीन नेशनल पार्क और 'टर्टल बीच' स्थित है, जहाँ शांत समुद्री कछुए घुटने तक गहरे फिरोज़ी पानी में विचरण करते हैं; जबकि दक्षिणी भाग में 'नारीगामा बीच' चार किलोमीटर लंबे सुनहरे तट के रूप में सर्फिंग और सूर्यास्त प्रेमियों को लुभाता है।\n\n" +
                    "भीतरी इलाके में शांत हिक्कादुवा झील में मैंग्रोव नौका विहार और पारंपरिक दालचीनी के बागान यात्रियों को तटीय विविधता का पूरा अनुभव देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically a bustling southwest fishing village and pearl-and-shell trade harbor, Hikkaduwa became Sri Lanka's pioneering beach-tourism destination in the 1970s when travelers discovered its extraordinary fringing coral reef accessible straight from the beach. Recognizing the ecological value of the reef, Sri Lanka declared it a marine sanctuary in 1979 and upgraded it to Hikkaduwa National Park in 2002.\n\n" +
                    "Just south at Telwatta stands the poignant Community Tsunami Museum and Tsunami Honganji Vihara Buddha statue, honoring the resilience of the coastal community following the December 2004 tsunami that reshaped the town and inspired stronger coastal conservation.",
                "ऐतिहासिक रूप से एक समृद्ध मछुआरा गाँव रहा हिक्कादुवा 1970 के दशक में श्रीलंका का पहला प्रमुख बीच-पर्यटन केंद्र बना, जब यात्रियों ने तट से सीधे सुलभ इसकी अद्भुत प्रवाल भित्ति की खोज की। इसके पारिस्थितिक महत्व को देखते हुए 1979 में इसे समुद्री अभयारण्य और 2002 में हिक्कादुवा राष्ट्रीय उद्यान घोषित किया गया।\n\n" +
                    "पास के तेलवत्ता में स्थित सामुदायिक सुनामी संग्रहालय और सुनामी होंगंजी विहार की विशाल बुद्ध प्रतिमा दिसंबर 2004 की सुनामी के बाद इस तटीय समाज के अदम्य साहस और पुनरुत्थान की स्मृति संजोए हुए है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Hikkaduwa pulses with energetic seaside culture. Surf schools line Narigama Beach teaching beginners to catch rolling turquoise swells, glass-bottom boats glide above the marine park's coral beds, and travelers gather along Turtle Beach in the morning to watch majestic green sea turtles graze naturally on coastal seagrass.\n\n" +
                    "Alongside its beachside cafés, batik workshops, and lively coastal night markets, Hikkaduwa preserves serene spiritual heritage at nearby Seenigama Muhudu Viharaya—a picturesque Buddhist shrine perched on a tiny offshore islet linked to ancient maritime traditions.",
                "आज हिक्कादुवा ऊर्जावान समुद्र तटीय संस्कृति से जीवंत है। नारीगामा बीच पर सर्फिंग स्कूल नए यात्रियों को लहरों पर सवारी सिखाते हैं, काँच के तले वाली नावें प्रवाल उद्यान के ऊपर से गुजरती हैं, और सुबह के समय यात्री टर्टल बीच पर समुद्री घास चरते विशाल कछुओं को निहारते हैं।\n\n" +
                    "तटीय कैफे, बाटिक कला कार्यशालाओं और जीवंत बाज़ारों के साथ ही पास के सीनिगामा मुहुदु विहार—एक छोटे समुद्री द्वीप पर बना रमणीय बौद्ध मंदिर—इस क्षेत्र की आध्यात्मिक और सांस्कृतिक धरोहर को जीवंत बनाए रखता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Turtle Beach in the morning for calm water and clear views of sea turtles—admire them respectfully without touching or crowding them.\n" +
                    "• Walk south to Narigama Beach for wide golden sands, surf lessons, and vibrant beachfront sunsets.\n" +
                    "• Take a peaceful paddle or boat trip on Hikkaduwa Lake to explore lush mangroves and island temples.\n" +
                    "• Visit the nearby Seenigama Vihara island temple and the poignant Tsunami Photo Museum in Telwatta.\n" +
                    "• Bring water shoes when snorkeling over rocky reef edges and use eco-friendly sun protection.",
                "• शांत पानी में समुद्री कछुओं को साफ देखने के लिए सुबह टर्टल बीच जाएँ—उन्हें सम्मानपूर्वक दूरी से देखें और स्पर्श न करें।\n" +
                    "• चौड़े सुनहरे तट, सर्फिंग और यादगार सूर्यास्त के लिए दक्षिण दिशा में नारीगामा बीच की सैर करें।\n" +
                    "• मैंग्रोव वन और द्वीपीय मंदिरों को देखने के लिए हिक्कादुवा झील में शांत नौका विहार करें।\n" +
                    "• पास के सीनिगामा विहार द्वीप मंदिर और तेलवत्ता स्थित सुनामी फोटो संग्रहालय का भ्रमण करें।\n" +
                    "• चट्टानी किनारों पर स्नोर्कलिंग करते समय वाटर शूज़ और पर्यावरण-अनुकूल सनस्क्रीन का प्रयोग करें।"
            ),
            bestTimeToVisit = LocalizedText(
                "November to April (clear reef visibility, gentle waves, bright sunshine)",
                "नवंबर से अप्रैल (स्पष्ट प्रवाल दृश्यता, सुहावनी लहरें और खिली धूप)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Direct scenic coastal railway trains from Colombo Fort arrive at Hikkaduwa Station (~2 hours).",
                    "कोलंबो फोर्ट से सीधी तटीय ट्रेनें लगभग 2 घंटे में हिक्कादुवा रेलवे स्टेशन पहुँचाती हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (130 km, ~1.75 hours via Southern Expressway Baddegama exit).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (130 किमी, दक्षिणी एक्सप्रेसवे बद्देगामा निकास से लगभग 1 घंटे 45 मिनट)।"
                ),
                bus = LocalizedText(
                    "Continuous coastal buses run along the Colombo–Galle A2 highway directly through Hikkaduwa town.",
                    "कोलंबो-गाले A2 राजमार्ग पर हिक्कादुवा शहर से होकर निरंतर बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Hikkaduwa Lake & Mangroves (3 km)", "हिक्कादुवा झील और मैंग्रोव (3 किमी)"),
                LocalizedText("Seenigama Muhudu Viharaya (4 km)", "सीनिगामा मुहुदु विहार (4 किमी)"),
                LocalizedText("Community Tsunami Museum, Telwatta (6 km)", "सामुदायिक सुनामी संग्रहालय, तेलवत्ता (6 किमी)"),
                LocalizedText("Galle Dutch Fort (19 km)", "गाले डच किला (19 किमी)")
            ),
            latitude = 6.1395,
            longitude = 80.1063,
            rating = 4.6,
            wikiTitle = "Hikkaduwa",
            commonsQuery = "Hikkaduwa beach coral reef Sri Lanka"
        ),

        // 7. Sigiriya Rock Fortress
        TouristPlace(
            id = "lk_sigiriya",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Sigiriya Rock Fortress", "सिगिरिया रॉक किला"),
            region = LocalizedText("Matale District, Cultural Triangle", "माताले जिला, सांस्कृतिक त्रिकोण"),
            tagline = LocalizedText(
                "Fifth-century UNESCO sky citadel crowning a sheer 200-meter volcanic monolith",
                "200 मीटर ऊँची खड़ी चट्टान के शिखर पर बना पाँचवीं सदी का यूनेस्को विश्व धरोहर महल"
            ),
            overview = LocalizedText(
                "Rising dramatically like a sculpted crimson-and-ochre pillar out of emerald tropical plains, Sigiriya—the 'Lion Rock'—is Sri Lanka's most iconic architectural marvel and a UNESCO World Heritage Site. Towering nearly 200 meters above the surrounding jungle canopy, this ancient magma plug holds the ruins of a dazzling fifth-century royal sky palace, terraced gardens, and sophisticated hydraulic pools.\n\n" +
                    "Approaching the summit is an extraordinary journey through human ingenuity. At the base unfold symmetrical Royal Water Gardens, boulder gardens, and subterranean limestone fountains that still spring to life during monsoon rains after fifteen centuries. Midway up the vertical cliff face, sheltered galleries preserve luminous frescoes of celestial maidens and the famed Mirror Wall inscribed with ancient Sinhala poetry.\n\n" +
                    "Passing between colossal carved stone lion paws at the upper terrace, visitors ascend iron stairways to the breezy summit plateau, where palace foundations, royal cisterns, and 360-degree panoramas stretch across mist-draped forests and distant hills.",
                "हरे-भरे उष्णकटिबंधीय मैदानों के बीच किसी विशाल तराशे हुए स्तंभ की तरह उभरा 'सिगिरिया'—अर्थात 'सिंह शिला'—श्रीलंका का सबसे अद्भुत स्थापत्य चमत्कार और यूनेस्को विश्व धरोहर स्थल है। आसपास के घने जंगलों से लगभग 200 मीटर ऊँची इस प्राचीन ज्वालामुखीय चट्टान के शिखर पर पाँचवीं शताब्दी के एक भव्य शाही महल, सीढ़ीदार उद्यानों और उन्नत जल-कुंडों के अवशेष विराजमान हैं।\n\n" +
                    "शिखर तक की चढ़ाई प्राचीन अभियांत्रिकी की अद्वितीय यात्रा है। आधार पर सममित शाही जल-उद्यान, शिला-उद्यान और भूमिगत फव्वारे फैले हैं, जो पंद्रह सौ वर्ष बाद भी वर्षा ऋतु में स्वतः प्रवाहित हो उठते हैं। खड़ी चट्टान के मध्य भाग में दिव्य अप्सराओं के सजीव भित्तिचित्र (फ्रेस्को) और प्राचीन सिंहली कविताओं से अंकित प्रसिद्ध 'मिरर वॉल' सुरक्षित हैं।\n\n" +
                    "ऊपरी चबूतरे पर विशाल तराशे हुए सिंह के पंजों के बीच से गुजरकर जब यात्री शिखर पर पहुँचते हैं, तो वहाँ शाही प्रासाद के अवशेष, जल कुंड और चारों ओर फैले कोहरे से ढके जंगलों का 360-डिग्री मनोरम दृश्य मन मोह लेता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Long before kings built on its summit, Sigiriya's rocky base served as a tranquil Buddhist monastic retreat from the third century BCE, evidenced by ancient drip-ledge caves with Brahmi inscriptions. Its royal transformation occurred during the reign of King Kashyapa I (477–495 CE), who seized the throne of Anuradhapura from his father King Dhatusena and moved his capital to this impregnable monolith.\n\n" +
                    "Kashyapa envisioned Sigiriya as an earthly reflection of Alakamanda, the mythical celestial city of the gods. Master builders constructed a monumental brick-and-plaster lion gateway whose mouth formed the final stairway to the summit palace. After Kashyapa's defeat in 495 CE, the citadel reverted to a Buddhist monastery until the fourteenth century before the forest reclaimed it, until British archaeologist H. C. P. Bell launched systematic excavations in the late nineteenth century.",
                "राजाओं द्वारा शिखर पर महल बनाने से सदियों पहले, तीसरी शताब्दी ईसा पूर्व से ही सिगिरिया की तलहटी एक शांत बौद्ध मठ थी, जिसके प्रमाण यहाँ की गुफाओं में मिले ब्राह्मी शिलालेखों में मिलते हैं। इसका शाही रूपांतरण राजा कश्यप प्रथम (477–495 ईस्वी) के शासनकाल में हुआ, जिन्होंने अपने पिता राजा धातुसेन से अनुराधापुरा का सिंहासन छीनकर इस अभेद्य चट्टान को अपनी राजधानी बनाया।\n\n" +
                    "कश्यप ने सिगिरिया की कल्पना देवताओं की पौराणिक नगरी 'अलकामंदा' के रूप में की थी। कुशल शिल्पकारों ने ईंट और चूने से एक विशाल सिंह-द्वार बनाया, जिसके मुख से होकर शिखर के महल तक सीढ़ियाँ जाती थीं। 495 ईस्वी में कश्यप की पराजय के बाद यह स्थान पुनः 14वीं शताब्दी तक बौद्ध मठ रहा, जिसके बाद घने जंगल ने इसे ढक लिया। उन्नीसवीं सदी के अंत में पुरातत्वविद् एच.सी.पी. बेल ने इसकी व्यापक खुदाई आरंभ की।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Sigiriya stands as the crown jewel of Sri Lanka's Cultural Triangle and one of South Asia's best-preserved examples of ancient urban planning. Archeological conservation teams safeguard the delicate pigment of the Sigiriya frescoes and the over 600 ancient visitor verses—known as 'Sigiri Graffiti'—etched onto the glossy Mirror Wall between the sixth and thirteenth centuries, making it a priceless chronicle of early Sinhala literature.\n\n" +
                    "Surrounding village communities host traditional farming experiences, bullock-cart rides, and lotus-leaf village lunches, while neighboring Pidurangala Rock has become a celebrated sunrise lookout offering iconic face-on views of Sigiriya rising out of morning mist.",
                "आज सिगिरिया श्रीलंका के 'सांस्कृतिक त्रिकोण' का मुकुटमणि और प्राचीन नगर नियोजन का दक्षिण एशिया में सर्वश्रेष्ठ संरक्षित उदाहरण है। पुरातत्व संरक्षण दल यहाँ के नाजुक भित्तिचित्रों और छठी से तेरहवीं शताब्दी के बीच यात्रियों द्वारा चमकदार 'मिरर वॉल' पर उकेरे गए 600 से अधिक प्राचीन सिंहली काव्यों ('सिगिरी ग्रैफिटी') की सुरक्षा करते हैं।\n\n" +
                    "आसपास के गाँव यात्रियों को पारंपरिक कृषि जीवन और कमल के पत्तों पर परोसे जाने वाले देसी श्रीलंकाई भोजन का अनुभव कराते हैं, जबकि पास की पिदुरंगला चट्टान सूर्योदय के समय कोहरे से उभरते सिगिरिया के भव्य दर्शन के लिए विश्वप्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Begin your climb early in the morning to enjoy cooler temperatures, softer sunlight, and comfortable spacing along the stairways.\n" +
                    "• Walk slowly through the symmetrical Royal Water Gardens and octagonal pond before starting the ascent.\n" +
                    "• Pause at the fresco gallery, the polished Mirror Wall, and the monumental Lion's Paw Terrace—avoid flash photography near the paintings.\n" +
                    "• Wear breathable clothing, sturdy walking shoes, and carry plenty of water for the ~1,200 steps to the summit.\n" +
                    "• Hike neighboring Pidurangala Rock at sunrise or sunset for the most iconic photograph of Sigiriya Rock itself.",
                "• सुहावने मौसम, हल्की धूप और आरामदायक चढ़ाई के लिए सुबह जल्दी यात्रा प्रारंभ करें।\n" +
                    "• चढ़ाई से पहले आधार पर बने सममित शाही जल-उद्यान और अष्टकोणीय सरोवर को ध्यानपूर्वक देखें।\n" +
                    "• भित्तिचित्र दीर्घा, मिरर वॉल और विशाल सिंह-पंजा चबूतरे पर अवश्य रुकें—चित्रों के पास फ्लैश फोटोग्राफी से बचें।\n" +
                    "• लगभग 1,200 सीढ़ियों की चढ़ाई के लिए आरामदायक जूते, सूती कपड़े और पर्याप्त पीने का पानी साथ रखें।\n" +
                    "• सिगिरिया चट्टान का संपूर्ण विहंगम चित्र लेने के लिए पास के पिदुरंगला रॉक पर सूर्योदय या सूर्यास्त के समय जाएँ।"
            ),
            bestTimeToVisit = LocalizedText(
                "January to April and July to September (clear skies and pleasant morning climbs)",
                "जनवरी से अप्रैल और जुलाई से सितंबर (साफ आसमान और सुहावनी सुबह की चढ़ाई)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Take the Trincomalee/Batticaloa line train from Colombo Fort to Habarana Station (16 km from Sigiriya).",
                    "कोलंबो फोर्ट से त्रिंकोमाली/बट्टीकलोआ मार्ग की ट्रेन द्वारा हबराना स्टेशन (सिगिरिया से 16 किमी) पहुँचें।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (150 km, ~3.5 hours by road) or domestic flights to Sigiriya Airfield.",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (150 किमी, सड़क मार्ग से लगभग 3.5 घंटे) या सिगिरिया एयरफील्ड के लिए घरेलू उड़ान।"
                ),
                bus = LocalizedText(
                    "Frequent buses connect Colombo, Kandy, and Anuradhapura to Dambulla (19 km) or Inamaluwa Junction, with local buses directly to Sigiriya.",
                    "कोलंबो, कैंडी और अनुराधापुरा से दांबुला (19 किमी) या इनामलुवा जंक्शन के लिए नियमित बसें, जहाँ से सिगिरिया के लिए स्थानीय बस मिलती है।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pidurangala Rock (2 km)", "पिदुरंगला रॉक (2 किमी)"),
                LocalizedText("Minneriya National Park (20 km)", "मिन्नेरिया राष्ट्रीय उद्यान (20 किमी)"),
                LocalizedText("Dambulla Golden Cave Temple (19 km)", "दांबुला स्वर्ण गुफा मंदिर (19 किमी)"),
                LocalizedText("Polonnaruwa Ancient City (54 km)", "पोलोन्नारुवा प्राचीन नगर (54 किमी)")
            ),
            latitude = 7.9570,
            longitude = 80.7603,
            rating = 4.9,
            wikiTitle = "Sigiriya",
            commonsQuery = "Sigiriya rock fortress Sri Lanka"
        ),

        // 8. Galle Dutch Fort
        TouristPlace(
            id = "lk_galle_fort",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Galle Dutch Fort", "गाले डच किला"),
            region = LocalizedText("Galle District, Southern Province", "गाले जिला, दक्षिणी प्रांत"),
            tagline = LocalizedText(
                "Living 16th-century UNESCO oceanfront bastion of cobbled lanes, lighthouses, and colonial mansions",
                "पत्थर की गलियों, लाइटहाउस और औपनिवेशिक हवेलियों से सजा 16वीं सदी का जीवंत यूनेस्को समुद्री किला"
            ),
            overview = LocalizedText(
                "Jutting boldly into the Indian Ocean on Sri Lanka's southwestern tip, Galle Fort is the largest and best-preserved European-built maritime fortress in South Asia and a UNESCO World Heritage Site. Encircled by massive granite and coral-stone ramparts that withstand crashing ocean swells, the fortified peninsula feels like stepping into a timeless seaside town where centuries of European and South Asian heritage gracefully intertwine.\n\n" +
                    "Inside the fortified walls unfolds a picturesque grid of narrow cobblestone streets lined with terracotta-roofed Dutch colonial villas, colonnaded verandas, centuries-old churches, a whitewashed mosque overlooking the sea, and a historic Buddhist stupa. Anchoring the southeastern bastion is the gleaming white Galle Lighthouse framed by towering palms against azure skies.\n\n" +
                    "Unlike silent museum ruins, Galle Fort is a thriving, lived-in heritage neighborhood filled with artisan galleries, bookshops, spice boutiques, gem merchants, and ocean-breeze cafés where locals and travelers mingle along the ramparts at sunset.",
                "श्रीलंका के दक्षिण-पश्चिमी छोर पर हिंद महासागर में उभरा 'गाले किला' दक्षिण एशिया में यूरोपीय वास्तुकला से निर्मित सबसे बड़ा और सर्वोत्तम संरक्षित समुद्री दुर्ग तथा यूनेस्को विश्व धरोहर स्थल है। ग्रेनाइट और कोरल पत्थरों से बनी इसकी विशाल प्राचीरें सदियों से समुद्र की गर्जती लहरों का सामना कर रही हैं, और इसके भीतर कदम रखते ही यूरोपीय व दक्षिण एशियाई विरासत का अद्भुत संगम जीवंत हो उठता है।\n\n" +
                    "किले की दीवारों के भीतर संकरी पत्थर की गलियाँ, लाल खपरैल वाली डच हवेलियाँ, स्तंभयुक्त बरामदे, सदियों पुराने गिरजाघर, समुद्र के सामने बनी सफेद मस्जिद और ऐतिहासिक बौद्ध मंदिर एक साथ सुशोभित हैं। दक्षिण-पूर्वी बुर्ज पर ताड़ के पेड़ों के बीच खड़ा चमकीला सफेद 'गाले लाइटहाउस' पूरे क्षेत्र की पहचान है।\n\n" +
                    "सामान्य खंडहरों के विपरीत गाले किला आज भी एक जीवंत बसा हुआ नगर है, जहाँ कला दीर्घाएँ, पुस्तकालय, मसाला व रत्न की दुकानें और समुद्री हवा से सराबोर कैफे यात्रियों को हर शाम प्राचीरों पर टहलने के लिए आकर्षित करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Galle's natural harbour flourished as an international spice, ivory, and cinnamon trading port centuries before European arrival, visited by Arab, Persian, Chinese, and Indian mariners—including the famed Chinese admiral Zheng He in 1411, who left a trilingual stone tablet nearby. In 1505, Portuguese ships drifted ashore during a storm, and by 1588 they had erected the initial coastal bastion called Santa Cruz.\n\n" +
                    "In 1640, the Dutch East India Company (VOC) captured Galle and transformed it into their primary administrative capital in Ceylon, constructing the formidable 36-hectare coral-and-granite ramparts, star-shaped bastions, and underground tidal sewage system that still operate today. After Britain assumed control in 1796, Galle remained a major colonial port until Colombo Harbour expanded in the late nineteenth century—ironically preserving Galle Fort's seventeenth-century streetscape remarkably intact.",
                "यूरोपीय आगमन से सदियों पहले ही गाले का प्राकृतिक बंदरगाह मसालों, हाथीदांत और दालचीनी के अंतरराष्ट्रीय व्यापार का प्रमुख केंद्र था, जहाँ अरब, फारसी, भारतीय और चीनी नाविक (1411 में प्रसिद्ध एडमिरल झेंग हे सहित) आते थे। 1505 में तूफान के कारण पुर्तगाली जहाज़ यहाँ पहुँचे और 1588 में उन्होंने 'सांता क्रूज़' नामक प्रारंभिक किला बनवाया।\n\n" +
                    "1640 में डच ईस्ट इंडिया कंपनी (VOC) ने गाले पर अधिकार कर इसे सीलोन की अपनी प्रमुख राजधानी बनाया और 36 हेक्टेयर में फैली विशाल प्राचीरों, बुर्जों तथा भूमिगत जल-निकासी प्रणाली का निर्माण किया। 1796 में ब्रिटिश नियंत्रण के बाद जब उन्नीसवीं सदी में कोलंबो बंदरगाह प्रमुख बन गया, तो आधुनिक बदलावों से बचा रहकर गाले किले का 17वीं सदी का स्वरूप आज तक सुरक्षित रहा।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Galle Fort is Sri Lanka's cultural and literary hub, hosting the acclaimed Galle Literary Festival and vibrant arts exhibitions each year. Its multicultural community of Sinhalese, Moor, Burgher, and international residents reflects centuries of maritime coexistence—where the call to prayer from Meeran Mosque harmonizes with church bells of the 1755 Dutch Reformed Church and chants from Sudharmalaya Temple.\n\n" +
                    "As late afternoon cools the peninsula, families fly kites atop Flag Rock Bastion, local youth play cricket beside the ramparts overlooking Galle International Cricket Stadium, and visitors stroll the complete wall circuit watching the sun sink beneath the Indian Ocean.",
                "आज गाले किला श्रीलंका का प्रमुख सांस्कृतिक और साहित्यिक केंद्र है, जहाँ प्रतिवर्ष प्रसिद्ध 'गाले लिटरेरी फेस्टिवल' और कला प्रदर्शनियाँ आयोजित होती हैं। यहाँ का बहुसांस्कृतिक समुदाय सदियों के समुद्री सह-अस्तित्व का प्रतीक है—जहाँ मीरान मस्जिद की अज़ान, 1755 के डच रिफॉर्म्ड चर्च की घंटियाँ और सुधर्मालय बौद्ध मंदिर के मंत्र एक साथ सुनाई देते हैं।\n\n" +
                    "दोपहर ढलते ही परिवार फ्लैग रॉक बुर्ज पर पतंग उड़ाते हैं, स्थानीय युवा ऐतिहासिक गाले अंतरराष्ट्रीय क्रिकेट स्टेडियम के पास क्रिकेट खेलते हैं, और पर्यटक प्राचीर के चारों ओर टहलते हुए हिंद महासागर में डूबते सूर्य का अनुपम दृश्य देखते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk the entire rampart loop from the Old Gate and Clock Tower past Flag Rock to the iconic white Galle Lighthouse at sunset.\n" +
                    "• Wander Pedlar Street, Church Street, and Lighthouse Street to admire restored Dutch courtyards, lace artisans, and indie galleries.\n" +
                    "• Visit the 1755 Groote Kerk (Dutch Reformed Church), the historic National Maritime Museum, and the Old Dutch Hospital waterfront arcade.\n" +
                    "• Stop at a fort café for Ceylon cinnamon tea or authentic Sri Lankan hoppers with lunumiris.\n" +
                    "• Wear a sun hat and comfortable walking sandals—the fort is best explored entirely on foot.",
                "• सूर्यास्त के समय पुराने द्वार और क्लॉक टॉवर से फ्लैग रॉक होते हुए सफेद गाले लाइटहाउस तक पूरी प्राचीर की पैदल परिक्रमा करें।\n" +
                    "• पुनर्निर्मित डच हवेलियों, पारंपरिक लेस शिल्प और कला दीर्घाओं को देखने के लिए पेडलर स्ट्रीट, चर्च स्ट्रीट और लाइटहाउस स्ट्रीट घूमें।\n" +
                    "• 1755 का ग्रोटे कर्क (डच रिफॉर्म्ड चर्च), राष्ट्रीय समुद्री संग्रहालय और पुराना डच अस्पताल परिसर अवश्य देखें।\n" +
                    "• किले के किसी कैफे में प्रामाणिक सीलोन दालचीनी चाय या पारंपरिक हॉपर्स का स्वाद चखें।\n" +
                    "• पूरा किला पैदल घूमने के लिए सर्वोत्तम है, इसलिए आरामदायक जूते और धूप से बचाव हेतु टोपी साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "November to April (sunny coastal walks and festival season)",
                "नवंबर से अप्रैल (सुहावनी तटीय सैर और उत्सवों का मौसम)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Scenic coastal trains depart Colombo Fort multiple times daily to Galle Railway Station (1 km from Fort Main Gate).",
                    "कोलंबो फोर्ट से प्रतिदिन कई दर्शनीय तटीय ट्रेनें गाले रेलवे स्टेशन (किले के मुख्य द्वार से 1 किमी) जाती हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (148 km, ~2 hours via Southern Expressway E01).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (148 किमी, दक्षिणी एक्सप्रेसवे से लगभग 2 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent highway express buses run from Colombo Makumbura Center to Galle Central Bus Stand just outside the fort walls.",
                    "कोलंबो के मकुंबुरा केंद्र से गाले सेंट्रल बस स्टैंड (किले की दीवार के ठीक बाहर) तक लगातार एक्सप्रेसवे बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Galle International Cricket Stadium (0.5 km)", "गाले अंतरराष्ट्रीय क्रिकेट स्टेडियम (0.5 किमी)"),
                LocalizedText("Unawatuna Bay Beach (6 km)", "उनावतुना बे बीच (6 किमी)"),
                LocalizedText("Japanese Peace Pagoda, Rumassala (6 km)", "जापानी शांति पैगोडा, रुमस्साला (6 किमी)"),
                LocalizedText("Handunugoda Tea Estate (24 km)", "हंडुनुगोडा चाय बागान (24 किमी)")
            ),
            latitude = 6.0267,
            longitude = 80.2170,
            rating = 4.8,
            wikiTitle = "Galle_Fort",
            commonsQuery = "Galle Fort lighthouse Sri Lanka"
        ),

        // 9. Polonnaruwa Ancient City
        TouristPlace(
            id = "lk_polonnaruwa",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Polonnaruwa Ancient City", "पोलोन्नारुवा प्राचीन नगर"),
            region = LocalizedText("Polonnaruwa District, North Central Province", "पोलोन्नारुवा जिला, उत्तर मध्य प्रांत"),
            tagline = LocalizedText(
                "Medieval UNESCO royal capital of colossal granite Buddhas, moonstones, and vast inland seas",
                "विशाल ग्रेनाइट बुद्ध प्रतिमाओं, चंद्रशिलाओं और महासरोवरों से समृद्ध मध्यकालीन यूनेस्को राजधानी"
            ),
            overview = LocalizedText(
                "Spread across tranquil tree-shaded parkland beside the vast man-made lake of Parakrama Samudra, the Ancient City of Polonnaruwa preserves Sri Lanka's golden medieval royal capital and stands as a UNESCO World Heritage Site. Unlike sprawling archaeological ruins separated by miles of modern town, Polonnaruwa's remarkably intact stone palaces, circular relic houses, brick shrines, and sculpted statues are clustered along quiet cycling avenues filled with birdsong and toque macaques.\n\n" +
                    "At the heart of the archaeological park lies the Sacred Quadrangle (Dalada Maluva), showcasing the exquisite circular Vatadage shrine with intricate moonstone carvings and guardstones. Further north rises the towering brick Rankoth Vehera stupa and the crowning masterpiece of Sri Lankan rock art—Gal Vihara, where four monumental Buddha images are carved directly from a single seamless granite ridge.\n\n" +
                    "Together with its breathtaking twelfth-century irrigation lakes, Polonnaruwa reveals an extraordinary civilization where spiritual devotion, sculptural mastery, and hydraulic engineering flourished in perfect harmony.",
                "विशाल मानव-निर्मित झील 'पराक्रम समुद्र' के किनारे हरे-भरे वृक्षों से आच्छादित उद्यानों में फैला पोलोन्नारुवा प्राचीन नगर श्रीलंका की स्वर्णिम मध्यकालीन राजधानी और यूनेस्को विश्व धरोहर स्थल है। यहाँ के अत्यंत सुरक्षित प्रस्तर महल, गोलाकार अवशेष-गृह, ईंट के विशाल स्तूप और सूक्ष्म नक्काशीदार मूर्तियाँ शांत साइकिल मार्गों के किनारे एक सुव्यवस्थित ऐतिहासिक परिसर में फैली हुई हैं।\n\n" +
                    "पुरातत्व उद्यान के केंद्र में स्थित 'पवित्र चतुर्भुज' (दलदा मलुवा) में अनुपम गोलाकार 'वतदागे' मंदिर है, जिसकी चंद्रशिला (मूनस्टोन) और द्वारपाल मूर्तियाँ शिल्पकला का उत्कृष्ट नमूना हैं। उत्तर की ओर विशाल 'रणकोथ वेहेरा' स्तूप और श्रीलंकाई शैल-कला का सर्वोत्तम रत्न 'गल विहार' स्थित है, जहाँ एक ही विशाल ग्रेनाइट चट्टान को तराशकर भगवान बुद्ध की चार भव्य प्रतिमाएँ निर्मित की गई हैं।\n\n" +
                    "बारहवीं सदी के विशाल सिंचाई जलाशयों के साथ पोलोन्नारुवा एक ऐसी उन्नत सभ्यता की गाथा सुनाता है जहाँ आध्यात्मिकता, मूर्तिकला और जल-अभियांत्रिकी का अद्भुत संतुलन था।"
            ),
            historyAndOrigin = LocalizedText(
                "Following the decline of Sri Lanka's first ancient capital Anuradhapura in 993 CE and a brief Chola dynasty administration from South India—which left graceful bronze-era Shiva shrines still standing in the city—King Vijayabahu I reclaimed the island in 1070 CE and established Polonnaruwa as the royal seat of Sri Lanka.\n\n" +
                    "The city reached its dazzling zenith under King Parakramabahu I (1153–1186 CE), one of South Asia's greatest visionary monarchs. Famous for declaring that 'not a single drop of rainwater should flow to the sea without first serving humanity,' Parakramabahu engineered the gigantic Parakrama Samudra reservoir, erected the seven-story Royal Palace, and sponsored the master sculptors of Gal Vihara. His successor Nissanka Malla added the ornate Audience Hall and Nissanka Lata Mandapaya before the royal center eventually shifted southwest in the thirteenth century.",
                "993 ईस्वी में श्रीलंका की प्रथम प्राचीन राजधानी अनुराधापुरा के पतन और दक्षिण भारतीय चोल वंश के संक्षिप्त शासन (जिसके सुंदर शिव मंदिर आज भी यहाँ विद्यमान हैं) के पश्चात, राजा विजयबाहु प्रथम ने 1070 ईस्वी में द्वीप को पुनः एकीकृत कर पोलोन्नारुवा को राजसी राजधानी बनाया।\n\n" +
                    "यह नगर अपने चरम वैभव पर महान सम्राट पराक्रमबाहु प्रथम (1153–1186 ईस्वी) के काल में पहुँचा। उन्होंने प्रसिद्ध उद्घोष किया था कि 'वर्षा की एक भी बूँद मानवता के उपयोग के बिना समुद्र में नहीं बहनी चाहिए।' उन्होंने विशाल पराक्रम समुद्र जलाशय, सात मंजिला शाही महल और गल विहार की अद्वितीय प्रतिमाओं का निर्माण कराया। उनके उत्तराधिकारी निशंक मल्ल ने कलात्मक सभागार और लता मंडप जोड़े, जिसके बाद तेरहवीं सदी में राजधानी दक्षिण-पश्चिम की ओर स्थानांतरित हो गई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Polonnaruwa is a serene, atmospheric pilgrimage and heritage destination where visitors commonly rent bicycles to glide effortlessly between the Royal Palace group, Shiva Devale No. 2, the Sacred Quadrangle, Lankatilaka Image House, and Gal Vihara. The sheer serenity of the 14-meter reclining Buddha at Gal Vihara continues to inspire reverence among Buddhist pilgrims and art historians from around the world.\n\n" +
                    "Meanwhile, the 2,500-hectare Parakrama Samudra reservoir still irrigates thousands of emerald paddy fields across the surrounding district just as it did 850 years ago, making Polonnaruwa a living triumph of ancient sustainable engineering.",
                "आज पोलोन्नारुवा एक शांत और प्रेरणादायक तीर्थ व ऐतिहासिक पर्यटन स्थल है, जहाँ पर्यटक प्रायः साइकिल किराए पर लेकर शाही महल समूह, शिव देवालय संख्या 2, पवित्र चतुर्भुज, लंकातिलका प्रतिमा गृह और गल विहार के बीच आराम से भ्रमण करते हैं। गल विहार में स्थित 14 मीटर लंबी शयन मुद्रा वाली बुद्ध प्रतिमा की दिव्य शांति विश्व भर के श्रद्धालुओं और कला प्रेमियों को भावविभोर कर देती है।\n\n" +
                    "वहीं 2,500 हेक्टेयर में फैला पराक्रम समुद्र जलाशय आज 850 वर्ष बाद भी पूरे जिले के हरे-भरे धान के खेतों की सिंचाई कर प्राचीन सतत अभियांत्रिकी की जीवंत मिसाल बना हुआ है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Rent a bicycle near the Archaeological Museum to cover the shaded 6-kilometer heritage loop comfortably at your own pace.\n" +
                    "• Do not miss Gal Vihara's four granite Buddha sculptures—notice how the natural bands in the rock enhance their serene robes.\n" +
                    "• Explore the Sacred Quadrangle (Vatadage, Hatadage, and Nissanka Lata Mandapaya) and the towering brick walls of Lankatilaka.\n" +
                    "• Dress modestly covering shoulders and knees, and carry slip-on shoes plus socks for walking across sunlit stone terraces at sacred shrines.\n" +
                    "• Enjoy sunset along the grassy bund of Parakrama Samudra lake as flocks of waterbirds cross the shimmering water.",
                "• पुरातत्व संग्रहालय के पास से साइकिल किराए पर लेकर छायादार 6 किलोमीटर के ऐतिहासिक परिपथ का आराम से भ्रमण करें।\n" +
                    "• गल विहार की चार विशाल ग्रेनाइट बुद्ध मूर्तियों को अवश्य निहारें—चट्टान की प्राकृतिक धारियाँ उनके वस्त्रों को अद्भुत सजीवता देती हैं।\n" +
                    "• पवित्र चतुर्भुज (वतदागे, हतदागे, निशंक लता मंडप) और लंकातिलका की विशाल ईंट की दीवारों को विस्तार से देखें।\n" +
                    "• धार्मिक परिसरों के लिए शालीन वस्त्र पहनें तथा गर्म पत्थरों पर चलने हेतु मोज़े और आसानी से उतरने वाले जूते रखें।\n" +
                    "• शाम को पराक्रम समुद्र झील के तटबंध पर सूर्यास्त और जलपक्षियों के दृश्य का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText(
                "January to September (warm dry-zone sunshine ideal for cycling the ruins)",
                "जनवरी से सितंबर (शुष्क मौसम और धूप, ऐतिहासिक खंडहरों में साइकिल सैर के लिए उत्तम)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Direct scenic trains from Colombo Fort reach Polonnaruwa Railway Station (Kaduruwela, 4 km from the ancient city).",
                    "कोलंबो फोर्ट से सीधी ट्रेनें पोलोन्नारुवा रेलवे स्टेशन (कदुरुवेला, प्राचीन नगर से 4 किमी) पहुँचती हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (205 km, ~4.5 hours via Kurunegala and Habarana).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (205 किमी, कुरुनेगाला व हबराना होकर लगभग 4.5 घंटे)।"
                ),
                bus = LocalizedText(
                    "Regular express buses connect Colombo, Kandy, Dambulla, and Trincomalee to Polonnaruwa New Town and Kaduruwela.",
                    "कोलंबो, कैंडी, दांबुला और त्रिंकोमाली से पोलोन्नारुवा न्यू टाउन व कदुरुवेला के लिए नियमित एक्सप्रेस बसें उपलब्ध हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Parakrama Samudra Lake (2 km)", "पराक्रम समुद्र झील (2 किमी)"),
                LocalizedText("Minneriya National Park (26 km)", "मिन्नेरिया राष्ट्रीय उद्यान (26 किमी)"),
                LocalizedText("Kaudulla National Park (34 km)", "कौदुल्ला राष्ट्रीय उद्यान (34 किमी)"),
                LocalizedText("Sigiriya Rock Fortress (54 km)", "सिगिरिया रॉक किला (54 किमी)")
            ),
            latitude = 7.9403,
            longitude = 81.0188,
            rating = 4.8,
            wikiTitle = "Polonnaruwa",
            commonsQuery = "Polonnaruwa ancient city Gal Vihara Vatadage Sri Lanka"
        ),

        // 10. Temple of the Sacred Tooth Relic, Kandy
        TouristPlace(
            id = "lk_temple_of_tooth",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Temple of the Sacred Tooth Relic", "श्री दलदा मालिगावा (दंत अवशेष मंदिर)"),
            region = LocalizedText("Kandy, Central Province", "कैंडी, मध्य प्रांत"),
            tagline = LocalizedText(
                "Revered golden-roofed royal sanctuary on Kandy Lake enshrining the sacred relic of the Buddha",
                "कैंडी झील के किनारे स्वर्ण-शिखर वाला परम पावन राजसी बौद्ध मंदिर जहाँ भगवान बुद्ध का दंत अवशेष प्रतिष्ठित है"
            ),
            overview = LocalizedText(
                "Poised gracefully beside the shimmering waters of Kandy Lake against a backdrop of mist-veiled central hills, Sri Dalada Maligawa—the Temple of the Sacred Tooth Relic—is the spiritual heart of Sri Lanka and the centerpiece of the UNESCO World Heritage Sacred City of Kandy. Encircled by a tranquil moat and delicate white cloud-pattern walls (Walakulu Bamma), the historic royal palace complex radiates timeless solemnity and Kandyan artistic brilliance.\n\n" +
                    "Inside the ornate two-story inner sanctum, richly painted ceilings, carved ivory-and-silver doorways, and fragrant drifts of jasmine and lotus blossoms lead pilgrims toward the golden-canopied chamber housing the revered Tooth Relic of Gautama Buddha inside seven nested jeweled caskets. Adjacent stand the carved wooden pillars of the royal Audience Hall (Magul Maduwa), the octagonal Paththirippuwa pavilion, and the World Buddhism Museum.\n\n" +
                    "When traditional Kandyan drummers and horanewa reed players strike up the hypnotic rhythm of the daily Thevava ceremony, the temple fills with palpable devotion that connects visitors directly to over two millennia of living Buddhist heritage.",
                "मध्य पर्वतीय पहाड़ियों की गोद में झिलमिलाती कैंडी झील के किनारे स्थित 'श्री दलदा मालिगावा'—अर्थात भगवान बुद्ध के पवित्र दंत अवशेष का मंदिर—श्रीलंका का आध्यात्मिक हृदय और यूनेस्को विश्व धरोहर कैंडी नगरी का प्रमुख केंद्र है। शांत खाई और बादल जैसी आकृति वाली सफेद दीवारों (वलाकुलु बम्मा) से घिरा यह ऐतिहासिक राजप्रासाद परिसर कैंडियन कला और गहन आस्था का अद्वितीय प्रतीक है।\n\n" +
                    "दो मंजिला आंतरिक गर्भगृह के भीतर रंगीन भित्तिचित्रों वाली छतें, नक्काशीदार चाँदी व हाथीदांत के द्वार और चमेली व कमल के पुष्पों की सुगंध श्रद्धालुओं को उस स्वर्ण-मंडित कक्ष तक ले जाती है, जहाँ सात रत्नजटित पेटिकाओं के भीतर भगवान गौतम बुद्ध का पावन दंत अवशेष सुरक्षित है। परिसर में ही ऐतिहासिक राजसी सभागार (मगुल मदुवा), अष्टकोणीय पत्तिरिप्पुवा मंडप और विश्व बौद्ध संग्रहालय स्थित हैं।\n\n" +
                    "जब पारंपरिक कैंडियन ढोल वादक और शहनाई वादक दैनिक 'थेवावा' पूजा की लयबद्ध ध्वनि आरंभ करते हैं, तो पूरा मंदिर दो सहस्राब्दियों से अधिक पुरानी जीवंत बौद्ध परंपरा की दिव्य आभा से गूँज उठता है।"
            ),
            historyAndOrigin = LocalizedText(
                "According to ancient chronicles, after the Mahaparinirvana of Gautama Buddha, his left canine tooth was brought to Sri Lanka in the fourth century CE from the Kalinga kingdom in eastern India by Princess Hemamala and Prince Dantha, concealed within the princess's hair for safekeeping. From that moment onward, guardianship of the Sacred Tooth Relic became the supreme emblem of sovereignty in Sri Lanka—wherever the capital moved, from Anuradhapura and Polonnaruwa to Dambadeniya and Kotte, a new royal temple was built for the relic.\n\n" +
                    "In the late sixteenth century, King Vimaladharmasuriya I enshrined the relic in Kandy, the resilient mountain kingdom that resisted European conquest for over two centuries. Successive Kandyan monarchs—notably King Sri Vira Parakrama Narendrasinghe and King Sri Vikrama Rajasinha, who built the octagonal pavilion and serene Kandy Lake—enriched the temple into the magnificent architectural ensemble cherished today.",
                "प्राचीन ऐतिहासिक ग्रंथों के अनुसार, भगवान गौतम बुद्ध के महापरिनिर्वाण के पश्चात चौथी शताब्दी ईस्वी में पूर्वी भारत के कलिंग राज्य से राजकुमारी हेममाला और राजकुमार दंत ने सुरक्षा हेतु राजकुमारी के केशों में छिपाकर इस पवित्र दंत अवशेष को श्रीलंका पहुँचाया। उसी समय से इस पावन अवशेष का संरक्षण श्रीलंका के संप्रभु शासन का सर्वोच्च प्रतीक बन गया—अनुराधापुरा और पोलोन्नारुवा से लेकर दांबदेनिया तक जहाँ-जहाँ राजधानी गई, वहीं इसके लिए भव्य राजमंदिर बना।\n\n" +
                    "सोलहवीं सदी के उत्तरार्ध में राजा विमलधर्मसूर्य प्रथम ने इसे कैंडी के अभेद्य पर्वतीय राज्य में प्रतिष्ठित किया। बाद के कैंडियन राजाओं—विशेषकर राजा नरेंद्रसिंह और अंतिम राजा श्री विक्रम राजसिंह (जिन्होंने अष्टकोणीय मंडप और कैंडी झील का निर्माण कराया)—ने इस मंदिर को वर्तमान भव्य स्थापत्य रूप प्रदान किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Sri Dalada Maligawa remains one of the most actively venerated pilgrimage sites in the Buddhist world. Every day, white-clad local devotees carrying trays of blue water lilies and fragrant frangipani ascend the carved stairs to pay homage during the three daily Thevava rituals conducted by senior monks of the Malwatta and Asgiriya chapters.\n\n" +
                    "Each July or August, Kandy erupts into one of Asia's grandest cultural pageants—the ten-night Esala Perahera—when traditional Kandyan dancers, whip-crackers, fire-spinners, and richly caparisoned temple elephants parade through torchlit streets honoring the Sacred Tooth Relic.",
                "आज भी श्री दलदा मालिगावा बौद्ध जगत के सर्वाधिक पूजनीय जीवंत तीर्थों में से एक है। प्रतिदिन श्वेत वस्त्र धारण किए हजारों श्रद्धालु नीलकमल और चंपा के पुष्प अर्पित करने आते हैं और मलवत्ता व असगिरिया परंपरा के वरिष्ठ भिक्षुओं द्वारा संपन्न दैनिक 'थेवावा' अनुष्ठानों के साक्षी बनते हैं।\n\n" +
                    "प्रतिवर्ष जुलाई या अगस्त में कैंडी में एशिया के सबसे भव्य सांस्कृतिक उत्सवों में से एक 'एसाला पेराहेरा' का दस-रात्रि आयोजन होता है, जिसमें पारंपरिक कैंडियन नर्तक, मशालधारी और अलंकृत मंदिर हाथी पवित्र अवशेष के सम्मान में भव्य शोभायात्रा निकालते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Attend one of the ceremonial drumming rituals (Thevava) when the sanctum doors open and sacred music reverberates through the courtyard.\n" +
                    "• Dress respectfully in modest attire covering shoulders and knees; white or light-colored clothing is traditionally appreciated, and footwear is left at the entrance.\n" +
                    "• Explore the International Buddhist Museum behind the main temple and the Raja Tusker Museum celebrating Kandy's famous ceremonial elephant.\n" +
                    "• Stroll the peaceful tree-lined promenade encircling Kandy Lake after your temple visit and enjoy an evening Kandyan cultural dance show nearby.\n" +
                    "• Visit the Royal Botanical Gardens at Peradeniya (6 km) to complement your spiritual visit with majestic giant bamboo groves and orchid houses.",
                "• पारंपरिक ढोल वादन और गर्भगृह के दर्शन के लिए दैनिक 'थेवावा' अनुष्ठान के समय मंदिर में उपस्थित रहें।\n" +
                    "• कंधे और घुटने ढकने वाले शालीन वस्त्र पहनें (सफेद या हल्के रंग के वस्त्र विशेष रूप से उपयुक्त माने जाते हैं) और प्रवेश द्वार पर जूते उतारें।\n" +
                    "• मुख्य मंदिर के पीछे स्थित अंतरराष्ट्रीय बौद्ध संग्रहालय और ऐतिहासिक 'राजा टस्कर संग्रहालय' का भ्रमण अवश्य करें।\n" +
                    "• दर्शन के उपरांत वृक्षों से सजे कैंडी झील के किनारे टहलें और शाम को पारंपरिक कैंडियन नृत्य प्रस्तुति देखें।\n" +
                    "• अपनी कैंडी यात्रा को पूर्ण करने के लिए 6 किमी दूर स्थित पेरादेनिया के विश्वप्रसिद्ध रॉयल बॉटैनिकल गार्डन भी जाएँ।"
            ),
            bestTimeToVisit = LocalizedText(
                "December to April (pleasant cool highland weather) and July–August (Esala Perahera festival)",
                "दिसंबर से अप्रैल (सुहावना ठंडा पर्वतीय मौसम) और जुलाई-अगस्त (एसाला पेराहेरा उत्सव)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Scenic hill-country trains run multiple times daily from Colombo Fort to Kandy Railway Station (1.5 km from the temple).",
                    "कोलंबो फोर्ट से प्रतिदिन कई दर्शनीय पर्वतीय ट्रेनें कैंडी रेलवे स्टेशन (मंदिर से 1.5 किमी) तक चलती हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (104 km, ~3 hours via scenic Kadugannawa Pass road).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (104 किमी, कडुगन्नावा दर्रे के सुंदर मार्ग से लगभग 3 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent air-conditioned intercity and highway buses link Colombo, Dambulla, and Nuwara Eliya directly to Kandy Goods Shed Bus Stand.",
                    "कोलंबो, दांबुला और नुवारा एलिया से कैंडी मुख्य बस स्टैंड तक लगातार इंटरसिटी और सरकारी बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kandy Lake Promenade (0.2 km)", "कैंडी झील परिपथ (0.2 किमी)"),
                LocalizedText("National Museum of Kandy (0.1 km)", "कैंडी राष्ट्रीय संग्रहालय (0.1 किमी)"),
                LocalizedText("Royal Botanical Gardens, Peradeniya (6 km)", "रॉयल बॉटैनिकल गार्डन, पेरादेनिया (6 किमी)"),
                LocalizedText("Bahirawakanda Giant Buddha Viewpoint (2.5 km)", "बहिरवकंदा विशाल बुद्ध व्यूपॉइंट (2.5 किमी)")
            ),
            latitude = 7.2936,
            longitude = 80.6413,
            rating = 4.9,
            wikiTitle = "Temple_of_the_Tooth",
            commonsQuery = "Temple of the Tooth Kandy Sri Dalada Maligawa Sri Lanka"
        )
    )
}
