package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaPlacesPart1 {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "in_taj_mahal",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Taj Mahal", "ताजमहल"),
            region = LocalizedText("Agra, Uttar Pradesh", "आगरा, उत्तर प्रदेश"),
            tagline = LocalizedText(
                "Ivory-white marble mausoleum rising above the southern bank of the Yamuna",
                "यमुना के दक्षिणी तट पर स्थित श्वेत संगमरमर का अमर प्रेम स्मारक"
            ),
            overview = LocalizedText(
                "Standing gracefully on the southern bank of the Yamuna River in Agra, the Taj Mahal is celebrated worldwide as the supreme achievement of Mughal architecture. Framed by symmetrical Charbagh Persian gardens, cypress avenues, and a mirror-like reflecting pool, its translucent Makrana marble shifts subtly in tone from blush pink at dawn to pearl white at noon and luminous gold at twilight.\n\n" +
                    "Every surface of the mausoleum reveals extraordinary craftsmanship, from inlaid pietra dura floral arabesques crafted with jasper, jade, turquoise, and lapis lazuli to delicate calligraphy carved into the grand pishtaq archways. Four slender minarets lean imperceptibly outward to protect the central tomb in the event of an earthquake, demonstrating the brilliance of 17th-century engineering.\n\n" +
                    "Flanked symmetrically by a red sandstone mosque to the west and an identical guest pavilion (Jawab) to the east, the complex draws travelers, architects, and historians from every corner of the globe who come to witness harmony in stone.",
                "आगरा में पावन यमुना नदी के दक्षिणी तट पर सुशोभित ताजमहल को विश्व भर में मुगल स्थापत्य कला की सर्वोच्च कृति माना जाता है। सममित चारबाग उद्यानों, सरू के वृक्षों और दर्पण-समान जलाशय के बीच खड़ा इसका मकराना संगमरमर भोर में गुलाबी, दोपहर में दुधिया श्वेत और संध्या के समय स्वर्णिम आभा बिखेरता है।\n\n" +
                    "स्मारक की प्रत्येक दीवार पर पिएत्रा ड्यूरा शैली की अद्भुत पच्चीकारी दिखाई देती है, जिसमें जैस्पर, जेड, फ़िरोज़ा और लाजवर्द जैसे बहुमूल्य रत्नों से नाजुक बेल-बूटे उकेरे गए हैं। मुख्य मेहराबों पर सुलेखित सुलेख और चारों कोनों पर हल्की बाहर की ओर झुकी मीनारें 17वीं शताब्दी की अद्भुत अभियांत्रिकी का प्रमाण हैं।\n\n" +
                    "पश्चिम दिशा में लाल बलुआ पत्थर की मस्जिद और पूर्व में ठीक वैसा ही 'जवाब' भवन पूरे परिसर को अद्वितीय संतुलन प्रदान करता है। विश्व के कोने-कोने से यात्री और कला प्रेमी इस जीवंत कविता को देखने यहाँ आते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "The Taj Mahal was commissioned in 1632 by Mughal Emperor Shah Jahan in enduring tribute to his beloved wife Arjumand Banu Begum, famously known as Mumtaz Mahal, who passed away during childbirth in Burhanpur. Under the chief architectural direction of Ustad Ahmad Lahori, more than 20,000 master stonecutters, calligraphers, dome builders, and inlay artists from across India, Persia, and Central Asia labored for over two decades to complete the complex around 1653. Marble was transported hundreds of kilometers from Makrana in Rajasthan by bullock carts and elephants, while semi-precious stones arrived from Tibet, Afghanistan, Sri Lanka, and Punjab.",
                "ताजमहल का निर्माण 1632 में मुगल सम्राट शाहजहाँ ने अपनी प्रिय बेगम अर्जुमंद बानो बेगम (मुमताज महल) की अमर स्मृति में प्रारंभ करवाया, जिनका निधन बुरहानपुर में हुआ था। मुख्य वास्तुकार उस्ताद अहमद लाहौरी के मार्गदर्शन में भारत, फारस और मध्य एशिया से आए 20,000 से अधिक कुशल शिल्पकारों, सुलेखकों और संगतराशों ने लगभग 22 वर्षों के अथक परिश्रम से 1653 के आसपास इसे पूर्ण किया। राजस्थान के मकराना से श्वेत संगमरमर और तिब्बत, अफ़गानिस्तान व श्रीलंका से बहुमूल्य रत्न यहाँ लाए गए थे।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Designated a UNESCO World Heritage Site in 1983 and named one of the New Seven Wonders of the World, the Taj Mahal remains India's most recognizable cultural icon. Strict eco-friendly measures inside the Taj Trapezium Zone—including battery-operated shuttles and mud-pack conservation treatments—preserve the marble's luster. Today, visitors experience serene dawn reflections, bustling craft lanes of Taj Ganj where descendants of original inlay artisans still carve marble, and the poetic skyline view across the river from Mehtab Bagh.",
                "1983 में यूनेस्को विश्व धरोहर घोषित और विश्व के सात नए अजूबों में शामिल ताजमहल आज भी भारतीय विरासत का सबसे प्रमुख प्रतीक है। इसके संगमरमर की चमक बनाए रखने के लिए आसपास के क्षेत्र में पर्यावरण-अनुकूल बैटरी वाहन और विशेष संरक्षण उपाय अपनाए जाते हैं। आज पर्यटक यहाँ शांत सूर्योदय का आनंद लेते हैं और पास के ताजगंज की गलियों में उन पारंपरिक कारीगरों के वंशजों से मिलते हैं जो आज भी संगमरमर पर पच्चीकारी की कला को जीवित रखे हुए हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrive at sunrise via the East Gate for soft golden light and gentle river mist.\n• Observe the optical illusion at the Great Gate (Darwaza-i-Rauza), where the monument appears larger as you step backward.\n• Walk along the elevated marble plinth to inspect fine floral pietra dura panels up close.\n• Visit Mehtab Bagh across the Yamuna in the late afternoon for an uncrowded silhouette reflection.\n• Carry minimal items and wear comfortable slip-on footwear for the marble terrace.",
                "• सुनहरी भोर की रोशनी और शांत वातावरण के लिए पूर्वी द्वार से सूर्योदय के समय पहुँचें।\n• मुख्य प्रवेश द्वार (दरवाज़ा-ए-रौज़ा) पर उस अद्भुत दृष्टि-भ्रम का अनुभव करें जहाँ पीछे हटने पर ताजमहल बड़ा प्रतीत होता है।\n• मुख्य चबूतरे की परिक्रमा करते हुए संगमरमर पर रत्नों की बारीक नक्काशी और सुलेख ध्यान से देखें।\n• शाम को यमुना पार मेहताब बाग से ताजमहल का शांत और भीड़-रहित प्रतिबिंब निहारें।\n• कम सामान रखें और संगमरमर के चबूतरे के लिए आरामदायक जूते-चप्पल पहनें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Pleasant winters & golden mists)", "अक्टूबर से मार्च (सुहावना मौसम और सुनहरी धुंध)"),
            howToReach = HowToReach(
                train = LocalizedText("Agra Cantt (AGC) is 6 km away; Gatimaan, Shatabdi, and Vande Bharat Express run directly from New Delhi.", "आगरा कैंट (AGC) 6 किमी दूर है; नई दिल्ली से गतिमान, शताब्दी और वंदे भारत एक्सप्रेस सीधी चलती हैं।"),
                flight = LocalizedText("Agra Airport (AGR) is 12 km away; Delhi IGI Airport connects smoothly in 3.5 hours via Yamuna Expressway.", "आगरा हवाई अड्डा (AGR) 12 किमी दूर है; दिल्ली IGI एयरपोर्ट यमुना एक्सप्रेसवे से 3.5 घंटे की दूरी पर है।"),
                bus = LocalizedText("Frequent luxury AC buses operate from Delhi, Jaipur, Mathura, and Lucknow to Agra ISBT.", "दिल्ली, जयपुर, मथुरा और लखनऊ से आगरा ISBT के लिए नियमित एसी बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Agra Fort (2.5 km)", "आगरा किला (2.5 किमी)"),
                LocalizedText("Mehtab Bagh Riverfront (7 km)", "मेहताब बाग (7 किमी)"),
                LocalizedText("Itimad-ud-Daulah Tomb (6 km)", "एत्माद-उद-दौला मकबरा (6 किमी)"),
                LocalizedText("Fatehpur Sikri (38 km)", "फतेहपुर सीकरी (38 किमी)")
            ),
            latitude = 27.1751,
            longitude = 78.0421,
            rating = 4.9,
            wikiTitle = "Taj_Mahal",
            commonsQuery = "Taj Mahal Agra architecture"
        ),
        TouristPlace(
            id = "in_hampi",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Hampi Group of Monuments", "हम्पी के ऐतिहासिक स्मारक"),
            region = LocalizedText("Vijayanagara, Karnataka", "विजयनगर, कर्नाटक"),
            tagline = LocalizedText(
                "Surreal boulder-strewn ruined capital of the mighty Vijayanagara Empire",
                "विशाल चट्टानों और तुंगभद्रा तट पर बसी विजयनगर साम्राज्य की भव्य प्राचीन राजधानी"
            ),
            overview = LocalizedText(
                "Spread across a dramatic surreal landscape of colossal balanced granite boulders, emerald banana plantations, and the winding Tungabhadra River, Hampi is one of Asia's most evocative open-air archaeological wonders. Over 1,600 surviving monuments—including towering gopurams, pillared pavilions, royal stables, and ancient marketplaces—tell the story of a once-glittering medieval metropolis.\n\n" +
                    "At the heart of the sacred center rises the living Virupaksha Temple, while the eastern bank showcases the Vittala Temple complex, famed for its iconic carved Stone Chariot and musical granite pillars that resonate with classical notes when gently tapped.\n\n" +
                    "Whether cycling between serene hilltop shrines or watching crimson sunsets from Matanga Hill, Hampi effortlessly blends raw geology with extraordinary South Indian artistry.",
                "तुंगभद्रा नदी के किनारे विशाल संतुलित ग्रेनाइट चट्टानों और हरे-भरे केले के बागानों के बीच फैला हम्पी एशिया के सबसे अद्भुत प्राचीन धरोहर स्थलों में से एक है। यहाँ बिखरे 1,600 से अधिक भव्य मंदिर, स्तंभित मंडप, शाही अस्तबल और प्राचीन बाजार एक गौरवशाली मध्यकालीन महानगर की कहानी कहते हैं।\n\n" +
                    "पवित्र क्षेत्र के केंद्र में जीवंत विरुपाक्ष मंदिर स्थित है, जबकि पूर्वी छोर पर विट्ठल मंदिर परिसर अपने प्रसिद्ध पाषाण रथ (स्टोन चैरियट) और संगीतमय स्तंभों के लिए विश्व विख्यात है, जिनसे हल्का स्पर्श करने पर शास्त्रीय स्वर निकलते हैं।\n\n" +
                    "साइकिल से प्राचीन मंडपों की सैर करना और मतंग पहाड़ी से लालिमामय सूर्यास्त निहारना हम्पी की यात्रा को अविस्मरणीय बना देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Mentioned in the Ramayana as Kishkindha, Hampi reached its zenith in the 14th to 16th centuries as Vijayanagara, the capital of the Vijayanagara Empire founded in 1336 by brothers Harihara I and Bukka Raya I. Under Emperor Krishnadevaraya (1509–1529), it ranked among the richest and largest cities on Earth, trading diamonds, spices, and Arabian horses with Persian and Portuguese merchants. Following the Battle of Talikota in 1565, the city was abandoned, leaving its granite masterpieces intact across the hills.",
                "रामायण में किष्किंधा के रूप में वर्णित हम्पी 14वीं से 16वीं शताब्दी के बीच विजयनगर साम्राज्य की भव्य राजधानी बना, जिसकी स्थापना 1336 में हरिहर प्रथम और बुक्का राय प्रथम ने की थी। सम्राट कृष्णदेवराय (1509-1529) के शासनकाल में यह विश्व के सबसे समृद्ध नगरों में गिना जाता था। 1565 के तालीकोटा युद्ध के बाद यह नगर उजड़ गया, लेकिन इसके पाषाण शिल्प आज भी गौरव की गवाही देते हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A celebrated UNESCO World Heritage Site, Hampi today welcomes heritage enthusiasts, photographers, rock-climbers, and spiritual pilgrims alike. Daily rituals continue uninterrupted at Virupaksha Temple, while the annual Hampi Utsav transforms the ancient stone arenas with classical music, dance, and puppetry. Across the river, quiet village lanes around Anegundi preserve rural Deccan hospitality and traditional coracle boat crossings.",
                "यूनेस्को विश्व धरोहर स्थल हम्पी आज इतिहास प्रेमियों, फोटोग्राफरों, रॉक-क्लाइंबरों और श्रद्धालुओं का प्रमुख केंद्र है। विरुपाक्ष मंदिर में आज भी पारंपरिक पूजा-अर्चना निरंतर होती है, जबकि वार्षिक 'हम्पी उत्सव' में प्राचीन पाषाण मंच शास्त्रीय नृत्य और संगीत से जीवंत हो उठते हैं। नदी पार अनेगुंडी के शांत गाँव और गोल कोरेकल नौका विहार पारंपरिक दक्कन संस्कृति का अनुभव कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Rent a bicycle or scooter to explore the Sacred Center and Royal Enclosure at an unhurried pace.\n• Climb Matanga Hill for sunrise or Hemakuta Hill for golden-hour views over Virupaksha's gopuram.\n• Do not miss the Stone Chariot at Vittala Temple, the Lotus Mahal, Elephant Stables, and Queen's Bath.\n• Cross the Tungabhadra River to Anegundi and Anjanadri Hill for panoramic boulder vistas.\n• Carry plenty of water, sun protection, and sturdy walking shoes for granite trails.",
                "• सेक्रेड सेंटर और रॉयल एनक्लोजर को आराम से घूमने के लिए साइकिल या स्कूटर किराए पर लें।\n• सूर्योदय के लिए मतंग पहाड़ी और सूर्यास्त के लिए हेमकूट पहाड़ी पर अवश्य चढ़ें।\n• विट्ठल मंदिर का पाषाण रथ, लोटस महल, हाथी अस्तबल और क्वींस बाथ मुख्य दर्शनीय स्थल हैं।\n• तुंगभद्रा नदी पार कर अनेगुंडी और अंजनाद्री पर्वत से घाटी का विहंगम दृश्य देखें।\n• चट्टानी रास्तों के लिए मजबूत जूते, धूप से बचाव और पर्याप्त पानी साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to February", "अक्टूबर से फरवरी"),
            howToReach = HowToReach(
                train = LocalizedText("Hosapete Junction (HPT) is 13 km away with overnight trains from Bengaluru, Hyderabad, and Goa.", "होसपेट जंक्शन (HPT) 13 किमी दूर है, जहाँ बेंगलुरु, हैदराबाद और गोवा से सीधी ट्रेनें आती हैं।"),
                flight = LocalizedText("Jindal Vijayanagar Airport (VDY) is 38 km away; Hubballi Airport (HBX) is 165 km.", "जिंदल विजयनगर एयरपोर्ट (VDY) 38 किमी और हुबली हवाई अड्डा 165 किमी दूर है।"),
                bus = LocalizedText("Overnight KSRTC and sleeper buses operate daily from Bengaluru (340 km), Goa, and Hyderabad.", "बेंगलुरु (340 किमी), गोवा और हैदराबाद से प्रतिदिन केएसआरटीसी व स्लीपर बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Anjanadri Hill (5 km)", "अंजनाद्री पर्वत (5 किमी)"),
                LocalizedText("Anegundi Heritage Village (6 km)", "अनेगुंडी धरोहर गाँव (6 किमी)"),
                LocalizedText("Tungabhadra Dam & Gardens (18 km)", "तुंगभद्रा बांध व उद्यान (18 किमी)")
            ),
            latitude = 15.3350,
            longitude = 76.4600,
            rating = 4.9,
            wikiTitle = "Hampi",
            commonsQuery = "Hampi temple ruins Karnataka"
        ),
        TouristPlace(
            id = "in_hawa_mahal",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Hawa Mahal & Pink City", "हवा महल और गुलाबी नगरी"),
            region = LocalizedText("Jaipur, Rajasthan", "जयपुर, राजस्थान"),
            tagline = LocalizedText(
                "Honeycomb five-story sandstone palace of 953 breeze-catching jharokhas",
                "953 झरोखों वाला पाँच मंजिला गुलाबी बलुआ पत्थर का अद्भुत 'हवाओं का महल'"
            ),
            overview = LocalizedText(
                "Rising like a delicate pink sandstone crown above Jaipur's lively Badi Chaupar bazaar, Hawa Mahal—the 'Palace of Winds'—is Rajasthan's most iconic architectural silhouette. Its dramatic pyramid-shaped five-story facade features 953 intricately latticed jharokha windows designed to channel cool breezes across the chambers even during fierce desert summers.\n\n" +
                    "Shaped to resemble the jeweled crown of Lord Krishna, the palace blends Rajputana sandstone grace with Mughal floral motifs, colored glass insets, and curved bangaldar roofs. Unlike conventional forts, Hawa Mahal has no front entrance; visitors enter from the rear courtyard and ascend gentle ramps connecting airy terraces.\n\n" +
                    "From its top Pavilion, sweeping views unfold over Jantar Mantar, City Palace, and the rugged Aravalli hills crowned by Nahargarh Fort.",
                "जयपुर के जीवंत बड़ी चौपड़ बाजार के ऊपर गुलाबी बलुआ पत्थर के मुकुट समान सुशोभित 'हवा महल' राजस्थान की स्थापत्य कला का सबसे प्रसिद्ध प्रतीक है। पिरामिड के आकार की इस पाँच मंजिला इमारत में 953 बारीक जालीदार झरोखे हैं, जो तेज गर्मी में भी महल के भीतर शीतल हवा का प्राकृतिक प्रवाह बनाए रखते हैं।\n\n" +
                    "भगवान श्रीकृष्ण के मुकुट के स्वरूप में निर्मित इस महल में राजपूताना और मुगल शैली का सुंदर समन्वय, रंगीन शीशों की कारीगरी और वक्र छतरियाँ दिखाई देती हैं। महल का प्रवेश पीछे के प्रांगण से होता है, जहाँ ढलानदार गलियारे आपको ऊपरी हवादार मंजिलों तक ले जाते हैं।\n\n" +
                    "ऊपरी झरोखों से जंतर मंतर, सिटी पैलेस और अरावली की पहाड़ियों पर स्थित नाहरगढ़ किले का अद्भुत नजारा दिखता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Built in 1799 by Maharaja Sawai Pratap Singh, grandson of Jaipur's founder Sawai Jai Singh II, and designed by master architect Lal Chand Ustad, Hawa Mahal served as an extension of the royal Zenana (women's chambers). Its primary purpose was to enable royal ladies observing the traditional purdah custom to witness bustling street festivals, royal processions, and everyday city life unseen through the finely carved latticework.",
                "इसका निर्माण 1799 में जयपुर के संस्थापक सवाई जयसिंह द्वितीय के पौत्र महाराजा सवाई प्रताप सिंह ने करवाया था और इसके वास्तुकार लालचंद उस्ताद थे। शाही ज़नाना कक्षों के विस्तार के रूप में बने इस महल का मुख्य उद्देश्य राजपरिवार की महिलाओं को पर्दा प्रथा का पालन करते हुए जालीदार झरोखों से उत्सवों, शाही जुलूसों और नगर जीवन का अवलोकन करने की सुविधा देना था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Part of UNESCO-listed Jaipur Walled City, Hawa Mahal sits at the pulsating cultural heart of Rajasthan. Morning sunlight turns its terracotta-pink sandstone into glowing rose gold while the surrounding Johari and Bapu bazaars hum with block-printed textiles, lac bangles, gemstone workshops, and aromatic Rajasthani sweets. Rooftop cafés right across the street offer unforgettable postcard angles of the entire facade.",
                "यूनेस्को विश्व धरोहर जयपुर परकोटे का केंद्र हवा महल आज भी राजस्थानी संस्कृति की जीवंत धड़कन है। सुबह की धूप में इसका गुलाबी पत्थर सुनहरी आभा से चमक उठता है, जबकि आसपास के जौहरी और बापू बाजारों में ब्लॉक-प्रिंट वस्त्र, लाख की चूड़ियाँ और पारंपरिक मिठाइयाँ सैलानियों को आकर्षित करती हैं। सामने की छतों पर बने कैफे से पूरा हवा महल बेहद भव्य दिखाई देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Photograph the eastern facade shortly after sunrise when direct golden light illuminates all 953 windows.\n• Climb up through the interior ramps to enjoy cool cross-ventilation and rainbow reflections from stained glass.\n• Pair your visit with adjacent City Palace and Jantar Mantar astronomical observatory on foot.\n• Stroll through Johari Bazaar for authentic Bandhani fabrics, blue pottery, and kulfi.",
                "• सूर्योदय के तुरंत बाद पूर्वी अग्रभाग की फोटोग्राफी करें जब सुनहरी किरणें सभी 953 झरोखों को जगमगा देती हैं।\n• अंदर के ढलानदार मार्गों से ऊपरी मंजिल तक जाएँ और रंगीन काँच व ठंडी हवा का आनंद लें।\n• पैदल ही पास स्थित सिटी पैलेस और जंतर मंतर वेधशाला की सैर करें।\n• जौहरी बाजार में बंधनी वस्त्र, ब्लू पॉटरी और पारंपरिक राजस्थानी व्यंजनों का स्वाद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Jaipur Junction (JP) is 4.5 km away with superfast links to Delhi, Mumbai, Agra, and Udaipur.", "जयपुर जंक्शन (JP) 4.5 किमी दूर है, जहाँ दिल्ली, मुंबई और आगरा से सीधी ट्रेनें आती हैं।"),
                flight = LocalizedText("Jaipur International Airport (JAI) is 12 km south, well connected across India.", "जयपुर अंतरराष्ट्रीय हवाई अड्डा (JAI) 12 किमी दूर है।"),
                bus = LocalizedText("Sindhi Camp Bus Stand (4 km) receives frequent RSRTC Volvo coaches from Delhi and Rajasthan cities.", "सिंधी कैंप बस स्टैंड (4 किमी) से दिल्ली और राजस्थान के सभी प्रमुख शहरों की बसें मिलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jantar Mantar Observatory (500 m)", "जंतर मंतर वेधशाला (500 मीटर)"),
                LocalizedText("City Palace Jaipur (600 m)", "सिटी पैलेस जयपुर (600 मीटर)"),
                LocalizedText("Amber Fort (9 km)", "आमेर किला (9 किमी)")
            ),
            latitude = 26.9239,
            longitude = 75.8267,
            rating = 4.8,
            wikiTitle = "Hawa_Mahal",
            commonsQuery = "Hawa Mahal Jaipur architecture"
        ),
        TouristPlace(
            id = "in_varanasi_ghats",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Varanasi Ghats & Kashi Vishwanath", "वाराणसी घाट एवं काशी विश्वनाथ"),
            region = LocalizedText("Varanasi, Uttar Pradesh", "वाराणसी, उत्तर प्रदेश"),
            tagline = LocalizedText(
                "Timeless sacred riverfront of dawn boats, ancient shrines & evening Ganga Aarti",
                "प्रातःकालीन नौका विहार, प्राचीन मंदिरों और भव्य गंगा आरती की अविनाशी नगरी"
            ),
            overview = LocalizedText(
                "Curving gracefully along the crescent bend of the holy River Ganga, Varanasi's 84 stone ghats form one of humanity's most mesmerizing spiritual amphitheaters. At first light, wooden rowboats glide past sandstone palaces, temple spires, yogis, and devotees offering prayers to the rising sun while temple bells echo over the water.\n\n" +
                    "At the sacred heart of the old city stands the gold-spired Shri Kashi Vishwanath Temple, one of the twelve revered Jyotirlingas of Lord Shiva, now linked directly to Lalita Ghat by a magnificent carved sandstone corridor.\n\n" +
                    "As dusk settles, Dashashwamedh Ghat transforms into a luminous spectacle of brass multi-tiered oil lamps, conch shells, incense clouds, and rhythmic Sanskrit chants during the grand evening Ganga Aarti.",
                "पावन गंगा के अर्धचंद्राकार तट पर फैले काशी के 84 पाषाण घाट मानव सभ्यता के सबसे अद्भुत आध्यात्मिक मंच का निर्माण करते हैं। भोर की पहली किरण के साथ लकड़ी की नावें प्राचीन महलों और मंदिरों के शिखरों के सामने तैरती हैं, जबकि घंटियों और वैदिक मंत्रों की गूँज वातावरण को दिव्य बना देती है।\n\n" +
                    "प्राचीन नगर के हृदय में भगवान शिव के द्वादश ज्योतिर्लिंगों में प्रमुख स्वर्ण-शिखर श्री काशी विश्वनाथ मंदिर विराजमान है, जो अब भव्य काशी विश्वनाथ धाम कॉरिडोर द्वारा सीधे गंगा तट से जुड़ा है।\n\n" +
                    "संध्या होते ही दशाश्वमेध घाट पर शंखनाद, धूप की सुगंध और बहु-स्तरीय पीतल के दीपों के साथ होने वाली भव्य गंगा आरती प्रत्येक यात्री के मन को भावविभोर कर देती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated in the Rigveda, Skanda Purana, and Buddhist chronicles as Kashi—'The City of Light'—Varanasi is among the world's oldest continuously inhabited cities, with archaeological roots stretching back over 3,000 years. Gautama Buddha delivered his first sermon nearby at Sarnath, while saints such as Adi Shankaracharya, Kabir, Tulsidas, and Ravidas shaped its enduring philosophical heritage. The present Kashi Vishwanath sanctum was built in 1780 by Queen Ahilyabai Holkar of Indore, and its spires were gold-plated by Maharaja Ranjit Singh in 1835.",
                "ऋग्वेद, स्कंद पुराण और बौद्ध ग्रंथों में 'प्रकाश की नगरी' काशी के रूप में वर्णित वाराणसी विश्व के सबसे प्राचीन जीवंत नगरों में से एक है, जिसका इतिहास 3,000 वर्षों से अधिक पुराना है। समीप ही सारनाथ में भगवान बुद्ध ने प्रथम उपदेश दिया था, तथा कबीर, तुलसीदास और रैदास जैसे संतों ने इस पावन भूमि को समृद्ध किया। वर्तमान काशी विश्वनाथ मंदिर का निर्माण 1780 में महारानी अहिल्याबाई होलकर ने कराया और 1835 में महाराजा रणजीत सिंह ने इसके शिखर पर स्वर्ण मढ़वाया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Varanasi pulses with classical Hindustani music, centuries-old Banarasi silk handloom weaving, vibrant street culinary traditions, and deep devotion. The revitalized Kashi Vishwanath Dham offers spacious plazas connecting pilgrims straight from a holy dip in the Ganga to the sanctum. Visitors experience an unforgettable contrast of contemplative riverfront dawns and energetic ancient galis filled with brass shops, silk looms, and earthen cups of spiced chai and malaiyyo.",
                "आज की काशी शास्त्रीय संगीत, विश्व प्रसिद्ध बनारसी रेशम बुनाई, पारंपरिक व्यंजनों और अगाध श्रद्धा का जीवंत संगम है। नवनिर्मित काशी विश्वनाथ धाम श्रद्धालुओं को गंगा स्नान से सीधे मंदिर दर्शन का सुगम मार्ग प्रदान करता है। पर्यटक यहाँ शांत प्रातःकालीन घाटों के साथ-साथ प्राचीन गलियों की जीवंतता, बनारसी साड़ियों के करघों और कुल्हड़ चाय व मलइयो का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take a sunrise wooden boat ride from Assi Ghat to Manikarnika Ghat to admire all historic ghats from the river.\n• Experience Subah-e-Banaras morning ragas at Assi Ghat and the grand evening Ganga Aarti at Dashashwamedh Ghat.\n• Walk the narrow heritage lanes of Vishwanath Gali and visit a traditional Banarasi silk weaving house.\n• Sample local delicacies including Banarasi paan, kachori sabzi, tamatar chaat, and winter malaiyyo.\n• Dress modestly inside temple zones and respect sacred cremation rituals at Manikarnika Ghat.",
                "• अस्सी घाट से मणिकर्णिका घाट तक प्रातःकालीन नौका विहार कर गंगा से सभी घाटों की भव्यता निहारें।\n• अस्सी घाट पर 'सुबह-ए-बनारस' के शास्त्रीय संगीत और दशाश्वमेध घाट की संध्या गंगा आरती में अवश्य शामिल हों।\n• विश्वनाथ गली की प्राचीन गलियों में घूमें और पारंपरिक बनारसी रेशम बुनकरों की कला देखें।\n• बनारसी पान, कचौड़ी-सब्ज़ी, टमाटर चाट और सर्दियों में मलइयो का स्वाद लेना न भूलें।\n• मंदिर परिसरों में शालीन वस्त्र पहनें और घाटों की आध्यात्मिक मर्यादा का सम्मान करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Dev Deepawali in Nov is magical)", "अक्टूबर से मार्च (नवंबर की देव दीपावली विशेष)"),
            howToReach = HowToReach(
                train = LocalizedText("Varanasi Junction (BSB) and Banaras (BSBS) offer direct rail connectivity to Delhi, Mumbai, Kolkata, and Chennai.", "वाराणसी जंक्शन (BSB) और बनारस स्टेशन देश के सभी प्रमुख शहरों से सीधे जुड़े हैं।"),
                flight = LocalizedText("Lal Bahadur Shastri International Airport (VNS) lies 26 km northwest of the ghats.", "लाल बहादुर शास्त्री अंतरराष्ट्रीय हवाई अड्डा (VNS) घाटों से 26 किमी दूर है।"),
                bus = LocalizedText("UPSRTC buses connect Varanasi seamlessly with Prayagraj, Ayodhya, Lucknow, and Bodh Gaya.", "प्रयागराज, अयोध्या, लखनऊ और बोधगया से नियमित बस सेवा उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sarnath Buddhist Deer Park (10 km)", "सारनाथ बौद्ध स्थल (10 किमी)"),
                LocalizedText("Assi Ghat (3 km)", "अस्सी घाट (3 किमी)"),
                LocalizedText("Ramnagar Fort (14 km)", "रामनगर किला (14 किमी)")
            ),
            latitude = 25.3068,
            longitude = 83.0104,
            rating = 4.9,
            wikiTitle = "Varanasi",
            commonsQuery = "Varanasi ghats Ganga Aarti"
        ),
        TouristPlace(
            id = "in_golden_temple",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Golden Temple (Harmandir Sahib)", "स्वर्ण मंदिर (श्री हरमंदिर साहिब)"),
            region = LocalizedText("Amritsar, Punjab", "अमृतसर, पंजाब"),
            tagline = LocalizedText(
                "Luminous golden Sikh sanctum shimmering in the sacred Amrit Sarovar",
                "पावन अमृत सरोवर के मध्य स्वर्णिम आभा बिखेरता विश्व प्रसिद्ध गुरुद्वारा"
            ),
            overview = LocalizedText(
                "Floating serenely at the center of the sparkling Amrit Sarovar ('Pool of Nectar'), Sri Harmandir Sahib—affectionately known worldwide as the Golden Temple—is the spiritual heart of Sikhism and an enduring beacon of universal brotherhood. Encased in gleaming gold leaf over inlaid white marble, its reflection shimmers day and night while soulful Gurbani kirtan drifts continuously across the marble parikrama.\n\n" +
                    "Four wide entrances facing north, south, east, and west symbolize complete openness to people of every faith, background, and walk of life. The temple itself sits a few steps lower than the surrounding streets, encouraging every pilgrim to descend in humility.\n\n" +
                    "Beside the sarovar operates the Guru Ka Langar, the world's largest free community kitchen, where volunteers serve warm, nutritious vegetarian meals to over 100,000 visitors daily.",
                "निर्मल 'अमृत सरोवर' के मध्य शांतिपूर्वक विराजमान श्री हरमंदिर साहिब—जिसे विश्व भर में स्वर्ण मंदिर के नाम से जाना जाता है—सिख धर्म का सर्वोच्च आध्यात्मिक केंद्र और मानवता व समानता का अनुपम प्रतीक है। श्वेत संगमरमर और स्वर्ण पत्रों से सुसज्जित इसका प्रतिबिंब जल में दिन-रात झिलमिलाता है और निरंतर गूँजता गुरबाणी कीर्तन मन को असीम शांति देता है।\n\n" +
                    "चारों दिशाओं में खुले चार प्रवेश द्वार सभी धर्मों और वर्गों के लोगों के स्वागत का प्रतीक हैं। मंदिर का तल आसपास की गलियों से थोड़ा नीचे बनाया गया है, जो विनम्रता के साथ प्रवेश करने का संदेश देता है।\n\n" +
                    "परिसर में विश्व की सबसे बड़ी निःशुल्क सामुदायिक रसोई 'गुरु का लंगर' संचालित होती है, जहाँ सेवादार प्रतिदिन एक लाख से अधिक श्रद्धालुओं को प्रेमपूर्वक भोजन कराते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "The sacred pool was excavated in 1577 by the fourth Sikh Guru, Guru Ram Das, founding the city of Amritsar. His successor, Guru Arjan Dev, envisioned and built the sanctum in 1589, notably inviting Sufi saint Hazrat Mian Mir of Lahore to lay the foundation stone as a symbol of interfaith harmony. In 1604, Guru Arjan Dev installed the Adi Granth inside. After 18th-century reconstructions, Maharaja Ranjit Singh adorned the upper floors in pure gold leaf in the early 1800s.",
                "पावन अमृत सरोवर की खुदाई 1577 में चौथे सिख गुरु, गुरु रामदास जी ने करवाई और अमृतसर नगर की नींव रखी। पाँचवें गुरु, गुरु अर्जन देव जी ने 1589 में मंदिर का निर्माण प्रारंभ कराया और धार्मिक सद्भाव के प्रतीक के रूप में सूफी संत हज़रत मियाँ मीर से इसकी आधारशिला रखवाई। 1604 में यहाँ आदि ग्रंथ का प्रकाश किया गया। बाद में 19वीं सदी के आरंभ में महाराजा रणजीत सिंह ने इसकी ऊपरी मंजिलों पर शुद्ध स्वर्ण जड़वाया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Sri Harmandir Sahib inspires millions with selfless community service (Seva), spotless cleanliness, and deep serenity. Visitors from all nations sit side by side on woven mats inside the Langar Hall, help roll rotis or wash dishes in joyful volunteerism, and witness the deeply moving Palki Sahib ceremony as the Guru Granth Sahib is carried ceremonially in procession at dawn and dusk.",
                "आज श्री हरमंदिर साहिब निस्वार्थ सेवा, स्वच्छता और आध्यात्मिक शांति का जीवंत उदाहरण है। देश-विदेश से आए यात्री लंगर हॉल में एक ही पंक्ति (पंगत) में बैठकर प्रसाद ग्रहण करते हैं और सेवा में हाथ बंटाते हैं। प्रातः और रात्रि में गुरु ग्रंथ साहिब की भव्य 'पालकी साहिब' सवारी का दृश्य अत्यंत भावपूर्ण होता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit both during peaceful pre-dawn light and after sunset when golden reflections illuminate the entire sarovar.\n• Cover your head with a scarf or headscarf (provided at entrances) and wash your feet before entering the marble courtyard.\n• Experience the humbling warmth of Guru Ka Langar and consider volunteering briefly in the kitchen.\n• Explore the revitalized Heritage Street leading from Town Hall to the main plaza and visit Jallianwala Bagh nearby.",
                "• शांत भोर और रात्रि की स्वर्णिम रोशनी—दोनों समय दर्शन अवश्य करें।\n• प्रवेश से पूर्व सिर ढकें (रुमाल प्रवेश द्वार पर उपलब्ध रहते हैं) और पवित्र जल में चरण धोकर परिक्रमा करें।\n• गुरु का लंगर अवश्य छकें और संभव हो तो रसोई में कुछ समय सेवा का पुण्य अनुभव करें।\n• पास ही स्थित हेरिटेज स्ट्रीट, जलियांवाला बाग और पारंपरिक अमृतसरी कुलचे का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Amritsar Junction (ASR) is just 2 km away with Shatabdi, Vande Bharat, and Golden Temple Mail trains.", "अमृतसर जंक्शन (ASR) मात्र 2 किमी दूर है, जहाँ दिल्ली व मुंबई से सीधी ट्रेनें आती हैं।"),
                flight = LocalizedText("Sri Guru Ram Dass Jee International Airport (ATQ) is 13 km away with domestic & international flights.", "श्री गुरु रामदास जी अंतरराष्ट्रीय हवाई अड्डा (ATQ) 13 किमी दूर है।"),
                bus = LocalizedText("Frequent Volvo and PRTC buses run from Chandigarh, Delhi, Jammu, and Dharamshala.", "चंडीगढ़, दिल्ली, जम्मू और धर्मशाला से नियमित वोल्वो बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jallianwala Bagh Memorial (400 m)", "जलियांवाला बाग स्मारक (400 मीटर)"),
                LocalizedText("Partition Museum (1.2 km)", "विभाजन संग्रहालय (1.2 किमी)"),
                LocalizedText("Attari–Wagah Border Ceremony (30 km)", "अटारी-वाघा सीमा परेड (30 किमी)")
            ),
            latitude = 31.6200,
            longitude = 74.8765,
            rating = 5.0,
            wikiTitle = "Golden_Temple",
            commonsQuery = "Golden Temple Amritsar Harmandir Sahib"
        ),
        TouristPlace(
            id = "in_kedarnath",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Kedarnath Temple", "केदारनाथ धाम"),
            region = LocalizedText("Rudraprayag, Uttarakhand", "रुद्रप्रयाग, उत्तराखंड"),
            tagline = LocalizedText(
                "High-altitude Himalayan stone Jyotirlinga framed by towering snow peaks",
                "बर्फीले हिमालयी शिखरों के मध्य 3,583 मीटर की ऊँचाई पर स्थित पावन ज्योतिर्लिंग"
            ),
            overview = LocalizedText(
                "Cradled at 3,583 meters in the dramatic Mandakini River valley against the gleaming wall of Kedarnath Dome and Mount Kedar, Kedarnath is the highest and most dramatic of Lord Shiva's twelve sacred Jyotirlingas. Built from massive interlocking gray ashlar granite blocks, the ancient temple stands in awe-inspiring solitude amid alpine meadows and glacial peaks.\n\n" +
                    "Reaching the shrine requires a deeply rewarding 16 km mountain pilgrimage trek from Gaurikund past cascading waterfalls, prayer-chanting pilgrims, and misty rhododendron slopes. Stepping onto the temple courtyard as clouds part to reveal snow-clad Himalayan giants feels profoundly otherworldly.\n\n" +
                    "Every evening, the valley resonates with conch shells, rhythmic drums, and devotional chants during the sacred Sandhya Aarti beneath crisp starry skies.",
                "मंदाकिनी नदी की भव्य घाटी में 3,583 मीटर की ऊँचाई पर केदारनाथ डोम की बर्फीली चोटियों की गोद में बसा केदारनाथ धाम भगवान शिव के बारह ज्योतिर्लिंगों में सर्वाधिक ऊँचा और दिव्य है। विशाल भूरे ग्रेनाइट शिलाखंडों को बिना चूने के आपस में जोड़कर निर्मित यह प्राचीन मंदिर हिमालयी वास्तुकला का चमत्कार है।\n\n" +
                    "गौरीकुंड से लगभग 16 किमी की पैदल पहाड़ी यात्रा झरनों, देवदार ढलानों और 'हर हर महादेव' के जयघोष के बीच श्रद्धालुओं को अद्भुत आध्यात्मिक ऊर्जा से भर देती है। जब बादल छंटते हैं और मंदिर के पीछे हिमशिखर चमक उठते हैं, तो दृश्य अलौकिक प्रतीत होता है।\n\n" +
                    "संध्या के समय शंखनाद, डमरू और आरती के स्वरों से पूरी हिमालयी घाटी भक्तिमय हो जाती है।"
            ),
            historyAndOrigin = LocalizedText(
                "According to the Mahabharata, the Pandavas sought Lord Shiva's blessings in the Himalayas to atone after the Kurukshetra war. Eluding them in the form of a bull (Nandi), Shiva dived into the earth at Kedarnath, leaving behind the sacred hump worshiped today as a conical lingam. The current monumental stone edifice was revived and consecrated in the 8th century CE by philosopher-saint Adi Shankaracharya, whose samadhi lies right behind the temple.",
                "महाभारत की कथा के अनुसार कुरुक्षेत्र युद्ध के पश्चात पांडव भगवान शिव के दर्शन और आशीर्वाद हेतु हिमालय पहुँचे। शिव जी ने बैल का रूप धारण कर भूमि में अंतर्ध्यान होने का प्रयास किया, जहाँ उनका पृष्ठ भाग (कूबड़) केदारनाथ में पावन ज्योतिर्लिंग के रूप में प्रकट हुआ। वर्तमान भव्य पाषाण मंदिर का जीर्णोद्धार 8वीं शताब्दी में आदि गुरु शंकराचार्य द्वारा किया गया था, जिनकी समाधि मंदिर के ठीक पीछे स्थित है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A cornerstone of Uttarakhand's revered Chota Char Dham pilgrimage, Kedarnath remains open during the snow-free Himalayan months (typically late April/May through Diwali in October/November) before winter blizzards bury the valley under feet of snow, when the deity is ceremonially carried to Ukhimath. The resilient stone temple miraculously withstood the 2013 glacial flood protected by the massive Bhim Shila boulder, and now features a thoughtfully rebuilt stone plaza and Adi Shankaracharya Samadhi.",
                "उत्तराखंड की पावन छोटा चार धाम यात्रा का प्रमुख स्तंभ केदारनाथ धाम ग्रीष्मकाल (मई से दीपावली) में श्रद्धालुओं के लिए खुला रहता है, जबकि शीतकाल में भारी हिमपात के कारण बाबा केदार की डोली ऊखीमठ ले जाई जाती है। 2013 की आपदा में विशाल 'भीम शिला' ने चमत्कारिक रूप से मंदिर की रक्षा की। आज नवनिर्मित भव्य प्रांगण और आदि शंकराचार्य समाधि स्थल श्रद्धालुओं को सुगम और दिव्य अनुभव देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Acclimatize well at Guptkashi or Sonprayag and pack layered thermal woolens, rain poncho, and waterproof trekking boots.\n• Begin the 16 km trek from Gaurikund early in the morning to enjoy clear skies before afternoon clouds roll in.\n• Visit Bhim Shila behind the sanctum, the newly sculpted Adi Shankaracharya Samadhi, and the serene Bhairavnath Temple overlooking the valley.\n• Stay hydrated, pace your climb slowly due to high altitude, and complete mandatory Uttarakhand Char Dham Yatra registration before travel.",
                "• ऊँचाई के अनुकूलन हेतु गुप्तकाशी या सोनप्रयाग में विश्राम करें और गर्म ऊनी कपड़े, रेनकोट तथा मजबूत ट्रेकिंग जूते अवश्य साथ रखें।\n• दोपहर के बादल घिरने से पहले स्पष्ट पर्वतीय दृश्य देखने के लिए गौरीकुंड से प्रातःकाल यात्रा आरंभ करें।\n• मंदिर के पीछे स्थित पावन भीम शिला, आदि शंकराचार्य समाधि और घाटी के ऊपर स्थित भैरवनाथ मंदिर के दर्शन अवश्य करें।\n• अधिक ऊँचाई पर धीरे-धीरे चलें, पर्याप्त पानी पिएँ और यात्रा से पहले उत्तराखंड चार धाम पंजीकरण करा लें।"
            ),
            bestTimeToVisit = LocalizedText("May to June & September to October", "मई से जून और सितंबर से अक्टूबर"),
            howToReach = HowToReach(
                train = LocalizedText("Rishikesh (YNRK) and Haridwar (HW) are the nearest major railheads (~215–240 km to Gaurikund).", "ऋषिकेश (YNRK) और हरिद्वार (HW) निकटतम प्रमुख रेलवे स्टेशन हैं (गौरीकुंड लगभग 215-240 किमी)।"),
                flight = LocalizedText("Jolly Grant Airport, Dehradun (DED) is 238 km away; seasonal helicopter shuttles fly from Phata, Sersi, and Guptkashi.", "जॉली ग्रांट एयरपोर्ट, देहरादून (DED) 238 किमी दूर है; फाटा, सेरसी और गुप्तकाशी से हेलीकॉप्टर सेवा उपलब्ध है।"),
                bus = LocalizedText("GMOU and UTC buses travel from Haridwar and Rishikesh to Sonprayag, followed by local shuttle to Gaurikund and 16 km trek.", "हरिद्वार व ऋषिकेश से सोनप्रयाग तक बसें चलती हैं, जहाँ से गौरीकुंड पहुँचकर 16 किमी की पैदल यात्रा करनी होती है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Bhairavnath Temple Ridge (800 m)", "भैरवनाथ मंदिर (800 मीटर)"),
                LocalizedText("Vasuki Tal Glacial Lake (8 km trek)", "वासुकी ताल हिमझील (8 किमी ट्रेक)"),
                LocalizedText("Triyuginarayan Temple (28 km from Sonprayag)", "त्रियुगीनारायण मंदिर (28 किमी)")
            ),
            latitude = 30.7352,
            longitude = 79.0669,
            rating = 5.0,
            wikiTitle = "Kedarnath_Temple",
            commonsQuery = "Kedarnath Temple Uttarakhand Himalayas"
        ),
        TouristPlace(
            id = "in_jim_corbett",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Jim Corbett National Park", "जिम कॉर्बेट राष्ट्रीय उद्यान"),
            region = LocalizedText("Nainital, Uttarakhand", "नैनीताल, उत्तराखंड"),
            tagline = LocalizedText(
                "India's oldest national park and legendary Himalayan foothill tiger reserve",
                "भारत का प्रथम राष्ट्रीय उद्यान और हिमालय की तलहटी में बसा प्रसिद्ध बाघ अभयारण्य"
            ),
            overview = LocalizedText(
                "Cradled where the rugged Shivalik foothills meet the meandering Ramganga River, Jim Corbett National Park encompasses over 520 square kilometers of dense sal forests, riverine islands, marshy depressions, and sun-dappled chaurs (grasslands). It is one of the finest places on Earth to track the majestic Royal Bengal Tiger in its natural Himalayan terai habitat.\n\n" +
                    "Beyond tigers, Corbett's rich ecosystems shelter large herds of wild Asian elephants, spotted chital and sambar deer, leopards, gharials, mugger crocodiles, and more than 600 resident and migratory bird species including great hornbills and crested serpent eagles.\n\n" +
                    "Divided into distinct safari zones—Dhikala, Bijrani, Jhirna, Dhela, and Durga Devi—each track offers its own dramatic shift from mist-veiled forest corridors to wide riverfront savannahs.",
                "शिवालिक की पहाड़ियों और कल-कल बहती रामगंगा नदी के संगम पर 520 वर्ग किमी से अधिक क्षेत्र में फैला जिम कॉर्बेट राष्ट्रीय उद्यान घने साल वनों, घास के मैदानों (चौड़) और नदी द्वीपों से समृद्ध है। यह रॉयल बंगाल टाइगर को उसके प्राकृतिक आवास में देखने के लिए विश्व के सर्वश्रेष्ठ स्थलों में से एक है।\n\n" +
                    "बाघों के अलावा यहाँ जंगली एशियाई हाथियों के बड़े झुंड, चीतल, सांभर, तेंदुए, घड़ियाल और 600 से अधिक पक्षी प्रजातियाँ निवास करती हैं।\n\n" +
                    "ढिकाला, बिजरानी, झिरना, ढेला और दुर्गा देवी जैसे विभिन्न सफारी ज़ोन हर यात्रा को घने जंगलों से लेकर विस्तृत नदी घाटियों तक अनोखे रोमांच से भर देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Established in 1936 as Hailey National Park—the first national park on the Asian mainland—the reserve owed its creation largely to British-Indian hunter-turned-conservationist Edward James 'Jim' Corbett, whose books celebrated Kumaon's wildlife and people. Renamed in his honor in 1957, Corbett made conservation history again on April 1, 1973, when India formally launched Project Tiger from Dhikala to save the Bengal tiger from extinction.",
                "1936 में 'हैली नेशनल पार्क' के रूप में स्थापित यह एशिया महाद्वीप का पहला राष्ट्रीय उद्यान था। इसके संरक्षण में प्रसिद्ध प्रकृति प्रेमी एडवर्ड जेम्स 'जिम' कॉर्बेट का अमूल्य योगदान रहा, जिनके सम्मान में 1957 में इसका नाम जिम कॉर्बेट राष्ट्रीय उद्यान रखा गया। 1 अप्रैल 1973 को यहीं ढिकाला से भारत के ऐतिहासिक 'प्रोजेक्ट टाइगर' का शुभारंभ हुआ था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Jim Corbett boasts one of the highest tiger densities in India and stands as a global model for community-supported wildlife conservation. Eco-resorts along the Kosi River celebrate Kumaoni cuisine and folk hospitality, while strict vehicle quotas and trained local naturalist guides keep wildlife habitats peaceful and thriving for visitors year after year.",
                "आज जिम कॉर्बेट में भारत के सर्वाधिक बाघ घनत्वों में से एक पाया जाता है और यह वन्यजीव संरक्षण का वैश्विक आदर्श है। कोसी नदी के किनारे बसे इको-रिसॉर्ट्स में कुमाऊँनी आतिथ्य व संस्कृति की झलक मिलती है, जबकि प्रशिक्षित स्थानीय गाइड सैलानियों को जंगल के अद्भुत पारिस्थितिकी तंत्र से परिचित कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Book official zone permits well in advance—Dhikala is iconic for vast grasslands and elephants, while Bijrani is famed for dense sal forest tiger sightings.\n• Wear earthy tones (olive, khaki, brown) and carry binoculars to spot vibrant Himalayan kingfishers and eagles.\n• Maintain quiet observation on safari trails so you can hear alarm calls of spotted deer and langurs signaling a predator nearby.\n• Visit the historic Jim Corbett Museum at Kaladhungi and scenic Garjiya Devi Temple perched on a mid-river rock.",
                "• सफारी के लिए आधिकारिक ज़ोन परमिट पहले से बुक कर लें—ढिकाला विशाल घास के मैदानों और हाथियों के लिए तथा बिजरानी बाघ दर्शन के लिए प्रसिद्ध है।\n• जंगल के अनुकूल हल्के भूरे या हरे वस्त्र पहनें और पक्षी दर्शन के लिए दूरबीन साथ रखें।\n• सफारी के दौरान शांति बनाए रखें ताकि चीतल और लंगूरों की चेतावनी ध्वनियों से बाघ की उपस्थिति का आभास हो सके।\n• कालाढूंगी स्थित जिम कॉर्बेट संग्रहालय और कोसी नदी के मध्य स्थित गर्जिया देवी मंदिर अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("November to June (Dhikala open mid-Nov to mid-Jun)", "नवंबर से जून (ढिकाला मध्य नवंबर से मध्य जून)"),
            howToReach = HowToReach(
                train = LocalizedText("Ramnagar Railway Station (RMR) is 12 km from park gates with direct trains from Old Delhi.", "रामनगर रेलवे स्टेशन (RMR) उद्यान के द्वार से 12 किमी दूर है जहाँ दिल्ली से सीधी ट्रेनें आती हैं।"),
                flight = LocalizedText("Pantnagar Airport (PGH) is 80 km away; Dehradun Airport is 150 km.", "पंतनगर हवाई अड्डा (PGH) 80 किमी और देहरादून एयरपोर्ट 150 किमी दूर है।"),
                bus = LocalizedText("Frequent buses and cabs link Delhi (245 km), Nainital (65 km), and Haldwani to Ramnagar.", "दिल्ली (245 किमी), नैनीताल (65 किमी) और हल्द्वानी से रामनगर के लिए नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Garjiya Devi River Temple (14 km)", "गर्जिया देवी मंदिर (14 किमी)"),
                LocalizedText("Corbett Waterfall (25 km)", "कॉर्बेट जलप्रपात (25 किमी)"),
                LocalizedText("Nainital Lake Town (65 km)", "नैनीताल झील (65 किमी)")
            ),
            latitude = 29.5300,
            longitude = 78.7747,
            rating = 4.8,
            wikiTitle = "Jim_Corbett_National_Park",
            commonsQuery = "Jim Corbett National Park wildlife landscape"
        ),
        TouristPlace(
            id = "in_kaziranga",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Kaziranga National Park", "काजीरंगा राष्ट्रीय उद्यान"),
            region = LocalizedText("Golaghat & Nagaon, Assam", "गोलाघाट व नगांव, असम"),
            tagline = LocalizedText(
                "UNESCO Brahmaputra floodplain refuge of the Great Indian One-Horned Rhino",
                "ब्रह्मपुत्र के मैदानों में एक सींग वाले भारतीय गैंडे का विश्व प्रसिद्ध यूनेस्को अभयारण्य"
            ),
            overview = LocalizedText(
                "Stretching across fertile alluvial plains sculpted every monsoon by the mighty Brahmaputra River, Kaziranga National Park is Northeast India's greatest natural treasure. Tall emerald elephant grass, shimmering beels (oxbow wetlands), and tropical broadleaf woodlands shelter more than two-thirds of the entire world's Great Indian One-Horned Rhinoceroses.\n\n" +
                    "As golden morning mist lifts off the marshlands, safari travelers routinely watch armored rhinos grazing calmly beside wild Asiatic water buffalo, swamp deer (barasingha), herds of wild elephants, and soaring Pallas's fish eagles.\n\n" +
                    "Kaziranga is also a designated Tiger Reserve and Important Bird Area, offering an unforgettable blend of wildlife adventure and Assam's lush surrounding tea estates.",
                "ब्रह्मपुत्र नदी के उपजाऊ बाढ़ के मैदानों में फैला काजीरंगा राष्ट्रीय उद्यान पूर्वोत्तर भारत का सबसे अनमोल प्राकृतिक खजाना है। ऊँची हरी हाथी घास, शांत आर्द्रभूमि (बील) और घने जंगल विश्व के दो-तिहाई से अधिक एक सींग वाले भारतीय गैंडों का सुरक्षित घर हैं।\n\n" +
                    "प्रातःकालीन धुंध छंटते ही सफारी यात्रियों को शांत चरते गैंडों के साथ जंगली भैंसें, बारहसिंगा, जंगली हाथियों के झुंड और दुर्लभ प्रवासी पक्षियों के अद्भुत दर्शन होते हैं।\n\n" +
                    "यह एक प्रमुख टाइगर रिजर्व भी है, जिसके चारों ओर फैले असम के हरे-भरे चाय बागान इस यात्रा को और भी मनमोहक बना देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "In 1904, Mary Curzon—wife of Viceroy Lord Curzon—visited the hills of Assam hoping to see a rhinoceros, only to find the species on the brink of extinction with barely a dozen surviving. Her urgent appeal led to Kaziranga's protection as a Proposed Reserve Forest in 1905. Declared a National Park in 1974 and inscribed as a UNESCO World Heritage Site in 1985, Kaziranga's rhino population has rebounded triumphantly to over 2,600 individuals.",
                "1904 में लॉर्ड कर्जन की पत्नी मैरी कर्जन असम यात्रा पर आईं और गैंडों की तेजी से घटती संख्या देखकर चिंतित हुईं। उनके प्रयासों से 1905 में काजीरंगा को आरक्षित वन घोषित किया गया। 1974 में यह राष्ट्रीय उद्यान बना और 1985 में यूनेस्को विश्व धरोहर में शामिल हुआ। सफल संरक्षण के कारण यहाँ गैंडों की संख्या बढ़कर 2,600 से अधिक हो चुकी है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Kaziranga is celebrated globally as one of Asia's proudest wildlife conservation triumphs. Surrounded by organic Assamese tea gardens and vibrant Karbi and Mising villages, visitors experience traditional Assamese thalis, Bihu folk performances, and handwoven Muga silk crafts right outside the park's Kohora, Bagori, Agoratoli, and Burapahar ranges.",
                "आज काजीरंगा को एशिया के सबसे सफल वन्यजीव संरक्षण अभियानों में गिना जाता है। कोहोरा, बागोरी, अगोराटोली और बुरापहाड़ रेंज के बाहर स्थित असमिया चाय बागान, कार्बी व मिसिंग गाँवों का लोकनृत्य (बिहू), पारंपरिक असमिया भोजन और प्रसिद्ध मूंगा रेशम हस्तशिल्प पर्यटकों को समृद्ध सांस्कृतिक अनुभव देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Explore both Central Range (Kohora) for open rhino wetlands and Eastern Range (Agoratoli) for extraordinary birdlife.\n• Carry a zoom lens and binoculars—rhinos, swamp deer, and wild buffalo are often spotted clearly in morning light.\n• Pair your safari with a visit to Kaziranga National Orchid and Biodiversity Park featuring over 500 rare Northeast orchids.\n• Drive through adjoining Hathikuli organic tea gardens and savor freshly brewed Assam black tea.",
                "• गैंडों और विस्तृत आर्द्रभूमि के लिए सेंट्रल रेंज (कोहोरा) तथा दुर्लभ पक्षियों के लिए ईस्टर्न रेंज (अगोराटोली) की सफारी करें।\n• सुबह की सुनहरी रोशनी में स्पष्ट वन्यजीव दर्शन के लिए दूरबीन और कैमरा साथ रखें।\n• 500 से अधिक दुर्लभ ऑर्किड फूलों वाले काजीरंगा ऑर्किड एवं जैव-विविधता पार्क को अवश्य देखें।\n• पास के हाथीकुली जैविक चाय बागान में टहलें और ताज़ा असमिया चाय का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("November to April (Dry season after monsoon floods)", "नवंबर से अप्रैल (मानसून के बाद का सुखद मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Furkating Junction (FKG) is 75 km away; Guwahati Railway Station offers nationwide connectivity.", "फुरकाटिंग जंक्शन (FKG) 75 किमी दूर है; गुवाहाटी स्टेशन देश के सभी भागों से जुड़ा है।"),
                flight = LocalizedText("Jorhat Airport (JRH) is 97 km east; Guwahati International Airport (GAU) is 217 km west.", "जोरहाट हवाई अड्डा (JRH) 97 किमी और गुवाहाटी अंतरराष्ट्रीय एयरपोर्ट 217 किमी दूर है।"),
                bus = LocalizedText("ASTC deluxe buses and taxis run frequently along NH-37 from Guwahati (~4.5 hrs) straight to Kohora.", "गुवाहाटी से NH-37 द्वारा कोहोरा गेट तक नियमित ASTC बसें व टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kaziranga Orchid & Biodiversity Park (3 km)", "काजीरंगा ऑर्किड पार्क (3 किमी)"),
                LocalizedText("Hathikuli Tea Estate (5 km)", "हाथीकुली चाय बागान (5 किमी)"),
                LocalizedText("Majuli River Island (115 km)", "माजुली नदी द्वीप (115 किमी)")
            ),
            latitude = 26.5775,
            longitude = 93.1711,
            rating = 4.9,
            wikiTitle = "Kaziranga_National_Park",
            commonsQuery = "Kaziranga National Park Assam rhinoceros"
        ),
        TouristPlace(
            id = "in_ranthambore",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Ranthambore National Park", "रणथंभौर राष्ट्रीय उद्यान"),
            region = LocalizedText("Sawai Madhopur, Rajasthan", "सवाई माधोपुर, राजस्थान"),
            tagline = LocalizedText(
                "Dramatic wilderness where royal Bengal tigers roam past ancient hilltop fort ruins",
                "प्राचीन पहाड़ी दुर्ग और झीलों के बीच रॉयल बंगाल टाइगर का अद्भुत साम्राज्य"
            ),
            overview = LocalizedText(
                "Framed by the rugged cliffs where the Aravalli and Vindhya mountain ranges collide, Ranthambore National Park offers one of the most photogenic wildlife settings on Earth. Here, wild Bengal tigers pad silently past moss-covered sandstone cenotaphs, ancient banyan trees, and serene Padam Talao and Rajbagh lakes.\n\n" +
                    "Crowning a steep rocky plateau inside the park stands the UNESCO-listed 10th-century Ranthambore Fort, giving travelers a rare fusion of Rajput military history and untamed forest adventure in a single destination.\n\n" +
                    "Along with famous tiger lineages, the deciduous dhok forests are home to marsh crocodiles, leopards, sloth bears, striped hyenas, sambar deer, and vibrant peacocks.",
                "अरावली और विंध्य पर्वतमालाओं के संगम पर बसा रणथंभौर राष्ट्रीय उद्यान विश्व के सबसे मनोरम वन्यजीव स्थलों में से एक है। यहाँ रॉयल बंगाल टाइगर प्राचीन पाषाण छतरियों, विशाल बरगद के पेड़ों और पद्म तालाब व राजबाग झीलों के किनारे स्वच्छंद विचरण करते दिखाई देते हैं।\n\n" +
                    "उद्यान के मध्य ऊँची पहाड़ी पर 10वीं सदी का यूनेस्को विश्व धरोहर रणथंभौर किला स्थित है, जो एक ही स्थान पर राजपूत वीरता के इतिहास और वन्यजीव रोमांच का अनूठा संगम प्रस्तुत करता है।\n\n" +
                    "बाघों के साथ यहाँ के धोक वनों में तेंदुए, भालू, मगरमच्छ, सांभर, चीतल और रंग-बिरंगे मोर बड़ी संख्या में देखने को मिलते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "For centuries, the dense forests surrounding Ranthambore Fort served as the private hunting grounds of the Maharajas of Jaipur. Recognizing its extraordinary biodiversity, the region was declared Sawai Madhopur Game Sanctuary in 1955, included among the inaugural Project Tiger reserves in 1973, and elevated to a National Park in 1980. The hilltop Ranthambore Fort itself dates back to the Chauhan dynasty in 944 CE and witnessed legendary sieges under Rao Hammir Dev.",
                "सदियों तक रणथंभौर के घने जंगल जयपुर के महाराजाओं के निजी शिकारगाह रहे। इसकी जैव-विविधता के संरक्षण हेतु 1955 में इसे सवाई माधोपुर अभयारण्य घोषित किया गया, 1973 में इसे प्रोजेक्ट टाइगर में शामिल किया गया और 1980 में यह राष्ट्रीय उद्यान बना। पहाड़ी पर स्थित रणथंभौर किला 944 ईस्वी में चौहान वंश द्वारा निर्मित है और राव हम्मीर देव की वीरता का साक्षी रहा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Ranthambore is globally renowned for daytime tiger sightings, immortalized by legendary tigers such as Machli ('Queen of Ranthambore') and her descendants. Inside Ranthambore Fort sits the deeply revered Trinetra Ganesh Temple, where thousands of devotees and newlyweds send wedding invitations from across India. Local women's craft collectives around Sawai Madhopur create vibrant hand-stitched wildlife textiles supporting conservation.",
                "आज रणथंभौर दिन के समय बाघों के स्पष्ट दर्शन के लिए विश्व भर में प्रसिद्ध है, जहाँ प्रसिद्ध बाघिन 'मछली' और उसके वंशजों ने इसे अंतरराष्ट्रीय ख्याति दिलाई। किले के भीतर स्थित त्रिनेत्र गणेश मंदिर अत्यंत पूजनीय है जहाँ देश भर से लोग शुभ कार्यों के निमंत्रण पत्र भेजते हैं। स्थानीय महिला शिल्प समूह वन्यजीव संरक्षण से जुड़े हस्तशिल्प निर्मित करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Zones 2, 3, and 4 feature iconic lakes (Padam Talao, Rajbagh, Malik Talao) and historic ruins frequented by wildlife.\n• Climb up to Ranthambore Fort to visit the revered Trinetra Ganesh Temple and gaze out over the forest lakes below.\n• Visit Dastkar Ranthambore craft center to support local artisans creating traditional Rajasthani patchwork and pottery.\n• Bring a light windbreaker for chilly winter morning jeep rides and sun-safe attire for warmer afternoons.",
                "• ज़ोन 2, 3 और 4 अपनी झीलों (पद्म तालाब, राजबाग) और ऐतिहासिक खंडहरों के पास वन्यजीव दर्शन के लिए विशेष प्रसिद्ध हैं।\n• रणथंभौर किले पर चढ़कर त्रिनेत्र गणेश मंदिर के दर्शन करें और ऊपर से झीलों का विहंगम दृश्य निहारें।\n• स्थानीय हस्तशिल्प को प्रोत्साहित करने हेतु दस्तकार रणथंभौर केंद्र अवश्य जाएँ।\n• सर्दियों की सुबह सफारी के लिए गर्म जैकेट और दोपहर की धूप के लिए टोपी व चश्मा साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to June (Dry summer months offer peak lake sightings)", "अक्टूबर से जून (गर्मियों में झीलों के पास बाघ दर्शन अधिक)"),
            howToReach = HowToReach(
                train = LocalizedText("Sawai Madhopur Junction (SWM) is just 11 km away on the main Delhi–Mumbai rail line.", "सवाई माधोपुर जंक्शन (SWM) दिल्ली-मुंबई मुख्य रेल मार्ग पर मात्र 11 किमी दूर है।"),
                flight = LocalizedText("Jaipur International Airport (JAI) is 160 km away (~3 hrs via Delhi–Mumbai Expressway).", "जयपुर अंतरराष्ट्रीय हवाई अड्डा (JAI) एक्सप्रेसवे से लगभग 3 घंटे (160 किमी) दूर है।"),
                bus = LocalizedText("Regular buses and private taxis run from Jaipur, Kota, Agra, and Delhi.", "जयपुर, कोटा, आगरा और दिल्ली से नियमित बसें और टैक्सियाँ उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Ranthambore Fort & Trinetra Ganesh (8 km)", "रणथंभौर किला व त्रिनेत्र गणेश मंदिर (8 किमी)"),
                LocalizedText("Surwal Lake Birding Spot (15 km)", "सुरवाल झील पक्षी विहार (15 किमी)"),
                LocalizedText("Chambal Gharial Sanctuary, Pali Ghat (45 km)", "चंबल घड़ियाल अभयारण्य (45 किमी)")
            ),
            latitude = 26.0173,
            longitude = 76.5026,
            rating = 4.8,
            wikiTitle = "Ranthambore_National_Park",
            commonsQuery = "Ranthambore National Park fort tiger lake"
        ),
        TouristPlace(
            id = "in_manali",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Manali & Solang Valley", "मनाली और सोलंग घाटी"),
            region = LocalizedText("Kullu, Himachal Pradesh", "कुल्लू, हिमाचल प्रदेश"),
            tagline = LocalizedText(
                "Cedar-scented Himalayan valley of snow peaks, wooden temples & alpine adventure",
                "देवदार वनों, बर्फीली चोटियों, प्राचीन काष्ठ मंदिरों और रोमांच की हिमालयी घाटी"
            ),
            overview = LocalizedText(
                "Cradled at 2,050 meters along the sparkling Beas River in northern Kullu Valley, Manali captivates travelers with towering deodar forests, blossoming apple orchards, and dramatic snow-clad Pir Panjal ridges. It seamlessly pairs peaceful mountain heritage with thrilling high-altitude exploration.\n\n" +
                    "In Old Manali, stone-and-timber Himachali homes, cozy riverside cafés, and the ancient pagoda-style Hadimba Devi Temple evoke timeless Himalayan warmth. Just 13 kilometers up the valley, Solang opens into a vast alpine bowl celebrated for paragliding, zorbing, winter skiing, and cable-car panoramas.\n\n" +
                    "With the engineering marvel of the Atal Tunnel, visitors can also cross effortlessly in under an hour into the dramatic trans-Himalayan landscapes of Lahaul and Sissu.",
                "कुल्लू घाटी के उत्तरी छोर पर ब्यास नदी के किनारे 2,050 मीटर की ऊँचाई पर बसा मनाली घने देवदार वनों, सेब के बागानों और पीर पंजाल की बर्फीली चोटियों से यात्रियों का मन मोह लेता है। यहाँ पहाड़ी शांति और रोमांचक पर्यटन का अद्भुत संतुलन है।\n\n" +
                    "ओल्ड मनाली में पारंपरिक काष्ठ-पाषाण के हिमाचली घर, नदी किनारे के शांत कैफे और प्राचीन पगोडा शैली का हिडिंबा देवी मंदिर अद्भुत आकर्षण बिखेरते हैं। मात्र 13 किमी ऊपर सोलंग घाटी पैराग्लाइडिंग, स्कीइंग और रोपवे के लिए प्रसिद्ध है।\n\n" +
                    "अटल टनल के निर्माण से अब यात्री कुछ ही समय में लाहौल और सिस्सू की अद्भुत बर्फीली वादियों तक भी सुगमता से पहुँच सकते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Manali derives its name from 'Manu-Alaya'—the Abode of Sage Manu. According to ancient Hindu tradition, after the great cosmic deluge, Sage Manu stepped ashore here to re-establish human civilization, honored today at the historic Manu Temple in Old Manali. For centuries, the valley served as a vital trade route linking Kullu with Ladakh and Central Asia, while Maharaja Bahadur Singh built the intricately carved four-tiered Hadimba Devi Temple in 1553.",
                "मनाली का नाम 'मनु-आलय' (महर्षि मनु का निवास) से पड़ा है। पौराणिक मान्यता के अनुसार महाप्रलय के बाद महर्षि मनु ने यहीं से मानव सृष्टि का पुनः आरंभ किया, जहाँ आज ओल्ड मनाली में प्राचीन मनु मंदिर स्थित है। सदियों तक यह घाटी कुल्लू और लद्दाख के बीच व्यापारिक मार्ग रही। 1553 में महाराजा बहादुर सिंह ने यहाँ नक्काशीदार हिडिंबा देवी मंदिर का निर्माण करवाया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Manali thrives as India's premier four-season Himalayan retreat—blooming with pink apple blossoms in spring, emerald trekking meadows in summer, golden orchards in autumn, and powdery snowfall in winter. Local Kulluvi shawls, wooden crafts, Tibetan monasteries, and warm Himachali Siddu dishes give travelers an authentic taste of mountain culture.",
                "आज मनाली भारत का सर्वकालिक हिमालयी पर्यटन केंद्र है—वसंत में सेब के फूल, गर्मियों में हरे ट्रेकिंग मार्ग, पतझड़ में सुनहरे बागान और सर्दियों में मनमोहक हिमपात यहाँ की पहचान हैं। पारंपरिक कुल्लुवी शॉल, तिब्बती मठ और स्वादिष्ट हिमाचली 'सिड्डू' यहाँ की समृद्ध संस्कृति से जोड़ते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Wander beneath towering cedar trees around Hadimba Devi Temple and explore the charming cobbled lanes of Old Manali.\n• Soak in the natural sulfur hot springs at Vashisht Village and hike gently up to Jogini Waterfall.\n• Take a day excursion through Atal Tunnel to admire Sissu Waterfall and the Chandra River valley.\n• Try authentic Himachali Siddu with ghee, trout fish, and hot Tibetan thukpa on crisp mountain evenings.",
                "• देवदार के ऊँचे वृक्षों के बीच हिडिंबा देवी मंदिर के दर्शन करें और ओल्ड मनाली की शांत गलियों में घूमें।\n• वशिष्ठ गाँव के प्राकृतिक गर्म जल के कुंडों का अनुभव लें और जोगिनी जलप्रपात तक सुंदर पैदल सैर करें।\n• अटल टनल से होकर सिस्सू जलप्रपात और चंद्रा नदी घाटी का एक दिवसीय भ्रमण अवश्य करें।\n• ठंडी पर्वतीय शामों में पारंपरिक हिमाचली सिड्डू और गरमा-गरम तिब्बती थुकपा का स्वाद चखें।"
            ),
            bestTimeToVisit = LocalizedText("March to June (Pleasant) & December to February (Snow)", "मार्च से जून (सुहावना) और दिसंबर से फरवरी (बर्फबारी)"),
            howToReach = HowToReach(
                train = LocalizedText("Joginder Nagar (165 km) and Chandigarh (310 km) are the closest major railway stations.", "जोगिंदर नगर (165 किमी) और चंडीगढ़ (310 किमी) निकटतम प्रमुख रेलवे स्टेशन हैं।"),
                flight = LocalizedText("Kullu–Manali Airport at Bhuntar (KUU) lies 50 km south along the scenic Beas River.", "भुंतर स्थित कुल्लू-मनाली हवाई अड्डा (KUU) 50 किमी दूर है।"),
                bus = LocalizedText("Overnight HRTC and private Volvo coaches run daily from Delhi (530 km) and Chandigarh.", "दिल्ली (530 किमी) और चंडीगढ़ से प्रतिदिन रात्रिकालीन वोल्वो बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Hadimba Devi Temple (2 km)", "हिडिंबा देवी मंदिर (2 किमी)"),
                LocalizedText("Vashisht Hot Springs & Jogini Falls (4 km)", "वशिष्ठ गर्म जल कुंड व जोगिनी झरना (4 किमी)"),
                LocalizedText("Atal Tunnel & Sissu Valley (38 km)", "अटल टनल व सिस्सू घाटी (38 किमी)")
            ),
            latitude = 32.2432,
            longitude = 77.1892,
            rating = 4.8,
            wikiTitle = "Manali,_Himachal_Pradesh",
            commonsQuery = "Manali Himachal Pradesh mountains Solang"
        ),
        TouristPlace(
            id = "in_darjeeling",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Darjeeling", "दार्जिलिंग"),
            region = LocalizedText("West Bengal", "पश्चिम बंगाल"),
            tagline = LocalizedText(
                "Queen of the Hills famed for Kanchenjunga dawns, emerald tea gardens & Toy Train",
                "कंचनजंगा सूर्योदय, सुगंधित चाय बागानों और टॉय ट्रेन की 'पहाड़ों की रानी'"
            ),
            overview = LocalizedText(
                "Perched dramatically along a curved Himalayan ridge at 2,045 meters, Darjeeling gazes across swirling cloud valleys toward Mount Kanchenjunga—the world's third-highest peak. Slopes blanketed in manicured emerald tea bushes, heritage timber cottages, colorful prayer flags, and pine-shaded promenades give this hill station an unmistakable old-world charm.\n\n" +
                    "One of its defining joys is hearing the cheerful whistle of the UNESCO-listed Darjeeling Himalayan Railway ('Toy Train') winding right beside hillside shops and looping gracefully around Batasia Loop.\n\n" +
                    "From pre-dawn golden light bathing the snowy peaks at Tiger Hill to serene afternoon strolls on pedestrian-only Chowrasta Mall, Darjeeling rewards slow, mindful mountain travel.",
                "2,045 मीटर की ऊँचाई पर हिमालय की सुरम्य पर्वत श्रृंखला पर बसा दार्जिलिंग विश्व की तीसरी सबसे ऊँची चोटी कंचनजंगा के भव्य दर्शन कराता है। हरे-भरे चाय बागानों, औपनिवेशिक काष्ठ भवनों, लहराते बौद्ध प्रार्थना ध्वजों और धुंध भरी वादियों के कारण इसे 'पहाड़ों की रानी' कहा जाता है।\n\n" +
                    "यूनेस्को विश्व धरोहर 'दार्जिलिंग हिमालयन रेलवे' (टॉय ट्रेन) की सीटी और बतासिया लूप के चारों ओर घूमती उसकी यात्रा यहाँ का सबसे यादगार अनुभव है।\n\n" +
                    "टाइगर हिल पर बर्फीले शिखरों का स्वर्णिम सूर्योदय और शांत चौरस्ता मॉल रोड की शाम हर यात्री के मन में बस जाती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally named 'Dorje-ling' (Land of the Thunderbolt) after a Buddhist monastery atop Observatory Hill, the region belonged to the Kingdom of Sikkim before being leased in 1835 as a cool mountain sanatorium. In the 1850s, pioneering planters discovered that Darjeeling's misty altitude produced the world's finest muscatel-flavored tea, celebrated today as the 'Champagne of Teas'. The legendary two-foot-gauge Himalayan Railway opened in 1881.",
                "ऑब्जर्वेटरी हिल स्थित बौद्ध मठ के कारण मूल रूप से 'दोर्जे-लिंग' (वज्र की भूमि) कहलाने वाला यह क्षेत्र पहले सिक्किम साम्राज्य का हिस्सा था। 1835 में इसे पर्वतीय स्वास्थ्य केंद्र के रूप में विकसित किया गया। 1850 के दशक में यहाँ की सुगंधित चाय विश्व प्रसिद्ध हुई और 1881 में ऐतिहासिक दार्जिलिंग हिमालयन रेलवे प्रारंभ हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Darjeeling is a vibrant cultural tapestry of Gorkha, Lepcha, Bhutia, Tibetan, and Bengali traditions. Historic tea estates welcome visitors for leaf-plucking walks and tasting sessions, while the Himalayan Mountaineering Institute preserves Tenzing Norgay's Everest legacy. Steaming plates of momos, thukpa, and first-flush Darjeeling tea anchor everyday mountain hospitality.",
                "आज दार्जिलिंग गोरखा, लेप्चा, भूटिया, तिब्बती और बंगाली संस्कृतियों का जीवंत संगम है। ऐतिहासिक चाय बागानों में चाय निर्माण की प्रक्रिया और स्वाद का अनुभव मिलता है, जबकि हिमालयन माउंटेनियरिंग इंस्टीट्यूट तेनजिंग नोर्गे की एवरेस्ट विरासत को संजोए है। गरमा-गरम मोमोज़, थुकपा और फर्स्ट-फ्लश दार्जिलिंग चाय यहाँ की पहचान हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Wake early on a clear morning for Tiger Hill to watch Kanchenjunga glow pink and gold at sunrise.\n• Ride the heritage steam Toy Train between Darjeeling and Ghum via the scenic floral gardens of Batasia Loop.\n• Visit Padmaja Naidu Himalayan Zoological Park to see rare red pandas and snow leopards, plus the Mountaineering Museum.\n• Tour Happy Valley Tea Estate and unwind at iconic Glenary's or Keventer's overlooking the mountains.",
                "• स्वच्छ आकाश वाली सुबह टाइगर हिल से कंचनजंगा पर सूर्योदय की सुनहरी किरणें अवश्य देखें।\n• दार्जिलिंग से घूम के बीच बतासिया लूप होते हुए ऐतिहासिक टॉय ट्रेन की सवारी का आनंद लें।\n• दुर्लभ रेड पांडा और हिम तेंदुए देखने हेतु हिमालयन जूलॉजिकल पार्क और पर्वतारोहण संग्रहालय जाएँ।\n• हैप्पी वैली चाय बागान घूमें और पहाड़ों के सामने ताज़ा दार्जिलिंग चाय का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & October to December", "मार्च से मई और अक्टूबर से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri (NJP) is 72 km away; ascend via scenic hill taxi (3 hrs) or the heritage Toy Train.", "न्यू जलपाईगुड़ी (NJP) 72 किमी दूर है; वहाँ से टैक्सी (3 घंटे) या टॉय ट्रेन से ऊपर पहुँचें।"),
                flight = LocalizedText("Bagdogra International Airport (IXB) is 70 km away with frequent flights from major Indian cities.", "बागडोगरा हवाई अड्डा (IXB) 70 किमी दूर है जहाँ प्रमुख शहरों से सीधी उड़ानें हैं।"),
                bus = LocalizedText("NBSTC buses and shared jeeps depart frequently from Siliguri Tenzing Norgay Bus Terminus.", "सिलीगुड़ी बस टर्मिनस से नियमित बसें और शेयर्ड जीप चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tiger Hill Sunrise Point (11 km)", "टाइगर हिल (11 किमी)"),
                LocalizedText("Batasia Loop & Ghum Monastery (5 km)", "बतासिया लूप व घूम मठ (5 किमी)"),
                LocalizedText("Mirik Lake & Tea Estates (49 km)", "मिरिक झील (49 किमी)")
            ),
            latitude = 27.0410,
            longitude = 88.2663,
            rating = 4.8,
            wikiTitle = "Darjeeling",
            commonsQuery = "Darjeeling Kanchenjunga tea garden railway"
        ),
        TouristPlace(
            id = "in_munnar",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Munnar Tea Highlands", "मुन्नार की चाय पहाड़ियाँ"),
            region = LocalizedText("Idukki, Kerala", "इडुक्की, केरल"),
            tagline = LocalizedText(
                "Velvety endless green tea carpets, misty Western Ghats peaks & rare Neelakurinji blooms",
                "मखमली हरे चाय बागानों, धुंधली पश्चिमी घाट चोटियों और नीलकुरिंजी फूलों की धरती"
            ),
            overview = LocalizedText(
                "Rising gracefully at 1,600 meters where three mountain streams—Mudrapuzha, Nallathanni, and Kundala—converge, Munnar is South India's most breathtaking hill station. Rolling slopes sculpted into hypnotic emerald waves of tea plantations stretch to the horizon, wrapped in cool mist and fragrant eucalyptus groves.\n\n" +
                    "Towering nearby is Anamudi (2,695 m), the highest peak in Peninsular India, surrounded by Eravikulam National Park—home to the endangered Nilgiri Tahr mountain goat and the legendary Neelakurinji flower that blankets the hillsides in luminous blue once every twelve years.\n\n" +
                    "Between tranquil reservoirs like Mattupetty Dam, aromatic spice gardens, and cloud-kissed Top Station viewpoints, Munnar rejuvenates every sense.",
                "मुद्रापुझा, नल्लथन्नी और कुंडला नामक तीन पर्वतीय धाराओं के संगम पर 1,600 मीटर की ऊँचाई पर बसा मुन्नार दक्षिण भारत का सबसे सुंदर हिल स्टेशन है। क्षितिज तक फैली मखमली हरे चाय बागानों की लहरदार पहाड़ियाँ, शीतल धुंध और नीलगिरि वनों की सुगंध यहाँ अद्भुत शांति प्रदान करती है।\n\n" +
                    "समीप ही प्रायद्वीपीय भारत की सबसे ऊँची चोटी अनामुदी (2,695 मीटर) और एराविकुलम राष्ट्रीय उद्यान स्थित है, जो दुर्लभ नीलगिरि तहर और बारह वर्षों में एक बार खिलने वाले नीले 'नीलकुरिंजी' फूलों के लिए विश्व प्रसिद्ध है।\n\n" +
                    "मट्टुपेट्टी झील, मसाला बागान और बादलों से घिरे टॉप स्टेशन के दृश्य मुन्नार को प्रकृति प्रेमियों का स्वर्ग बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically inhabited by the indigenous Muthuvan hill community, Munnar drew attention in the 1870s when British surveyor John Daniel Munro leased land from the Poonjar Royal Family to cultivate cinchona, coffee, and cardamom before tea proved ideally suited to the high-altitude climate. By the early 20th century, Munnar had become the lush summer retreat of the Madras Presidency and the heart of Kerala's celebrated Kannan Devan tea country.",
                "प्राचीन काल से स्थानीय मुथुवन जनजाति की भूमि रहे मुन्नार में 1870 के दशक में पुंजार राजपरिवार से भूमि लेकर कॉफी, इलायची और फिर चाय की खेती प्रारंभ की गई। 20वीं सदी की शुरुआत तक यह दक्षिण भारत का प्रमुख ग्रीष्मकालीन हिल स्टेशन और प्रसिद्ध कन्नन देवन चाय बागानों का केंद्र बन गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Munnar champions eco-tourism, organic cardamom and pepper farming, and heritage tea conservation. Visitors watch traditional tea processing at the Nallathanni Tea Museum, savor aromatic Malabar spices, and enjoy serene homestays perched directly inside mist-draped plantations.",
                "आज मुन्नार इको-टूरिज्म, जैविक इलायची व काली मिर्च की खेती और चाय विरासत संरक्षण के लिए जाना जाता है। पर्यटक यहाँ चाय संग्रहालय में चाय बनाने की कला देखते हैं, ताज़ा केरलीय मसालों की सुगंध का आनंद लेते हैं और चाय बागानों के मध्य शांत होमस्टे में प्रकृति के करीब समय बिताते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Watch sunrise over cloud valleys from Kolukkumalai—one of the highest organic tea estates in the world.\n• Visit Eravikulam National Park to spot friendly Nilgiri Tahrs grazing on rolling shola grasslands.\n• Drive along the scenic Mattupetty Dam, Echo Point, and Kundala Lake corridor up to Top Station.\n• Pick up fresh cardamom, black pepper, clove, and artisan handmade chocolates from local spice estates.",
                "• विश्व के सबसे ऊँचे जैविक चाय बागानों में से एक कोल्लुक्कुमलाई से बादलों के ऊपर सूर्योदय निहारें।\n• दुर्लभ नीलगिरि तहर और शोला घास के मैदानों के लिए एराविकुलम राष्ट्रीय उद्यान अवश्य जाएँ।\n• मट्टुपेट्टी बांध, इको पॉइंट और कुंडला झील के सुंदर मार्ग से टॉप स्टेशन तक की ड्राइव करें।\n• स्थानीय मसाला बागानों से ताज़ा इलायची, काली मिर्च और हस्तनिर्मित चॉकलेट अवश्य खरीदें।"
            ),
            bestTimeToVisit = LocalizedText("September to March (Crisp & Misty)", "सितंबर से मार्च (शीतल और धुंध भरा मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Aluva (110 km) and Ernakulam Junction (128 km) are the nearest major railway stations.", "अलुवा (110 किमी) और एर्नाकुलम जंक्शन (128 किमी) निकटतम प्रमुख रेलवे स्टेशन हैं।"),
                flight = LocalizedText("Cochin International Airport (COK) is 108 km away (~3.5 hrs scenic ghat drive).", "कोचीन अंतरराष्ट्रीय हवाई अड्डा (COK) 108 किमी (लगभग 3.5 घंटे की पहाड़ी ड्राइव) दूर है।"),
                bus = LocalizedText("KSRTC buses run frequently from Kochi, Madurai, Coimbatore, and Thekkady.", "कोच्चि, मदुरै, कोयंबटूर और थेक्कडी से नियमित केएसआरटीसी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Eravikulam National Park (12 km)", "एराविकुलम राष्ट्रीय उद्यान (12 किमी)"),
                LocalizedText("Mattupetty Dam & Echo Point (15 km)", "मट्टुपेट्टी बांध व इको पॉइंट (15 किमी)"),
                LocalizedText("Top Station Viewpoint (32 km)", "टॉप स्टेशन व्यूपॉइंट (32 किमी)")
            ),
            latitude = 10.0889,
            longitude = 77.0595,
            rating = 4.8,
            wikiTitle = "Munnar",
            commonsQuery = "Munnar Kerala tea plantations hills"
        )
    )
}
