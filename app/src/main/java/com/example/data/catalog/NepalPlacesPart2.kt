package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object NepalPlacesPart2 {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "np_bardia",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Bardia National Park", "बर्दिया राष्ट्रीय उद्यान"),
            region = LocalizedText("Bardiya, Far-Western Terai Nepal", "बर्दिया, सुदूर-पश्चिम नेपाल"),
            tagline = LocalizedText(
                "Untamed wilderness along the Karnali River renowned for wild Bengal tigers & river dolphins",
                "कर्णाली नदी के किनारे रॉयल बंगाल टाइगर और गंगा डॉल्फिन का शांत, अछूता अभयारण्य"
            ),
            overview = LocalizedText(
                "Stretching across 968 square kilometers of pristine riverine plains in Nepal's far west, Bardia National Park is the largest and least-crowded wilderness reserve in the Nepalese Terai. Fed by the braided emerald channels of the mighty Karnali and Babai rivers, its vast grasslands and tall sal woodlands feel wonderfully wild and untouched.\n\n" +
                    "Bardia is famous among wildlife photographers for offering some of South Asia's best opportunities to spot wild Royal Bengal Tigers along quiet riverbank trails, alongside one-horned rhinos, towering wild Asian elephants, swamp deer, and rare Gangetic river dolphins.\n\n" +
                    "Staying in eco-lodges around Thakurdwara village pairs unhurried safari days with heartfelt Western Tharu village hospitality.",
                "सुदूर-पश्चिम नेपाल में 968 वर्ग किमी क्षेत्र में फैला बर्दिया राष्ट्रीय उद्यान तराई का सबसे बड़ा और शांत वन्यजीव अभयारण्य है। कर्णाली और बबई नदियों की निर्मल धाराओं से सिंचित इसके विशाल घास के मैदान और घने साल वन आज भी पूरी तरह प्राकृतिक और भीड़-रहित हैं।\n\n" +
                    "वन्यजीव प्रेमियों के बीच बर्दिया रॉयल बंगाल टाइगर के शानदार दर्शन के लिए प्रसिद्ध है, जहाँ एक सींग वाले गैंडे, जंगली एशियाई हाथी, बारहसिंगा और दुर्लभ गंगा डॉल्फिन भी निवास करती हैं।\n\n" +
                    "ठाकुरद्वारा गाँव के शांत इको-लॉज में ठहरकर पश्चिमी थारू समुदाय की आत्मीय संस्कृति का अनुभव मिलता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally safeguarded as the Royal Karnali Wildlife Reserve in 1969 and expanded in 1976 to protect declining tiger and barasingha habitats, the region was elevated to full National Park status in 1988. Successful rhino translocations from Chitwan and dedicated anti-poaching partnerships have helped Bardia triple its wild tiger population over the last decade.",
                "1969 में शाही कर्णाली वन्यजीव अभयारण्य के रूप में सुरक्षित किए गए इस क्षेत्र को 1988 में पूर्ण राष्ट्रीय उद्यान का दर्जा मिला। चितवन से गैंडों के सफल स्थानांतरण और स्थानीय संरक्षण प्रयासों से पिछले दशक में यहाँ बाघों की संख्या तीन गुनी हो गई है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Bardia is celebrated as Nepal's secret wildlife haven for travelers seeking authentic, uncrowded nature far from busy tourist circuits. Experienced local Tharu naturalists guide walking safaris, silent Karnali River rafting floats, and jeep drives while promoting community-led conservation.",
                "आज बर्दिया भीड़ से दूर शांत और प्रामाणिक वन्यजीव रोमांच चाहने वाले यात्रियों का स्वर्ग है। अनुभवी स्थानीय थारू गाइड यहाँ पैदल सफारी, शांत कर्णाली राफ्टिंग और जीप सफारी कराते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Join a multi-day mix of full-day jeep safari, guided walking safari with two expert naturalists, and a peaceful Karnali River float.\n• Visit the Chisapani Suspension Bridge over the Karnali Gorge for dramatic sunset photography and occasional dolphin sightings.\n• Explore Thakurdwara's Tharu Cultural Museum and hand-painted clay village homes.\n• March through May brings dry riverbanks where tigers frequently rest near cooling streams.",
                "• संपूर्ण अनुभव के लिए जीप सफारी, अनुभवी गाइड के साथ पैदल सफारी और शांत कर्णाली नदी राफ्टिंग अवश्य शामिल करें।\n• कर्णाली नदी पर बने भव्य चिसापानी सस्पेंशन ब्रिज से सूर्यास्त और डॉल्फिन दर्शन का आनंद लें।\n• ठाकुरद्वारा में थारू सांस्कृतिक संग्रहालय और पारंपरिक मिट्टी के चित्रित घर देखें।\n• मार्च से मई के बीच नदियों के किनारे बाघ दर्शन की संभावना सर्वाधिक रहती है।"
            ),
            bestTimeToVisit = LocalizedText("October to May (Peak Tiger Sightings Mar–May)", "अक्टूबर से मई (मार्च से मई बाघ दर्शन हेतु सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("Indian border railheads Rupaidiha / Bahraich (85 km) and Lakhimpur connect smoothly to Nepalgunj.", "भारत का रूपईडीहा/बहराइच रेलवे स्टेशन (85 किमी) नेपालगंज सीमा से जुड़ा है।"),
                flight = LocalizedText("Nepalgunj Airport (KEP) has frequent 50-minute flights from Kathmandu, followed by a 2-hr drive (85 km) to Thakurdwara.", "नेपालगंज हवाई अड्डे (KEP) तक काठमांडू से 50 मिनट की उड़ान लें, फिर 2 घंटे की ड्राइव से ठाकुरद्वारा पहुँचें।"),
                bus = LocalizedText("Overnight deluxe highway coaches run directly from Kathmandu and Pokhara to Ambassa (13 km from park gate).", "काठमांडू और पोखरा से अम्बासा तक सीधी रात्रिकालीन बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Karnali Chisapani Bridge (22 km)", "कर्णाली चिसापानी पुल (22 किमी)"),
                LocalizedText("Tharu Cultural Museum, Thakurdwara (1 km)", "थारू सांस्कृतिक संग्रहालय (1 किमी)"),
                LocalizedText("Blackbuck Conservation Area, Gulariya (45 km)", "कृष्णसार संरक्षण क्षेत्र (45 किमी)")
            ),
            latitude = 28.4500,
            longitude = 81.3500,
            rating = 4.9,
            wikiTitle = "Bardiya_National_Park",
            commonsQuery = "Bardiya National Park Nepal tiger Karnali"
        ),
        TouristPlace(
            id = "np_rara_lake",
            country = Country.NEPAL,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Rara Lake & National Park", "रारा झील एवं राष्ट्रीय उद्यान"),
            region = LocalizedText("Mugu, Karnali Himalayas", "मुगु, कर्णाली हिमालय"),
            tagline = LocalizedText(
                "Sapphire jewel of western Nepal—the country's largest & deepest alpine lake",
                "पश्चिमी हिमालय का नीलम रत्न—नेपाल की सबसे बड़ी और गहरी अल्पाइन झील"
            ),
            overview = LocalizedText(
                "Tucked away at 2,990 meters amid remote snow-dusted pine, spruce, and juniper mountains of northwestern Nepal, Rara Lake is a breathtaking alpine mirror of deep cobalt blue. Spanning 10.8 square kilometers and plunging 167 meters deep, it is Nepal's largest and deepest freshwater lake—often described by poets as a piece of heaven fallen to Earth.\n\n" +
                    "Miraculously shifting shades from emerald to turquoise to deep indigo throughout the day, the crystal-clear lake reflects surrounding Chuchemara peaks without a single bustling town on its shores.\n\n" +
                    "Encircling the water is Rara National Park, Nepal's smallest yet extraordinarily scenic reserve sheltering red pandas, Himalayan black bears, musk deer, and thousands of migratory waterfowl.",
                "उत्तर-पश्चिम नेपाल के दुर्गम चीड़ और देवदार पर्वतों के बीच 2,990 मीटर की ऊँचाई पर स्थित रारा झील गहरे नीलम रंग का अद्भुत हिमालयी दर्पण है। 10.8 वर्ग किमी में फैली और 167 मीटर गहरी यह नेपाल की सबसे बड़ी और गहरी मीठे पानी की झील है, जिसे 'धरती का स्वर्ग' कहा जाता है।\n\n" +
                    "दिन के अलग-अलग प्रहर में इसका निर्मल जल हरे, फ़िरोज़ी और गहरे नीले रंगों में बदलता रहता है और आसपास की बर्फीली चोटियों का स्पष्ट प्रतिबिंब दिखाता है।\n\n" +
                    "चारों ओर फैला रारा राष्ट्रीय उद्यान दुर्लभ रेड पांडा, हिमालयी काले भालू, कस्तूरी मृग और सैकड़ों प्रवासी पक्षियों का सुरक्षित आश्रय है।"
            ),
            historyAndOrigin = LocalizedText(
                "Long revered by remote Karnali mountain communities and immortalized in 1964 when King Mahendra visited and penned his famous poem 'Rara Ki Apsara' (Nymph of Rara), the pristine basin was protected as Rara National Park in 1976 to preserve its unique endemic snow-trout species and high-altitude conifer ecosystems.",
                "कर्णाली के पर्वतीय समुदायों द्वारा सदियों से पूजित इस झील की सुंदरता पर 1964 में राजा महेंद्र ने प्रसिद्ध कविता 'रारा की अप्सरा' लिखी थी। इसकी अद्वितीय पारिस्थितिकी और स्थानीय हिम-मत्स्य प्रजातियों के संरक्षण हेतु 1976 में रारा राष्ट्रीय उद्यान की स्थापना हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Because of its remote northwestern setting, Rara remains blissfully serene and uncrowded. Travelers experience wooden rowboats gliding silently across glass-like waters, horseback trails through wildflower meadows, and authentic Khas mountain village warmth in nearby Murma.",
                "अपनी शांत और एकांत भौगोलिक स्थिति के कारण रारा आज भी भीड़ से एकदम दूर है। यात्री यहाँ शांत नौका विहार, जंगली फूलों के मैदानों में घुड़सवारी और पास के मुरमा गाँव की पारंपरिक पर्वतीय संस्कृति का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hike up to Murma Top (3,630 m) on a clear morning for a jaw-dropping full view of the entire blue lake framed by Saipal and Api peaks.\n• Walk or cycle the gentle 14 km forested loop trail circling Rara's shoreline.\n• Enjoy tranquil wooden boating on the lake and watch migratory ducks gather during crisp autumn days.\n• Pack warm windproof layers year-round—mountain evenings near 3,000 meters turn pleasantly brisk.",
                "• स्वच्छ सुबह मुरमा टॉप (3,630 मीटर) तक पैदल चढ़ाई करें जहाँ से पूरी नीली झील और दूर स्थित हिमशिखर अद्भुत दिखते हैं।\n• झील के चारों ओर बने 14 किमी के शांत वन मार्ग पर पैदल सैर या साइकिलिंग का आनंद लें।\n• झील के कांच जैसे शांत जल में पारंपरिक नाव की सवारी करें।\n• 3,000 मीटर की ऊँचाई के कारण वर्ष भर गर्म कपड़े अवश्य साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("April to June (Wildflowers) & September to November", "अप्रैल से जून (जंगली फूल) और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Travel via Nepalgunj (near Indian border railhead Rupaidiha) onward by flight or mountain road.", "नेपालगंज पहुँचकर वहां से ताल्चा उड़ान या कर्णाली राजमार्ग द्वारा रारा पहुँचें।"),
                flight = LocalizedText("Fly Kathmandu → Nepalgunj → Talcha Airport (Mugu), followed by a scenic 2.5-hour pine-forest hike to Rara Lake.", "काठमांडू से नेपालगंज और फिर ताल्चा एयरपोर्ट (मुगु) के लिए उड़ान लें, जहाँ से 2.5 घंटे की सुंदर पैदल सैर पर रारा झील है।"),
                bus = LocalizedText("Adventurous 4x4 overland jeeps traverse the dramatic Karnali Highway from Surkhet via Jumla to Rara.", "सुर्खेत और जुमला होते हुए कर्णाली राजमार्ग से 4x4 जीप द्वारा रोमांचक सड़क यात्रा की जा सकती है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Murma Top Panoramic Viewpoint (2 hr hike)", "मुरमा टॉप व्यूपॉइंट (2 घंटे पैदल)"),
                LocalizedText("Chuchemara Ridge (4,039 m)", "चुचेमारा पर्वत शिखर (4,039 मीटर)"),
                LocalizedText("Sinja Valley Ancient Khas Capital (55 km)", "सिंजा घाटी प्राचीन खस राजधानी (55 किमी)")
            ),
            latitude = 29.5275,
            longitude = 82.0833,
            rating = 4.9,
            wikiTitle = "Rara_Lake",
            commonsQuery = "Rara Lake Mugu Nepal mountains"
        ),
        TouristPlace(
            id = "np_pokhara",
            country = Country.NEPAL,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Pokhara & Sarangkot", "पोखरा और सारंगकोट"),
            region = LocalizedText("Gandaki Province, Nepal", "गंडकी प्रदेश, नेपाल"),
            tagline = LocalizedText(
                "Mirror-like Phewa Lake reflecting towering Annapurna & Machhapuchhre snow peaks",
                "फेवा झील के शांत जल में अन्नपूर्णा और माछापुच्छ्रे शिखरों का स्वर्णिम प्रतिबिंब"
            ),
            overview = LocalizedText(
                "Set in a lush subtropical valley just 25 kilometers south of the towering Annapurna massif, Pokhara is Nepal's undisputed capital of lakeside tranquility and Himalayan adventure. Nowhere else on Earth do 8,000-meter snow giants rise so dramatically from such a mild, green valley floor, mirroring themselves directly in the shimmering waters of Phewa Lake.\n\n" +
                    "Colorful wooden doonga boats ferry visitors across Phewa Lake to the island shrine of Tal Barahi, while high above the shoreline rises Sarangkot Ridge—famed worldwide for golden sunrises illuminating sacred Fishtail peak (Machhapuchhre) and soaring tandem paragliders.\n\n" +
                    "Vibrant Lakeside cafés, serene Begnas Lake, hilltop World Peace Pagoda, and the dramatic Pumdikot Shiva statue make Pokhara endlessly rewarding.",
                "अन्नपूर्णा पर्वतमाला की विशाल चोटियों से मात्र 25 किमी दक्षिण में बसी हरी-भरी घाटी में स्थित पोखरा नेपाल की झील और साहसिक पर्यटन राजधानी है। यहाँ फेवा झील के शांत जल में 8,000 मीटर ऊँचे बर्फीले हिमालयी शिखरों का प्रतिबिंब अद्वितीय दृश्य रचता है।\n\n" +
                    "रंग-बिरंगी लकड़ी की नावें यात्रियों को झील के मध्य स्थित ताल बाराही मंदिर तक ले जाती हैं, जबकि ऊपर सारंगकोट पर्वत से माछापुच्छ्रे (फिशटेल) चोटी पर सूर्योदय और पैराग्लाइडिंग का अद्भुत रोमांच मिलता है।\n\n" +
                    "जीवंत लेकसाइड कैफे, शांत बेगनास झील, विश्व शांति स्तूप और पुम्दीकोट शिव प्रतिमा पोखरा को हर यात्री का पसंदीदा स्थल बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "For centuries, Pokhara served as a key resting post along the ancient Trans-Himalayan salt trade caravan trail linking northern India with Mustang and Tibet. Following the opening of the Annapurna region in the 1950s and construction of Prithvi Highway in 1968, Pokhara blossomed from a quiet Newar-Gurung lakeside trading town into South Asia's premier mountain getaway.",
                "सदियों तक पोखरा भारत और तिब्बत के बीच प्राचीन नमक व्यापार मार्ग का प्रमुख पड़ाव रहा। 1950 के दशक में अन्नपूर्णा क्षेत्र के खुलने और 1968 में पृथ्वी राजमार्ग के निर्माण के बाद यह शांत झील नगरी दक्षिण एशिया के शीर्ष पर्वतीय पर्यटन केंद्र के रूप में उभरी।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Pokhara harmonizes Gurung, Magar, and Tibetan cultural heritage with world-class eco-adventure—paragliding, ultralight flights, zip-lining, lakeside cycling, and gentle day hikes. Evening strolls along pedestrian-friendly Phewa Lakeside bring live Nepali folk music, artisan shops, and peaceful lantern reflections on the water.",
                "आज पोखरा गुरुंग, मगर और तिब्बती लोकसंस्कृति के साथ पैराग्लाइडिंग, अल्ट्रालाइट उड़ान, बोटिंग और सुगम पहाड़ी सैर का बेहतरीन केंद्र है। शाम को लेकसाइड पर नेपाली लोक संगीत और झील में झिलमिलाती रोशनियाँ वातावरण को जादुई बना देती हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Ascend Sarangkot before dawn (by road or Annapurna Cable Car) to witness pink-and-gold sunrise across Annapurna South, Hiunchuli, and Machhapuchhre.\n• Row a colorful boat across Phewa Lake to Tal Barahi Temple, then hike up forested steps to the gleaming World Peace Pagoda.\n• Visit Pumdikot Hilltop Shiva Statue for sweeping 360-degree valley and Himalayan views.\n• Escape to tranquil Begnas and Rupa Lakes 15 km east for quiet lakeside lunches.",
                "• अन्नपूर्णा और माछापुच्छ्रे शिखरों का स्वर्णिम सूर्योदय देखने के लिए भोर में सारंगकोट (सड़क या केबल कार से) अवश्य जाएँ।\n• फेवा झील में नौका विहार कर ताल बाराही मंदिर के दर्शन करें और जंगल के रास्ते विश्व शांति स्तूप तक चढ़ें।\n• घाटी के 360-डिग्री दृश्य के लिए पुम्दीकोट महादेव प्रतिमा स्थल जाएँ।\n• भीड़ से दूर शांत समय बिताने हेतु पूर्व में स्थित बेगनास और रूपा झील की सैर करें।"
            ),
            bestTimeToVisit = LocalizedText("October to April (Crystal-clear Annapurna reflections)", "अक्टूबर से अप्रैल (अन्नपूर्णा शिखरों का स्पष्ट प्रतिबिंब)"),
            howToReach = HowToReach(
                train = LocalizedText("Gorakhpur Junction (India) via Sunauli border highway (290 km) connects smoothly by bus or taxi.", "भारत के गोरखपुर जंक्शन व सुनौली सीमा (290 किमी) से सड़क मार्ग द्वारा आसानी से जुड़ा है।"),
                flight = LocalizedText("Pokhara International Airport (PKR) offers 25-minute scenic mountain flights from Kathmandu.", "पोखरा अंतरराष्ट्रीय हवाई अड्डा (PKR) काठमांडू से मात्र 25 मिनट की उड़ान पर है।"),
                bus = LocalizedText("Luxury sofa tourist buses depart daily from Kathmandu (200 km, 6–7 hrs), Chitwan, and Sunauli border.", "काठमांडू, चितवन और सुनौली सीमा से प्रतिदिन लक्ज़री टूरिस्ट बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("World Peace Pagoda (7 km)", "विश्व शांति स्तूप (7 किमी)"),
                LocalizedText("Tal Barahi Island Temple (Boat)", "ताल बाराही द्वीप मंदिर (नाव द्वारा)"),
                LocalizedText("Begnas & Rupa Twin Lakes (15 km)", "बेगनास व रूपा झील (15 किमी)")
            ),
            latitude = 28.2096,
            longitude = 83.9856,
            rating = 4.9,
            wikiTitle = "Pokhara",
            commonsQuery = "Pokhara Phewa Lake Machhapuchhre Nepal"
        ),
        TouristPlace(
            id = "np_nagarkot",
            country = Country.NEPAL,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Nagarkot Himalayan Ridge", "नगरकोट हिमालयी पर्वत"),
            region = LocalizedText("Bhaktapur District, Nepal", "भक्तपुर जिला, नेपाल"),
            tagline = LocalizedText(
                "Breathtaking 2,175-meter sunrise balcony spanning eight snow-clad Himalayan ranges",
                "2,175 मीटर की ऊँचाई से आठ हिमालयी पर्वतमालाओं के सूर्योदय का भव्य मंच"
            ),
            overview = LocalizedText(
                "Perched along the northeastern rim of Kathmandu Valley at 2,175 meters, Nagarkot is celebrated across Asia for one of the widest, most accessible Himalayan panoramas anywhere. On crisp autumn and winter mornings, eight of Nepal's thirteen Himalayan ranges—including Annapurna, Manaslu, Ganesh Himal, Langtang, Jugal, Rolwaling, and even distant Mount Everest—stretch across the northern horizon in an unbroken wall of white and gold.\n\n" +
                    "Quiet pine forests, terraced millet farms, and boutique hillside lodges with mountain-facing balconies offer a rejuvenating escape just over an hour from bustling Kathmandu.\n\n" +
                    "Gentle ridge-top nature trails connect Nagarkot downhill through Tamang villages directly to the UNESCO ancient hilltop sanctuary of Changu Narayan.",
                "काठमांडू घाटी के उत्तर-पूर्वी छोर पर 2,175 मीटर की ऊँचाई पर बसा नगरकोट एशिया के सबसे विस्तृत और सुगम हिमालयी दृश्यों के लिए प्रसिद्ध है। स्वच्छ शरद और शीतकालीन प्रातःकाल में यहाँ से अन्नपूर्णा, मनास्लु, लांगटांग और दूरस्थ माउंट एवरेस्ट सहित आठ प्रमुख हिमालयी पर्वतमालाएँ एक सीध में चमकती दिखाई देती हैं।\n\n" +
                    "शांत चीड़ के जंगल, सीढ़ीदार खेत और पहाड़ी ढलानों पर बने सुंदर रिसॉर्ट्स काठमांडू की व्यस्तता से मात्र एक घंटे दूर अद्भुत सुकून प्रदान करते हैं।\n\n" +
                    "नगरकोट से तामांग गाँवों के बीच से गुजरता मनोरम पैदल मार्ग यूनेस्को धरोहर चाँगुनारायण मंदिर तक जाता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Historically named Mandapgiri, Nagarkot's strategic ridge served as an ancient lookout fort protecting the medieval kingdoms of Kathmandu Valley from northern approaches. In later centuries, Nepal's royal family favored its cool pine-scented climate as a quiet summer sanctuary before it blossomed into Kathmandu's favorite sunrise retreat.",
                "ऐतिहासिक रूप से 'मंडपगिरि' कहलाने वाला नगरकोट मध्यकालीन काठमांडू घाटी के राज्यों की सुरक्षा हेतु एक महत्वपूर्ण पहाड़ी प्रहरी चौकी था। बाद में यह नेपाल के राजपरिवार का प्रिय ग्रीष्मकालीन विश्राम स्थल बना और आज सूर्योदय दर्शन का विश्व प्रसिद्ध केंद्र है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Nagarkot is beloved by photographers, weekend nature lovers, and families who gather quietly at Geodetic View Tower every dawn with warm cups of Nepali masala chiya. Local Tamang communities welcome hikers along peaceful forest ridges filled with rhododendrons and terraced mustard fields.",
                "आज नगरकोट फोटोग्राफरों, प्रकृति प्रेमियों और परिवारों का प्रिय सप्ताहांत विश्राम स्थल है, जहाँ लोग भोर में गरमा-गरम नेपाली मसाला चाय के साथ हिमालयी सूर्योदय का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Stay overnight to catch both crimson evening alpine glow and crystal-clear early morning sunrise from Nagarkot View Tower.\n• Hike the scenic 4-hour Nagarkot Panoramic Trail downhill through peaceful ridges and villages to Changu Narayan Temple.\n• Visit the charming Suspension Bridge near Nagarkot Eco-Trail and nearby Buddha Peace Park.\n• Bring a warm fleece or jacket for brisk dawn breezes even during spring and autumn.",
                "• सूर्यास्त और प्रातःकालीन स्वच्छ हिमालयी सूर्योदय दोनों का आनंद लेने के लिए नगरकोट में एक रात अवश्य रुकें।\n• पहाड़ी पगडंडियों और शांत गाँवों से होते हुए नगरकोट से चाँगुनारायण मंदिर तक 4 घंटे की सुंदर पैदल सैर करें।\n• पास स्थित सस्पेंशन ब्रिज और बुद्ध शांति पार्क अवश्य देखें।\n• सुबह की ठंडी हिमालयी हवा के लिए गर्म जैकेट साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Clearest Himalayan visibility)", "अक्टूबर से मार्च (हिमालय का सबसे स्पष्ट दृश्य)"),
            howToReach = HowToReach(
                train = LocalizedText("Reach Kathmandu via Raxaul or Gorakhpur border corridors, then drive east.", "काठमांडू पहुँचकर पूर्व की ओर सड़क मार्ग से नगरकोट जाएँ।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is 28 km west (~1.25 hrs uphill drive).", "त्रिभुवन हवाई अड्डा (KTM) 28 किमी दूर है (लगभग सवा घंटे की पहाड़ी ड्राइव)।"),
                bus = LocalizedText("Frequent local buses via Bhaktapur Kamalbinayak and private cabs from Kathmandu reach Nagarkot easily.", "भक्तपुर से नियमित बसें और काठमांडू से टैक्सियाँ आसानी से उपलब्ध हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Changu Narayan UNESCO Temple (12 km)", "चाँगुनारायण मंदिर (12 किमी)"),
                LocalizedText("Bhaktapur Durbar Square (17 km)", "भक्तपुर दरबार स्क्वायर (17 किमी)"),
                LocalizedText("Dhulikhel Mountain Town (22 km)", "धुलिखेल पर्वतीय नगर (22 किमी)")
            ),
            latitude = 27.7174,
            longitude = 85.5200,
            rating = 4.7,
            wikiTitle = "Nagarkot",
            commonsQuery = "Nagarkot Nepal Himalayas sunrise mountains"
        ),
        TouristPlace(
            id = "np_bandipur",
            country = Country.NEPAL,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Bandipur Heritage Hilltop", "बंदीपुर धरोहर पर्वत नगर"),
            region = LocalizedText("Tanahun District, Central Nepal", "तनहुँ जिला, मध्य नेपाल"),
            tagline = LocalizedText(
                "Car-free cobbled Newari ridge town gazing directly across to Annapurna & Manaslu",
                "वाहन-मुक्त पाषाण गलियों और अन्नपूर्णा-मनास्लु हिमदृश्यों वाला सुंदर नेवारी हिल स्टेशन"
            ),
            overview = LocalizedText(
                "Balanced gracefully on a dramatic mountain saddle at 1,030 meters midway between Kathmandu and Pokhara, Bandipur is Nepal's best-kept architectural gem. Its wide flagstone main bazaar—completely closed to motor traffic—is lined with exquisitely preserved 18th-century Newari merchant houses boasting carved wooden lattice windows, blooming bougainvillea, and terracotta roofs.\n\n" +
                    "Step onto the grassy hilltop plateau of Tundikhel at the northern edge of town and an astonishing sweep of the Himalayas—Dhaulagiri, Annapurna, Manaslu, Ganesh Himal, and Langtang—rises majestically across the Marsyangdi Valley.\n\n" +
                    "Slow mornings sipping locally grown organic coffee on stone verandas and sunset walks up to Thani Mai hill shrine make Bandipur pure magic.",
                "काठमांडू और पोखरा के ठीक मध्य 1,030 मीटर की ऊँचाई पर बसा बंदीपुर नेपाल का सबसे सुंदर संरक्षित पर्वतीय धरोहर नगर है। इसका मुख्य पत्थर-जड़ित बाजार पूरी तरह वाहन-मुक्त है, जिसके दोनों ओर 18वीं सदी के नक्काशीदार नेवारी भवन और रंग-बिरंगे फूल सजे हैं।\n\n" +
                    "नगर के उत्तरी छोर पर स्थित हरे मैदान 'तुंडीखेल' से मर्स्यांगदी घाटी के पार धौलागिरि, अन्नपूर्णा, मनास्लु और लांगटांग की विशाल हिमालयी चोटियाँ अत्यंत निकट प्रतीत होती हैं।\n\n" +
                    "शांत प्रातःकाल में स्थानीय कॉफी का स्वाद और संध्या समय थानी माई पहाड़ी मंदिर की सैर बंदीपुर को अद्वितीय बनाती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally a Magar hillside village, Bandipur blossomed into a prosperous trading hub in the late 18th century when Newar merchants from Bhaktapur settled along the India–Tibet caravan route. When the modern Prithvi Highway bypassed the hilltop through the valley below in the 1970s, Bandipur remained frozen in time—preserving its medieval charm intact.",
                "मूल रूप से एक मगर गाँव रहा बंदीपुर 18वीं सदी के अंत में भक्तपुर से आए नेवारी व्यापारियों के बसने से भारत-तिब्बत व्यापार मार्ग का समृद्ध केंद्र बना। 1970 के दशक में मुख्य राजमार्ग नीचे की घाटी से निकल जाने के कारण इस नगर का प्राचीन सौंदर्य आज भी ज्यों का त्यों सुरक्षित है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Bandipur shines as a celebrated model of community heritage preservation and eco-tourism. Historic merchant mansions now host charming boutique inns, traditional Bindabasini and Khadga Devi temples anchor community festivals, and surrounding organic orange orchards and silk farms invite tranquil exploration.",
                "आज बंदीपुर सामुदायिक विरासत संरक्षण और शांत पर्यटन का अनुकरणीय उदाहरण है। प्राचीन हवेलियों में आकर्षक हेरिटेज होमस्टे, विंध्यवासिनी व खड्ग देवी मंदिर और आसपास के संतरा बागान यात्रियों को स्थानीय जीवन से जोड़ते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Hike 30 minutes uphill to Thani Mai Temple at dawn for unobstructed golden sunrise views across the entire central Himalayas.\n• Stroll the car-free stone bazaar, step inside the historic Padma Library, and visit Khadga Devi and Bindabasini temples.\n• Venture down a forested trail to Siddha Gufa—Nepal's largest natural limestone cave filled with towering stalactites.\n• Stop here for a peaceful 1–2 night break while traveling between Kathmandu, Chitwan, and Pokhara.",
                "• मध्य हिमालय के अद्भुत सूर्योदय के लिए भोर में 30 मिनट की पैदल सैर कर थानी माई मंदिर अवश्य जाएँ।\n• वाहन-मुक्त ऐतिहासिक बाजार, प्राचीन पद्म पुस्तकालय और खड्ग देवी मंदिर की सैर करें।\n• जंगल के मार्ग से नेपाल की सबसे बड़ी चूना-पत्थर गुफा 'सिद्ध गुफा' का रोमांचक भ्रमण करें।\n• काठमांडू, चितवन और पोखरा की यात्रा के बीच यहाँ 1-2 दिन का शांत पड़ाव अवश्य लें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Via Raxaul or Gorakhpur border corridors into central Nepal's Prithvi Highway.", "रक्सौल या गोरखपुर सीमा से मध्य नेपाल के पृथ्वी राजमार्ग द्वारा पहुँचें।"),
                flight = LocalizedText("Pokhara International Airport (PKR) is 75 km west (~2 hrs drive); Bharatpur Airport is 65 km south.", "पोखरा हवाई अड्डा 75 किमी (2 घंटे) और भरतपुर एयरपोर्ट 65 किमी दूर है।"),
                bus = LocalizedText("Take any Kathmandu–Pokhara highway bus to Dumre Bazaar, then a 20-minute winding uphill ride (8 km) to Bandipur.", "काठमांडू-पोखरा राजमार्ग पर डुम्रे बाजार उतरें, जहाँ से 8 किमी (20 मिनट) की पहाड़ी ड्राइव पर बंदीपुर है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Siddha Gufa Limestone Cave (1 hr hike)", "सिद्ध गुफा (1 घंटे की पैदल सैर)"),
                LocalizedText("Thani Mai Sunrise Hilltop (30 min walk)", "थानी माई पहाड़ी (30 मिनट पैदल)"),
                LocalizedText("Ramkot Traditional Magar Village (2 hr walk)", "रामकोट मगर गाँव (2 घंटे पैदल)")
            ),
            latitude = 27.9325,
            longitude = 84.4061,
            rating = 4.8,
            wikiTitle = "Bandipur,_Nepal",
            commonsQuery = "Bandipur Nepal heritage town mountains"
        ),
        TouristPlace(
            id = "np_ilam",
            country = Country.NEPAL,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Ilam Tea Gardens & Kanyam", "इलाम चाय बागान एवं कन्याम"),
            region = LocalizedText("Koshi Province, Eastern Nepal", "कोशी प्रदेश, पूर्वी नेपाल"),
            tagline = LocalizedText(
                "Emerald waves of misty Himalayan tea hills, Shree Antu sunrise & mountain cardamom",
                "धुंध भरी हरी चाय पहाड़ियों, श्री अंतु सूर्योदय और पहाड़ी इलायची की सुरम्य धरती"
            ),
            overview = LocalizedText(
                "Cradled across the rolling Mahabharat hills of eastern Nepal right beside the Darjeeling border, Ilam is affectionately known as the 'Queen of Hills' of eastern Nepal. Endless terraced slopes of sculpted emerald tea estates—especially at iconic Kanyam and Fikkal—undulate softly through silver clouds and pine-scented air.\n\n" +
                    "On the eastern ridge lies Shree Antu Danda, celebrated nationwide for dramatic crimson sunrises bursting over Mount Kanchenjunga and the misty plains of Bengal.\n\n" +
                    "Surrounded by sacred Mai Pokhari wetlands, organic cardamom and ginger farms, and warm Kirat and Limbu mountain hospitality, Ilam offers serene, unspoiled Himalayan beauty.",
                "पूर्वी नेपाल की सुरम्य महाभारत पर्वत श्रृंखला में दार्जिलिंग सीमा के पास स्थित इलाम को पूर्वी नेपाल की 'पहाड़ों की रानी' कहा जाता है। कन्याम और फिक्कल की लहरदार हरी-भरी चाय पहाड़ियाँ, शीतल धुंध और देवदार के वन अद्भुत शांति प्रदान करते हैं।\n\n" +
                    "पूर्वी छोर पर स्थित 'श्री अंतु डाँडा' कंचनजंगा शिखर के ऊपर उगते सिंदूरी सूर्योदय के लिए संपूर्ण नेपाल में प्रसिद्ध है।\n\n" +
                    "पावन माई पोखरी सरोवर, जैविक इलायची बागान और किरात-लिम्बु समुदाय की मधुर आतिथ्य परंपरा इलाम की यात्रा को अविस्मरणीय बना देती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Ilam holds a proud milestone in South Asian tea history: in 1863, Colonel Gajaraj Singh Thapa planted Nepal's very first commercial tea garden right in Ilam Bazaar using high-altitude saplings, establishing the historic Ilam Tea Factory in 1878. Today, Ilam's orthodox loose-leaf Himalayan teas earn international acclaim across Europe and Asia.",
                "इलाम का दक्षिण एशियाई चाय इतिहास में गौरवशाली स्थान है—1863 में कर्नल गजराज सिंह थापा ने यहीं नेपाल का प्रथम चाय बागान लगाया और 1878 में ऐतिहासिक इलाम चाय कारखाना प्रारंभ हुआ। आज इलाम की शुद्ध हिमालयी चाय विश्व भर में प्रसिद्ध है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Ilam delights travelers with family-run tea estate homestays, horse-riding trails through Kanyam's manicured hedges, artisan cheese dairies, and vibrant village markets overflowing with large black cardamom, chhurpi, akabare chilies, and aromatic orthodox green and golden teas.",
                "आज इलाम पारिवारिक चाय बागान होमस्टे, कन्याम में घुड़सवारी, स्थानीय पनीर डेयरी और शुद्ध ऑर्थोडॉक्स चाय, बड़ी इलायची व छुर्पी से भरे जीवंत पहाड़ी बाजारों के लिए जाना जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Wake before sunrise at Shree Antu Danda to watch golden rays ignite Kanchenjunga and a sea of valley clouds below.\n• Wander and photograph the sweeping emerald tea waves of Kanyam and tour the 19th-century heritage tea estate in Ilam Bazaar.\n• Visit serene Mai Pokhari—a sacred nine-cornered Ramsar wetland lake ringed by misty cedar woods and blooming orchids.\n• Sample freshly brewed Ilam orthodox silver-tip tea, local lollipop milk sweets (chhurpi), and mountain cheese.",
                "• कंचनजंगा पर सूर्योदय और बादलों का सागर देखने के लिए भोर में श्री अंतु डाँडा अवश्य जाएँ।\n• कन्याम के लहरदार हरे चाय बागानों की सैर करें और इलाम बाजार का 19वीं सदी का ऐतिहासिक चाय बागान देखें।\n• देवदार वनों से घिरी नौ-कोण वाली पावन माई पोखरी झील के दर्शन करें।\n• ताज़ा इलाम ऑर्थोडॉक्स चाय, पहाड़ी चीज़ और पारंपरिक छुर्पी का स्वाद लेना न भूलें।"
            ),
            bestTimeToVisit = LocalizedText("October to December & March to May", "अक्टूबर से दिसंबर और मार्च से मई"),
            howToReach = HowToReach(
                train = LocalizedText("New Jalpaiguri (NJP, India) is 95 km away via Kakarbhitta border—a scenic 3-hr hill climb.", "भारत का न्यू जलपाईगुड़ी (NJP) 95 किमी दूर है; काँकरभिट्टा सीमा से 3 घंटे की सुंदर पहाड़ी ड्राइव है।"),
                flight = LocalizedText("Bhadrapur Airport (BDP) in Jhapa has daily flights from Kathmandu, followed by a 2.5-hr drive (80 km) uphill.", "भद्रपुर हवाई अड्डा (BDP) 80 किमी दूर है जहाँ काठमांडू से दैनिक उड़ानें हैं।"),
                bus = LocalizedText("Regular mountain jeeps and buses ascend from Birtamode and Kakarbhitta straight through Kanyam to Ilam.", "बिर्तामोड और काँकरभिट्टा से कन्याम होते हुए इलाम के लिए नियमित जीप व बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kanyam Tea Garden Ridge (28 km)", "कन्याम चाय बागान (28 किमी)"),
                LocalizedText("Shree Antu Sunrise Point (38 km)", "श्री अंतु सूर्योदय बिंदु (38 किमी)"),
                LocalizedText("Mai Pokhari Sacred Lake (13 km)", "माई पोखरी पावन झील (13 किमी)")
            ),
            latitude = 26.9094,
            longitude = 87.9282,
            rating = 4.8,
            wikiTitle = "Ilam_District",
            commonsQuery = "Ilam Kanyam tea garden Nepal hills"
        ),
        TouristPlace(
            id = "np_devis_fall",
            country = Country.NEPAL,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Devi's Fall (Patale Chhango)", "डेविस फॉल्स (पाताले छांगो)"),
            region = LocalizedText("Pokhara, Nepal", "पोखरा, नेपाल"),
            tagline = LocalizedText(
                "Mystical roaring cascade plunging straight into an underground limestone cavern",
                "गहरी भूमिगत चूना-पत्थर गुफा में समा जाने वाला रहस्यमयी हिमालयी जलप्रपात"
            ),
            overview = LocalizedText(
                "Unlike ordinary waterfalls spilling down open cliffs, Patale Chhango—literally 'Underworld Waterfall'—stages a dramatic geological spectacle right on the southwestern edge of Pokhara. Fed directly by the overflow of emerald Phewa Lake, the roaring Pardi Khola stream twists through sculpted rock channels before vanishing abruptly into a 500-foot subterranean tunnel.\n\n" +
                    "After coursing invisibly beneath the earth for nearly a kilometer, the torrent emerges dramatically inside the vast sacred cavern of Gupteshwor Mahadev Cave right across the highway.\n\n" +
                    "Landscaped stone terraces, traditional Gurung photo pavilions, and safe viewing railings let visitors feel the cool spray rising straight out of the misty limestone abyss.",
                "सामान्य खुले पहाड़ी झरनों के विपरीत, पोखरा के दक्षिण-पश्चिमी छोर पर स्थित 'पाताले छांगो' (पाताल झरना) एक अद्भुत भूगर्भीय चमत्कार है। फेवा झील के जल प्रवाह से निर्मित पर्दी खोला धारा तराशी हुई चट्टानों से गुजरती हुई अचानक लगभग 500 फुट गहरी भूमिगत सुरंग में समा जाती है।\n\n" +
                    "लगभग एक किलोमीटर तक धरती के भीतर बहने के बाद यह जलधारा राजमार्ग के ठीक सामने स्थित पावन गुप्तेश्वर महादेव गुफा के अंदर विशाल रूप में पुनः प्रकट होती है।\n\n" +
                    "सुरक्षित व्यूपॉइंट्स पर खड़े होकर गहरी खाई से उठती ठंडी फुहारों का रोमांचक अनुभव मिलता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Known to Pokhara locals for centuries as Patale Chhango, the site acquired its international name 'Devi's Fall' after a monsoon tragedy in July 1961 when a Swiss traveler named David was swept into the surging gorge. Local residents subsequently built protective stone barriers and dedicated the landmark in remembrance.",
                "सदियों से स्थानीय लोगों के बीच 'पाताले छांगो' के नाम से प्रसिद्ध इस स्थल को जुलाई 1961 की एक मानसूनी घटना के बाद डेविस फॉल्स के नाम से भी जाना जाने लगा, जिसके पश्चात यहाँ सुरक्षित पाषाण रेलिंग और दर्शनीय पथ विकसित किए गए।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Devi's Fall paired with neighboring Gupteshwor Mahadev Cave forms one of Pokhara's favorite half-day circuits. Visitors descend a dramatic spiral stone staircase deep into Gupteshwor's illuminated stalactite chamber to worship Lord Shiva and gaze straight out at the roaring cascade pouring from above.",
                "आज डेविस फॉल्स और सामने स्थित गुप्तेश्वर महादेव गुफा पोखरा का सबसे लोकप्रिय दर्शनीय युग्म हैं। श्रद्धालु और यात्री गुफा की घुमावदार सीढ़ियों से नीचे उतरकर शिव दर्शन करते हैं और अंदर से झरने की भव्य धारा निहारते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit right after exploring Gupteshwor Mahadev Cave across the street so you experience the waterfall both from above and deep underground.\n• Peak monsoon and autumn months (July–November) unleash the most thunderous mist and rainbows over the gorge.\n• Wear non-slip footwear—damp limestone steps inside the adjacent cave can be slick.\n• Pair your outing with nearby Tashiling Tibetan Refugee Handicraft Village and the International Mountain Museum.",
                "• झरने के ऊपर और नीचे दोनों का अद्भुत अनुभव पाने के लिए सामने स्थित गुप्तेश्वर महादेव गुफा की सैर अवश्य जोड़ें।\n• जुलाई से नवंबर के बीच जल प्रवाह सर्वाधिक भव्य होता है और घाटी में सुंदर इंद्रधनुष बनते हैं।\n• गुफा की गीली सीढ़ियों के लिए अच्छी ग्रिप वाले जूते पहनें।\n• पास ही स्थित तिब्बती हस्तशिल्प गाँव (ताशीलिंग) और अंतरराष्ट्रीय पर्वत संग्रहालय भी देखें।"
            ),
            bestTimeToVisit = LocalizedText("July to November (Peak Flow) & Year-Round", "जुलाई से नवंबर (पूर्ण प्रवाह) एवं वर्ष भर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Gorakhpur (India) and Sunauli border highway onward to Pokhara.", "गोरखपुर व सुनौली सीमा मार्ग से पोखरा होकर पहुँचें।"),
                flight = LocalizedText("Pokhara International Airport (PKR) is only 5 km east.", "पोखरा अंतरराष्ट्रीय हवाई अड्डा (PKR) मात्र 5 किमी दूर है।"),
                bus = LocalizedText("Located right on Siddhartha Highway just 2.5 km southwest of Pokhara Lakeside by taxi or local bus.", "पोखरा लेकसाइड से मात्र 2.5 किमी दूर सिद्धार्थ राजमार्ग पर टैक्सी या बस से 10 मिनट में पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Gupteshwor Mahadev Cave (100 m)", "गुप्तेश्वर महादेव गुफा (100 मीटर)"),
                LocalizedText("Tashiling Tibetan Handicraft Village (400 m)", "ताशीलिंग तिब्बती गाँव (400 मीटर)"),
                LocalizedText("International Mountain Museum (2 km)", "अंतरराष्ट्रीय पर्वत संग्रहालय (2 किमी)")
            ),
            latitude = 28.1903,
            longitude = 83.9592,
            rating = 4.6,
            wikiTitle = "Devi's_Fall",
            commonsQuery = "Devi's Fall Patale Chhango Pokhara Nepal"
        ),
        TouristPlace(
            id = "np_rupse_waterfall",
            country = Country.NEPAL,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Rupse Waterfall", "रूपसे जलप्रपात"),
            region = LocalizedText("Dana, Myagdi (Kali Gandaki Gorge)", "दाना, म्याग्दी (काली गंडकी घाटी)"),
            tagline = LocalizedText(
                "300-meter glacial cataract thundering into the world's deepest Himalayan gorge",
                "विश्व की सबसे गहरी काली गंडकी घाटी में 300 मीटर से गिरता भव्य हिमालयी जलप्रपात"
            ),
            overview = LocalizedText(
                "Plunging dramatically down a 300-meter vertical granite cliff right into the Kali Gandaki—the deepest gorge on Earth carved between 8,000-meter giants Annapurna I and Dhaulagiri—Rupse Waterfall is one of the Himalayas' most exhilarating roadside natural wonders.\n\n" +
                    "Fed by high glacial snowmelt, its shimmering silver veil leaps across mossy ledges beside the Beni–Jomsom mountain highway, enveloping passing travelers in crisp alpine mist and echoing roar.\n\n" +
                    "Lush subtropical ferns cling to the lower cliff while snow-dusted peaks soar overhead, capturing the full vertical grandeur of western Nepal in a single frame.",
                "विश्व की सबसे गहरी काली गंडकी घाटी—जो 8,000 मीटर ऊँचे अन्नपूर्णा और धौलागिरि शिखरों के मध्य स्थित है—में 300 मीटर की सीधी ग्रेनाइट चट्टान से गिरता रूपसे जलप्रपात हिमालय के सबसे रोमांचक प्राकृतिक आकर्षणों में से एक है।\n\n" +
                    "बर्फीले हिमनदों के पिघलने से निर्मित इसकी चमकीली श्वेत जलधारा बेनी-जोमसोम पर्वतीय मार्ग के किनारे गरजती हुई गिरती है और पूरे वातावरण को शीतल फुहारों से भर देती है।\n\n" +
                    "एक ही दृश्य में हरी-भरी चट्टानें, विशाल जलप्रपात और ऊपर चमकते हिमशिखर पश्चिमी नेपाल की अद्वितीय भव्यता दर्शाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "For generations, salt traders, Muktinath pilgrims, and Thakali mule caravans descending the ancient Kali Gandaki trade corridor paused at Dana village beside Rupse's cooling spray. Since the opening of the Beni–Jomsom scenic mountain route, Rupse has become an iconic celebratory stop for every traveler heading into Lower Mustang.",
                "पीढ़ियों से प्राचीन काली गंडकी व्यापार मार्ग पर चलने वाले नमक व्यापारी और मुक्तिनाथ के तीर्थयात्री दाना गाँव में रूपसे की शीतल फुहारों के पास विश्राम करते रहे हैं। बेनी-जोमसोम मार्ग खुलने के बाद यह लोअर मुस्तांग यात्रा का सबसे प्रिय पड़ाव बन गया है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Rupse Waterfall welcomes road-trippers, motorcyclists, and Annapurna trekkers traveling between Pokhara, Tatopani natural hot springs, and Jomsom. Nearby Dana village features authentic Thakali kitchens serving hearty buckwheat dhido, highland dal-bhat, and fresh apple delicacies.",
                "आज रूपसे जलप्रपात पोखरा, तातोपानी प्राकृतिक गर्म जल कुंड और जोमसोम के बीच यात्रा करने वाले यात्रियों व बाइकर्स का पसंदीदा पड़ाव है। पास के दाना गाँव में प्रामाणिक थकाली भोजन का स्वाद मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Pause safely at the roadside viewing terrace above the gorge for wide-angle photographs capturing both the waterfall and surrounding canyon cliffs.\n• Pair your stop with a relaxing soak in the natural riverside hot springs at Tatopani just 8 km south.\n• Enjoy traditional Thakali dal-bhat in nearby Dana village before continuing north into rain-shadow Mustang.\n• Keep a rain shell handy if stepping close to the mist-drenched canyon edge.",
                "• जलप्रपात और गहरी काली गंडकी घाटी की शानदार तस्वीरों के लिए सुरक्षित व्यूपॉइंट पर रुकें।\n• मात्र 8 किमी दक्षिण में स्थित तातोपानी के प्राकृतिक गर्म जल के झरनों में स्नान का आनंद अवश्य लें।\n• मुस्तांग की ओर बढ़ने से पहले दाना गाँव में प्रसिद्ध थकाली भोजन का स्वाद चखें।\n• झरने के निकट जाने पर तेज फुहारों से बचाव हेतु रेन जैकेट साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("March to June & September to November", "मार्च से जून और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Travel via Gorakhpur / Sunauli to Pokhara, then head northwest toward Mustang.", "गोरखपुर व सुनौली मार्ग से पोखरा पहुँचकर मुस्तांग मार्ग पर बढ़ें।"),
                flight = LocalizedText("Jomsom Airport (JMO) is 35 km north (~1.5 hrs drive); Pokhara Airport is 125 km south.", "जोमसोम एयरपोर्ट (JMO) 35 किमी उत्तर और पोखरा एयरपोर्ट 125 किमी दक्षिण में है।"),
                bus = LocalizedText("Located right along the scenic Beni–Jomsom highway on the direct bus & jeep route between Pokhara and Muktinath.", "पोखरा-मुक्तिनाथ के सीधे बेनी-जोमसोम राजमार्ग पर स्थित है जहाँ नियमित जीप व बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tatopani Natural Hot Springs (8 km)", "तातोपानी प्राकृतिक गर्म जल कुंड (8 किमी)"),
                LocalizedText("Marpha Apple Orchard Village (29 km)", "मार्फा सेब ग्राम (29 किमी)"),
                LocalizedText("Ghasa Himalayan Pine Gorge (12 km)", "घासा हिमालयी घाटी (12 किमी)")
            ),
            latitude = 28.5327,
            longitude = 83.6352,
            rating = 4.7,
            wikiTitle = "Rupse_Waterfall",
            commonsQuery = "Rupse Waterfall Mustang Kali Gandaki Nepal"
        ),
        TouristPlace(
            id = "np_mountain_museum",
            country = Country.NEPAL,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("International Mountain Museum", "अंतरराष्ट्रीय पर्वत संग्रहालय"),
            region = LocalizedText("Ratopahiro, Pokhara", "रातोपहिरो, पोखरा"),
            tagline = LocalizedText(
                "Tribute to the world's 14 eight-thousand-meter peaks, Himalayan peoples & mountaineers",
                "विश्व के 14 आठ-हजारी शिखरों, हिमालयी संस्कृति और पर्वतारोहियों को समर्पित भव्य संग्रहालय"
            ),
            overview = LocalizedText(
                "Framed directly against the snow-capped silhouette of Fishtail peak (Machhapuchhre) in southern Pokhara, the International Mountain Museum (IMM) is the world's premier museum dedicated to high-altitude mountaineering, Himalayan geology, and mountain communities. Its iconic sloped roof mirrors the jagged drama of the surrounding Annapurna skyline.\n\n" +
                    "Inside three expansive exhibition halls—Hall of Mountain People, Hall of World Mountains, and Hall of Mountain Activities—visitors inspect original historic ice axes, oxygen cylinders, and expedition gear from early Everest, Annapurna, and Manaslu ascents.\n\n" +
                    "Outdoor gardens feature a towering scale model of Mount Manaslu, a traditional Lakhang prayer hall, and a live 21-meter climbing wall.",
                "दक्षिणी पोखरा में माछापुच्छ्रे शिखर की भव्य पृष्ठभूमि में स्थित अंतरराष्ट्रीय पर्वत संग्रहालय पर्वतारोहण, हिमालयी भूविज्ञान और पर्वतीय समुदायों को समर्पित विश्व का अनूठा संग्रहालय है। इसकी ढलानदार छत अन्नपूर्णा की चोटियों के स्वरूप को दर्शाती है।\n\n" +
                    "तीन विशाल दीर्घाओं—पर्वतीय जनजीवन कक्ष, विश्व पर्वत कक्ष और पर्वतारोहण कक्ष—में माउंट एवरेस्ट, अन्नपूर्णा और मनास्लु के ऐतिहासिक अभियानों के मूल उपकरण, ऑक्सीजन सिलेंडर और दुर्लभ छायाचित्र प्रदर्शित हैं।\n\n" +
                    "बाहरी उद्यान में माउंट मनास्लु का विशाल मॉडल, पारंपरिक प्रार्थना कक्ष और 21 मीटर ऊँची क्लाइंबिंग वॉल आकर्षण का केंद्र हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Conceived by the Nepal Mountaineering Association in 1973 to preserve the untold stories of Sherpa, Gurung, Thakali, and international climbers, the museum was formally inaugurated in February 2004 with collaboration from mountaineering federations across Japan, France, Italy, Slovenia, and South Korea.",
                "नेपाल पर्वतारोहण संघ द्वारा 1973 में शेरपा, गुरुंग, थकाली और अंतरराष्ट्रीय पर्वतारोहियों की गौरवगाथाओं को सहेजने के उद्देश्य से इसकी परिकल्पना की गई और फरवरी 2004 में इसका भव्य उद्घाटन हुआ।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, the museum inspires trekkers, students, and families alike with deeply moving galleries on Himalayan climate conservation, alpine flora and fauna, traditional Sherpa and Rai costumes, and the legendary Maurice Herzog 1950 Annapurna expedition—the very first 8,000-meter peak ever climbed by humanity.",
                "आज यह संग्रहालय ट्रेकर्स, विद्यार्थियों और परिवारों को हिमालयी जलवायु संरक्षण, दुर्लभ वनस्पतियों और 1950 के प्रथम अन्नपूर्णा अभियान सहित पर्वतीय संस्कृति की अद्भुत जानकारी देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Do not miss the Hall of Mountain People showcasing authentic costumes, dwellings, and musical instruments of Nepal's Sherpa, Thakali, Gurung, and Kirat communities.\n• Study the original expedition relics from the historic 1950 Annapurna and 1953 Everest climbs.\n• Watch the short high-definition Himalayan documentary film inside the museum theater.\n• Capture photos of Machhapuchhre rising right behind the outdoor Manaslu model on clear mornings.",
                "• पर्वतीय जनजीवन कक्ष में शेरपा, थकाली, गुरुंग और किरात समुदायों के पारंपरिक वस्त्र, घर और वाद्ययंत्र अवश्य देखें।\n• 1950 के अन्नपूर्णा और 1953 के एवरेस्ट अभियानों की मूल ऐतिहासिक वस्तुओं का अवलोकन करें।\n• संग्रहालय के सभागार में हिमालय पर आधारित रोचक डॉक्यूमेंट्री फिल्म देखें।\n• स्वच्छ सुबह बाहरी उद्यान से मनास्लु मॉडल के पीछे चमकते माछापुच्छ्रे शिखर की तस्वीरें लें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Clear peaks Oct–Apr)", "वर्ष भर (अक्टूबर से अप्रैल स्पष्ट हिमदृश्य)"),
            howToReach = HowToReach(
                train = LocalizedText("Reach Pokhara via Gorakhpur and Sunauli border highway.", "गोरखपुर व सुनौली सीमा से सड़क मार्ग द्वारा पोखरा पहुँचें।"),
                flight = LocalizedText("Pokhara International Airport (PKR) is just 4 km northeast.", "पोखरा अंतरराष्ट्रीय हवाई अड्डा (PKR) मात्र 4 किमी दूर है।"),
                bus = LocalizedText("Only 3.5 km southeast of Pokhara Lakeside—easily reached in 10 minutes by cab or local bus.", "पोखरा लेकसाइड से मात्र 3.5 किमी दूर टैक्सी से 10 मिनट में पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Devi's Fall & Gupteshwor Cave (2 km)", "डेविस फॉल्स व गुप्तेश्वर गुफा (2 किमी)"),
                LocalizedText("Phewa Lake Boating Pier (3.5 km)", "फेवा झील नौका विहार (3.5 किमी)"),
                LocalizedText("Seti River Gorge Viewpoint (4 km)", "सेती नदी घाटी (4 किमी)")
            ),
            latitude = 28.1887,
            longitude = 83.9822,
            rating = 4.7,
            wikiTitle = "International_Mountain_Museum",
            commonsQuery = "International Mountain Museum Pokhara Nepal"
        ),
        TouristPlace(
            id = "np_patan_museum",
            country = Country.NEPAL,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("Patan Museum", "पाटन संग्रहालय"),
            region = LocalizedText("Patan Durbar Square, Lalitpur", "पाटन दरबार स्क्वायर, ललितपुर"),
            tagline = LocalizedText(
                "South Asia's finest museum of Himalayan sacred bronze & gilded copper art inside a royal palace",
                "शाही मल्ल महल के भीतर हिमालयी कांस्य और स्वर्ण-ताम्र कला का दक्षिण एशिया का सर्वश्रेष्ठ संग्रहालय"
            ),
            overview = LocalizedText(
                "Housed within the magnificently restored Keshav Narayan Chowk of Patan's historic Malla Royal Palace, Patan Museum is universally hailed as one of South Asia's most refined museums. Its brick-and-carved-timber galleries themselves are an architectural work of art surrounding a tranquil golden-shrine courtyard.\n\n" +
                    "Rather than overwhelming cases, the museum curates roughly 200 museum-grade masterpieces of Hindu and Buddhist iconography—luminous gilded copper repoussé deities, lost-wax bronze bodhisattvas, intricate stone reliefs, and centuries-old ritual vessels—illuminated with poetic museum lighting and lucid commentary.\n\n" +
                    "Behind the galleries stretches a lush peaceful courtyard garden café beneath historic brick arches, offering one of Kathmandu Valley's most refined cultural pauses.",
                "पाटन के ऐतिहासिक मल्ल राजमहल के केशव नारायण चौक में स्थित पाटन संग्रहालय को दक्षिण एशिया के सर्वाधिक सुरुचिपूर्ण संग्रहालयों में गिना जाता है। इसकी तराशी हुई लकड़ी और लाल ईंट की दीर्घाएँ स्वयं स्थापत्य कला का अद्भुत नमूना हैं।\n\n" +
                    "यहाँ हिंदू और बौद्ध कला की लगभग 200 अत्यंत दुर्लभ और श्रेष्ठतम कृतियाँ—स्वर्ण-ताम्र प्रतिमाएँ, कांस्य बोधिसत्व, पाषाण शिल्प और पारंपरिक अनुष्ठान पात्र—उत्कृष्ट प्रकाश व्यवस्था और स्पष्ट व्याख्या के साथ प्रदर्शित हैं।\n\n" +
                    "दीर्घाओं के पीछे शांत उद्यान प्रांगण में बैठकर ऐतिहासिक मेहराबों के बीच विश्राम करना अत्यंत सुखद अनुभव है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed originally as a Buddhist monastery before becoming the royal residential wing of the Malla kings in 1734, Keshav Narayan Chowk was meticulously restored through a landmark 15-year Nepali–Austrian heritage collaboration led by architect Götz Hagmüller and opened as Patan Museum in 1997.",
                "मूल रूप से एक बौद्ध विहार रहा यह परिसर 1734 में मल्ल राजाओं का शाही निवास बना। नेपाल और ऑस्ट्रिया के 15 वर्षों के अनुकरणीय संरक्षण सहयोग से इसका जीर्णोद्धार हुआ और 1997 में पाटन संग्रहालय के रूप में इसे जनसामान्य के लिए खोला गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Patan Museum serves as an international gold standard for adaptive heritage reuse and sacred art education. Detailed visual panels demystify Hindu and Buddhist mudras, temple architecture, and traditional lost-wax metal casting still practiced by Patan's living Newar master artisans right outside the palace walls.",
                "आज यह संग्रहालय प्राचीन धरोहर संरक्षण और धार्मिक कला शिक्षा का अंतरराष्ट्रीय मानक है। यहाँ की प्रदर्शनी हिंदू व बौद्ध मुद्राओं, मंदिर स्थापत्य और पाटन की जीवंत धातु ढलाई कला को सरलता से समझाती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take time to read the superb interpretive panels explaining Buddhist mudras, Hindu avatars, and traditional lost-wax bronze casting.\n• Look out from the upper palace carved wooden bay windows directly onto Patan Durbar Square and Krishna Mandir.\n• Step into adjoining Mul Chowk and Sundari Chowk (part of the palace museum complex) to see the iconic Tusha Hiti royal bath.\n• Unwind in the museum's tranquil rear courtyard garden café surrounded by heritage brick masonry.",
                "• बौद्ध मुद्राओं, हिंदू अवतारों और पारंपरिक धातु ढलाई कला को समझाने वाले सुंदर विवरण बोर्ड ध्यान से पढ़ें।\n• महल की ऊपरी नक्काशीदार खिड़कियों से पाटन दरबार स्क्वायर और कृष्ण मंदिर का अद्भुत दृश्य निहारें।\n• सटे हुए मूल चौक और सुंदरी चौक में ऐतिहासिक राजसी तुषा हिती स्नानकुंड अवश्य देखें।\n• संग्रहालय के शांत पिछले उद्यान प्रांगण में चाय या कॉफी के साथ विश्राम करें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Best October to April)", "वर्ष भर (अक्टूबर से अप्रैल सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("Connect via Kathmandu from Raxaul or Gorakhpur railheads.", "काठमांडू होते हुए रक्सौल या गोरखपुर रेलवे स्टेशनों से जुड़ा है।"),
                flight = LocalizedText("Tribhuvan International Airport (KTM) is 7 km east (~20 min drive).", "त्रिभुवन हवाई अड्डा (KTM) 7 किमी दूर है।"),
                bus = LocalizedText("Located directly inside Patan Durbar Square, 15 minutes south of Thamel by cab.", "पाटन दरबार स्क्वायर में ही स्थित—थामेल से टैक्सी द्वारा मात्र 15 मिनट की दूरी पर।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Patan Durbar Square & Krishna Mandir (50 m)", "पाटन दरबार स्क्वायर व कृष्ण मंदिर (50 मीटर)"),
                LocalizedText("Golden Temple / Hiranya Varna Mahavihar (400 m)", "स्वर्ण मंदिर (400 मीटर)"),
                LocalizedText("Jawalakhel Tibetan Handicraft Center (2 km)", "जावलाखेल तिब्बती हस्तशिल्प केंद्र (2 किमी)")
            ),
            latitude = 27.6734,
            longitude = 85.3252,
            rating = 4.8,
            wikiTitle = "Patan_Museum",
            commonsQuery = "Patan Museum Keshav Narayan Chowk Lalitpur Nepal"
        ),
        TouristPlace(
            id = "np_hyatung_waterfall",
            country = Country.NEPAL,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Hyatung Waterfall", "ह्यातुंग जलप्रपात"),
            region = LocalizedText("Terhathum, Eastern Nepal", "तेह्रथुम, पूर्वी नेपाल"),
            tagline = LocalizedText(
                "Towering 365-meter emerald-cliff cascade—one of Nepal's tallest waterfalls",
                "365 मीटर की ऊँचाई से हरी-भरी पहाड़ियों में गिरता नेपाल का सबसे ऊँचा जलप्रपात"
            ),
            overview = LocalizedText(
                "Plunging an astonishing 365 meters down terraced misty rock faces in eastern Nepal's lush Terhathum hills, Hyatung Jharana is celebrated as one of the tallest waterfalls in Nepal and across South Asia. Framed by deep subtropical bamboo groves, rhododendron hillsides, and terraced Limbu farmlands, its white ribbon of water shimmers visibly from miles across the valley.\n\n" +
                    "Because it sits far off the busy western trekking circuits, visiting Hyatung offers a wonderfully authentic immersion into eastern Nepal's unhurried rural mountain charm.\n\n" +
                    "Sunlight dancing through afternoon mist paints vibrant rainbows along the forested base, rewarding travelers who make the scenic journey into Koshi Province's verdant highlands.",
                "पूर्वी नेपाल के हरे-भरे तेह्रथुम जिले की पहाड़ियों में 365 मीटर की अद्भुत ऊँचाई से गिरता ह्यातुंग झरना नेपाल के सबसे ऊँचे जलप्रपातों में से एक है। बांस के कुंजों, बुरांस की पहाड़ियों और सीढ़ीदार खेतों के बीच गिरती इसकी श्वेत धारा मीलों दूर से चमकती दिखाई देती है।\n\n" +
                    "भीड़भाड़ वाले पर्यटन मार्गों से दूर होने के कारण यह स्थल पूर्वी नेपाल के शांत, प्रामाणिक पर्वतीय सौंदर्य का अनूठा अनुभव कराता है।\n\n" +
                    "दोपहर की धूप में जलकणों की धुंध के बीच चमकते इंद्रधनुष प्रकृति प्रेमियों को मंत्रमुग्ध कर देते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Named 'Hyatung' in the indigenous Limbu language of the Kirat highlands, the majestic cataract has anchored local folklore and agricultural irrigation for centuries. In recent years, eco-tourism stone trails, rest pavilions, and suspension viewpoints have been built by local communities to welcome visitors responsibly.",
                "किरात पहाड़ियों की मूल लिम्बु भाषा में 'ह्यातुंग' कहलाने वाला यह जलप्रपात सदियों से स्थानीय लोककथाओं और पर्वतीय कृषि का जीवनस्रोत रहा है। हाल के वर्षों में स्थानीय समुदाय ने यात्रियों की सुविधा हेतु पाषाण पगडंडियाँ और व्यूपॉइंट विकसित किए हैं।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Hyatung Waterfall pairs naturally with neighboring Tinjure–Milke–Jaljale—the 'Rhododendron Capital of Nepal'—where over 28 native rhododendron species set the ridges ablaze in scarlet and pink every spring. Local Limbu homestays offer warm organic mountain meals and traditional Chyabrung drum folklore.",
                "आज ह्यातुंग जलप्रपात की यात्रा नेपाल की 'बुरांस राजधानी' कहे जाने वाले तिनजुरे-मिल्के-जलजले पर्वतीय क्षेत्र के साथ की जाती है, जहाँ वसंत में 28 से अधिक प्रजातियों के बुरांस फूल पहाड़ियों को रंगीन बना देते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit between August and November for full thunderous flow, or March–April to pair it with blooming Tinjure rhododendron forests.\n• Wear sturdy hiking shoes for the scenic hillside steps descending to the lower viewing basin.\n• Explore nearby Myanglung Bazaar and learn about handwoven Dhaka fabric—Terhathum is famous for Nepal's finest Dhaka weaving.\n• Carry snacks and water as hillside trails have only small rural tea shops.",
                "• भरपूर जल प्रवाह के लिए अगस्त से नवंबर या बुरांस फूलों के संगम हेतु मार्च-अप्रैल में यात्रा करें।\n• निचले व्यूपॉइंट तक जाने वाली पहाड़ी सीढ़ियों के लिए मजबूत जूते पहनें।\n• पास के म्यांगलुंग बाजार में तेह्रथुम की विश्व प्रसिद्ध हस्तनिर्मित 'ढाका' वस्त्र बुनाई अवश्य देखें।\n• शांत ग्रामीण मार्ग के लिए हल्का नाश्ता और पानी साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("August to November & March to May", "अगस्त से नवंबर और मार्च से मई"),
            howToReach = HowToReach(
                train = LocalizedText("Jogbani (India) near Biratnagar is 140 km south, connecting uphill via Dharan and Basantapur.", "विराटनगर के पास भारत का जोगबनी रेलवे स्टेशन (140 किमी) धरान होते हुए जुड़ा है।"),
                flight = LocalizedText("Tumlingtar (TMI) or Biratnagar Airport (BIR) connects daily from Kathmandu, followed by a scenic hill drive via Basantapur.", "तुमलिंगटार या विराटनगर हवाई अड्डे तक काठमांडू से उड़ान लेकर बसंतपुर मार्ग से पहाड़ी ड्राइव करें।"),
                bus = LocalizedText("Regional jeeps and mountain buses travel from Dharan and Myanglung Bazaar along the Mid-Hill Highway.", "धरान और म्यांगलुंग बाजार से मध्य-पहाड़ी राजमार्ग पर नियमित जीप व बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Myanglung Dhaka Weaving Town (18 km)", "म्यांगलुंग ढाका वस्त्र नगर (18 किमी)"),
                LocalizedText("Tinjure Rhododendron Forest (32 km)", "तिनजुरे बुरांस वन (32 किमी)"),
                LocalizedText("Sankranti Bazaar Valley View (20 km)", "संक्रांति बाजार (20 किमी)")
            ),
            latitude = 27.1944,
            longitude = 87.5819,
            rating = 4.6,
            wikiTitle = "Hyatung_Waterfall",
            commonsQuery = "Hyatung Waterfall Terhathum Nepal"
        ),
        TouristPlace(
            id = "np_janaki_mandir",
            country = Country.NEPAL,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("Janaki Mandir, Janakpur", "जानकी मंदिर, जनकपुरधाम"),
            region = LocalizedText("Madhesh Province, Nepal", "मधेश प्रदेश, नेपाल"),
            tagline = LocalizedText(
                "Dazzling white marble Rajput-Mughal palace shrine honoring Goddess Sita's birthplace",
                "माता सीता की पावन जन्मस्थली पर निर्मित श्वेत संगमरमर का भव्य नौलखा मंदिर"
            ),
            overview = LocalizedText(
                "Rising like a luminous ivory fairy-tale palace in the sacred city of Janakpurdham, Janaki Mandir is Nepal's grandest Hindu temple dedicated to Goddess Sita (Janaki), revered across South Asia as the daughter of Mithila and consort of Lord Rama. Spanning nearly 4,860 square meters, its three-story white marble and stone structure blends Rajput, Mughal, and Maithili artistry with 60 ornate rooms, soaring domes, lattice balconies, and vivid Mithila art murals.\n\n" +
                    "Inside the peaceful sunlit courtyard, devotional Maithili hymns float through the air while pilgrims circumambulate the gilded idol of Goddess Sita and visit the adjoining Vivaha Mandap celebrating the divine wedding of Rama and Sita.\n\n" +
                    "More than 70 sacred ponds—including luminous Ganga Sagar and Dhanush Sagar—surround the temple, illuminating Janakpur in timeless devotion.",
                "पावन जनकपुरधाम के हृदय में किसी भव्य श्वेत राजमहल समान सुशोभित जानकी मंदिर माता सीता (जानकी) को समर्पित नेपाल का सबसे विशाल हिंदू मंदिर है। लगभग 4,860 वर्ग मीटर में फैला यह तीन-मंजिला श्वेत संगमरमर भवन राजपूत, मुगल और मैथिली स्थापत्य का अनुपम संगम है, जिसमें 60 भव्य कक्ष, सुंदर गुंबद और रंगीन मिथिला भित्तिचित्र सुशोभित हैं।\n\n" +
                    "मंदिर प्रांगण में मधुर मैथिली भजन गूँजते रहते हैं और समीप ही स्थित सुंदर 'विवाह मंडप' श्रीराम व माता सीता के दिव्य विवाह प्रसंग को जीवंत करता है।\n\n" +
                    "नगर के चारों ओर स्थित गंगा सागर और धनुष सागर जैसे 70 से अधिक पावन सरोवर जनकपुर की आध्यात्मिक शोभा बढ़ाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Celebrated in the Valmiki Ramayana as ancient Mithila—kingdom of philosopher-king Janaka where Sita emerged from the furrowed earth and Lord Rama strung the mighty Shiva Dhanush—the site drew pilgrims for millennia. The magnificent white marble edifice seen today was built in 1910 by Queen Vrisha Bhanu Kunwari of Tikamgarh (Madhya Pradesh, India) at a historic cost of nine lakh rupees, earning its affectionate nickname 'Naulakha Mandir'.",
                "वाल्मीकि रामायण में राजा जनक की प्राचीन मिथिला नगरी के रूप में वर्णित इस पावन स्थल पर माता सीता का प्राकट्य और श्रीराम द्वारा शिव धनुष भंग की लीला हुई थी। वर्तमान भव्य श्वेत संगमरमर मंदिर का निर्माण 1910 में टीकमगढ़ (भारत) की महारानी वृषभानु कुँवरी ने नौ लाख रुपये की लागत से कराया था, जिस कारण इसे 'नौलखा मंदिर' भी कहा जाता है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Janakpurdham is the cultural capital of Mithila art—one of South Asia's oldest living folk painting traditions created primarily by Maithil women—and hosts breathtaking celebrations during Vivah Panchami (Nov/Dec) and Ram Navami. Evenings along Ganga Sagar Pond feature a radiant Ganga Aarti drawing families from both Nepal and Bihar.",
                "आज जनकपुरधाम विश्व प्रसिद्ध मिथिला (मधुबनी) चित्रकला और मैथिली संस्कृति की जीवंत राजधानी है। विवाह पंचमी और राम नवमी पर यहाँ लाखों श्रद्धालु उमड़ते हैं, तथा गंगा सागर सरोवर की संध्या आरती अद्भुत आकर्षण बिखेरती है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit Janaki Mandir both in bright morning sunlight and after dusk when colorful lights transform the marble palace.\n• Step into the ornate pagoda-style Vivaha Mandap garden right next door and attend the evening Ganga Aarti at Ganga Sagar Pond.\n• Visit the Janakpur Women's Development Center (JWDC) to watch master Maithil women artists paint vibrant Mithila artworks and ceramics.\n• Ride Nepal's charming cross-border passenger train connecting Jaynagar (Bihar) directly to Janakpur.",
                "• सुबह की सुनहरी धूप और रात्रि की रंगीन रोशनी—दोनों समय जानकी मंदिर के भव्य दर्शन करें।\n• पास ही स्थित सुंदर विवाह मंडप उद्यान देखें और संध्या समय गंगा सागर सरोवर की आरती में शामिल हों।\n• जनकपुर महिला विकास केंद्र (JWDC) में मैथिल महिला कलाकारों की विश्व प्रसिद्ध मिथिला चित्रकला देखें।\n• जयनगर (बिहार) और जनकपुर के बीच चलने वाली सीमा-पार यात्री ट्रेन का अनूठा अनुभव लें।"
            ),
            bestTimeToVisit = LocalizedText("October to March (Vivah Panchami in Nov/Dec)", "अक्टूबर से मार्च (विवाह पंचमी विशेष)"),
            howToReach = HowToReach(
                train = LocalizedText("Direct cross-border Nepal Railway passenger trains link Jaynagar (Bihar, India) straight to Janakpurdham.", "बिहार के जयनगर स्टेशन से सीधी नेपाल रेलवे यात्री ट्रेन जनकपुरधाम तक चलती है।"),
                flight = LocalizedText("Janakpur Airport (JKR) is just 3.5 km from the temple with frequent 25-minute flights from Kathmandu.", "जनकपुर हवाई अड्डा (JKR) मंदिर से मात्र 3.5 किमी दूर है; काठमांडू से 25 मिनट की दैनिक उड़ान है।"),
                bus = LocalizedText("Regular highway buses connect Kathmandu (225 km), Birgunj, and Sitamarhi/Madhubani in Bihar.", "काठमांडू, बीरगंज और बिहार के सीतामढ़ी व मधुबनी से नियमित बसें चलती हैं।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Vivaha Mandap Sacred Pavilion (200 m)", "विवाह मंडप (200 मीटर)"),
                LocalizedText("Ganga Sagar Pond Evening Aarti (500 m)", "गंगा सागर सरोवर आरती (500 मीटर)"),
                LocalizedText("Dhanushadham Sacred Forest (18 km)", "धनुषाधाम पावन वन (18 किमी)")
            ),
            latitude = 26.7304,
            longitude = 85.9255,
            rating = 4.9,
            wikiTitle = "Janaki_Mandir",
            commonsQuery = "Janaki Mandir Janakpur Nepal temple"
        )
    )
}
