package com.example.data.catalog

import com.example.R
import com.example.data.model.Country
import com.example.data.model.GalleryItem
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaPlacesCatalog {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "in_taj_mahal",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Taj Mahal", "ताजमहल"),
            region = LocalizedText("Agra, Uttar Pradesh", "आगरा, उत्तर प्रदेश"),
            tagline = LocalizedText(
                "Ivory-white marble mausoleum on the banks of the Yamuna",
                "यमुना तट पर स्थित संगमरमर का अनुपम प्रेम स्मारक"
            ),
            description = LocalizedText(
                "One of the New Seven Wonders of the World and a UNESCO World Heritage Site, the Taj Mahal blends Persian, Mughal, and Indian architectural mastery in luminous Makrana marble inlaid with semi-precious stones.",
                "विश्व के सात अजूबों और यूनेस्को विश्व धरोहर में शामिल ताजमहल मकराना के सफेद संगमरमर से निर्मित मुगल, फारसी और भारतीय स्थापत्य कला का अद्वितीय संगम है।"
            ),
            history = LocalizedText(
                "Commissioned in 1632 by Mughal Emperor Shah Jahan in memory of his beloved wife Mumtaz Mahal, the monument took over 20 years and 20,000 artisans led by chief architect Ustad Ahmad Lahori to complete.",
                "मुगल सम्राट शाहजहाँ ने 1632 में अपनी बेगम मुमताज महल की स्मृति में इसका निर्माण प्रारंभ करवाया। मुख्य वास्तुकार उस्ताद अहमद लाहौरी के नेतृत्व में 20,000 कारीगरों ने लगभग 22 वर्षों में इसे पूर्ण किया।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            timings = LocalizedText("Sunrise to Sunset (Closed Friday)", "सूर्योदय से सूर्यास्त (शुक्रवार बंद)"),
            entryFee = LocalizedText("₹50 Indian · ₹1,100 Foreign (+₹200 Mausoleum)", "₹50 भारतीय · ₹1,100 विदेशी (+₹200 मुख्य गुंबद)"),
            howToReach = HowToReach(
                train = LocalizedText("Agra Cantt (AGC) is 6 km away; Gatimaan & Vande Bharat Express run daily from Delhi.", "आगरा कैंट (AGC) 6 किमी दूर है; दिल्ली से गतिमान और वंदे भारत एक्सप्रेस प्रतिदिन चलती हैं।"),
                flight = LocalizedText("Agra Airport (AGR) is 12 km away; Delhi IGI Airport is 3.5 hrs via Yamuna Expressway.", "आगरा हवाई अड्डा (AGR) 12 किमी दूर है; दिल्ली IGI एयरपोर्ट यमुना एक्सप्रेसवे से 3.5 घंटे दूर है।"),
                bus = LocalizedText("Frequent AC Volvo buses operate from Delhi ISBT Kashmere Gate, Jaipur, and Mathura.", "दिल्ली कश्मीरी गेट ISBT, जयपुर और मथुरा से नियमित एसी वोल्वो बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Agra Fort (2.5 km)", "आगरा किला (2.5 किमी)"),
                LocalizedText("Mehtab Bagh (7 km)", "मेहताब बाग (7 किमी)"),
                LocalizedText("Fatehpur Sikri (38 km)", "फतेहपुर सीकरी (38 किमी)")
            ),
            latitude = 27.1751,
            longitude = 78.0421,
            rating = 4.9,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1d/Taj_Mahal_%28Edited%29.jpeg/1280px-Taj_Mahal_%28Edited%29.jpeg",
                    LocalizedText("Sunrise reflection along the Charbagh pool", "चारबाग जलाशय में सूर्योदय का प्रतिबिंब")
                ),
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c8/Taj_Mahal_in_March_2004.jpg/1280px-Taj_Mahal_in_March_2004.jpg",
                    LocalizedText("Marble dome and four symmetrical minarets", "संगमरमर का गुंबद और चार सममित मीनारें")
                ),
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/6/67/Taj_Mahal_in_India_-_Kristian_Bertel.jpg/1280px-Taj_Mahal_in_India_-_Kristian_Bertel.jpg",
                    LocalizedText("Red sandstone archway framing the monument", "लाल बलुआ पत्थर के मेहराब से भव्य दृश्य")
                )
            )
        ),
        TouristPlace(
            id = "in_varanasi_ghats",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Varanasi Ghats & Kashi Vishwanath", "वाराणसी घाट एवं काशी विश्वनाथ"),
            region = LocalizedText("Varanasi, Uttar Pradesh", "वाराणसी, उत्तर प्रदेश"),
            tagline = LocalizedText(
                "Timeless sacred riverfront of Ganga Aarti and ancient temples",
                "गंगा आरती और प्राचीन मंदिरों की अविनाशी आध्यात्मिक नगरी"
            ),
            description = LocalizedText(
                "Stretching along the crescent curve of the holy River Ganga, Varanasi's 84 ghats come alive every dawn with boatmen and hymns, culminating in the mesmerizing evening Maha Aarti at Dashashwamedh Ghat.",
                "पावन गंगा नदी के अर्धचंद्राकार तट पर फैले काशी के 84 घाट प्रातःकालीन मंत्रोच्चार और नौका विहार से गुंजायमान रहते हैं, तथा संध्या समय दशाश्वमेध घाट की भव्य गंगा आरती अद्भुत आध्यात्मिक अनुभव देती है।"
            ),
            history = LocalizedText(
                "Among the world's oldest continuously inhabited cities, Kashi is revered in Vedic texts for over 3,000 years. The Kashi Vishwanath Jyotirlinga was rebuilt in 1780 by Rani Ahilyabai Holkar and revitalized with the modern Kashi Vishwanath Corridor.",
                "विश्व के सबसे प्राचीन जीवंत नगरों में से एक काशी का उल्लेख तीन हजार वर्षों से अधिक पुराने वैदिक ग्रंथों में मिलता है। काशी विश्वनाथ ज्योतिर्लिंग का पुनर्निर्माण 1780 में महारानी अहिल्याबाई होलकर ने कराया था।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            timings = LocalizedText("Open 24 Hours · Temple 3:00 AM – 11:00 PM", "24 घंटे खुला · मंदिर प्रातः 3:00 – रात्रि 11:00"),
            entryFee = LocalizedText("Free Entry (Sugam Darshan ₹300 optional)", "निःशुल्क प्रवेश (सुगम दर्शन ₹300 वैकल्पिक)"),
            howToReach = HowToReach(
                train = LocalizedText("Varanasi Junction (BSB) and Banaras (BSBS) connect directly to Delhi, Mumbai, Kolkata, and Bengaluru.", "वाराणसी जंक्शन (BSB) और बनारस स्टेशन देश के सभी प्रमुख शहरों से सीधे जुड़े हैं।"),
                flight = LocalizedText("Lal Bahadur Shastri International Airport (VNS) is 26 km from the ghats.", "लाल बहादुर शास्त्री अंतरराष्ट्रीय हवाई अड्डा (VNS) घाटों से 26 किमी दूर है।"),
                bus = LocalizedText("UPSRTC buses connect Varanasi with Prayagraj, Ayodhya, Lucknow, and Bodh Gaya.", "प्रयागराज, अयोध्या, लखनऊ और बोधगया से नियमित बस सेवा उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sarnath Buddhist Site (10 km)", "सारनाथ बौद्ध स्थल (10 किमी)"),
                LocalizedText("Assi Ghat Sunrise Aarti (3 km)", "अस्सी घाट सुबह-ए-बनारस (3 किमी)"),
                LocalizedText("Ramnagar Fort (14 km)", "रामनगर किला (14 किमी)")
            ),
            latitude = 25.3068,
            longitude = 83.0104,
            rating = 4.8,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/0/04/Ahilya_Ghat_by_the_Ganges%2C_Varanasi.jpg/1280px-Ahilya_Ghat_by_the_Ganges%2C_Varanasi.jpg",
                    LocalizedText("Morning light across Varanasi's historic river ghats", "वाराणसी के ऐतिहासिक गंगा घाटों पर प्रातःकालीन प्रकाश")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/39/Ganga_Aarti_at_Dashashwamedh_Ghat%2C_Varanasi.jpg/1280px-Ganga_Aarti_at_Dashashwamedh_Ghat%2C_Varanasi.jpg",
                    LocalizedText("Evening Ganga Aarti lamps at Dashashwamedh Ghat", "दशाश्वमेध घाट पर संध्या गंगा आरती के दीप")
                )
            )
        ),
        TouristPlace(
            id = "in_jim_corbett",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Jim Corbett National Park", "जिम कॉर्बेट राष्ट्रीय उद्यान"),
            region = LocalizedText("Nainital, Uttarakhand", "नैनीताल, उत्तराखंड"),
            tagline = LocalizedText(
                "India's oldest national park and premier Bengal tiger reserve",
                "भारत का प्रथम राष्ट्रीय उद्यान और प्रसिद्ध बाघ अभयारण्य"
            ),
            description = LocalizedText(
                "Nestled in the Himalayan foothills along the Ramganga River, Jim Corbett protects lush sal forests, golden grasslands, and rich wildlife including Royal Bengal Tigers, Asian elephants, gharials, and over 600 bird species.",
                "हिमालय की तलहटी और रामगंगा नदी के किनारे स्थित जिम कॉर्बेट उद्यान घने साल वनों, घास के मैदानों और रॉयल बंगाल टाइगर, एशियाई हाथी व 600 से अधिक पक्षी प्रजातियों का घर है।"
            ),
            history = LocalizedText(
                "Established in 1936 as Hailey National Park—the first national park in mainland Asia—it was later renamed in honor of legendary conservationist and hunter-turned-naturalist Jim Corbett, and launched Project Tiger in 1973.",
                "1936 में हैली नेशनल पार्क के रूप में स्थापित यह एशिया का पहला राष्ट्रीय उद्यान था। बाद में इसे प्रसिद्ध वन्यजीव प्रेमी जिम कॉर्बेट का नाम दिया गया और 1973 में यहीं से 'प्रोजेक्ट टाइगर' की शुरुआत हुई।"
            ),
            bestTimeToVisit = LocalizedText("November to June", "नवंबर से जून"),
            timings = LocalizedText("Morning Safari 6:00 AM – 9:30 AM · Evening 2:00 PM – 6:00 PM", "सुबह सफारी 6:00–9:30 · शाम 2:00–6:00"),
            entryFee = LocalizedText("Jeep Safari from ₹4,500 per vehicle (Permit required)", "जीप सफारी ₹4,500 प्रति वाहन से प्रारंभ (परमिट अनिवार्य)"),
            howToReach = HowToReach(
                train = LocalizedText("Ramnagar Railway Station (RMR) is 12 km from park gates, connected directly to Old Delhi.", "रामनगर रेलवे स्टेशन (RMR) उद्यान के द्वार से 12 किमी दूर है और दिल्ली से सीधे जुड़ा है।"),
                flight = LocalizedText("Pantnagar Airport (PGH) is 80 km away; Dehradun Airport is 150 km.", "पंतनगर हवाई अड्डा (PGH) 80 किमी तथा देहरादून एयरपोर्ट 150 किमी दूर है।"),
                bus = LocalizedText("Regular buses and taxis operate from Delhi (245 km, ~5.5 hrs), Haldwani, and Nainital.", "दिल्ली (245 किमी), हल्द्वानी और नैनीताल से नियमित बस व टैक्सी सेवा उपलब्ध है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Garjiya Devi Temple (14 km)", "गर्जिया देवी मंदिर (14 किमी)"),
                LocalizedText("Corbett Waterfall (25 km)", "कॉर्बेट जलप्रपात (25 किमी)"),
                LocalizedText("Nainital Lake (65 km)", "नैनीताल झील (65 किमी)")
            ),
            latitude = 29.5300,
            longitude = 78.7747,
            rating = 4.7,
            heroDrawable = R.drawable.img_wildlife_sanctuary_1797300951726,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/7/78/Bengal_Tiger_in_Jim_Corbett_National_Park.jpg/1280px-Bengal_Tiger_in_Jim_Corbett_National_Park.jpg",
                    LocalizedText("Royal Bengal Tiger walking through Dhikala sal trails", "ढिकाला के साल वन में विचरण करता रॉयल बंगाल टाइगर")
                ),
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/5/53/Corbett_landscape.jpg/1280px-Corbett_landscape.jpg",
                    LocalizedText("Ramganga river valley at misty dawn", "धुंध भरी सुबह में रामगंगा नदी घाटी")
                )
            )
        ),
        TouristPlace(
            id = "in_kaziranga",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Kaziranga National Park", "काजीरंगा राष्ट्रीय उद्यान"),
            region = LocalizedText("Golaghat & Nagaon, Assam", "गोलाघाट व नगांव, असम"),
            tagline = LocalizedText(
                "UNESCO floodplain sanctuary of the Great Indian One-Horned Rhinoceros",
                "एक सींग वाले भारतीय गैंडे का विश्व प्रसिद्ध यूनेस्को अभयारण्य"
            ),
            description = LocalizedText(
                "Spanning vast elephant-grass meadows and wetlands along the Brahmaputra River, Kaziranga shelters over two-thirds of the world's great one-horned rhinoceroses alongside wild water buffalo, swamp deer, and tigers.",
                "ब्रह्मपुत्र नदी के उपजाऊ मैदानों और दलदली घास के मैदानों में फैला काजीरंगा विश्व की दो-तिहाई से अधिक एक सींग वाले गैंडों की आबादी, जंगली भैंसों और बाघों का सुरक्षित आवास है।"
            ),
            history = LocalizedText(
                "Proposed as a reserve forest in 1905 by Mary Curzon to save the endangered rhinoceros, Kaziranga became a National Park in 1974 and was inscribed as a UNESCO World Heritage Site in 1985.",
                "विलुप्तप्राय गैंडों के संरक्षण हेतु 1905 में मैरी कर्जन की पहल पर इसे आरक्षित वन घोषित किया गया। 1974 में यह राष्ट्रीय उद्यान बना और 1985 में यूनेस्को विश्व धरोहर में शामिल हुआ।"
            ),
            bestTimeToVisit = LocalizedText("November to April", "नवंबर से अप्रैल"),
            timings = LocalizedText("Elephant Safari 5:30 AM · Jeep Safari 7:30 AM – 4:00 PM", "हाथी सफारी सुबह 5:30 · जीप सफारी 7:30 – 4:00"),
            entryFee = LocalizedText("₹100 Entry + Safari ₹2,500–₹4,000", "₹100 प्रवेश + सफारी ₹2,500–₹4,000"),
            howToReach = HowToReach(
                train = LocalizedText("Furkating Junction (FKG) is 75 km away; Guwahati Station connects nationwide.", "फुरकाटिंग जंक्शन (FKG) 75 किमी दूर है; गुवाहाटी स्टेशन देश भर से जुड़ा है।"),
                flight = LocalizedText("Jorhat Airport (JRH) is 97 km away; Guwahati International Airport (GAU) is 217 km.", "जोरहाट हवाई अड्डा (JRH) 97 किमी और गुवाहाटी एयरपोर्ट 217 किमी दूर है।"),
                bus = LocalizedText("ASTC deluxe buses run frequently along NH-37 from Guwahati (4.5 hrs) to Kohora.", "गुवाहाटी से कोहोरा गेट तक NH-37 पर नियमित ASTC डीलक्स बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kaziranga Orchid Park (3 km)", "काजीरंगा ऑर्किड पार्क (3 किमी)"),
                LocalizedText("Hathikuli Tea Estate (5 km)", "हाथीकुली चाय बागान (5 किमी)"),
                LocalizedText("Majuli River Island (115 km)", "माजुली नदी द्वीप (115 किमी)")
            ),
            latitude = 26.5775,
            longitude = 93.1711,
            rating = 4.8,
            heroDrawable = R.drawable.img_wildlife_sanctuary_1797300951726,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Indian_Rhino_at_Kaziranga.jpg/1280px-Indian_Rhino_at_Kaziranga.jpg",
                    LocalizedText("Great One-Horned Rhinoceros grazing in tall grasslands", "ऊँची घास के मैदान में चरता एक सींग वाला गैंडा")
                ),
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/f/fe/Kaziranga_National_Park_Assam.jpg/1280px-Kaziranga_National_Park_Assam.jpg",
                    LocalizedText("Misty Brahmaputra wetlands of Central Range", "सेंट्रल रेंज की धुंध भरी आर्द्रभूमि")
                )
            )
        ),
        TouristPlace(
            id = "in_manali",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Manali & Solang Valley", "मनाली और सोलंग घाटी"),
            region = LocalizedText("Kullu, Himachal Pradesh", "कुल्लू, हिमाचल प्रदेश"),
            tagline = LocalizedText(
                "Cedar-scented Himalayan valley of snow peaks, cafés, and adventure",
                "देवदार वनों, बर्फीली चोटियों और रोमांच से भरी हिमालयी घाटी"
            ),
            description = LocalizedText(
                "Perched at 2,050 meters along the roaring Beas River, Manali pairs centuries-old wooden temples and apple orchards with thrilling paragliding, skiing in Solang Valley, and scenic drives through Atal Tunnel to Lahaul.",
                "ब्यास नदी के किनारे 2,050 मीटर की ऊँचाई पर स्थित मनाली प्राचीन काष्ठ मंदिरों, सेब के बागानों, सोलंग घाटी में पैराग्लाइडिंग व स्कीइंग और अटल टनल की रोमांचक यात्रा के लिए विश्व प्रसिद्ध है।"
            ),
            history = LocalizedText(
                "Named 'Manu-Alaya' (Abode of Sage Manu), local legend holds that the ancient lawgiver Manu stepped off his ark here to recreate human life after the great flood. It later thrived as a trade link between Kullu and Ladakh.",
                "महर्षि मनु के नाम पर 'मनु-आलय' कहलाने वाली इस नगरी के बारे में मान्यता है कि महाप्रलय के बाद मनु ने यहीं सृष्टि का पुनः आरंभ किया था। ऐतिहासिक रूप से यह कुल्लू और लद्दाख का व्यापारिक मार्ग रहा।"
            ),
            bestTimeToVisit = LocalizedText("March to June & December to February", "मार्च से जून और दिसंबर से फरवरी"),
            timings = LocalizedText("Open All Day · Hadimba Temple 8:00 AM – 6:00 PM", "पूरे दिन खुला · हिडिंबा मंदिर सुबह 8:00 – शाम 6:00"),
            entryFee = LocalizedText("Free Town Entry (Adventure activities vary)", "निःशुल्क प्रवेश (रोमांचक खेलों का शुल्क अलग)"),
            howToReach = HowToReach(
                train = LocalizedText("Joginder Nagar (165 km) and Chandigarh (310 km) are the nearest major railheads.", "जोगिंदर नगर (165 किमी) और चंडीगढ़ (310 किमी) निकटतम प्रमुख रेलवे स्टेशन हैं।"),
                flight = LocalizedText("Kullu–Manali Airport at Bhuntar (KUU) is 50 km south along the Beas valley.", "भुंतर स्थित कुल्लू-मनाली हवाई अड्डा (KUU) 50 किमी दूर है।"),
                bus = LocalizedText("Overnight HRTC & private Volvo sleepers depart daily from Delhi (530 km) and Chandigarh.", "दिल्ली (530 किमी) और चंडीगढ़ से प्रतिदिन रात्रिकालीन एसी वोल्वो बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Hadimba Devi Temple (2 km)", "हिडिंबा देवी मंदिर (2 किमी)"),
                LocalizedText("Solang Valley (13 km)", "सोलंग घाटी (13 किमी)"),
                LocalizedText("Atal Tunnel & Sissu (38 km)", "अटल टनल व सिस्सू (38 किमी)")
            ),
            latitude = 32.2432,
            longitude = 77.1892,
            rating = 4.8,
            heroDrawable = R.drawable.img_himalaya_valley_1797300951014,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/0/03/Manali_City.jpg/1280px-Manali_City.jpg",
                    LocalizedText("Snow-draped Pir Panjal ridges framing Manali", "पीर पंजाल की बर्फीली पहाड़ियों से घिरी मनाली")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/8/86/Solang_Valley_Manali.jpg/1280px-Solang_Valley_Manali.jpg",
                    LocalizedText("Alpine meadows and mountain trails of Solang Valley", "सोलंग घाटी के हरे-भरे मैदान और पर्वतीय मार्ग")
                )
            )
        ),
        TouristPlace(
            id = "in_darjeeling",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Darjeeling", "दार्जिलिंग"),
            region = LocalizedText("West Bengal", "पश्चिम बंगाल"),
            tagline = LocalizedText(
                "Queen of the Hills famed for Kanchenjunga sunrises, tea gardens & Toy Train",
                "कंचनजंगा सूर्योदय, चाय बागानों और टॉय ट्रेन के लिए प्रसिद्ध 'पहाड़ों की रानी'"
            ),
            description = LocalizedText(
                "Perched along a misty Himalayan ridge overlooking Mount Kanchenjunga, Darjeeling delights travelers with aromatic tea estates, serene Buddhist monasteries, vibrant Mall Road strolls, and the UNESCO-listed Darjeeling Himalayan Railway.",
                "कंचनजंगा की भव्य चोटियों के सामने बसे दार्जिलिंग में सुगंधित चाय बागान, शांत बौद्ध मठ, मॉल रोड की रौनक और यूनेस्को विश्व धरोहर दार्जिलिंग हिमालयन रेलवे (टॉय ट्रेन) यात्रियों का मन मोह लेती है।"
            ),
            history = LocalizedText(
                "Originally part of the Kingdom of Sikkim, Darjeeling was developed as a summer sanatorium in the 1830s. Tea cultivation flourished in the 1850s, and the iconic narrow-gauge Toy Train opened in 1881.",
                "मूल रूप से सिक्किम साम्राज्य का हिस्सा रहे दार्जिलिंग को 1830 के दशक में पहाड़ी स्वास्थ्य केंद्र के रूप में विकसित किया गया। 1850 में चाय बागान शुरू हुए और 1881 में ऐतिहासिक टॉय ट्रेन चली।"
            ),
            bestTimeToVisit = LocalizedText("March to May & October to December", "मार्च से मई और अक्टूबर से दिसंबर"),
            timings = LocalizedText("Tiger Hill Sunrise 4:00 AM · Toy Train Joy Ride 8:00 AM – 4:00 PM", "टाइगर हिल सूर्योदय 4:00 AM · टॉय ट्रेन सुबह 8:00 – शाम 4:00"),
            entryFee = LocalizedText("Free Town Entry · Toy Train Joy Ride ₹1,000–₹1,500", "निःशुल्क प्रवेश · टॉय ट्रेन जॉय राइड ₹1,000–₹1,500"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri (NJP) is 72 km away; connect via Toy Train or scenic 3-hr hill taxi.", "न्यू जलपाईगुड़ी (NJP) 72 किमी दूर है; वहाँ से टॉय ट्रेन या टैक्सी से 3 घंटे में पहुँचें।"),
                flight = LocalizedText("Bagdogra International Airport (IXB) is 70 km away with flights from Delhi, Kolkata, and Mumbai.", "बागडोगरा हवाई अड्डा (IXB) 70 किमी दूर है जहाँ प्रमुख शहरों से सीधी उड़ानें हैं।"),
                bus = LocalizedText("NBSTC buses and shared jeeps run hourly from Siliguri Tenzing Norgay Bus Terminus.", "सिलीगुड़ी तेनजिंग नोर्गे बस टर्मिनस से हर घंटे बसें और जीप उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tiger Hill Sunrise Point (11 km)", "टाइगर हिल सूर्योदय बिंदु (11 किमी)"),
                LocalizedText("Batasia Loop & War Memorial (5 km)", "बतासिया लूप व युद्ध स्मारक (5 किमी)"),
                LocalizedText("Happy Valley Tea Estate (3 km)", "हैप्पी वैली टी एस्टेट (3 किमी)")
            ),
            latitude = 27.0410,
            longitude = 88.2663,
            rating = 4.7,
            heroDrawable = R.drawable.img_himalaya_valley_1797300951014,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/5/57/Kanchenjunga_from_Darjeeling.jpg/1280px-Kanchenjunga_from_Darjeeling.jpg",
                    LocalizedText("Golden sunrise illuminating Mount Kanchenjunga", "सूर्योदय की सुनहरी किरणों में चमकता कंचनजंगा शिखर")
                ),
                GalleryItem(
                    R.drawable.img_himalaya_valley_1797300951014,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/18/Darjeeling_Himalayan_Railway_steam_locomotive.jpg/1280px-Darjeeling_Himalayan_Railway_steam_locomotive.jpg",
                    LocalizedText("UNESCO Darjeeling Himalayan Railway steam train", "यूनेस्को धरोहर दार्जिलिंग हिमालयन रेलवे")
                )
            )
        ),
        TouristPlace(
            id = "in_radhanagar_beach",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Radhanagar Beach", "राधानगर समुद्र तट"),
            region = LocalizedText("Havelock Island, Andaman", "हैवलॉक द्वीप, अंडमान"),
            tagline = LocalizedText(
                "Blue Flag powdery white sands framed by emerald rainforest",
                "नीले-हरे समुद्र और वर्षावन से घिरा एशिया का सर्वश्रेष्ठ सफेद रेत तट"
            ),
            description = LocalizedText(
                "Frequently ranked among Asia's finest beaches, Radhanagar (Beach No. 7) on Swaraj Dweep dazzles with crystal-clear turquoise waves, flour-soft white sand, dramatic sunset skies, and zero commercial clutter.",
                "स्वराज द्वीप (हैवलॉक) पर स्थित ब्लू फ्लैग प्रमाणित राधानगर बीच अपनी मखमली सफेद रेत, क्रिस्टल जैसे नीले-हरे पानी और मंत्रमुग्ध कर देने वाले सूर्यास्त के लिए एशिया के शीर्ष तटों में गिना जाता है।"
            ),
            history = LocalizedText(
                "Celebrated globally after Time Magazine named it 'Best Beach in Asia' in 2004, Swaraj Dweep was renamed in 2018 to honor Netaji Subhas Chandra Bose's historic visit to the Andaman Islands.",
                "2004 में टाइम मैगज़ीन द्वारा एशिया का सर्वश्रेष्ठ समुद्र तट घोषित किए जाने के बाद यह विश्व प्रसिद्ध हुआ। 2018 में नेताजी सुभाष चंद्र बोस के सम्मान में इस द्वीप का नाम स्वराज द्वीप रखा गया।"
            ),
            bestTimeToVisit = LocalizedText("November to May", "नवंबर से मई"),
            timings = LocalizedText("Sunrise to 5:30 PM (Swimming closes after sunset)", "सूर्योदय से शाम 5:30 बजे तक (सूर्यास्त के बाद तैराकी बंद)"),
            entryFee = LocalizedText("Free Beach Entry (Ferry from Port Blair ₹1,200+)", "निःशुल्क प्रवेश (पोर्ट ब्लेयर से फेरी ₹1,200+)"),
            howToReach = HowToReach(
                train = LocalizedText("No direct rail link to Andaman Islands; travel via Chennai or Kolkata ports/airports.", "अंडमान द्वीपों के लिए रेल संपर्क नहीं है; चेन्नई या कोलकाता से उड़ान या जहाज लें।"),
                flight = LocalizedText("Fly to Veer Savarkar Airport, Port Blair (IXZ), then take a 90-min catamaran ferry to Havelock.", "पोर्ट ब्लेयर (IXZ) हवाई अड्डे से उतरकर 90 मिनट की फेरी द्वारा हैवलॉक द्वीप पहुँचें।"),
                bus = LocalizedText("Local buses, auto-rickshaws, and rented scooters reach Radhanagar 12 km from Havelock Jetty.", "हैवलॉक जेटी से 12 किमी दूर राधानगर तक लोकल बस, ऑटो और स्कूटर आसानी से मिलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Elephant Beach Snorkeling (8 km)", "एलिफेंट बीच स्नॉर्कलिंग (8 किमी)"),
                LocalizedText("Kalapathar Beach (16 km)", "कालापत्थर बीच (16 किमी)"),
                LocalizedText("Neil Island Natural Bridge (Ferry)", "नील द्वीप प्राकृतिक पुल (फेरी)")
            ),
            latitude = 11.9844,
            longitude = 92.9508,
            rating = 4.9,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/10/Radhanagar_Beach_Havelock.jpg/1280px-Radhanagar_Beach_Havelock.jpg",
                    LocalizedText("Turquoise Andaman Sea lapping powdery white shores", "सफेद रेत के तट पर टकराती अंडमान सागर की नीली लहरें")
                ),
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a7/Radhanagar_Beach_Sunset.jpg/1280px-Radhanagar_Beach_Sunset.jpg",
                    LocalizedText("Golden twilight horizon over Swaraj Dweep", "स्वराज द्वीप के क्षितिज पर सुनहरी संध्या")
                )
            )
        ),
        TouristPlace(
            id = "in_palolem_beach",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Palolem Beach", "पालोलेम बीच"),
            region = LocalizedText("Canacona, South Goa", "काणकोण, दक्षिण गोवा"),
            tagline = LocalizedText(
                "Crescent palm-fringed bay famed for calm turquoise waters & kayaking",
                "नारियल के पेड़ों से घिरी शांत अर्धचंद्राकार खाड़ी और कयाकिंग स्वर्ग"
            ),
            description = LocalizedText(
                "Curving gently between rocky headlands in South Goa, Palolem is loved for its calm swimmable waters, colorful eco-huts, sunrise dolphin cruises, and tranquil vibe far from North Goa's crowds.",
                "दक्षिण गोवा की हरी पहाड़ियों के बीच स्थित पालोलेम बीच अपने शांत सुरक्षित पानी, रंगीन बीच कॉटेज, डॉल्फिन बोट राइड और सुकून भरे वातावरण के लिए सैलानियों की पहली पसंद है।"
            ),
            history = LocalizedText(
                "Once a quiet traditional Konkani fishing hamlet, Palolem blossomed in the 1990s into one of India's most celebrated eco-conscious beaches while preserving its rustic coastal charm.",
                "कभी एक शांत पारंपरिक कोंकणी मछुआरा गाँव रहा पालोलेम 1990 के दशक में अपनी प्राकृतिक सुंदरता और पर्यावरण-अनुकूल आतिथ्य के कारण विश्व प्रसिद्ध समुद्र तट बन गया।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            timings = LocalizedText("Open 24 Hours · Boat Tours 7:00 AM – 5:30 PM", "24 घंटे खुला · बोट टूर सुबह 7:00 – शाम 5:30"),
            entryFee = LocalizedText("Free Entry (Kayak rentals ~₹300/hr)", "निःशुल्क प्रवेश (कयाक किराया लगभग ₹300/घंटा)"),
            howToReach = HowToReach(
                train = LocalizedText("Canacona Station (CNO) is 3 km away; Madgaon Junction (MAO) is 38 km north.", "काणकोण स्टेशन (CNO) मात्र 3 किमी और मडगांव जंक्शन (MAO) 38 किमी दूर है।"),
                flight = LocalizedText("Goa Dabolim Airport (GOI) is 61 km away (~1.5 hrs drive).", "गोवा डाबोलिम एयरपोर्ट (GOI) 61 किमी (लगभग 1.5 घंटे) दूर है।"),
                bus = LocalizedText("Kadamba buses run regularly from Margao and Panaji to Chaudi (Canacona).", "मडगांव और पणजी से कदंबा बसें नियमित रूप से काणकोण तक चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Butterfly Beach Cove (Boat 20 min)", "बटरफ्लाई बीच (नाव से 20 मिनट)"),
                LocalizedText("Cabo de Rama Fort (24 km)", "काबो डी रामा किला (24 किमी)"),
                LocalizedText("Cotigao Wildlife Sanctuary (12 km)", "कोटीगांव वन्यजीव अभयारण्य (12 किमी)")
            ),
            latitude = 15.0100,
            longitude = 74.0232,
            rating = 4.7,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c8/Palolem_Beach%2C_Goa.jpg/1280px-Palolem_Beach%2C_Goa.jpg",
                    LocalizedText("Palm-lined crescent bay of Palolem", "नारियल के पेड़ों से सजी पालोलेम की अर्धचंद्राकार खाड़ी")
                ),
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/31/Palolem_beach_sunset.jpg/1280px-Palolem_beach_sunset.jpg",
                    LocalizedText("Fishing boats silhouetted at Goan sunset", "गोवा के सूर्यास्त में रंगी मछुआरों की नावें")
                )
            )
        ),
        TouristPlace(
            id = "in_jog_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Jog Falls", "जोग जलप्रपात"),
            region = LocalizedText("Shivamogga, Karnataka", "शिवमोग्गा, कर्नाटक"),
            tagline = LocalizedText(
                "Four-stream 253-meter thunderous plunge in the Western Ghats",
                "पश्चिमी घाट में 253 मीटर की ऊँचाई से गिरता भव्य चार-धारा जलप्रपात"
            ),
            description = LocalizedText(
                "Created by the Sharavathi River tumbling 253 meters down a sheer granite chasm, Jog Falls splits into four dramatic cascades named Raja, Rani, Roarer, and Rocket amidst mist-cloaked Western Ghats rainforests.",
                "शरावती नदी द्वारा 253 मीटर की ऊँचाई से गिरकर निर्मित जोग जलप्रपात राजा, रानी, रोरर और रॉकेट नामक चार विशाल धाराओं में विभक्त होकर पश्चिमी घाट के हरे जंगलों में अद्भुत दृश्य रचता है।"
            ),
            history = LocalizedText(
                "Known locally as Gerusoppa Falls, its waters have powered the Mahatma Gandhi Hydroelectric Project since 1948, making it both an engineering landmark and Karnataka's most iconic monsoon wonder.",
                "स्थानीय रूप से गेरुसोप्पा जलप्रपात के नाम से प्रसिद्ध इस झरने पर 1948 से महात्मा गांधी जलविद्युत परियोजना संचालित है, जो इसे कर्नाटक का प्रमुख प्राकृतिक और ऐतिहासिक गौरव बनाती है।"
            ),
            bestTimeToVisit = LocalizedText("July to November (Monsoon & Post-Monsoon)", "जुलाई से नवंबर (मानसून एवं पश्चात)"),
            timings = LocalizedText("6:00 AM – 8:30 PM (Evening Light Show)", "प्रातः 6:00 – रात्रि 8:30 (संध्या लाइट शो)"),
            entryFee = LocalizedText("₹20 Adult · ₹10 Child", "₹20 वयस्क · ₹10 बच्चा"),
            howToReach = HowToReach(
                train = LocalizedText("Talguppa Station (TLGP) is just 15 km away with direct trains from Bengaluru and Mysuru.", "तालगुप्पा स्टेशन (TLGP) मात्र 15 किमी दूर है, जहाँ बेंगलुरु और मैसूर से सीधी ट्रेनें आती हैं।"),
                flight = LocalizedText("Shivamogga Airport (RQY) is 105 km away; Hubballi and Mangaluru are ~160–200 km.", "शिवमोग्गा हवाई अड्डा (RQY) 105 किमी तथा मंगलुरु एयरपोर्ट 200 किमी दूर है।"),
                bus = LocalizedText("KSRTC buses run frequently from Bengaluru (400 km), Sagara (30 km), and Shivamogga.", "बेंगलुरु, सागरा (30 किमी) और शिवमोग्गा से नियमित KSRTC बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Linganamakki Dam (6 km)", "लिंगनमक्की बांध (6 किमी)"),
                LocalizedText("Honnemaradu Reservoir (24 km)", "होन्नेमराडु जलाशय (24 किमी)"),
                LocalizedText("Murudeshwar Temple & Beach (90 km)", "मुरुदेश्वर मंदिर व तट (90 किमी)")
            ),
            latitude = 14.2294,
            longitude = 74.8125,
            rating = 4.7,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/18/Jog_Falls_05092016.jpg/1280px-Jog_Falls_05092016.jpg",
                    LocalizedText("Full monsoon roar of Raja, Rani, Roarer & Rocket", "मानसून में पूरी भव्यता के साथ गिरती चारों धाराएँ")
                ),
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c3/Jog_Falls_Karnataka.jpg/1280px-Jog_Falls_Karnataka.jpg",
                    LocalizedText("Misty Sharavathi gorge viewpoint", "धुंध से ढकी शरावती घाटी का विहंगम दृश्य")
                )
            )
        ),
        TouristPlace(
            id = "in_dudhsagar_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Dudhsagar Falls", "दूधसागर जलप्रपात"),
            region = LocalizedText("Mollem, Goa–Karnataka Border", "मोलेम, गोवा-कर्नाटक सीमा"),
            tagline = LocalizedText(
                "Four-tiered 'Sea of Milk' cascading 310 meters past an iconic railway bridge",
                "रेलवे पुल के पास 310 मीटर से गिरता दूध जैसा श्वेत चार-स्तरीय जलप्रपात"
            ),
            description = LocalizedText(
                "Set inside Bhagwan Mahaveer Wildlife Sanctuary, Dudhsagar plunges 310 meters in a frothy white torrent resembling a 'Sea of Milk', framed by dense jungle cliffs and a dramatic arched railway viaduct.",
                "भगवान महावीर वन्यजीव अभयारण्य के भीतर स्थित दूधसागर जलप्रपात 310 मीटर की ऊँचाई से दूध की धारा समान गिरता है। इसके सामने से गुजरता ऐतिहासिक रेलवे पुल इसका सौंदर्य और बढ़ा देता है।"
            ),
            history = LocalizedText(
                "Local folklore tells of a princess who poured sweetened milk down the cliffside to form a modest veil, inspiring the name 'Dudhsagar'. The adjacent Portuguese-era rail line was carved through the Braganza Ghats in the 1880s.",
                "लोककथा के अनुसार एक राजकुमारी द्वारा पहाड़ी से दूध बहाए जाने के कारण इसका नाम 'दूधसागर' पड़ा। इसके पास से गुजरने वाला ऐतिहासिक रेल मार्ग 1880 के दशक में ब्रैगेंज़ा घाट में बनाया गया था।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Jeep Safari Open)", "अक्टूबर से मार्च (जीप सफारी खुली)"),
            timings = LocalizedText("7:00 AM – 4:00 PM (Sanctuary Jeep Safari)", "सुबह 7:00 – शाम 4:00 (अभयारण्य जीप सफारी)"),
            entryFee = LocalizedText("₹100 Forest Entry + Shared 4x4 Jeep ~₹600/person", "₹100 वन प्रवेश + शेयर्ड 4x4 जीप लगभग ₹600 प्रति व्यक्ति"),
            howToReach = HowToReach(
                train = LocalizedText("Kulem (QLM) is the base station (11 km jeep track); Castle Rock lies on the upper ridge.", "कुलेम (QLM) आधार स्टेशन है जहाँ से 11 किमी जीप सफारी चलती है।"),
                flight = LocalizedText("Goa Dabolim Airport (GOI) is 68 km away (~2 hrs drive to Kulem).", "गोवा डाबोलिम एयरपोर्ट (GOI) कुलेम से 68 किमी (लगभग 2 घंटे) दूर है।"),
                bus = LocalizedText("Buses from Panaji and Margao reach Mollem and Kulem regularly.", "पणजी और मडगांव से मोलेम व कुलेम तक नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tambdi Surla 12th-Century Temple (22 km)", "तांबडी सुरला 12वीं सदी का शिव मंदिर (22 किमी)"),
                LocalizedText("Bhagwan Mahaveer Sanctuary (8 km)", "भगवान महावीर अभयारण्य (8 किमी)"),
                LocalizedText("Sahakari Spice Farm (32 km)", "सहकारी स्पाइस फार्म (32 किमी)")
            ),
            latitude = 15.3144,
            longitude = 74.3143,
            rating = 4.8,
            heroDrawable = R.drawable.img_coastal_waterfall_1797300951905,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_coastal_waterfall_1797300951905,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2c/Dudhsagar_Falls_tripled.jpg/1280px-Dudhsagar_Falls_tripled.jpg",
                    LocalizedText("White cascades thundering beneath the Braganza Ghat bridge", "ब्रैगेंज़ा घाट पुल के नीचे गरजती दूधिया जलधाराएँ")
                ),
                GalleryItem(
                    R.drawable.img_wildlife_sanctuary_1797300951726,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/Dudhsagar_waterfalls.jpg/1280px-Dudhsagar_waterfalls.jpg",
                    LocalizedText("Emerald natural plunge pool inside Mollem forest", "मोलेम जंगल के मध्य प्राकृतिक नीला जलाशय")
                )
            )
        ),
        TouristPlace(
            id = "in_national_museum_delhi",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("National Museum, New Delhi", "राष्ट्रीय संग्रहालय, नई दिल्ली"),
            region = LocalizedText("Janpath, New Delhi", "जनपथ, नई दिल्ली"),
            tagline = LocalizedText(
                "5,000 years of Indian civilization from Harappa to Chola bronzes",
                "हड़प्पा से चोल कांस्य कला तक 5,000 वर्षों की भारतीय सभ्यता का खजाना"
            ),
            description = LocalizedText(
                "Housing over 200,000 artworks spanning five millennia, the National Museum showcases the Harappan Dancing Girl, sacred Buddha relics, Mauryan sculptures, exquisite Mughal miniatures, and Central Asian Silk Road treasures.",
                "पाँच हजार वर्षों की 2 लाख से अधिक कलाकृतियों से समृद्ध राष्ट्रीय संग्रहालय में हड़प्पा की प्रसिद्ध 'नर्तकी', भगवान बुद्ध के पवित्र अस्थि-अवशेष, मौर्य शिल्प, चोल कांस्य मूर्तियाँ और मुगल लघुचित्र प्रदर्शित हैं।"
            ),
            history = LocalizedText(
                "Conceived after the 1947–48 Exhibition of Indian Art in London, the museum was inaugurated in Rashtrapati Bhavan in 1949 before moving to its stately Janpath building in 1960.",
                "1947-48 में लंदन में आयोजित भारतीय कला प्रदर्शनी से प्रेरित होकर 1949 में राष्ट्रपति भवन में इसकी स्थापना हुई और 1960 में यह जनपथ स्थित वर्तमान भव्य भवन में स्थानांतरित हुआ।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Air-conditioned)", "वर्ष भर (पूर्णतः वातानुकूलित)"),
            timings = LocalizedText("10:00 AM – 6:00 PM (Closed Mondays & National Holidays)", "प्रातः 10:00 – सायं 6:00 (सोमवार बंद)"),
            entryFee = LocalizedText("₹20 Indian · ₹650 Foreign (Free for Students)", "₹20 भारतीय · ₹650 विदेशी (विद्यार्थियों हेतु निःशुल्क)"),
            howToReach = HowToReach(
                train = LocalizedText("New Delhi Railway Station (NDLS) is 4.5 km away; Central Secretariat Metro is 700 m.", "नई दिल्ली रेलवे स्टेशन (NDLS) 4.5 किमी और केंद्रीय सचिवालय मेट्रो 700 मीटर दूर है।"),
                flight = LocalizedText("Indira Gandhi International Airport (DEL) is 15 km away via Airport Express Metro.", "इंदिरा गांधी अंतरराष्ट्रीय हवाई अड्डा (DEL) एयरपोर्ट मेट्रो द्वारा 15 किमी दूर है।"),
                bus = LocalizedText("DTC buses and e-rickshaws stop right on Janpath and Maulana Azad Road.", "जनपथ और मौलाना आज़ाद रोड पर डीटीसी बसें और ई-रिक्शा सीधे रुकते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("India Gate & Kartavya Path (1.2 km)", "इंडिया गेट व कर्तव्य पथ (1.2 किमी)"),
                LocalizedText("National Gallery of Modern Art (1.8 km)", "राष्ट्रीय आधुनिक कला संग्रहालय (1.8 किमी)"),
                LocalizedText("Humayun's Tomb (5 km)", "हुमायूँ का मकबरा (5 किमी)")
            ),
            latitude = 28.6119,
            longitude = 77.2193,
            rating = 4.6,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/National_Museum_New_Delhi.jpg/1280px-National_Museum_New_Delhi.jpg",
                    LocalizedText("Sandstone entrance facade on Janpath, New Delhi", "जनपथ, नई दिल्ली स्थित संग्रहालय का भव्य प्रवेश द्वार")
                ),
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/4/45/National_Museum_New_Delhi_courtyard.jpg/1280px-National_Museum_New_Delhi_courtyard.jpg",
                    LocalizedText("Sculpture courtyard celebrating classical Indian dynasties", "शास्त्रीय भारतीय राजवंशों का मूर्तिकला प्रांगण")
                )
            )
        ),
        TouristPlace(
            id = "in_csmvs_mumbai",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("Chhatrapati Shivaji Maharaj Vastu Sangrahalaya", "छत्रपति शिवाजी महाराज वास्तु संग्रहालय"),
            region = LocalizedText("Kala Ghoda, Mumbai", "काला घोड़ा, मुंबई"),
            tagline = LocalizedText(
                "Indo-Saracenic architectural gem preserving art, archaeology & natural history",
                "इंडो-सारासेनिक स्थापत्य में कला, पुरातत्व और प्राकृतिक इतिहास की धरोहर"
            ),
            description = LocalizedText(
                "Set amid lush palm gardens in Mumbai's Kala Ghoda arts district, CSMVS displays 50,000+ artifacts including Elephanta sculptures, miniature paintings, Maratha armory, Himalayan art, and an acclaimed Children's Museum.",
                "मुंबई के काला घोड़ा कला क्षेत्र में हरे-भरे उद्यानों के बीच स्थित यह संग्रहालय एलीफेंटा मूर्तियों, मराठा शस्त्रागार, लघुचित्रों, हिमालयी कला और 50,000 से अधिक दुर्लभ वस्तुओं का भव्य केंद्र है।"
            ),
            history = LocalizedText(
                "Designed by George Wittet—architect of the Gateway of India—the foundation stone was laid in 1905 and the museum opened in 1922. It is part of Mumbai's UNESCO Victorian Gothic and Art Deco Ensembles.",
                "गेटवे ऑफ इंडिया के वास्तुकार जॉर्ज विटेट द्वारा डिज़ाइन किए गए इस भवन की नींव 1905 में रखी गई थी और 1922 में यह जनसामान्य के लिए खुला। यह यूनेस्को विश्व धरोहर परिसर का अभिन्न अंग है।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Best Oct–Mar)", "वर्ष भर (अक्टूबर से मार्च सर्वोत्तम)"),
            timings = LocalizedText("10:15 AM – 6:00 PM (Open Daily except Major Holidays)", "प्रातः 10:15 – सायं 6:00 (प्रमुख अवकाश छोड़कर प्रतिदिन)"),
            entryFee = LocalizedText("₹150 Indian Adult · ₹700 Foreign (Audio Guide Included)", "₹150 भारतीय वयस्क · ₹700 विदेशी (ऑडियो गाइड सहित)"),
            howToReach = HowToReach(
                train = LocalizedText("Chhatrapati Shivaji Maharaj Terminus (CSMT) & Churchgate Station are both 1.5 km away.", "सीएसएमटी (CSMT) और चर्चगेट रेलवे स्टेशन दोनों मात्र 1.5 किमी दूर हैं।"),
                flight = LocalizedText("Chhatrapati Shivaji Maharaj International Airport (BOM) is 23 km via Bandra-Worli Sea Link.", "मुंबई अंतरराष्ट्रीय हवाई अड्डा (BOM) सी-लिंक मार्ग से 23 किमी दूर है।"),
                bus = LocalizedText("BEST buses stop at Regal Cinema / Kala Ghoda right outside the museum gate.", "बेस्ट (BEST) की बसें सीधे रीगल सिनेमा / काला घोड़ा द्वार पर रुकती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gateway of India (800 m)", "गेटवे ऑफ इंडिया (800 मीटर)"),
                LocalizedText("Jehangir Art Gallery (100 m)", "जहांगीर आर्ट गैलरी (100 मीटर)"),
                LocalizedText("Marine Drive Promenade (1.6 km)", "मरीन ड्राइव (1.6 किमी)")
            ),
            latitude = 18.9269,
            longitude = 72.8326,
            rating = 4.7,
            heroDrawable = R.drawable.img_heritage_monument_1797300950562,
            gallery = listOf(
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ea/Chhatrapati_Shivaji_Maharaj_Vastu_Sangrahalaya%2C_Mumbai.jpg/1280px-Chhatrapati_Shivaji_Maharaj_Vastu_Sangrahalaya%2C_Mumbai.jpg",
                    LocalizedText("Iconic white dome and Indo-Saracenic stone facade", "भव्य श्वेत गुंबद और इंडो-सारासेनिक पाषाण वास्तुकला")
                ),
                GalleryItem(
                    R.drawable.img_heritage_monument_1797300950562,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/9/99/CSMVS_Interior_Dome.jpg/1280px-CSMVS_Interior_Dome.jpg",
                    LocalizedText("Grand central rotunda and sculpture galleries", "भव्य केंद्रीय गुंबद कक्ष और मूर्तिकला दीर्घा")
                )
            )
        )
    )
}
