package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object SriLankaPlacesPart2 {
    val places: List<TouristPlace> = listOf(
        // 11. Dambulla Golden Cave Temple
        TouristPlace(
            id = "lk_dambulla_cave",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Dambulla Golden Cave Temple", "दांबुला स्वर्ण गुफा मंदिर"),
            region = LocalizedText("Matale District, Central Province", "माताले जिला, मध्य प्रांत"),
            tagline = LocalizedText(
                "UNESCO cliffside monastic caves glowing with 153 Buddha statues and 2,100 sq. m of murals",
                "153 बुद्ध प्रतिमाओं और 2,100 वर्ग मीटर भित्तिचित्रों से दमकता यूनेस्को पहाड़ी गुफा मंदिर"
            ),
            overview = LocalizedText(
                "Towering 160 meters above the sun-warmed plains of central Sri Lanka, the Rangiri Dambulla Cave Temple—often called the Golden Temple of Dambulla—is the largest and best-preserved rock-cut cave monastery complex on the island and a UNESCO World Heritage Site. Carved beneath a sweeping overhang of weathered gneiss rock, five sacred cave sanctuaries open onto a serene whitewashed terrace overlooking verdant forests and distant blue peaks.\n\n" +
                    "Stepping inside the cool, dimly lit caverns feels like entering an enchanted subterranean gallery of faith. More than 150 serene statues of the Buddha—including a breathtaking 14-meter reclining figure sculpted from solid living rock—sit beside royal portraits and guardian deities, while over 2,100 square meters of intricate ceiling and wall murals follow every natural ripple of the stone overhead.\n\n" +
                    "Having served as an unbroken place of Buddhist pilgrimage for more than twenty-two centuries, Dambulla pairs profound spiritual stillness with one of the richest collections of classical South Asian mural art anywhere on earth.",
                "मध्य श्रीलंका के मैदानों से 160 मीटर ऊँची विशाल चट्टान पर स्थित 'रंगिरी दांबुला गुफा मंदिर'—जिसे दांबुला का स्वर्ण मंदिर भी कहा जाता है—द्वीप का सबसे बड़ा और सर्वोत्तम संरक्षित शैल-निर्मित बौद्ध गुफा परिसर तथा यूनेस्को विश्व धरोहर स्थल है। विशाल प्राकृतिक चट्टानी छज्जे के नीचे स्थित पाँच पावन गुफा मंदिर सफेद चबूतरे पर खुलते हैं, जहाँ से हरे-भरे जंगलों और दूरस्थ पर्वत श्रृंखलाओं का अद्भुत दृश्य दिखता है।\n\n" +
                    "शीतल और शांत गुफाओं के भीतर कदम रखते ही आस्था और कला का एक दिव्य संसार प्रकट होता है। यहाँ भगवान बुद्ध की 150 से अधिक शांत प्रतिमाएँ—जिनमें एक ही जीवंत चट्टान से तराशी गई 14 मीटर लंबी महापरिनिर्वाण प्रतिमा प्रमुख है—राजसी मूर्तियों व देव प्रतिमाओं के साथ विराजमान हैं। गुफाओं की छतों और दीवारों पर 2,100 वर्ग मीटर से अधिक क्षेत्र में फैले सूक्ष्म भित्तिचित्र पत्थर की हर प्राकृतिक लहर के साथ सजीव हो उठते हैं।\n\n" +
                    "बाईस सदियों से भी अधिक समय से अनवरत तीर्थ स्थल बना दांबुला गहन आध्यात्मिक शांति और दक्षिण एशियाई भित्तिचित्र कला का अनुपम खजाना प्रस्तुत करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Archaeological findings in surrounding rock shelters indicate prehistoric human habitation around Dambulla over 2,700 years ago, followed by early Buddhist hermit monks settling beneath its natural drip-ledge caves from the third century BCE. The complex achieved royal patronage in the first century BCE when King Valagamba (Vattagamani Abhaya) sought refuge here for fourteen years after being exiled from Anuradhapura.\n\n" +
                    "Upon reclaiming his throne, the grateful king converted the caves into magnificent monastic shrines. Centuries later, King Nissanka Malla of Polonnaruwa gilded the interior statues—earning the site the name 'Rangiri' (Golden Rock)—and during the eighteenth-century Kandyan renaissance, royal artists repainted the luminous narrative murals depicting the Buddha's life, Mara's temptation, and early Sri Lankan Buddhist history.",
                "पुरातत्व प्रमाण दर्शाते हैं कि दांबुला के आसपास की गुफाओं में 2,700 वर्ष से भी पहले मानव बसावट थी, और तीसरी शताब्दी ईसा पूर्व से बौद्ध साधक भिक्षु यहाँ ध्यान साधना करने लगे थे। प्रथम शताब्दी ईसा पूर्व में जब अनुराधापुरा से निर्वासित राजा वलगंबा ने चौदह वर्षों तक इन गुफाओं में शरण ली, तब इस स्थल को शाही संरक्षण प्राप्त हुआ।\n\n" +
                    "अपना सिंहासन पुनः प्राप्त करने के बाद कृतज्ञ सम्राट ने इन गुफाओं को भव्य मंदिरों में रूपांतरित कर दिया। सदियों बाद पोलोन्नारुवा के राजा निशंक मल्ल ने प्रतिमाओं पर स्वर्ण लेप कराया, जिससे इसे 'रंगिरी' (स्वर्ण शिला) नाम मिला। अठारहवीं सदी के कैंडियन पुनर्जागरण काल में राजसी चित्रकारों ने भगवान बुद्ध के जीवन और बौद्ध इतिहास के अद्भुत भित्तिचित्रों को नया निखार दिया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Dambulla remains a vibrant living temple complex frequented by both devout Sri Lankan pilgrims and international heritage lovers. Visitors ascend a scenic stone pathway flanked by frangipani trees and mischievous toque macaques to reach the hilltop terrace, where the scent of incense and fresh lotus blossoms floats out from the five caves—especially Cave 1 (Devaraja Lena) and the grand Cave 2 (Maharaja Lena), home to a miraculous ceiling spring whose water drips perpetually into a sacred vessel.\n\n" +
                    "At the base of the hill stands the gleaming Golden Temple Museum with its towering seated Buddha statue, introducing the historical context of Sri Lanka's ancient rock monasteries.",
                "आज भी दांबुला एक जीवंत आध्यात्मिक केंद्र है जहाँ श्रीलंकाई श्रद्धालु और विश्व भर के इतिहास प्रेमी बड़ी संख्या में आते हैं। चंपा के वृक्षों और नटखट बंदरों के बीच पत्थर की सीढ़ियों से ऊपर पहुँचने पर पाँच पावन गुफाओं—विशेषकर गुफा 1 (देवराज लेना) और भव्य गुफा 2 (महाराज लेना)—से धूप और कमल पुष्पों की सुगंध आती है। गुफा 2 की छत से एक रहस्यमय प्राकृतिक जलस्रोत की बूँदें सदियों से एक पवित्र पात्र में निरंतर टपकती रहती हैं।\n\n" +
                    "पहाड़ी की तलहटी में विशाल स्वर्ण बुद्ध प्रतिमा और बौद्ध संग्रहालय यात्रियों को प्राचीन शैल-मठों की ऐतिहासिक पृष्ठभूमि से परिचित कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in the early morning or late afternoon when the stone stairway is cool and golden light illuminates the cliffside courtyard.\n" +
                    "• Spend generous time inside Cave 2 (Maharaja Lena)—the largest and grandest cavern containing 56 statues and breathtaking ceiling patterns.\n" +
                    "• Dress modestly covering shoulders and knees, bring socks for walking on warm sunlit stone courtyards, and turn off camera flash inside the caves.\n" +
                    "• Keep food and loose items securely zipped inside bags, as friendly local macaques gather along the hilltop trail.\n" +
                    "• Pause on the upper white terrace to admire panoramic views extending all the way toward distant Sigiriya Rock on clear days.",
                "• सीढ़ियों की ठंडक और सुनहरी रोशनी का आनंद लेने के लिए सुबह जल्दी या शाम के समय यात्रा करें।\n" +
                    "• सबसे बड़ी और भव्य गुफा संख्या 2 (महाराज लेना) को विस्तार से देखें, जहाँ 56 प्रतिमाएँ और अद्भुत छत के भित्तिचित्र हैं।\n" +
                    "• शालीन वस्त्र पहनें, गर्म चबूतरे पर चलने के लिए मोज़े रखें और गुफाओं के भीतर फ्लैश फोटोग्राफी बिल्कुल न करें।\n" +
                    "• रास्ते में मिलने वाले बंदरों के कारण खाने-पीने की वस्तुएँ बैग में सुरक्षित बंद रखें।\n" +
                    "• ऊपरी सफेद चबूतरे से स्वच्छ मौसम में दूर तक फैले जंगलों और सिगिरिया चट्टान के दृश्य का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText(
                "January to April and July to September (clear dry-zone skies)",
                "जनवरी से अप्रैल और जुलाई से सितंबर (स्वच्छ और सुहावना शुष्क मौसम)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Nearest railway stations are Habarana (24 km) or Matale (46 km), both connected from Colombo Fort and Kandy.",
                    "निकटतम रेलवे स्टेशन हबराना (24 किमी) या माताले (46 किमी) हैं, जो कोलंबो फोर्ट और कैंडी से जुड़े हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (130 km, ~3 hours via Kurunegala highway).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (130 किमी, कुरुनेगाला मार्ग से लगभग 3 घंटे)।"
                ),
                bus = LocalizedText(
                    "Dambulla is a major central transport hub with frequent direct buses from Colombo, Kandy, Anuradhapura, and Polonnaruwa.",
                    "दांबुला मध्य श्रीलंका का प्रमुख परिवहन केंद्र है, जहाँ कोलंबो, कैंडी, अनुराधापुरा और पोलोन्नारुवा से निरंतर सीधी बसें आती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sigiriya Rock Fortress (19 km)", "सिगिरिया रॉक किला (19 किमी)"),
                LocalizedText("Ibbankatuwa Megalithic Tombs (5 km)", "इब्बनकातुवा महापाषाण समाधियाँ (5 किमी)"),
                LocalizedText("Popham's Arboretum (4 km)", "पोफाम्स आर्बोरेटम वन उद्यान (4 किमी)"),
                LocalizedText("Minneriya National Park (34 km)", "मिन्नेरिया राष्ट्रीय उद्यान (34 किमी)")
            ),
            latitude = 7.8567,
            longitude = 80.6490,
            rating = 4.8,
            wikiTitle = "Dambulla_cave_temple",
            commonsQuery = "Dambulla cave temple Sri Lanka"
        ),

        // 12. Adam's Peak / Sri Pada
        TouristPlace(
            id = "lk_adams_peak",
            country = Country.SRI_LANKA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Adam's Peak (Sri Pada)", "एडम्स पीक (श्री पाद पर्वत)"),
            region = LocalizedText("Ratnapura & Nuwara Eliya Border, Central Highlands", "रत्नपुरा और नुवारा एलिया सीमा, मध्य पर्वत"),
            tagline = LocalizedText(
                "Sacred 2,243 m conical mountain peak revered by four faiths for its sunrise shadow and holy footprint",
                "चार धर्मों द्वारा पूजित 2,243 मीटर ऊँचा पावन पर्वत शिखर, पवित्र पदचिह्न और सूर्योदय की त्रिकोणीय छाया के लिए विख्यात"
            ),
            overview = LocalizedText(
                "Soaring to a sharp, unmistakable pyramid at 2,243 meters in Sri Lanka's emerald Central Highlands, Sri Pada—widely known as Adam's Peak—is one of the most sacred mountains on earth. Revered simultaneously by Buddhists, Hindus, Muslims, and Christians, its cloud-kissed summit houses a venerable rock impression shaped like a giant footprint inside a tiny hilltop shrine.\n\n" +
                    "The traditional nocturnal pilgrimage up more than 5,500 illuminated stone steps from Nallathanniya village is an unforgettable rite of passage. Beneath crisp starlit skies, grandmothers, young hikers, saffron-robed monks, and travelers from every continent ascend side by side past fluttering prayer flags and steaming roadside tea stalls.\n\n" +
                    "Reaching the summit just before dawn rewards pilgrims with two legendary spectacles: a blazing golden sunrise breaking across rolling seas of valley mist, and the eerie, razor-sharp triangular shadow cast by the mountain across the clouds to the west—known as Ira Sevaya, the 'homage of the sun.'",
                "श्रीलंका के हरे-भरे मध्य पर्वतों में 2,243 मीटर की ऊँचाई पर एक स्पष्ट शंक्वाकार शिखर के रूप में खड़ा 'श्री पाद'—जिसे एडम्स पीक भी कहा जाता है—पृथ्वी के सबसे पावन पर्वतों में से एक है। बौद्ध, हिंदू, मुस्लिम और ईसाई चारों धर्मों द्वारा समान रूप से पूजित इस बादलों से घिरे शिखर के छोटे मंदिर में विशाल पदचिह्न के आकार की पवित्र शिला प्रतिष्ठित है।\n\n" +
                    "नल्लथन्निया गाँव से रोशनी से जगमगाती 5,500 से अधिक पत्थर की सीढ़ियों पर रात्रिकालीन पदयात्रा जीवन का एक अविस्मरणीय आध्यात्मिक अनुभव है। तारों भरे आकाश के नीचे बुजुर्ग श्रद्धालु, युवा पदयात्री, भिक्षु और विदेशी पर्यटक गर्म चाय की दुकानों से गुजरते हुए एक-दूसरे का उत्साह बढ़ाते हुए शिखर की ओर बढ़ते हैं।\n\n" +
                    "भोर से ठीक पहले शिखर पर पहुँचने पर दो अद्भुत चमत्कार दिखाई देते हैं: कोहरे के सागर से उभरता सुनहरा सूर्योदय, और पश्चिम की ओर बादलों पर पड़ती पर्वत की एकदम सीधी त्रिकोणीय छाया—जिसे स्थानीय परंपरा में 'इरा सेवाया' (सूर्य की वंदना) कहा जाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "For over a millennium, Sri Pada has captivated pilgrims, explorers, and chroniclers across the ancient world, including Marco Polo and the renowned fourteenth-century traveler Ibn Battuta, who marveled at the iron chains fixed into the steep rock slopes to guide climbers. In Sinhala Buddhist tradition, the sacred footprint (Sri Pada) was impressed by Gautama Buddha during his third miraculous visit to Sri Lanka.\n\n" +
                    "In Hindu devotion, the peak is revered as Sivanoli Padam Malai—the sacred footprint of Lord Shiva; Islamic and Christian traditions associate the mark with Prophet Adam's first step upon earth after leaving Eden, or with St. Thomas. Ancient kings such as Vijayabahu I and Nissanka Malla constructed rest shelters and endowments along the mountain trails so pilgrims of every background could ascend safely.",
                "एक सहस्राब्दी से भी अधिक समय से श्री पाद ने मार्को पोलो और चौदहवीं सदी के महान यात्री इब्न बतूता सहित विश्व भर के यात्रियों को विस्मित किया है, जिन्होंने खड़ी चट्टानों पर श्रद्धालुओं की सहायता हेतु लगी लोहे की जंजीरों का वर्णन किया था। बौद्ध परंपरा के अनुसार, भगवान गौतम बुद्ध ने श्रीलंका की अपनी तीसरी पावन यात्रा में यहाँ अपने पदचिह्न अंकित किए थे।\n\n" +
                    "हिंदू आस्था में इसे 'शिवनोलि पादम मलै'—भगवान शिव का पावन पदचिह्न—माना जाता है, जबकि इस्लामी और ईसाई परंपराएँ इसे आदम या संत थॉमस से जोड़ती हैं। प्राचीन राजाओं विजयबाहु प्रथम और निशंक मल्ल ने तीर्थयात्रियों की सुविधा हेतु पर्वतीय मार्ग पर विश्रामगृहों का निर्माण कराया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every year from Unduvap Poya (December full moon) through Vesak Poya (May full moon), Sri Pada comes alive for the official pilgrimage season. The entire five-kilometer trail from Nallathanniya glows like a ribbon of stars winding up the mountainside, while tiny wayside tea shacks serve hot sweet Ceylon tea and roti throughout the night. Pilgrims greet ascending and descending strangers with the gentle blessing 'Karunawai!' (May compassion be with you).\n\n" +
                    "At the summit, travelers ring the large temple bell once for each time they have climbed the sacred peak before descending through emerald cloud forests of Peak Wilderness Sanctuary—home to rare orchids, purple-faced langurs, and cascading highland streams.",
                "प्रतिवर्ष दिसंबर की पूर्णिमा (उंडुवाप पोया) से मई की पूर्णिमा (वेसाक पोया) तक श्री पाद का आधिकारिक तीर्थ सीजन चलता है। नल्लथन्निया से पूरे पाँच किलोमीटर का सीढ़ीदार मार्ग रात भर बिजली की रोशनी से तारों की लड़ी जैसा जगमगाता रहता है, और रास्ते की छोटी दुकानें रात भर गर्म सीलोन चाय व रोटी परोसती हैं। यात्री एक-दूसरे का अभिवादन 'करुणावाई!' (आप पर करुणा बनी रहे) कहकर करते हैं।\n\n" +
                    "शिखर पर श्रद्धालु अपनी चढ़ाई की संख्या के अनुसार विशाल मंदिर का घंटा बजाते हैं और प्रातःकाल 'पीक वाइल्डरनेस अभयारण्य' के हरे-भरे मेघ-वनों व झरनों के बीच से नीचे उतरते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Start your climb from Nallathanniya around 2:00 AM during pilgrimage season to reach the summit comfortably before sunrise.\n" +
                    "• Pack warm fleece layers, a windproof jacket, and a wool cap—summit temperatures before dawn can drop near 8–10°C with brisk mountain winds.\n" +
                    "• Wear cushioned trail shoes, carry a lightweight headlamp (especially outside peak season), and pace yourself steadily up the ~5,500 steps.\n" +
                    "• Keep your eyes toward the western horizon right after sunrise to witness the iconic sharp triangular shadow of Adam's Peak floating over the valley clouds.\n" +
                    "• Respect the sacred atmosphere at the summit shrine, remove footwear inside the sanctum, and carry all litter back down.",
                "• सूर्योदय से पहले आराम से शिखर पर पहुँचने के लिए तीर्थ सीजन के दौरान नल्लथन्निया से लगभग तड़के 2 बजे चढ़ाई शुरू करें।\n" +
                    "• गर्म जैकेट, फ्लीस लेयर और ऊनी टोपी अवश्य रखें—भोर से पहले शिखर पर तेज हवा के साथ तापमान 8–10°C तक गिर जाता है।\n" +
                    "• लगभग 5,500 सीढ़ियों के लिए आरामदायक ग्रिप वाले जूते पहनें, हल्की टॉर्च रखें और संतुलित गति से चढ़ाई करें।\n" +
                    "• सूर्योदय के तुरंत बाद पश्चिमी क्षितिज की ओर देखना न भूलें, जहाँ बादलों पर पर्वत की अद्भुत त्रिकोणीय छाया बनती है।\n" +
                    "• शिखर मंदिर की पवित्रता का सम्मान करें, गर्भगृह में जूते उतारें और अपने साथ लाया कोई भी कचरा पहाड़ पर न छोड़ें।"
            ),
            bestTimeToVisit = LocalizedText(
                "December to May (official lit pilgrimage season with clear highland dawns)",
                "दिसंबर से मई (रोशनी से सजा आधिकारिक तीर्थ सीजन और साफ पर्वतीय सूर्योदय)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Take the iconic highland train from Colombo Fort or Kandy to Hatton Railway Station (33 km from Nallathanniya trailhead).",
                    "कोलंबो फोर्ट या कैंडी से प्रसिद्ध पर्वतीय ट्रेन द्वारा हैटन रेलवे स्टेशन (नल्लथन्निया आधार से 33 किमी) पहुँचें।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (155 km, ~4.5 hours via Kitulgala and Maskeliya).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (155 किमी, कितुलगाला व मस्केलिया होकर लगभग 4.5 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent local buses and vans link Hatton and Maskeliya directly to Nallathanniya (Dalhousie) base village.",
                    "हैटन और मस्केलिया से नल्लथन्निया (डलहौजी) आधार गाँव तक नियमित स्थानीय बसें और वाहन चलते हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Castlereagh Reservoir & Tea Estates (20 km)", "कासलरी जलाशय और चाय बागान (20 किमी)"),
                LocalizedText("Laxapana Falls (24 km)", "लक्षपाना जलप्रपात (24 किमी)"),
                LocalizedText("Devon & St. Clair's Waterfalls (40 km)", "डेवोन और सेंट क्लेयर्स जलप्रपात (40 किमी)"),
                LocalizedText("Nuwara Eliya Highlands (68 km)", "नुवारा एलिया हिल स्टेशन (68 किमी)")
            ),
            latitude = 6.8096,
            longitude = 80.4994,
            rating = 4.9,
            wikiTitle = "Adam's_Peak",
            commonsQuery = "Adam's Peak Sri Pada Sri Lanka sunrise"
        ),

        // 13. Yala National Park
        TouristPlace(
            id = "lk_yala_park",
            country = Country.SRI_LANKA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Yala National Park", "याला राष्ट्रीय उद्यान"),
            region = LocalizedText("Hambantota & Monaragala, Southeast Coast", "हंबनटोटा और मोनारागाला, दक्षिण-पूर्वी तट"),
            tagline = LocalizedText(
                "World-famous coastal wilderness renowned for the highest density of wild leopards on earth",
                "पृथ्वी पर जंगली तेंदुओं के सर्वाधिक घनत्व के लिए विश्व-प्रसिद्ध तटीय वन्यजीव उद्यान"
            ),
            overview = LocalizedText(
                "Spanning nearly 979 square kilometers of dry monsoon forest, golden grasslands, brackish coastal lagoons, and windswept Indian Ocean sand dunes, Yala National Park is Sri Lanka's flagship wildlife sanctuary. Located in the island's sun-baked southeast, Yala is globally celebrated for harboring one of the highest concentrations of the elusive Sri Lankan leopard (Panthera pardus kotiya) anywhere on the planet.\n\n" +
                    "Every safari drive through Yala's dramatic landscape feels cinematic: monumental granite outcrops rise from thorn scrub where leopards lounge effortlessly in early morning sun, herds of wild Asian elephants bathe in lotus-dotted waterholes, and shaggy Sri Lankan sloth bears forage along palu-fruit trees. Along the wild beaches and shimmering lagoons, spotted deer, mugger crocodiles, painted storks, and vibrant peacocks create an extraordinary living tapestry.\n\n" +
                    "Blending thrilling big-cat tracking with untamed coastal beauty and ancient monastic ruins tucked inside the jungle, Yala offers one of Asia's ultimate wilderness safaris.",
                "लगभग 979 वर्ग किलोमीटर में फैला शुष्क मानसूनी वन, सुनहरे घास के मैदान, तटीय लगून और हिंद महासागर के जंगली रेतीले टीलों से सजा 'याला राष्ट्रीय उद्यान' श्रीलंका का सबसे प्रमुख वन्यजीव अभयारण्य है। द्वीप के दक्षिण-पूर्वी हिस्से में स्थित याला विश्व भर में दुर्लभ श्रीलंकाई तेंदुए (पैंथेरा पार्डस कोटिया) के सर्वाधिक प्राकृतिक घनत्व के लिए विख्यात है।\n\n" +
                    "याला की सफारी किसी रोमांचक वन्यजीव वृत्तचित्र जैसी प्रतीत होती है: विशाल ग्रेनाइट चट्टानों पर सुबह की धूप सेंकते तेंदुए, कमल के सरोवरों में स्नान करते जंगली एशियाई हाथियों के झुंड और जंगली फलों की खोज में घूमते स्लॉथ भालू यहाँ के प्रमुख आकर्षण हैं। जंगली समुद्र तट और शांत झीलों के किनारे चीतल हिरण, मगरमच्छ, सारस और नाचते हुए मोर प्रकृति का अद्भुत दृश्य रचते हैं।\n\n" +
                    "रोमांचक वन्यजीव दर्शन, अछूती तटीय सुंदरता और जंगल के भीतर छिपे प्राचीन मठ अवशेषों का संगम याला को एशिया की सर्वश्रेष्ठ जंगल सफारियों में शामिल करता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Long before becoming a wildlife reserve, the Yala region flourished as the prosperous ancient Kingdom of Ruhuna, evidenced by the sacred hilltop monastery of Sithulpawwa (dating to the second century BCE) and ancient irrigation tanks scattered deep within the forest. After centuries of political shifts, dense jungle reclaimed the old farmlands and reservoirs, creating an ideal sanctuary for wildlife.\n\n" +
                    "In 1900, British colonial conservationists designated Yala as a protected Wildlife Sanctuary to halt uncontrolled hunting, and on 25 February 1938 it was officially proclaimed one of Sri Lanka's very first two National Parks alongside Wilpattu. Over decades of protection, Yala's leopards evolved unusually bold daytime behavior because they face no competition from lions or tigers on the island.",
                "वन्यजीव अभयारण्य बनने से सदियों पहले याला क्षेत्र समृद्ध प्राचीन 'रुहुना साम्राज्य' का हिस्सा था, जिसके साक्ष्य जंगल के भीतर स्थित दूसरी शताब्दी ईसा पूर्व के पावन पहाड़ी मठ 'सिथुलपव्वा' और प्राचीन सिंचाई तालाबों में मिलते हैं। सदियों बाद कृषि भूमि पर घना जंगल फैल जाने से यह क्षेत्र वन्यजीवों के लिए आदर्श आश्रय बन गया।\n\n" +
                    "सन 1900 में अनियंत्रित शिकार को रोकने के लिए इसे संरक्षित अभयारण्य घोषित किया गया और 25 फरवरी 1938 को इसे विल्पट्टु के साथ श्रीलंका के पहले दो राष्ट्रीय उद्यानों में शामिल किया गया। द्वीप पर शेर या बाघ जैसे प्रतिस्पर्धी न होने के कारण याला के तेंदुए दिन के उजाले में भी निर्भीक विचरण करते हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Yala is divided into five blocks—with Block 1 (Ruhuna) renowned for leopard territories and Block 5 plus neighboring Lunugamvehera offering quieter, crowd-free wilderness tracks. Experienced local tracker-guides from gateway town Tissamaharama read fresh pugmarks in sandy trails and interpret alarm calls of langurs and spotted deer to locate big cats ethically.\n\n" +
                    "Beyond wildlife, Yala's deep spiritual footprint endures at Sithulpawwa Rock Temple inside the buffer zone and nearby Kataragama, a sacred multi-faith pilgrimage town along the Menik Ganga river.",
                "आज याला को पाँच खंडों (ब्लॉक) में विभाजित किया गया है—जहाँ ब्लॉक 1 तेंदुओं के दर्शन के लिए सर्वाधिक प्रसिद्ध है, वहीं ब्लॉक 5 और पास का लुनुगमवेहेरा शांत व कम भीड़ वाले वन्यजीव मार्ग प्रदान करते हैं। निकटवर्ती तिस्सामहारामा नगर के अनुभवी स्थानीय ट्रैकर-गाइड रेतीली पगडंडियों पर पंजों के निशान और हिरण-लंगूर की चेतावनी आवाज़ों से वन्यजीवों का पता लगाते हैं।\n\n" +
                    "वन्यजीवों के साथ ही बफर क्षेत्र में स्थित प्राचीन सिथुलपव्वा रॉक मंदिर और पास का बहुधार्मिक तीर्थ 'कतारागामा' इस इलाके को गहरी सांस्कृतिक पहचान देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book an early-morning dawn safari—leopards, elephants, and sloth bears are most active in cool golden morning light.\n" +
                    "• Consider exploring quieter Block 5 or northern sectors if you prefer uncrowded trails alongside classic Block 1 sightings.\n" +
                    "• Wear earthy neutral colors (olive, khaki, beige), carry binoculars, dust protection, and a zoom lens for respectful wildlife photography.\n" +
                    "• Always choose responsible jeep operators who maintain safe distances, keep engines quiet near animals, and avoid blocking wildlife crossings.\n" +
                    "• Combine your safari with a serene sunset by Tissamaharama's ancient Tissa Wewa reservoir surrounded by giant rain trees.",
                "• तेंदुए, हाथी और स्लॉथ भालू की सर्वाधिक सक्रियता देखने के लिए सुबह तड़के की सफारी चुनें।\n" +
                    "• यदि आप कम भीड़ वाले शांत जंगल मार्ग पसंद करते हैं, तो प्रसिद्ध ब्लॉक 1 के साथ ब्लॉक 5 की सैर पर भी विचार करें।\n" +
                    "• सफारी के दौरान हल्के प्राकृतिक रंग (खाकी, ऑलिव, बेज) के कपड़े पहनें तथा दूरबीन, धूल से बचाव व ज़ूम कैमरा साथ रखें।\n" +
                    "• सदैव जिम्मेदार सफारी संचालक चुनें जो जानवरों से सुरक्षित दूरी रखें और जंगल में शांति बनाए रखें।\n" +
                    "• सफारी के बाद तिस्सामहारामा की प्राचीन 'तिस्सा वेवा' झील के किनारे विशाल वृक्षों के नीचे शांत सूर्यास्त का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText(
                "February to July (dry waterholes bring leopards, bears, and elephants into open view)",
                "फरवरी से जुलाई (शुष्क मौसम में जल स्रोतों के पास तेंदुए, भालू और हाथी आसानी से दिखाई देते हैं)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Southern Coastal Railway runs from Colombo Fort to Beliatta Station (75 km from Tissamaharama gateway).",
                    "कोलंबो फोर्ट से दक्षिणी तटीय रेलवे द्वारा बेलियाट्टा स्टेशन (तिस्सामहारामा से 75 किमी) पहुँचें।"
                ),
                flight = LocalizedText(
                    "Mattala Rajapaksa International Airport (38 km) or Bandaranaike International Airport, Colombo (265 km via Southern Expressway).",
                    "मट्टाला राजपक्षे अंतरराष्ट्रीय हवाई अड्डा (38 किमी) या कोलंबो बंडारनायके हवाई अड्डा (दक्षिणी एक्सप्रेसवे से 265 किमी)।"
                ),
                bus = LocalizedText(
                    "Direct expressway buses run from Colombo Makumbura Center to Tissamaharama and Kataragama, the primary safari gateways for Yala.",
                    "कोलंबो मकुंबुरा केंद्र से याला के प्रमुख प्रवेश द्वार तिस्सामहारामा और कतारागामा के लिए सीधी एक्सप्रेसवे बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tissa Wewa Ancient Lake (18 km)", "तिस्सा वेवा प्राचीन झील (18 किमी)"),
                LocalizedText("Sithulpawwa Rock Monastery (22 km)", "सिथुलपव्वा रॉक मठ (22 किमी)"),
                LocalizedText("Kataragama Sacred Temple Town (25 km)", "कतारागामा पावन तीर्थ नगर (25 किमी)"),
                LocalizedText("Bundala Bird Sanctuary (28 km)", "बुंडाला पक्षी अभयारण्य (28 किमी)")
            ),
            latitude = 6.3728,
            longitude = 81.5169,
            rating = 4.8,
            wikiTitle = "Yala_National_Park",
            commonsQuery = "Yala National Park leopard elephant Sri Lanka"
        ),

        // 14. Udawalawe National Park
        TouristPlace(
            id = "lk_udawalawe_park",
            country = Country.SRI_LANKA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Udawalawe National Park", "उदावलावे राष्ट्रीय उद्यान"),
            region = LocalizedText("Ratnapura & Monaragala Border, Southern Highlands", "रत्नपुरा और मोनारागाला सीमा, दक्षिणी पठार"),
            tagline = LocalizedText(
                "Sunlit African-savanna style reserve famed for guaranteed close sightings of wild elephant herds",
                "जंगली हाथियों के विशाल झुंडों के सुनिश्चित और नजदीकी दर्शन के लिए प्रसिद्ध सवाना-सदृश राष्ट्रीय उद्यान"
            ),
            overview = LocalizedText(
                "Set across 308 square kilometers of open sunlit grasslands, weathered teak woods, and shimmering lake shores along the Walawe River, Udawalawe National Park is unrivaled in Asia for reliable, heartwarming sightings of wild Asian elephants. Framed dramatically to the north by the soaring blue escarpment of Sri Lanka's Central Highlands, the park's open terrain gives visitors crystal-clear panoramas reminiscent of East Africa's classic savannas.\n\n" +
                    "Home to an estimated 600 to 700 wild elephants, Udawalawe allows travelers to watch matriarchal herds with playful calves dusting themselves in golden soil, splashing along the vast Udawalawe Reservoir, and grazing peacefully beside water buffalo, sambar deer, and golden jackals.\n\n" +
                    "Equally beloved is the nearby Udawalawe Elephant Transit Home (Ath Athuru Sevana), a world-acclaimed conservation sanctuary that rehabilitates orphaned baby elephants before returning them to freedom in the wild.",
                "वलावे नदी के किनारे 308 वर्ग किलोमीटर में फैले खुले धूप भरे घास के मैदानों, सागौन के वनों और झिलमिलाते जलाशय से घिरा 'उदावलावे राष्ट्रीय उद्यान' जंगली एशियाई हाथियों के सुनिश्चित और आत्मीय दर्शन के लिए पूरे एशिया में अद्वितीय है। उत्तर में मध्य पर्वतीय श्रृंखला की नीली पृष्ठभूमि के कारण यहाँ का खुला भूभाग पूर्वी अफ्रीका के प्रसिद्ध सवाना मैदानों की अनुभूति कराता है।\n\n" +
                    "लगभग 600 से 700 जंगली हाथियों के इस सुरक्षित आवास में पर्यटक मादा हाथियों के झुंड और नटखट शावकों को सुनहरी मिट्टी से खेलते, उदावलावे जलाशय में अठखेलियाँ करते और जंगली भैंसों, सांभर हिरण व सुनहरे सियार के साथ शांत भाव से चरते देख सकते हैं।\n\n" +
                    "उद्यान के पास ही स्थित 'उदावलावे एलीफेंट ट्रांजिट होम' विश्व स्तर पर प्रशंसित संरक्षण केंद्र है, जहाँ अनाथ नन्हे हाथियों का पालन-पोषण कर उन्हें पुनः स्वतंत्र जंगल में छोड़ा जाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Udawalawe National Park was formally established on 30 June 1972 with a clear ecological mission: to provide a permanent protected sanctuary for wild elephants and wildlife displaced by the construction of the massive Udawalawe Reservoir across the Walawe River, while safeguarding the reservoir's vital catchment basin.\n\n" +
                    "Before its declaration, much of the lowland had been cleared for shifting cultivation; once protected, sweeping tall mana grasses flourished across the open plains—creating an extraordinary natural buffet that rapidly attracted one of Sri Lanka's healthiest elephant populations. In 1995, Sri Lanka's Department of Wildlife Conservation opened the pioneering Elephant Transit Home on the park's border, setting an international benchmark for ethical wildlife rehabilitation without chaining or riding.",
                "उदावलावे राष्ट्रीय उद्यान की स्थापना 30 जून 1972 को एक स्पष्ट पारिस्थितिक उद्देश्य के साथ की गई थी: वलावे नदी पर विशाल उदावलावे जलाशय के निर्माण से विस्थापित जंगली हाथियों व वन्यजीवों को स्थायी सुरक्षित आवास प्रदान करना और जलाशय के जलग्रहण क्षेत्र की रक्षा करना।\n\n" +
                    "संरक्षण के बाद यहाँ के खुले मैदानों में लंबी 'माना' घास लहलहा उठी, जिसने श्रीलंका की सबसे स्वस्थ हाथी आबादी को आकर्षित किया। 1995 में वन्यजीव संरक्षण विभाग ने उद्यान की सीमा पर 'एलीफेंट ट्रांजिट होम' की स्थापना की, जो बिना जंजीर या सवारी के नैतिक वन्यजीव पुनर्वास का अंतरराष्ट्रीय आदर्श बन गया है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Udawalawe is cherished by families, wildlife photographers, and birdwatchers for its unhurried, peaceful safari experience—far less congested than Yala yet overflowing with wildlife. Alongside elephants, keen observers regularly spot crested serpent eagles, changeable hawk-eagles, Malabar pied hornbills, colorful green bee-eaters, mugger crocodiles, and occasionally the shy Sri Lankan leopard or jungle cat.\n\n" +
                    "The neighboring rural community produces famously rich curd (meekiri) served with palm treacle (kithul pani), and eco-lodges along the Walawe River host nature walks celebrating local rural hospitality.",
                "आज उदावलावे परिवारों, वन्यजीव फोटोग्राफरों और पक्षी प्रेमियों का पसंदीदा स्थल है, क्योंकि यहाँ याला की तुलना में कम भीड़ के बीच शांत और समृद्ध सफारी अनुभव मिलता है। हाथियों के अलावा यहाँ क्रेस्टेड सर्पेंट ईगल, मालाबार पाइड हॉर्नबिल, रंगीन बी-ईटर, मगरमच्छ और कभी-कभी दुर्लभ तेंदुए या जंगली बिल्ली के दर्शन भी होते हैं।\n\n" +
                    "आसपास के ग्रामीण समुदाय का पारंपरिक मटके वाला दही ('मीकिरी') और किथुल ताड़ का गुड़ ('किथुल पानी') पूरे क्षेत्र में विशेष रूप से प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take an early-morning or late-afternoon jeep safari when elephants gather around the reservoir rim and open grassy flats.\n" +
                    "• Visit the Udawalawe Elephant Transit Home viewing platform to watch rescued orphaned calves being bottle-fed from a respectful distance.\n" +
                    "• Bring binoculars—Udawalawe's open dead-tree snags along the lake make it a paradise for spotting eagles, hornbills, and waterbirds.\n" +
                    "• Taste freshly set clay-pot buffalo curd drizzled with sweet kithul palm syrup at a local roadside stall after your safari.\n" +
                    "• Wear breathable cotton clothing, sun protection, and keep cameras ready from the moment you cross the park gate.",
                "• हाथियों को जलाशय के किनारे और खुले घास के मैदानों में देखने के लिए सुबह या दोपहर बाद की जीप सफारी चुनें।\n" +
                    "• उदावलावे एलीफेंट ट्रांजिट होम के व्यूइंग प्लेटफॉर्म से सुरक्षित दूरी पर अनाथ नन्हे हाथियों को दूध पीते हुए अवश्य देखें।\n" +
                    "• दूरबीन साथ रखें—जलाशय के किनारे सूखे पेड़ों पर बैठे ईगल, हॉर्नबिल और अनेक जलपक्षी अद्भुत नजारा बनाते हैं।\n" +
                    "• सफारी के बाद स्थानीय मिट्टी के बर्तन का ताज़ा दही और मीठा किथुल सिरप चखना न भूलें।\n" +
                    "• हल्के सूती कपड़े व धूप से बचाव रखें और उद्यान में प्रवेश करते ही कैमरा तैयार रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "Year-round wildlife sightings (May to September offers peak herds around the reservoir)",
                "पूरे वर्ष उत्कृष्ट वन्यजीव दर्शन (मई से सितंबर जलाशय के पास सर्वाधिक हाथी झुंड)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Nearest railheads are Ella in the hill country (98 km) or Beliatta on the south coast (62 km).",
                    "निकटतम रेलवे स्टेशन पर्वतीय क्षेत्र में एला (98 किमी) या दक्षिणी तट पर बेलियाट्टा (62 किमी) हैं।"
                ),
                flight = LocalizedText(
                    "Mattala Rajapaksa International Airport (55 km) or Bandaranaike International Airport, Colombo (175 km).",
                    "मट्टाला राजपक्षे अंतरराष्ट्रीय हवाई अड्डा (55 किमी) या कोलंबो बंडारनायके अंतरराष्ट्रीय हवाई अड्डा (175 किमी)।"
                ),
                bus = LocalizedText(
                    "Direct buses from Colombo, Ratnapura, and Matara reach Embilipitiya or Udawalawe Junction, minutes from the park gate.",
                    "कोलंबो, रत्नपुरा और मातारा से एम्बिलिपिटिया या उदावलावे जंक्शन तक सीधी बसें चलती हैं, जो उद्यान के द्वार से कुछ ही मिनट दूर है।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Elephant Transit Home (5 km)", "एलीफेंट ट्रांजिट होम (5 किमी)"),
                LocalizedText("Udawalawe Reservoir Dam (3 km)", "उदावलावे जलाशय बाँध (3 किमी)"),
                LocalizedText("Sankapala Ancient Cave Temple (16 km)", "संकपाला प्राचीन गुफा मंदिर (16 किमी)"),
                LocalizedText("Madunagala Hot Water Springs (36 km)", "मदुनागाला गर्म जल स्रोत (36 किमी)")
            ),
            latitude = 6.4746,
            longitude = 80.8987,
            rating = 4.8,
            wikiTitle = "Udawalawe_National_Park",
            commonsQuery = "Udawalawe National Park elephants Sri Lanka"
        ),

        // 15. Ella & Nine Arches Bridge
        TouristPlace(
            id = "lk_ella_nine_arches",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Ella & Nine Arches Bridge", "एला और नाइन आर्च ब्रिज"),
            region = LocalizedText("Badulla District, Uva Province", "बदुल्ला जिला, उवा प्रांत"),
            tagline = LocalizedText(
                "Emerald highland village famed for its stone viaduct in the clouds, misty tea trails, and Ella Gap",
                "बादलों के बीच पत्थर के नौ-मेहराब वाले पुल, हरे चाय बागानों और एला गैप के लिए मशहूर पर्वतीय नगर"
            ),
            overview = LocalizedText(
                "Cradled at 1,041 meters amidst velvety green tea estates, cloud-wreathed mountain ridges, and echoing waterfalls, Ella is Sri Lanka's most enchanting hill-country retreat. Positioned right at the dramatic break in the southern mountain wall known as Ella Gap, the breezy village opens onto sweeping views across distant plains stretching all the way toward the southern coast on clear mornings.\n\n" +
                    "Ella's undisputed architectural jewel is the iconic Nine Arches Bridge (Ahas Namaye Palama, 'Bridge in the Sky'), a graceful nine-span stone-and-brick railway viaduct curving smoothly through dense jungle and terraced tea slopes between Ella and Demodara stations. Watching a bright blue highland train chug slowly across its mossy arches amidst swirling mountain mist is one of the most celebrated travel moments in all of Asia.\n\n" +
                    "Paired with exhilarating ridge hikes up Little Adam's Peak and Ella Rock, Ella captivates hikers, photographers, and slow travelers seeking crisp highland air and boundless greenery.",
                "1,041 मीटर की ऊँचाई पर मखमली हरे चाय बागानों, बादलों से लिपटी पर्वत चोटियों और गूँजते झरनों के बीच बसा 'एला' श्रीलंका का सबसे मनमोहक हिल स्टेशन है। दक्षिणी पर्वतीय दीवार के प्रसिद्ध कटाव 'एला गैप' पर स्थित इस हवादार गाँव से स्वच्छ सुबहों में दूर-दूर तक फैले मैदानों का अद्भुत नजारा दिखाई देता है।\n\n" +
                    "एला का सबसे प्रसिद्ध स्थापत्य रत्न है 'नाइन आर्च ब्रिज' (आहस नमाये पलामा—अर्थात 'आकाश का पुल'), जो एला और देमोदारा स्टेशनों के बीच घने जंगल व चाय के ढलानों के बीच पत्थर और ईंट से बना नौ मेहराबों वाला सुंदर रेलवे पुल है। पहाड़ी धुंध के बीच इस पुल से धीमे-धीमे गुजरती नीली पहाड़ी ट्रेन को देखना एशिया के सबसे यादगार यात्रा अनुभवों में से एक है।\n\n" +
                    "लिटिल एडम्स पीक और एला रॉक की रोमांचक पर्वतीय पैदल यात्राओं के साथ एला हर प्रकृति प्रेमी और फोटोग्राफर का मन मोह लेता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Ella's dramatic cliffs and caves carry deep echoes of Sri Lankan Ramayana folklore—Ravana Cave perched high above the valley is linked in legend to King Ravana, while its ancient rock shelters have also yielded prehistoric human remains dating back more than 25,000 years.\n\n" +
                    "During the British colonial tea era in the early twentieth century, engineers extended the scenic Up-Country Railway Line through rugged Uva mountains to transport prized Ceylon tea to Colombo. Completed around 1921 under the inspired supervision of master Sri Lankan builder P. K. Appuhami, the Nine Arches Bridge was constructed entirely of solid stone, brick, and cement without a single piece of steel—after World War I diverted steel shipments elsewhere—creating a timeless marvel of local masonry.",
                "एला की खड़ी चट्टानों और गुफाओं में रामायण कालीन लोककथाओं की गूँज सुनाई देती है—घाटी के ऊपर स्थित 'रावण गुफा' को लोकमान्यता में राजा रावण से जोड़ा जाता है, जबकि पुरातत्व खोजों में यहाँ 25,000 वर्ष से अधिक पुराने प्रागैतिहासिक मानव अवशेष भी मिले हैं।\n\n" +
                    "बीसवीं सदी के प्रारंभ में ब्रिटिश चाय काल के दौरान प्रसिद्ध सीलोन चाय को कोलंबो पहुँचाने हेतु इस कठिन पहाड़ी क्षेत्र में रेलवे लाइन बिछाई गई। प्रथम विश्व युद्ध के कारण इस्पात की कमी हो जाने पर श्रीलंकाई महाशिल्पी पी.के. अप्पुहामी के नेतृत्व में लगभग 1921 में बिना एक भी लोहे या स्टील के टुकड़े के, केवल पत्थर, ईंट और सीमेंट से 'नाइन आर्च ब्रिज' का चमत्कारी निर्माण किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Ella balances authentic highland tea-estate life with a warm, welcoming mountain-town culture. Early risers trek through neatly manicured tea plucking rows to watch sunrise ignite Little Adam's Peak, while afternoon hikers relax at breezy hillside cafés overlooking Ella Gap with fresh Uva black tea, spicy Sri Lankan curry spreads, and homemade coconut pancakes.\n\n" +
                    "Down along the railway line, tea pluckers wave from steep slopes, artisanal tea factories such as Halpewatte offer aromatic tastings, and the legendary Kandy-to-Ella rail journey remains celebrated worldwide as one of the most scenic train rides on earth.",
                "आज एला पारंपरिक पर्वतीय चाय-बागान जीवन और आत्मीय पर्यटन संस्कृति का बेहतरीन संतुलन प्रस्तुत करता है। सुबह-सवेरे यात्री हरी-भरी चाय की पगडंडियों से होते हुए लिटिल एडम्स पीक पर सूर्योदय देखते हैं, जबकि दोपहर में एला गैप की ओर खुले पहाड़ी कैफे में ताज़ी उवा ब्लैक टी और स्वादिष्ट श्रीलंकाई व्यंजनों का आनंद लेते हैं।\n\n" +
                    "रेलवे ट्रैक के पास ढलानों पर चाय तोड़ते श्रमिक, हाल्पेवत्ता जैसी चाय फैक्ट्रियों में ताज़ी चाय का स्वाद, और कैंडी से एला तक की प्रसिद्ध रेल यात्रा इसे दुनिया के सबसे रमणीय पर्वतीय अनुभवों में शामिल करती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive at Nine Arches Bridge early in the morning for misty golden light and quiet views before watching a scenic blue train cross.\n" +
                    "• Hike Little Adam's Peak (an easy-to-moderate 45-minute climb through tea gardens) for sweeping views of Ella Rock across the valley.\n" +
                    "• Challenge yourself with a morning guided walk up Ella Rock via the scenic railway track and eucalyptus woods.\n" +
                    "• Experience the legendary Kandy/Nanu Oya-to-Ella train journey for unforgettable cloud-forest and viaduct views.\n" +
                    "• Pack a light rain jacket and sturdy walking shoes—afternoon highland showers arrive swiftly and make the hills glow emerald.",
                "• कोहरे भरी सुनहरी रोशनी में शांति से नाइन आर्च ब्रिज देखने और नीली ट्रेन के गुजरने का दृश्य निहारने सुबह जल्दी पहुँचें।\n" +
                    "• चाय बागानों से होकर लिटिल एडम्स पीक की आसान 45 मिनट की चढ़ाई करें, जहाँ से एला रॉक और घाटी का भव्य नजारा दिखता है।\n" +
                    "• अधिक रोमांच के लिए सुबह के समय रेलवे ट्रैक और यूकेलिप्टस के जंगलों से होते हुए एला रॉक का ट्रेक करें।\n" +
                    "• विश्वप्रसिद्ध कैंडी/नानू ओया से एला तक की पर्वतीय रेल यात्रा का अनुभव अवश्य लें।\n" +
                    "• पहाड़ों में अचानक होने वाली फुहारों के लिए हल्का रेनकोट और अच्छी पकड़ वाले जूते साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "January to May (crisp clear mornings and bright emerald hill views)",
                "जनवरी से मई (स्वच्छ खुशनुमा सुबह और हरे-भरे पर्वतों के स्पष्ट दृश्य)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Take the iconic Main Line highland train directly from Colombo Fort, Kandy, or Nanu Oya (Nuwara Eliya) to Ella Railway Station.",
                    "कोलंबो फोर्ट, कैंडी या नानू ओया (नुवारा एलिया) से सीधी प्रसिद्ध पर्वतीय ट्रेन द्वारा एला रेलवे स्टेशन पहुँचें।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (210 km, ~5.5 hours) or Mattala Airport (85 km via Wellawaya).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (210 किमी) या मट्टाला हवाई अड्डा (वेल्लावाया होकर 85 किमी)।"
                ),
                bus = LocalizedText(
                    "Direct mountain buses connect Bandarawela, Badulla, Kandy, and Wellawaya (linking easily to the southern coast) to Ella.",
                    "बंदारावेला, बदुल्ला, कैंडी और वेल्लावाया से एला के लिए नियमित पर्वतीय बसें उपलब्ध हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Little Adam's Peak (2.5 km)", "लिटिल एडम्स पीक (2.5 किमी)"),
                LocalizedText("Ella Rock Trail (4 km)", "एला रॉक ट्रेल (4 किमी)"),
                LocalizedText("Ravana Falls (6 km)", "रावण जलप्रपात (6 किमी)"),
                LocalizedText("Lipton's Seat, Haputale (27 km)", "लिप्टन्स सीट, हापुताले (27 किमी)")
            ),
            latitude = 6.8667,
            longitude = 81.0466,
            rating = 4.9,
            wikiTitle = "Ella,_Sri_Lanka",
            commonsQuery = "Ella Nine Arches Bridge Sri Lanka"
        ),

        // 16. Nuwara Eliya Tea Highlands
        TouristPlace(
            id = "lk_nuwara_eliya",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Nuwara Eliya Tea Highlands", "नुवारा एलिया चाय पर्वतीय क्षेत्र"),
            region = LocalizedText("Nuwara Eliya District, Central Province", "नुवारा एलिया जिला, मध्य प्रांत"),
            tagline = LocalizedText(
                "Cool mist-draped 'Little England' of emerald Ceylon tea estates, Lake Gregory, and rose gardens",
                "हरे सीलोन चाय बागानों, लेक ग्रेगरी और गुलाब उद्यानों से सजा शीतल पर्वतीय नगर 'लिटिल इंग्लैंड'"
            ),
            overview = LocalizedText(
                "Nestled in a high mountain bowl at 1,868 meters beneath Sri Lanka's tallest peak Pidurutalagala, Nuwara Eliya—meaning 'City of Light'—is the island's highest and coolest hill station. Surrounded by rolling emerald carpets of world-famous Ceylon tea plantations, cascading silver waterfalls, and fragrant eucalyptus groves, the town offers a refreshing alpine escape from tropical lowland warmth.\n\n" +
                    "Often affectionately nicknamed 'Little England', Nuwara Eliya charms visitors with red-brick Victorian post offices, timber-framed colonial bungalows with manicured rose gardens, a historic highland golf club, and the serene expanse of Lake Gregory shimmering beneath drifting mountain clouds.\n\n" +
                    "Just beyond the town lie two of Sri Lanka's greatest highland wonders: the lush Hakgala Botanical Gardens and the misty cloud-forest plateau of Horton Plains National Park, culminating in the dizzying 880-meter precipice of World's End.",
                "श्रीलंका की सर्वोच्च चोटी पिदुरुतलागाला की तलहटी में 1,868 मीटर की ऊँचाई पर बसा 'नुवारा एलिया'—जिसका अर्थ 'प्रकाश की नगरी' है—द्वीप का सबसे ऊँचा और शीतल हिल स्टेशन है। विश्वप्रसिद्ध सीलोन चाय के लहलहाते हरे बागानों, चाँदी से चमकते झरनों और सुगंधित यूकेलिप्टस के पेड़ों से घिरा यह नगर तटीय गर्मी से बेहद सुखद राहत देता है।\n\n" +
                    "अपनी औपनिवेशिक शैली के कारण 'लिटिल इंग्लैंड' कहलाने वाला नुवारा एलिया लाल ईंट के विक्टोरियन डाकघर, गुलाब के बगीचों वाले सुंदर बंगलों, ऐतिहासिक गोल्फ क्लब और बादलों के नीचे झिलमिलाती 'लेक ग्रेगरी' के लिए जाना जाता है।\n\n" +
                    "नगर से थोड़ी ही दूरी पर हक्गाला बॉटैनिकल गार्डन और हॉर्टन प्लेन्स राष्ट्रीय उद्यान के रहस्यमयी मेघ-वन स्थित हैं, जहाँ 880 मीटर गहरी खड़ी खाई वाला प्रसिद्ध 'वर्ल्ड्स एंड' व्यूपॉइंट यात्रियों को रोमांचित कर देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "In ancient Sinhala history and Ramayana lore, the high plateau around Hakgala and Sita Eliya was associated with the sacred Ashok Vatika garden and the venerable Seetha Amman Temple beside a mountain brook. For centuries, the lofty valley remained a serene, thinly populated wilderness of montane forests until 1819, when British explorer John Davy documented its crisp climate.\n\n" +
                    "In 1846, British pioneer Samuel Baker established a European-style mountain settlement, introducing temperate vegetables, strawberries, and roses. When tea cultivation flourished across the high slopes in the late nineteenth century, Scottish and English planters built historic factories like Pedro and Damro, transforming Nuwara Eliya into the celebrated capital of high-grown Ceylon tea.",
                "प्राचीन लोकमान्यता और रामायण परंपरा में हक्गाला और सीता एलिया के इस पर्वतीय क्षेत्र को पावन अशोक वाटिका से जोड़ा जाता है, जहाँ पहाड़ी झरने के किनारे प्रसिद्ध सीता अम्मन मंदिर स्थित है। सदियों तक यह ऊँचा पठार शांत पर्वतीय वन रहा, जब तक कि 1819 में ब्रिटिश अन्वेषक जॉन डेवी ने यहाँ की शीतल जलवायु का विवरण नहीं लिखा।\n\n" +
                    "1846 में सैमुअल बेकर ने यहाँ यूरोपीय शैली की बस्ती बसाई और ठंडी जलवायु की सब्जियों, स्ट्रॉबेरी व गुलाब की खेती शुरू की। उन्नीसवीं सदी के उत्तरार्ध में ऊँचे ढलानों पर चाय की खेती सफल होने पर पेड्रो और डैमरो जैसी ऐतिहासिक चाय फैक्ट्रियाँ बनीं, जिससे नुवारा एलिया उच्च श्रेणी की सीलोन चाय की राजधानी बन गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Nuwara Eliya is an idyllic blend of highland agriculture, tea heritage, and seasonal celebration. Every April during the Sinhala and Tamil New Year, the town bursts into festive bloom with flower shows at Victoria Park, boat races on Lake Gregory, and vibrant markets piled high with fresh mountain strawberries and crisp carrots.\n\n" +
                    "Throughout the year, visitors tour active nineteenth-century tea factories to witness withering, rolling, and grading of golden-tip tea leaves, sip fresh single-estate brews overlooking mist-filled valleys, and walk along tranquil cedar-lined lanes in crisp 16°C mountain air.",
                "आज नुवारा एलिया पर्वतीय कृषि, चाय विरासत और मौसमी उत्सवों का जीवंत केंद्र है। प्रतिवर्ष अप्रैल में सिंहली व तमिल नववर्ष के दौरान विक्टोरिया पार्क में भव्य पुष्प प्रदर्शनी, लेक ग्रेगरी में नौका दौड़ और ताज़ी पहाड़ी स्ट्रॉबेरी से सजे बाज़ार नगर को उत्सवमय बना देते हैं।\n\n" +
                    "वर्ष भर यात्री उन्नीसवीं सदी की सक्रिय चाय फैक्ट्रियों में चाय निर्माण की प्रक्रिया देखते हैं, धुंध भरी घाटियों के सामने ताज़ी सीलोन चाय का आनंद लेते हैं और लगभग 16°C के सुहावने शीतल मौसम में शांत पर्वतीय सैर करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Tour a working heritage tea estate such as Pedro Tea Estate or Damro Labookellie and savor freshly brewed high-grown Ceylon tea.\n" +
                    "• Enjoy an unhurried lakeside walk or paddle-boat ride at Lake Gregory and admire colorful blossoms inside Victoria Park.\n" +
                    "• Take a scenic early-morning excursion to Horton Plains National Park to reach World's End cliff before morning clouds roll in.\n" +
                    "• Visit the serene Seetha Amman Temple and neighboring Hakgala Botanical Gardens nestled beneath mist-covered peaks.\n" +
                    "• Carry warm sweaters or a fleece jacket—evenings and mornings in Nuwara Eliya feel genuinely chilly compared to coastal Sri Lanka.",
                "• पेड्रो या डैमरो लाबूकेली जैसे ऐतिहासिक चाय बागान व फैक्ट्री का भ्रमण कर ताज़ी उच्च-पर्वतीय सीलोन चाय का स्वाद लें।\n" +
                    "• लेक ग्रेगरी के किनारे शांत सैर या नौका विहार करें और विक्टोरिया पार्क के रंग-बिरंगे फूलों का आनंद लें।\n" +
                    "• सुबह जल्दी हॉर्टन प्लेन्स राष्ट्रीय उद्यान जाएँ ताकि बादल घिरने से पहले 'वर्ल्ड्स एंड' का स्पष्ट नजारा देख सकें।\n" +
                    "• पर्वतीय शिखरों के नीचे स्थित पावन सीता अम्मन मंदिर और हक्गाला बॉटैनिकल गार्डन का दर्शन अवश्य करें।\n" +
                    "• गर्म स्वेटर या जैकेट साथ रखें—तटीय श्रीलंका की तुलना में नुवारा एलिया की सुबह और शाम काफी ठंडी होती है।"
            ),
            bestTimeToVisit = LocalizedText(
                "February to May (crisp sunny skies, April flower festivals, clear highland panoramas)",
                "फरवरी से मई (स्वच्छ धूप, अप्रैल का पुष्प उत्सव और स्पष्ट पर्वतीय दृश्य)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Take the breathtaking highland railway from Colombo Fort, Kandy, or Ella to Nanu Oya Railway Station (8 km from Nuwara Eliya).",
                    "कोलंबो फोर्ट, कैंडी या एला से प्रसिद्ध पर्वतीय रेल द्वारा नानू ओया रेलवे स्टेशन (नुवारा एलिया से 8 किमी) पहुँचें।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (165 km, ~4.5 hours via Ginigathhena and Hatton).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (165 किमी, हैटन होकर लगभग 4.5 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent mountain buses run directly from Kandy, Hatton, and Bandarawela/Ella to Nuwara Eliya Central Bus Stand.",
                    "कैंडी, हैटन और बदुल्ला/एला से नुवारा एलिया सेंट्रल बस स्टैंड तक नियमित पर्वतीय बसें चलती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Lake Gregory & Victoria Park (1.5 km)", "लेक ग्रेगरी और विक्टोरिया पार्क (1.5 किमी)"),
                LocalizedText("Seetha Amman Temple & Hakgala Gardens (8 km)", "सीता अम्मन मंदिर और हक्गाला गार्डन (8 किमी)"),
                LocalizedText("Pedro Tea Estate (4 km)", "पेड्रो चाय बागान (4 किमी)"),
                LocalizedText("Horton Plains & World's End (30 km)", "हॉर्टन प्लेन्स और वर्ल्ड्स एंड (30 किमी)")
            ),
            latitude = 6.9497,
            longitude = 80.7891,
            rating = 4.8,
            wikiTitle = "Nuwara_Eliya",
            commonsQuery = "Nuwara Eliya tea plantations Lake Gregory Sri Lanka"
        ),

        // 17. Ravana Falls
        TouristPlace(
            id = "lk_ravana_falls",
            country = Country.SRI_LANKA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Ravana Falls", "रावण जलप्रपात"),
            region = LocalizedText("Badulla District, Ella Valley", "बदुल्ला जिला, एला घाटी"),
            tagline = LocalizedText(
                "Dramatic multi-tiered highland cascade tumbling down rugged Uva cliffs steeped in Ramayana lore",
                "रामायण की गाथा से जुड़ा उवा पर्वतों की चट्टानों से गिरता भव्य बहु-स्तरीय जलप्रपात"
            ),
            overview = LocalizedText(
                "Plunging in broad, foaming silver curtains down a rugged 25-meter concave granite cliff just south of Ella, Ravana Falls (Ravana Ella) is one of the widest and most photogenic waterfalls in Sri Lanka. Set amidst lush montane forest inside the Ravana Falls Wildlife Sanctuary, the cascade descends in three graceful stepped tiers into glistening rocky pools before racing onward through the scenic Ella–Wellawaya gorge.\n\n" +
                    "What makes Ravana Falls remarkably accessible is its dramatic roadside setting along the winding mountain highway: travelers turning a misty green bend are suddenly greeted by the thunderous roar and cool spray of sparkling highland water rushing over sculpted boulders.\n\n" +
                    "During the wetter highland seasons, the cascade swells into a magnificent roaring wall of white water framed by emerald ferns and wild orchids, while gentler months reveal crystalline rock terraces catching warm Uva sunshine.",
                "एला के ठीक दक्षिण में 25 मीटर ऊँची अवतल ग्रेनाइट चट्टान से चौड़े, झागदार चाँदी के परदे की तरह गिरता 'रावण जलप्रपात' (रावण एला) श्रीलंका के सबसे चौड़े और आकर्षक झरनों में से एक है। रावण फॉल्स वन्यजीव अभयारण्य के हरे-भरे पर्वतीय वन के बीच यह झरना तीन सुंदर सीढ़ीदार चरणों में चट्टानी कुंडों में उतरता है और एला-वेल्लावाया घाटी से होकर आगे बहता है।\n\n" +
                    "घुमावदार पहाड़ी राजमार्ग के किनारे स्थित होने के कारण यहाँ पहुँचना अत्यंत सुगम है—जैसे ही यात्री हरे मोड़ से गुजरते हैं, जलप्रपात की मधुर गर्जना और शीतल फुहारें उनका स्वागत करती हैं।\n\n" +
                    "वर्षा ऋतु में यह झरना सफेद जल की एक प्रचंड भव्य दीवार में बदल जाता है, जबकि शांत महीनों में इसकी पारदर्शी चट्टानी सीढ़ियाँ उवा की सुनहरी धूप में चमक उठती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Ravana Falls takes its evocative name from King Ravana, the legendary ruler of ancient Lanka in the epic Ramayana. Local folklore recounts that Princess Sita bathed in the cool natural pools beneath this cascade while sheltered in the high rock chamber of Ravana Cave overlooking the valley above.\n\n" +
                    "Geologically, the waterfall was carved over millennia by the Kirindi Oya tributary slicing across resistant Precambrian highland gneiss cliffs along the abrupt southern escarpment of Sri Lanka's central massif—the same tectonic drop that produces Ella Gap and several towering waterfalls across Uva Province.",
                "रावण जलप्रपात का नाम महाकाव्य रामायण के प्रसिद्ध लंकापति राजा रावण के नाम पर पड़ा है। स्थानीय लोककथा के अनुसार, ऊँची घाटी में स्थित रावण गुफा में निवास के दौरान माता सीता इस झरने के शीतल प्राकृतिक कुंडों में स्नान करती थीं।\n\n" +
                    "भूवैज्ञानिक दृष्टि से, यह जलप्रपात सहस्राब्दियों में किरिंदी ओया की सहायक धारा द्वारा मध्य पर्वतीय पठार की कठोर प्रीकैंब्रियन चट्टानों को काटने से निर्मित हुआ है—वही भूवैज्ञानिक ढलान जिसने एला गैप और उवा प्रांत के अन्य विशाल झरनों को जन्म दिया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Ravana Falls is a beloved scenic highlight for everyone journeying between Sri Lanka's cool central hills and the sunny southern beaches or Yala wildlife reserves. Along the stone viewing bridge and roadside terraces, local families, travelers, and nature photographers pause to soak in the refreshing mountain mist while vendors offer sweet highland corn, spicy mango slices, and steaming Ceylon tea.\n\n" +
                    "Troops of curious toque macaques perch in surrounding branches, and nearby Ella Adventure trails offer views of the forested gorge from above.",
                "आज रावण जलप्रपात श्रीलंका के शीतल मध्य पर्वतों और दक्षिणी तटों या याला वन्यजीव उद्यान के बीच यात्रा करने वाले हर पर्यटक का प्रिय पड़ाव है। पत्थर के व्यूइंग पुल और किनारों पर स्थानीय परिवार और फोटोग्राफर ठंडी फुहारों का आनंद लेते हैं, जबकि आसपास स्थानीय विक्रेता भुट्टा, मसालेदार कच्चा आम और गर्म सीलोन चाय परोसते हैं।\n\n" +
                    "आसपास की डालियों पर चंचल बंदर दिखाई देते हैं और पास के पर्वतीय मार्गों से पूरी हरी घाटी का रमणीय दृश्य मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in the morning for crisp lighting on the three-tiered cascade and fewer vehicles along the viewing bridge.\n" +
                    "• Admire the falls safely from the lower viewing deck and marked rocky edges—avoid climbing slippery upper cliff ledges where currents can be treacherous.\n" +
                    "• Combine Ravana Falls with a short hike up to the historic Ravana Cave (2 km back toward Ella) to connect the full local legend.\n" +
                    "• Keep snacks safely zipped away from curious roadside monkeys.\n" +
                    "• Carry a microfiber cloth for your camera lens when monsoon mist drifts across the gorge.",
                "• तीन-स्तरीय झरने पर स्वच्छ रोशनी और शांत वातावरण के लिए सुबह के समय जाएँ।\n" +
                    "• निचले व्यूइंग डेक और सुरक्षित किनारों से झरने का आनंद लें—फिसलन भरी ऊपरी चट्टानों पर चढ़ने से पूरी तरह बचें।\n" +
                    "• पूरी लोककथा का अनुभव करने के लिए एला की ओर 2 किमी दूर स्थित ऐतिहासिक रावण गुफा की छोटी चढ़ाई भी करें।\n" +
                    "• रास्ते के नटखट बंदरों के कारण खाने-पीने की वस्तुएँ बैग में बंद रखें।\n" +
                    "• झरने की फुहारों से कैमरा लेंस साफ रखने के लिए सूखा कपड़ा साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "November to May (abundant flowing water with bright highland skies)",
                "नवंबर से मई (भरपूर जल प्रवाह और साफ पर्वतीय मौसम)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Arrive at Ella Railway Station (6 km north), then take a 15-minute tuk-tuk or local bus down the Wellawaya highway.",
                    "एला रेलवे स्टेशन (6 किमी उत्तर) उतरकर वेल्लावाया राजमार्ग से 15 मिनट की टुक-टुक या स्थानीय बस यात्रा करें।"
                ),
                flight = LocalizedText(
                    "Mattala Rajapaksa International Airport (78 km) or Bandaranaike International Airport, Colombo (215 km).",
                    "मट्टाला राजपक्षे अंतरराष्ट्रीय हवाई अड्डा (78 किमी) या कोलंबो बंडारनायके अंतरराष्ट्रीय हवाई अड्डा (215 किमी)।"
                ),
                bus = LocalizedText(
                    "All buses plying the Ella–Wellawaya–Matara highway stop right beside Ravana Falls bridge.",
                    "एला-वेल्लावाया-मातारा राजमार्ग पर चलने वाली सभी बसें सीधे रावण जलप्रपात पुल के पास रुकती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Ravana Cave (3 km)", "रावण गुफा (3 किमी)"),
                LocalizedText("Ella & Nine Arches Bridge (6 km)", "एला और नाइन आर्च ब्रिज (6 किमी)"),
                LocalizedText("Little Adam's Peak (7 km)", "लिटिल एडम्स पीक (7 किमी)"),
                LocalizedText("Buduruwagala Ancient Rock Buddhas (27 km)", "बुदुरुवागाला प्राचीन शैल बुद्ध प्रतिमाएँ (27 किमी)")
            ),
            latitude = 6.8409,
            longitude = 81.0545,
            rating = 4.6,
            wikiTitle = "Ravana_Falls",
            commonsQuery = "Ravana Falls Ella Sri Lanka"
        ),

        // 18. Diyaluma Falls
        TouristPlace(
            id = "lk_diyaluma_falls",
            country = Country.SRI_LANKA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Diyaluma Falls", "दियालुमा जलप्रपात"),
            region = LocalizedText("Badulla District, Koslanda", "बदुल्ला जिला, कोसलंदा"),
            tagline = LocalizedText(
                "Sri Lanka's second-tallest 220 m horsetail cascade crowned by natural cliff-edge infinity pools",
                "220 मीटर ऊँचा श्रीलंका का दूसरा सबसे ऊँचा जलप्रपात, जिसके शिखर पर प्राकृतिक इन्फिनिटी पूल स्थित हैं"
            ),
            overview = LocalizedText(
                "Tumbling an astonishing 220 meters in a slender ribbon of white water down a sheer vertical escarpment near Koslanda, Diyaluma Falls is the second-highest waterfall in Sri Lanka and one of the tallest natural cascades in South Asia. Its Sinhala name 'Diya Haluma' translates poetically to 'Rapid Flow of Water,' vividly capturing how Punagala Oya leaps dramatically off the Koslanda highland plateau toward the plains below.\n\n" +
                    "While the soaring view from the lower highway bridge is awe-inspiring on its own, Diyaluma's greatest magic awaits at the summit of the cliff. A scenic hike through breezy mana-grass hills and rubber groves leads to Upper Diyaluma—a breathtaking staircase of crystalline natural rock infinity pools perched right above the 220-meter drop.\n\n" +
                    "Swimming calmly in those upper turquoise rock basins while gazing across endless mist-layered valleys and distant hills delivers one of the most exhilarating natural experiences anywhere in Sri Lanka.",
                "कोसलंदा के पास सीधी खड़ी चट्टान से 220 मीटर की अद्भुत ऊँचाई से सफेद जलधारा के रूप में गिरता 'दियालुमा जलप्रपात' श्रीलंका का दूसरा सबसे ऊँचा और दक्षिण एशिया के सबसे ऊँचे झरनों में से एक है। इसका सिंहली नाम 'दिया हलुमा' काव्यात्मक रूप से 'जल का तीव्र प्रवाह' दर्शाता है, जहाँ पुनागला ओया नदी अचानक पहाड़ी पठार से नीचे घाटी में छलांग लगाती है।\n\n" +
                    "जहाँ निचले पुल से 220 मीटर ऊँचे झरने का भव्य दृश्य मन मोह लेता है, वहीं दियालुमा का असली जादू इसके शिखर पर छिपा है। हरी पहाड़ियों और रबर के बागानों से होकर एक सुंदर पैदल यात्रा आपको 'अपर दियालुमा' पहुँचाती है—जहाँ ऊँची खाई के ठीक ऊपर प्राकृतिक चट्टानी इन्फिनिटी पूलों की अद्भुत श्रृंखला बनी है।\n\n" +
                    "इन स्वच्छ फिरोज़ी प्राकृतिक कुंडों में विश्राम करते हुए नीचे फैली अनंत घाटियों और पर्वतों का नजारा देखना श्रीलंका के सबसे रोमांचक प्राकृतिक अनुभवों में से एक है।"
            ),
            historyAndOrigin = LocalizedText(
                "Diyaluma Falls is deeply woven into poignant Sri Lankan highland romance folklore. Legend tells of a young chieftain banished from his kingdom who attempted to lift his beloved up this towering cliff face using a knotted vine rope; tragedy struck when the rope caught on jagged stone, and the gods created the eternal weeping veil of Diyaluma Falls in tribute to their devotion.\n\n" +
                    "Naturally sculpted along the dramatic southern wall of the central highland plateau, the Punagala Oya stream carved smooth stepped granite basins across the upper shelf over thousands of years before spilling straight over the sheer 220-meter drop into the Kuda Oya valley.",
                "दियालुमा जलप्रपात श्रीलंका की एक भावुक पर्वतीय लोककथा से जुड़ा है। किंवदंती के अनुसार, अपने राज्य से निर्वासित एक युवा सरदार ने अपनी प्रेयसी को लताओं की रस्सी से इस विशाल चट्टान के ऊपर खींचने का प्रयास किया, परंतु रस्सी चट्टान में उलझने से दुखद घटना घट गई; लोकमान्यता है कि उनके प्रेम की स्मृति में प्रकृति ने इस अनवरत बहते झरने को जन्म दिया।\n\n" +
                    "भौगोलिक रूप से, सहस्राब्दियों में पुनागला ओया धारा ने ऊपरी पठार पर चिकने सीढ़ीदार ग्रेनाइट कुंड तराशे और फिर 220 मीटर की सीधी खाई में गिरकर इस अद्भुत जलप्रपात का निर्माण किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Diyaluma Falls is a cherished gem for eco-hikers, nature photographers, and adventure travelers exploring the Ella–Haputale highland corridor. Reaching Upper Diyaluma via the Makanda village trail offers authentic encounters with quiet hill-country hamlets, wild elephant-grass meadows, and friendly village guides who know every safe swimming pool and lookout ledge.\n\n" +
                    "Despite its growing acclaim, Upper Diyaluma retains a remarkably wild, unspoiled mountain ambiance where the only sounds are rushing water, highland wind, and birdsong echoing across the valley.",
                "आज दियालुमा जलप्रपात एला-हापुताले पर्वतीय क्षेत्र की यात्रा करने वाले इको-हाइकर्स, प्रकृति फोटोग्राफरों और रोमांच प्रेमियों का अनमोल रत्न है। मकंदा गाँव के रास्ते अपर दियालुमा तक की पैदल यात्रा शांत पहाड़ी बस्तियों, लंबे घास के मैदानों और स्थानीय गाइडों के आत्मीय परिचय का अवसर देती है जो सुरक्षित कुंडों और दृश्यावलोकन स्थलों का मार्गदर्शन करते हैं।\n\n" +
                    "बढ़ती लोकप्रियता के बावजूद अपर दियालुमा ने अपनी प्राकृतिक, अछूती पर्वतीय शांति को संजोए रखा है, जहाँ केवल बहते जल, पहाड़ी हवा और पक्षियों का संगीत सुनाई देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the scenic 40-minute hike from Makanda village to Upper Diyaluma to experience the multi-tiered natural rock infinity pools and upper cascades.\n" +
                    "• Exercise strict safety near the cliff lip: stay well back from slippery wet granite edges and never swim during heavy rain or flash-flow conditions.\n" +
                    "• Also pause at the lower Koslanda–Wellawaya road bridge to admire the full 220-meter vertical grandeur from below.\n" +
                    "• Hire a local village guide from Makanda if it is your first visit, wear grippy trail shoes, and carry drinking water plus swimwear.\n" +
                    "• Leave no trace—carry all wrappers and bottles back down so the mountain pools stay pristine.",
                "• प्राकृतिक चट्टानी इन्फिनिटी पूल और ऊपरी झरनों के दर्शन हेतु मकंदा गाँव से लगभग 40 मिनट की सुंदर पैदल यात्रा करें।\n" +
                    "• सुरक्षा का पूर्ण ध्यान रखें: फिसलन भरी गीली चट्टानी किनारों से पर्याप्त दूरी बनाए रखें और भारी वर्षा या तेज बहाव में स्नान न करें।\n" +
                    "• नीचे कोसलंदा-वेल्लावाया राजमार्ग पुल से भी पूरे 220 मीटर ऊँचे झरने की भव्यता अवश्य निहारें।\n" +
                    "• पहली बार आने पर मकंदा से स्थानीय गाइड लें, मजबूत ग्रिप वाले ट्रेकिंग जूते पहनें तथा पानी व तौलिया साथ रखें।\n" +
                    "• पहाड़ी कुंडों की स्वच्छता बनाए रखने के लिए अपना सारा कचरा वापस साथ लेकर आएँ।"
            ),
            bestTimeToVisit = LocalizedText(
                "January to April and July to September (safe clear flow for upper pool swims and clear valley views)",
                "जनवरी से अप्रैल और जुलाई से सितंबर (ऊपरी कुंडों के लिए सुरक्षित स्वच्छ प्रवाह और स्पष्ट घाटी दृश्य)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Take the highland train to Haputale (32 km) or Ella (38 km), then travel by scenic road via Beragala and Koslanda.",
                    "पर्वतीय ट्रेन से हापुताले (32 किमी) या एला (38 किमी) पहुँचें, और वहाँ से बेरागाला व कोसलंदा होकर सड़क मार्ग से आएँ।"
                ),
                flight = LocalizedText(
                    "Mattala Rajapaksa International Airport (82 km) or Bandaranaike International Airport, Colombo (210 km).",
                    "मट्टाला राजपक्षे अंतरराष्ट्रीय हवाई अड्डा (82 किमी) या कोलंबो बंडारनायके अंतरराष्ट्रीय हवाई अड्डा (210 किमी)।"
                ),
                bus = LocalizedText(
                    "Buses running along the A4 highway between Wellawaya, Koslanda, and Beragala pass directly across the foot of Diyaluma Falls.",
                    "वेल्लावाया, कोसलंदा और बेरागाला के बीच A4 राजमार्ग पर चलने वाली बसें सीधे दियालुमा जलप्रपात के नीचे से गुजरती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Upper Diyaluma Infinity Pools (1.5 km hike)", "अपर दियालुमा इन्फिनिटी पूल (1.5 किमी पैदल)"),
                LocalizedText("Lipton's Seat Viewpoint, Haputale (28 km)", "लिप्टन्स सीट व्यूपॉइंट, हापुताले (28 किमी)"),
                LocalizedText("Buduruwagala Ancient Buddhas (22 km)", "बुदुरुवागाला प्राचीन बुद्ध प्रतिमाएँ (22 किमी)"),
                LocalizedText("Ella & Nine Arches Bridge (38 km)", "एला और नाइन आर्च ब्रिज (38 किमी)")
            ),
            latitude = 6.7327,
            longitude = 81.0315,
            rating = 4.8,
            wikiTitle = "Diyaluma_Falls",
            commonsQuery = "Diyaluma Falls Sri Lanka"
        ),

        // 19. National Museum of Colombo
        TouristPlace(
            id = "lk_colombo_museum",
            country = Country.SRI_LANKA,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("National Museum of Colombo", "कोलंबो राष्ट्रीय संग्रहालय"),
            region = LocalizedText("Cinnamon Gardens, Colombo", "सिनेमन गार्डन्स, कोलंबो"),
            tagline = LocalizedText(
                "Grand 1877 Italianate white palace housing 2,500 years of Sri Lankan royal regalia and sacred art",
                "1877 के भव्य श्वेत प्रासाद में संजोई 2,500 वर्षों की श्रीलंकाई राजसी धरोहर और पावन कलाकृतियाँ"
            ),
            overview = LocalizedText(
                "Framed by sprawling green lawns and towering shade trees in Colombo's leafy Cinnamon Gardens district, the National Museum of Colombo is Sri Lanka's largest and most prestigious cultural repository. Housed inside a stately two-story white Italianate architectural masterpiece built in 1877, the museum welcomes visitors with a serene fourth-century limestone Toluvila Buddha statue right in its grand colonnaded entrance hall.\n\n" +
                    "Inside its lofty, sunlit galleries unfolds the entire sweep of Sri Lankan civilization across more than two and a half millennia—from prehistoric stone tools and ancient Anuradhapura bronze sculptures to Polonnaruwa Chola masterpieces, intricately carved ceremonial devil-dance masks, and fragile centuries-old palm-leaf (ola) manuscripts.\n\n" +
                    "The museum's crowning treasury displays the opulent throne, golden crown, jeweled scepter, and ceremonial sword of Sri Lanka's last monarch, King Sri Vikrama Rajasinha of Kandy—making it an indispensable starting point for understanding the island's rich soul.",
                "कोलंबो के हरे-भरे सिनेमन गार्डन्स क्षेत्र में विस्तृत लॉन और विशाल छायादार वृक्षों के बीच स्थित 'कोलंबो राष्ट्रीय संग्रहालय' श्रीलंका का सबसे बड़ा और प्रतिष्ठित सांस्कृतिक संग्रहालय है। 1877 में इतालवी वास्तुकला शैली में निर्मित इस भव्य दो मंजिला श्वेत भवन के मुख्य स्तंभयुक्त हॉल में चौथी शताब्दी की शांत 'तोलुविला बुद्ध प्रतिमा' यात्रियों का स्वागत करती है।\n\n" +
                    "इसकी विशाल, रोशन दीर्घाओं में ढाई सहस्राब्दियों से अधिक लंबे श्रीलंकाई इतिहास की संपूर्ण झलक मिलती है—प्रागैतिहासिक पाषाण औजारों और अनुराधापुरा की प्राचीन कांस्य मूर्तियों से लेकर पोलोन्नारुवा की चोल कलाकृतियों, पारंपरिक नृत्य मुखौटों और सदियों पुरानी ताड़पत्र (ओला) पांडुलिपियों तक।\n\n" +
                    "संग्रहालय के सर्वोच्च आकर्षण में कैंडी के अंतिम सम्राट राजा श्री विक्रम राजसिंह का भव्य राजसिंहासन, स्वर्ण मुकुट, रत्नजटित राजदंड और शाही तलवार शामिल हैं—जो श्रीलंका की गौरवशाली विरासत को समझने के लिए इस स्थान को अनिवार्य बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded on 1 January 1877 by Sir William Henry Gregory, the British Governor of Ceylon, the museum grew out of the passionate advocacy of the Royal Asiatic Society (Ceylon Branch) to protect the island's rapidly disappearing archaeological treasures and manuscripts. Architect James George Smither designed the graceful colonnaded edifice, while master builder Arasi Marikar Wapchie Marikar oversaw its construction.\n\n" +
                    "A deeply symbolic chapter occurred in 1934 when the British Crown formally returned the historic seventeenth-century Kandyan Throne and Crown—taken to Windsor Castle after the 1815 annexation of Kandy—to be displayed proudly in the museum's Royal Regalia Gallery for the people of Sri Lanka.",
                "सीलोन के तत्कालीन ब्रिटिश गवर्नर सर विलियम हेनरी ग्रेगरी द्वारा 1 जनवरी 1877 को स्थापित यह संग्रहालय रॉयल एशियाटिक सोसाइटी (सीलोन शाखा) के प्रयासों का परिणाम था, जिसका उद्देश्य द्वीप की अमूल्य पुरातत्व धरोहरों और पांडुलिपियों को सुरक्षित रखना था। वास्तुकार जेम्स जॉर्ज स्मिथर ने इस भव्य स्तंभयुक्त भवन का नक्शा तैयार किया और निर्माण कार्य अरासी मरिकार वाप्ची मरिकार ने संपन्न कराया।\n\n" +
                    "1934 में एक अत्यंत भावुक ऐतिहासिक क्षण आया जब 1815 में कैंडी के विलय के बाद विंडसर कैसल ले जाया गया सत्रहवीं सदी का राजसी कैंडियन सिंहासन और मुकुट औपचारिक रूप से श्रीलंका को लौटाया गया और जनता के दर्शनार्थ इस संग्रहालय में प्रतिष्ठित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the National Museum serves as both an engaging visitor highlight and a vital center of South Asian scholarship, featuring a renowned reference library holding over 4,000 ancient palm-leaf manuscripts alongside early maps and colonial prints. Chronologically arranged galleries make it wonderfully intuitive for first-time travelers to trace Sri Lanka's kingdoms from Anuradhapura and Polonnaruwa through Kandy to independence.\n\n" +
                    "Surrounding Viharamahadevi Park, the Natural History Museum next door, and Nelum Pokuna Theatre turn the surrounding precinct into Colombo's vibrant cultural quarter.",
                "आज यह राष्ट्रीय संग्रहालय पर्यटकों के आकर्षण के साथ-साथ दक्षिण एशियाई शोध का भी प्रमुख केंद्र है, जिसके प्रसिद्ध पुस्तकालय में 4,000 से अधिक प्राचीन ताड़पत्र पांडुलिपियाँ और ऐतिहासिक मानचित्र सुरक्षित हैं। कालानुक्रमिक रूप से सजी दीर्घाएँ नए यात्रियों को अनुराधापुरा और पोलोन्नारुवा से कैंडी व आधुनिक युग तक के इतिहास को सहजता से समझने में मदद करती हैं।\n\n" +
                    "आसपास स्थित विहारमहादेवी पार्क, प्राकृतिक इतिहास संग्रहालय और नेलुम पोकुना थिएटर इस पूरे क्षेत्र को कोलंबो का जीवंत सांस्कृतिक केंद्र बनाते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit near the start of your Sri Lanka trip—seeing the chronological galleries makes later visits to Sigiriya, Polonnaruwa, and Kandy far richer.\n" +
                    "• Do not miss the Anuradhapura & Polonnaruwa bronze galleries, the intricate Kandyan Royal Throne & Crown room, and the traditional Kolam & Raksha mask collection.\n" +
                    "• Explore the serene Museum of Natural History located on the same leafy grounds right behind the main building.\n" +
                    "• Pair your museum visit with a stroll across neighboring Viharamahadevi Park and the iconic Gangaramaya Temple nearby.\n" +
                    "• Allow at least two unhurried hours to appreciate both floors and the architectural elegance of the courtyard verandas.",
                "• अपनी श्रीलंका यात्रा के प्रारंभ में इस संग्रहालय का भ्रमण करें—इससे सिगिरिया, पोलोन्नारुवा और कैंडी के इतिहास को समझना और भी रोचक हो जाता है।\n" +
                    "• अनुराधापुरा व पोलोन्नारुवा की कांस्य मूर्ति दीर्घा, कैंडी का शाही सिंहासन-मुकुट कक्ष और पारंपरिक मुखौटा संग्रह अवश्य देखें।\n" +
                    "• मुख्य भवन के ठीक पीछे उसी हरे परिसर में स्थित प्राकृतिक इतिहास संग्रहालय का भी भ्रमण करें।\n" +
                    "• संग्रहालय के बाद पास के विहारमहादेवी पार्क में टहलें और प्रसिद्ध गंगारामया मंदिर के दर्शन करें।\n" +
                    "• दोनों मंजिलों और बरामदों की स्थापत्य सुंदरता को आराम से देखने के लिए कम से कम दो घंटे का समय रखें।"
            ),
            bestTimeToVisit = LocalizedText(
                "Year-round indoor cultural highlight (pleasant garden walks from December to April)",
                "वर्ष भर उपयुक्त इनडोर सांस्कृतिक आकर्षण (दिसंबर से अप्रैल उद्यान सैर के लिए सुहावना)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Arrive at Colombo Fort Railway Station (4 km) or Kollupitiya Station (2 km), followed by a quick tuk-tuk or city ride.",
                    "कोलंबो फोर्ट रेलवे स्टेशन (4 किमी) या कोल्लुपिटिया स्टेशन (2 किमी) से कुछ ही मिनटों की टुक-टुक या टैक्सी यात्रा।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (34 km, ~45 minutes via Katunayake Expressway E03).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (34 किमी, कटुनायके एक्सप्रेसवे से लगभग 45 मिनट)।"
                ),
                bus = LocalizedText(
                    "Frequent Colombo city buses along Sir Marcus Fernando Mawatha and Town Hall stop right beside Viharamahadevi Park and the Museum.",
                    "सर मार्कस फर्नांडो मवाथा और टाउन हॉल मार्ग की अनेक स्थानीय बसें सीधे संग्रहालय व विहारमहादेवी पार्क के पास रुकती हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Viharamahadevi Park (0.3 km)", "विहारमहादेवी पार्क (0.3 किमी)"),
                LocalizedText("Independence Memorial Hall (1.4 km)", "स्वतंत्रता स्मारक हॉल (1.4 किमी)"),
                LocalizedText("Gangaramaya Buddhist Temple (1.8 km)", "गंगारामया बौद्ध मंदिर (1.8 किमी)"),
                LocalizedText("Galle Face Green Promenade (3.5 km)", "गाले फेस ग्रीन समुद्र तट (3.5 किमी)")
            ),
            latitude = 6.9108,
            longitude = 79.8609,
            rating = 4.6,
            wikiTitle = "National_Museum_of_Colombo",
            commonsQuery = "National Museum of Colombo Sri Lanka"
        ),

        // 20. National Museum of Kandy
        TouristPlace(
            id = "lk_kandy_museum",
            country = Country.SRI_LANKA,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("National Museum of Kandy", "कैंडी राष्ट्रीय संग्रहालय"),
            region = LocalizedText("Kandy Royal Palace Precinct, Central Province", "कैंडी राजप्रासाद परिसर, मध्य प्रांत"),
            tagline = LocalizedText(
                "Intimate royal palace museum preserving the artistry, weapons, and courtly legacy of the Kandyan Kingdom",
                "कैंडी साम्राज्य की कलाकृतियों, शाही शस्त्रों और राजदरबारी धरोहर को संजोए ऐतिहासिक राजप्रासाद संग्रहालय"
            ),
            overview = LocalizedText(
                "Tucked directly beside the sacred Temple of the Tooth within the former Royal Palace precinct of Kandy, the National Museum of Kandy occupies the historic Palle Vahala—the elegant seventeenth-to-nineteenth-century wing that once housed the royal queens and concubines of the Kandyan court. Surrounded by terracotta-tiled roofs, carved wooden pillars, and tranquil inner courtyards, the museum building itself is a treasured masterpiece of traditional Kandyan palace architecture.\n\n" +
                    "Inside its intimate, richly curated rooms rest more than 5,000 authentic artifacts illuminating Sri Lanka's last independent highland monarchy (1592–1815). Visitors discover gleaming ceremonial kastane daggers inlaid with silver and brass, intricately lacquered wooden bowls, delicate ivory combs, royal palanquins, antique Kandyan jewelry, and rare period textiles.\n\n" +
                    "A highlight of profound historical significance is a preserved copy of the historic 1815 Kandyan Convention treaty, marking the dramatic transition of Sri Lanka's resilient mountain kingdom into the modern era.",
                "कैंडी के पावन दंत अवशेष मंदिर के ठीक बगल में पूर्व राजप्रासाद परिसर के भीतर स्थित 'कैंडी राष्ट्रीय संग्रहालय' ऐतिहासिक 'पल्ले वहाला' भवन में संचालित है—वही भव्य राजमहल कक्ष जहाँ कभी कैंडी राजदरबार की रानियाँ निवास करती थीं। लाल खपरैल की छतों, नक्काशीदार लकड़ी के स्तंभों और शांत आंतरिक आँगनों से सजा यह भवन स्वयं पारंपरिक कैंडियन राजप्रासाद वास्तुकला का अमूल्य नमूना है।\n\n" +
                    "इसके सघन और सुव्यवस्थित कक्षों में 5,000 से अधिक प्रामाणिक पुरावशेष प्रदर्शित हैं, जो श्रीलंका की अंतिम स्वतंत्र पर्वतीय राजशाही (1592–1815) के गौरव को जीवंत करते हैं। यहाँ चाँदी व पीतल जड़ित पारंपरिक 'कस्ताने' कटारें, लाख से सजे लकड़ी के पात्र, सूक्ष्म हाथीदांत की कंघियाँ, शाही पालकियाँ, प्राचीन कैंडियन आभूषण और दुर्लभ राजसी वस्त्र देखने को मिलते हैं।\n\n" +
                    "गहन ऐतिहासिक महत्व के प्रमुख प्रदर्शों में 1815 की ऐतिहासिक 'कैंडियन संधि' (कैंडियन कन्वेंशन) की संरक्षित प्रति शामिल है, जो इस अजेय पर्वतीय राज्य के आधुनिक युग में प्रवेश की निर्णायक साक्षी है।"
            ),
            historyAndOrigin = LocalizedText(
                "The Palle Vahala building was constructed during the reign of King Sri Vikrama Rajasinha (1798–1815), the final king of the Kandyan Kingdom, embodying classical highland design with thick plastered walls, raised verandas, and open central light-wells built to harmonize with Kandy's mountain breezes.\n\n" +
                    "Following the 1815 British annexation, the structure served various administrative purposes before being lovingly restored and inaugurated as the Kandy Museum in 1942 under the Department of National Museums. Its mission has remained steadfast ever since: safeguarding the distinctive cultural, artistic, and ceremonial heritage that flourished in the central highlands for more than two centuries while coastal regions were under European colonial rule.",
                "'पल्ले वहाला' भवन का निर्माण कैंडी साम्राज्य के अंतिम सम्राट राजा श्री विक्रम राजसिंह (1798–1815) के शासनकाल में हुआ था। इसकी मोटी चूने की दीवारें, ऊँचे बरामदे और खुले केंद्रीय आँगन कैंडी की पहाड़ी हवा के अनुकूल शास्त्रीय वास्तुकला का सुंदर उदाहरण हैं।\n\n" +
                    "1815 में ब्रिटिश शासन के बाद यह भवन विभिन्न प्रशासनिक कार्यों में प्रयुक्त हुआ, जिसके उपरांत इसका संरक्षण कर 1942 में राष्ट्रीय संग्रहालय विभाग के अंतर्गत 'कैंडी संग्रहालय' के रूप में उद्घाटन किया गया। तब से यह उस अनूठी पर्वतीय कला, शिल्प और राजसी परंपरा का रक्षक है जो दो सदियों से अधिक समय तक मध्य श्रीलंका में फलती-फूलती रही।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the National Museum of Kandy offers a calm, contemplative contrast to the bustling lanes outside the sacred square. Travelers stepping straight from the drumming rituals of Sri Dalada Maligawa can walk across the courtyard to gain deep historical context on the kings who built the temple, the artisans who forged silver temple offerings, and the everyday elegance of Kandyan court life.\n\n" +
                    "Its finely sculpted architectural friezes, traditional Sinhala astrological manuscripts, and bronze temple lamps make it especially rewarding for history enthusiasts, art students, and cultural explorers.",
                "आज कैंडी राष्ट्रीय संग्रहालय पवित्र परिसर के बाहर की चहल-पहल के बीच एक शांत और चिंतनशील सांस्कृतिक अनुभव प्रदान करता है। श्री दलदा मालिगावा के अनुष्ठान के तुरंत बाद यात्री आँगन पार कर उन राजाओं के इतिहास, चाँदी के शिल्पकारों और कैंडियन राजदरबारी जीवन की झलक देख सकते हैं जिन्होंने इस पावन नगरी को संवारा।\n\n" +
                    "इसके सुंदर स्थापत्य अवशेष, पारंपरिक सिंहली ज्योतिष पांडुलिपियाँ और कांस्य मंदिर दीप इतिहास प्रेमियों व कला के विद्यार्थियों के लिए विशेष रूप से ज्ञानवर्धक हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Combine your visit seamlessly with the Temple of the Sacred Tooth Relic and the Royal Audience Hall (Magul Maduwa) right next door.\n" +
                    "• Look closely at the finely worked Kandyan kastane ceremonial swords, traditional ivory carvings, and the 1815 Kandyan Convention display.\n" +
                    "• Take a moment in the tranquil central courtyard to admire the authentic seventeenth-to-nineteenth-century timber columns and tiled eaves of Palle Vahala.\n" +
                    "• Pair this historical overview with the neighboring World Buddhism Museum and an evening Kandyan traditional dance performance.\n" +
                    "• Dress modestly as the museum sits directly inside the sacred Temple of the Tooth precinct.",
                "• पास ही स्थित श्री दलदा मालिगावा (दंत अवशेष मंदिर) और शाही सभागार (मगुल मदुवा) के दर्शन के साथ इस संग्रहालय की सैर अवश्य जोड़ें।\n" +
                    "• बारीक नक्काशीदार कैंडियन 'कस्ताने' तलवारें, हाथीदांत की कलाकृतियाँ और 1815 की कैंडियन संधि का दस्तावेज़ ध्यान से देखें।\n" +
                    "• शांत केंद्रीय आँगन में रुककर पल्ले वहाला के प्रामाणिक लकड़ी के स्तंभों और पारंपरिक छतों की वास्तुकला को निहारें।\n" +
                    "• इस ऐतिहासिक भ्रमण के साथ पास के विश्व बौद्ध संग्रहालय और शाम के पारंपरिक कैंडियन नृत्य का भी आनंद लें।\n" +
                    "• चूँकि यह संग्रहालय पवित्र मंदिर परिसर के भीतर स्थित है, अतः शालीन वस्त्र धारण करें।"
            ),
            bestTimeToVisit = LocalizedText(
                "Year-round indoor heritage museum (ideal cool weather in Kandy from December to April)",
                "वर्ष भर उपयुक्त इनडोर विरासत संग्रहालय (दिसंबर से अप्रैल कैंडी में सुहावना ठंडा मौसम)"
            ),
            howToReach = HowToReach(
                train = LocalizedText(
                    "Direct scenic trains from Colombo Fort, Ella, or Nanu Oya arrive at Kandy Railway Station (1.6 km from the museum).",
                    "कोलंबो फोर्ट, एला या नानू ओया से सीधी दर्शनीय ट्रेनें कैंडी रेलवे स्टेशन (संग्रहालय से 1.6 किमी) पहुँचाती हैं।"
                ),
                flight = LocalizedText(
                    "Bandaranaike International Airport, Colombo (104 km, ~3 hours via Colombo–Kandy highway).",
                    "बंडारनायके अंतरराष्ट्रीय हवाई अड्डा, कोलंबो (104 किमी, कोलंबो-कैंडी मार्ग से लगभग 3 घंटे)।"
                ),
                bus = LocalizedText(
                    "Frequent intercity buses from Colombo, Dambulla, Matale, and Nuwara Eliya arrive at Kandy Bus Stand, a short walk from Kandy Lake.",
                    "कोलंबो, दांबुला, माताले और नुवारा एलिया से कैंडी बस स्टैंड तक लगातार बसें चलती हैं, जहाँ से कैंडी झील व संग्रहालय पैदल दूरी पर हैं।"
                )
            ),
            nearbyAttractions = listOf(
                LocalizedText("Temple of the Sacred Tooth Relic (0.1 km)", "श्री दलदा मालिगावा मंदिर (0.1 किमी)"),
                LocalizedText("Kandy Lake Promenade (0.3 km)", "कैंडी झील परिपथ (0.3 किमी)"),
                LocalizedText("Udawattakele Forest Reserve (1.2 km)", "उदावत्ताकेले वन अभयारण्य (1.2 किमी)"),
                LocalizedText("Royal Botanical Gardens, Peradeniya (6 km)", "रॉयल बॉटैनिकल गार्डन, पेरादेनिया (6 किमी)")
            ),
            latitude = 7.2943,
            longitude = 80.6419,
            rating = 4.6,
            wikiTitle = "National_Museum_of_Kandy",
            commonsQuery = "National Museum of Kandy Sri Lanka"
        )
    )
}
