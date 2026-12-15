package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object BhutanPlacesPart1 {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "bt_tigers_nest",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Tiger's Nest (Paro Taktsang)", "टाइगर नेस्ट (पारो ताक्तसांग)"),
            region = LocalizedText("Paro Valley, Bhutan", "पारो घाटी, भूटान"),
            tagline = LocalizedText(
                "Iconic cliffside Himalayan monastery suspended 900 meters above Paro Valley",
                "पारो घाटी से 900 मीटर ऊँची खड़ी चट्टान पर बसा दिव्य बौद्ध मठ"
            ),
            overview = LocalizedText(
                "Clinging miraculously to a sheer vertical granite cliff at 3,120 meters, Paro Taktsang—affectionately known around the world as Tiger's Nest—is the spiritual heart and unmistakable symbol of Bhutan. Whitewashed timber temples crowned with gilded roofs cascade organically along natural rock ledges linked by steep stone stairways and a narrow bridge over a plunging mountain waterfall.\n\n" +
                    "Reaching the sanctuary requires a deeply rewarding 2.5-hour pine-forest hike from the valley floor past spinning water-powered prayer wheels, mossy rhododendron boughs, and strings of vibrant prayer flags dancing in crisp Himalayan breezes.\n\n" +
                    "Inside the candlelit inner cave shrines, gentle monastic chants and swirling juniper incense create an unforgettable feeling of standing suspended between heaven and earth.",
                "3,120 मीटर की ऊँचाई पर सीधी ग्रेनाइट चट्टान से अद्भुत रूप से चिपका पारो ताक्तसांग—जिसे विश्व भर में 'टाइगर नेस्ट' कहा जाता है—भूटान की आध्यात्मिक आत्मा और सबसे प्रसिद्ध पहचान है। सुनहरी छतों वाले श्वेत मंदिर चट्टानों की कगारों पर बने हैं, जो पाषाण सीढ़ियों और एक झरने के ऊपर बने पुल से जुड़े हैं।\n\n" +
                    "यहाँ पहुँचने के लिए देवदार वनों, जलचालित प्रार्थना चक्रों और लहराते रंगीन प्रार्थना ध्वजों के बीच लगभग 2.5 घंटे की सुखद पर्वतीय पदयात्रा करनी होती है।\n\n" +
                    "दीयों से प्रकाशित भीतरी गुफा मंदिरों में धूप की सुगंध और बौद्ध मंत्रों की गूँज मानो धरती और आकाश के मध्य दिव्य शांति का अनुभव कराती है।"
            ),
            historyAndOrigin = LocalizedText(
                "According to revered Vajrayana Buddhist tradition, in the 8th century CE Guru Padmasambhava (Guru Rinpoche) flew here from Tibet upon the back of a flying tigress to subdue negative forces and meditate for three years, three months, three weeks, and three days inside the cliff cave—bringing Buddhism to Bhutan. In 1692, the fourth Druk Desi Gyalse Tenzin Rabgye built the remarkable monastery complex around the sacred Pelphug cave.",
                "वज्रयान बौद्ध परंपरा के अनुसार आठवीं शताब्दी में गुरु पद्मसंभव (गुरु रिनपोछे) एक उड़ती हुई बाघिन पर सवार होकर तिब्बत से यहाँ आए और इस चट्टानी गुफा में गहन ध्यान साधना कर भूटान में बौद्ध धर्म का प्रकाश फैलाया। 1692 में चौथे द्रुक देसी ग्यालसे तेनजिंग रबग्ये ने पावन गुफा के चारों ओर वर्तमान भव्य मठ का निर्माण कराया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Lovingly restored to traditional architectural splendor after a 1998 fire, Paro Taktsang remains an active pilgrimage sanctuary cherished by every Bhutanese family, who aspire to climb here at least once in their lifetime. Photography is prohibited inside the sacred chapels to preserve meditative stillness, while the hillside Cafeteria viewpoint offers one of Asia's most famous travel panoramas.",
                "1998 की अग्नि घटना के बाद पारंपरिक भूटानी शिल्प से पुनः निर्मित पारो ताक्तसांग आज भी अत्यंत जीवंत तीर्थ है। प्रत्येक भूटानी नागरिक जीवन में कम से कम एक बार यहाँ की यात्रा करना पुण्य मानता है। गर्भगृह के भीतर शांति हेतु फोटोग्राफी वर्जित है, जबकि मार्ग के व्यूपॉइंट से इसका अद्भुत दृश्य दिखता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Begin the hike early in the morning for cooler mountain air, clear sunlit cliff views, and gentler trail crowds.\n• Wear sturdy hiking shoes with ankle grip and carry a refillable water bottle plus a light windproof jacket.\n• Pause at the halfway pine-deck viewpoint to gaze straight across the chasm at the hanging monastery.\n• Dress respectfully covering shoulders and knees, and follow your licensed guide through the main Guru Rinpoche cave chapel.",
                "• शीतल मौसम और स्वच्छ धूप में मठ की सुंदरता देखने के लिए सुबह जल्दी ट्रेक प्रारंभ करें।\n• पहाड़ी चढ़ाई के लिए मजबूत ट्रेकिंग जूते, पानी की बोतल और हल्की विंडप्रूफ जैकेट साथ रखें।\n• मार्ग के मध्य व्यूपॉइंट से चट्टान पर टिके संपूर्ण मठ का अद्भुत दृश्य निहारें।\n• मठ के भीतर शालीन वस्त्र पहनें और पावन गुरु रिनपोछे गुफा के दर्शन अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest Indian railheads are Hasimara (HSA) and New Jalpaiguri (NJP), crossing via Phuentsholing border (165 km).", "निकटतम भारतीय रेलवे स्टेशन हसीमारा (HSA) या NJP हैं, जहाँ से फुएंत्शोलिंग सीमा होकर पारो पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is just 18 km away with direct flights from Delhi, Kolkata, Bagdogra, and Kathmandu.", "पारो अंतरराष्ट्रीय हवाई अड्डा (PBH) मात्र 18 किमी दूर है; दिल्ली, कोलकाता व काठमांडू से सीधी उड़ानें हैं।"),
                bus = LocalizedText("A scenic 25-minute drive north of Paro town reaches Ramthangkha trailhead parking.", "पारो शहर से 25 मिनट की ड्राइव पर रामथंगखा ट्रेलहेड स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kyichu Lhakhang 7th-Century Temple (9 km)", "क्युचु लखांग मंदिर (9 किमी)"),
                LocalizedText("Drukgyel Dzong Mountain Fortress (10 km)", "द्रुकग्येल जोंग किला (10 किमी)"),
                LocalizedText("Rinpung Dzong Paro (12 km)", "रिनपुंग जोंग पारो (12 किमी)")
            ),
            latitude = 27.4919,
            longitude = 89.3635,
            rating = 5.0,
            wikiTitle = "Paro_Taktsang",
            commonsQuery = "Paro Taktsang Tiger's Nest monastery Bhutan"
        ),
        TouristPlace(
            id = "bt_buddha_dordenma",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Buddha Dordenma (Kuensel Phodrang)", "बुद्ध दोर्देनमा प्रतिमा (थिम्पू)"),
            region = LocalizedText("Thimphu, Bhutan", "थिम्पू, भूटान"),
            tagline = LocalizedText(
                "Colossal 51.5-meter gilded bronze Shakyamuni Buddha blessing Thimphu Valley",
                "थिम्पू घाटी को आशीर्वाद देती 51.5 मीटर ऊँची स्वर्ण-कांस्य शाक्यमुनि बुद्ध प्रतिमा"
            ),
            overview = LocalizedText(
                "Crowning the forested ridge of Kuensel Phodrang Nature Park overlooking the entire southern entry into Bhutan's capital, Buddha Dordenma is one of the largest seated Buddha statues on Earth. Standing 51.5 meters tall in gleaming gold-gilded bronze, the serene Shakyamuni Buddha radiates quiet majesty visible from almost every corner of Thimphu.\n\n" +
                    "Inside the colossal throne hall beneath the statue resides an extraordinary spiritual treasure: 125,000 smaller gilded bronze Buddha statues—100,000 measuring 8 inches and 25,000 measuring 12 inches—aligned in luminous shimmering rows around a grand meditation sanctuary.\n\n" +
                    "From the wide granite plaza encircling the lotus throne, sweeping views open over Thimphu's wooded ridges and pine-lined hiking trails.",
                "भूटान की राजधानी थिम्पू की हरी पहाड़ी कुएंसेल फोडरंग पर विराजमान बुद्ध दोर्देनमा विश्व की सबसे बड़ी बैठी हुई बुद्ध प्रतिमाओं में से एक है। 51.5 मीटर ऊँची स्वर्ण-जड़ित कांस्य की यह शांत शाक्यमुनि प्रतिमा पूरी थिम्पू घाटी से चमकती दिखाई देती है।\n\n" +
                    "विशाल कमल सिंहासन के भीतर बने भव्य ध्यान कक्ष में 1,25,000 छोटी स्वर्ण-कांस्य बुद्ध प्रतिमाएँ सुसज्जित हैं, जो अद्भुत आध्यात्मिक आभा बिखेरती हैं।\n\n" +
                    "विस्तृत ग्रेनाइट प्रांगण से पूरी थिम्पू घाटी और देवदार की पहाड़ियों का अत्यंत मनोरम दृश्य दिखाई देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed between 2006 and 2015 to celebrate the 60th birth anniversary of Bhutan's beloved Fourth Dragon King, Jigme Singye Wangchuck, the monumental statue fulfills two centuries-old prophecies—one attributed to Guru Padmasambhava in the 8th century and another by yogi Sonam Zangpo—foretelling a giant Buddha in the region radiating peace and happiness across the world.",
                "भूटान के चतुर्थ राजा जिग्मे सिंग्ये वांगचुक की 60वीं जयंती के उपलक्ष्य में 2006 से 2015 के मध्य निर्मित यह महाप्रतिमा आठवीं सदी में गुरु पद्मसंभव और योगी सोनम जांगपो की प्राचीन भविष्यवाणियों को पूर्ण करती है, जिनमें विश्व शांति हेतु यहाँ विशाल बुद्ध प्रतिमा की स्थापना का उल्लेख था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Buddha Point is both a deeply cherished prayer sanctuary and Thimphu's favorite scenic promenade. Surrounding the plaza stretches the 943-acre Kuensel Phodrang Nature Park, where locals and visitors walk or cycle peaceful blue-pine forest trails beneath fluttering prayer flags.",
                "आज बुद्ध पॉइंट थिम्पू का सबसे प्रिय आध्यात्मिक और दर्शनीय स्थल है। इसके चारों ओर 943 एकड़ का कुएंसेल फोडरंग नेचर पार्क फैला है जहाँ यात्री नीले चीड़ के शांत जंगलों में पैदल सैर और साइकिलिंग का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in crisp morning light or golden late afternoon when sunlight turns the gilded bronze luminous against cobalt Himalayan skies.\n• Step quietly inside the cavernous meditation hall beneath the throne to admire the 125,000 miniature golden Buddhas and intricate ceiling mandalas.\n• Walk the gentle 2-hour pine-ridge trail connecting Buddha Point toward Changangkha Lhakhang overlooking Thimphu.\n• Bring a light jacket as the exposed ridge feels noticeably breezier than downtown Thimphu.",
                "• प्रातःकालीन या संध्या की सुनहरी धूप में जाएँ जब नीले आकाश के सामने स्वर्ण प्रतिमा दमक उठती है।\n• सिंहासन के भीतर स्थित शांत ध्यान कक्ष में 1,25,000 लघु स्वर्ण बुद्ध प्रतिमाओं और मंडल चित्रों का अवलोकन करें।\n• बुद्ध पॉइंट से चंगंगखा लखांग तक शांत चीड़ वन पगडंडी पर सुगम सैर का आनंद लें।\n• ऊँची पहाड़ी पर तेज हवा के कारण हल्की जैकेट साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Enter Bhutan via Phuentsholing border from Hasimara (India) and ascend to Thimphu.", "भारत के हसीमारा स्टेशन से फुएंत्शोलिंग सीमा होकर थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 54 km west (~1 hr 15 min drive along scenic river highway).", "पारो हवाई अड्डा (PBH) 54 किमी (लगभग सवा घंटे की ड्राइव) दूर है।"),
                bus = LocalizedText("Only 6 km (15 minutes) uphill by cab from Thimphu Clock Tower Square.", "थिम्पू क्लॉक टावर से मात्र 6 किमी (15 मिनट) की पहाड़ी ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("National Memorial Chorten (5 km)", "राष्ट्रीय स्मारक चोर्टेन (5 किमी)"),
                LocalizedText("Changangkha Lhakhang Ridge Temple (6 km)", "चंगंगखा लखांग मंदिर (6 किमी)"),
                LocalizedText("Tashichho Dzong Thimphu (8 km)", "ताशिछो जोंग थिम्पू (8 किमी)")
            ),
            latitude = 27.4439,
            longitude = 89.6456,
            rating = 4.9,
            wikiTitle = "Buddha_Dordenma_statue",
            commonsQuery = "Buddha Dordenma statue Thimphu Bhutan"
        ),
        TouristPlace(
            id = "bt_kyichu_lhakhang",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Kyichu Lhakhang", "क्युचु लखांग मंदिर"),
            region = LocalizedText("Paro Valley, Bhutan", "पारो घाटी, भूटान"),
            tagline = LocalizedText(
                "Sacred 7th-century twin sanctuary—one of Bhutan's oldest living Himalayan temples",
                "सातवीं शताब्दी का पावन मंदिर—भूटान के सबसे प्राचीन जीवंत बौद्ध तीर्थों में से एक"
            ),
            overview = LocalizedText(
                "Nestled quietly among golden rice paddies and fragrant orange trees in northern Paro Valley, Kyichu Lhakhang exudes an extraordinary sense of timeless peace. Its tranquil cobbled courtyard encloses two complementary shrines—the original 7th-century Jowo Temple and the gracefully matched 1968 Guru Temple—ringed by rows of bright crimson-and-gold prayer wheels.\n\n" +
                    "Inside the softly lit inner sanctum sits the revered Jowo Jamba (Shakyamuni Buddha) statue cast in the 7th century, its wooden floorboards worn smooth by more than thirteen centuries of devout prostrations.\n\n" +
                    "Two miraculous orange trees inside the courtyard are famed across Bhutan for bearing fruit year-round even in freezing Himalayan winters.",
                "उत्तरी पारो घाटी के शांत धान के खेतों और संतरे के पेड़ों के बीच स्थित क्युचु लखांग असीम आध्यात्मिक शांति का अनुभव कराता है। इसके शांत पाषाण प्रांगण में सातवीं सदी का मूल जोवो मंदिर और 1968 में निर्मित गुरु मंदिर स्थित हैं, जो रंगीन प्रार्थना चक्रों से घिरे हैं।\n\n" +
                    "भीतरी गर्भगृह में सातवीं सदी की अत्यंत पूजनीय शाक्यमुनि बुद्ध प्रतिमा विराजमान है, जहाँ 1,300 वर्षों की श्रद्धालुओं की वंदना से लकड़ी का फर्श चिकना हो गया है।\n\n" +
                    "प्रांगण में स्थित दो संतरे के वृक्ष कड़ाके की सर्दी में भी वर्ष भर फल देने के लिए संपूर्ण भूटान में प्रसिद्ध हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 659 CE by Tibetan Dharma King Songtsen Gampo, Kyichu Lhakhang was one of 108 geomantic border-taming temples miraculously erected across the Himalayas to pin down a giant ogress obstructing the spread of Buddhism—specifically anchoring her left foot. Guru Padmasambhava blessed the shrine in the 8th century, and Royal Grandmother Ashi Kesang Choden Wangchuck added the adjoining Guru Lhakhang in 1968.",
                "659 ईस्वी में तिब्बती धर्म राजा सोंगत्सेन गम्पो द्वारा निर्मित क्युचु लखांग हिमालय भर में बौद्ध धर्म की स्थापना हेतु बनाए गए 108 पावन मंदिरों में से एक है। आठवीं सदी में गुरु पद्मसंभव ने इस पावन स्थल को आशीर्वाद दिया और 1968 में राजमाता आशी केसांग चोदेन वांगचुक ने यहाँ दूसरा मंदिर जुड़वाया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Kyichu Lhakhang remains deeply beloved by local elders who spin prayer wheels throughout the morning while whispering mantras. For travelers arriving in Paro, it offers an intimate, unhurried window into Bhutan's unbroken 1,300-year spiritual continuity right before or after hiking to Tiger's Nest.",
                "आज भी पारो के बुजुर्ग श्रद्धालु प्रातःकाल यहाँ प्रार्थना चक्र घुमाते और मंत्र जपते दिखाई देते हैं। टाइगर नेस्ट यात्रा से पूर्व या पश्चात यहाँ का शांत वातावरण भूटान की 1,300 वर्ष पुरानी जीवंत परंपरा से जोड़ता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Spin the outer rows of hand-painted prayer wheels clockwise and light a traditional butter lamp inside the courtyard lamp house.\n• Observe the ancient worn wooden planks inside the original 7th-century Jowo Temple.\n• Pause to admire the twin courtyard orange trees and delicate wall murals depicting the life of Guru Rinpoche.\n• Pair seamlessly on the same morning drive with Paro Taktsang (Tiger's Nest) just 9 km north.",
                "• प्रांगण के चारों ओर लगे हाथ से चित्रित प्रार्थना चक्रों को दक्षिणावर्त घुमाएँ और दीपगृह में मक्खन का दीपक जलाएँ।\n• सातवीं सदी के मूल जोवो मंदिर के भीतर प्राचीन काष्ठ कला और पावन प्रतिमा के दर्शन करें।\n• प्रांगण के प्रसिद्ध संतरे के वृक्ष और गुरु रिनपोछे के भित्तिचित्र निहारें।\n• टाइगर नेस्ट की यात्रा के साथ ही मार्ग में इस पावन मंदिर के दर्शन आसानी से किए जा सकते हैं।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Best Mar–May & Sep–Nov)", "वर्ष भर (मार्च-मई और सितंबर-नवंबर सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("Reach Paro via Phuentsholing border from Hasimara (India).", "भारत के हसीमारा स्टेशन से फुएंत्शोलिंग सीमा होकर पारो पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is just 10 km south (~20 min drive).", "पारो हवाई अड्डा (PBH) मात्र 10 किमी (20 मिनट) दूर है।"),
                bus = LocalizedText("Located 5 km northwest of Paro town directly along the main road toward Tiger's Nest.", "पारो शहर से मात्र 5 किमी दूर टाइगर नेस्ट मार्ग पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Paro Taktsang / Tiger's Nest (9 km)", "टाइगर नेस्ट मठ (9 किमी)"),
                LocalizedText("Rinpung Dzong Paro (5 km)", "रिनपुंग जोंग (5 किमी)"),
                LocalizedText("National Museum of Bhutan (6 km)", "भूटान राष्ट्रीय संग्रहालय (6 किमी)")
            ),
            latitude = 27.4414,
            longitude = 89.3761,
            rating = 4.9,
            wikiTitle = "Kyichu_Lhakhang",
            commonsQuery = "Kyichu Lhakhang temple Paro Bhutan"
        ),
        TouristPlace(
            id = "bt_chimi_lhakhang",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Chimi Lhakhang (Temple of Fertility)", "चिमी लखांग मंदिर"),
            region = LocalizedText("Lobesa, Punakha Valley", "लोबेसा, पुनाखा घाटी"),
            tagline = LocalizedText(
                "Joyful hilltop shrine surrounded by terraced emerald Punakha rice fields",
                "पुनाखा के हरे-भरे सीढ़ीदार धान खेतों के मध्य पहाड़ी पर स्थित मंगलकारी मंदिर"
            ),
            overview = LocalizedText(
                "Crowning a gentle rounded hillock amidst shimmering terraced paddy fields and mustard blossoms in warm Punakha Valley, Chimi Lhakhang is one of Bhutan's most beloved and culturally fascinating pilgrimage shrines. Approaching it requires a delightful 20-minute level footpath walk straight through traditional Sopsokha village and emerald farmland.\n\n" +
                    "Inside its sunlit courtyard stands a sacred Bodhi tree grown from a sapling brought from Bodh Gaya, beside the gilded-roof temple dedicated to Bhutan's legendary saint Drukpa Kunley.\n\n" +
                    "Known across the Himalayan kingdom as the Temple of Fertility, couples from Bhutan and around the globe come here to receive blessings for healthy children and joyful family harmony.",
                "पुनाखा की हरी-भरी घाटी में सीढ़ीदार धान और सरसों के खेतों के बीच एक सुंदर टीले पर स्थित चिमी लखांग भूटान के सबसे लोकप्रिय और रोचक धार्मिक स्थलों में से एक है। यहाँ पहुँचने के लिए पारंपरिक सोपसोखा गाँव और लहलहाते खेतों के बीच 20 मिनट की आनंददायक पैदल सैर करनी होती है।\n\n" +
                    "मंदिर के शांत प्रांगण में बोधगया से लाए गए पौधे से विकसित पावन बोधि वृक्ष स्थित है और यह मंदिर भूटान के प्रसिद्ध संत द्रुकपा कुनले को समर्पित है।\n\n" +
                    "संतान प्राप्ति और पारिवारिक सुख-समृद्धि के आशीर्वाद हेतु भूटान व विश्व भर से दंपति बड़ी श्रद्धा से यहाँ आते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Built in 1499 by Lama Ngawang Choegyel—cousin of the iconic 15th-century Tibetan-Bhutanese master Drukpa Kunley (affectionately remembered as the 'Divine Madman')—the temple marks the sacred knoll where Drukpa Kunley subdued a troublesome demoness of Dochula Pass using humor, wisdom, and unorthodox spiritual teachings that cut through rigid dogma.",
                "1499 में लामा न्गावांग चोएग्येल द्वारा निर्मित यह मंदिर 15वीं सदी के महान संत द्रुकपा कुनले की स्मृति में बनाया गया, जिन्होंने लोक-हास्य, करुणा और अद्वितीय आध्यात्मिक ज्ञान से दोचुला क्षेत्र की बाधाओं को शांत किया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Chimi Lhakhang radiates warm rural Bhutanese hospitality. Resident monks gladly share traditional blessings and keep a treasured album of joyful thank-you letters and baby photographs sent by families worldwide. Walking through Sopsokha village also showcases traditional rammed-earth farmhouses adorned with auspicious Bhutanese protective murals.",
                "आज चिमी लखांग ग्रामीण भूटानी आतिथ्य और जीवंत लोकसंस्कृति का अद्भुत केंद्र है। यहाँ के भिक्षु श्रद्धालुओं को पारंपरिक आशीर्वाद देते हैं, और सोपसोखा गाँव की मिट्टी की पारंपरिक हवेलियों पर बने मंगलकारी भित्तिचित्र भूटानी लोकपरंपरा का परिचय कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Enjoy the unhurried 20-minute walk from Lobesa village road across wooden stream footbridges and seasonal green or golden rice terraces.\n• Admire the serene Bodhi tree and ancient wall frescoes inside the sunlit temple courtyard.\n• Browse small family artisan workshops in Sopsokha village for hand-carved wooden crafts and traditional red rice.\n• Pair effortlessly with Punakha Dzong and the Punakha Suspension Bridge just 12 km north.",
                "• लोबेसा मार्ग से धान के हरे या सुनहरे खेतों के बीच से 20 मिनट की शांत पैदल सैर का पूरा आनंद लें।\n• प्रांगण के पवित्र बोधि वृक्ष और प्राचीन भित्तिचित्रों का अवलोकन करें।\n• सोपसोखा गाँव में पारंपरिक काष्ठ कला और प्रसिद्ध भूटानी लाल चावल (रेड राइस) देखें।\n• मात्र 12 किमी उत्तर में स्थित पुनाखा जोंग और सस्पेंशन ब्रिज की यात्रा इसी दिन जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Warm Punakha valley winter)", "अक्टूबर से अप्रैल (पुनाखा का सुखद मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Enter via Phuentsholing border from Hasimara (India) onward through Thimphu.", "हसीमारा और फुएंत्शोलिंग सीमा से थिम्पू होते हुए पुनाखा पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 115 km west (~3 hrs scenic drive over Dochula Pass).", "पारो हवाई अड्डा (PBH) दोचुला दर्रे के रास्ते लगभग 3 घंटे (115 किमी) दूर है।"),
                bus = LocalizedText("Located at Lobesa along the Thimphu–Punakha highway, 20 minutes south of Punakha Dzong.", "थिम्पू-पुनाखा राजमार्ग पर लोबेसा में स्थित है, जो पुनाखा जोंग से 20 मिनट दक्षिण में है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Punakha Dzong Confluence Fortress (12 km)", "पुनाखा जोंग किला (12 किमी)"),
                LocalizedText("Punakha Suspension Bridge (14 km)", "पुनाखा सस्पेंशन ब्रिज (14 किमी)"),
                LocalizedText("Dochula Pass 108 Chortens (35 km)", "दोचुला दर्रा 108 स्तूप (35 किमी)")
            ),
            latitude = 27.5083,
            longitude = 89.8825,
            rating = 4.8,
            wikiTitle = "Chimi_Lhakhang",
            commonsQuery = "Chimi Lhakhang Punakha rice fields Bhutan"
        ),
        TouristPlace(
            id = "bt_punakha_dzong",
            country = Country.BHUTAN,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Punakha Dzong", "पुनाखा जोंग"),
            region = LocalizedText("Punakha Valley, Bhutan", "पुनाखा घाटी, भूटान"),
            tagline = LocalizedText(
                "Palace of Great Happiness floating between the turquoise Pho Chhu & Mo Chhu rivers",
                "फो छू और मो छू नदियों के संगम पर सुशोभित 'महान आनंद का राजमहल'"
            ),
            overview = LocalizedText(
                "Majestically anchored on a narrow spit of land where the crystalline Pho Chhu (Father River) and Mo Chhu (Mother River) merge, Punakha Dzong—officially Pungtang Dewa Chhenbi Phodrang ('Palace of Great Happiness')—is widely admired as Bhutan's most breathtaking fortress-monastery.\n\n" +
                    "Approached across a graceful cantilevered wooden Bazam bridge painted in vibrant Himalayan motifs, its soaring whitewashed walls, crimson timber balconies, and tiered golden roofs rise like a grand ship sailing down the valley. Every spring, lilac jacaranda blossoms burst into bloom along its riverbanks, turning the fortress into an unforgettable painting.\n\n" +
                    "Inside stretch three serene flagstone courtyards, soaring painted pillars, and the grand Hundred-Pillar Assembly Hall adorned with intricate Buddhist murals.",
                "फो छू (पिता नदी) और मो छू (माता नदी) के निर्मल संगम पर स्थित पुनाखा जोंग—जिसे 'पुंगतांग देवा छेनबी फोडरंग' (महान आनंद का महल) कहा जाता है—भूटान का सबसे भव्य और सुंदर किला-मठ माना जाता है।\n\n" +
                    "पारंपरिक नक्काशीदार लकड़ी के बाज़ाम पुल को पार करते ही इसकी भव्य श्वेत दीवारें, सिंदूरी छज्जे और स्वर्ण छतें नदी के मध्य तैरते विशाल राजमहल जैसी प्रतीत होती हैं। वसंत ऋतु में किनारे खिलते बैंगनी जकरांडा फूल इसकी सुंदरता को स्वर्गिक बना देते हैं।\n\n" +
                    "किले के भीतर तीन विशाल पाषाण प्रांगण और सौ-स्तंभों वाला अद्भुत सभागार भूटानी कला की पराकाष्ठा दर्शाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 1637–38 by Zhabdrung Ngawang Namgyal—the great unifier of Bhutan—entirely without a single iron nail, Punakha Dzong is the kingdom's second oldest and second largest dzong. It served as Bhutan's royal capital and seat of government until 1955, witnessed the historic coronation of Bhutan's first king Ugyen Wangchuck in 1907, and hosted the royal wedding of the Fifth Dragon King in 2011.",
                "भूटान के एकीकरणकर्ता झाबद्रुंग न्गावांग नामग्याल द्वारा 1637-38 में बिना किसी लोहे की कील के निर्मित पुनाखा जोंग भूटान का दूसरा सबसे प्राचीन और विशाल जोंग है। 1955 तक यह भूटान की राजधानी रहा, 1907 में यहीं प्रथम राजा का राज्याभिषेक हुआ और 2011 में वर्तमान नरेश का शाही विवाह भी यहीं संपन्न हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Punakha Dzong remains the warm winter residence of the Je Khenpo (Chief Abbot) and the Central Monastic Body, who migrate south from chilly Thimphu every autumn. Every February–March, the colorful Punakha Drubchen and Tshechu festivals fill its courtyards with dramatic masked cham dances honoring 17th-century victories.",
                "आज भी पुनाखा जोंग भूटान के मुख्य धर्माध्यक्ष (जे खेन्पो) और केंद्रीय भिक्षु संघ का शीतकालीन निवास है। फरवरी-मार्च में यहाँ आयोजित पुनाखा द्रुबचेन और त्शेचु उत्सव पारंपरिक मुखौटा नृत्यों से परिसर को जीवंत कर देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pause on the riverbanks near the wooden Bazam bridge for iconic reflections of the dzong framed by turquoise rapids.\n• Visit in late April or May to see lilac jacaranda trees blooming brilliantly against the whitewashed fortress walls.\n• Walk just 10 minutes north across Bhutan's longest pedestrian Punakha Suspension Bridge (160 m) strung with prayer flags.\n• Wear full-sleeved shirts and long trousers/skirts as required inside active Bhutanese monastic dzongs.",
                "• पारंपरिक लकड़ी के बाज़ाम पुल के पास नदी किनारे से पानी में जोंग का भव्य प्रतिबिंब निहारें।\n• अप्रैल-मई में श्वेत दीवारों के सामने खिले बैंगनी जकरांडा फूलों का मनमोहक सौंदर्य देखें।\n• मात्र 10 मिनट उत्तर में स्थित भूटान के सबसे लंबे (160 मीटर) पुनाखा सस्पेंशन ब्रिज पर पैदल चलें।\n• सक्रिय मठ-दुर्ग होने के कारण पूरी बाजू के शालीन वस्त्र पहनकर प्रवेश करें।"
            ),
            bestTimeToVisit = LocalizedText("October to May (Jacaranda blooms in April–May)", "अक्टूबर से मई (अप्रैल-मई में जकरांडा फूल)"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara (India) and Phuentsholing border onward through Thimphu.", "हसीमारा व फुएंत्शोलिंग सीमा से थिम्पू होते हुए पुनाखा पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 125 km west (~3.5 hrs drive via Thimphu and Dochula Pass).", "पारो हवाई अड्डा (PBH) दोचुला दर्रे के रास्ते 125 किमी (लगभग 3.5 घंटे) दूर है।"),
                bus = LocalizedText("Scenic 2.5-hour drive east of Thimphu descending from Dochula Pass into subtropical Punakha Valley.", "थिम्पू से दोचुला दर्रे से उतरते हुए 2.5 घंटे की मनोरम ड्राइव द्वारा पुनाखा पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Punakha Suspension Bridge (2 km)", "पुनाखा सस्पेंशन ब्रिज (2 किमी)"),
                LocalizedText("Khamsum Yulley Namgyal Chorten (9 km)", "खामसुम युल्ले स्तूप (9 किमी)"),
                LocalizedText("Chimi Lhakhang Temple (12 km)", "चिमी लखांग मंदिर (12 किमी)")
            ),
            latitude = 27.5820,
            longitude = 89.8631,
            rating = 5.0,
            wikiTitle = "Punakha_Dzong",
            commonsQuery = "Punakha Dzong Bhutan river confluence bridge"
        ),
        TouristPlace(
            id = "bt_tashichho_dzong",
            country = Country.BHUTAN,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Tashichho Dzong", "ताशिछो जोंग"),
            region = LocalizedText("Thimphu, Bhutan", "थिम्पू, भूटान"),
            tagline = LocalizedText(
                "Fortress of the Glorious Religion—grand summer capital seat beside the Wang Chhu",
                "वांग छू नदी तट पर भूटान के राजसिंहासन और भिक्षु संघ का भव्य ग्रीष्मकालीन दुर्ग"
            ),
            overview = LocalizedText(
                "Standing regally amid manicured rose gardens along the western bank of the Wang Chhu River at the northern edge of Thimphu, Tashichho Dzong ('Fortress of the Glorious Religion') is the majestic ceremonial heart of modern Bhutan. Its monumental two-story white walls, richly carved red-and-gold window frames, and four soaring corner towers crowned with golden spires epitomize Bhutanese architectural balance.\n\n" +
                    "Uniquely housing both temporal and spiritual pillars of the kingdom, it encompasses the Throne Room and offices of His Majesty the King alongside the summer seat of the Central Monastic Body.\n\n" +
                    "Every evening at dusk, warm golden floodlights illuminate the entire fortress against twilight Himalayan hills while monks gather for the dignified flag-lowering ceremony.",
                "थिम्पू के उत्तरी छोर पर वांग छू नदी के पश्चिमी तट और सुंदर गुलाब उद्यानों के मध्य विराजमान ताशिछो जोंग ('गौरवशाली धर्म का दुर्ग') आधुनिक भूटान का भव्य राजकीय और आध्यात्मिक केंद्र है। इसकी विशाल श्वेत प्राचीरें, लाल-सुनहरी काष्ठ खिड़कियाँ और चार कोनों की स्वर्ण-शिखर मीनारें भूटानी स्थापत्य का सर्वोच्च आदर्श हैं।\n\n" +
                    "इस दुर्ग में भूटान नरेश का राजसिंहासन कक्ष तथा गर्मियों के दौरान मुख्य भिक्षु संघ का निवास एक साथ स्थित हैं।\n\n" +
                    "संध्या के समय जब सुनहरी रोशनियाँ पूरे दुर्ग को जगमगाती हैं और भिक्षु पारंपरिक ध्वज अवरोहण अनुष्ठान करते हैं, तो वातावरण अत्यंत गरिमामय हो उठता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Tracing its origins to a 1216 hilltop monastery founded by Lama Gyalwa Lhanangpa, the dzong was moved to the valley floor and christened Tashichho Dzong in 1641 by Zhabdrung Ngawang Namgyal. When Thimphu became Bhutan's permanent capital in 1952, the Third Dragon King Jigme Dorji Wangchuck undertook a masterful five-year traditional reconstruction (1962–1969) using zero nails or steel beams.",
                "1216 में लामा ग्यालवा ल्हानांगपा द्वारा स्थापित मूल मठ के स्थान पर 1641 में झाबद्रुंग न्गावांग नामग्याल ने इसका नाम 'ताशिछो जोंग' रखा। 1952 में थिम्पू के स्थायी राजधानी बनने के बाद तृतीय नरेश जिग्मे दोर्जी वांगचुक ने 1962-1969 के बीच बिना किसी लोहे की कील के इसका पारंपरिक पुनर्निर्माण कराया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Tashichho Dzong serves as the grand stage for the annual Thimphu Tshechu festival every autumn, where thousands dressed in handwoven ghos and kiras gather to watch sacred masked dances. Even on ordinary evenings, stepping through its landscaped courtyards offers a serene glimpse of living royal and monastic harmony.",
                "आज ताशिछो जोंग हर शरद ऋतु में भव्य 'थिम्पू त्शेचु' उत्सव का मुख्य मंच बनता है, जहाँ पारंपरिक घो और किरा परिधानों में सजे हजारों लोग पावन मुखौटा नृत्य देखते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Watch the dignified late-afternoon ceremonial lowering of the national flag in front of the main courtyard.\n• Admire the towering central Utse (main prayer tower) and golden Buddha temple inside the northern monastic courtyard.\n• Capture unforgettable evening photographs from the riverside promenade across Wang Chhu as the dzong lights up at twilight.\n• Pair your visit with nearby Royal Takin Preserve and the National Folk Heritage Museum.",
                "• संध्या के समय मुख्य प्रांगण के सामने होने वाले गरिमामय राष्ट्रीय ध्वज अवरोहण समारोह को अवश्य देखें।\n• उत्तरी प्रांगण में स्थित भव्य केंद्रीय 'उत्से' मीनार और शांत बुद्ध मंदिर के दर्शन करें।\n• सूर्यास्त के बाद वांग छू नदी के पार से रोशनी में नहाए ताशिछो जोंग की शानदार तस्वीरें लें।\n• पास के रॉयल ताकिन अभयारण्य और लोक विरासत संग्रहालय की सैर भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November (Thimphu Tshechu in Sep/Oct)", "मार्च से मई और सितंबर से नवंबर (थिम्पू त्शेचु)"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara (India) and Phuentsholing border highway to Thimphu.", "हसीमारा और फुएंत्शोलिंग सीमा से सड़क मार्ग द्वारा थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 52 km away (~1 hr scenic drive).", "पारो हवाई अड्डा (PBH) 52 किमी (लगभग 1 घंटे की ड्राइव) दूर है।"),
                bus = LocalizedText("Just 2.5 km north of Thimphu city center—a quick 5-minute cab or pleasant riverside walk.", "थिम्पू शहर के केंद्र से मात्र 2.5 किमी उत्तर में स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Motithang Takin Preserve (4 km)", "मोतीथांग ताकिन अभयारण्य (4 किमी)"),
                LocalizedText("Folk Heritage Museum (2 km)", "लोक विरासत संग्रहालय (2 किमी)"),
                LocalizedText("Royal Textile Academy (2.5 km)", "रॉयल टेक्सटाइल अकादमी (2.5 किमी)")
            ),
            latitude = 27.4894,
            longitude = 89.6350,
            rating = 4.9,
            wikiTitle = "Tashichho_Dzong",
            commonsQuery = "Tashichho Dzong Thimphu Bhutan fortress"
        ),
        TouristPlace(
            id = "bt_rinpung_dzong",
            country = Country.BHUTAN,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Rinpung Dzong (Paro Dzong)", "रिनपुंग जोंग (पारो जोंग)"),
            region = LocalizedText("Paro, Bhutan", "पारो, भूटान"),
            tagline = LocalizedText(
                "Fortress on a Heap of Jewels guarding Paro River & traditional covered bridge",
                "पारो नदी के ऊपर 'रत्नों के ढेर पर बना दुर्ग' और ऐतिहासिक आच्छादित काष्ठ पुल"
            ),
            overview = LocalizedText(
                "Towering dramatically from a steep rocky hillside directly above the rushing Paro Chhu river, Rinpung Dzong—meaning 'Fortress on a Heap of Jewels'—is one of the finest masterpieces of Bhutanese fortress architecture. Its sweeping battered white walls, crimson woodwork, and terraced stone courtyards command every view across Paro Valley.\n\n" +
                    "Visitors walk down from the dzong through a cobbled lane to cross the beloved Nyamai Zam, a traditional covered wooden cantilever bridge framing postcard vistas of the fortress reflected in turquoise river currents.\n\n" +
                    "Inside the central courtyard stand intricate mandala wall paintings narrating the Wheel of Life, the cosmic universe, and the biography of yogi Milarepa.",
                "पारो छू नदी के ऊपर खड़ी चट्टानी पहाड़ी पर स्थित रिनपुंग जोंग—जिसका अर्थ है 'रत्नों के ढेर पर बना दुर्ग'—भूटानी दुर्ग स्थापत्य का उत्कृष्ट उदाहरण है। इसकी भव्य श्वेत प्राचीरें और लाल काष्ठ छज्जे पूरी पारो घाटी की शोभा बढ़ाते हैं।\n\n" +
                    "दुर्ग से पत्थर की ढलानदार राह उतरकर पारंपरिक ढके हुए लकड़ी के 'न्यामाई ज़ाम' पुल को पार करना अत्यंत मनोरम अनुभव है, जहाँ से नदी में किले का भव्य प्रतिबिंब दिखता है।\n\n" +
                    "प्रांगण की दीवारों पर जीवन-चक्र (व्हील ऑफ लाइफ), ब्रह्मांडीय मंडल और महान योगी मिलारेपा के सुंदर भित्तिचित्र सुशोभित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Consecrated in 1646 by Zhabdrung Ngawang Namgyal on the site of an earlier 15th-century Hungrel fort, Rinpung Dzong stood proudly as western Bhutan's stalwart defense against 17th-century invasions. Though damaged by fire in 1907, Penlop Dawa Penjor faithfully restored its grand timber structure to its original splendor.",
                "15वीं सदी के प्राचीन किले के स्थान पर 1646 में झाबद्रुंग न्गावांग नामग्याल द्वारा स्थापित रिनपुंग जोंग सदियों तक पश्चिमी भूटान का प्रमुख रक्षा दुर्ग रहा। 1907 की आग के बाद पारो के शासक दावा पेनजोर ने इसे मूल भव्य स्वरूप में पुनः निर्मित कराया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Rinpung Dzong houses both Paro's district administration and a thriving community of 200 Buddhist monks. Every spring it hosts the renowned Paro Tshechu, culminating before dawn when a colossal 30-meter embroidered silk Thongdrel scroll of Guru Padmasambhava is unfurled down the monastery wall.",
                "आज रिनपुंग जोंग पारो का जिला प्रशासनिक केंद्र और 200 बौद्ध भिक्षुओं का जीवंत मठ है। हर वसंत में यहाँ भव्य 'पारो त्शेचु' उत्सव होता है, जिसमें भोर से पहले गुरु पद्मसंभव का विशाल रेशमी 'थोंगद्रेल' पट खोला जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk slowly down the flagstone trail from the dzong across Nyamai Zam wooden bridge straight into charming Paro main street.\n• Inspect the vivid courtyard mural of the Four Harmonious Friends and the Cosmic Mandala beneath the timber gallery.\n• Gaze upward from the dzong walls to spot the circular Ta Dzong (National Museum) watching from the hilltop above.\n• Return after dusk to admire Rinpung Dzong warmly illuminated above the river.",
                "• जोंग से पत्थर की राह उतरकर पारंपरिक न्यामाई ज़ाम लकड़ी के पुल को पार करते हुए पारो बाजार तक पैदल सैर करें।\n• प्रांगण की दीवारों पर बने 'चार मैत्रीपूर्ण मित्र' और ब्रह्मांडीय मंडल के सुंदर चित्र ध्यान से देखें।\n• किले के ठीक ऊपर पहाड़ी पर स्थित गोलाकार ता जोंग (राष्ट्रीय संग्रहालय) की सैर भी साथ करें।\n• संध्या के समय नदी पार से रोशनी से जगमगाते रिनपुंग जोंग का दृश्य निहारें।"
            ),
            bestTimeToVisit = LocalizedText("March to May (Paro Tshechu in Mar/Apr) & Sep to Nov", "मार्च से मई (पारो त्शेचु) और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara (India) and Phuentsholing border onward to Paro.", "हसीमारा और फुएंत्शोलिंग सीमा से सड़क मार्ग द्वारा पारो पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is just 5 km (10 minutes) away.", "पारो अंतरराष्ट्रीय हवाई अड्डा (PBH) मात्र 5 किमी (10 मिनट) दूर है।"),
                bus = LocalizedText("Walkable directly from Paro town across the traditional wooden bridge.", "पारो शहर के केंद्र से पारंपरिक लकड़ी के पुल द्वारा पैदल आसानी से पहुँचा जा सकता है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("National Museum / Ta Dzong (600 m uphill)", "राष्ट्रीय संग्रहालय / ता जोंग (600 मीटर)"),
                LocalizedText("Paro Main Craft Street (1 km)", "पारो हस्तशिल्प बाजार (1 किमी)"),
                LocalizedText("Kyichu Lhakhang Temple (5 km)", "क्युचु लखांग मंदिर (5 किमी)")
            ),
            latitude = 27.4258,
            longitude = 89.4233,
            rating = 4.9,
            wikiTitle = "Rinpung_Dzong",
            commonsQuery = "Rinpung Dzong Paro Bhutan bridge"
        ),
        TouristPlace(
            id = "bt_trongsa_dzong",
            country = Country.BHUTAN,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Trongsa Dzong", "ट्रोंगसा जोंग"),
            region = LocalizedText("Trongsa, Central Bhutan", "ट्रोंगसा, मध्य भूटान"),
            tagline = LocalizedText(
                "Bhutan's largest ancestral royal fortress cascading like a dragon above Mangde Chhu Gorge",
                "मांगदे छू घाटी के ऊपर ड्रैगन समान फैला भूटान का सबसे विशाल ऐतिहासिक शाही दुर्ग"
            ),
            overview = LocalizedText(
                "Perched astonishingly on a narrow knife-edge promontory plunging hundreds of meters into the dramatic Mangde Chhu river gorge, Trongsa Dzong is the largest and most structurally dramatic fortress in Bhutan. Viewed from across the winding canyon road, its sprawling multi-level whitewashed terraces, red roofs, and 25 interconnected temples ripple down the mountain spur like a sleeping white dragon.\n\n" +
                    "Historically, the sole east-west mule trail across central Bhutan passed straight through the dzong's courtyards—meaning whoever held Trongsa controlled the entire kingdom.\n\n" +
                    "Walking its labyrinth of sunlit stone alleys, prayer-wheel passages, and soaring timber verandas transports visitors straight back to feudal Himalayan history.",
                "मांगदे छू नदी की गहरी घाटी के ऊपर सँकरी पहाड़ी कगार पर बना ट्रोंगसा जोंग भूटान का सबसे बड़ा और स्थापत्य की दृष्टि से सर्वाधिक नाटकीय किला है। घाटी के पार से देखने पर इसके बहु-स्तरीय श्वेत प्रांगण, लाल छतें और 25 मंदिर पहाड़ी पर विश्राम करते विशाल श्वेत ड्रैगन जैसे दिखाई देते हैं।\n\n" +
                    "ऐतिहासिक रूप से पूरे भूटान का एकमात्र पूर्व-पश्चिम व्यापार मार्ग इसी किले के प्रांगण से होकर गुजरता था।\n\n" +
                    "इसकी पाषाण गलियों, प्रार्थना चक्र मार्गों और काष्ठ झरोखों में घूमना यात्रियों को भूटान के गौरवशाली शाही अतीत में ले जाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Beginning as a humble temple founded in 1543 by Lama Ngagi Wangchuck—great-grandfather of Bhutan's unifier—the massive fortress was built in 1644 by Chogyel Minjur Tenpa. Trongsa holds supreme royal significance: Bhutan's ruling Wangchuck Dynasty originated here, and by sacred tradition every Crown Prince serves first as the Trongsa Penlop (Governor) before ascending the Golden Throne.",
                "1543 में लामा न्गागी वांगचुक द्वारा स्थापित मंदिर के स्थान पर 1644 में चोग्येल मिंजुर तेनपा ने इस विशाल दुर्ग का निर्माण कराया। भूटान के वर्तमान वांगचुक राजवंश की उत्पत्ति यहीं से हुई और पावन परंपरा के अनुसार प्रत्येक युवराज सिंहासनारूढ़ होने से पहले 'ट्रोंगसा पेनलोप' (राज्यपाल) का पद संभालते हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Trongsa Dzong anchors central Bhutan's scenic East–West Highway between Phobjikha and Bumthang. High above the fortress sits the restored circular watchtower, Ta Dzong Museum, showcasing priceless royal crowns, robes, and ceremonial armor of the Wangchuck monarchs.",
                "आज ट्रोंगसा जोंग फोबजिखा और बुमथांग के बीच मध्य भूटान की यात्रा का मुख्य केंद्र है। इसके ठीक ऊपर स्थित ऐतिहासिक प्रहरी दुर्ग 'ता जोंग संग्रहालय' में भूटानी राजवंश के ऐतिहासिक मुकुट और शाही वस्तुएँ प्रदर्शित हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pause at the roadside viewpoint 20 minutes before town across the Mangde Chhu canyon for the grandest dragon-like panorama of the fortress.\n• Wander through its quiet terraced monastic courtyards and admire exquisite carved wooden assembly halls.\n• Visit the hilltop Trongsa Ta Dzong Royal Heritage Museum right above the fortress.\n• Enjoy tranquil central Bhutanese mountain air as a scenic stopover en route to Bumthang Valley.",
                "• शहर पहुँचने से पहले घाटी के पार व्यूपॉइंट से पूरे ट्रोंगसा जोंग की भव्य ड्रैगन-समान छवि निहारें।\n• किले के भीतर शांत सीढ़ीदार प्रांगणों और नक्काशीदार सभागारों का भ्रमण करें।\n• ठीक ऊपर पहाड़ी पर स्थित ट्रोंगसा ता जोंग शाही विरासत संग्रहालय अवश्य देखें।\n• बुमथांग घाटी की यात्रा के दौरान यहाँ शांत मध्य-भूटानी वातावरण का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward across central Bhutan.", "हसीमारा व फुएंत्शोलिंग सीमा से मध्य भूटान मार्ग द्वारा पहुँचें।"),
                flight = LocalizedText("Bumthang Domestic Airport (BUT) is 68 km east (~2.5 hrs drive over Yotong La Pass); Paro is ~7 hrs west.", "बुमथांग घरेलू हवाई अड्डा (BUT) 68 किमी पूर्व में स्थित है।"),
                bus = LocalizedText("Situated directly on Bhutan's scenic East–West Highway, 3 hours east of Gangtey / Phobjikha Valley.", "भूटान के पूर्व-पश्चिम राजमार्ग पर फोबजिखा घाटी से 3 घंटे पूर्व में स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Trongsa Ta Dzong Royal Museum (2 km uphill)", "ट्रोंगसा ता जोंग संग्रहालय (2 किमी)"),
                LocalizedText("Chendebji Himalayan Chorten (42 km)", "चेंदेबजी स्तूप (42 किमी)"),
                LocalizedText("Kuenga Rabten Winter Palace (23 km)", "कुएंगा रब्तेन महल (23 किमी)")
            ),
            latitude = 27.5008,
            longitude = 90.5067,
            rating = 4.9,
            wikiTitle = "Trongsa_Dzong",
            commonsQuery = "Trongsa Dzong fortress Bhutan gorge"
        ),
        TouristPlace(
            id = "bt_dochula_pass",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Dochula Pass (108 Chortens)", "दोचुला दर्रा (108 स्तूप)"),
            region = LocalizedText("Thimphu–Punakha Ridge, Bhutan", "थिम्पू-पुनाखा पर्वत, भूटान"),
            tagline = LocalizedText(
                "3,100-meter mountain sanctuary crowned by 108 snow-white memorial chortens",
                "3,100 मीटर की ऊँचाई पर 108 श्वेत स्तूपों और हिमालयी शिखरों का दिव्य संगम"
            ),
            overview = LocalizedText(
                "Rising dramatically to 3,100 meters along the scenic alpine highway linking Thimphu and Punakha, Dochula Pass is one of the Himalayas' most poetic high-mountain landmarks. Clustered harmoniously across a stepped circular knoll stand 108 gleaming white Druk Wangyal Chortens (stupas) encircled by colorful prayer flags fluttering through silver mist.\n\n" +
                    "On crisp clear mornings from October through March, an awe-inspiring 360-degree panorama unfolds across Bhutan's highest snow peaks—including Gangkhar Puensum (7,570 m), the world's highest unclimbed mountain, along with Masagang, Table Mountain, and Kang Bum.\n\n" +
                    "Right across the hilltop rises the ornate Druk Wangyal Lhakhang temple surrounded by rhododendron-draped cloud forests.",
                "थिम्पू और पुनाखा को जोड़ने वाले मनोरम पर्वतीय मार्ग पर 3,100 मीटर की ऊँचाई पर स्थित दोचुला दर्रा हिमालय के सबसे काव्यात्मक स्थलों में से एक है। एक सुंदर गोलाकार पहाड़ी पर सुसज्जित 108 श्वेत द्रुक वांग्याल स्तूप और लहराते प्रार्थना ध्वज अद्भुत शांति प्रदान करते हैं।\n\n" +
                    "स्वच्छ प्रातःकाल में यहाँ से विश्व की सबसे ऊँची अजेय चोटी गंगखर पुएनसुम (7,570 मीटर) सहित भूटान की विशाल हिमालयी पर्वतमाला का 360-डिग्री मनोरम दृश्य दिखाई देता है।\n\n" +
                    "समीप ही सुंदर द्रुक वांग्याल लखांग मंदिर और बुरांस के फूलों से ढके घने बादल-वन स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Commissioned in 2004 by Her Majesty the Queen Mother Ashi Dorji Wangmo Wangchuck, the 108 Druk Wangyal Chortens were built in solemn tribute to the bravery of Bhutanese soldiers who safeguarded the kingdom's peace in 2003, as well as to invoke harmony for all sentient beings. The nearby Druk Wangyal Lhakhang followed in 2008 to celebrate 100 years of Bhutan's monarchy.",
                "2004 में भूटान की राजमाता आशी दोर्जी वांगमो वांगचुक द्वारा निर्मित ये 108 स्तूप शांति की रक्षा करने वाले वीर भूटानी सैनिकों के सम्मान और विश्व सद्भाव हेतु समर्पित हैं। पास स्थित द्रुक वांग्याल लखांग का निर्माण 2008 में राजशाही के 100 वर्ष पूर्ण होने पर हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Dochula Pass is an essential celebratory pause for every traveler crossing from Thimphu into lush Punakha Valley. Every December 13, the ridge hosts the vibrant Druk Wangyal Tshechu festival where monks and royal dancers perform against snow-dusted peaks, while spring blankets the surrounding hillsides in scarlet rhododendrons.",
                "आज दोचुला दर्रा थिम्पू से पुनाखा जाने वाले हर यात्री का अनिवार्य और यादगार पड़ाव है। प्रतिवर्ष 13 दिसंबर को यहाँ बर्फीली चोटियों की पृष्ठभूमि में भव्य द्रुक वांग्याल त्शेचु उत्सव मनाया जाता है, तथा वसंत में पहाड़ियाँ बुरांस के फूलों से लाल हो उठती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Cross the pass early in the morning before midday clouds rise from the valley for clear views of Gangkhar Puensum.\n• Walk clockwise around the terraced 108 chortens and climb up to the richly painted Druk Wangyal Lhakhang temple.\n• Sip hot butter tea or ginger honey tea on the glass-walled Dochula Café terrace overlooking the snow skyline.\n• Stop at nearby Royal Botanical Park Lamperi just 15 minutes downhill for peaceful rhododendron lakes.",
                "• गंगखर पुएनसुम सहित बर्फीली चोटियों के स्पष्ट दर्शन के लिए सुबह जल्दी दर्रे पर पहुँचें।\n• 108 स्तूपों की दक्षिणावर्त परिक्रमा करें और सुंदर भित्तिचित्रों वाले द्रुक वांग्याल लखांग मंदिर के दर्शन करें।\n• दोचुला कैफे की छत से हिमालय को निहारते हुए गरमा-गरम चाय का आनंद लें।\n• मात्र 15 मिनट नीचे स्थित रॉयल बॉटैनिकल पार्क लम्पेरी की शांत झील व वन मार्ग अवश्य देखें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Clear skies; Rhododendrons in Apr–May)", "अक्टूबर से अप्रैल (स्वच्छ आकाश व अप्रैल-मई में बुरांस)"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Thimphu.", "हसीमारा और फुएंत्शोलिंग सीमा से थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 75 km west (~2 hrs scenic drive).", "पारो हवाई अड्डा (PBH) 75 किमी (लगभग 2 घंटे) दूर है।"),
                bus = LocalizedText("Just 45 minutes east of Thimphu along the smooth paved Thimphu–Punakha highway.", "थिम्पू से पुनाखा राजमार्ग पर मात्र 45 मिनट की सुंदर ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Royal Botanical Park Lamperi (8 km)", "रॉयल बॉटैनिकल पार्क लम्पेरी (8 किमी)"),
                LocalizedText("Punakha Valley & Chimi Lhakhang (35 km)", "पुनाखा घाटी व चिमी लखांग (35 किमी)"),
                LocalizedText("Lungchutse Ridge Forest Hike (2 hr trek)", "लुंगचुत्से पर्वत ट्रेक (2 घंटे)")
            ),
            latitude = 27.4917,
            longitude = 89.7495,
            rating = 4.9,
            wikiTitle = "Dochula_Pass",
            commonsQuery = "Dochula Pass 108 Chortens Bhutan Himalayas"
        ),
        TouristPlace(
            id = "bt_phobjikha_valley",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Phobjikha & Gangtey Valley", "फोबजिखा एवं गांगते घाटी"),
            region = LocalizedText("Wangdue Phodrang, Bhutan", "वांगदुए फोडरंग, भूटान"),
            tagline = LocalizedText(
                "Wide U-shaped glacial alpine bowl & winter sanctuary of endangered Black-Necked Cranes",
                "हिमनद निर्मित शांत अल्पाइन घाटी और दुर्लभ काली गर्दन वाले सारसों का शीतकालीन स्वर्ग"
            ),
            overview = LocalizedText(
                "Sprawling gently at 3,000 meters on the western slopes of the Black Mountains, Phobjikha is Bhutan's most serene glacial valley—a vast U-shaped emerald meadow completely free of overhead power lines so endangered birds can glide safely across the sky.\n\n" +
                    "Standing guardian on a forested knoll overlooking the wetland floor is the stately 17th-century Gangtey Goenpa monastery, ringed by cozy timber farmhouses and potato fields.\n\n" +
                    "Every late October through February, hundreds of graceful Black-Necked Cranes fly across the high Himalayas from Tibet to winter in Phobjikha's marshlands, famously circling Gangtey Monastery three times upon arrival and again upon departure.",
                "ब्लैक माउंटेन की पश्चिमी ढलानों पर 3,000 मीटर की ऊँचाई पर बसी फोबजिखा भूटान की सबसे शांत और विस्तृत हिमनद घाटी है। दुर्लभ पक्षियों की सुरक्षा हेतु इस पूरी घाटी में बिजली के तार भूमिगत रखे गए हैं।\n\n" +
                    "घाटी के ऊपर हरी पहाड़ी पर 17वीं सदी का भव्य गांगते गोएन्पा मठ सुशोभित है, जिसके चारों ओर पारंपरिक काष्ठ घर और हरे मैदान फैले हैं।\n\n" +
                    "अक्टूबर के अंत से फरवरी तक तिब्बत से सैकड़ों दुर्लभ काली गर्दन वाले सारस (ब्लैक-नेक्ड क्रेन) यहाँ शीतकालीन प्रवास हेतु आते हैं और मान्यता है कि वे आगमन व प्रस्थान पर गांगते मठ की तीन परिक्रमा करते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "In 1613, Gyalse Pema Thinley—grandson of Bhutan's revered treasure-revealer Pema Lingpa—founded Gangtey Monastery atop the valley spur as the primary seat of the Nyingmapa school in western Bhutan. Out of deep Buddhist reverence for wildlife, local communities have protected the valley's wetlands for centuries, making Phobjikha Bhutan's first Ramsar-recognized conservation landscape.",
                "1613 में संत पेमा लिंगपा के पौत्र ग्यालसे पेमा थिनले ने यहाँ गांगते मठ की स्थापना की। वन्यजीवों के प्रति गहरी बौद्ध करुणा के कारण स्थानीय लोगों ने सदियों से इस घाटी की आर्द्रभूमि को सुरक्षित रखा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Phobjikha is an acclaimed global model of community eco-tourism. Visitors stay in warm farmhouse lodges heated by wood-burning bukhari stoves, soak in traditional Bhutanese hot-stone baths infused with wild artemisia leaves, and celebrate the joyous annual Black-Necked Crane Festival every November 11.",
                "आज फोबजिखा सामुदायिक इको-टूरिज्म का वैश्विक आदर्श है। यात्री यहाँ पारंपरिक फार्महाउस में ठहरते हैं, भूटानी हॉट-स्टोन बाथ का आनंद लेते हैं और 11 नवंबर को वार्षिक 'ब्लैक-नेक्ड क्रेन फेस्टिवल' का उत्साह देखते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk the easy, wildly scenic 2-hour Gangtey Nature Trail winding through fragrant pine forests, prayer-flag groves, and wetland meadows.\n• Visit the Black-Necked Crane Information Center to observe wild cranes safely through high-powered spotting scopes without disturbing them.\n• Tour the peaceful courtyards and richly painted assembly hall of Gangtey Goenpa Monastery.\n• Unwind after your valley walk with a rejuvenating traditional hot-stone bath under starlit skies.",
                "• देवदार वनों और शांत घास के मैदानों से गुजरने वाले 2 घंटे के सुगम 'गांगते नेचर ट्रेल' पर पैदल सैर अवश्य करें।\n• ब्लैक-नेक्ड क्रेन सूचना केंद्र से दूरबीन द्वारा बिना बाधा पहुँचाए दुर्लभ सारसों को निहारें।\n• भव्य गांगते गोएन्पा मठ के शांत प्रांगण और चित्रित सभागार के दर्शन करें।\n• शाम को पारंपरिक भूटानी हॉट-स्टोन बाथ से दिन की थकान दूर करें।"
            ),
            bestTimeToVisit = LocalizedText("October to February (Black-Necked Cranes) & Mar–May (Green Meadows)", "अक्टूबर से फरवरी (दुर्लभ सारस) और मार्च से मई (हरी घाटी)"),
            howToReach = HowToReach(
                train = LocalizedText("Enter via Hasimara / Phuentsholing border onward through Thimphu and Punakha.", "हसीमारा और फुएंत्शोलिंग सीमा से थिम्पू व पुनाखा होते हुए पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 175 km west (~5 hrs drive via Dochula Pass and Wangdue).", "पारो हवाई अड्डा (PBH) दोचुला दर्रे के रास्ते लगभग 5 घंटे की मनोरम ड्राइव पर है।"),
                bus = LocalizedText("A scenic 2.5-hour mountain drive east of Punakha ascending over Lawala Pass into Phobjikha.", "पुनाखा से लावाला दर्रे को पार करते हुए 2.5 घंटे की सुंदर पहाड़ी ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gangtey Goenpa 17th-Century Monastery (1 km)", "गांगते गोएन्पा मठ (1 किमी)"),
                LocalizedText("Black-Necked Crane Information Center (4 km)", "ब्लैक-नेक्ड क्रेन सूचना केंद्र (4 किमी)"),
                LocalizedText("Pele La Mountain Pass (28 km)", "पेले ला पर्वतीय दर्रा (28 किमी)")
            ),
            latitude = 27.4667,
            longitude = 90.1833,
            rating = 4.9,
            wikiTitle = "Phobjikha_Valley",
            commonsQuery = "Phobjikha Gangtey Valley Bhutan monastery cranes"
        )
    )
}
