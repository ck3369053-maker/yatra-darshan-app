package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object NepalMoreRegions {
    val places: List<TouristPlace> = listOf(
        // ================= SUDURPASHCHIM PROVINCE (np_sudurpashchim) =================
        TouristPlace(
            id = "np_shuklaphanta_park",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "np_sudurpashchim",
            name = LocalizedText("Shuklaphanta National Park", "शुक्लाफांटा राष्ट्रीय उद्यान"),
            region = LocalizedText("Kanchanpur, Sudurpashchim Province", "कंचनपुर, सुदूरपश्चिम प्रदेश"),
            tagline = LocalizedText(
                "Golden Terai floodplains harboring the world's largest herd of endangered swamp deer",
                "सुनहरे तराई घास के मैदानों में दुर्लभ बारहसिंगा हिरणों का विश्व का सबसे बड़ा प्राकृतिक झुंड"
            ),
            overview = LocalizedText(
                "Lying across the tranquil far-western plains of Nepal bordering Uttarakhand, Shuklaphanta National Park unfolds in sweeping golden phantas (tall grasslands), dense sal forests, and serene oxbow wetlands like Rani Tal. Unlike busier central reserves, Shuklaphanta feels refreshingly wild and uncrowded.\n\n" +
                    "It protects the single largest remaining population of northern swamp deer (barasingha), over 2,000 strong, roaming alongside Royal Bengal tigers, wild Asian elephants, hispid hares, Bengal floricans, and more than 420 colorful bird species.",
                "उत्तराखंड सीमा के पास नेपाल के सुदूर पश्चिमी तराई क्षेत्र में फैला शुक्लाफांटा राष्ट्रीय उद्यान सुनहरे घास के विशाल मैदानों (फांटा), सघन साल के जंगलों और शांत झीलों से सजा अत्यंत शांत वन्यजीव अभयारण्य है।\n\n" +
                    "यहाँ विश्व में सबसे अधिक संख्या में दुर्लभ बारहसिंगा हिरण (2,000 से अधिक) बंगाल टाइगर, जंगली हाथी, हिस्पिड खरगोश और 420 से अधिक पक्षी प्रजातियों के साथ विचरण करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Initially managed as a royal hunting ground in 1969 before gaining Wildlife Reserve protection in 1976, the sanctuary was upgraded to full National Park status in 2017 to preserve Nepal's last vast intact Terai savanna ecosystem.",
                "1969 में शाही शिकार क्षेत्र के रूप में आरक्षित इस वन को 1976 में वन्यजीव अभयारण्य और 2017 में नेपाल के अंतिम विशाल तराई सवाना पारिस्थितिकी तंत्र की रक्षा हेतु राष्ट्रीय उद्यान घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today jeep safaris and wooden watchtowers overlook golden sunrise horizons across Rani Tal while surrounding indigenous Rana Tharu villages greet travelers with traditional clay-relief homes and warm hospitality.",
                "आज रानी ताल पर बने वॉचटावरों से सूर्योदय की सफारी और आसपास के राना थारू गाँवों की पारंपरिक संस्कृति यात्रियों को अद्वितीय अनुभव देती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit the central Shuklaphanta grassland tower at dawn when vast barasingha herds graze in mist.\n• Pause at serene Rani Tal wetland for mugger crocodiles and Sarus cranes.\n• Experience nearby Rana Tharu cultural homestays near Mahendranagar.",
                "• भोर के समय केंद्रीय घास मैदान वॉचटावर से बारहसिंगों के विशाल झुंडों का दर्शन करें।\n• रानी ताल आर्द्रभूमि पर सारस क्रेन और मगरमच्छ देखें।\n• महेंद्रनगर के पास राना थारू सांस्कृतिक ग्राम अनुभव का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("November to April", "नवंबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Tanakpur (India border, 20 km) or Banbasa rail/road crossing via Mahendranagar.", "भारत की ओर टनकपुर (20 किमी) या बनबसा सीमा से महेंद्रनगर होकर सहज पहुँच।"),
                flight = LocalizedText("Dhangadhi Airport (55 km) connects directly with Kathmandu.", "धनगढ़ी हवाई अड्डा (55 किमी) काठमांडू से सीधी उड़ानों द्वारा जुड़ा है।"),
                bus = LocalizedText("Regular highway buses link Kathmandu, Pokhara, and Nepalgunj to Mahendranagar (Bhimdatta).", "काठमांडू, पोखरा और नेपालगंज से महेंद्रनगर के लिए नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Dodhara Chandani Suspension Bridge (12 km)", "दोधरा चांदनी झूला पुल (12 किमी)"),
                LocalizedText("Betkot Lake, Kanchanpur (26 km)", "बेतकोट झील (26 किमी)"),
                LocalizedText("Jhilmila Lake (32 km)", "झिलमिला झील (32 किमी)")
            ),
            latitude = 28.8425,
            longitude = 80.2314,
            rating = 4.7,
            wikiTitle = "Shuklaphanta_National_Park",
            commonsQuery = "Shuklaphanta National Park swamp deer Nepal"
        ),
        TouristPlace(
            id = "np_khaptad_national_park",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "np_sudurpashchim",
            name = LocalizedText("Khaptad National Park", "खप्तड़ राष्ट्रीय उद्यान"),
            region = LocalizedText("Doti / Bajhang, Sudurpashchim Province", "डोटी / बझांग, सुदूरपश्चिम प्रदेश"),
            tagline = LocalizedText(
                "High rolling alpine meadows, sacred ashram trails, and panoramic views of Api-Saipal peaks",
                "ऊँचे हरे मखमली बुग्याल, पावन खप्तड़ बाबा आश्रम और अपि-सैपाल हिमशिखरों के मनोरम दृश्य"
            ),
            overview = LocalizedText(
                "Perched at an average altitude of 3,000 meters across four far-western hill districts, Khaptad National Park is a heavenly sanctuary of rolling emerald grasslands (patans), ancient oak-and-rhododendron forests, and crystal mountain streams. During late spring, 22 sweeping meadows burst into vibrant carpets of Himalayan wildflowers.\n\n" +
                    "At the heart of the plateau stands the tranquil hermitage of the revered saint Khaptad Baba, alongside sacred Tribeni Sangam and Khaptad Daha lake facing distant snow-crowned Api and Saipal peaks.",
                "सुदूर पश्चिम नेपाल के चार पहाड़ी जिलों में 3,000 मीटर की ऊँचाई पर फैला खप्तड़ राष्ट्रीय उद्यान हरे-भरे घास के मैदानों (पाटन), बांज-बुरांस के वनों और निर्मल पर्वतीय झरनों का स्वर्गीय संगम है। वसंत में यहाँ के 22 विशाल मैदान हिमालयी जंगली फूलों से भर जाते हैं।\n\n" +
                    "पठार के मध्य श्रद्धेय संत खप्तड़ बाबा का शांत आश्रम, पावन त्रिवेणी संगम और खप्तड़ दह झील स्थित हैं, जहाँ से अपि और सैपाल हिमशिखर चमकते दिखाई देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Established in 1984 largely through the spiritual advocacy of ascetic philosopher Swami Sachchidananda Saraswati (Khaptad Baba), who meditated here for over fifty years, the park protects unique mid-mountain biodiversity and deeply sacred Hindu pilgrimage groves.",
                "पचास वर्षों से अधिक यहाँ तपस्या करने वाले महान संत खप्तड़ बाबा (स्वामी सच्चिदानंद सरस्वती) के पर्यावरण-संरक्षण प्रयासों से 1984 में इस उद्यान की स्थापना हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every Ganga Dashahara festival, thousands of far-western pilgrims ascend through fragrant pine trails to celebrate at Tribeni temple, while offbeat trekkers savor pristine Himalayan solitude year-round.",
                "प्रतिवर्ष गंगा दशहरा के पावन पर्व पर हजारों श्रद्धालु त्रिवेणी में स्नान करने आते हैं और शांतिप्रिय ट्रेकर्स यहाँ हिमालयी एकांत का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hike across Khaptad Patan meadows to Tribeni Temple, Sahashra Linga ridge, and Khaptad Daha lake.\n• Visit Khaptad Baba's peaceful forest ashram and herbal sanctuary.\n• Plan for May–June wildflower blooms or October–November crystal-clear Himalayan views.",
                "• खप्तड़ पाटन के मैदानों से त्रिवेणी मंदिर, सहस्र लिंग और खप्तड़ दह झील तक ट्रेक करें।\n• खप्तड़ बाबा के शांत आश्रम और जड़ी-बूटी वाटिका का दर्शन करें।\n• फूलों के लिए मई-जून और साफ हिमालयी दृश्यों के लिए अक्टूबर-नवंबर सर्वोत्तम हैं।"
            ),
            bestTimeToVisit = LocalizedText("April to June & September to November", "अप्रैल से जून तथा सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Reached overland via Dhangadhi or Nepal border railheads (Tanakpur/Gauriphanta).", "धनगढ़ी या सीमावर्ती भारतीय रेल स्टेशनों (टनकपुर/गौरीफांटा) से सड़क मार्ग।"),
                flight = LocalizedText("Dhangadhi Airport, followed by scenic drive to Silgadhi (Doti) and uphill trek.", "धनगढ़ी हवाई अड्डे से सिलगढ़ी (डोटी) तक सड़क यात्रा और आगे मनोरम ट्रेक।"),
                bus = LocalizedText("Buses run from Dhangadhi and Kathmandu to Silgadhi (Doti), gateway trailhead for Khaptad.", "धनगढ़ी और काठमांडू से सिलगढ़ी (डोटी) तक नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tribeni Confluence & Shiva Shrine (inside park)", "त्रिवेणी संगम व शिव मंदिर (पार्क के भीतर)"),
                LocalizedText("Sahashra Linga Peak (3,276 m)", "सहस्र लिंग शिखर (3,276 मी)"),
                LocalizedText("Silgadhi & Saileshwori Temple, Doti (trailhead)", "सिलगढ़ी व शैलेश्वरी मंदिर, डोटी")
            ),
            latitude = 29.3833,
            longitude = 81.1167,
            rating = 4.8,
            wikiTitle = "Khaptad_National_Park",
            commonsQuery = "Khaptad National Park Patan meadows Nepal"
        ),
        TouristPlace(
            id = "np_saileshwori_doti",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "np_sudurpashchim",
            name = LocalizedText("Saileshwori Temple, Doti", "शैलेश्वरी मंदिर, डोटी"),
            region = LocalizedText("Dipayal Silgadhi, Sudurpashchim Province", "दिपायल सिलगढ़ी, सुदूरपश्चिम प्रदेश"),
            tagline = LocalizedText(
                "One of Sudurpashchim's seven revered Devi Shakti shrines atop scenic Silgadhi hill",
                "दिपायल सिलगढ़ी पहाड़ी पर स्थित सुदूरपश्चिम नेपाल के सात पावन शक्तिपीठों में प्रमुख देवी मंदिर"
            ),
            overview = LocalizedText(
                "Overlooking the verdant Seti River valley from the ridge town of Dipayal Silgadhi, Saileshwori Mata Temple is the foremost spiritual heart of far-western Nepal. Honored among the seven sacred sister Bhagawati shrines of the region, its tiered pagoda roofs, whitewashed walls, and bronze temple bells radiate serene Himalayan devotion.\n\n" +
                    "Inside the peaceful stone courtyard stand carved shrines to Lord Shiva, Ganesh, and Hanuman, framing sweeping mountain air and centuries-old Doteli cultural traditions.",
                "सेती नदी की हरी घाटी के ऊपर सिलगढ़ी पहाड़ी पर विराजमान शैलेश्वरी माता मंदिर सुदूरपश्चिम नेपाल की प्रमुख आध्यात्मिक धरोहर है। क्षेत्र के सात पावन भगवती शक्तिपीठों में प्रतिष्ठित इस मंदिर की पैगोडा शैली की छत और कांस्य घंटियों की गूँज अत्यंत शांत वातावरण रचती है।\n\n" +
                    "पत्थर के पावन प्रांगण में भगवान शिव, गणेश व हनुमान के मंदिर और पारंपरिक डोटेली संस्कृति के दर्शन होते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Linked in Skanda Purana lore to Goddess Parvati taking shelter on Shaila mountain with Lord Shiva after their marriage, the shrine was patronized by medieval Katyuri and Malla kings of the historic Doti Kingdom who established enduring Doteli rituals and stone architecture.",
                "स्कंद पुराण की कथाओं के अनुसार विवाह उपरांत माता पार्वती और भगवान शिव ने शैल पर्वत पर विश्राम किया था। मध्यकालीन कत्युरी और डोटी मल्ल राजाओं ने इस मंदिर को भव्य संरक्षण प्रदान किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every twelve years during the grand Lakshya Hawan, and annually during Navaratri and Chaite Dashain, pilgrims from across Nepal and Kumaon gather in colorful Doteli attire with traditional Deuda folk songs.",
                "प्रत्येक बारह वर्ष में आयोजित होने वाले भव्य लक्ष्य हवन तथा नवरात्रि व चैते दशैं में नेपाल और कुमाऊँ से श्रद्धालु पारंपरिक 'देउडा' लोकगीतों के साथ यहाँ एकत्र होते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit during early morning Aarti when mist rises slowly out of the Seti River gorge below.\n• Explore historic Silgadhi bazaar's stone steps and traditional Doteli wood-carved facades.\n• Serves as the ideal cultural stopover en route to Khaptad National Park.",
                "• प्रातःकालीन आरती के समय जाएँ जब नीचे सेती नदी की घाटी से कोहरा ऊपर उठता है।\n• सिलगढ़ी बाज़ार की ऐतिहासिक पत्थर की सीढ़ियों और काष्ठ-नक्काशी वाले घरों को देखें।\n• यह खप्तड़ राष्ट्रीय उद्यान जाने का प्रमुख प्रवेश पड़ाव भी है।"
            ),
            bestTimeToVisit = LocalizedText("September to May", "सितंबर से मई"),
            howToReach = HowToReach(
                train = LocalizedText("Reached overland via Dhangadhi border gateway or Tanakpur/Gauriphanta.", "धनगढ़ी या सीमावर्ती रेल मार्ग से सड़क द्वारा पहुँच।"),
                flight = LocalizedText("Dhangadhi Airport (185 km) or Dipayal STOL airstrip.", "धनगढ़ी हवाई अड्डा (185 किमी) या दिपायल एयरस्ट्रिप।"),
                bus = LocalizedText("Direct highway buses and jeeps connect Dhangadhi and Attariya to Silgadhi via Dadeldhura.", "धनगढ़ी और अत्तरिया से डडेलधुरा होते हुए सिलगढ़ी के लिए सीधी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Seti River Gorge, Dipayal (6 km)", "सेती नदी घाटी, दिपायल (6 किमी)"),
                LocalizedText("Khaptad National Park Trailhead (25 km)", "खप्तड़ राष्ट्रीय उद्यान मार्ग (25 किमी)"),
                LocalizedText("Ugratara Temple, Dadeldhura (58 km)", "उग्रतारा मंदिर, डडेलधुरा (58 किमी)")
            ),
            latitude = 29.2667,
            longitude = 80.9833,
            rating = 4.7,
            wikiTitle = "Shaileshwari_Temple",
            commonsQuery = "Saileshwori Temple Doti Nepal"
        ),

        // ================= KARNALI PROVINCE EXTRAS (np_karnali) =================
        TouristPlace(
            id = "np_shey_phoksundo_lake",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "np_karnali",
            name = LocalizedText("Shey Phoksundo Lake & National Park", "शे फोक्सुंडो झील और राष्ट्रीय उद्यान"),
            region = LocalizedText("Dolpa, Karnali Province", "डोल्पा, कर्णाली प्रदेश"),
            tagline = LocalizedText(
                "Unreal sapphire-turquoise alpine lake ringed by snow cliffs and ancient Bon monasteries",
                "बर्फीली चट्टानों और प्राचीन बोन मठों से घिरी अद्भुत फिरोजी-नीली हिमालयी झील"
            ),
            overview = LocalizedText(
                "At 3,611 meters inside Nepal's largest national park, Shey Phoksundo Lake glows in an almost unbelievable shade of luminous turquoise beneath towering limestone cliffs and the glaciated peak of Kanjiroba Himal. Nepal's deepest freshwater alpine lake, it sits alongside the dramatic 167-meter Suligad Waterfall spilling straight out from its southern outlet.\n\n" +
                    "On its sunny stone shore perches Ringmo, a storybook Tibetan-heritage village preserving ancient pre-Buddhist Bon traditions, carved mani walls, and centuries-old Tshowa Monastery.",
                "नेपाल के सबसे बड़े राष्ट्रीय उद्यान में 3,611 मीटर की ऊँचाई पर स्थित शे फोक्सुंडो झील ऊँची चट्टानों और हिमशिखरों के बीच अद्भुत चमकते फिरोजी रंग में दमकती है। नेपाल की सबसे गहरी इस झील के पास ही 167 मीटर ऊँचा सुलिगाड़ जलप्रपात गिरता है।\n\n" +
                    "इसके किनारे रिंगमो गाँव स्थित है, जहाँ प्राचीन बोन संस्कृति, मणि दीवारें और सदियों पुराना त्सोवा मठ सुरक्षित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Designated in 1984 to conserve fragile trans-Himalayan snow leopard, blue sheep (bharal), and Himalayan musk deer habitats, Dolpa remains one of the Earth's last sanctuaries of living Tibetan Bon heritage—chronicled famously in Peter Matthiessen's classic 'The Snow Leopard' and Eric Valli's film 'Himalaya.'",
                "हिम तेंदुए, भरल (नीली भेड़) और कस्तूरी मृग के संरक्षण हेतु 1984 में स्थापित डोल्पा क्षेत्र विश्व की अंतिम जीवित बोन संस्कृति के केंद्रों में से एक है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today trekkers walk jaw-dropping cliffside trails carved along Suligad gorge to reach Ringmo's stone courtyards, experiencing slow trans-Himalayan yak caravan life utterly unspoiled by mass tourism.",
                "आज ट्रेकर्स सुलिगाड़ घाटी के रोमांचक रास्तों से रिंगमो गाँव पहुँचकर याक कारवाँ और शांत ट्रांस-हिमालयी जीवनशैली का साक्षात अनुभव करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk up to the Phoksundo cliff viewpoint trail above Ringmo village for iconic postcard panoramas.\n• Visit historic Tshowa Bon Monastery standing calmly beside the turquoise water.\n• Allow generous acclimatization days and secure Lower Dolpa trekking permits before flying to Juphal.",
                "• रिंगमो गाँव के ऊपर चट्टानी व्यूपॉइंट से झील का प्रसिद्ध विहंगम दृश्य अवश्य देखें।\n• झील किनारे स्थित प्राचीन त्सोवा बोन मठ का भ्रमण करें।\n• जुफल उड़ान से पहले ऊँचाई के अनुकूलन और आवश्यक परमिट की तैयारी रखें।"
            ),
            bestTimeToVisit = LocalizedText("May to October", "मई से अक्टूबर"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest rail approach via Nepalgunj border from India.", "भारत सीमा से नेपालगंज होकर हवाई/सड़क मार्ग।"),
                flight = LocalizedText("Fly from Kathmandu to Nepalgunj, then take a scenic mountain flight to Juphal (Dolpa), followed by a 2-day trek.", "काठमांडू से नेपालगंज और फिर जुफल (डोल्पा) की उड़ान, तत्पश्चात 2 दिन का मनोरम ट्रेक।"),
                bus = LocalizedText("Jeeps travel overland via Surkhet–Jajarkot toward Dunai, gateway to Suligad trail.", "सुर्खेत-जाजरकोट होते हुए दुनई तक जीप मार्ग उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Suligad / Phoksundo Waterfall (1 km south)", "सुलिगाड़ जलप्रपात (1 किमी दक्षिण)"),
                LocalizedText("Tshowa Bon Monastery, Ringmo (500 m)", "त्सोवा बोन मठ, रिंगमो (500 मीटर)"),
                LocalizedText("Shey Gompa & Crystal Mountain (Upper Dolpa trail)", "शे गोंपा व क्रिस्टल माउंटेन")
            ),
            latitude = 29.2054,
            longitude = 82.9482,
            rating = 4.9,
            wikiTitle = "Phoksundo_Lake",
            commonsQuery = "Shey Phoksundo Lake Dolpa Nepal"
        ),
        TouristPlace(
            id = "np_sinja_valley_jumla",
            country = Country.NEPAL,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "np_karnali",
            name = LocalizedText("Sinja Valley, Jumla", "सिंजा घाटी, जुम्ला"),
            region = LocalizedText("Jumla, Karnali Province", "जुम्ला, कर्णाली प्रदेश"),
            tagline = LocalizedText(
                "Cradle of the Nepali language and medieval Khasa Malla Himalayan empire",
                "नेपाली भाषा की जननी और मध्यकालीन खस मल्ल साम्राज्य की ऐतिहासिक राजधानी घाटी"
            ),
            overview = LocalizedText(
                "Winding gracefully along the emerald Hima River through terraced red-marshe rice fields and apple orchards at 2,400 meters, Sinja Valley in Jumla holds deep cultural pride as the birthplace of the Nepali (Khas) language and Devanagari stone inscriptions. Centuries-old carved stone pillars, ancient Panchadewal stone shrines, and ruined palace mounds sit peacefully beside timeless stone-and-mud mountain hamlets.\n\n" +
                    "Trekking or riding the scenic Karnali Highway to Sinja also connects seamlessly onward toward jewel-like Rara Lake.",
                "2,400 मीटर की ऊँचाई पर हिमा नदी के किनारे लाल मार्सी चावल के सीढ़ीदार खेतों और सेब के बागानों से सजी जुम्ला की सिंजा घाटी नेपाली (खस) भाषा की जन्मभूमि के रूप में अत्यंत गौरवशाली स्थान रखती है। यहाँ सदियों पुराने शिलालेख, पाषाण पंचदेवल मंदिर और ऐतिहासिक राजमहल के अवशेष आज भी सुरक्षित हैं।\n\n" +
                    "कर्णाली राजमार्ग द्वारा यहाँ से प्रसिद्ध रारा झील की यात्रा भी सहजता से जुड़ती है।"
            ),
            historyAndOrigin = LocalizedText(
                "From the 12th to 14th centuries CE, Sinja served as the winter capital of the mighty Khasa Malla Kingdom stretching across western Nepal, Kumaon, Garhwal, and parts of western Tibet. The Dullu and Sinja stone inscriptions represent the earliest written specimens of the Khas/Nepali language.",
                "12वीं से 14वीं सदी तक सिंजा विशाल खस मल्ल साम्राज्य की शीतकालीन राजधानी थी, जिसका विस्तार पश्चिम नेपाल से कुमाऊँ, गढ़वाल और पश्चिम तिब्बत तक था। यहाँ प्राप्त शिलालेख नेपाली भाषा के प्राचीनतम लिखित प्रमाण हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Nominated on UNESCO's World Heritage Tentative List, Sinja today enchants heritage seekers with stone-carved water spouts (dhunge dharas), world-renowned high-altitude Jumla Marsi red rice, and warm Khas folk hospitality.",
                "यूनेस्को विश्व धरोहर की संभावित सूची में शामिल सिंजा आज अपने पारंपरिक पत्थर के जलस्रोतों (ढुंगे धारा) और विश्वप्रसिद्ध 'जुम्ली मार्सी' लाल चावल के लिए प्रसिद्ध है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Inspect the medieval Panchadewal carved stone temples and Kanakasundari Mai shrine.\n• Taste authentic high-altitude Jumla red Marsi rice and crisp local mountain apples in autumn.\n• Combine Sinja Valley seamlessly on a cultural route linking Jumla Bazaar and Rara Lake.",
                "• मध्यकालीन पंचदेवल पाषाण मंदिर और कनकासुंदरी माई मंदिर के दर्शन करें।\n• शरद ऋतु में विश्वप्रसिद्ध जुम्ली लाल मार्सी चावल और ताजे पहाड़ी सेबों का स्वाद चखें।\n• जुम्ला और रारा झील के मध्य इस ऐतिहासिक घाटी का भ्रमण अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("April to June & September to November", "अप्रैल से जून तथा सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest railheads across Indian border connecting to Nepalgunj.", "सीमावर्ती रेल स्टेशन से नेपालगंज मार्ग।"),
                flight = LocalizedText("Jumla Airport (28 km south of Sinja) receives flights from Nepalgunj.", "नेपालगंज से जुम्ला हवाई अड्डे (सिंजा से 28 किमी) के लिए उड़ानें चलती हैं।"),
                bus = LocalizedText("Scenic mountain buses and jeeps ply the Karnali Highway via Surkhet and Kalikot.", "सुर्खेत और कालीकोट होते हुए कर्णाली राजमार्ग द्वारा बसें व जीपें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kanakasundari Temple (5 km)", "कनकासुंदरी मंदिर (5 किमी)"),
                LocalizedText("Chandan Nath Temple, Jumla (28 km)", "चंदन नाथ मंदिर, जुम्ला (28 किमी)"),
                LocalizedText("Rara Lake National Park (40 km north trail)", "रारा झील राष्ट्रीय उद्यान (40 किमी उत्तर)")
            ),
            latitude = 29.3333,
            longitude = 82.0667,
            rating = 4.6,
            wikiTitle = "Sinja_Valley",
            commonsQuery = "Sinja Valley Jumla Karnali Nepal"
        ),

        // ================= MADHESH PROVINCE EXTRAS (np_madhesh) =================
        TouristPlace(
            id = "np_parsa_national_park",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "np_madhesh",
            name = LocalizedText("Parsa National Park", "पर्सा राष्ट्रीय उद्यान"),
            region = LocalizedText("Parsa / Bara, Madhesh Province", "पर्सा / बारा, मधेश प्रदेश"),
            tagline = LocalizedText(
                "Pristine Churia foothill sal forests and elephant corridor bordering Chitwan",
                "चुरे पहाड़ियों की तलहटी में चितवन से सटे सघन साल वन और जंगली हाथियों का गलियारा"
            ),
            overview = LocalizedText(
                "Stretching eastward from Chitwan across the scenic Churia foothills of Madhesh Province, Parsa National Park forms a vital Terai wildlife corridor. Towering shorea sal forests, riverine sissoo groves, and dry Churia ridges shelter growing populations of Royal Bengal tigers, wild Asian elephants, gaur (Indian bison), sloth bears, and over 300 species of forest birds.\n\n" +
                    "Near historic Amlekhganj and Adhabhar, quiet jungle tracks allow nature lovers to observe wild elephants and majestic hornbills in remarkable serenity without heavy crowds.",
                "मधेश प्रदेश की चुरे पहाड़ियों के नीचे चितवन से सटा पर्सा राष्ट्रीय उद्यान तराई क्षेत्र का महत्वपूर्ण वन्यजीव गलियारा है। इसके ऊँचे साल के जंगल, नदी तटीय वन और पगडंडियाँ बंगाल टाइगर, जंगली हाथी, गौर, स्लॉथ भालू और 300 से अधिक पक्षी प्रजातियों का निवास हैं।\n\n" +
                    "अमलेखगंज और आधाभार के पास शांत जंगल सफारी में बिना भीड़भाड़ के प्रकृति का सच्चा आनंद मिलता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Formerly protected as a royal hunting preserve before being designated Parsa Wildlife Reserve in 1984 and elevated to Nepal's newest National Park in 2017, the reserve includes historic Kamini Daha wetland and ancient Churia hilltop shrines.",
                "पहले शाही शिकार क्षेत्र रहे इस वन को 1984 में वन्यजीव अभयारण्य और 2017 में नेपाल का राष्ट्रीय उद्यान घोषित किया गया। यहाँ ऐतिहासिक कामिनी दह झील भी स्थित है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Parsa is celebrated as a major conservation success after its tiger population multiplied severalfold over the last decade alongside thriving Tharu and Madheshi village eco-tourism.",
                "आज बाघों की संख्या में कई गुना वृद्धि और आसपास के थारू व मधेशी ग्राम इको-टूरिज्म के कारण पर्सा संरक्षण की प्रेरक सफलता गाथा बन चुका है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Arrange an early morning forest jeep safari from Adhabhar Headquarters or Amlekhganj gate.\n• Visit serene Kamini Daha forest lake and the hilltop Dugdheshwor Mahadev viewpoint.\n• Easily combined with nearby Birgunj or Kathmandu–Hetauda–Chitwan overland routes.",
                "• आधाभार मुख्यालय या अमलेखगंज प्रवेश द्वार से सुबह की जीप सफारी चुनें।\n• जंगल के भीतर शांत कामिनी दह झील और पहाड़ी मंदिर के दर्शन करें।\n• काठमांडू-हेटौड़ा-चितवन सड़क यात्रा में इसे आसानी से शामिल किया जा सकता है।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Raxaul Junction on the Bihar border is 30 km south via Birgunj.", "बिहार सीमा पर रक्सौल जंक्शन बीरगंज होकर मात्र 30 किमी दक्षिण में है।"),
                flight = LocalizedText("Simara Airport (10 km from Adhabhar gate) operates quick daily flights from Kathmandu.", "सिमरा हवाई अड्डा (आधाभार द्वार से 10 किमी) काठमांडू से दैनिक उड़ानों द्वारा जुड़ा है।"),
                bus = LocalizedText("Situated right along the East-West / Tribhuvan Highway connecting Kathmandu, Hetauda, and Birgunj.", "काठमांडू, हेटौड़ा और बीरगंज को जोड़ने वाले मुख्य राजमार्ग पर सहज बस सेवा उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kamini Daha Forest Lake (inside park)", "कामिनी दह वन झील (पार्क के भीतर)"),
                LocalizedText("Gadhimai Temple, Bariyarpur (32 km)", "गढ़ीमाई मंदिर, बरियारपुर (32 किमी)"),
                LocalizedText("Chitwan National Park (contiguous west)", "चितवन राष्ट्रीय उद्यान (पश्चिम में सटा हुआ)")
            ),
            latitude = 27.2833,
            longitude = 84.8833,
            rating = 4.6,
            wikiTitle = "Parsa_National_Park",
            commonsQuery = "Parsa National Park Nepal sal forest elephants"
        ),
        TouristPlace(
            id = "np_simraungadh_heritage",
            country = Country.NEPAL,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "np_madhesh",
            name = LocalizedText("Simraungadh Ancient Ruins", "सिमरौनगढ़ प्राचीन पुरातत्व स्थल"),
            region = LocalizedText("Bara, Madhesh Province", "बारा, मधेश प्रदेश"),
            tagline = LocalizedText(
                "Medieval Karnata Dynasty capital of Mithila with monumental ponds and carved stone sculptures",
                "मिथिला के मध्यकालीन कर्णाट राजवंश की राजधानी, प्राचीन सरोवरों व प्रस्तर मूर्तियों की धरोहर"
            ),
            overview = LocalizedText(
                "Across the fertile plains of Bara district in Madhesh Province lie the evocative brick ruins, sacred tanks, and medieval stone sculptures of Simraungadh—once the mighty fortified capital of the Karnata Dynasty of Mithila. Surrounding tranquil Isara Pokhari lake and Raniwas Mandir stand exquisite black-basalt Pala-Sena style sculptures of Vishnu, Surya, Uma-Maheshwar, and Garuda.\n\n" +
                    "Though centuries of weather softened its towering brick ramparts, Simraungadh offers history enthusiasts a rare glimpse into Nepal's forgotten medieval plains civilization.",
                "मधेश प्रदेश के बारा जिले के उपजाऊ मैदानों में स्थित सिमरौनगढ़ कभी मिथिला के शक्तिशाली कर्णाट राजवंश की सुदृढ़ राजधानी थी। शांत इसरा पोखरी सरोवर और रानीवास मंदिर के पास काले बेसाल्ट पत्थर से बनी भगवान विष्णु, सूर्य, उमा-महेश्वर और गरुड़ की दुर्लभ मध्यकालीन मूर्तियाँ आज भी विद्यमान हैं।\n\n" +
                    "ईंटों के प्राचीन किले के अवशेष और तालाब इतिहास प्रेमियों को नेपाल की समृद्ध मैदानी सभ्यता से परिचित कराते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 1097 CE by King Nanyadeva of the Karnata Dynasty, Simraungadh flourished for over two centuries as a jewel of Maithili scholarship, art, and fortification until Harisimhadeva's era in 1326 CE, when artisans migrated northward to enrich the Kathmandu Valley's Malla courts.",
                "1097 ई. में कर्णाट वंश के राजा नान्यदेव द्वारा स्थापित सिमरौनगढ़ दो शताब्दियों से अधिक मैथिली विद्या, कला और स्थापत्य का केंद्र रहा। 1326 ई. के बाद यहाँ के अनेक विद्वान और शिल्पकार काठमांडू घाटी चले गए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today the Simraungadh Archaeological Museum and local heritage stewards preserve excavated terracotta artifacts, black-stone carvings, and annual Kankali Mai and Ram Navami fairs celebrating Mithila heritage.",
                "आज सिमरौनगढ़ पुरातत्व संग्रहालय और स्थानीय समाज उत्खनन में प्राप्त मूर्तियों, कंकाली माई मंदिर और मिथिला की गौरवशाली परंपरा को संजोए हुए हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Ranibas Temple and Kankali Mai Shrine to see delicate 12th-century black-stone sculptures.\n• Stroll around tranquil Isara Pokhari tank built by the ancient Karnata rulers.\n• Pair easily with historic Gadhimai Temple in Bariyarpur (20 km) on a Madhesh cultural tour.",
                "• रानीवास मंदिर और कंकाली माई स्थान पर 12वीं सदी की दुर्लभ काले पत्थर की मूर्तियाँ देखें।\n• कर्णाट शासकों द्वारा निर्मित विशाल इसरा पोखरी सरोवर की परिक्रमा करें।\n• पास ही बरियारपुर में ऐतिहासिक गढ़ीमाई मंदिर की यात्रा भी कर सकते हैं।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Ghorasahan or Raxaul railway stations across the Bihar border (~30–40 km).", "बिहार सीमा पर घोड़ासहन या रक्सौल रेलवे स्टेशन (30-40 किमी)।"),
                flight = LocalizedText("Simara Airport (45 km) connecting via Kathmandu.", "सिमरा हवाई अड्डा (45 किमी) काठमांडू से जुड़ा है।"),
                bus = LocalizedText("Local buses and taxis run from Kalaiya (26 km) and Birgunj (52 km) across Bara.", "कलैया (26 किमी) और बीरगंज (52 किमी) से नियमित बसें व टैक्सियाँ चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kankali Mai Temple (1 km)", "कंकाली माई मंदिर (1 किमी)"),
                LocalizedText("Gadhimai Temple, Bariyarpur (20 km)", "गढ़ीमाई मंदिर, बरियारपुर (20 किमी)"),
                LocalizedText("Janaki Mandir, Janakpur (105 km east)", "जानकी मंदिर, जनकपुर (105 किमी पूर्व)")
            ),
            latitude = 26.8906,
            longitude = 85.1389,
            rating = 4.5,
            wikiTitle = "Simraungadh",
            commonsQuery = "Simraungadh Bara temple Nepal"
        ),

        // ================= LUMBINI PROVINCE EXTRA (np_lumbini) =================
        TouristPlace(
            id = "np_tansen_palpa",
            country = Country.NEPAL,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "np_lumbini",
            name = LocalizedText("Tansen (Palpa) & Rani Mahal", "तानसेन (पाल्पा) और रानी महल"),
            region = LocalizedText("Palpa, Lumbini Province", "पाल्पा, लुम्बिनी प्रदेश"),
            tagline = LocalizedText(
                "Charming medieval Newari hillside town famed for Karuwa brassware, Dhaka cloth, and river-cliff Rani Mahal",
                "ताँबे-पीतल के 'करुवा' शिल्प, ढाका वस्त्र और काली गंडकी तट के भव्य 'रानी महल' के लिए प्रसिद्ध हिल टाउन"
            ),
            overview = LocalizedText(
                "Clinging gracefully to the southern slopes of Shreenagar Hill at 1,350 meters above Lumbini's plains, Tansen in Palpa is one of Nepal's most atmospheric medieval hill stations. Cobblestone pedestrian alleys lined with carved Newari timber windows lead past Palpa Durbar Square, Amar Narayan Temple, and Asia's famously grand brick gate at Shitalpati.\n\n" +
                    "Below town beside the rushing emerald Kali Gandaki River rises storybook Rani Mahal—Nepal's white neoclassical riverside palace built on a dramatic rock ledge in loving memory.",
                "लुम्बिनी के मैदानों से ऊपर 1,350 मीटर की ऊँचाई पर श्रीनगर पहाड़ी पर बसा तानसेन (पाल्पा) नेपाल के सबसे खूबसूरत मध्यकालीन हिल स्टेशनों में से एक है। पत्थर की संकरी गलियाँ, नेवारी काष्ठ कला वाले घर, पाल्पा दरबार स्क्वायर और शीतलपाटी का विशाल प्रवेश द्वार इसकी पहचान हैं।\n\n" +
                    "शहर से नीचे काली गंडकी नदी की चट्टानी कगार पर बना सफेद नव-शास्त्रीय 'रानी महल' अपनी स्थापत्य सुंदरता से पर्यटकों को मंत्रमुग्ध कर देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Historic seat of the powerful Sen Kingdom from the 16th to 18th centuries before flourishing as a key Newari trading and craft town, Tansen's iconic Rani Mahal was commissioned in 1893 CE by General Khadga Shamsher Jung Bahadur Rana on the banks of the Kali Gandaki River in devoted memory of his late wife Tej Kumari.",
                "16वीं-18वीं सदी में शक्तिशाली सेन राजवंश की राजधानी रहे तानसेन में नेवारी व्यापार व हस्तकला का विकास हुआ। काली गंडकी नदी तट पर स्थित प्रसिद्ध 'रानी महल' का निर्माण 1893 ई. में खड्ग शमशेर राणा ने अपनी दिवंगत पत्नी की स्मृति में कराया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Tansen charms travelers with tranquil pine walks up Shreenagar Danda facing the Dhaulagiri-Annapurna massif, traditional Palpali Dhaka weaving workshops, and gleaming handcrafted bronze karuwa pitchers.",
                "आज श्रीनगर डाँडा से धौलागिरि-अन्नपूर्णा हिमशृंखला के दर्शन, पाल्पाली ढाका बुनाई और हस्तनिर्मित 'करुवा' पात्र तानसेन को अनूठी पहचान देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb Shreenagar Hill viewpoint at dawn for sweeping sunrise views across Himalayan peaks.\n• Hike or take a short drive down to riverside Rani Mahal along the sacred Kali Gandaki gorge.\n• Pick up handwoven Palpali Dhaka textiles and traditional brass Karuwa souvenirs.",
                "• सूर्योदय के समय श्रीनगर पहाड़ी से धौलागिरि और अन्नपूर्णा चोटियों के अद्भुत दृश्य देखें।\n• काली गंडकी नदी के तट पर बने भव्य रानी महल की यात्रा अवश्य करें।\n• पाल्पा की प्रसिद्ध ढाका टोपी/वस्त्र और पीतल का करूवा हस्तशिल्प देखना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Reached overland via Bhairahawa / Gorakhpur border crossing.", "गोरखपुर / भैरहवा सीमा से सिद्धार्थ राजमार्ग द्वारा पहुँच।"),
                flight = LocalizedText("Gautam Buddha International Airport, Bhairahawa (65 km) or Pokhara Airport (120 km).", "गौतम बुद्ध अंतरराष्ट्रीय हवाई अड्डा, भैरहवा (65 किमी) या पोखरा (120 किमी)।"),
                bus = LocalizedText("Frequent buses along the scenic Siddhartha Highway connect Butwal (38 km) and Pokhara directly to Tansen.", "बुटवल (38 किमी) और पोखरा से सिद्धार्थ राजमार्ग पर नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rani Mahal Palace (13 km)", "रानी महल (13 किमी)"),
                LocalizedText("Shreenagar Hill Pine Park (2 km)", "श्रीनगर हिल पार्क (2 किमी)"),
                LocalizedText("Ridi Kshetra Sacred Confluence (35 km)", "रिडी क्षेत्र संगम (35 किमी)")
            ),
            latitude = 27.8673,
            longitude = 83.5467,
            rating = 4.7,
            wikiTitle = "Tansen,_Nepal",
            commonsQuery = "Tansen Palpa Rani Mahal Nepal"
        )
    )
}
