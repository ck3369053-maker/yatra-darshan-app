package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object IndiaPlacesPart2 {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "in_radhanagar_beach",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Radhanagar Beach", "राधानगर समुद्र तट"),
            region = LocalizedText("Swaraj Dweep (Havelock), Andaman", "स्वराज द्वीप (हैवलॉक), अंडमान"),
            tagline = LocalizedText(
                "Blue Flag powdery white sands framed by emerald Andaman rainforest",
                "नीले-हरे अंडमान सागर और घने वर्षावन से घिरा विश्व प्रसिद्ध श्वेत रेत तट"
            ),
            overview = LocalizedText(
                "Stretching nearly two kilometers along the western coast of Swaraj Dweep (Havelock Island), Radhanagar Beach—historically known as Beach No. 7—is celebrated as one of Asia's most pristine coastal paradises. Flour-soft ivory sand meets crystal-clear turquoise waves, backed by a towering wall of untouched tropical mahogany and padauk rainforest.\n\n" +
                    "Unlike crowded resort shores, Radhanagar remains remarkably unspoiled, carrying the prestigious international Blue Flag eco-certification for spotless water purity, environmental management, and swimmer safety.\n\n" +
                    "As late afternoon arrives, the Bay of Bengal glows in sweeping bands of amber, coral, and violet, creating sunsets that linger in memory forever.",
                "स्वराज द्वीप (हैवलॉक) के पश्चिमी तट पर लगभग दो किमी लंबा फैला राधानगर बीच एशिया के सबसे स्वच्छ और मनमोहक समुद्र तटों में गिना जाता है। मखमली श्वेत रेत, क्रिस्टल जैसी नीली-हरी लहरें और पीछे खड़ा घना उष्णकटिबंधीय वर्षावन इसे स्वर्ग जैसा सौंदर्य देते हैं।\n\n" +
                    "भीड़भाड़ वाले तटों के विपरीत, राधानगर पूरी तरह प्राकृतिक और स्वच्छ है तथा इसे अंतरराष्ट्रीय 'ब्लू फ्लैग' पर्यावरण प्रमाणन प्राप्त है।\n\n" +
                    "संध्या के समय बंगाल की खाड़ी का क्षितिज सुनहरे, नारंगी और बैंगनी रंगों में डूब जाता है, जो अविस्मरणीय दृश्य रचता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Settled in the mid-20th century as part of the Andaman Islands' agricultural hamlets, Havelock's beaches were numbered sequentially by early surveyors, earning Radhanagar the title 'Beach No. 7'. It captured global imagination in 2004 when Time Magazine crowned it 'Best Beach in Asia'. In 2018, Havelock Island was officially renamed Swaraj Dweep in honor of Netaji Subhas Chandra Bose's 1943 hoisting of the Indian tricolour in Port Blair.",
                "बीसवीं सदी के मध्य में सर्वेक्षकों ने हैवलॉक के तटों को क्रमांक दिया था, जिससे राधानगर को 'बीच नंबर 7' कहा गया। 2004 में टाइम मैगज़ीन द्वारा इसे 'एशिया का सर्वश्रेष्ठ समुद्र तट' घोषित किए जाने के बाद यह विश्व प्रसिद्ध हुआ। 2018 में नेताजी सुभाष चंद्र बोस के सम्मान में हैवलॉक द्वीप का नाम 'स्वराज द्वीप' रखा गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Swaraj Dweep blends laid-back island hospitality with sustainable marine tourism. Visitors enjoy tranquil sea swimming along life-guarded bays, world-class coral snorkeling and scuba diving at neighboring reefs, and fresh island seafood while strict plastic-free policies preserve the island's fragile coral ecosystem.",
                "आज स्वराज द्वीप शांत द्वीपीय आतिथ्य और टिकाऊ समुद्री पर्यटन का अनुपम केंद्र है। यहाँ सुरक्षित समुद्री तैराकी, निकटवर्ती प्रवाल भित्तियों में स्नॉर्कलिंग व स्कूबा डाइविंग का आनंद लिया जा सकता है, जबकि सख्त प्लास्टिक-मुक्त नियम द्वीप के पारिस्थितिकी तंत्र को स्वच्छ बनाए रखते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk ten minutes northward past the main entrance toward Neil's Cove for a quieter stretch of powdery sand and dramatic coastal boulders.\n• Swim comfortably in the crystal-clear shallows during calm afternoon tides and stay through sunset.\n• Combine your stay with snorkeling at Elephant Beach and sunrise at Kalapathar Beach.\n• Carry biodegradable reef-safe sunscreen and avoid leaving any plastic behind.",
                "• शांत वातावरण और सुंदर तटीय चट्टानों के लिए मुख्य प्रवेश से उत्तर की ओर नील्स कोव तक पैदल टहलें।\n• शांत लहरों में स्वच्छ जल में तैराकी का आनंद लें और सूर्यास्त तक अवश्य रुकें।\n• अपनी यात्रा में एलिफेंट बीच पर स्नॉर्कलिंग और कालापत्थर बीच पर सूर्योदय शामिल करें।\n• पर्यावरण-अनुकूल सनस्क्रीन का उपयोग करें और तट को प्लास्टिक-मुक्त रखने में सहयोग करें।"
            ),
            bestTimeToVisit = LocalizedText("November to May (Calm emerald seas)", "नवंबर से मई (शांत नीला-हरा समुद्र)"),
            howToReach = HowToReach(
                train = LocalizedText("Andaman Islands have no direct rail link; connect by air or ship via Chennai, Kolkata, or Visakhapatnam.", "अंडमान के लिए सीधी रेल सेवा नहीं है; चेन्नई, कोलकाता या विशाखापत्तनम से उड़ान या जहाज लें।"),
                flight = LocalizedText("Fly to Veer Savarkar Airport, Port Blair (IXZ), then board a 90-minute high-speed ferry to Swaraj Dweep.", "पोर्ट ब्लेयर (IXZ) हवाई अड्डे से 90 मिनट की हाई-स्पीड फेरी द्वारा स्वराज द्वीप पहुँचें।"),
                bus = LocalizedText("Local buses, autos, and rented scooters cover the 12 km forested road from Havelock Jetty to Radhanagar.", "हैवलॉक जेटी से 12 किमी दूर राधानगर तक लोकल बस, ऑटो और स्कूटर आसानी से मिलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Elephant Beach Coral Reefs (8 km)", "एलिफेंट बीच प्रवाल भित्ति (8 किमी)"),
                LocalizedText("Kalapathar Sunrise Beach (16 km)", "कालापत्थर बीच (16 किमी)"),
                LocalizedText("Shaheed Dweep / Neil Island (Ferry)", "शहीद द्वीप / नील द्वीप (फेरी)")
            ),
            latitude = 11.9844,
            longitude = 92.9508,
            rating = 4.9,
            wikiTitle = "Havelock_Island",
            commonsQuery = "Radhanagar Beach Havelock Andaman"
        ),
        TouristPlace(
            id = "in_palolem_beach",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Palolem Beach", "पालोलेम बीच"),
            region = LocalizedText("Canacona, South Goa", "काणकोण, दक्षिण गोवा"),
            tagline = LocalizedText(
                "Crescent palm-fringed South Goan bay prized for calm turquoise waters & kayaking",
                "नारियल के पेड़ों से घिरी दक्षिण गोवा की शांत अर्धचंद्राकार खाड़ी"
            ),
            overview = LocalizedText(
                "Curving in a graceful mile-long crescent between two jungle-draped rocky headlands, Palolem Beach is the jewel of South Goa. Sheltered from heavy Arabian Sea swells, its calm shallow turquoise bay is ideal for leisurely swimming, morning sea-kayaking, and gentle dolphin-spotting boat trips.\n\n" +
                    "Colorful wooden beach cottages tucked beneath swaying coconut palms line the golden shore, creating a serene, barefoot atmosphere far gentler than North Goa's bustling party strip.\n\n" +
                    "At the northern tip lies forested Canacona Island, accessible by wading during low tide or paddling across calm tidal streams.",
                "हरे-भरे चट्टानी छोरों के बीच एक मील लंबी अर्धचंद्राकार खाड़ी में बसा पालोलेम बीच दक्षिण गोवा का सबसे आकर्षक तट है। अरब सागर की तेज लहरों से सुरक्षित होने के कारण इसका शांत, उथला पानी तैराकी, कयाकिंग और डॉल्फिन दर्शन के लिए अत्यंत सुरक्षित व आनंददायक है।\n\n" +
                    "झूमते नारियल के पेड़ों के नीचे सजे रंगीन लकड़ी के कॉटेज उत्तर गोवा की भीड़भाड़ से दूर एक सुकून भरा, प्राकृतिक माहौल बनाते हैं।\n\n" +
                    "उत्तरी छोर पर काणकोण द्वीप स्थित है, जहाँ कम ज्वार के समय पैदल या कयाक से पहुँचा जा सकता है।"
            ),
            historyAndOrigin = LocalizedText(
                "For generations, Palolem was a quiet traditional Konkani fishing settlement where wooden outrigger canoes launched daily at dawn. In the late 1980s and 1990s, word of its postcard-perfect crescent bay spread among independent travelers, transforming it into an eco-conscious coastal retreat whose seasonal timber huts are dismantled every monsoon so nature reclaims the sands.",
                "पीढ़ियों तक पालोलेम एक शांत कोंकणी मछुआरा बस्ती रहा जहाँ भोर में पारंपरिक नावें समुद्र में उतरती थीं। 1990 के दशक में इसकी अर्धचंद्राकार खाड़ी की सुंदरता विश्व भर में प्रसिद्ध हुई। आज भी यहाँ के पर्यावरण-अनुकूल लकड़ी के कॉटेज हर मानसून में हटा लिए जाते हैं ताकि तट का प्राकृतिक स्वरूप बना रहे।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Palolem blends vibrant Goan-Portuguese hospitality with wellness retreats, sunrise yoga decks, Konkani fish-curry shacks, and artisanal craft markets. Local boatmen guide travelers to secluded Butterfly and Honeymoon beaches while preserving the bay's relaxed charm.",
                "आज पालोलेम गोवा की आतिथ्य परंपरा, प्रातःकालीन योग, स्वादिष्ट कोंकणी व्यंजनों और हस्तशिल्प बाजारों का सुंदर संगम है। स्थानीय नाविक सैलानियों को पास के शांत बटरफ्लाई और हनीमून बीच की सैर कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Paddle a sea kayak early in the morning along the quiet northern lagoon and around Monkey Island.\n• Take a short local boat ride to secluded Butterfly Beach and watch playful Indo-Pacific humpback dolphins.\n• Drive 30 minutes north to Cabo de Rama Fort for dramatic cliffside ocean panoramas.\n• Enjoy traditional Goan fish thali, bebinca, and coconut solkadhi at family-run shacks.",
                "• सुबह के शांत समय में उत्तरी लैगून और मंकी आइलैंड के चारों ओर सी-कयाकिंग का आनंद लें।\n• स्थानीय नाव से एकांत बटरफ्लाई बीच जाएँ और समुद्र में डॉल्फिन के खेल निहारें।\n• 30 मिनट की ड्राइव पर स्थित काबो डी रामा किले से विशाल अरब सागर का मनोरम दृश्य देखें।\n• पारंपरिक गोवा थाली, सोलकढ़ी और स्थानीय तटीय व्यंजनों का स्वाद चखें।"
            ),
            bestTimeToVisit = LocalizedText("November to March", "नवंबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Canacona Station (CNO) is 3 km away; Madgaon Junction (MAO) is 38 km north.", "काणकोण स्टेशन (CNO) मात्र 3 किमी और मडगांव जंक्शन 38 किमी दूर है।"),
                flight = LocalizedText("Goa Dabolim Airport (GOI) is 61 km away (~1.5 hrs drive).", "गोवा डाबोलिम एयरपोर्ट (GOI) 61 किमी (लगभग 1.5 घंटे) दूर है।"),
                bus = LocalizedText("Kadamba buses connect Margao and Panaji regularly to Chaudi (Canacona).", "मडगांव और पणजी से कदंबा बसें नियमित रूप से काणकोण तक चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Butterfly Beach Cove (Boat 20 min)", "बटरफ्लाई बीच (नाव से 20 मिनट)"),
                LocalizedText("Agonda Quiet Beach (9 km)", "अगोन्डा बीच (9 किमी)"),
                LocalizedText("Cabo de Rama Cliff Fort (24 km)", "काबो डी रामा किला (24 किमी)")
            ),
            latitude = 15.0100,
            longitude = 74.0232,
            rating = 4.8,
            wikiTitle = "Palolem_Beach",
            commonsQuery = "Palolem Beach Goa palms sunset"
        ),
        TouristPlace(
            id = "in_varkala_beach",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Varkala Cliff Beach", "वरकला क्लिफ बीच"),
            region = LocalizedText("Thiruvananthapuram, Kerala", "तिरुवनंतपुरम, केरल"),
            tagline = LocalizedText(
                "Dramatic red laterite sea cliffs towering above sacred Papanasam sands",
                "लाल लैटेराइट चट्टानों और पावन पापनासम तट का केरल का अनोखा समुद्री सौंदर्य"
            ),
            overview = LocalizedText(
                "Varkala is the only place along southern Kerala's coastline where dramatic 15-meter red laterite cliffs rise sheer above the Arabian Sea. Along the breezy North Cliff promenade, palm-shaded cafés, Ayurvedic studios, and handicraft boutiques look straight down onto sweeping golden sands and rolling turquoise surf.\n\n" +
                    "Known locally as Papanasam Beach, the shore is uniquely cherished both as a vibrant coastal getaway and as a sacred Hindu pilgrimage spot fed by natural mineral springs emerging directly from the cliff face.\n\n" +
                    "Between surf lessons below, cliffside sunset views above, and tranquil mangrove kayaking at nearby Kappil Lake, Varkala delivers extraordinary coastal variety.",
                "दक्षिणी केरल के तट पर वरकला एकमात्र ऐसा स्थान है जहाँ 15 मीटर ऊँची लाल लैटेराइट चट्टानें सीधे अरब सागर के ऊपर खड़ी दिखाई देती हैं। नॉर्थ क्लिफ के मनोरम मार्ग पर नारियल के पेड़ों के नीचे कैफे, आयुर्वेद केंद्र और हस्तशिल्प दुकानें नीचे फैले सुनहरे तट का अद्भुत दृश्य प्रस्तुत करती हैं।\n\n" +
                    "स्थानीय रूप से 'पापनासम बीच' के नाम से प्रसिद्ध यह तट अपनी प्राकृतिक सुंदरता के साथ-साथ आध्यात्मिक महत्व और चट्टानों से फूटते प्राकृतिक खनिज जल के झरनों के लिए भी जाना जाता है।\n\n" +
                    "सर्फिंग, क्लिफ से मनमोहक सूर्यास्त और समीपवर्ती कप्पिल बैकवाटर में कयाकिंग वरकला को विशेष बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Geological experts recognize Varkala's Cenozoic sedimentary cliffs as a National Geological Monument formed millions of years ago. Culturally, the town grew around the revered 2,000-year-old Janardanaswamy Temple overlooking the sea and later became the spiritual center of social reformer Sree Narayana Guru, who established Sivagiri Mutt here in 1904.",
                "भूवैज्ञानिकों ने वरकला की इन प्राचीन चट्टानों को राष्ट्रीय भूवैज्ञानिक स्मारक घोषित किया है। सांस्कृतिक रूप से यह नगर 2,000 वर्ष पुराने जनार्दनस्वामी मंदिर के चारों ओर विकसित हुआ और 1904 में महान समाज सुधारक श्री नारायण गुरु ने यहाँ शिवगिरी मठ की स्थापना की।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Varkala attracts mindful travelers, surfers, and Ayurvedic wellness seekers from across the globe. Morning hours bring traditional temple rituals on Papanasam sands and yoga sessions on the cliff edge, while evenings glow with cliffside seafood grills and rhythmic ocean waves.",
                "आज वरकला योग, आयुर्वेद, सर्फिंग और शांत समुद्री पर्यटन के लिए विश्व भर के यात्रियों को आकर्षित करता है। सुबह पापनासम तट पर पारंपरिक अनुष्ठान व योग होते हैं और शाम को क्लिफ के किनारे से महासागर का सूर्यास्त मन मोह लेता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Stroll the entire North Cliff paved pathway at sunset for breathtaking views over the Arabian Sea.\n• Visit the historic Janardanaswamy Temple on the South Cliff and serene Sivagiri Mutt nearby.\n• Drive 7 km north to Kappil Beach where tranquil golden backwaters meet the ocean across a narrow sandbar.\n• Experience authentic Kerala Ayurvedic massage and freshly steamed appam with coastal stew.",
                "• सूर्यास्त के समय नॉर्थ क्लिफ के तटीय मार्ग पर पैदल टहलें और अरब सागर के अद्भुत रंग निहारें।\n• साउथ क्लिफ पर स्थित प्राचीन जनार्दनस्वामी मंदिर और पास के शिवगिरी मठ के दर्शन करें।\n• 7 किमी उत्तर में स्थित कप्पिल बीच जाएँ जहाँ शांत बैकवाटर और समुद्र का मिलन होता है।\n• पारंपरिक केरल आयुर्वेद उपचार और अप्पम-स्ट्यू जैसे स्थानीय व्यंजनों का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Varkala Sivagiri Station (VAK) is just 3 km from the cliff with frequent trains from Kochi and Trivandrum.", "वरकला शिवगिरी स्टेशन (VAK) क्लिफ से मात्र 3 किमी दूर है।"),
                flight = LocalizedText("Trivandrum International Airport (TRV) lies 42 km south (~1 hr drive).", "तिरुवनंतपुरम अंतरराष्ट्रीय हवाई अड्डा (TRV) 42 किमी (लगभग 1 घंटे) दूर है।"),
                bus = LocalizedText("KSRTC buses connect Thiruvananthapuram, Kollam, and Alappuzha smoothly to Varkala.", "तिरुवनंतपुरम, कोल्लम और अल्लेप्पी से नियमित केएसआरटीसी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kappil Beach & Backwaters (7 km)", "कप्पिल बीच व बैकवाटर (7 किमी)"),
                LocalizedText("Janardanaswamy Temple (1.5 km)", "जनार्दनस्वामी मंदिर (1.5 किमी)"),
                LocalizedText("Jatayu Earth's Center (28 km)", "जटायु अर्थ सेंटर (28 किमी)")
            ),
            latitude = 8.7379,
            longitude = 76.7032,
            rating = 4.8,
            wikiTitle = "Varkala_Beach",
            commonsQuery = "Varkala Beach cliff Kerala sea"
        ),
        TouristPlace(
            id = "in_kovalam_beach",
            country = Country.INDIA,
            category = PlaceCategory.BEACHES,
            name = LocalizedText("Kovalam Lighthouse Beach", "कोवलम लाइटहाउस बीच"),
            region = LocalizedText("Thiruvananthapuram, Kerala", "तिरुवनंतपुरम, केरल"),
            tagline = LocalizedText(
                "Iconic red-and-white Vizhinjam Lighthouse guarding three palm-lined crescent coves",
                "प्रसिद्ध लाल-सफेद लाइटहाउस और नारियल के कुंजों से सजे तीन अर्धचंद्राकार तट"
            ),
            overview = LocalizedText(
                "Meaning 'Grove of Coconut Trees', Kovalam is Kerala's classic coastal crown jewel, formed by three adjoining crescent bays separated by dramatic dark rocky promontories: Lighthouse Beach, Hawah Beach, and tranquil Samudra Beach.\n\n" +
                    "Standing proud atop Kurumkal Hill at the southern tip, the iconic 35-meter red-and-white striped Vizhinjam Lighthouse rewards visitors who climb its spiral steps with sweeping 360-degree views of emerald coconut canopies and sparkling blue sea.\n\n" +
                    "Gentle morning surf, traditional wooden catamaran rides with local fishermen, and glowing promenade evenings make Kovalam deeply memorable for families and solo travelers alike.",
                "'नारियल के वृक्षों का कुंज' अर्थ वाला कोवलम केरल का सर्वाधिक प्रसिद्ध तटीय रत्न है, जो लाइटहाउस बीच, हवा बीच और शांत समुद्र बीच नामक तीन सुंदर अर्धचंद्राकार खाड़ियों से मिलकर बना है।\n\n" +
                    "दक्षिणी छोर की पहाड़ी पर खड़ा 35 मीटर ऊँचा लाल-सफेद धारीदार विझिंजम लाइटहाउस इसकी पहचान है, जिसके शीर्ष से हरे-भरे नारियल वनों और नीले अरब सागर का 360-डिग्री मनोरम दृश्य दिखाई देता है।\n\n" +
                    "सुबह की शांत लहरें, पारंपरिक नावों की सैर और समुद्र किनारे की सुहावनी शामें कोवलम को परिवारों और यात्रियों का प्रिय स्थल बनाती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Kovalam rose to prominence in the 1930s when Regent Maharani Sethu Lakshmi Bayi of Travancore built the graceful Halcyon Castle overlooking the sea as a royal retreat. After international travelers arrived along the coastal route in the 1970s, Kovalam blossomed into South India's flagship beach and Ayurvedic heritage destination.",
                "कोवलम की प्रसिद्धि 1930 के दशक में प्रारंभ हुई जब त्रावणकोर की महारानी सेतु लक्ष्मी बाई ने समुद्र के सामने भव्य हैल्सियन कैसल का निर्माण कराया। 1970 के दशक में अंतरराष्ट्रीय यात्रियों के आगमन के बाद यह दक्षिण भारत का प्रमुख समुद्री और आयुर्वेदिक पर्यटन केंद्र बन गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Kovalam harmoniously unites Kerala's traditional fishing heritage with renowned Ayurvedic wellness resorts and beginner-friendly surf schools. Every dawn, fishermen still launch wooden boats from Hawah Beach while visitors stroll the scenic seafront promenade or explore nearby Poovar Island's golden estuary.",
                "आज कोवलम केरल की पारंपरिक मत्स्य संस्कृति, प्रसिद्ध आयुर्वेद केंद्रों और सर्फिंग स्कूलों का अनूठा संगम है। सुबह हवा बीच पर मछुआरों की नावें समुद्र में उतरती हैं और यात्री तटीय मार्ग तथा पास के पूवार बैकवाटर की सैर का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Ascend the Vizhinjam Lighthouse for unforgettable panoramic photographs of Kovalam's sweeping coastline.\n• Walk along the rocky pathway connecting Lighthouse Beach to quieter Hawah Beach at sunrise.\n• Take a serene boat excursion through the golden mangroves and estuary of Poovar Island.\n• Pair your beach retreat with a cultural visit to Padmanabhaswamy Temple in Thiruvananthapuram.",
                "• कोवलम की संपूर्ण तटरेखा की शानदार तस्वीरों के लिए विझिंजम लाइटहाउस पर अवश्य चढ़ें।\n• सूर्योदय के समय लाइटहाउस बीच से शांत हवा बीच तक तटीय पगडंडी पर टहलें।\n• पास के पूवार द्वीप में मैंग्रोव वनों और सुनहरे संगम का नौका विहार करें।\n• तिरुवनंतपुरम में स्थित प्रसिद्ध श्री पद्मनाभस्वामी मंदिर के दर्शन भी अपनी यात्रा में जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("October to March", "अक्टूबर से मार्च"),
            howToReach = HowToReach(
                train = LocalizedText("Thiruvananthapuram Central (TVC) is 14 km away with nationwide train connections.", "तिरुवनंतपुरम सेंट्रल स्टेशन (TVC) 14 किमी दूर है।"),
                flight = LocalizedText("Trivandrum International Airport (TRV) is just 15 km (25 minutes) north.", "तिरुवनंतपुरम अंतरराष्ट्रीय हवाई अड्डा (TRV) मात्र 15 किमी (25 मिनट) दूर है।"),
                bus = LocalizedText("Frequent KSRTC city buses and autos run between Thiruvananthapuram East Fort and Kovalam.", "तिरुवनंतपुरम ईस्ट फोर्ट से कोवलम के लिए हर कुछ मिनट में बस व ऑटो चलते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Poovar Island Backwaters (16 km)", "पूवार द्वीप बैकवाटर (16 किमी)"),
                LocalizedText("Sri Padmanabhaswamy Temple (13 km)", "श्री पद्मनाभस्वामी मंदिर (13 किमी)"),
                LocalizedText("Vizhinjam Rock-Cut Cave Temple (2 km)", "विझिंजम गुफा मंदिर (2 किमी)")
            ),
            latitude = 8.3988,
            longitude = 76.9820,
            rating = 4.7,
            wikiTitle = "Kovalam",
            commonsQuery = "Kovalam Lighthouse Beach Kerala"
        ),
        TouristPlace(
            id = "in_jog_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Jog Falls", "जोग जलप्रपात"),
            region = LocalizedText("Shivamogga, Karnataka", "शिवमोग्गा, कर्नाटक"),
            tagline = LocalizedText(
                "Four-stream 253-meter thunderous plunge in the misty Western Ghats",
                "पश्चिमी घाट की हरी वादियों में 253 मीटर से गिरती चार विशाल जलधाराएँ"
            ),
            overview = LocalizedText(
                "Sculpted by the Sharavathi River leaping freely 253 meters down a sheer granite chasm, Jog Falls is one of India's tallest and most awe-inspiring untiered plunge waterfalls. Instead of a single curtain, the river splits into four dramatically distinct cascades affectionately named Raja, Rani, Roarer, and Rocket.\n\n" +
                    "During the monsoon and post-monsoon months, thick clouds of iridescent spray billow up from the emerald gorge while rainbows arch across the mossy cliffs of Malnad.\n\n" +
                    "Multiple terraced viewing decks along the rim and a scenic descending trail toward the gorge allow nature lovers to witness the sheer power and tranquility of the Western Ghats from every angle.",
                "शरावती नदी द्वारा 253 मीटर की ऊँचाई से सीधी चट्टानी खाई में गिरकर निर्मित जोग जलप्रपात भारत के सबसे ऊँचे और भव्य झरनों में से एक है। यह जलप्रपात एक धारा के बजाय राजा, रानी, रोरर और रॉकेट नामक चार विशिष्ट धाराओं में विभक्त होकर गिरता है।\n\n" +
                    "मानसून और उसके तुरंत बाद के महीनों में गहरी हरी खाई से जलकणों के बादल उठते हैं और मलनाड की चट्टानों के बीच सतरंगी इंद्रधनुष दिखाई देते हैं।\n\n" +
                    "पहाड़ी के किनारे बने विभिन्न दर्शनीय मंचों से पश्चिमी घाट की इस अद्भुत प्राकृतिक शक्ति का विहंगम अनुभव मिलता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Known historically in Kannada as Gerusoppa Falls or Joga Gundi, the cataract was revered in local folklore long before British surveyors measured its dramatic drop in the 19th century. In 1939, Sir M. Visvesvaraya championed harnessing the Sharavathi's power, culminating in the inauguration of the Mahatma Gandhi Hydroelectric Project in 1948 and later the Linganamakki Dam upstream.",
                "कन्नड़ में ऐतिहासिक रूप से 'गेरुसोप्पा' या 'जोग गुंडी' के नाम से प्रसिद्ध इस जलप्रपात की भव्यता सदियों से लोकगाथाओं में वर्णित रही है। महान अभियंता सर एम. विश्वेश्वरैया की दूरदृष्टि से 1948 में यहाँ महात्मा गांधी जलविद्युत परियोजना और बाद में लिंगनमक्की बांध का निर्माण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Jog Falls is the centerpiece of Karnataka's verdant Malnad tourism belt, surrounded by betel-nut plantations, misty forest drives, and sacred coastal-ghat temples. Newly landscaped viewpoints and evening floodlight displays showcase the cascades beautifully against the dark rainforest cliffs.",
                "आज जोग जलप्रपात कर्नाटक के हरे-भरे मलनाड क्षेत्र का प्रमुख आकर्षण है, जो सुपारी के बागानों और घने वर्षावनों से घिरा है। सुंदर व्यूपॉइंट्स और संध्या की रंगीन रोशनी इसे और भी आकर्षक बनाती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit right after heavy monsoon rains (August–October) when all four streams thunder in full misty glory.\n• Explore both the main viewing deck and the dramatic Watkins Platform across the river for different perspectives.\n• Carry a lightweight rain jacket and lens cloth—windblown mist drifts across the viewpoints.\n• Drive onwards toward Honnemaradu reservoir or coastal Murudeshwar for a complete ghat-to-sea itinerary.",
                "• अगस्त से अक्टूबर के बीच जाएँ जब चारों जलधाराएँ पूरे वेग और सौंदर्य के साथ गिरती हैं।\n• मुख्य व्यूपॉइंट के साथ-साथ नदी पार वॉटकिंस प्लेटफॉर्म से भी जलप्रपात का अलग कोण निहारें।\n• जलकणों की धुंध से बचाव हेतु हल्का रेनकोट और कैमरा लेंस कपड़ा साथ रखें।\n• यात्रा को पूर्ण बनाने के लिए पास के होन्नेमराडु जलाशय या मुरुदेश्वर तट भी देखें।"
            ),
            bestTimeToVisit = LocalizedText("August to November (Peak Monsoon & Post-Monsoon)", "अगस्त से नवंबर (मानसून एवं पश्चात)"),
            howToReach = HowToReach(
                train = LocalizedText("Talguppa Station (TLGP) is just 15 km away with direct trains from Bengaluru and Mysuru.", "तालगुप्पा स्टेशन (TLGP) मात्र 15 किमी दूर है जहाँ बेंगलुरु व मैसूर से सीधी ट्रेनें आती हैं।"),
                flight = LocalizedText("Shivamogga Airport (RQY) is 105 km away; Mangaluru and Hubballi airports are ~165–200 km.", "शिवमोग्गा हवाई अड्डा (RQY) 105 किमी और मंगलुरु एयरपोर्ट 200 किमी दूर है।"),
                bus = LocalizedText("KSRTC buses run frequently from Bengaluru (400 km), Sagara (30 km), and Shivamogga.", "बेंगलुरु, सागरा (30 किमी) और शिवमोग्गा से नियमित केएसआरटीसी बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Linganamakki Dam (6 km)", "लिंगनमक्की बांध (6 किमी)"),
                LocalizedText("Honnemaradu Backwater Island (24 km)", "होन्नेमराडु जलाशय (24 किमी)"),
                LocalizedText("Murudeshwar Temple & Beach (90 km)", "मुरुदेश्वर मंदिर व तट (90 किमी)")
            ),
            latitude = 14.2294,
            longitude = 74.8125,
            rating = 4.7,
            wikiTitle = "Jog_Falls",
            commonsQuery = "Jog Falls Karnataka Sharavathi waterfall"
        ),
        TouristPlace(
            id = "in_dudhsagar_falls",
            country = Country.INDIA,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Dudhsagar Falls", "दूधसागर जलप्रपात"),
            region = LocalizedText("Mollem, Goa–Karnataka Border", "मोलेम, गोवा-कर्नाटक सीमा"),
            tagline = LocalizedText(
                "Four-tiered 'Sea of Milk' plunging 310 meters past an iconic mountain railway bridge",
                "ऐतिहासिक रेलवे पुल के पास 310 मीटर से गिरता दूधिया चार-स्तरीय जलप्रपात"
            ),
            overview = LocalizedText(
                "Hidden deep within the emerald biodiversity of Bhagwan Mahaveer Wildlife Sanctuary, Dudhsagar Falls is one of India's tallest waterfalls, plunging 310 meters down sheer dark rock faces in four foaming tiers. Its torrential white spray resembles an endless 'Sea of Milk', set dramatically against dense tropical canopy.\n\n" +
                    "Cutting right across the midpoint of the cascade stands a historic arched stone railway viaduct, creating one of India's most unforgettable travel sights whenever trains glide slowly through the waterfall's swirling mist.\n\n" +
                    "At the base, crystal-clear mountain water collects in a refreshing natural emerald plunge pool ringed by giant boulders and lush forest ferns.",
                "भगवान महावीर वन्यजीव अभयारण्य के घने हरे जंगलों के भीतर स्थित दूधसागर जलप्रपात भारत के सबसे ऊँचे झरनों में से एक है, जो 310 मीटर की ऊँचाई से चार स्तरीय दूधिया धाराओं में गिरता है। झागदार श्वेत जल के कारण इसे 'दूध का सागर' कहा जाता है।\n\n" +
                    "जलप्रपात के मध्य से गुजरता ऐतिहासिक मेहराबदार रेलवे पुल अत्यंत रोमांचक दृश्य बनाता है, खासकर जब कोई ट्रेन धुंध के बीच से धीमी गति से गुजरती है।\n\n" +
                    "झरने के आधार पर विशाल चट्टानों के बीच स्वच्छ नीला-हरा प्राकृतिक कुंड बनता है जो यात्रियों को तरोताज़ा कर देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Local Goan legend tells of a graceful forest princess who bathed in the secluded mountain lake above and poured a golden jug of sweetened milk over the cliff to form a modest veil—giving rise to the eternal white stream of Dudhsagar. The adjacent railway viaduct was carved dramatically through the Braganza Ghats in the 1880s to connect Portuguese Goa with the Deccan plateau.",
                "स्थानीय लोककथा के अनुसार एक राजकुमारी ने पहाड़ी से मीठे दूध की धारा प्रवाहित की थी, जिससे इस अनंत श्वेत जलप्रपात का नाम 'दूधसागर' पड़ा। इसके सामने से गुजरने वाला ऐतिहासिक रेल मार्ग 1880 के दशक में ब्रैगेंज़ा घाट की दुर्गम चट्टानों को काटकर बनाया गया था।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Dudhsagar is celebrated as Goa's ultimate inland wilderness contrast to its coastal beaches. Reaching the base involves an adventurous off-road 4x4 forest jeep ride splashing across shallow mountain streams from Kulem, followed by a brief wooded walk through butterfly-filled sanctuary trails.",
                "आज दूधसागर गोवा के समुद्र तटों से अलग रोमांचक वन्यजीव और प्रकृति पर्यटन का प्रमुख केंद्र है। कुलेम से जंगली नालों को पार करती हुई 4x4 जीप सफारी और तितलियों से भरे वन मार्ग की सैर हर यात्री को रोमांचित कर देती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit between October and March when the forest jeep trail from Kulem is open and the plunge pool is safe for swimming.\n• Wear sturdy water-friendly sandals for crossing rocky forest streams near the base.\n• Combine your adventure with a visit to the extraordinary 12th-century Kadamba basalt Tambdi Surla Mahadev Temple nearby.\n• Keep snacks tucked securely inside backpacks as curious bonnet macaques inhabit the forest trail.",
                "• अक्टूबर से मार्च के बीच यात्रा करें जब कुलेम से जंगल जीप मार्ग खुला रहता है और प्राकृतिक कुंड सुरक्षित होता है।\n• पथरीले जल मार्गों पर चलने के लिए मजबूत व ग्रिप वाले सैंडल या जूते पहनें।\n• अपनी यात्रा में पास ही स्थित 12वीं सदी के प्राचीन तांबडी सुरला महादेव मंदिर के दर्शन अवश्य जोड़ें।\n• जंगल के मार्ग में बंदरों से सुरक्षा हेतु खाने की वस्तुएँ बैग के भीतर रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Jeep Safari Season)", "अक्टूबर से मार्च (जीप सफारी मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Kulem Station (QLM) is the jeep base (11 km forest track); Castle Rock lies above on the ridge.", "कुलेम स्टेशन (QLM) मुख्य आधार है जहाँ से 11 किमी की वन जीप सफारी चलती है।"),
                flight = LocalizedText("Goa Dabolim Airport (GOI) is 68 km west (~2 hrs drive to Kulem).", "गोवा डाबोलिम एयरपोर्ट (GOI) कुलेम से 68 किमी (लगभग 2 घंटे) दूर है।"),
                bus = LocalizedText("Regular buses and taxis run from Panaji, Margao, and Ponda to Mollem and Kulem.", "पणजी, मडगांव और पोंडा से मोलेम व कुलेम तक नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tambdi Surla 12th-Century Temple (22 km)", "तांबडी सुरला महादेव मंदिर (22 किमी)"),
                LocalizedText("Bhagwan Mahaveer Sanctuary (8 km)", "भगवान महावीर अभयारण्य (8 किमी)"),
                LocalizedText("Sahakari Spice Plantation (32 km)", "सहकारी स्पाइस फार्म (32 किमी)")
            ),
            latitude = 15.3144,
            longitude = 74.3143,
            rating = 4.8,
            wikiTitle = "Dudhsagar_Falls",
            commonsQuery = "Dudhsagar Falls Goa railway bridge"
        ),
        TouristPlace(
            id = "in_national_museum_delhi",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("National Museum, New Delhi", "राष्ट्रीय संग्रहालय, नई दिल्ली"),
            region = LocalizedText("Janpath, New Delhi", "जनपथ, नई दिल्ली"),
            tagline = LocalizedText(
                "5,000 years of Indian civilization from Harappan bronzes to Silk Road murals",
                "हड़प्पा की कांस्य कला से सिल्क रोड भित्तिचित्रों तक 5,000 वर्षों की भारतीय धरोहर"
            ),
            overview = LocalizedText(
                "Located along stately Janpath in the heart of Lutyens' New Delhi, the National Museum is India's premier custodian of cultural heritage, safeguarding over 200,000 priceless artifacts spanning five millennia. Its thoughtfully curated galleries guide visitors chronologically from the dawn of the Indus Valley Civilization through Mauryan, Gupta, Chola, Rajput, and Mughal eras.\n\n" +
                    "Standout masterpieces include the 4,500-year-old bronze Dancing Girl of Mohenjo-daro, sacred bone relics of Gautama Buddha unearthed at Piprahwa, luminous Chola bronze Nataraja sculptures, gilded manuscripts, and Central Asian Silk Road treasures collected by Aurel Stein.\n\n" +
                    "Quiet marble corridors, detailed interpretive galleries, and rich decorative arts collections make it an unmissable intellectual haven.",
                "नई दिल्ली के भव्य जनपथ मार्ग पर स्थित राष्ट्रीय संग्रहालय भारत की 5,000 वर्षों पुरानी सभ्यता का सबसे बड़ा संरक्षक है, जहाँ 2 लाख से अधिक दुर्लभ कलाकृतियाँ सुरक्षित हैं। इसकी सुव्यवस्थित दीर्घाएँ यात्रियों को सिंधु घाटी सभ्यता से लेकर मौर्य, गुप्त, चोल, राजपूत और मुगल काल की ऐतिहासिक यात्रा कराती हैं।\n\n" +
                    "यहाँ के प्रमुख आकर्षणों में मोहनजोदड़ो की 4,500 वर्ष पुरानी कांस्य 'नर्तकी', पिपरहवा से प्राप्त भगवान बुद्ध के पावन अस्थि-अवशेष, चोलकालीन नटराज प्रतिमाएँ, दुर्लभ पांडुलिपियाँ और मध्य एशियाई रेशम मार्ग की अनमोल कृतियाँ शामिल हैं।\n\n" +
                    "शांत प्रांगण और समृद्ध ऐतिहासिक दीर्घाएँ हर इतिहास प्रेमी के लिए ज्ञान का अनूठा भंडार हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "The blueprint for a National Museum emerged after the acclaimed 1947–48 Exhibition of Indian Art held at the Royal Academy in London, whose assembled treasures sparked a vision to keep a permanent national showcase in independent India. Inaugurated in the State Rooms of Rashtrapati Bhavan on August 15, 1949, by Governor-General C. Rajagopalachari, the museum moved into its purpose-built Janpath landmark designed by Ganesh Bhikaji Deolalikar in December 1960.",
                "इस संग्रहालय की परिकल्पना 1947-48 में लंदन में आयोजित प्रसिद्ध भारतीय कला प्रदर्शनी से प्रेरित हुई। 15 अगस्त 1949 को चक्रवर्ती राजगोपालाचारी द्वारा राष्ट्रपति भवन में इसका उद्घाटन किया गया और दिसंबर 1960 में यह जनपथ स्थित वर्तमान भव्य भवन में स्थानांतरित हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, the National Museum functions as a dynamic research, conservation, and cultural education center alongside the National Museum Institute. It hosts international traveling exhibitions, textile and musical instrument galleries, and immersive audio tours that bring ancient Indian scripts, coins, weaponry, and maritime heritage vividly to life.",
                "आज यह संग्रहालय प्रदर्शनियों, शोध और संरक्षण का जीवंत केंद्र है। यहाँ प्राचीन भारतीय वाद्ययंत्रों, वस्त्रों, सिक्कों, शस्त्रागार और सामुद्रिक विरासत की दीर्घाएँ सैलानियों और विद्यार्थियों को भारतीय संस्कृति की गहराई से जोड़ती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Start on the Ground Floor with the Harappan Civilization Gallery, Mauryan & Gupta Sculptures, and the serene Buddhist Art Gallery.\n• Continue upstairs to explore Miniature Paintings, Central Asian Antiquities, Coins, Arms & Armor, and Traditional Musical Instruments.\n• Pick up the multilingual audio guide at the desk to uncover fascinating backstories behind key sculptures.\n• Combine your visit with a leisurely evening stroll along nearby Kartavya Path and India Gate.",
                "• भूतल पर हड़प्पा सभ्यता दीर्घा, मौर्य-गुप्त मूर्तिकला और शांत बौद्ध कला दीर्घा से शुरुआत करें।\n• ऊपरी मंजिलों पर लघुचित्रकला, मध्य एशियाई पुरावशेष, प्राचीन सिक्के, शस्त्रागार और पारंपरिक वाद्ययंत्र दीर्घा अवश्य देखें।\n• प्रमुख कलाकृतियों की रोचक कहानियाँ जानने के लिए बहुभाषी ऑडियो गाइड का उपयोग करें।\n• शाम को पास ही स्थित कर्तव्य पथ और इंडिया गेट पर टहलने का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Fully Air-Conditioned)", "वर्ष भर (पूर्णतः वातानुकूलित)"),
            howToReach = HowToReach(
                train = LocalizedText("New Delhi Railway Station (NDLS) is 4.5 km away; Central Secretariat & Udyog Bhawan Metro stations are within 800 m.", "नई दिल्ली रेलवे स्टेशन (NDLS) 4.5 किमी तथा केंद्रीय सचिवालय मेट्रो स्टेशन मात्र 800 मीटर दूर है।"),
                flight = LocalizedText("Indira Gandhi International Airport (DEL) is 15 km away via Airport Express Metro.", "इंदिरा गांधी अंतरराष्ट्रीय हवाई अड्डा (DEL) एयरपोर्ट मेट्रो से 15 किमी दूर है।"),
                bus = LocalizedText("DTC buses and e-rickshaws stop directly on Janpath and Maulana Azad Road.", "जनपथ और मौलाना आज़ाद रोड पर डीटीसी बसें और ई-रिक्शा सीधे रुकते हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("India Gate & Kartavya Path (1.2 km)", "इंडिया गेट व कर्तव्य पथ (1.2 किमी)"),
                LocalizedText("National Gallery of Modern Art (1.8 km)", "राष्ट्रीय आधुनिक कला संग्रहालय (1.8 किमी)"),
                LocalizedText("Humayun's Tomb UNESCO Site (5 km)", "हुमायूँ का मकबरा (5 किमी)")
            ),
            latitude = 28.6119,
            longitude = 77.2193,
            rating = 4.7,
            wikiTitle = "National_Museum,_New_Delhi",
            commonsQuery = "National Museum New Delhi sculpture gallery"
        ),
        TouristPlace(
            id = "in_csmvs_mumbai",
            country = Country.INDIA,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("Chhatrapati Shivaji Maharaj Vastu Sangrahalaya", "छत्रपति शिवाजी महाराज वास्तु संग्रहालय"),
            region = LocalizedText("Kala Ghoda, Mumbai", "काला घोड़ा, मुंबई"),
            tagline = LocalizedText(
                "Indo-Saracenic architectural gem preserving art, archaeology & natural history",
                "इंडो-सारासेनिक वास्तुकला में कला, पुरातत्व और प्राकृतिक इतिहास की भव्य धरोहर"
            ),
            overview = LocalizedText(
                "Set amid tranquil palm-shaded gardens in South Mumbai's historic Kala Ghoda arts precinct, Chhatrapati Shivaji Maharaj Vastu Sangrahalaya (CSMVS) is one of India's most celebrated encyclopedic museums. Its grand basalt building, topped by an iconic white tiled dome inspired by Bijapur's Gol Gumbaz, houses over 50,000 artworks.\n\n" +
                    "Inside its airy arcaded halls, visitors encounter 6th-century sculptures from Elephanta Caves, exquisite Pahari and Rajasthani miniature paintings, Maratha royal armor, Himalayan Buddhist bronzes, Japanese ceramics, and vibrant natural history dioramas.\n\n" +
                    "A thoughtfully designed Children's Museum nestled in the lush garden courtyard makes the museum engaging for travelers of every generation.",
                "दक्षिण मुंबई के ऐतिहासिक काला घोड़ा कला क्षेत्र में हरे-भरे उद्यानों के मध्य स्थित छत्रपति शिवाजी महाराज वास्तु संग्रहालय भारत के सबसे प्रतिष्ठित संग्रहालयों में से एक है। बीजापुर के गोल गुंबज से प्रेरित इसके भव्य श्वेत गुंबद और बेसाल्ट पाषाण भवन में 50,000 से अधिक दुर्लभ कलाकृतियाँ संग्रहीत हैं।\n\n" +
                    "इसकी भव्य दीर्घाओं में एलीफेंटा गुफाओं की 6वीं सदी की मूर्तियाँ, पहाड़ी व राजस्थानी लघुचित्र, मराठा शस्त्रागार, हिमालयी कांस्य प्रतिमाएँ और प्राकृतिक इतिहास के आकर्षक मॉडल प्रदर्शित हैं।\n\n" +
                    "उद्यान परिसर में बना विशेष बाल संग्रहालय इसे हर आयु वर्ग के यात्रियों के लिए ज्ञानवर्धक और रोचक बनाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Conceived by prominent Mumbai citizens in 1904 to establish a public museum worthy of the city, its foundation stone was laid in 1905 and designed by renowned architect George Wittet, who also created the nearby Gateway of India. Initially serving as a military hospital during World War I, the museum formally opened to the public in January 1922 and was renamed in 1998 in honor of Chhatrapati Shivaji Maharaj.",
                "मुंबई के प्रबुद्ध नागरिकों की पहल पर 1905 में इस भवन की नींव रखी गई और इसके प्रसिद्ध वास्तुकार जॉर्ज विटेट थे, जिन्होंने गेटवे ऑफ इंडिया का भी डिज़ाइन तैयार किया था। प्रथम विश्व युद्ध में सैन्य अस्पताल के रूप में सेवा देने के बाद जनवरी 1922 में यह जनसामान्य के लिए खुला और 1998 में छत्रपति शिवाजी महाराज के सम्मान में इसका वर्तमान नामकरण हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Recognized as part of Mumbai's UNESCO Victorian Gothic and Art Deco Ensembles and winner of the UNESCO Asia-Pacific Heritage Award of Excellence, CSMVS leads global museum collaborations with institutions like the British Museum and Metropolitan Museum of Art. Surrounded by Jehangir Art Gallery, heritage bookshops, and Kala Ghoda cafés, it forms Mumbai's liveliest cultural hub.",
                "मुंबई के यूनेस्को विश्व धरोहर परिसर का अभिन्न अंग और यूनेस्को एशिया-प्रशांत विरासत पुरस्कार विजेता यह संग्रहालय विश्व के शीर्ष संग्रहालयों के साथ अंतरराष्ट्रीय प्रदर्शनियाँ आयोजित करता है। जहांगीर आर्ट गैलरी और काला घोड़ा के ऐतिहासिक कैफे के बीच यह मुंबई का सबसे जीवंत सांस्कृतिक केंद्र है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pause beneath the soaring central rotunda dome before exploring the Sculpture, Miniature Painting, and Arms & Armor galleries.\n• Visit the Himalayan Art and Decorative Arts wings showcasing ivory carvings, jade, and textiles.\n• Explore the adjacent Jehangir Art Gallery, Horniman Circle, and Gateway of India on a single heritage walk.\n• Stop by the museum's garden bookshop for beautifully illustrated volumes on Indian art and Mumbai history.",
                "• केंद्रीय गुंबद के भव्य स्थापत्य को निहारें और मूर्तिकला, लघुचित्र व मराठा शस्त्रागार दीर्घा अवश्य देखें।\n• हिमालयी कला और सजावटी कला दीर्घाओं में प्राचीन कांस्य, जेड और वस्त्र कला का अवलोकन करें।\n• पास ही स्थित जहांगीर आर्ट गैलरी, हॉर्निमन सर्कल और गेटवे ऑफ इंडिया की पैदल हेरिटेज वॉक करें।\n• संग्रहालय की उद्यान पुस्तकशाला से भारतीय कला व इतिहास पर सुंदर पुस्तकें देखें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Best October to March)", "वर्ष भर (अक्टूबर से मार्च सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("Chhatrapati Shivaji Maharaj Terminus (CSMT) and Churchgate Station are both 1.5 km away.", "सीएसएमटी (CSMT) और चर्चगेट रेलवे स्टेशन दोनों मात्र 1.5 किमी दूर हैं।"),
                flight = LocalizedText("Chhatrapati Shivaji Maharaj International Airport (BOM) is 23 km via Bandra–Worli Sea Link.", "मुंबई अंतरराष्ट्रीय हवाई अड्डा (BOM) सी-लिंक मार्ग से 23 किमी दूर है।"),
                bus = LocalizedText("BEST buses stop right outside at Regal Cinema / Kala Ghoda circle.", "बेस्ट (BEST) की बसें सीधे रीगल सिनेमा / काला घोड़ा द्वार पर रुकती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gateway of India (800 m)", "गेटवे ऑफ इंडिया (800 मीटर)"),
                LocalizedText("Jehangir Art Gallery (100 m)", "जहांगीर आर्ट गैलरी (100 मीटर)"),
                LocalizedText("Marine Drive Promenade (1.6 km)", "मरीन ड्राइव (1.6 किमी)")
            ),
            latitude = 18.9269,
            longitude = 72.8326,
            rating = 4.8,
            wikiTitle = "Chhatrapati_Shivaji_Maharaj_Vastu_Sangrahalaya",
            commonsQuery = "Chhatrapati Shivaji Maharaj Vastu Sangrahalaya Mumbai"
        ),
        TouristPlace(
            id = "in_khajuraho",
            country = Country.INDIA,
            category = PlaceCategory.HISTORICAL_MONUMENTS,
            name = LocalizedText("Khajuraho Group of Monuments", "खजुराहो के ऐतिहासिक मंदिर"),
            region = LocalizedText("Chhatarpur, Madhya Pradesh", "छतरपुर, मध्य प्रदेश"),
            tagline = LocalizedText(
                "UNESCO sandstone Nagara temples celebrating life, devotion & sublime sculpture",
                "नागर शैली के अद्भुत पाषाण मंदिरों में जीवन, भक्ति और मूर्तिकला का सर्वोच्च सौंदर्य"
            ),
            overview = LocalizedText(
                "Rising like sculpted mountain peaks across manicured emerald lawns in Bundelkhand, the Khajuraho Group of Monuments represents the pinnacle of medieval Indian temple architecture. Crafted from warm buff, pink, and pale yellow sandstone without mortar, these Nagara-style shrines soar with cascading shikhara spires that mirror Mount Kailash.\n\n" +
                    "While renowned globally for graceful carvings celebrating human affection and harmony, the vast majority of Khajuraho's thousands of sculptures portray daily medieval life—musicians, dancers, royal processions, celestial apsaras, farmers, and Hindu and Jain deities.\n\n" +
                    "The crowning Kandariya Mahadeva Temple in the Western Group alone features over 800 intricately chiseled figures alive with movement and expression.",
                "बुंदेलखंड के हरे-भरे उद्यानों में पर्वत शिखरों समान उठते खजुराहो के मंदिर मध्यकालीन भारतीय नागर स्थापत्य कला के चरम उत्कर्ष का प्रतिनिधित्व करते हैं। बिना चूने के हल्के गुलाबी और पीले बलुआ पत्थर को जोड़कर बनाए गए इन मंदिरों के शिखर कैलाश पर्वत की भव्यता दर्शाते हैं।\n\n" +
                    "यद्यपि ये मंदिर अपनी संवेदनशील शिल्पकला के लिए विश्व प्रसिद्ध हैं, किंतु इनकी अधिकांश मूर्तियाँ तत्कालीन समाज—नर्तकियों, संगीतकारों, अप्सराओं, शाही जुलूसों और हिंदू व जैन देवी-देवताओं के जीवन को सजीव रूप में दर्शाती हैं।\n\n" +
                    "पश्चिमी समूह का कंदरिया महादेव मंदिर अकेले 800 से अधिक जीवंत और भावपूर्ण मूर्तियों से अलंकृत है।"
            ),
            historyAndOrigin = LocalizedText(
                "Built during a remarkable creative century between 950 and 1050 CE by the Chandela Rajput dynasty—notably rulers Yashovarman, Dhanga, and Vidyadhara—Khajuraho originally boasted 85 grand temples spanning Hindu and Jain faiths. Protected for centuries by dense central Indian forests after the dynasty shifted its capital, the site was rediscovered in 1838 by British surveyor T. S. Burt; 25 magnificent temples survive today.",
                "चंदेल राजवंश के शासकों—विशेष रूप से यशोवर्मन, धंग और विद्याधर—ने 950 से 1050 ईस्वी के मध्य इस अद्वितीय कला नगरी में हिंदू और जैन धर्म के 85 भव्य मंदिरों का निर्माण कराया। सदियों तक घने जंगलों में सुरक्षित रहने के बाद 1838 में इसकी पुनः खोज हुई और आज 25 भव्य मंदिर सुरक्षित अवस्था में विद्यमान हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "A proud UNESCO World Heritage Site, Khajuraho hosts the world-famous Khajuraho Dance Festival every February, where maestros of Bharatanatyam, Kathak, Odissi, and Kuchipudi perform beneath floodlit 1,000-year-old temples. Surrounded by tranquil Bundelkhand villages and nearby Panna Tiger Reserve, it offers an unforgettable blend of heritage and nature.",
                "यूनेस्को विश्व धरोहर खजुराहो में प्रत्येक फरवरी में विश्व प्रसिद्ध 'खजुराहो नृत्य समारोह' आयोजित होता है, जहाँ एक हजार वर्ष पुराने रोशन मंदिरों की पृष्ठभूमि में भारत के शीर्ष शास्त्रीय नर्तक प्रस्तुति देते हैं। पास ही स्थित पन्ना टाइगर रिजर्व इसे विरासत और वन्यजीव का अनोखा संगम बनाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hire an accredited heritage guide or audio tour in the Western Group to decode the rich symbolism of Kandariya Mahadeva and Lakshmana temples.\n• Do not skip the serene Eastern Group of exquisite Jain temples including Parsvanatha and Adinatha.\n• Watch the evocative evening Sound & Light narration inside the Western Group gardens.\n• Combine your visit with dramatic Raneh Falls canyon and a safari at Panna National Park.",
                "• कंदरिया महादेव और लक्ष्मण मंदिर की मूर्तियों के गहरे प्रतीकवाद को समझने के लिए प्रमाणित गाइड या ऑडियो गाइड लें।\n• पूर्वी समूह के शांत और अत्यंत सुंदर पार्श्वनाथ व आदिनाथ जैन मंदिरों के दर्शन अवश्य करें।\n• पश्चिमी समूह उद्यान में संध्याकालीन लाइट एंड साउंड प्रस्तुति का आनंद लें।\n• समीप स्थित रनेह जलप्रपात की घाटी और पन्ना राष्ट्रीय उद्यान की सफारी भी शामिल करें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Dance Festival in February)", "अक्टूबर से मार्च (फरवरी में नृत्य समारोह)"),
            howToReach = HowToReach(
                train = LocalizedText("Khajuraho Railway Station (KURJ) is 7 km away with direct Vande Bharat and express trains from Delhi, Agra, and Varanasi.", "खजुराहो रेलवे स्टेशन (KURJ) 7 किमी दूर है, जहाँ दिल्ली, आगरा और वाराणसी से सीधी ट्रेनें चलती हैं।"),
                flight = LocalizedText("Khajuraho Airport (HJR) lies just 5 km from the temples with seasonal flights from Delhi and Varanasi.", "खजुराहो हवाई अड्डा (HJR) मंदिरों से मात्र 5 किमी दूर है।"),
                bus = LocalizedText("MP Tourism and intercity buses connect Jhansi, Orchha, Satna, and Panna to Khajuraho.", "झाँसी, ओरछा, सतना और पन्ना से नियमित बसें उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Raneh Falls Volcanic Canyon (20 km)", "रनेह जलप्रपात घाटी (20 किमी)"),
                LocalizedText("Panna National Park (25 km)", "पन्ना राष्ट्रीय उद्यान (25 किमी)"),
                LocalizedText("Ken Gharial Sanctuary (22 km)", "केन घड़ियाल अभयारण्य (22 किमी)")
            ),
            latitude = 24.8318,
            longitude = 79.9199,
            rating = 4.9,
            wikiTitle = "Khajuraho_Group_of_Monuments",
            commonsQuery = "Khajuraho temple Kandariya Mahadeva sculpture"
        ),
        TouristPlace(
            id = "in_meenakshi_temple",
            country = Country.INDIA,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Meenakshi Amman Temple", "मीनाक्षी अम्मन मंदिर"),
            region = LocalizedText("Madurai, Tamil Nadu", "मदुरै, तमिलनाडु"),
            tagline = LocalizedText(
                "Kaleidoscopic Dravidian masterpiece crowned by 14 towering sculpted gopurams",
                "14 गगनचुंबी रंगीन गोपुरमों से सुसज्जित दक्षिण भारतीय द्रविड़ स्थापत्य का अद्भुत केंद्र"
            ),
            overview = LocalizedText(
                "Anchoring the historic lotus-shaped city of Madurai along the Vaigai River, the Arulmigu Meenakshi Sundareswarar Temple is one of the grandest living temples in the world. Fourteen monumental gateway towers (gopurams), rising up to 52 meters and encrusted with more than 33,000 vibrantly painted stucco sculptures of deities, celestial dancers, and mythical beasts, blaze brilliantly against the southern sky.\n\n" +
                    "Inside its 14-acre walled sanctuary lie tranquil Golden Lotus Tank (Porthamarai Kulam), sacred shrines of Goddess Meenakshi (Parvati) and Lord Sundareswarar (Shiva), and the awe-inspiring Thousand-Pillar Hall (Ayiram Kaal Mandapam) carved with musical granite columns.\n\n" +
                    "Every corridor hums with jasmine garlands, temple lamps, nadaswaram melodies, and timeless Tamil devotion.",
                "वैगई नदी के तट पर कमल के आकार में बसे प्राचीन मदुरै नगर के हृदय में स्थित मीनाक्षी सुंदरेश्वर मंदिर विश्व के सबसे भव्य जीवंत मंदिरों में से एक है। 52 मीटर तक ऊँचे 14 विशाल गोपुरम—जिन पर 33,000 से अधिक रंगीन मूर्तियाँ उकेरी गई हैं—दक्षिणी आकाश में अद्भुत छटा बिखेरते हैं।\n\n" +
                    "14 एकड़ में फैले इस पावन परिसर में स्वर्ण कमल सरोवर (पोर्थामरई कुलम), देवी मीनाक्षी और भगवान सुंदरेश्वर के गर्भगृह तथा प्रसिद्ध 'हजार स्तंभ मंडप' स्थित हैं, जहाँ के पाषाण स्तंभों से मधुर संगीत गूँजता है।\n\n" +
                    "मंदिर के गलियारों में मोगरे के फूलों की सुगंध, दीपों का प्रकाश और नादस्वरम की मधुर ध्वनि अद्वितीय आध्यात्मिक वातावरण रचती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Revered in Tamil Sangam literature dating back over 2,000 years, Madurai's sacred shrine was originally patronized by the Pandyan kings. Following 14th-century disruptions, the magnificent complex seen today was rebuilt and dramatically expanded in the 16th and 17th centuries under the Nayak dynasty, especially King Thirumalai Nayak, who commissioned its grandest mandapams and towering gopurams.",
                "2,000 वर्ष से अधिक प्राचीन तमिल संगम साहित्य में वर्णित इस मंदिर को प्रारंभ में पांड्य राजाओं का संरक्षण प्राप्त था। 16वीं और 17वीं शताब्दी में नायक राजवंश—विशेषकर राजा तिरुमलाई नायक—ने इसका भव्य पुनर्निर्माण और विस्तार कराया, जिससे वर्तमान विशाल गोपुरम और मंडप अस्तित्व में आए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Meenakshi Amman Temple welcomes tens of thousands of pilgrims and admirers of Dravidian architecture daily. Every April–May, the grand Chithirai Thiruvizha festival celebrates the celestial wedding of Goddess Meenakshi and Lord Sundareswarar with colossal temple chariots and vibrant folk music filling Madurai's concentric streets.",
                "आज भी मीनाक्षी अम्मन मंदिर प्रतिदिन हजारों श्रद्धालुओं और स्थापत्य प्रेमियों का स्वागत करता है। अप्रैल-मई में आयोजित होने वाले भव्य 'चिथिरई उत्सव' में देवी मीनाक्षी और भगवान सुंदरेश्वर का दिव्य विवाह विशाल रथयात्रा और लोक संगीत के साथ मनाया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Admire the towering South Gopuram—the tallest and most richly sculpted gateway—from the bustling outer Chithirai streets.\n• Do not miss the Thousand-Pillar Hall (Ayiram Kaal Mandapam) and the sacred Golden Lotus Tank inside.\n• Experience the atmospheric evening Palliarai procession accompanied by traditional temple music.\n• Dress modestly covering shoulders and knees, and savor Madurai's famous jigarthanda and jasmine markets nearby.",
                "• बाहरी चितिरई गलियों से सबसे ऊँचे और भव्य दक्षिणी गोपुरम की शिल्पकला अवश्य निहारें।\n• मंदिर के भीतर हजार स्तंभ मंडप और स्वर्ण कमल सरोवर के दर्शन न भूलें।\n• रात्रि में पारंपरिक वाद्ययंत्रों के साथ होने वाली पावन पल्लियाराई शोभायात्रा का अनुभव लें।\n• शालीन पारंपरिक वस्त्र पहनें और मदुरै के प्रसिद्ध 'जिगरथंडा' व मोगरा फूल बाजार का आनंद लें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Chithirai Festival in April)", "अक्टूबर से मार्च (अप्रैल में चिथिरई उत्सव)"),
            howToReach = HowToReach(
                train = LocalizedText("Madurai Junction (MDU) is just 1.5 km away with superfast trains from Chennai, Bengaluru, and Rameswaram.", "मदुरै जंक्शन (MDU) मंदिर से मात्र 1.5 किमी दूर है।"),
                flight = LocalizedText("Madurai Airport (IXM) is 12 km south with direct links to Chennai, Bengaluru, Mumbai, and Colombo.", "मदुरै हवाई अड्डा (IXM) 12 किमी दूर है जहाँ भारत के प्रमुख शहरों व कोलंबो से उड़ानें हैं।"),
                bus = LocalizedText("SETC and TNSTC buses connect Madurai seamlessly to Kanyakumari, Rameswaram, Kodaikanal, and Kochi.", "कन्याकुमारी, रामेश्वरम, कोडाइकनाल और कोच्चि से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Thirumalai Nayakkar Mahal (1.2 km)", "तिरुमलाई नायक महल (1.2 किमी)"),
                LocalizedText("Gandhi Memorial Museum (3.5 km)", "गांधी स्मारक संग्रहालय (3.5 किमी)"),
                LocalizedText("Alagar Kovil Hill Temple (21 km)", "अलगार कोविल मंदिर (21 किमी)")
            ),
            latitude = 9.9195,
            longitude = 78.1193,
            rating = 4.9,
            wikiTitle = "Meenakshi_Temple",
            commonsQuery = "Meenakshi Amman Temple Madurai gopuram"
        ),
        TouristPlace(
            id = "in_sundarbans",
            country = Country.INDIA,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Sundarbans National Park", "सुंदरबन राष्ट्रीय उद्यान"),
            region = LocalizedText("South 24 Parganas, West Bengal", "दक्षिण 24 परगना, पश्चिम बंगाल"),
            tagline = LocalizedText(
                "World's largest tidal mangrove forest and mystical domain of swimming Bengal tigers",
                "विश्व का सबसे बड़ा मैंग्रोव वन और तैरने वाले रॉयल बंगाल टाइगर का रहस्यमयी डेल्टा"
            ),
            overview = LocalizedText(
                "Formed where the mighty Ganga, Brahmaputra, and Meghna rivers fan out into the Bay of Bengal, the Sundarbans is the largest contiguous tidal mangrove ecosystem on Earth. A surreal labyrinth of narrow creeks, mudflats, and emerald islands crowned by Sundari trees shifts shape twice every day with the rising and falling ocean tides.\n\n" +
                    "Unlike overland jeep reserves, exploring the Sundarbans happens entirely by wooden motorboat gliding silently through misty waterways. Here live the legendary amphibious Royal Bengal Tigers—remarkably adapted to swimming across wide tidal rivers—alongside estuarine crocodiles, Irrawaddy river dolphins, spotted deer, and vivid kingfishers.\n\n" +
                    "Watchtowers at Sajnekhali, Sudhanyakhali, and Dobanki Canopy Walk open dramatic vistas over this ancient coastal wilderness.",
                "गंगा, ब्रह्मपुत्र और मेघना नदियों के विशाल डेल्टा पर बना सुंदरबन पृथ्वी का सबसे बड़ा मैंग्रोव वन पारिस्थितिकी तंत्र है। सुंदरी वृक्षों से ढके सैकड़ों हरे द्वीपों और संकरी खाड़ियों का यह रहस्यमयी संसार दिन में दो बार समुद्री ज्वार-भाटे के साथ अपना रूप बदलता है।\n\n" +
                    "अन्य राष्ट्रीय उद्यानों के विपरीत, सुंदरबन की सफारी पूरी तरह शांत जलमार्गों पर नाव द्वारा की जाती है। यहाँ के अद्वितीय रॉयल बंगाल टाइगर चौड़ी नदियों को तैरकर पार करने में निपुण हैं। इसके साथ खारे पानी के मगरमच्छ, डॉल्फिन, चीतल और रंग-बिरंगे किंगफिशर पक्षी भी देखने को मिलते हैं।\n\n" +
                    "सजनेखाली, सुधान्याखाली और दोबांकी कैनोपी वॉक के वॉचटावरों से इस अनोखे जंगल का विहंगम दृश्य दिखाई देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Named after the abundant Sundari (Heritiera fomes) mangrove trees that anchor its muddy islands, the Sundarbans has sheltered coastal communities and wildlife for millennia. Designated a Project Tiger Reserve in 1973, a National Park in 1984, and a UNESCO World Heritage Site in 1987, the forest also serves as an irreplaceable natural shield protecting eastern India from Bay of Bengal cyclones.",
                "यहाँ बहुतायत में पाए जाने वाले 'सुंदरी' मैंग्रोव वृक्षों के कारण इसका नाम सुंदरबन पड़ा। 1973 में इसे टाइगर रिजर्व, 1984 में राष्ट्रीय उद्यान और 1987 में यूनेस्को विश्व धरोहर घोषित किया गया। यह मैंग्रोव वन पूर्वी भारत को समुद्री चक्रवातों से बचाने वाली अमूल्य प्राकृतिक ढाल भी है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Sundarbans travel revolves around responsible community-led boat safaris, local village homestays, and cultural immersion into the folklore of Bonbibi—the revered forest goddess prayed to by both Hindu and Muslim honey collectors and fishermen before entering the creeks. Travelers savor fresh Bengali cuisine aboard quiet houseboats under star-strewn skies.",
                "आज सुंदरबन में स्थानीय समुदाय द्वारा संचालित इको-बोट सफारी और ग्राम होमस्टे को बढ़ावा दिया जाता है। यहाँ की अनूठी लोकसंस्कृति में हिंदू और मुस्लिम दोनों समुदायों के मछुआरे व शहद संग्राहक जंगल में प्रवेश से पहले वनदेवी 'बनबीबी' की प्रार्थना करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk along the elevated Dobanki Canopy Walk for safe treetop views over mangrove creeks and deer clearings.\n• Visit Sajnekhali Mangrove Interpretation Centre and spot up to seven species of jewel-colored kingfishers.\n• Carry binoculars, insect repellent, and a light windbreaker for breezy river deck mornings.\n• Experience a local Bonbibi folk performance and taste authentic wild Sundarbans honey and Bengali dishes.",
                "• मैंग्रोव जंगल और वन्यजीवों को सुरक्षित ऊँचाई से देखने के लिए दोबांकी कैनोपी वॉक पर अवश्य चलें।\n• सजनेखाली मैंग्रोव केंद्र जाएँ और किंगफिशर पक्षियों की दुर्लभ प्रजातियाँ देखें।\n• नाव के डेक पर सुबह की ठंडी हवा के लिए हल्की जैकेट, दूरबीन और मच्छर रोधी क्रीम साथ रखें।\n• स्थानीय बनबीबी लोक प्रस्तुति देखें और शुद्ध जंगली सुंदरबन शहद का स्वाद लें।"
            ),
            bestTimeToVisit = LocalizedText("November to March (Cool & Calm Tides)", "नवंबर से मार्च (शीतल व शांत मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Canning Station (CG) is 48 km from Kolkata Sealdah, followed by a 1-hr road transfer to Godkhali ferry jetty.", "कोलकाता सियालदह से कैनिंग स्टेशन (CG) लोकल ट्रेन द्वारा पहुँचें, फिर गोदखाली जेटी तक 1 घंटे की यात्रा करें।"),
                flight = LocalizedText("Netaji Subhas Chandra Bose International Airport, Kolkata (CCU) is ~110 km from Godkhali jetty.", "कोलकाता अंतरराष्ट्रीय हवाई अड्डा (CCU) गोदखाली जेटी से लगभग 110 किमी दूर है।"),
                bus = LocalizedText("Direct tour vehicles and buses depart Kolkata Esplanade to Godkhali, gateway to Sundarbans boats.", "कोलकाता से गोदखाली जेटी तक नियमित वाहन व टूर बसें चलती हैं, जहाँ से नाव सफारी शुरू होती है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Sajnekhali Watchtower & Museum (Boat)", "सजनेखाली वॉचटावर (नाव द्वारा)"),
                LocalizedText("Dobanki Canopy Walk (Boat)", "दोबांकी कैनोपी वॉक (नाव द्वारा)"),
                LocalizedText("Sudhanyakhali Sweet-Water Pond (Boat)", "सुधान्याखाली वॉचटावर (नाव द्वारा)")
            ),
            latitude = 21.9497,
            longitude = 88.9468,
            rating = 4.7,
            wikiTitle = "Sundarbans_National_Park",
            commonsQuery = "Sundarbans National Park mangrove forest boat"
        ),
        TouristPlace(
            id = "in_shimla",
            country = Country.INDIA,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Shimla & Jakhoo Ridge", "शिमला एवं जाखू पर्वत"),
            region = LocalizedText("Himachal Pradesh", "हिमाचल प्रदेश"),
            tagline = LocalizedText(
                "Heritage Himalayan ridge of pine promenades, Neo-Gothic architecture & Toy Train",
                "देवदार की वादियों, ऐतिहासिक मॉल रोड और कालका-शिमला टॉय ट्रेन की पहाड़ी राजधानी"
            ),
            overview = LocalizedText(
                "Sprawled gracefully across seven forested Himalayan spurs at 2,200 meters, Shimla blends crisp cedar-scented mountain air with enduring colonial-era architecture and lively Himachali warmth. At its pedestrian-only heart, The Ridge and Mall Road invite unhurried strolls past pastel-yellow Christ Church, timber-framed Gaiety Theatre, and sweeping views of distant snow ranges.\n\n" +
                    "Towering above town at 2,455 meters sits pine-clad Jakhoo Hill, crowned by an ancient Hanuman temple and commanding vistas across the Shivaliks.\n\n" +
                    "Arriving aboard the UNESCO-listed Kalka–Shimla narrow-gauge railway—threading through 102 stone tunnels and over 800 arched bridges—makes the journey itself an unforgettable Himalayan classic.",
                "2,200 मीटर की ऊँचाई पर सात हरी-भरी पहाड़ियों पर बसा शिमला देवदार की ठंडी हवा, ऐतिहासिक स्थापत्य और जीवंत हिमाचली संस्कृति का अद्भुत संगम है। पैदल चलने के लिए आरक्षित 'द रिज' और 'मॉल रोड' पर ऐतिहासिक क्राइस्ट चर्च, गेयटी थिएटर और दूर चमकते हिमशिखरों के दृश्य मन मोह लेते हैं।\n\n" +
                    "नगर के सर्वोच्च बिंदु जाखू पर्वत (2,455 मीटर) पर प्राचीन हनुमान मंदिर स्थित है, जहाँ से चारों ओर की वादियों का भव्य नजारा दिखता है।\n\n" +
                    "102 सुरंगों और 800 से अधिक पुलों से गुजरती यूनेस्को विश्व धरोहर कालका-शिमला टॉय ट्रेन की यात्रा अपने आप में एक यादगार अनुभव है।"
            ),
            historyAndOrigin = LocalizedText(
                "Named after Goddess Shyamala Devi, an incarnation of Kali revered in the hills, Shimla evolved from a tranquil mountain village into the official summer capital of British India in 1864. Historic landmarks like the Scottish-baronial Viceregal Lodge (now Indian Institute of Advanced Study) witnessed pivotal chapters of modern Indian history, while the iconic Kalka–Shimla Railway opened in 1903.",
                "पहाड़ियों की अधिष्ठात्री देवी श्यामला देवी के नाम पर बसा शिमला 1864 में ब्रिटिश भारत की ग्रीष्मकालीन राजधानी बना। यहाँ स्थित भव्य वायसरीगल लॉज (वर्तमान भारतीय उच्च अध्ययन संस्थान) आधुनिक भारत के कई ऐतिहासिक निर्णयों का साक्षी रहा है। प्रसिद्ध कालका-शिमला रेलवे की शुरुआत 1903 में हुई थी।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Shimla serves as Himachal Pradesh's vibrant capital, buzzing with historic bakeries, Lakkar Bazaar woodcraft artisans, winter ice-skating traditions, and serene cedar forest trails around Mashobra and Kufri. Whether bathed in crisp spring sunshine or draped in magical January snow, its walkable charm remains timeless.",
                "आज शिमला हिमाचल प्रदेश की जीवंत राजधानी है, जहाँ की ऐतिहासिक बेकरियाँ, लक्कड़ बाजार की काष्ठकला, शीतकालीन आइस-स्केटिंग और मशोबरा व कुफरी की शांत देवदार पगडंडियाँ यात्रियों को बार-बार आकर्षित करती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Ride the heritage Kalka–Shimla Toy Train (Vistadome or Shivalik Deluxe) for breathtaking valley viaducts and tunnels.\n• Stroll The Ridge at twilight as Christ Church glows warmly against alpine skies, then explore woodcrafts at Lakkar Bazaar.\n• Tour the stately Viceregal Lodge (Indian Institute of Advanced Study) set amid manicured Himalayan gardens.\n• Ride the scenic ropeway up to Jakhoo Temple and take a short forest excursion to Kufri or Mashobra.",
                "• खूबसूरत पुलों और सुरंगों के रोमांच हेतु कालका-शिमला टॉय ट्रेन की यात्रा अवश्य करें।\n• संध्या समय द रिज पर क्राइस्ट चर्च की सुनहरी रोशनी निहारें और लक्कड़ बाजार में पारंपरिक काष्ठशिल्प देखें।\n• सुंदर उद्यानों के बीच स्थित ऐतिहासिक वायसरीगल लॉज (IIAS) का भ्रमण करें।\n• रोपवे से जाखू हनुमान मंदिर के दर्शन करें और पास के कुफरी या मशोबरा की वादियों में जाएँ।"
            ),
            bestTimeToVisit = LocalizedText("March to June & December to February (Snowfall)", "मार्च से जून और दिसंबर से फरवरी (बर्फबारी)"),
            howToReach = HowToReach(
                train = LocalizedText("Shimla Station (SML) connects directly to Kalka (KLK) via the UNESCO narrow-gauge Toy Train (5 hrs).", "शिमला स्टेशन (SML) यूनेस्को टॉय ट्रेन द्वारा कालका जंक्शन (KLK) से जुड़ा है।"),
                flight = LocalizedText("Shimla Airport at Jubbarhatti (SLV) is 22 km away; Chandigarh Airport (IXC) is 115 km.", "जुब्बरहट्टी शिमला एयरपोर्ट (SLV) 22 किमी और चंडीगढ़ एयरपोर्ट 115 किमी दूर है।"),
                bus = LocalizedText("Frequent HRTC Volvo buses run daily from Delhi (345 km) and Chandigarh (115 km).", "दिल्ली (345 किमी) और चंडीगढ़ (115 किमी) से नियमित वोल्वो बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jakhoo Hanuman Temple (2.5 km)", "जाखू हनुमान मंदिर (2.5 किमी)"),
                LocalizedText("Viceregal Lodge / IIAS (3.5 km)", "वायसरीगल लॉज (3.5 किमी)"),
                LocalizedText("Kufri Alpine Ridge (16 km)", "कुफरी पर्वतीय क्षेत्र (16 किमी)")
            ),
            latitude = 31.1048,
            longitude = 77.1734,
            rating = 4.7,
            wikiTitle = "Shimla",
            commonsQuery = "Shimla Ridge Christ Church Himachal"
        )
    )
}
