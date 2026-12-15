package com.example.data.catalog

import com.example.R
import com.example.data.model.Country
import com.example.data.model.GalleryItem
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object SouthAsiaPlacesCatalog {

    val places: List<TouristPlace> = listOf(
        // ==================== NEPAL (5) ====================
        TouristPlace(
            id = "np_pashupatinath",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Pashupatinath Temple", "पशुपतिनाथ मंदिर"),
            region = LocalizedText("Kathmandu, Nepal", "काठमांडू, नेपाल"),
            tagline = LocalizedText(
                "Sacred golden-roofed pagoda of Lord Shiva on the Bagmati River",
                "बागमती तट पर स्थित भगवान शिव का पावन स्वर्ण-छत्र पगोडा मंदिर"
            ),
            description = LocalizedText(
                "Nepal's most revered Hindu sanctuary, Pashupatinath is a UNESCO World Heritage temple complex adorned with gilded copper roofs, silver doors, hundreds of stone shrines, and deeply moving evening Aarati ceremonies along the Bagmati.",
                "नेपाल का सर्वाधिक पूजनीय हिंदू तीर्थ पशुपतिनाथ मंदिर यूनेस्को विश्व धरोहर है। सुनहरी तांबे की छतों, चांदी के द्वारों और बागमती तट की संध्या आरती के कारण यह आध्यात्मिक शांति का अद्वितीय केंद्र है।"
            ),
            history = LocalizedText(
                "While scriptures trace the site back over two millennia, the present two-tiered Nepalese pagoda was rebuilt in 1692 by King Bhupatindra Malla after termites damaged the earlier structure.",
                "शास्त्रों में दो सहस्राब्दियों से भी प्राचीन बताए जाने वाले इस पावन स्थल के वर्तमान दो-मंजिला नेपाली पगोडा मंदिर का पुनर्निर्माण 1692 में राजा भूपतींद्र मल्ल ने कराया था।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Maha Shivaratri in Feb/Mar)", "अक्टूबर से अप्रैल (महाशिवरात्रि विशेष)"),
            timings = LocalizedText("4:00 AM – 9:00 PM · Evening Aarati 6:00 PM", "प्रातः 4:00 – रात्रि 9:00 · संध्या आरती सायं 6:00"),
            entryFee = LocalizedText("Free for SAARC/Indian Nationals · NPR 1,000 Others", "भारतीय व सार्क नागरिकों हेतु निःशुल्क · अन्य NPR 1,000"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest Indian railheads are Raxaul (135 km) and Gorakhpur (350 km), followed by road/flight to Kathmandu.", "निकटतम भारतीय रेलवे स्टेशन रक्सौल (135 किमी) और गोरखपुर हैं, जहाँ से बस या उड़ान द्वारा काठमांडू पहुँचें।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is just 3 km (10 minutes) from the temple gates.", "त्रिभुवन अंतरराष्ट्रीय हवाई अड्डा (KTM) मंदिर से मात्र 3 किमी (10 मिनट) दूर है।"),
                bus = LocalizedText("Direct tourist buses operate from Delhi, Varanasi, Gorakhpur, and Pokhara to Kathmandu.", "दिल्ली, वाराणसी, गोरखपुर और पोखरा से काठमांडू के लिए सीधी टूरिस्ट बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Boudhanath Stupa (2.5 km)", "बौद्धनाथ स्तूप (2.5 किमी)"),
                LocalizedText("Guhyeshwari Shakti Peeth (1 km)", "गुह्येश्वरी शक्तिपीठ (1 किमी)"),
                LocalizedText("Kathmandu Durbar Square (5 km)", "काठमांडू दरबार स्क्वायर (5 किमी)")
            ),
            latitude = 27.7104,
            longitude = 85.3487,
            rating = 4.9,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1f/Pashupatinath_Temple-2020.jpg/1280px-Pashupatinath_Temple-2020.jpg",
                    LocalizedText("Gilded pagoda spires overlooking the Bagmati ghats", "बागमती घाटों पर शोभायमान स्वर्ण-शिखर पगोडा मंदिर")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a7/Pashupatinath_Aarati.jpg/1280px-Pashupatinath_Aarati.jpg",
                    LocalizedText("Sacred Bagmati evening Aarati", "बागमती नदी के तट पर पावन संध्या आरती")
                )
            )
        ),
        TouristPlace(
            id = "np_chitwan",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Chitwan National Park", "चितवन राष्ट्रीय उद्यान"),
            region = LocalizedText("Sauraha, Terai Nepal", "सौराहा, तराई नेपाल"),
            tagline = LocalizedText(
                "Subtropical jungle of one-horned rhinos, canoe safaris & Tharu culture",
                "एक सींग वाले गैंडों, कैनो सफारी और थारू संस्कृति का जीवंत उद्यान"
            ),
            description = LocalizedText(
                "Nepal's first national park and a UNESCO World Heritage Site, Chitwan's misty Rapti riverbanks and elephant-grass jungles host Bengal tigers, gharial crocodiles, one-horned rhinos, and vibrant evening Tharu stick dances.",
                "नेपाल का पहला राष्ट्रीय उद्यान और यूनेस्को धरोहर चितवन राप्ती नदी के किनारे घने जंगलों में गैंडों, बंगाल टाइगर, घड़ियालों और मनमोहक थारू लोक संस्कृति के लिए विश्व विख्यात है।"
            ),
            history = LocalizedText(
                "Protected as a royal hunting reserve since 1846, Chitwan was gazetted as Nepal's inaugural National Park in 1973, sparking one of Asia's greatest rhino conservation recoveries.",
                "1846 से शाही शिकार आरक्षित क्षेत्र रहे चितवन को 1973 में नेपाल का प्रथम राष्ट्रीय उद्यान घोषित किया गया, जिससे एशिया में गैंडों के संरक्षण में ऐतिहासिक सफलता मिली।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            timings = LocalizedText("6:00 AM – 6:00 PM (Jeep & Canoe Safaris)", "प्रातः 6:00 – सायं 6:00 (जीप व कैनो सफारी)"),
            entryFee = LocalizedText("NPR 1,000 SAARC · NPR 2,000 Foreign", "NPR 1,000 सार्क · NPR 2,000 विदेशी"),
            howToReach = HowToReach(
                train = LocalizedText("Raxaul Junction (India) is 115 km south; cross via Birgunj to Sauraha.", "भारत का रक्सौल जंक्शन 115 किमी दक्षिण में है; बीरगंज सीमा से सौराहा पहुँचें।"),
                flight = LocalizedText("Bharatpur Airport (BHR) is 18 km away with 20-min daily flights from Kathmandu.", "भरतपुर हवाई अड्डा (BHR) 18 किमी दूर है; काठमांडू से 20 मिनट की दैनिक उड़ान है।"),
                bus = LocalizedText("Tourist buses run daily from Kathmandu (155 km, 5 hrs) and Pokhara (145 km, 4.5 hrs).", "काठमांडू (5 घंटे) और पोखरा (4.5 घंटे) से प्रतिदिन टूरिस्ट बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rapti River Dugout Canoeing (1 km)", "राप्ती नदी कैनो नौका विहार (1 किमी)"),
                LocalizedText("Gharial Breeding Center (5 km)", "घड़ियाल प्रजनन केंद्र (5 किमी)"),
                LocalizedText("Bishazari Tal Wetland Lakes (10 km)", "बीसहजारी ताल आर्द्रभूमि (10 किमी)")
            ),
            latitude = 27.5291,
            longitude = 84.3542,
            rating = 4.7,
            heroDrawable = R.drawable.img_wildlife_sanctuary_1797300951726,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3c/Chitwan_National_Park_Rhino.jpg/1280px-Chitwan_National_Park_Rhino.jpg",
                    LocalizedText("One-horned rhinoceros along Rapti riverbanks", "राप्ती नदी तट पर एक सींग वाला गैंडा")
                ),
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e4/Rapti_River_Sunset_Chitwan.jpg/1280px-Rapti_River_Sunset_Chitwan.jpg",
                    LocalizedText("Sunset reflection across the tranquil Rapti River", "शांत राप्ती नदी पर सूर्यास्त की लालिमा")
                )
            )
        ),
        TouristPlace(
            id = "np_pokhara",
            country = Country.NEPAL,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Pokhara & Sarangkot", "पोखरा और सारंगकोट"),
            region = LocalizedText("Gandaki Province, Nepal", "गंडकी प्रदेश, नेपाल"),
            tagline = LocalizedText(
                "Mirror-like Phewa Lake reflecting the towering Annapurna & Machhapuchhre peaks",
                "फेवा झील के शांत जल में अन्नपूर्णा और माछापुच्छ्रे शिखरों का स्वर्णिम प्रतिबिंब"
            ),
            description = LocalizedText(
                "Nepal's adventure and lakeside capital, Pokhara offers tranquil boating to Tal Barahi Temple on Phewa Lake, breathtaking dawn panoramas of the Annapurna massif from Sarangkot, and world-famous Himalayan paragliding.",
                "नेपाल की झील नगरी पोखरा में फेवा झील में नौका विहार, ताल बाराही मंदिर दर्शन, सारंगकोट से अन्नपूर्णा पर्वतमाला का सूर्योदय और हिमालयी पैराग्लाइडिंग का अविस्मरणीय अनुभव मिलता है।"
            ),
            history = LocalizedText(
                "Historically an important stop on the Trans-Himalayan salt trade route between India and Tibet, Pokhara grew from a quiet valley of glacial lakes into the gateway for the legendary Annapurna Circuit.",
                "ऐतिहासिक रूप से भारत और तिब्बत के बीच नमक व्यापार मार्ग का प्रमुख पड़ाव रहा पोखरा आज विश्व प्रसिद्ध अन्नपूर्णा ट्रेक और हिमालयी पर्यटन का प्रवेश द्वार है।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            timings = LocalizedText("Open All Day · Sarangkot Sunrise 5:15 AM · Boating 6:00 AM – 6:00 PM", "पूरे दिन खुला · सारंगकोट सूर्योदय 5:15 AM · बोटिंग 6:00–6:00"),
            entryFee = LocalizedText("Free Lakeside · Boat Rental ~NPR 800/hr", "निःशुल्क प्रवेश · नाव किराया लगभग NPR 800/घंटा"),
            howToReach = HowToReach(
                train = LocalizedText("Sunauli border via Gorakhpur Junction (India, 290 km) connects smoothly by highway.", "गोरखपुर जंक्शन व सुनौली सीमा (290 किमी) से सड़क मार्ग द्वारा आसानी से जुड़ा है।"),
                flight = LocalizedText("Pokhara International Airport (PKR) offers 25-minute scenic flights from Kathmandu.", "पोखरा अंतरराष्ट्रीय हवाई अड्डा (PKR) काठमांडू से मात्र 25 मिनट की उड़ान पर है।"),
                bus = LocalizedText("Luxury sofa tourist buses run daily from Kathmandu (200 km, 6–7 hrs) and Sunauli border.", "काठमांडू (6-7 घंटे) और सुनौली सीमा से प्रतिदिन लक्ज़री टूरिस्ट बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("World Peace Pagoda (7 km)", "विश्व शांति स्तूप (7 किमी)"),
                LocalizedText("Tal Barahi Island Temple (Boat)", "ताल बाराही द्वीप मंदिर (नाव द्वारा)"),
                LocalizedText("Begnas Lake (15 km)", "बेगनास झील (15 किमी)")
            ),
            latitude = 28.2096,
            longitude = 83.9856,
            rating = 4.9,
            heroDrawable = R.drawable.img_himalaya_valley_1797300951014,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b7/Phewa_Lake_Pokhara_Nepal.jpg/1280px-Phewa_Lake_Pokhara_Nepal.jpg",
                    LocalizedText("Colorful wooden boats moored on Phewa Lake", "फेवा झील के किनारे सजी रंग-बिरंगी नावें")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d0/Machapuchare_from_Sarangkot.jpg/1280px-Machapuchare_from_Sarangkot.jpg",
                    LocalizedText("Sacred Fishtail peak glowing at sunrise from Sarangkot", "सारंगकोट से सूर्योदय में चमकता माछापुच्छ्रे शिखर")
                )
            )
        ),
        TouristPlace(
            id = "np_bhaktapur",
            country = Country.NEPAL,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Bhaktapur Durbar Square", "भक्तपुर दरबार स्क्वायर"),
            region = LocalizedText("Bhaktapur, Kathmandu Valley", "भक्तपुर, काठमांडू घाटी"),
            tagline = LocalizedText(
                "Living medieval Newari city of terracotta squares, woodcarvings & Juju Dhau",
                "मध्यकालीन नेवारी काष्ठकला, टेराकोटा चौकों और 'जुजु धौ' का जीवंत शहर"
            ),
            description = LocalizedText(
                "A pedestrian-friendly UNESCO World Heritage masterpiece, Bhaktapur enchants visitors with its 55-Window Palace, towering five-story Nyatapola Temple, sun-drying pottery courtyards, and famed clay-pot King Curd (Juju Dhau).",
                "यूनेस्को विश्व धरोहर भक्तपुर दरबार स्क्वायर अपने 55-खिड़की महल, पाँच मंजिला न्यातापोला मंदिर, पारंपरिक कुम्हार चौक और प्रसिद्ध मिट्टी के कुल्हड़ वाले 'जुजु धौ' (दही) के लिए अद्वितीय है।"
            ),
            history = LocalizedText(
                "Founded in the 12th century by King Ananda Malla, Bhaktapur served as the flourishing capital of the Greater Malla Kingdom until the late 15th century, preserving the finest medieval Newar architecture in Nepal.",
                "12वीं शताब्दी में राजा आनंद मल्ल द्वारा स्थापित भक्तपुर 15वीं शताब्दी तक वृहद मल्ल साम्राज्य की राजधानी रहा और आज भी नेपाल की श्रेष्ठतम मध्यकालीन नेवारी स्थापत्य कला को संजोए है।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            timings = LocalizedText("7:00 AM – 7:00 PM (Heritage Ticket Counters)", "प्रातः 7:00 – सायं 7:00 (धरोहर टिकट काउंटर)"),
            entryFee = LocalizedText("NPR 500 SAARC/Indian · NPR 1,800 Foreign", "NPR 500 भारतीय व सार्क · NPR 1,800 विदेशी"),
            howToReach = HowToReach(
                train = LocalizedText("Accessible via Kathmandu from Indian railheads Raxaul and Jaynagar.", "काठमांडू होते हुए रक्सौल और जयनगर रेलवे स्टेशनों से जुड़ा है।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is just 11 km (30 minutes) west.", "त्रिभुवन अंतरराष्ट्रीय हवाई अड्डा (KTM) मात्र 11 किमी (30 मिनट) दूर है।"),
                bus = LocalizedText("Frequent Sajha buses and taxis depart Kathmandu Ratna Park every 15 minutes.", "काठमांडू रत्नपार्क से हर 15 मिनट में साझा बसें और टैक्सी मिलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Nyatapola Five-Tier Temple (300 m)", "न्यातापोला पाँच-मंजिला मंदिर (300 मीटर)"),
                LocalizedText("Pottery Square (500 m)", "कुम्हार चौक (500 मीटर)"),
                LocalizedText("Changu Narayan Temple (6 km)", "चाँगुनारायण मंदिर (6 किमी)")
            ),
            latitude = 27.6722,
            longitude = 85.4285,
            rating = 4.8,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a2/Nyatapola_Temple_Bhaktapur.jpg/1280px-Nyatapola_Temple_Bhaktapur.jpg",
                    LocalizedText("Five-roofed Nyatapola pagoda rising above Taumadhi Square", "तौमढ़ी चौक पर स्थित पाँच-मंजिला न्यातापोला मंदिर")
                ),
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/6/63/Bhaktapur_Durbar_Square_55_Window_Palace.jpg/1280px-Bhaktapur_Durbar_Square_55_Window_Palace.jpg",
                    LocalizedText("Golden Gate and intricately carved 55-Window Palace", "स्वर्ण द्वार और नक्काशीदार 55-खिड़की महल")
                )
            )
        ),
        TouristPlace(
            id = "np_devis_fall",
            country = Country.NEPAL,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Devi's Fall (Patale Chhango)", "डेविस फॉल्स (पाताले छांगो)"),
            region = LocalizedText("Pokhara, Nepal", "पोखरा, नेपाल"),
            tagline = LocalizedText(
                "Mystical waterfall plunging straight into an underground limestone tunnel",
                "भूगर्भीय चूना-पत्थर की गुफा में समाहित होने वाला रहस्यमयी जलप्रपात"
            ),
            description = LocalizedText(
                "Fed by the overflow of Phewa Lake, Patale Chhango ('Underworld Waterfall') vanishes dramatically into a 500-foot subterranean gorge right across from the sacred Gupteshwor Mahadev Cave.",
                "फेवा झील के जल प्रवाह से निर्मित 'पाताले छांगो' (पाताल झरना) लगभग 500 फुट गहरी भूमिगत सुरंग में गर्जना के साथ समा जाता है। इसके ठीक सामने पावन गुप्तेश्वर महादेव गुफा स्थित है।"
            ),
            history = LocalizedText(
                "Locally known for centuries as Patale Chhango, it gained the name Devi's Fall after a 1961 monsoon incident when a Swiss trekker named David was swept into the swirling tunnel.",
                "सदियों से 'पाताले छांगो' के नाम से प्रसिद्ध इस झरने को 1961 की एक घटना के बाद डेविस फॉल्स के नाम से भी जाना जाने लगा।"
            ),
            bestTimeToVisit = LocalizedText("July to November (Peak Flow) & Year-Round", "जुलाई से नवंबर (पूर्ण प्रवाह) एवं वर्ष भर"),
            timings = LocalizedText("6:00 AM – 6:00 PM Daily", "प्रतिदिन प्रातः 6:00 – सायं 6:00"),
            entryFee = LocalizedText("NPR 100 per person", "NPR 100 प्रति व्यक्ति"),
            howToReach = HowToReach(
                train = LocalizedText("Via Gorakhpur (India) and Sunauli border highway into Pokhara.", "गोरखपुर व सुनौली सीमा मार्ग से पोखरा होकर पहुँचें।"),
                flight = LocalizedText("Pokhara International Airport (PKR) is only 5 km away.", "पोखरा अंतरराष्ट्रीय हवाई अड्डा (PKR) मात्र 5 किमी दूर है।"),
                bus = LocalizedText("Just 2.5 km southwest of Pokhara Lakeside on Siddhartha Highway by local taxi or bus.", "पोखरा लेकसाइड से सिद्धार्थ राजमार्ग पर मात्र 2.5 किमी दूर टैक्सी या बस से पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gupteshwor Mahadev Cave (100 m)", "गुप्तेश्वर महादेव गुफा (100 मीटर)"),
                LocalizedText("International Mountain Museum (2 km)", "अंतरराष्ट्रीय पर्वत संग्रहालय (2 किमी)"),
                LocalizedText("Phewa Lake Dam Side (1.5 km)", "फेवा झील डैम साइड (1.5 किमी)")
            ),
            latitude = 28.1903,
            longitude = 83.9592,
            rating = 4.5,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cd/Davis_Fall_Pokhara.jpg/1280px-Davis_Fall_Pokhara.jpg",
                    LocalizedText("Foaming cascades disappearing into the limestone chasm", "चूना-पत्थर की गहरी खाई में समाती श्वेत जलधाराएँ")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Gupteshwor_Cave_Pokhara.jpg/1280px-Gupteshwor_Cave_Pokhara.jpg",
                    LocalizedText("Viewing gallery inside Gupteshwor Mahadev Cave", "गुप्तेश्वर महादेव गुफा से झरने का अद्भुत दृश्य")
                )
            )
        ),

        // ==================== BHUTAN (3) ====================
        TouristPlace(
            id = "bt_tigers_nest",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Tiger's Nest (Paro Taktsang)", "टाइगर नेस्ट (पारो ताक्तसांग)"),
            region = LocalizedText("Paro Valley, Bhutan", "पारो घाटी, भूटान"),
            tagline = LocalizedText(
                "Iconic cliffside Himalayan monastery perched 900 meters above Paro Valley",
                "पारो घाटी से 900 मीटर ऊँची खड़ी चट्टान पर बसा दिव्य बौद्ध मठ"
            ),
            description = LocalizedText(
                "Clinging miraculously to a sheer granite cliffside at 3,120 meters, Paro Taktsang is Bhutan's spiritual crown jewel. Reaching it via a pine-scented mountain trail lined with fluttering prayer flags is one of the Himalayas' most inspiring pilgrimages.",
                "3,120 मीटर की ऊँचाई पर खड़ी ग्रेनाइट चट्टान पर अद्भुत रूप से टिका पारो ताक्तसांग भूटान का सर्वोच्च आध्यात्मिक प्रतीक है। देवदार वनों और रंगीन प्रार्थना ध्वजों के बीच इसकी पैदल यात्रा हिमालय का सर्वश्रेष्ठ अनुभव है।"
            ),
            history = LocalizedText(
                "Sacred legend relates that Guru Padmasambhava (Guru Rinpoche) flew here from Tibet in the 8th century atop a tigress to meditate in Taktsang cave. The dramatic monastery complex was constructed around the cave in 1692.",
                "मान्यता के अनुसार आठवीं शताब्दी में गुरु पद्मसंभव (गुरु रिनपोछे) एक बाघिन पर सवार होकर यहाँ ध्यान साधना के लिए आए थे। इस पावन गुफा के चारों ओर वर्तमान मठ का निर्माण 1692 में हुआ।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            timings = LocalizedText("8:00 AM – 1:00 PM & 2:00 PM – 5:00 PM (Allow 5 hrs trek)", "सुबह 8:00–1:00 व दोपहर 2:00–5:00 (ट्रेक हेतु 5 घंटे रखें)"),
            entryFee = LocalizedText("BTN 1,000 Monument Entry (Indian/Foreign SDF rules apply)", "BTN 1,000 स्मारक प्रवेश (भूटान पर्यटन SDF नियम लागू)"),
            howToReach = HowToReach(
                train = LocalizedText("Hasimara (HSA) or New Jalpaiguri (NJP) in India, then drive via Phuentsholing border (165 km).", "भारत का हसीमारा (HSA) या NJP स्टेशन, फिर फुएंत्शोलिंग सीमा से सड़क मार्ग (165 किमी)।"),
                flight = LocalizedText("Paro International Airport (PBH) is just 18 km away with direct flights from Delhi, Kolkata, and Kathmandu.", "पारो अंतरराष्ट्रीय हवाई अड्डा (PBH) मात्र 18 किमी दूर है; दिल्ली व कोलकाता से सीधी उड़ानें हैं।"),
                bus = LocalizedText("25-minute drive north of Paro town to the Ramthangkha trailhead parking.", "पारो शहर से 25 मिनट की ड्राइव द्वारा रामथंगखा ट्रेलहेड तक पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kyichu Lhakhang 7th-Century Temple (9 km)", "क्युचु लखांग 7वीं सदी का मंदिर (9 किमी)"),
                LocalizedText("Rinpung Dzong Fortress (12 km)", "रिनपुंग जोंग किला (12 किमी)"),
                LocalizedText("Chele La Mountain Pass (45 km)", "चेले ला पर्वतीय दर्रा (45 किमी)")
            ),
            latitude = 27.4919,
            longitude = 89.3635,
            rating = 5.0,
            heroDrawable = R.drawable.img_himalaya_valley_1797300951014,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3c/Tiger%27s_Nest_Bhutan.jpg/1280px-Tiger%27s_Nest_Bhutan.jpg",
                    LocalizedText("Paro Taktsang suspended above pine-clad cliffs", "देवदार से ढकी खड़ी चट्टानों पर बसा पारो ताक्तसांग मठ")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/9/91/Paro_Taktsang_viewpoint.jpg/1280px-Paro_Taktsang_viewpoint.jpg",
                    LocalizedText("Prayer flags fluttering along the cliffside approach", "पर्वतीय पगडंडी पर लहराते रंगीन प्रार्थना ध्वज")
                )
            )
        ),
        TouristPlace(
            id = "bt_dochula_punakha",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Dochula Pass & Punakha Valley", "दोचुला दर्रा एवं पुनाखा घाटी"),
            region = LocalizedText("Thimphu–Punakha, Bhutan", "थिम्पू-पुनाखा, भूटान"),
            tagline = LocalizedText(
                "108 Himalayan memorial chortens overlooking snow peaks & emerald Punakha rivers",
                "बर्फीली चोटियों और पुनाखा की हरी वादियों के बीच 108 पावन स्तूप"
            ),
            description = LocalizedText(
                "At 3,100 meters between Thimphu and Punakha, Dochula Pass crowns the ridge with 108 white Druk Wangyal Chortens and a 360-degree Himalayan skyline before descending into warm, jacaranda-lined Punakha Valley.",
                "थिम्पू और पुनाखा के बीच 3,100 मीटर की ऊँचाई पर स्थित दोचुला दर्रा 108 श्वेत स्तूपों और हिमालय के 360-डिग्री मनोरम दृश्य के लिए प्रसिद्ध है, जहाँ से रास्ता सुंदर पुनाखा घाटी की ओर उतरता है।"
            ),
            history = LocalizedText(
                "The 108 chortens were commissioned in 2004 by Queen Mother Ashi Dorji Wangmo Wangchuck to honor Bhutanese soldiers and symbolize peace. Below in Punakha stands the 1637 Dzong where Bhutan's kings are crowned.",
                "इन 108 स्तूपों का निर्माण 2004 में भूटान की राजमाता द्वारा शांति और वीर सैनिकों की स्मृति में कराया गया। नीचे पुनाखा घाटी में 1637 में बना ऐतिहासिक पुनाखा जोंग स्थित है।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Clear Himalayan Views)", "अक्टूबर से अप्रैल (स्पष्ट हिमालयी दृश्य)"),
            timings = LocalizedText("Open 24 Hours · Punakha Dzong 9:00 AM – 5:00 PM", "24 घंटे खुला · पुनाखा जोंग सुबह 9:00 – शाम 5:00"),
            entryFee = LocalizedText("Free Pass Viewpoint · Punakha Dzong BTN 500", "दर्रा निःशुल्क · पुनाखा जोंग BTN 500"),
            howToReach = HowToReach(
                train = LocalizedText("Nearest railhead is Hasimara (India); enter Bhutan via Phuentsholing to Thimphu.", "निकटतम भारतीय रेलवे स्टेशन हसीमारा है; फुएंत्शोलिंग सीमा से थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 75 km away (~2 hrs scenic mountain drive).", "पारो हवाई अड्डा (PBH) 75 किमी (लगभग 2 घंटे की मनोरम ड्राइव) दूर है।"),
                bus = LocalizedText("45 minutes east of Thimphu along the scenic East-West Highway toward Punakha.", "थिम्पू से पूर्व-पश्चिम राजमार्ग पर मात्र 45 मिनट की दूरी पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Punakha Dzong Confluence (45 km)", "पुनाखा जोंग संगम किला (45 किमी)"),
                LocalizedText("Punakha Suspension Bridge (47 km)", "पुनाखा सस्पेंशन ब्रिज (47 किमी)"),
                LocalizedText("Royal Botanical Park Lamperi (8 km)", "रॉयल बॉटैनिकल पार्क लम्पेरी (8 किमी)")
            ),
            latitude = 27.4917,
            longitude = 89.7495,
            rating = 4.8,
            heroDrawable = R.drawable.img_himalaya_valley_1797300951014,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/7/75/108_Chortens_at_Dochula_Pass.jpg/1280px-108_Chortens_at_Dochula_Pass.jpg",
                    LocalizedText("108 Druk Wangyal Chortens glowing in crisp mountain air", "पर्वतीय धूप में चमकते 108 द्रुक वांग्याल स्तूप")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a9/Punakha_Dzong_Bhutan.jpg/1280px-Punakha_Dzong_Bhutan.jpg",
                    LocalizedText("Punakha Dzong at the confluence of Pho Chhu & Mo Chhu", "फो छू और मो छू नदियों के संगम पर पुनाखा जोंग")
                )
            )
        ),
        TouristPlace(
            id = "bt_national_museum",
            country = Country.BHUTAN,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("National Museum of Bhutan (Ta Dzong)", "भूटान राष्ट्रीय संग्रहालय (ता जोंग)"),
            region = LocalizedText("Paro, Bhutan", "पारो, भूटान"),
            tagline = LocalizedText(
                "17th-century conch-shaped watchtower housing Bhutan's sacred art & heritage",
                "17वीं सदी के शंखाकार दुर्ग में सजी भूटान की प्राचीन कला और संस्कृति"
            ),
            description = LocalizedText(
                "Perched high above Rinpung Dzong overlooking Paro Valley, Ta Dzong preserves over 3,000 masterpieces—ancient silk thangkas, ceremonial festival masks, bronze deities, royal textiles, and Bhutan's famous postage stamps.",
                "पारो घाटी के ऊपर स्थित ऐतिहासिक 'ता जोंग' संग्रहालय में 3,000 से अधिक दुर्लभ कृतियाँ—प्राचीन थंगका चित्रकला, पारंपरिक नृत्य मुखौटे, कांस्य प्रतिमाएँ और भूटान के प्रसिद्ध डाक टिकट प्रदर्शित हैं।"
            ),
            history = LocalizedText(
                "Built in 1649 as a circular watchtower (Ta Dzong) to defend Paro Valley against invasions, the fortress was lovingly restored and inaugurated as Bhutan's National Museum in 1968 by the Third Dragon King.",
                "1649 में पारो घाटी की रक्षा हेतु एक गोलाकार प्रहरी दुर्ग के रूप में निर्मित इस किले को 1968 में भूटान के तीसरे राजा द्वारा राष्ट्रीय संग्रहालय के रूप में स्थापित किया गया।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            timings = LocalizedText("9:00 AM – 4:00 PM (Closed Government Holidays)", "प्रातः 9:00 – सायं 4:00 (शासकीय अवकाश बंद)"),
            entryFee = LocalizedText("BTN 500 per visitor", "BTN 500 प्रति आगंतुक"),
            howToReach = HowToReach(
                train = LocalizedText("Hasimara (India) to Phuentsholing border, then scenic highway to Paro.", "भारत के हसीमारा स्टेशन से फुएंत्शोलिंग सीमा होकर पारो पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is just 7 km (15 minutes) away.", "पारो अंतरराष्ट्रीय हवाई अड्डा (PBH) मात्र 7 किमी (15 मिनट) दूर है।"),
                bus = LocalizedText("A short 10-minute taxi drive uphill from Paro town center.", "पारो शहर के केंद्र से मात्र 10 मिनट की पहाड़ी ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rinpung Dzong (600 m walk)", "रिनपुंग जोंग किला (600 मीटर)"),
                LocalizedText("Paro Craft Market (2 km)", "पारो हस्तशिल्प बाजार (2 किमी)"),
                LocalizedText("Drukgyel Dzong Ruins (16 km)", "द्रुकग्येल जोंग अवशेष (16 किमी)")
            ),
            latitude = 27.4288,
            longitude = 89.4252,
            rating = 4.6,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Ta_Dzong_Paro_Bhutan.jpg/1280px-Ta_Dzong_Paro_Bhutan.jpg",
                    LocalizedText("Circular 17th-century Ta Dzong watchtower above Paro", "पारो घाटी के ऊपर 17वीं सदी का गोलाकार ता जोंग दुर्ग")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f1/Paro_Valley_View.jpg/1280px-Paro_Valley_View.jpg",
                    LocalizedText("Panoramic Paro Valley view from museum terraces", "संग्रहालय प्रांगण से पारो घाटी का विहंगम दृश्य")
                )
            )
        ),

        // ==================== SRI LANKA (4) ====================
        TouristPlace(
            id = "lk_sigiriya",
            country = Country.SRI_LANKA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Sigiriya Rock Fortress", "सिगिरिया रॉक फोर्ट्रेस"),
            region = LocalizedText("Matale District, Central Sri Lanka", "मातले जिला, मध्य श्रीलंका"),
            tagline = LocalizedText(
                "Ancient 200-meter sky citadel of frescoes, Lion's Paw gate & royal water gardens",
                "200 मीटर ऊँची चट्टान पर बसा प्राचीन आकाश दुर्ग, भित्तिचित्र और जल उद्यान"
            ),
            description = LocalizedText(
                "Rising dramatically above emerald jungles, Sigiriya ('Lion Rock') is Sri Lanka's most iconic UNESCO World Heritage fortress, famed for its terraced hydraulic water gardens, vivid 5th-century celestial frescoes, Mirror Wall, and summit palace ruins.",
                "हरे-भरे जंगलों के बीच 200 मीटर ऊँची चट्टान पर बना यूनेस्को विश्व धरोहर 'सिगिरिया' (सिंहगिरि) अपने प्राचीन जल उद्यानों, 5वीं सदी के भव्य भित्तिचित्रों, दर्पण दीवार और सिंह द्वार के लिए विश्व प्रसिद्ध है।"
            ),
            history = LocalizedText(
                "Selected by King Kashyapa (477–495 CE) as his fortified royal capital, the palace stood atop the sheer volcanic plug before becoming a tranquil Buddhist monastery for nearly a millennium.",
                "477–495 ईस्वी के दौरान राजा कश्यप ने इस अजेय ज्वालामुखीय चट्टान को अपनी शाही राजधानी बनाया था। बाद में यह लगभग एक हजार वर्षों तक शांत बौद्ध विहार के रूप में विद्यमान रहा।"
            ),
            bestTimeToVisit = LocalizedText("January to April & July to September", "जनवरी से अप्रैल और जुलाई से सितंबर"),
            timings = LocalizedText("5:30 AM – 5:30 PM Daily (Start early to beat heat)", "प्रातः 5:30 – सायं 5:30 (सुबह जल्दी चढ़ाई सर्वोत्तम)"),
            entryFee = LocalizedText("USD 18 SAARC Nationals · USD 36 Foreign Adults", "USD 18 सार्क नागरिक · USD 36 विदेशी वयस्क"),
            howToReach = HowToReach(
                train = LocalizedText("Habarana Railway Station (15 km) connects to Colombo Fort via scenic rail.", "हबराना रेलवे स्टेशन (15 किमी) कोलंबो फोर्ट से सीधी ट्रेन द्वारा जुड़ा है।"),
                flight = LocalizedText("Bandaranaike International Airport, Colombo (CMB) is 150 km (~3.5 hrs drive); local seaplane hops to Sigiriya.", "कोलंबो अंतरराष्ट्रीय हवाई अड्डा (CMB) 150 किमी (3.5 घंटे) दूर है।"),
                bus = LocalizedText("Direct buses run from Dambulla (19 km), Kandy (90 km), and Colombo Bastian Mawatha.", "दाम्बुला (19 किमी), कैंडी (90 किमी) और कोलंबो से नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pidurangala Rock Sunrise View (2 km)", "पिदुरंगला रॉक सूर्योदय बिंदु (2 किमी)"),
                LocalizedText("Dambulla Golden Cave Temple (19 km)", "दाम्बुला स्वर्ण गुफा मंदिर (19 किमी)"),
                LocalizedText("Minneriya Elephant Gathering (22 km)", "मिन्नेरिया हाथी अभयारण्य (22 किमी)")
            ),
            latitude = 7.9570,
            longitude = 80.7603,
            rating = 4.9,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4c/Beauty_of_Sigiriya_by_Binuka.jpg/1280px-Beauty_of_Sigiriya_by_Binuka.jpg",
                    LocalizedText("Sheer volcanic citadel towering above royal gardens", "शाही उद्यानों के ऊपर उठता भव्य सिगिरिया शैल दुर्ग")
                ),
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e6/Sigiriya_Lion_Paws.jpg/1280px-Sigiriya_Lion_Paws.jpg",
                    LocalizedText("Colossal carved Lion's Paw gateway to the summit", "शिखर की ओर जाने वाला विशाल सिंह-पंजा द्वार")
                )
            )
        ),
        TouristPlace(
            id = "lk_yala_park",
            country = Country.SRI_LANKA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Yala National Park", "याला राष्ट्रीय उद्यान"),
            region = LocalizedText("Hambantota, Southeast Sri Lanka", "हंबनटोटा, दक्षिण-पूर्व श्रीलंका"),
            tagline = LocalizedText(
                "Coastal wilderness famed for the world's highest density of wild leopards",
                "विश्व में तेंदुओं के सर्वाधिक घनत्व और तटीय वन्यजीव सफारी के लिए प्रसिद्ध"
            ),
            description = LocalizedText(
                "Bordering the turquoise Indian Ocean, Yala combines dry monsoon forests, rocky outcrops, and lagoons teeming with Sri Lankan leopards, gentle Asian elephants, sloth bears, crocodiles, and 215 bird species.",
                "हिंद महासागर के तट से सटा याला राष्ट्रीय उद्यान अपने घने जंगलों और लैगूनों में श्रीलंकाई तेंदुए, एशियाई हाथी, स्लॉथ भालू और 215 पक्षी प्रजातियों के रोमांचक दर्शन कराता है।"
            ),
            history = LocalizedText(
                "Designated a wildlife sanctuary in 1900 and elevated to a National Park in 1938, Yala also hides ancient Ruhuna kingdom monastic ruins like Sithulpawwa deep within its forest.",
                "1900 में वन्यजीव अभयारण्य और 1938 में राष्ट्रीय उद्यान घोषित याला के जंगलों में प्राचीन रुहुणा साम्राज्य के सितुलपव्वा जैसे ऐतिहासिक मठ भी छिपे हैं।"
            ),
            bestTimeToVisit = LocalizedText("February to July (Best Leopard Sightings)", "फरवरी से जुलाई (तेंदुए देखने का सर्वोत्तम समय)"),
            timings = LocalizedText("6:00 AM – 6:00 PM (Closed Sept for annual drought)", "सुबह 6:00 – शाम 6:00 (सितंबर में वार्षिक रूप से बंद)"),
            entryFee = LocalizedText("USD 25–40 Entry + 4x4 Safari Jeep from Tissamaharama", "USD 25–40 प्रवेश + तिस्सामहारामा से 4x4 सफारी जीप"),
            howToReach = HowToReach(
                train = LocalizedText("Beliatta Railway Station (75 km west) connects along the scenic Southern Coastal Line from Colombo.", "बेलियाट्टा रेलवे स्टेशन (75 किमी) कोलंबो से दक्षिणी तटीय रेल लाइन द्वारा जुड़ा है।"),
                flight = LocalizedText("Mattala Rajapaksa Airport (HRI) is 40 km away; Colombo Airport is 4.5 hrs via Southern Expressway.", "मट्टाला हवाई अड्डा (HRI) 40 किमी और कोलंबो एयरपोर्ट एक्सप्रेसवे से 4.5 घंटे दूर है।"),
                bus = LocalizedText("Express buses link Colombo, Galle, and Ella directly to Tissamaharama (Yala gateway).", "कोलंबो, गॉले और एला से तिस्सामहारामा (याला प्रवेश द्वार) तक सीधी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tissa Wewa Bird Sanctuary (20 km)", "तिस्सा वेवा पक्षी अभयारण्य (20 किमी)"),
                LocalizedText("Kataragama Sacred Temple (25 km)", "कतरागामा पावन मंदिर (25 किमी)"),
                LocalizedText("Bundala National Park (30 km)", "बुंदाला राष्ट्रीय उद्यान (30 किमी)")
            ),
            latitude = 6.3725,
            longitude = 81.5185,
            rating = 4.7,
            heroDrawable = R.drawable.img_wildlife_sanctuary_1797300951726,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Sri_Lankan_Leopard_Yala.jpg/1280px-Sri_Lankan_Leopard_Yala.jpg",
                    LocalizedText("Elusive Sri Lankan Leopard basking on granite rocks", "ग्रेनाइट चट्टानों पर विश्राम करता श्रीलंकाई तेंदुआ")
                ),
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9e/Elephants_in_Yala_National_Park.jpg/1280px-Elephants_in_Yala_National_Park.jpg",
                    LocalizedText("Wild elephant herd crossing coastal lagoons", "तटीय लैगून पार करता जंगली हाथियों का झुंड")
                )
            )
        ),
        TouristPlace(
            id = "lk_mirissa_beach",
            country = Country.SRI_LANKA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Mirissa Beach & Coconut Tree Hill", "मिरिस्सा बीच एवं कोकोनट ट्री हिल"),
            region = LocalizedText("Matara, Southern Sri Lanka", "मातारा, दक्षिणी श्रीलंका"),
            tagline = LocalizedText(
                "Golden surf cove, iconic palm headland & blue whale watching capital",
                "सुनहरी लहरें, प्रसिद्ध नारियल पहाड़ी और ब्लू व्हेल दर्शन का केंद्र"
            ),
            description = LocalizedText(
                "Curving along Sri Lanka's sun-drenched southern coast, Mirissa pairs warm turquoise surf breaks and beachside seafood cafés with dramatic views from Coconut Tree Hill and offshore blue whale expeditions.",
                "श्रीलंका के दक्षिणी तट पर स्थित मिरिस्सा बीच अपनी सुनहरी रेत, कोकोनट ट्री हिल के मनोरम सूर्यास्त, सर्फिंग और महासागर में ब्लू व्हेल देखने के रोमांचक सफर के लिए विश्व प्रसिद्ध है।"
            ),
            history = LocalizedText(
                "Long known as a thriving southern fishing harbor, Mirissa emerged as one of the world's premier marine wildlife destinations after researchers confirmed resident blue whale migration channels just offshore.",
                "सदियों से एक जीवंत दक्षिणी मछुआरा बंदरगाह रहा मिरिस्सा तट के पास ब्लू व्हेल के प्रवास मार्ग की खोज के बाद विश्व के शीर्ष समुद्री पर्यटन स्थलों में शुमार हो गया।"
            ),
            bestTimeToVisit = LocalizedText("November to April (Whale Watching & Calm Seas)", "नवंबर से अप्रैल (व्हेल दर्शन व शांत समुद्र)"),
            timings = LocalizedText("Open 24 Hours · Whale Boats Depart 6:30 AM", "24 घंटे खुला · व्हेल बोट प्रातः 6:30 बजे"),
            entryFee = LocalizedText("Free Beach Entry (Whale Watching ~USD 45–60)", "निःशुल्क प्रवेश (व्हेल टूर लगभग USD 45–60)"),
            howToReach = HowToReach(
                train = LocalizedText("Weligama Station (5 km) & Mirissa Station sit directly on the scenic Colombo–Matara rail line.", "वेलिगामा (5 किमी) और मिरिस्सा स्टेशन कोलंबो-मातारा तटीय रेल लाइन पर स्थित हैं।"),
                flight = LocalizedText("Colombo International Airport (CMB) is 180 km (~2.5 hrs via Southern Expressway).", "कोलंबो हवाई अड्डा (CMB) दक्षिणी एक्सप्रेसवे से लगभग 2.5 घंटे दूर है।"),
                bus = LocalizedText("Frequent coastal buses connect Galle Fort (35 km, 1 hr) and Matara directly to Mirissa.", "गॉले किले (35 किमी) और मातारा से हर कुछ मिनट में तटीय बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Coconut Tree Hill Viewpoint (1.2 km)", "कोकोनट ट्री हिल व्यूपॉइंट (1.2 किमी)"),
                LocalizedText("Secret Beach Cove (2.5 km)", "सीक्रेट बीच कोव (2.5 किमी)"),
                LocalizedText("Galle Dutch Fort UNESCO Site (35 km)", "गॉले डच फोर्ट यूनेस्को धरोहर (35 किमी)")
            ),
            latitude = 5.9483,
            longitude = 80.4716,
            rating = 4.8,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a3/Coconut_Tree_Hill_Mirissa.jpg/1280px-Coconut_Tree_Hill_Mirissa.jpg",
                    LocalizedText("Iconic red-cliff Coconut Tree Hill overlooking turquoise surf", "नीली लहरों के ऊपर प्रसिद्ध कोकोनट ट्री हिल")
                ),
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f9/Mirissa_Beach_Sri_Lanka.jpg/1280px-Mirissa_Beach_Sri_Lanka.jpg",
                    LocalizedText("Golden crescent cove of Mirissa at dusk", "संध्या के समय मिरिस्सा की सुनहरी खाड़ी")
                )
            )
        ),
        TouristPlace(
            id = "lk_ravana_falls",
            country = Country.SRI_LANKA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Ravana Falls", "रावण जलप्रपात"),
            region = LocalizedText("Ella, Badulla Highlands", "एला, बदुल्ला हाइलैंड्स"),
            tagline = LocalizedText(
                "Stepped 25-meter highland cascade steeped in Ramayana legend",
                "रामायण की लोकगाथाओं से जुड़ा एला की पहाड़ियों का भव्य सीढ़ीदार जलप्रपात"
            ),
            description = LocalizedText(
                "Tumbling down a concave stepped rock face inside the Ravana Ella Wildlife Sanctuary, this 25-meter cascade is one of Sri Lanka's widest and most accessible highland waterfalls surrounded by misty tea hills.",
                "रावण एला वन्यजीव अभयारण्य की हरी-भरी चाय पहाड़ियों के बीच 25 मीटर ऊँची सीढ़ीदार चट्टानों से गिरता रावण जलप्रपात श्रीलंका के सबसे चौड़े और आकर्षक झरनों में से एक है।"
            ),
            history = LocalizedText(
                "Named after King Ravana from the epic Ramayana, local legend states that the nearby Ravana Cave nestled in the cliffs above sheltered Goddess Sita during her stay in Lanka.",
                "महाकाव्य रामायण के राजा रावण के नाम पर इस जलप्रपात का नाम पड़ा। स्थानीय लोकमान्यता के अनुसार ऊपर की पहाड़ी में स्थित रावण गुफा का संबंध माता सीता के लंका प्रवास से है।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Lush Green & Full Flow)", "अक्टूबर से अप्रैल (हरियाली और भरपूर जल प्रवाह)"),
            timings = LocalizedText("Open 24 Hours (Best visited 7:00 AM – 5:30 PM)", "24 घंटे खुला (सुबह 7:00 – शाम 5:30 सर्वोत्तम)"),
            entryFee = LocalizedText("Free Roadside Viewpoint", "निःशुल्क दर्शनीय स्थल"),
            howToReach = HowToReach(
                train = LocalizedText("Ella Railway Station (6 km) sits on the world-famous scenic Kandy–Ella blue train route.", "एला रेलवे स्टेशन (6 किमी) विश्व प्रसिद्ध कैंडी-एला पर्वतीय रेल मार्ग पर स्थित है।"),
                flight = LocalizedText("Mattala Airport (HRI) is 85 km south; Colombo Airport (CMB) is ~5.5 hrs via highway.", "मट्टाला एयरपोर्ट (HRI) 85 किमी और कोलंबो एयरपोर्ट लगभग 5.5 घंटे दूर है।"),
                bus = LocalizedText("Located right on the Ella–Wellawaya Road, 10 minutes by tuk-tuk or bus from Ella town.", "एला शहर से वेल्लावाया रोड पर टुक-टुक या बस से मात्र 10 मिनट दूर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Nine Arches Bridge, Ella (7.5 km)", "नाइन आर्च ब्रिज, एला (7.5 किमी)"),
                LocalizedText("Little Adam's Peak (6.5 km)", "लिटिल एडम्स पीक (6.5 किमी)"),
                LocalizedText("Ravana Cave (4 km)", "रावण गुफा (4 किमी)")
            ),
            latitude = 6.8409,
            longitude = 81.0545,
            rating = 4.6,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bf/Ravana_Falls_Ella_Sri_Lanka.jpg/1280px-Ravana_Falls_Ella_Sri_Lanka.jpg",
                    LocalizedText("Cascading tiers of Ravana Falls amid highland cliffs", "ऊँची पहाड़ियों के बीच सीढ़ीदार रावण जलप्रपात")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0a/Nine_Arches_Bridge_Ella.jpg/1280px-Nine_Arches_Bridge_Ella.jpg",
                    LocalizedText("Nearby emerald tea hills of Ella", "एला की हरी-भरी चाय की पहाड़ियाँ")
                )
            )
        )
    )
}
