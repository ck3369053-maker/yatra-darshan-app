package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaEastPlaces {
    val places: List<TouristPlace> = listOf(
        // ================= BIHAR (in_br) =================
        TouristPlace(
            id = "in_mahabodhi_bodhgaya",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_br",
            name = LocalizedText("Mahabodhi Temple, Bodh Gaya", "महाबोधि मंदिर, बोधगया"),
            region = LocalizedText("Gaya, Bihar", "गया, बिहार"),
            tagline = LocalizedText(
                "UNESCO spiritual heart of Buddhism beside the sacred Bodhi Tree of Enlightenment",
                "पावन बोधि वृक्ष के सान्निध्य में स्थित यूनेस्को विश्व धरोहर और बौद्ध धर्म का सर्वोच्च तीर्थ"
            ),
            overview = LocalizedText(
                "Rising gracefully with a 55-meter terraced pyramidal shikhara over tranquil lotus ponds and fluttering prayer flags, the Mahabodhi Temple Complex in Bodh Gaya marks the supreme spot where Prince Siddhartha Gautama attained Enlightenment over 2,500 years ago. Beneath the sprawling canopy of the sacred Bodhi Tree beside the Vajrasana diamond throne, monks and travelers from Thailand, Japan, Sri Lanka, Tibet, and India sit together in deep silence.\n\n" +
                    "Carved sandstone railings, tranquil meditation gardens, and ornate international monasteries surround this luminous sanctuary of compassion.",
                "शांत कमल सरोवर और रंगीन प्रार्थना ध्वजों के बीच 55 मीटर ऊँचे शिखर के साथ खड़ा बोधगया का 'महाबोधि मंदिर' वह परम पावन स्थल है जहाँ 2,500 वर्ष से भी पहले राजकुमार सिद्धार्थ को बुद्धत्व की प्राप्ति हुई थी। वज्रासन और पावन बोधि वृक्ष की छाया में विश्व भर के भिक्षु व यात्री मौन ध्यान में लीन रहते हैं।\n\n" +
                    "चारों ओर सजी बलुआ पत्थर की वेदिकाएँ और विभिन्न देशों के सुंदर मठ इस स्थल को विश्व शांति का जीवंत केंद्र बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Emperor Ashoka constructed the original shrine and Vajrasana throne in the 3rd century BCE, later expanded into the iconic Gupta-era brick temple around the 5th–6th centuries CE and faithfully restored in the 19th century before receiving UNESCO World Heritage recognition in 2002.",
                "तीसरी शताब्दी ईसा पूर्व में सम्राट अशोक ने यहाँ वज्रासन व प्रारंभिक मंदिर बनवाया, जिसे 5वीं-6वीं सदी में गुप्तकाल के दौरान भव्य रूप मिला और 2002 में इसे यूनेस्को विश्व धरोहर घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Bodh Gaya hums softly with morning Pali chants, butter-lamp offerings, and pilgrims circumambulating the inner sanctuary alongside the towering 80-foot Great Buddha Statue nearby.",
                "आज बोधगया में प्रातःकालीन पाली मंत्रोच्चार, दीप प्रज्ज्वलन और पास की 80 फीट ऊँची भव्य बुद्ध प्रतिमा के दर्शन से आध्यात्मिक ऊर्जा का संचार होता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Sit quietly beneath the sacred Bodhi Tree at dawn for unforgettable calm.\n• Walk the sculpted Ashokan stone railings and lotus pond promenade.\n• Visit the nearby 80-Foot Great Buddha Statue and diverse international monasteries.",
                "• भोर के शांत वातावरण में पावन बोधि वृक्ष के नीचे कुछ समय मौन ध्यान अवश्य करें।\n• प्राचीन अशोक कालीन वेदिका और कमल सरोवर की परिक्रमा करें।\n• पास स्थित 80 फीट ऊँची महाबुद्ध प्रतिमा और अंतरराष्ट्रीय मठों का दर्शन करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Gaya Junction (GAYA) is 16 km away on the Howrah–New Delhi Grand Chord line.", "गया जंक्शन (GAYA) मात्र 16 किमी दूर है।"),
                flight = LocalizedText("Gaya International Airport (GAY) is 10 km away; Patna Airport (115 km).", "गया अंतरराष्ट्रीय हवाई अड्डा (GAY) 10 किमी दूर है।"),
                bus = LocalizedText("Frequent BSRTC buses and taxis connect Patna, Rajgir, and Gaya directly to Bodh Gaya.", "पटना, राजगीर और गया से नियमित बसें व टैक्सी उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Great Buddha Statue (1.2 km)", "विशाल बुद्ध प्रतिमा (1.2 किमी)"),
                LocalizedText("Vishnupad Temple, Gaya (13 km)", "विष्णुपद मंदिर, गया (13 किमी)")
            ),
            latitude = 24.6961,
            longitude = 84.9914,
            rating = 4.9,
            wikiTitle = "Mahabodhi_Temple",
            commonsQuery = "Mahabodhi Temple Bodh Gaya Bihar"
        ),
        TouristPlace(
            id = "in_nalanda_mahavihara",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_br",
            name = LocalizedText("Nalanda Mahavihara Ruins", "नालंदा महाविहार के अवशेष"),
            region = LocalizedText("Nalanda, Bihar", "नालंदा, बिहार"),
            tagline = LocalizedText(
                "UNESCO 5th-century ancient residential university that illumined Asia's golden age of learning",
                "प्राचीन विश्व का प्रथम भव्य आवासीय विश्वविद्यालय और यूनेस्को विश्व धरोहर स्थल"
            ),
            overview = LocalizedText(
                "Stretching across serene manicured lawns in central Bihar, the excavated red-brick ruins of Nalanda Mahavihara preserve the world's most celebrated ancient residential university and a UNESCO World Heritage Site. Strolling along wide monastic avenues flanked by eleven residential viharas, lecture halls, stucco-adorned stupas, and the soaring Temple No. 3 evokes the vibrant scholarly spirit that once drew 10,000 students from across Asia.",
                "मध्य बिहार के शांत उद्यानों में फैले लाल ईंटों के विशाल अवशेष 'नालंदा महाविहार' विश्व के सबसे गौरवशाली प्राचीन आवासीय विश्वविद्यालय की स्मृति संजोए हैं। ग्यारह मठों, व्याख्यान कक्षों, स्तूपों और भव्य स्तूप संख्या 3 की परिक्रमा करते हुए उस स्वर्णिम ज्ञान केंद्र की अनुभूति होती है जहाँ कभी 10,000 विद्यार्थी अध्ययन करते थे।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in the 5th century CE by Gupta emperor Kumaragupta I and patronized by Harshavardhana and the Pala monarchs, Nalanda flourished for nearly 800 years as a global center of philosophy, astronomy, medicine, and logic—documented vividly by Chinese scholar Xuanzang.",
                "5वीं शताब्दी ईस्वी में गुप्त सम्राट कुमारगुप्त प्रथम द्वारा स्थापित और सम्राट हर्षवर्धन व पाल शासकों द्वारा पोषित नालंदा लगभग 800 वर्षों तक दर्शन, खगोल विज्ञान और चिकित्सा का विश्व केंद्र रहा, जिसका वर्णन चीनी यात्री ह्वेनसांग ने किया है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Recognized by UNESCO in 2016 alongside the neighboring Archaeological Museum and modern Nalanda University campus, the site inspires scholars and travelers from every continent.",
                "2016 में यूनेस्को विश्व धरोहर घोषित नालंदा अपने पुरातत्व संग्रहालय और नवीन नालंदा विश्वविद्यालय के साथ विश्व भर के जिज्ञासु यात्रियों को प्रेरित करता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb near the great Stupa of Sariputta (Temple No. 3) to appreciate the symmetrical monastic grid.\n• Visit the Nalanda Archaeological Museum across the road for Gupta and Pala bronze masterpieces.\n• Combine easily with nearby Rajgir hot springs, Vishwa Shanti Stupa, and Pawapuri.",
                "• विशाल स्तूप संख्या 3 (सारिपुत्त स्तूप) के पास से पूरे मठ-परिसर की सममित योजना निहारें।\n• सड़क के पार स्थित नालंदा पुरातत्व संग्रहालय में गुप्त व पाल कालीन मूर्तियाँ अवश्य देखें।\n• पास के राजगीर, विश्व शांति स्तूप और पावापुरी की यात्रा भी साथ जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Rajgir Station (12 km) or Bakhtiyarpur Junction (55 km) / Patna Junction (90 km).", "राजगीर स्टेशन (12 किमी) या पटना जंक्शन (90 किमी)।"),
                flight = LocalizedText("Jay Prakash Narayan Airport, Patna (90 km) or Gaya Airport (75 km).", "पटना हवाई अड्डा (90 किमी) या गया हवाई अड्डा (75 किमी)।"),
                bus = LocalizedText("Regular BSRTC buses connect Patna, Bihar Sharif, and Rajgir to Nalanda.", "पटना, बिहार शरीफ और राजगीर से नियमित बस सुविधा उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rajgir Vishwa Shanti Stupa (14 km)", "राजगीर विश्व शांति स्तूप (14 किमी)"),
                LocalizedText("Pawapuri Jal Mandir (24 km)", "पावापुरी जल मंदिर (24 किमी)")
            ),
            latitude = 25.1357,
            longitude = 85.4436,
            rating = 4.9,
            wikiTitle = "Nalanda",
            commonsQuery = "Nalanda Mahavihara ruins Bihar Stupa"
        ),
        TouristPlace(
            id = "in_valmiki_tiger_reserve",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_br",
            name = LocalizedText("Valmiki Tiger Reserve", "वाल्मीकि टाइगर रिज़र्व"),
            region = LocalizedText("West Champaran, Bihar", "पश्चिम चंपारण, बिहार"),
            tagline = LocalizedText(
                "Lush Himalayan Terai riverine sanctuary along the Gandak border adjacent to Nepal's Chitwan",
                "गंडक नदी और नेपाल की चितवन सीमा से सटा हरा-भरा हिमालयी तराई वन्यजीव अभयारण्य"
            ),
            overview = LocalizedText(
                "Tucked along the mist-kissed Himalayan foothills of West Champaran beside the sweeping Narayani (Gandak) River, Valmiki Tiger Reserve is Bihar's sole national park and forms a seamless trans-boundary wildlife corridor with Nepal's famous Chitwan National Park. Dense sal forests, tall Terai elephant grasses, and serene river banks shelter Bengal tigers, Indian rhinos, Asian elephants, leopards, and gharials.",
                "पश्चिम चंपारण में हिमालय की तलहटी और गंडक नदी के किनारे फैला 'वाल्मीकि टाइगर रिज़र्व' बिहार का एकमात्र राष्ट्रीय उद्यान है, जो नेपाल के चितवन राष्ट्रीय उद्यान के साथ एक साझा वन्यजीव गलियारा बनाता है। घने साल वन और तराई घास के मैदान यहाँ बाघ, गैंडा, हाथी, तेंदुआ और घड़ियाल को सुरक्षित आवास देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Named after sage Valmiki whose ancient ashram heritage endures in nearby Valmikinagar, the lush Champaran forests were elevated to National Park status in 1990 and designated India's 18th Tiger Reserve.",
                "महर्षि वाल्मीकि की पावन तपोभूमि वाल्मीकिनगर के नाम पर प्रसिद्ध इन वनों को 1990 में राष्ट्रीय उद्यान और भारत का 18वां टाइगर रिज़र्व घोषित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today eco-tourism camps at Valmikinagar and Manguraha offer peaceful jungle safaris, river dam views, and cultural Tharu village homestays.",
                "आज वाल्मीकिनगर और मंगुराहा इको-टूरिज्म केंद्र शांत जंगल सफारी, गंडक बैराज दृश्य और थारू जनजातीय संस्कृति से परिचित कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take morning jungle safaris in Valmikinagar or Gobardhana ranges for wildlife sightings.\n• Visit the scenic Valmiki Ashram shrine and Gandak Barrage overlooking Nepal's mountains.\n• Carry binoculars for rich Himalayan foothill birdlife.",
                "• वन्यजीव दर्शन के लिए वाल्मीकिनगर या गोवर्धना रेंज में सुबह की सफारी करें।\n• गंडक बैराज और प्राचीन वाल्मीकि आश्रम तीर्थ के भी दर्शन अवश्य करें।\n• तराई क्षेत्र के रंगीन पक्षियों को देखने हेतु दूरबीन साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Bagaha (35 km) or Valmiki Nagar Road (10 km) on the Narkatiaganj–Gorakhpur line.", "बगहा (35 किमी) या वाल्मीकिनगर रोड रेलवे स्टेशन (10 किमी)।"),
                flight = LocalizedText("Gorakhpur Airport (120 km) or Patna Airport (290 km).", "गोरखपुर हवाई अड्डा (120 किमी) या पटना हवाई अड्डा (290 किमी)।"),
                bus = LocalizedText("Connected via Bettiah and Bagaha highways from Patna and Gorakhpur.", "पटना और गोरखपुर से बेतिया व बगहा होकर सड़क मार्ग से सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Triveni Sangam & Gandak Barrage (3 km)", "त्रिवेणी संगम व गंडक बैराज (3 किमी)"),
                LocalizedText("Nandangarh & Lauriya Ashoka Pillar (55 km)", "नंदनगढ़ और लौरिया अशोक स्तंभ (55 किमी)")
            ),
            latitude = 27.3136,
            longitude = 84.1112,
            rating = 4.6,
            wikiTitle = "Valmiki_National_Park",
            commonsQuery = "Valmiki National Park Bihar Gandak forest"
        ),

        // ================= JHARKHAND (in_jh) =================
        TouristPlace(
            id = "in_hundru_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            stateId = "in_jh",
            name = LocalizedText("Hundru Falls", "हुंडरू जलप्रपात"),
            region = LocalizedText("Ranchi, Jharkhand", "राँची, झारखंड"),
            tagline = LocalizedText(
                "Dramatic 98 m cascade where the Subarnarekha River plunges off the Chota Nagpur plateau",
                "छोटानागपुर पठार की चट्टानों से 98 मीटर नीचे गिरती सुवर्णरेखा नदी का भव्य जलप्रपात"
            ),
            overview = LocalizedText(
                "Tumbling 98 meters (322 feet) in white ribbons of spray over dramatic sculpted granite ledges along the Subarnarekha River, Hundru Falls is Jharkhand's most celebrated waterfall. Descending over 700 neatly carved stone steps reveals sweeping canyon panoramas, cool mist pools, and shimmering rock formations carved across millennia.",
                "राँची के पास सुवर्णरेखा नदी द्वारा निर्मित 'हुंडरू जलप्रपात' 98 मीटर (322 फीट) की ऊँचाई से तराशी हुई ग्रेनाइट चट्टानों पर गिरता झारखंड का सबसे प्रसिद्ध झरना है। 700 से अधिक सीढ़ियों से नीचे उतरने पर शीतल फुहारें, विशाल चट्टानी घाटी और सुंदर प्राकृतिक कुंड यात्रियों का मन मोह लेते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Formed as a classic knickpoint waterfall along the Chota Nagpur plateau escarpment by the Subarnarekha ('Streak of Gold') River, whose sands historically yielded alluvial gold grains.",
                "छोटानागपुर पठार की भूवैज्ञानिक ढलान पर 'स्वर्ण की धारा' कहलाने वाली सुवर्णरेखा नदी द्वारा सहस्राब्दियों में इस भव्य प्रपात का निर्माण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Part of Ranchi's renowned waterfall circuit alongside Jonha and Dassam Falls, Hundru offers well-guarded lookout platforms and picnic meadows amidst lush sal forests.",
                "जोन्हा और दशम जलप्रपातों के साथ राँची के प्रसिद्ध झरना परिपथ का प्रमुख अंग हुंडरू आज सुरक्षित व्यूपॉइंट और हरे साल वनों से घिरा है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Enjoy panoramic cliffside vistas from upper viewing balconies before descending the steps.\n• Stay strictly behind safety railings along slippery river boulders, especially during monsoon surges.\n• Pair with nearby Jonha Falls and Getalsud Dam.",
                "• सीढ़ियाँ उतरने से पहले ऊपरी बालकनी से पूरे जलप्रपात का विहंगम दृश्य देखें।\n• विशेषकर मानसून में फिसलन भरी चट्टानों से सुरक्षित दूरी बनाए रखें।\n• पास के जोन्हा जलप्रपात और गेतलसूद बाँध की सैर भी साथ करें।"
            ),
            bestTimeToVisit = LocalizedText("July to January (post-monsoon flow & pleasant winter picnics)", "जुलाई से जनवरी (मानसून के बाद भरपूर प्रवाह व सुहावना शीतकाल)"),
            howToReach = HowToReach(
                train = LocalizedText("Ranchi Junction (RNC) is 45 km away.", "राँची जंक्शन (RNC) 45 किमी दूर है।"),
                flight = LocalizedText("Birsa Munda Airport, Ranchi (IXR) is 48 km away.", "बिरसा मुंडा हवाई अड्डा, राँची (IXR) 48 किमी दूर है।"),
                bus = LocalizedText("Reached comfortably from Ranchi via Ormanjhi–Sikidiri highway by taxis or state buses.", "राँची से ओरमांझी-सिकिदिरी मार्ग द्वारा टैक्सी व बसों से सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jonha (Gautamdhara) Falls (28 km)", "जोन्हा जलप्रपात (28 किमी)"),
                LocalizedText("Patratu Valley Hairpin Drive (65 km)", "पतरातू घाटी (65 किमी)")
            ),
            latitude = 23.4501,
            longitude = 85.6673,
            rating = 4.7,
            wikiTitle = "Hundru_Falls",
            commonsQuery = "Hundru Falls Ranchi Jharkhand"
        ),
        TouristPlace(
            id = "in_baidyanath_deoghar",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_jh",
            name = LocalizedText("Baidyanath Jyotirlinga, Deoghar", "बाबा बैद्यनाथ ज्योतिर्लिंग, देवघर"),
            region = LocalizedText("Deoghar, Jharkhand", "देवघर, झारखंड"),
            tagline = LocalizedText(
                "Revered Panchashoola-crowned Jyotirlinga and Shakti Peetha drawing millions of Kanwariyas",
                "पंचशूल शिखर से सुशोभित पावन द्वादश ज्योतिर्लिंग एवं शक्तिपीठ तीर्थ"
            ),
            overview = LocalizedText(
                "Resting peacefully in the sacred Santhal Pargana town of Deoghar ('Abode of the Gods'), Baba Baidyanath Dham holds a rare dual spiritual distinction: it is both one of Hinduism's twelve sacred Jyotirlingas and one of the revered Shakti Peethas. Crowning the main stone shikhara is a unique five-pronged Panchashoola rather than the usual trident, linked by red sacred threads to the adjoining Parvati shrine.\n\n" +
                    "Twenty-two temples cluster serenely inside the central courtyard filled with Vedic bells and heartfelt devotion.",
                "देवों के घर 'देवघर' में स्थित बाबा बैद्यनाथ धाम हिंदू धर्म के उन अत्यंत दुर्लभ तीर्थों में से एक है जो द्वादश ज्योतिर्लिंग और शक्तिपीठ दोनों का पावन संगम है। मुख्य मंदिर के शिखर पर सामान्य त्रिशूल के स्थान पर अद्वितीय 'पंचशूल' सुशोभित है, जो लाल पवित्र धागे (गठबंधन) से माता पार्वती मंदिर से जुड़ा रहता है।\n\n" +
                    "एक ही प्रांगण में 22 पावन मंदिरों का समूह और गूँजते शंख-घंटियाँ पूरे परिसर को भक्तिमय बनाती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Associated in ancient Puranas with Ravana's intense penance to bring Lord Shiva's Atmalinga to Lanka—halted here by divine grace—the present stone temple complex was patronized in 1596 by King Puran Mal of Gidhaur.",
                "पौराणिक कथा में रावण की तपस्या और शिव के आत्मलिंग के यहाँ प्रतिष्ठित होने से जुड़े इस पावन मंदिर परिसर का वर्तमान स्वरूप 1596 में गिद्धौर के राजा पूरन मल द्वारा निर्मित कराया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Every monsoon month of Shravan, millions of saffron-clad Kanwariyas walk over 100 kilometers from Sultanganj carrying holy Ganga water to offer at Baba Baidyanath's sanctum.",
                "प्रत्येक सावन माह में लाखों काँवरिये सुल्तानगंज से पावन गंगाजल लेकर 100 किमी से अधिक पैदल यात्रा कर बाबा बैद्यनाथ का जलाभिषेक करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit during early dawn hours outside peak Shravan Mondays for serene sanctum darshan.\n• Walk to nearby Shivganga sacred tank and Trikut Pahar ropeway hills.\n• Try Deoghar's famous aromatic sweet peda prasad.",
                "• शांत दर्शन हेतु सावन सोमवार की भारी भीड़ से हटकर प्रातःकाल में दर्शन करें।\n• पास स्थित शिवगंगा सरोवर और त्रिकूट पर्वत रोपवे की सैर भी अवश्य करें।\n• देवघर के प्रसिद्ध स्वादिष्ट पेड़ा प्रसाद का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and festive Shravani Mela in July–August)", "अक्टूबर से मार्च (तथा जुलाई-अगस्त में श्रावणी मेला)"),
            howToReach = HowToReach(
                train = LocalizedText("Jasidih Junction (JSME) is 7 km away on the Howrah–Patna mainline; Baidyanathdham Station is 1 km.", "जसीडीह जंक्शन (JSME) मात्र 7 किमी दूर है।"),
                flight = LocalizedText("Deoghar Airport (DGH) is 8 km away.", "देवघर हवाई अड्डा (DGH) 8 किमी दूर है।"),
                bus = LocalizedText("Direct buses run from Ranchi, Patna, Dumka, and Kolkata.", "राँची, पटना, दुमका और कोलकाता से सीधी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Trikut Pahar Hills (18 km)", "त्रिकूट पर्वत (18 किमी)"),
                LocalizedText("Naulakha Mandir (2 km)", "नौलखा मंदिर (2 किमी)")
            ),
            latitude = 24.4925,
            longitude = 86.7000,
            rating = 4.9,
            wikiTitle = "Baidyanath_Temple",
            commonsQuery = "Baidyanath Temple Deoghar Jharkhand"
        ),
        TouristPlace(
            id = "in_betla_national_park",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_jh",
            name = LocalizedText("Betla National Park", "बेतला राष्ट्रीय उद्यान"),
            region = LocalizedText("Latehar, Palamu, Jharkhand", "लातेहार, पलामू, झारखंड"),
            tagline = LocalizedText(
                "Historic Chota Nagpur bamboo-and-sal sanctuary sheltering 16th-century Palamau Forts",
                "16वीं सदी के पलामू किलों को संजोए छोटानागपुर के बाँस और साल वनों का ऐतिहासिक अभयारण्य"
            ),
            overview = LocalizedText(
                "Set across rolling forested hills along the North Koel River in Palamu, Betla National Park holds a proud milestone in wildlife history—it was among the very first nine tiger reserves declared when India launched Project Tiger in 1973. Dense bamboo clusters and sal woodlands shelter wild Asian elephants, gaur (Indian bison), spotted deer, sambar, sloth bears, and rich birdlife.\n\n" +
                    "Adding deep historical intrigue inside the forest rise the vine-draped ramparts of the 16th-century Chero dynasty Palamau Forts.",
                "पलामू में उत्तरी कोयल नदी के किनारे हरियाली से आच्छादित पहाड़ियों में फैला 'बेतला राष्ट्रीय उद्यान' 1973 में भारत के प्रोजेक्ट टाइगर के अंतर्गत घोषित प्रथम नौ टाइगर रिज़र्व में शामिल था। यहाँ के बाँस और साल वनों में जंगली हाथी, गौर (इंडियन बायसन), चीतल, सांभर और भालू विचरण करते हैं।\n\n" +
                    "जंगल के ठीक भीतर 16वीं सदी के चेरो राजवंश द्वारा निर्मित प्राचीन पलामू किलों के अवशेष इस उद्यान को अनूठा ऐतिहासिक आकर्षण देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Protected originally under the 1947 Forest Act and famed globally as the place where the world's first tiger census by pugmarks was conducted in 1932, Betla became a National Park in 1986.",
                "1932 में विश्व की पहली पगमार्क बाघ गणना इसी जंगल में हुई थी; 1973 में इसे पलामू टाइगर रिज़र्व और 1986 में राष्ट्रीय उद्यान का दर्जा मिला।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today morning forest drives along watchtowers overlooking salt licks offer close views of elephant herds and chital alongside tranquil excursions to Lodh Falls (Jharkhand's tallest cascade) nearby.",
                "आज सुबह की जंगल सफारी में हाथियों के झुंड और हिरणों के साथ ही पास स्थित झारखंड के सबसे ऊँचे 'लोध जलप्रपात' की सैर पर्यटकों को रोमांचित करती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Combine a dawn safari through Betla's bamboo tracks with the historic Palamau Fort ruins.\n• Take a half-day excursion to nearby Lodh (Budha Ghagh) Falls and Mirchaiya Falls.\n• Carry neutral clothing and binoculars for early-morning watchtower observation.",
                "• बेतला की सुबह सफारी के साथ जंगल के भीतर स्थित पलामू किले के अवशेष अवश्य देखें।\n• पास स्थित झारखंड के सर्वोच्च लोध (बूढ़ा घाघ) जलप्रपात की सैर भी करें।\n• भोर में वॉचटावर से वन्यजीव देखने हेतु दूरबीन साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to April", "नवंबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Daltonganj / Medininagar (25 km) or Barwadih Junction (15 km).", "डाल्टनगंज (25 किमी) या बरवाडीह जंक्शन (15 किमी)।"),
                flight = LocalizedText("Birsa Munda Airport, Ranchi (170 km).", "राँची हवाई अड्डा (170 किमी)।"),
                bus = LocalizedText("Connected via Latehar–Daltonganj road from Ranchi.", "राँची से लातेहार-डाल्टनगंज मार्ग द्वारा बस व टैक्सी से सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Palamau Twin Forts (5 km inside forest)", "पलामू किला (5 किमी)"),
                LocalizedText("Lodh Falls (65 km)", "लोध जलप्रपात (65 किमी)")
            ),
            latitude = 23.8861,
            longitude = 84.1904,
            rating = 4.6,
            wikiTitle = "Betla_National_Park",
            commonsQuery = "Betla National Park Palamau Jharkhand"
        ),

        // ================= ODISHA (in_od) =================
        TouristPlace(
            id = "in_konark_sun_temple",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            stateId = "in_od",
            name = LocalizedText("Konark Sun Temple", "कोणार्क सूर्य मंदिर"),
            region = LocalizedText("Puri District, Odisha", "पुरी जिला, ओडिशा"),
            tagline = LocalizedText(
                "13th-century UNESCO colossal stone chariot of Surya pulled by seven galloping steeds",
                "सात अश्वों और 24 नक्काशीदार पहियों वाला 13वीं सदी का यूनेस्को विश्व धरोहर सूर्य रथ मंदिर"
            ),
            overview = LocalizedText(
                "Standing majestically near the golden Bay of Bengal shoreline in Odisha, the Konark Sun Temple is an immortal poem in khondalite stone and a UNESCO World Heritage Site. Conceived as the gigantic celestial chariot of Surya (the Sun God), its platform is adorned with twelve pairs of intricately carved stone wheels acting as precision sundials, pulled forward by seven spirited stone horses.\n\n" +
                    "Every inch of its soaring Jagamohana pavilion and Dance Hall pulses with finely chiseled Odisha artistry.",
                "ओडिशा में बंगाल की खाड़ी के सुनहरे तट के पास स्थित 'कोणार्क सूर्य मंदिर' पाषाण शिल्प की अमर गाथा और यूनेस्को विश्व धरोहर स्थल है। भगवान सूर्य के विशाल दिव्य रथ के आकार में कल्पित इस मंदिर में 24 सूक्ष्म नक्काशीदार पत्थर के पहिये (जो धूपघड़ी का कार्य भी करते हैं) और रथ को खींचते सात बलशाली अश्व अद्वितीय हैं।\n\n" +
                    "इसके जगमोहन मंडप और नटमंदिर की प्रत्येक शिला ओडिशा की सर्वोच्च कलात्मक ऊँचाई को प्रदर्शित करती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed around 1250 CE under King Narasimhadeva I of the Eastern Ganga dynasty, Konark gained fame among European mariners as the 'Black Pagoda' serving as a coastal navigation landmark for centuries.",
                "लगभग 1250 ईस्वी में पूर्वी गंग वंश के सम्राट नरसिंहदेव प्रथम द्वारा निर्मित यह मंदिर सदियों तक यूरोपीय नाविकों के बीच 'ब्लैक पैगोडा' के रूप में प्रसिद्ध रहा।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today Konark celebrates classical Indian heritage every December during the Konark Dance Festival against illuminated stone wheels, paired with serene golden sunrise walks at nearby Chandrabhaga Beach.",
                "आज प्रतिवर्ष दिसंबर में आयोजित 'कोणार्क नृत्य महोत्सव' में शास्त्रीय नृत्य की छटा और पास के चंद्रभागा तट पर सूर्योदय की सैर यात्रियों को मंत्रमुग्ध करती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit early morning as warm sunlight strikes the east-facing chariot wheels and horses.\n• Ask a licensed ASI guide to explain how the sculpted spokes accurately tell time to the minute.\n• Walk just 3 km to serene Chandrabhaga Beach and visit the ASI Konark Museum.",
                "• सुबह के समय जाएँ जब सूर्य की प्रथम किरणें रथ के पहियों और अश्वों को आलोकित करती हैं।\n• कोणार्क के पहियों से सटीक समय गणना की विधि जानने हेतु प्रमाणित गाइड की मदद लें।\n• पास के शांत चंद्रभागा समुद्र तट और कोणार्क संग्रहालय का भ्रमण भी करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and December Konark Dance Festival)", "अक्टूबर से मार्च (तथा दिसंबर में कोणार्क महोत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Puri Railway Station (35 km) or Bhubaneswar Junction (65 km).", "पुरी रेलवे स्टेशन (35 किमी) या भुवनेश्वर जंक्शन (65 किमी)।"),
                flight = LocalizedText("Biju Patnaik International Airport, Bhubaneswar (62 km).", "बीजू पटनायक अंतरराष्ट्रीय हवाई अड्डा, भुवनेश्वर (62 किमी)।"),
                bus = LocalizedText("Connected via the scenic coastal Puri–Konark Marine Drive and regular OSRTC buses.", "रमणीय पुरी-कोणार्क मरीन ड्राइव और नियमित बस सेवा से सहज पहुँच।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Chandrabhaga Beach (3 km)", "चंद्रभागा बीच (3 किमी)"),
                LocalizedText("Shri Jagannath Temple, Puri (35 km)", "श्री जगन्नाथ मंदिर, पुरी (35 किमी)")
            ),
            latitude = 19.8876,
            longitude = 86.0945,
            rating = 4.9,
            wikiTitle = "Konark_Sun_Temple",
            commonsQuery = "Konark Sun Temple chariot wheel Odisha"
        ),
        TouristPlace(
            id = "in_jagannath_puri",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            stateId = "in_od",
            name = LocalizedText("Shri Jagannath Dham & Puri Beach", "श्री जगन्नाथ धाम और पुरी तट"),
            region = LocalizedText("Puri, Odisha", "पुरी, ओडिशा"),
            tagline = LocalizedText(
                "Ancient coastal Char Dham sanctuary famed for its soaring Nilachakra and Rath Yatra",
                "नीलचक्र और विश्व-प्रसिद्ध रथ यात्रा के लिए विख्यात भारत का पावन चार धाम तीर्थ"
            ),
            overview = LocalizedText(
                "Towering 65 meters above sacred Puri beside the roaring Bay of Bengal, Shri Jagannath Temple is one of Hinduism's four supreme Char Dham pilgrimages. Inside its majestic Kalinga-style sanctum rest Lord Jagannath, Lord Balabhadra, and Devi Subhadra sculpted from sacred Neem wood, while atop the spire flutters the miraculous Patita Pavana banner beside the sacred Nilachakra wheel.\n\n" +
                    "Just minutes away unfolds Puri's Blue Flag Golden Beach, glowing at sunrise and adorned with world-renowned sand art sculptures.",
                "बंगाल की खाड़ी के तट पर 65 मीटर ऊँचे भव्य शिखर के साथ स्थित 'श्री जगन्नाथ मंदिर' भारत के परम पावन चार धामों में से एक है। कलिंग शैली के इस महामंदिर में भगवान जगन्नाथ, बलभद्र और देवी सुभद्रा नीम की पावन काष्ठ प्रतिमाओं के रूप में विराजमान हैं और शिखर पर पावन नीलचक्र व ध्वजा सदैव लहराती है।\n\n" +
                    "मंदिर से कुछ ही दूरी पर स्थित पुरी का 'ब्लू फ्लैग गोल्डन बीच' सुनहरे सूर्योदय और विश्व प्रसिद्ध रेत कलाकृतियों के लिए विख्यात है।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated since ancient Skanda Purana chronicles, the grand stone temple standing today was built in the 12th century CE by King Anantavarman Chodaganga Deva of the Eastern Ganga dynasty.",
                "स्कंद पुराण में वर्णित इस पावन क्षेत्र में वर्तमान भव्य पाषाण मंदिर का निर्माण 12वीं सदी में पूर्वी गंग वंश के सम्राट अनंतवर्मन चोडगंग देव ने करवाया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Each June–July during the world-famous Rath Yatra, colossal hand-pulled wooden chariots carry the deities down Grand Road (Bada Danda), while daily Mahaprasad cooked in earthen pots feeds tens of thousands in universal brotherhood.",
                "प्रत्येक वर्ष आषाढ़ में निकलने वाली विश्व-प्रसिद्ध 'रथ यात्रा' और मिट्टी के बर्तनों में पकाया जाने वाला पावन 'महाप्रसादम' यहाँ की जीवंत भक्ति परंपरा के प्रतीक हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Partake in the sacred Mahaprasad served inside the Anand Bazar courtyard.\n• Stroll along Puri's clean Blue Flag Golden Beach at dawn to see local sand artists.\n• Note traditional entry customs at the Lion Gate and visit Raghurajpur heritage craft village nearby.",
                "• आनंद बाज़ार में मिट्टी के पात्रों में बना पावन 'महाप्रसाद' अवश्य ग्रहण करें।\n• सूर्योदय के समय पुरी गोल्डन बीच पर टहलें और स्थानीय सैंड आर्ट देखें।\n• पास के प्रसिद्ध पट्टचित्र कलाकारों के गाँव 'रघुराजपुर' का भी भ्रमण करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (and June–July Rath Yatra)", "अक्टूबर से मार्च (तथा जून-जुलाई में रथ यात्रा)"),
            howToReach = HowToReach(
                train = LocalizedText("Puri Railway Station (PURI) is a major terminus just 2 km from the temple and beach.", "पुरी रेलवे स्टेशन (PURI) मंदिर व तट से मात्र 2 किमी दूर है।"),
                flight = LocalizedText("Biju Patnaik International Airport, Bhubaneswar (60 km).", "भुवनेश्वर अंतरराष्ट्रीय हवाई अड्डा (60 किमी)।"),
                bus = LocalizedText("Frequent buses connect Bhubaneswar, Cuttack, and Konark to Puri.", "भुवनेश्वर, कटक और कोणार्क से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Puri Blue Flag Golden Beach (2 km)", "पुरी गोल्डन बीच (2 किमी)"),
                LocalizedText("Raghurajpur Pattachitra Artisan Village (14 km)", "रघुराजपुर शिल्प ग्राम (14 किमी)")
            ),
            latitude = 19.8049,
            longitude = 85.8179,
            rating = 4.9,
            wikiTitle = "Jagannath_Temple,_Puri",
            commonsQuery = "Jagannath Temple Puri Odisha Rath Yatra"
        ),
        TouristPlace(
            id = "in_chilika_lake",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            stateId = "in_od",
            name = LocalizedText("Chilika Lake & Nalabana Bird Sanctuary", "चिल्का झील और नलबाना पक्षी अभयारण्य"),
            region = LocalizedText("Puri & Khordha, Odisha", "पुरी व खोरधा, ओडिशा"),
            tagline = LocalizedText(
                "Asia's largest brackish lagoon sheltering rare Irrawaddy dolphins and a million winter birds",
                "इरावदी डॉल्फ़िन और दस लाख शीतकालीन प्रवासी पक्षियों का एशिया का सबसे बड़ा खारा लैगून"
            ),
            overview = LocalizedText(
                "Sprawling across more than 1,100 square kilometers along Odisha's Bay of Bengal coast, Chilika Lake is Asia's largest brackish water lagoon and India's very first Ramsar Wetland. Smooth wooden boats depart from Satapada, Barkul, and Mangalajodi across shimmering emerald waters dotted with sacred island shrines like Kalijai Temple.\n\n" +
                    "Between November and February, Nalabana Island Bird Sanctuary welcomes over a million migratory birds from Siberia and Central Asia while playful Irrawaddy dolphins surface gracefully near the sea mouth at Satapada.",
                "ओडिशा के तटीय क्षेत्र में 1,100 वर्ग किलोमीटर से अधिक क्षेत्र में फैली 'चिल्का झील' एशिया का सबसे बड़ा खारा जल लैगून और भारत की पहली रामसर आर्द्रभूमि है। सतपाड़ा, बरकुल और मंगलाजोड़ी से नावें यात्रियों को पन्ना-हरे जल और पावन कालिजाई द्वीप मंदिर की सैर कराती हैं।\n\n" +
                    "नवंबर से फरवरी के बीच नलबाना पक्षी अभयारण्य में दस लाख से अधिक प्रवासी पक्षी एकत्र होते हैं और सतपाड़ा मुहाने पर दुर्लभ इरावदी डॉल्फ़िन उछलती दिखाई देती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated in classic Odia poetry by Gopabandhu Das and Radhanath Ray, Chilika achieved global conservation fame as the first Indian wetland designated under the Ramsar Convention in 1981 and won the Ramsar Wetland Conservation Award after reviving its sea mouth.",
                "उत्कल के महान कवियों की रचनाओं में अमर चिल्का झील को 1981 में भारत की प्रथम रामसर आर्द्रभूमि घोषित किया गया और इसके पारिस्थितिक संरक्षण ने अंतरराष्ट्रीय सम्मान प्राप्त किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Community-led bird-guiding at Mangalajodi—where former poachers became passionate wetland guardians—is celebrated worldwide as a triumph of sustainable rural ecotourism.",
                "मंगलाजोड़ी में स्थानीय ग्रामीणों द्वारा संचालित पक्षी-संरक्षण पर्यटन को आज विश्व भर में सफल इको-टूरिज्म मॉडल के रूप में सराहा जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take a peaceful morning rowboat ride at Mangalajodi (via Tangi) for stunning close-up bird photography.\n• Visit Satapada Lagoon to spot endangered Irrawaddy dolphins swimming gracefully beside Rajhans Island.\n• Savor fresh coastal cuisine along Barkul lakeside.",
                "• पक्षियों के नजदीकी दर्शन हेतु सुबह मंगलाजोड़ी (टांगी होकर) में शांत चप्पू नाव की सैर करें।\n• सतपाड़ा में राजहंस द्वीप के पास दुर्लभ इरावदी डॉल्फ़िन देखने अवश्य जाएँ।\n• बरकुल झील के किनारे स्थानीय ओडिया व्यंजनों का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("November to February (winter migratory flocks & calm lagoon breezes)", "नवंबर से फरवरी (प्रवासी पक्षियों और शांत नौका विहार का सर्वोत्तम समय)"),
            howToReach = HowToReach(
                train = LocalizedText("Balugaon (near Barkul) or Puri (50 km from Satapada).", "बालूगाँव स्टेशन (बरकुल के पास) या पुरी (सतपाड़ा से 50 किमी)।"),
                flight = LocalizedText("Biju Patnaik International Airport, Bhubaneswar (75 km to Mangalajodi / 100 km to Barkul).", "भुवनेश्वर अंतरराष्ट्रीय हवाई अड्डा (मंगलाजोड़ी 75 किमी / बरकुल 100 किमी)।"),
                bus = LocalizedText("Well connected via NH-16 from Bhubaneswar and Puri.", "भुवनेश्वर और पुरी से NH-16 द्वारा नियमित बस सेवा।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kalijai Island Temple (inside Chilika)", "कालिजाई द्वीप मंदिर (झील के भीतर)"),
                LocalizedText("Mangalajodi Birding Wetlands (75 km from Bhubaneswar)", "मंगलाजोड़ी पक्षी क्षेत्र (भुवनेश्वर से 75 किमी)")
            ),
            latitude = 19.7136,
            longitude = 85.3206,
            rating = 4.8,
            wikiTitle = "Chilika_Lake",
            commonsQuery = "Chilika Lake Odisha birds Irrawaddy dolphin"
        ),

        // ================= WEST BENGAL EXTRAS (in_wb) =================
        TouristPlace(
            id = "in_victoria_memorial_kolkata",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            stateId = "in_wb",
            name = LocalizedText("Victoria Memorial Hall, Kolkata", "विक्टोरिया मेमोरियल हॉल, कोलकाता"),
            region = LocalizedText("Maidan, Kolkata, West Bengal", "मैदान, कोलकाता, पश्चिम बंगाल"),
            tagline = LocalizedText(
                "Luminous Makrana marble monument and museum rising gracefully amidst Kolkata's Maidan gardens",
                "कोलकाता के हरियाले मैदान के बीच मकराना संगमरमर से निर्मित भव्य ऐतिहासिक संग्रहालय"
            ),
            overview = LocalizedText(
                "Rising like a gleaming white marble crown over 64 acres of lush emerald gardens beside the Kolkata Maidan, Victoria Memorial Hall is the City of Joy's most iconic architectural landmark. Blending classical British domes with subtle Mughal arches, lotus motifs, and corner chhatris crafted from the very same Makrana marble used for the Taj Mahal, its central dome is crowned by the turning bronze Angel of Victory.\n\n" +
                    "Inside twenty-five galleries rest rare colonial watercolors, royal textiles, manuscripts, and Bengal Renaissance treasures.",
                "कोलकाता के 64 एकड़ हरियाले उद्यानों के बीच चमकते मकराना संगमरमर से निर्मित 'विक्टोरिया मेमोरियल हॉल' शहर का सबसे प्रसिद्ध स्थापत्य रत्न है। ताजमहल वाले मकराना संगमरमर से निर्मित इस भव्य भवन में ब्रिटिश गुंबदों के साथ मुगल छतरियों व मेहराबों का अद्भुत समन्वय दिखता है।\n\n" +
                    "इसकी 25 संग्रहालय दीर्घाओं में दुर्लभ ऐतिहासिक चित्रकला, पांडुलिपियाँ और बंगाल के गौरवशाली इतिहास की अमूल्य धरोहरें सुरक्षित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Designed by Sir William Emerson and constructed between 1906 and 1921, Victoria Memorial transformed after India's independence into a premier national history museum preserving chronicles of Bengal and modern India.",
                "सर विलियम एमर्सन द्वारा डिज़ाइन किया गया यह स्मारक 1906 से 1921 के बीच निर्मित हुआ और स्वतंत्रता के बाद यह बंगाल व आधुनिक भारत के प्रमुख इतिहास संग्रहालय के रूप में प्रतिष्ठित हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today its serene gardens welcome morning walkers, art historians, and evening crowds watching dramatic lighting reflect across the ornamental garden lakes.",
                "आज इसके शांत उद्यान सुबह की सैर, कला प्रेमियों और शाम की रंगीन रोशनी में झिलमिलाती झील के प्रतिबिंब देखने वालों से गुलज़ार रहते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Explore the Royal Gallery, Portrait Gallery, and Calcutta Gallery inside the museum.\n• Stroll the reflecting pool gardens at dusk as warm architectural floodlights switch on.\n• Pair with nearby St. Paul's Cathedral, Birla Planetarium, and Indian Museum.",
                "• संग्रहालय के भीतर रॉयल गैलरी और कलकत्ता गैलरी के दुर्लभ चित्र अवश्य देखें।\n• शाम को उद्यान की झील पर रोशनी से चमकते संगमरमर का प्रतिबिंब निहारें।\n• पास स्थित सेंट पॉल कैथेड्रल और भारतीय संग्रहालय की सैर भी जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Howrah Junction (6 km) or Sealdah Station (5 km).", "हावड़ा जंक्शन (6 किमी) या सियालदह स्टेशन (5 किमी)।"),
                flight = LocalizedText("Netaji Subhas Chandra Bose International Airport, Kolkata (20 km).", "नेताजी सुभाष चंद्र बोस अंतरराष्ट्रीय हवाई अड्डा, कोलकाता (20 किमी)।"),
                bus = LocalizedText("Walkable from Maidan and Rabindra Sadan Metro Stations (Blue Line).", "कोलकाता मेट्रो के मैदान और रवींद्र सदन स्टेशनों से पैदल दूरी पर।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("St. Paul's Cathedral (0.4 km)", "सेंट पॉल कैथेड्रल (0.4 किमी)"),
                LocalizedText("Indian Museum, Park Street (2 km)", "भारतीय संग्रहालय (2 किमी)")
            ),
            latitude = 22.5448,
            longitude = 88.3426,
            rating = 4.8,
            wikiTitle = "Victoria_Memorial,_Kolkata",
            commonsQuery = "Victoria Memorial Hall Kolkata marble"
        ),
        TouristPlace(
            id = "in_kalimpong_hills",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            stateId = "in_wb",
            name = LocalizedText("Kalimpong & Deolo Ridge", "कलिम्पोंग और देओलो हिल"),
            region = LocalizedText("Kalimpong, West Bengal", "कलिम्पोंग, पश्चिम बंगाल"),
            tagline = LocalizedText(
                "Peaceful Himalayan orchid town perched between the roaring Teesta gorge and Kanchenjunga",
                "तीस्ता घाटी और कंचनजंगा शिखरों के बीच बसा फूलों, मठों और शांत वादियों का पर्वतीय नगर"
            ),
            overview = LocalizedText(
                "Resting serenely on a saddle ridge at 1,250 meters above the deep emerald Teesta River valley, Kalimpong offers a gentle, uncrowded alternative to Darjeeling. Famed worldwide for its heritage flower nurseries bursting with orchids, gladioli, and Himalayan cacti, the hillside town commands sweeping vistas of Kanchenjunga from Deolo Hill.\n\n" +
                    "Quiet Tibetan monasteries like Zang Dhok Palri Phodang, colonial stone churches, and nearby Neora Valley forests give Kalimpong irresistible highland charm.",
                "तीस्ता नदी की गहरी घाटी के ऊपर 1,250 मीटर की ऊँचाई पर बसा कलिम्पोंग दार्जिलिंग की तुलना में अधिक शांत और सुकूनभरा हिल स्टेशन है। ऑर्किड व दुर्लभ फूलों की नर्सरियों के लिए प्रसिद्ध इस नगर की देओलो पहाड़ी से विशाल कंचनजंगा पर्वतमाला का अद्भुत दृश्य दिखता है।\n\n" +
                    "शांत बौद्ध मठ, औपनिवेशिक गिरजाघर और पास स्थित नेओरा वैली के घने जंगल इसकी सुंदरता को और निखारते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically part of Sikkim and later Bhutan before becoming a British trade outpost linking India to Tibet across Jelep La Pass, Kalimpong developed into a thriving cultural crossroads of Lepcha, Nepali, Bhutia, and Tibetan communities.",
                "ऐतिहासिक रूप से सिक्किम और भूटान से जुड़े रहे कलिम्पोंग ने भारत-तिब्बत व्यापार मार्ग के कारण लेप्चा, नेपाली, भूटिया और तिब्बती संस्कृतियों का सुंदर संगम विकसित किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today travelers savor authentic artisanal Kalimpong cheese, explore serene pine trails around Durpin Hill monastery, and venture into nearby Neora Valley National Park for red pandas and Himalayan birds.",
                "आज यात्री यहाँ के प्रसिद्ध स्थानीय कलिम्पोंग पनीर, दुरपिन हिल मठ की शांति और नेओरा वैली के जैव-समृद्ध जंगलों का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Watch sunrise over Kanchenjunga from Deolo Hilltop Park.\n• Visit Zang Dhok Palri Monastery on Durpin Hill and a historic cactus/orchid nursery.\n• Try handmade Kalimpong lollipops and aged mountain cheese from local dairies.",
                "• देओलो हिलटॉप पार्क से कंचनजंगा पर सूर्योदय का अद्भुत नजारा देखें।\n• दुरपिन हिल स्थित ज़ंग धोक पालरी मठ और प्रसिद्ध ऑर्किड नर्सरी अवश्य घूमें।\n• स्थानीय डेयरी का प्रसिद्ध कलिम्पोंग चीज़ चखना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("March to May and October to December", "मार्च से मई और अक्टूबर से दिसंबर"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri Junction (NJP) is 72 km downhill.", "न्यू जलपाईगुड़ी जंक्शन (NJP) 72 किमी नीचे स्थित है।"),
                flight = LocalizedText("Bagdogra Airport (IXB) is 77 km away (~2.5 hours uphill).", "बागडोगरा हवाई अड्डा (IXB) 77 किमी दूर है।"),
                bus = LocalizedText("Frequent shared SUVs and NBSTC buses climb from Siliguri and Darjeeling.", "सिलीगुड़ी और दार्जिलिंग से नियमित बस व शेयर टैक्सी उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Neora Valley National Park / Lava (32 km)", "नेओरा वैली / लावा (32 किमी)"),
                LocalizedText("Teesta River Rafting Point (18 km)", "तीस्ता रिवर राफ्टिंग (18 किमी)")
            ),
            latitude = 27.0594,
            longitude = 88.4695,
            rating = 4.7,
            wikiTitle = "Kalimpong",
            commonsQuery = "Kalimpong Deolo Hill monastery West Bengal"
        )
    )
}
