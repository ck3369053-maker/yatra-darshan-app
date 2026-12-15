package com.example.data.catalog

import com.example.data.model.Country
import com.example.data.model.HowToReach
import com.example.data.model.LocalizedText
import com.example.data.model.PlaceCategory
import com.example.data.model.TouristPlace

object BhutanPlacesPart2 {

    val places: List<TouristPlace> = listOf(
        TouristPlace(
            id = "bt_bumthang",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Bumthang (Jakar) Valley", "बुमथांग (जाकर) घाटी"),
            region = LocalizedText("Bumthang, Central Bhutan", "बुमथांग, मध्य भूटान"),
            tagline = LocalizedText(
                "Spiritual heartland of Bhutan—four idyllic alpine valleys of buckwheat fields & ancient shrines",
                "भूटान का आध्यात्मिक हृदय—कुट्टू के खेतों, सेब बागानों और प्राचीन मठों की चार सुरम्य घाटियाँ"
            ),
            overview = LocalizedText(
                "Often called the 'Switzerland of Bhutan', Bumthang encompasses four broad, sunlit glacial valleys—Chokhor (Jakar), Tang, Chhume, and Ura—cradled between 2,600 and 4,000 meters in central Bhutan. Gently sloping meadows of pink buckwheat blossoms, pine forests, clear trout rivers, and apple orchards give Bumthang a storybook pastoral serenity.\n\n" +
                    "More than its landscape, Bumthang is Bhutan's oldest spiritual cradle, dotted with extraordinarily sacred monasteries including 7th-century Jambay Lhakhang, Kurjey Lhakhang (bearing Guru Padmasambhava's body imprint in rock), and Tamshing Lhakhang.\n\n" +
                    "Watching over Jakar Valley from a forested spur stands whitewashed Jakar Dzong—'Castle of the White Bird'.",
                "'भूटान का स्विट्ज़रलैंड' कहलाने वाला बुमथांग मध्य भूटान में 2,600 से 4,000 मीटर की ऊँचाई पर चोखोर (जाकर), तांग, छूमे और उरा नामक चार शांत हिमनद घाटियों से बना है। गुलाबी कुट्टू के खेत, चीड़ के जंगल, निर्मल नदियाँ और सेब के बागान इसे स्वर्गिक ग्रामीण सौंदर्य प्रदान करते हैं।\n\n" +
                    "बुमथांग भूटान का सबसे प्राचीन आध्यात्मिक केंद्र भी है, जहाँ सातवीं सदी का जम्बे लखांग, गुरु पद्मसंभव के पावन चिह्न वाला कुर्जे लखांग और तामशिंग मठ स्थित हैं।\n\n" +
                    "जाकर घाटी के ऊपर पहाड़ी पर श्वेत 'जाकर जोंग' ('श्वेत पक्षी का दुर्ग') गौरवपूर्वक खड़ा है।"
            ),
            historyAndOrigin = LocalizedText(
                "Bumthang was the very stage where Guru Padmasambhava first introduced Buddhism to Bhutan in 746 CE after healing King Sindhu Raja of Chakhar. Earlier still, Tibetan King Songtsen Gampo built Jambay Lhakhang in 659 CE. In the 15th century, Bhutan's most celebrated indigenous saint, Pema Lingpa, was born here and founded Tamshing Lhakhang in 1501.",
                "746 ईस्वी में गुरु पद्मसंभव ने यहीं राजा सिंधु राजा का उपचार कर भूटान में बौद्ध धर्म का प्रथम प्रचार किया था। इससे भी पूर्व 659 ईस्वी में जम्बे लखांग निर्मित हुआ और 1501 में महान भूटानी संत पेमा लिंगपा ने तामशिंग मठ की स्थापना की।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Bumthang offers travelers an unhurried, deeply authentic glimpse of traditional Bhutanese country life—handwoven wool 'Yathra' textiles in Chhume, artisan Swiss-style Bumthang cheese and wildflower honey, hearty buckwheat noodles (puta), and sacred autumn fire-blessing festivals at Jambay Lhakhang.",
                "आज बुमथांग यात्रियों को पारंपरिक भूटानी जीवन का प्रामाणिक स्वाद देता है—छूमे गाँव के हाथ से बुने ऊनी 'याथरा' वस्त्र, स्थानीय चीज़ व जंगली शहद, स्वादिष्ट कुट्टू नूडल्स (पुता) और जम्बे लखांग का प्रसिद्ध अग्नि उत्सव यहाँ की पहचान हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Take the peaceful flat heritage walk connecting Jambay Lhakhang, Kurjey Lhakhang, and Tamshing Lhakhang across the Chamkhar Chhu suspension bridge.\n• Drive out to medieval stone-cobbled Ura Valley for breathtaking pastoral views framed by forested ridges.\n• Sample Bumthang's signature buckwheat pancakes (khule), local Gouda cheese, and wild Himalayan honey.\n• Visit Chhume weaving stalls to watch artisans craft colorful geometric wool Yathra fabrics on traditional looms.",
                "• चमखर छू नदी के पुल को पार करते हुए जम्बे लखांग, कुर्जे लखांग और तामशिंग लखांग की शांत पैदल धरोहर सैर करें।\n• मध्यकालीन पाषाण गलियों वाली सुरम्य उरा घाटी की एक दिवसीय यात्रा अवश्य करें।\n• बुमथांग के प्रसिद्ध कुट्टू पैनकेक (खुले), स्थानीय पनीर और शुद्ध हिमालयी शहद का स्वाद लें।\n• छूमे गाँव में पारंपरिक करघों पर बुने जाने वाले रंगीन ऊनी 'याथरा' वस्त्र देखें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Enter via Hasimara / Phuentsholing border onward across central Bhutan.", "हसीमारा और फुएंत्शोलिंग सीमा से मध्य भूटान मार्ग द्वारा पहुँचें।"),
                flight = LocalizedText("Bathpalathang Domestic Airport in Jakar (BUT) connects in 35 scenic minutes from Paro.", "जाकर स्थित बाथपालाथांग हवाई अड्डा (BUT) पारो से मात्र 35 मिनट की दर्शनीय उड़ान पर है।"),
                bus = LocalizedText("Scenic 2.5-hour drive east of Trongsa crossing picturesque Yotong La Pass (3,425 m).", "ट्रोंगसा से योतोंग ला दर्रा पार करते हुए 2.5 घंटे की सुंदर ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jambay & Kurjey Sacred Monasteries (5 km)", "जम्बे व कुर्जे मठ (5 किमी)"),
                LocalizedText("Mebar Tsho / Burning Lake Gorge (12 km)", "मेबार त्शो पावन कुंड (12 किमी)"),
                LocalizedText("Ura Traditional Alpine Village (48 km)", "उरा पारंपरिक गाँव (48 किमी)")
            ),
            latitude = 27.5495,
            longitude = 90.7525,
            rating = 4.9,
            wikiTitle = "Bumthang_District",
            commonsQuery = "Bumthang Jakar Dzong Kurjey Lhakhang Bhutan"
        ),
        TouristPlace(
            id = "bt_chele_la_haa",
            country = Country.BHUTAN,
            category = PlaceCategory.HILL_STATIONS,
            name = LocalizedText("Chele La Pass & Haa Valley", "चेले ला दर्रा एवं हा घाटी"),
            region = LocalizedText("Paro–Haa Border, Western Bhutan", "पारो-हा सीमा, पश्चिमी भूटान"),
            tagline = LocalizedText(
                "Bhutan's highest motorable mountain pass (3,988 m) descending into untouched Haa Valley",
                "3,988 मीटर ऊँचा भूटान का सर्वोच्च मोटर योग्य दर्रा और शांत, अछूती हा घाटी"
            ),
            overview = LocalizedText(
                "Soaring to 3,988 meters between Paro and Haa, Chele La is the highest paved motorable mountain pass in Bhutan. Flanked by thousands of tall white prayer poles billowing in crisp alpine winds, the ridge rewards travelers with astonishing views of sacred Mount Jomolhari (7,326 m)—the 'Bride of Kanchenjunga'—and shimmering Jichu Drake.\n\n" +
                    "Continuing westward down winding fir and rhododendron switchbacks reveals the hidden sanctuary of Haa Valley—one of Bhutan's smallest, quietest, and least-visited districts, steeped in ancient Bon and Buddhist folklore.\n\n" +
                    "Traditional three-story timber villages, yak herder pastures, and twin 7th-century Black and White Dove temples make Haa an unforgettable off-the-beaten-path jewel.",
                "पारो और हा घाटी के मध्य 3,988 मीटर की ऊँचाई पर स्थित चेले ला भूटान का सबसे ऊँचा मोटर योग्य पर्वतीय दर्रा है। श्वेत प्रार्थना ध्वजों से सजे इस शिखर से पावन माउंट जोमोलहारी (7,326 मीटर) और जिचु ड्रेक के भव्य हिमशिखर अत्यंत निकट दिखाई देते हैं।\n\n" +
                    "दर्रे से पश्चिम की ओर बुरांस और देवदार वनों से उतरने पर छिपी हुई 'हा घाटी' खुलती है, जो भूटान की सबसे शांत, हरियाली से भरी और कम भीड़भाड़ वाली घाटी है।\n\n" +
                    "पारंपरिक तीन-मंजिला काष्ठ घर, याक चरागाह और सातवीं सदी के श्वेत व कृष्ण कबूतर मंदिर (लखांग कार्पो व नागपो) इसे अद्वितीय बनाते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Meaning 'Hidden-Land Rice Valley', Haa was closed to international visitors until 2002, preserving its ancestral alpine rhythms intact. Sacred legend relates that in the 7th century Tibetan King Songtsen Gampo released two pigeons—one white and one black—whose landing spots guided the founding of Haa's ancient twin shrines, Lhakhang Karpo and Lhakhang Nagpo.",
                "'छिपी हुई धान घाटी' अर्थ वाली हा घाटी 2002 तक अंतरराष्ट्रीय पर्यटकों के लिए बंद रही, जिससे इसकी प्राचीन परंपरा आज भी पूरी तरह सुरक्षित है। सातवीं सदी में राजा सोंगत्सेन गम्पो द्वारा छोड़े गए श्वेत और काले कबूतरों के आधार पर यहाँ लखांग कार्पो और लखांग नागपो मंदिरों की स्थापना हुई।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Haa celebrates its pastoral nomadic heritage each July with the joyful Haa Summer Festival featuring yak rides, traditional archery, folk songs, and Haa's signature steamed buckwheat dumplings called 'Hoentay'. Chele La also serves as the launching trailhead for a serene ridge walk to cliffside Kila Goenpa—Bhutan's oldest nunnery.",
                "आज हा घाटी में प्रतिवर्ष जुलाई में 'हा समर फेस्टिवल' मनाया जाता है, जिसमें पारंपरिक तीरंदाजी, याक संस्कृति और प्रसिद्ध कुट्टू मोमो 'होएन्ते' का आनंद मिलता है। चेले ला से भूटान के सबसे प्राचीन महिला मठ 'किला गोएन्पा' तक सुंदर पैदल मार्ग जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Drive up to Chele La early in the morning for clear Himalayan panoramas of Mount Jomolhari before clouds rise.\n• Hike 45 minutes through fragrant pine woods below the pass to peaceful cliffside Kila Goenpa Nunnery.\n• Descend into Haa Valley to visit Lhakhang Karpo (White Temple), Lhakhang Nagpo (Black Temple), and local village homestays.\n• Taste freshly steamed Haa 'Hoentay' buckwheat dumplings stuffed with turnip greens and mountain cheese.",
                "• माउंट जोमोलहारी के स्पष्ट हिमदर्शन हेतु सुबह जल्दी चेले ला दर्रे पर पहुँचें।\n• दर्रे के पास से 45 मिनट की शांत वन सैर कर चट्टान पर स्थित प्राचीन किला गोएन्पा मठ देखें।\n• हा घाटी उतरकर लखांग कार्पो (श्वेत मंदिर) और लखांग नागपो (कृष्ण मंदिर) के दर्शन करें।\n• हा घाटी के प्रसिद्ध पारंपरिक व्यंजन 'होएन्ते' (कुट्टू डम्पलिंग) का स्वाद अवश्य चखें।"
            ),
            bestTimeToVisit = LocalizedText("March to June & September to November", "मार्च से जून और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Enter via Hasimara / Phuentsholing border onward to Paro.", "हसीमारा और फुएंत्शोलिंग सीमा से पारो पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 38 km east of Chele La (~1.5 hrs uphill drive).", "पारो हवाई अड्डा (PBH) चेले ला दर्रे से 38 किमी (लगभग 1.5 घंटे) पूर्व में है।"),
                bus = LocalizedText("Scenic paved mountain road climbs 37 km from Paro to Chele La, then descends 26 km into Haa town.", "पारो से 37 किमी की पहाड़ी ड्राइव से चेले ला और फिर 26 किमी नीचे हा शहर पहुँचें।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Kila Goenpa Cliffside Nunnery (45 min hike)", "किला गोएन्पा मठ (45 मिनट पैदल)"),
                LocalizedText("Lhakhang Karpo & Nagpo Temples (26 km)", "लखांग कार्पो व नागपो मंदिर (26 किमी)"),
                LocalizedText("Paro Valley Viewpoints (35 km)", "पारो घाटी व्यूपॉइंट्स (35 किमी)")
            ),
            latitude = 27.3728,
            longitude = 89.3389,
            rating = 4.9,
            wikiTitle = "Chele_La",
            commonsQuery = "Chele La Pass Haa Valley Bhutan Jomolhari"
        ),
        TouristPlace(
            id = "bt_jigme_dorji_park",
            country = Country.BHUTAN,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Jigme Dorji National Park", "जिग्मे दोर्जी राष्ट्रीय उद्यान"),
            region = LocalizedText("Gasa, Paro & Punakha Highlands", "गासा, पारो व पुनाखा हिमालय"),
            tagline = LocalizedText(
                "Glacial alpine kingdom sheltering snow leopards, Royal Bengal tigers & Bhutan's iconic Takin",
                "हिम तेंदुए, रॉयल बंगाल टाइगर और भूटान के राष्ट्रीय पशु ताकिन का विशाल हिमालयी अभयारण्य"
            ),
            overview = LocalizedText(
                "Spanning an extraordinary 4,316 square kilometers across northwestern Bhutan from warm 1,400-meter broadleaf valleys up to glistening 7,000-meter peaks like Jomolhari and Jichu Drake, Jigme Dorji National Park is Bhutan's second-largest national park and one of Earth's most biologically diverse mountain sanctuaries.\n\n" +
                    "Remarkably, it is the only protected wilderness on the planet where the ranges of the Royal Bengal Tiger and the elusive high-altitude Snow Leopard naturally overlap—alongside Bhutan's national animal the Takin, Himalayan blue sheep, red pandas, and over 300 vibrant bird species.\n\n" +
                    "Inside its pristine borders lie ancient nomadic yak-herding settlements of Laya and Lingzhi, healing natural hot springs at Gasa, and the headwaters of Bhutan's great rivers.",
                "उत्तर-पश्चिम भूटान में 4,316 वर्ग किमी में फैला जिग्मे दोर्जी राष्ट्रीय उद्यान 1,400 मीटर की हरी घाटियों से लेकर 7,000 मीटर ऊँचे जोमोलहारी हिमशिखर तक विस्तारित है। यह भूटान का दूसरा सबसे बड़ा और जैव-विविधता से समृद्ध अभयारण्य है।\n\n" +
                    "यह पृथ्वी का एकमात्र अभयारण्य है जहाँ रॉयल बंगाल टाइगर और उच्च हिमालयी हिम तेंदुए का प्राकृतिक आवास एक साथ मिलता है। साथ ही यहाँ भूटान का राष्ट्रीय पशु ताकिन, रेड पांडा, ब्लू शीप और 300 से अधिक पक्षी प्रजातियाँ निवास करती हैं।\n\n" +
                    "इसकी सीमाओं में लाया और लिंग्ज़ी के पारंपरिक याक-पालक गाँव तथा गासा के औषधीय गर्म जल के कुंड स्थित हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Originally established in 1974 as a wildlife sanctuary and formally gazetted as a National Park in 1993, it honors Bhutan's visionary Third Dragon King, Jigme Dorji Wangchuck, who championed modern environmental stewardship alongside cultural preservation—laying the foundation for Bhutan's constitutional commitment to keep over 60% of the nation forever under forest cover.",
                "1974 में वन्यजीव अभयारण्य के रूप में स्थापित और 1993 में राष्ट्रीय उद्यान घोषित यह क्षेत्र भूटान के तृतीय नरेश जिग्मे दोर्जी वांगचुक को समर्पित है, जिन्होंने भूटान की पर्यावरण संरक्षण नीति की सुदृढ़ नींव रखी।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Jigme Dorji National Park anchors Bhutan's legendary Jomolhari and Snowman trekking trails while welcoming day-trippers into its lower southern gateways at Dodena (Cheri & Tango monasteries) and Gasa Tsachu hot springs. Every October, the magical Royal Highlander Festival in Laya celebrates nomadic Layap culture with conical bamboo hats, yak parades, and highland folk songs.",
                "आज यह उद्यान प्रसिद्ध जोमोलहारी ट्रेक का केंद्र है तथा थिम्पू के पास दोदेना और गासा गर्म जल कुंड इसके सुगम प्रवेश द्वार हैं। प्रतिवर्ष अक्टूबर में लाया में भव्य 'रॉयल हाईलैंडर फेस्टिवल' मनाया जाता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• For an effortless day taste of the park from Thimphu, hike up from Dodena bridge to serene Tango and Cheri hillside monasteries amid dense pine forests.\n• Visit the steaming mineral pools of Gasa Tsachu hot springs nestled beside the Mo Chhu river.\n• Trekking enthusiasts can take the iconic Jomolhari Base Camp trek for close-up glacial vistas and rare Himalayan blue poppies.\n• Always travel with a licensed Bhutanese nature guide who can identify rare Himalayan orchids and alpine wildlife.",
                "• थिम्पू से एक दिवसीय यात्रा हेतु दोदेना पुल से घने जंगलों के बीच शांत तांगो और चेरी मठ की पैदल सैर करें।\n• मो छू नदी किनारे स्थित गासा त्साछु के प्राकृतिक गर्म खनिज कुंडों का अनुभव लें।\n• ट्रेकिंग प्रेमी जोमोलहारी बेस कैंप ट्रेक पर दुर्लभ ब्लू पॉपी फूल और हिमनद निहार सकते हैं।\n• दुर्लभ वनस्पतियों और पक्षियों की पहचान के लिए स्थानीय प्रकृति गाइड साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("March to May (Rhododendrons) & September to November", "मार्च से मई और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Thimphu or Punakha.", "हसीमारा व फुएंत्शोलिंग सीमा से थिम्पू या पुनाखा पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) connects in 1.5 hrs to Dodena southern park gate near Thimphu.", "पारो हवाई अड्डा (PBH) से थिम्पू के पास दोदेना प्रवेश द्वार 1.5 घंटे दूर है।"),
                bus = LocalizedText("Southern park gateways lie just 40 minutes north of Thimphu (Dodena) and 3 hours north of Punakha (Gasa).", "थिम्पू से दोदेना मात्र 40 मिनट और पुनाखा से गासा लगभग 3 घंटे की ड्राइव पर है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Tango & Cheri Forest Monasteries (Dodena Gate)", "तांगो व चेरी मठ (दोदेना द्वार)"),
                LocalizedText("Gasa Tsachu Natural Hot Springs (Gasa)", "गासा त्साछु गर्म जल कुंड"),
                LocalizedText("Jomolhari Sacred Peak Viewpoints", "जोमोलहारी हिमशिखर व्यूपॉइंट")
            ),
            latitude = 27.8500,
            longitude = 89.6500,
            rating = 4.9,
            wikiTitle = "Jigme_Dorji_National_Park",
            commonsQuery = "Jigme Dorji National Park Bhutan Jomolhari Takin"
        ),
        TouristPlace(
            id = "bt_royal_manas_park",
            country = Country.BHUTAN,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Royal Manas National Park", "रॉयल मानस राष्ट्रीय उद्यान"),
            region = LocalizedText("Zhemgang & Sarpang, Southern Bhutan", "झेमगांग व सरपांग, दक्षिणी भूटान"),
            tagline = LocalizedText(
                "Bhutan's oldest national park—lush subtropical rainforest of golden langurs & wild tigers",
                "भूटान का सबसे प्राचीन राष्ट्रीय उद्यान—सुनहरे लंगूरों और जंगली बाघों का उष्णकटिबंधीय वर्षावन"
            ),
            overview = LocalizedText(
                "Blanketing 1,057 square kilometers of emerald subtropical rainforests and foaming Manas River gorges along Bhutan's southern foothills, Royal Manas National Park is the crown jewel of Himalayan biodiversity. Forming a seamless trans-boundary wildlife corridor directly with India's UNESCO Manas National Park in Assam, it protects more animal and plant species per square kilometer than anywhere else in Bhutan.\n\n" +
                    "Among its towering fig trees and riverside meadows thrive the dazzling endangered Golden Langur—found exclusively in this narrow Bhutan–Assam belt—alongside Royal Bengal Tigers, Asian elephants, clouded leopards, gaur, hornbills, and over 530 dazzling bird species.\n\n" +
                    "Gliding by rubber raft down the sparkling turquoise Manas River offers a surreal rainforest wilderness experience.",
                "दक्षिणी भूटान की तलहटी में 1,057 वर्ग किमी में फैला रॉयल मानस राष्ट्रीय उद्यान भूटान की जैव-विविधता का सर्वोच्च मुकुट है। भारत के असम स्थित मानस राष्ट्रीय उद्यान के साथ एक साझा सीमा-पार वन्यजीव गलियारा बनाते हुए यह घने उष्णकटिबंधीय वर्षावनों और मानस नदी की घाटियों को समेटे हुए है।\n\n" +
                    "यहाँ के ऊँचे वृक्षों में विश्व के अत्यंत दुर्लभ 'सुनहरे लंगूर' (गोल्डन लंगूर) निवास करते हैं, साथ ही रॉयल बंगाल टाइगर, एशियाई हाथी, क्लाउडेड लेपर्ड, हॉर्नबिल और 530 से अधिक पक्षी प्रजातियाँ पाई जाती हैं।\n\n" +
                    "नीली-हरी मानस नदी पर शांत राफ्टिंग सफारी यात्रियों को अछूते वर्षावन का रोमांचक अनुभव कराती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Protected as a royal wildlife sanctuary since 1966—making it Bhutan's oldest conservation area—it was formally declared Royal Manas National Park in 1993. Joint Bhutan–India cross-border conservation patrols have turned the Greater Manas landscape into one of Asia's most celebrated transboundary biodiversity triumphs.",
                "1966 से शाही वन्यजीव अभयारण्य के रूप में सुरक्षित यह भूटान का सबसे प्राचीन संरक्षित क्षेत्र है, जिसे 1993 में रॉयल मानस राष्ट्रीय उद्यान घोषित किया गया। भारत और भूटान के संयुक्त संरक्षण प्रयासों ने इसे एशिया का गौरवशाली जैव-विविधता मॉडल बनाया है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Royal Manas leads community-based eco-tourism in southern Bhutan through the charming Panbang Eco-Camp, operated jointly with indigenous Khengpa villagers. Travelers enjoy guided rainforest birding walks, gentle river rafting, bamboo craft demonstrations, and starlit campfire nights beside the roaring river.",
                "आज दक्षिणी भूटान में स्थानीय खेंगपा समुदाय द्वारा संचालित पानबांग इको-कैंप यात्रियों को गाइडेड बर्डवॉचिंग, शांत रिवर राफ्टिंग, बांस शिल्प और नदी किनारे प्रकृति-आधारित आतिथ्य का अद्भुत अनुभव देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Base yourself at Panbang Eco-Lodge for guided Golden Langur spotting, Great Hornbill watching, and Manas River rafting.\n• Carry quality binoculars—southern Bhutan is a paradise for spotting rare hornbills, trogons, and vibrant butterflies.\n• Visit traditional Khengpa villages in Zhemgang famous for delicate woven bamboo baskets and forest hospitality.\n• Pack light breathable cottons, good walking shoes, and insect repellent for the warm subtropical forest.",
                "• दुर्लभ गोल्डन लंगूर, ग्रेट हॉर्नबिल दर्शन और मानस नदी राफ्टिंग के लिए पानबांग इको-लॉज में ठहरें।\n• पक्षी और रंगीन तितलियों के अद्भुत दर्शन हेतु अच्छी दूरबीन अवश्य साथ रखें।\n• झेमगांग के पारंपरिक खेंगपा गाँवों में उत्कृष्ट बांस हस्तशिल्प और ग्रामीण आतिथ्य का अनुभव करें।\n• गर्म वर्षावन जलवायु के लिए हल्के सूती वस्त्र, मजबूत जूते और मच्छर रोधी क्रीम रखें।"
            ),
            bestTimeToVisit = LocalizedText("November to March (Cool, dry rainforest season)", "नवंबर से मार्च (शीतल और शुष्क वर्षावन मौसम)"),
            howToReach = HowToReach(
                train = LocalizedText("Barpeta Road (BPRD) in Assam (India) is just 45 km south of the Gelephu / Panbang border belt.", "असम (भारत) का बरपेटा रोड स्टेशन (BPRD) सीमा से लगभग 45 किमी दक्षिण में है।"),
                flight = LocalizedText("Gelephu Domestic Airport (GLU) links to Paro; Guwahati International Airport (India) is ~4 hrs away.", "गेलेफू हवाई अड्डा (GLU) पारो से जुड़ा है तथा गुवाहाटी एयरपोर्ट लगभग 4 घंटे दूर है।"),
                bus = LocalizedText("Accessible via scenic southern forest highway from Gelephu or Tingtibi / Zhemgang.", "गेलेफू या झेमगांग से हरे-भरे दक्षिणी वन राजमार्ग द्वारा पानबांग पहुँचा जाता है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Panbang Eco-Camp & River Confluence (5 km)", "पानबांग इको-कैंप व नदी संगम (5 किमी)"),
                LocalizedText("Tingtibi Birding Corridor (45 km)", "टिंगटिबी पक्षी विहार मार्ग (45 किमी)"),
                LocalizedText("Zhemgang Bamboo Heritage Villages (60 km)", "झेमगांग बांस शिल्प ग्राम (60 किमी)")
            ),
            latitude = 26.8667,
            longitude = 90.9500,
            rating = 4.8,
            wikiTitle = "Royal_Manas_National_Park",
            commonsQuery = "Royal Manas National Park Bhutan Golden Langur"
        ),
        TouristPlace(
            id = "bt_jsw_park",
            country = Country.BHUTAN,
            category = PlaceCategory.NATIONAL_PARKS,
            name = LocalizedText("Jigme Singye Wangchuck National Park", "जिग्मे सिंग्ये वांगचुक राष्ट्रीय उद्यान"),
            region = LocalizedText("Black Mountains, Central Bhutan", "ब्लैक माउंटेन, मध्य भूटान"),
            tagline = LocalizedText(
                "Pristine old-growth Black Mountain wilderness bridging central Bhutan's diverse ecosystems",
                "मध्य भूटान के ब्लैक माउंटेन में फैला प्राचीन वनों, पक्षियों और लाल पांडा का विशाल अभयारण्य"
            ),
            overview = LocalizedText(
                "Encompassing 1,730 square kilometers across the mystical Black Mountains right at the geographic heart of Bhutan, Jigme Singye Wangchuck National Park safeguards the nation's largest expanse of untouched temperate old-growth conifer and broadleaf forest. Elevations sweep dramatically from 600 meters up to the sacred 4,925-meter summit of Jowo Durshing.\n\n" +
                    "Because it connects directly with Royal Manas to the south and Phobjikha's wetlands on its western edge, the park functions as a vital biological bridge sheltering over 440 bird species, red pandas, golden langurs, musk deer, and Himalayan black bears.\n\n" +
                    "Scenic mountain trails like the Nabji–Korphu Community Trek wind through unspoiled villages untouched by modern rush.",
                "भूटान के भौगोलिक केंद्र में ब्लैक माउंटेन पर्वतमाला में 1,730 वर्ग किमी में फैला जिग्मे सिंग्ये वांगचुक राष्ट्रीय उद्यान देश के सबसे विस्तृत प्राचीन समशीतोष्ण वनों की रक्षा करता है। इसकी ऊँचाई 600 मीटर से लेकर 4,925 मीटर ऊँचे पावन जोवो दुर्शिंग शिखर तक जाती है।\n\n" +
                    "रॉयल मानस और फोबजिखा घाटी को जोड़ने वाला यह उद्यान 440 से अधिक पक्षी प्रजातियों, रेड पांडा, गोल्डन लंगूर, कस्तूरी मृग और हिमालयी काले भालू का प्रमुख जैविक गलियारा है।\n\n" +
                    "प्रसिद्ध नबजी-कोरफू सामुदायिक ट्रेक यात्रियों को शांत प्राचीन गाँवों और अछूते जंगलों की सैर कराता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Initially created as Black Mountains National Park in 1995, the sanctuary was renamed in 2003 in tribute to Bhutan's Fourth Dragon King, Jigme Singye Wangchuck—architect of the world-famous Gross National Happiness philosophy that places ecological harmony at the center of human wellbeing.",
                "1995 में 'ब्लैक माउंटेन नेशनल पार्क' के रूप में स्थापित इस उद्यान का नाम 2003 में भूटान के चतुर्थ नरेश जिग्मे सिंग्ये वांगचुक के सम्मान में रखा गया, जिन्होंने 'सकल राष्ट्रीय सुख' (GNH) की विश्व प्रसिद्ध अवधारणा दी।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, the park pioneers Bhutan's acclaimed community eco-trekking where indigenous Monpa villages—among Bhutan's earliest inhabitants—welcome trekkers with homestay hospitality, organic mountain cuisine, and forest conservation storytelling.",
                "आज यह उद्यान भूटान के अग्रणी सामुदायिक इको-ट्रेकिंग का केंद्र है, जहाँ प्राचीन मोनपा समुदाय के गाँव यात्रियों का आत्मीय स्वागत करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Drive across picturesque Pele La Pass (3,420 m) on the park's northern boundary to spot wild yaks and misty bamboo ridges.\n• Birdwatchers can explore the legendary Zhemgang–Trongsa highway corridor famed for Rufous-necked Hornbills and Ward's Trogons.\n• Trekkers seeking authentic rural culture can walk the gentle low-altitude Nabji–Korphu Trail.\n• Carry layered mountain gear and rain protection as Black Mountain ridge weather shifts rapidly.",
                "• उद्यान की उत्तरी सीमा पर स्थित सुंदर पेले ला दर्रे (3,420 मीटर) पर याक और धुंधली पहाड़ियों का दृश्य देखें।\n• पक्षी प्रेमी ट्रोंगसा-झेमगांग वन मार्ग पर दुर्लभ हॉर्नबिल और ट्रोगन पक्षियों का अवलोकन कर सकते हैं।\n• शांत ग्रामीण संस्कृति के अनुभव हेतु सुगम नबजी-कोरफू सामुदायिक ट्रेक करें।\n• बदलते पर्वतीय मौसम के लिए गर्म परतदार कपड़े और रेन जैकेट साथ रखें।"
            ),
            bestTimeToVisit = LocalizedText("October to April", "अक्टूबर से अप्रैल"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward into central Bhutan.", "हसीमारा और फुएंत्शोलिंग सीमा से मध्य भूटान पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) or Bumthang Domestic Airport (BUT) serve as primary gateways.", "पारो अंतरराष्ट्रीय हवाई अड्डा या बुमथांग घरेलू हवाई अड्डा प्रमुख प्रवेश द्वार हैं।"),
                bus = LocalizedText("Directly borders the East–West Highway between Phobjikha (Pele La Pass) and Trongsa.", "फोबजिखा (पेले ला) और ट्रोंगसा के बीच पूर्व-पश्चिम राजमार्ग पर सीधे स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Pele La Mountain Pass (Northern Gateway)", "पेले ला दर्रा (उत्तरी द्वार)"),
                LocalizedText("Trongsa Dzong Fortress (25 km)", "ट्रोंगसा जोंग (25 किमी)"),
                LocalizedText("Phobjikha Glacial Valley (35 km)", "फोबजिखा घाटी (35 किमी)")
            ),
            latitude = 27.2833,
            longitude = 90.4500,
            rating = 4.8,
            wikiTitle = "Jigme_Singye_Wangchuck_National_Park",
            commonsQuery = "Jigme Singye Wangchuck National Park Bhutan Black Mountains"
        ),
        TouristPlace(
            id = "bt_mebar_tsho",
            country = Country.BHUTAN,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Mebar Tsho (Burning Lake Gorge)", "मेबार त्शो (प्रज्वलित सरोवर व जलप्रपात)"),
            region = LocalizedText("Tang Valley, Bumthang", "तांग घाटी, बुमथांग"),
            tagline = LocalizedText(
                "Emerald river gorge, foaming cascades & sacred pilgrimage pool draped in prayer flags",
                "प्रार्थना ध्वजों से सजी पन्ना-हरी नदी घाटी, बहते झरने और पावन मेबार त्शो कुंड"
            ),
            overview = LocalizedText(
                "Carved deeply into granite boulders along the roaring Tang Chhu River in central Bumthang, Mebar Tsho—literally 'The Burning Lake'—is not a lake at all, but an awe-inspiring deep emerald river gorge fed by churning white waterfalls and clear mountain rapids.\n\n" +
                    "Vibrant canopies of five-color prayer flags crisscross above the canyon, while hundreds of miniature clay stupas (tsatsas) rest delicately along mossy rock crevices beside tiny flickering butter lamps.\n\n" +
                    "Standing quietly above the swirling jade waters while pine wind and rushing cascades fill the gorge makes Mebar Tsho one of Bhutan's most deeply atmospheric natural sanctuaries.",
                "मध्य बुमथांग में वेगवती तांग छू नदी द्वारा ग्रेनाइट चट्टानों को काटकर बनाया गया 'मेबार त्शो' (प्रज्वलित झील) वास्तव में उफनते झरनों और निर्मल पर्वतीय धाराओं से भरा एक अद्भुत पन्ना-हरा नदी कुंड है।\n\n" +
                    "गहरी घाटी के ऊपर लहराते सैकड़ों रंगीन प्रार्थना ध्वज और काई जमी चट्टानों पर रखे छोटे मिट्टी के स्तूप (त्सात्सा) व मक्खन के दीपक इस स्थान को अत्यंत दिव्य बना देते हैं।\n\n" +
                    "चीड़ की हवा और झरने की कल-कल ध्वनि के बीच यहाँ अद्भुत आध्यात्मिक एकाग्रता महसूस होती है।"
            ),
            historyAndOrigin = LocalizedText(
                "Mebar Tsho is revered across Bhutan for a famous 15th-century miracle performed by Terton Pema Lingpa. Guided by a vision of Guru Padmasambhava's hidden spiritual treasures (terma), Pema Lingpa dived into the deep swirling pool holding a lit butter lamp—declaring that if he were a true treasure-revealer, the flame would not extinguish. Moments later, he emerged carrying a sacred chest and statue with his butter lamp still burning brightly.",
                "15वीं सदी में महान भूटानी संत पेमा लिंगपा ने गुरु पद्मसंभव द्वारा छिपाए गए पावन ग्रंथों (तेरमा) की खोज हेतु जलता हुआ मक्खन का दीपक हाथ में लेकर इस गहरे कुंड में छलांग लगाई थी। मान्यता है कि वे पावन निधि के साथ बाहर आए और उनका दीपक तब भी जल रहा था—इसी चमत्कार से इसका नाम 'मेबार त्शो' (जलती हुई झील) पड़ा।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Mebar Tsho is treated with profound spiritual reverence as both a natural wonder and a sacred site—swimming is strictly prohibited. On auspicious lunar days, Bhutanese families gently float small clay butter lamps across the emerald current while offering prayers for peace.",
                "आज मेबार त्शो को प्राकृतिक सौंदर्य के साथ अत्यंत पावन तीर्थ के रूप में पूजा जाता है—यहाँ तैरना वर्जित है। शुभ दिनों पर भूटानी परिवार पन्ना-हरे जल में छोटे मक्खन के दीपक प्रवाहित कर सुख-शांति की प्रार्थना करते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Walk slowly down the short pine-shaded stone path from the roadside parking to the wooden bridge overlooking the turquoise cascade.\n• Pause in quiet reflection and observe the countless hand-molded clay tsatsas nestled inside the riverside rocks.\n• Stay strictly behind safety railings—the smooth river-polished rocks above the deep gorge are slippery.\n• Combine easily with Ogyen Choling Heritage Museum further up picturesque Tang Valley.",
                "• सड़क से चीड़ की छायादार पगडंडी उतरकर लकड़ी के पुल से नीले-हरे जलप्रपात और कुंड का दर्शन करें।\n• चट्टानों की दरारों में श्रद्धालुओं द्वारा रखे गए पारंपरिक मिट्टी के स्तूपों (त्सात्सा) को सम्मानपूर्वक देखें।\n• चिकनी चट्टानों के कारण सुरक्षा रेलिंग के भीतर ही रहें।\n• आगे तांग घाटी में स्थित ऐतिहासिक ओग्येन चोलिंग संग्रहालय की सैर भी साथ जोड़ें।"
            ),
            bestTimeToVisit = LocalizedText("March to May & September to November", "मार्च से मई और सितंबर से नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Bumthang.", "हसीमारा और फुएंत्शोलिंग सीमा से बुमथांग पहुँचें।"),
                flight = LocalizedText("Bathpalathang Airport in Jakar (BUT) is just 12 km west (~25 min drive).", "जाकर स्थित बाथपालाथांग हवाई अड्डा (BUT) मात्र 12 किमी (25 मिनट) दूर है।"),
                bus = LocalizedText("Short 20-minute scenic drive east of Jakar town toward Tang Valley.", "जाकर शहर से तांग घाटी मार्ग पर मात्र 20 मिनट की ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Jakar Dzong & Bumthang Shrines (12 km)", "जाकर जोंग व बुमथांग मठ (12 किमी)"),
                LocalizedText("Ogyen Choling Heritage Manor (18 km)", "ओग्येन चोलिंग विरासत संग्रहालय (18 किमी)"),
                LocalizedText("Kunzangdra Cliff Monastery (24 km)", "कुंजांगद्रा पर्वत मठ (24 किमी)")
            ),
            latitude = 27.5297,
            longitude = 90.8228,
            rating = 4.8,
            wikiTitle = "Mebar_Tsho",
            commonsQuery = "Mebar Tsho Burning Lake Bumthang Bhutan"
        ),
        TouristPlace(
            id = "bt_lamperi_botanical",
            country = Country.BHUTAN,
            category = PlaceCategory.WATERFALLS,
            name = LocalizedText("Lamperi Botanical Park & Forest Cascades", "लम्पेरी बॉटैनिकल पार्क एवं वन जलप्रपात"),
            region = LocalizedText("Below Dochula Pass, Bhutan", "दोचुला दर्रे के नीचे, भूटान"),
            tagline = LocalizedText(
                "Emerald alpine lake, mossy forest streams & 46 blooming Himalayan rhododendron species",
                "पन्ना-हरी झील, कल-कल बहते वन झरनों और 46 प्रजातियों के बुरांस फूलों का स्वर्ग"
            ),
            overview = LocalizedText(
                "Tucked gracefully into a misty 120-square-kilometer forest basin just below Dochula Pass, Royal Botanical Park Lamperi is Bhutan's first botanical park and an enchanting sanctuary of cascading mountain streams, mossy oak and hemlock groves, and the mirror-like Baritsho alpine lake.\n\n" +
                    "Home to all 46 of Bhutan's native rhododendron species—29 growing naturally wild along its waterfalls and boardwalk trails—the park erupts every April and May in dazzling clouds of crimson, magnolia-white, blush pink, and golden blossoms.\n\n" +
                    "Crisp wooden footbridges arc over clear tumbling forest brooks while over 200 Himalayan bird species and colorful butterflies bring every trail to life.",
                "दोचुला दर्रे के ठीक नीचे 120 वर्ग किमी के धुंध भरे वन क्षेत्र में फैला रॉयल बॉटैनिकल पार्क लम्पेरी भूटान का प्रथम वनस्पति उद्यान है, जो कल-कल बहते पहाड़ी झरनों, काई से ढके ओक वनों और शांत 'बारित्शो' झील का अद्भुत संगम है।\n\n" +
                    "यहाँ भूटान में पाई जाने वाली सभी 46 प्रजातियों के बुरांस (रोडोडेंड्रोन) वृक्ष संरक्षित हैं, जो अप्रैल और मई में लाल, गुलाबी, सफेद और सुनहरे फूलों से पूरे जंगल को रंगीन बना देते हैं।\n\n" +
                    "स्वच्छ पहाड़ी झरनों के ऊपर बने लकड़ी के पुल और 200 से अधिक हिमालयी पक्षी प्रजातियाँ हर पगडंडी को जीवंत कर देती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Inaugurated in June 2008 to commemorate the Centenary of Bhutan's Wangchuck Monarchy and the Coronation of His Majesty the Fifth Dragon King, the park forms a critical biological corridor connecting Jigme Dorji National Park in the north with Jigme Singye Wangchuck National Park in the south.",
                "भूटान की राजशाही के शताब्दी समारोह और पंचम नरेश के राज्याभिषेक के उपलक्ष्य में जून 2008 में उद्घाटित यह उद्यान उत्तरी जिग्मे दोर्जी और दक्षिणी जिग्मे सिंग्ये राष्ट्रीय उद्यानों को जोड़ने वाला अत्यंत महत्वपूर्ण जैविक गलियारा है।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, Lamperi hosts the joyful annual Rhododendron Festival each April, welcoming families and nature photographers for guided forest walks, local organic picnics by the waterfall pond, traditional masked dances, and conservation showcases.",
                "आज लम्पेरी में प्रतिवर्ष अप्रैल में भव्य 'रोडोडेंड्रोन फेस्टिवल' आयोजित होता है, जहाँ प्रकृति प्रेमी और परिवार वन-भ्रमण, लोकनृत्य और झील किनारे शांति का आनंद लेते हैं।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Follow the serene lakeside loop and timber footbridges past gentle forest cascades and ancient moss-draped oaks.\n• Visit in April–May for peak rhododendron and magnolia blooms, or October–November for golden autumn reflections in Baritsho Lake.\n• Keep an eye out for vibrant Himalayan monals, sunbirds, and rare butterflies along the quiet stream trails.\n• Stop here effortlessly as a refreshing nature walk while driving between Dochula Pass and Punakha.",
                "• झील के चारों ओर बने शांत वन मार्ग और लकड़ी के पुलों से बहते झरनों और प्राचीन वृक्षों की सुंदरता निहारें।\n• बुरांस के पूर्ण खिलने हेतु अप्रैल-मई तथा सुनहरी पतझड़ झील प्रतिबिंब हेतु अक्टूबर-नवंबर सर्वोत्तम हैं।\n• शांत जलधाराओं के किनारे रंगीन हिमालयी पक्षियों और तितलियों के लिए दूरबीन रखें।\n• दोचुला दर्रे से पुनाखा जाते समय यहाँ विश्राम और प्रकृति सैर अवश्य करें।"
            ),
            bestTimeToVisit = LocalizedText("April to May (Rhododendron Blooms) & Oct–Nov", "अप्रैल से मई (बुरांस उत्सव) और अक्टूबर-नवंबर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Thimphu.", "हसीमारा व फुएंत्शोलिंग सीमा से थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 82 km west (~2 hrs 15 min drive).", "पारो हवाई अड्डा (PBH) 82 किमी दूर है।"),
                bus = LocalizedText("Located right along the Thimphu–Punakha highway just 8 km (15 min) downhill from Dochula Pass.", "थिम्पू-पुनाखा राजमार्ग पर दोचुला दर्रे से मात्र 8 किमी (15 मिनट) नीचे स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Dochula Pass 108 Chortens (8 km)", "दोचुला दर्रा 108 स्तूप (8 किमी)"),
                LocalizedText("Chimi Lhakhang Fertility Temple (28 km)", "चिमी लखांग मंदिर (28 किमी)"),
                LocalizedText("Punakha Dzong (38 km)", "पुनाखा जोंग (38 किमी)")
            ),
            latitude = 27.5142,
            longitude = 89.7689,
            rating = 4.7,
            wikiTitle = "Royal_Botanical_Park,_Lamperi",
            commonsQuery = "Royal Botanical Park Lamperi Bhutan rhododendron lake"
        ),
        TouristPlace(
            id = "bt_national_museum",
            country = Country.BHUTAN,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("National Museum of Bhutan (Ta Dzong)", "भूटान राष्ट्रीय संग्रहालय (ता जोंग)"),
            region = LocalizedText("Paro, Bhutan", "पारो, भूटान"),
            tagline = LocalizedText(
                "17th-century conch-shaped hilltop watchtower preserving 1,500 years of Bhutanese art",
                "17वीं सदी के शंखाकार प्रहरी दुर्ग में सजी 1,500 वर्षों की भूटानी कला और संस्कृति"
            ),
            overview = LocalizedText(
                "Rising like a grand circular stone shell high above Rinpung Dzong overlooking sweeping Paro Valley, Ta Dzong—home of the National Museum of Bhutan—is a marvel both inside and out. Built with thick fortress walls designed in the auspicious shape of a conch shell, it houses more than 3,000 priceless treasures tracing 1,500 years of Himalayan artistry.\n\n" +
                    "Its curated galleries display luminous silk-embroidered thangkas, fierce wooden Tshechu festival dance masks, ancient bronze deities, traditional weapons, royal textiles, natural history dioramas, and Bhutan's famous inventive postage stamps.\n\n" +
                    "Stepping out onto the hilltop terrace reveals one of Paro's finest panoramic views across terraced paddy fields and surrounding snow-dusted peaks.",
                "रिनपुंग जोंग के ठीक ऊपर पहाड़ी पर शंख के आकार में निर्मित ऐतिहासिक 'ता जोंग' में स्थित भूटान राष्ट्रीय संग्रहालय बाहर और भीतर दोनों से अद्भुत है। इसकी मजबूत गोलाकार दीवारों के भीतर 1,500 वर्षों की भूटानी कला की 3,000 से अधिक अनमोल कृतियाँ सुरक्षित हैं।\n\n" +
                    "यहाँ की दीर्घाओं में रेशमी थंगका चित्रकला, पारंपरिक त्शेचु नृत्य मुखौटे, प्राचीन कांस्य प्रतिमाएँ, पारंपरिक शस्त्रागार, शाही वस्त्र और भूटान के विश्व प्रसिद्ध अनूठे डाक टिकट प्रदर्शित हैं।\n\n" +
                    "संग्रहालय प्रांगण से पूरी पारो घाटी और हरे धान खेतों का मनमोहक दृश्य दिखाई देता है।"
            ),
            historyAndOrigin = LocalizedText(
                "Constructed in 1649 by Paro's first governor Tenzin Drukdra as an elevated circular watchtower ('Ta Dzong') protecting Rinpung Dzong below from northern approaches, the landmark stood guard for over three centuries. In 1968, the Third Dragon King Jigme Dorji Wangchuck lovingly converted the historic watchtower into Bhutan's first National Museum.",
                "1649 में पारो के प्रथम राज्यपाल तेनजिंग द्रुकद्रा द्वारा नीचे स्थित रिनपुंग जोंग की रक्षा हेतु गोलाकार प्रहरी दुर्ग ('ता जोंग') के रूप में इसे बनवाया गया। 1968 में तृतीय नरेश जिग्मे दोर्जी वांगचुक ने इसे भूटान के प्रथम राष्ट्रीय संग्रहालय में परिवर्तित किया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, following meticulous restoration of the original Ta Dzong alongside its modern gallery wing, the museum offers every visitor the ideal cultural introduction to Bhutan's Vajrayana symbolism, ecological stewardship, and living craft traditions.",
                "आज पारंपरिक ता जोंग और आधुनिक प्रदर्शनी दीर्घा के साथ यह संग्रहालय प्रत्येक यात्री को भूटान के बौद्ध प्रतीकवाद, पर्यावरण संस्कृति और हस्तशिल्प विरासत का सर्वोत्तम परिचय देता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Explore the mesmerizing Mask Gallery explaining every deity and animal character seen in Bhutan's Tshechu festivals.\n• Do not miss the Stamp Gallery showcasing Bhutan's legendary 3D, silk, and vinyl-record postage stamps.\n• Enjoy sweeping views of Paro Valley, Paro Airport runway, and Rinpung Dzong right from the grassy outer terrace.\n• Walk down the pleasant pine-shaded footpath directly to Rinpung Dzong below.",
                "• त्शेचु उत्सव के प्रत्येक पात्र और देवता को समझाने वाली शानदार मुखौटा दीर्घा (मास्क गैलरी) अवश्य देखें।\n• भूटान के अनोखे 3D और रेशमी डाक टिकटों का संग्रह देखना न भूलें।\n• बाहरी प्रांगण से पारो घाटी और नीचे स्थित रिनपुंग जोंग का विहंगम दृश्य निहारें।\n• चीड़ की छायादार पगडंडी से पैदल नीचे रिनपुंग जोंग तक उतरें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round (Best Mar–May & Sep–Nov)", "वर्ष भर (मार्च-मई और सितंबर-नवंबर सर्वोत्तम)"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Paro.", "हसीमारा और फुएंत्शोलिंग सीमा से पारो पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is just 7 km away (~15 min drive).", "पारो हवाई अड्डा (PBH) मात्र 7 किमी (15 मिनट) दूर है।"),
                bus = LocalizedText("A quick 10-minute uphill drive or 20-minute scenic walk above Paro town center.", "पारो शहर से मात्र 10 मिनट की पहाड़ी ड्राइव पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Rinpung Dzong Paro (600 m walk)", "रिनपुंग जोंग पारो (600 मीटर)"),
                LocalizedText("Paro Craft Market (2 km)", "पारो हस्तशिल्प बाजार (2 किमी)"),
                LocalizedText("Kyichu Lhakhang Temple (6 km)", "क्युचु लखांग मंदिर (6 किमी)")
            ),
            latitude = 27.4288,
            longitude = 89.4252,
            rating = 4.8,
            wikiTitle = "National_Museum_of_Bhutan",
            commonsQuery = "National Museum of Bhutan Ta Dzong Paro"
        ),
        TouristPlace(
            id = "bt_folk_heritage_museum",
            country = Country.BHUTAN,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("Folk Heritage Museum (Phelchey Toenkhyim)", "लोक विरासत संग्रहालय, थिम्पू"),
            region = LocalizedText("Kawajangsa, Thimphu", "कावाजंगसा, थिम्पू"),
            tagline = LocalizedText(
                "Authentic 19th-century rammed-earth Bhutanese farmhouse bringing rural heritage to life",
                "19वीं सदी की पारंपरिक मिट्टी-काष्ठ हवेली में जीवंत भूटानी ग्रामीण जीवन की झलक"
            ),
            overview = LocalizedText(
                "Set inside a genuine three-story 19th-century rammed-earth and timber farmhouse surrounded by organic paddy terraces, millet plots, and water-powered grain mills in northern Thimphu, the Folk Heritage Museum offers an intimate step inside traditional Bhutanese family life.\n\n" +
                    "Climbing creaking notched wooden ladders across its levels, visitors discover how rural families lived harmoniously with mountain seasons—ground-floor cattle shelters, middle-floor grain stores and cozy hearth kitchens, and an atmospheric top-floor family altar room.\n\n" +
                    "Traditional cooking utensils, wooden butter churners, weaving looms, and stone hot-bath tubs preserve skills passed lovingly down through generations.",
                "उत्तरी थिम्पू में जैविक धान की क्यारियों और जलचालित चक्की के बीच 19वीं सदी के असली तीन-मंजिला मिट्टी और लकड़ी के मकान में स्थित लोक विरासत संग्रहालय पारंपरिक भूटानी पारिवारिक जीवन की सजीव झलक प्रस्तुत करता है।\n\n" +
                    "लकड़ी की पारंपरिक सीढ़ियाँ चढ़ते हुए यात्री देखते हैं कि भूटानी परिवार पहाड़ी मौसम के साथ कैसे सामंजस्य रखते थे—निचले तल पर पशुशाला, मध्य तल पर अनाज भंडार व पारंपरिक रसोई तथा शीर्ष तल पर शांत पारिवारिक पूजा कक्ष।\n\n" +
                    "लकड़ी की मथनी, पारंपरिक बर्तन, करघे और हॉट-स्टोन बाथ टब सदियों की ग्रामीण कला को जीवित रखते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Initiated under the visionary patronage of Her Majesty Queen Mother Ashi Dorji Wangmo Wangchuck and inaugurated in July 2001, this 150-year-old heritage manor was rescued and preserved in its exact original state so younger generations and international visitors could experience authentic pre-modern Bhutanese rural architecture.",
                "राजमाता आशी दोर्जी वांगमो वांगचुक के संरक्षण में इस 150 वर्ष पुराने पारंपरिक भवन को मूल स्वरूप में सहेजकर जुलाई 2001 में लोक विरासत संग्रहालय के रूप में स्थापित किया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, the museum's tranquil orchard courtyard also hosts seasonal demonstrations of traditional butter-tea churning, oil pressing, and archery, along with an acclaimed heritage restaurant serving authentic Bhutanese red rice, ema datshi (chili cheese), and buckwheat noodles crafted from heirloom recipes.",
                "आज इस संग्रहालय के शांत उद्यान में पारंपरिक मक्खन-चाय निर्माण व ग्रामीण कलाओं का सजीव प्रदर्शन होता है, और इसके पारंपरिक भोजनालय में लाल चावल व एमा दात्शी जैसे प्रामाणिक भूटानी व्यंजनों का स्वाद मिलता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Climb all three original floors carefully to inspect the traditional kitchen hearth, woven bamboo grain baskets, and peaceful top-floor shrine.\n• Stroll the surrounding outdoor heritage garden showcasing water mills, paddy fields, and an authentic wooden hot-stone bathhouse.\n• Savor an authentic set Bhutanese lunch at the serene Folk Heritage Restaurant overlooking the orchard.\n• Combine easily on foot with the National Institute for Zorig Chusum (School of 13 Traditional Arts) right nearby.",
                "• पारंपरिक रसोई, बांस के अनाज पात्र और ऊपरी पूजा कक्ष देखने हेतु तीनों मंजिलों का भ्रमण करें।\n• बाहरी उद्यान में पारंपरिक पनचक्की, धान क्यारियाँ और हॉट-स्टोन बाथहाउस देखें।\n• संग्रहालय के शांत पारंपरिक भोजनालय में लाल चावल और एमा दात्शी का प्रामाणिक स्वाद लें।\n• पास ही स्थित 'ज़ोरिग चुसुम' (13 पारंपरिक कलाओं का संस्थान) भी पैदल घूमकर देखें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round", "वर्ष भर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Thimphu.", "हसीमारा और फुएंत्शोलिंग सीमा से थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 52 km away (~1 hr drive).", "पारो हवाई अड्डा (PBH) 52 किमी (1 घंटे) दूर है।"),
                bus = LocalizedText("Located in Kawajangsa just 1.5 km north of Thimphu Clock Tower—a 5-minute taxi ride.", "थिम्पू क्लॉक टावर से मात्र 1.5 किमी उत्तर में कावाजंगसा में स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Zorig Chusum School of 13 Arts (300 m)", "ज़ोरिग चुसुम 13 पारंपरिक कला संस्थान (300 मीटर)"),
                LocalizedText("National Library of Bhutan (400 m)", "भूटान राष्ट्रीय पुस्तकालय (400 मीटर)"),
                LocalizedText("Tashichho Dzong (2 km)", "ताशिछो जोंग (2 किमी)")
            ),
            latitude = 27.4828,
            longitude = 89.6331,
            rating = 4.7,
            wikiTitle = "Folk_Heritage_Museum",
            commonsQuery = "Folk Heritage Museum Thimphu Bhutan farmhouse"
        ),
        TouristPlace(
            id = "bt_royal_textile_academy",
            country = Country.BHUTAN,
            category = PlaceCategory.MUSEUMS,
            name = LocalizedText("Royal Textile Academy of Bhutan", "रॉयल टेक्सटाइल अकादमी, थिम्पू"),
            region = LocalizedText("Chubachu, Thimphu", "चुबाचु, थिम्पू"),
            tagline = LocalizedText(
                "World-class museum celebrating Bhutan's living handwoven silk, brocade & royal crowns",
                "भूटान की जीवंत रेशम बुनाई, पारंपरिक वस्त्र कला और शाही मुकुटों का विश्व-स्तरीय संग्रहालय"
            ),
            overview = LocalizedText(
                "Housed inside a striking contemporary building blending soaring Bhutanese timber rooflines with sleek glass galleries in central Thimphu, the Royal Textile Academy and Bhutan Textile Museum celebrate one of the Himalayas' most exquisite living art forms: handloom weaving.\n\n" +
                    "Its museum-grade galleries display breathtaking royal ceremonial ghos and kiras woven over years in intricate supplementary-weft silk patterns (kushuthara), alongside the iconic Raven Crowns of Bhutan's kings and queens.\n\n" +
                    "Outside the exhibition halls, visitors can watch master weavers seated at backstrap looms creating vibrant geometric masterpieces using natural plant dyes.",
                "थिम्पू के मध्य पारंपरिक भूटानी काष्ठ छत और आधुनिक कांच स्थापत्य के सुंदर समन्वय में निर्मित रॉयल टेक्सटाइल अकादमी हिमालय की सबसे उत्कृष्ट जीवंत कला—हथकरघा बुनाई—को समर्पित विश्व-स्तरीय संग्रहालय है।\n\n" +
                    "इसकी भव्य दीर्घाओं में वर्षों के परिश्रम से बुने गए शाही रेशमी घो और किरा परिधान (कुशुथारा), तथा भूटान के राजाओं व रानियों के ऐतिहासिक राजमुकुट (रेवेन क्राउन) प्रदर्शित हैं।\n\n" +
                    "दीर्घाओं के बाहर यात्री पारंपरिक करघों पर प्राकृतिक वनस्पति रंगों से सुंदर ज्यामितीय वस्त्र बुनती कुशल कारीगरों को सजीव देख सकते हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Founded in 2005 as a non-profit cultural institution under the Royal Patronage of Her Majesty Queen Mother Sangay Choden Wangchuck, the Academy opened its landmark museum and weaving conservatory in 2013 to safeguard centuries-old regional weaving techniques from Lhuentse, Trashigang, and Bumthang.",
                "राजमाता सांगे चोदेन वांगचुक के संरक्षण में 2005 में स्थापित इस संस्थान ने 2013 में अपने भव्य संग्रहालय और बुनाई प्रशिक्षण केंद्र का शुभारंभ किया, ताकि लुएंत्से, त्राशीगांग और बुमथांग की प्राचीन बुनाई कलाओं को जीवित रखा जा सके।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, the Royal Textile Academy stands as Bhutan's premier design and conservation landmark—training young weavers, archiving heirloom royal textiles, and helping travelers appreciate why a single handwoven Bhutanese kushuthara dress is treasured as family wealth passed across generations.",
                "आज यह संस्थान भूटान का प्रमुख कला एवं संरक्षण केंद्र है जो युवा बुनकरों को प्रशिक्षित करता है और यात्रियों को भूटानी वस्त्र कला के गहरे सांस्कृतिक महत्व से परिचित कराता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit the Royal Collection gallery on the upper floor to see the authentic coronation garments and Raven Crowns of Bhutan's kings.\n• Watch the short introductory film explaining natural vegetable dyeing with lac, indigo, turmeric, and walnut husks.\n• Observe live weaving demonstrations in the adjacent Academy workshop and learn how regional patterns differ across Bhutan.\n• Browse the curated museum shop supporting women weavers directly across rural eastern Bhutan.",
                "• ऊपरी मंजिल की शाही संग्रह दीर्घा में भूटानी राजाओं के राज्याभिषेक वस्त्र और प्रसिद्ध रेवेन क्राउन अवश्य देखें।\n• लाख, नील, हल्दी और अखरोट से प्राकृतिक रंग बनाने की विधि दिखाने वाली लघु फिल्म देखें।\n• साथ स्थित कार्यशाला में सजीव हथकरघा बुनाई का अवलोकन करें।\n• ग्रामीण महिला बुनकरों को सीधे सहयोग देने वाले संग्रहालय शॉप में प्रामाणिक हस्तशिल्प देखें।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round", "वर्ष भर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Thimphu.", "हसीमारा और फुएंत्शोलिंग सीमा से थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 51 km west (~1 hr drive).", "पारो हवाई अड्डा (PBH) 51 किमी (1 घंटे) दूर है।"),
                bus = LocalizedText("Centrally located on Norzin Lam in Thimphu—a 10-minute walk from Clock Tower Square.", "थिम्पू के मुख्य नोर्ज़िन लाम मार्ग पर क्लॉक टावर से मात्र 10 मिनट की पैदल दूरी पर स्थित है।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Centenary Farmers' Market (800 m)", "शताब्दी किसान बाजार (800 मीटर)"),
                LocalizedText("Folk Heritage Museum (1.2 km)", "लोक विरासत संग्रहालय (1.2 किमी)"),
                LocalizedText("Tashichho Dzong (2.5 km)", "ताशिछो जोंग (2.5 किमी)")
            ),
            latitude = 27.4769,
            longitude = 89.6358,
            rating = 4.8,
            wikiTitle = "Royal_Textile_Academy_of_Bhutan",
            commonsQuery = "Royal Textile Academy Thimphu Bhutan museum"
        ),
        TouristPlace(
            id = "bt_memorial_chorten",
            country = Country.BHUTAN,
            category = PlaceCategory.RELIGIOUS_PLACES,
            name = LocalizedText("National Memorial Chorten", "राष्ट्रीय स्मारक चोर्टेन"),
            region = LocalizedText("Thimphu, Bhutan", "थिम्पू, भूटान"),
            tagline = LocalizedText(
                "Beloved whitewashed Tibetan-style stupa—the daily spiritual gathering heart of Thimphu",
                "थिम्पू का आध्यात्मिक हृदय—जहाँ श्रद्धालु प्रतिदिन विश्व शांति हेतु परिक्रमा करते हैं"
            ),
            overview = LocalizedText(
                "Standing gracefully in the leafy heart of downtown Thimphu, the National Memorial Chorten is the city's most recognizable religious landmark and the warmest window into everyday Bhutanese devotion. Crowned by gleaming golden spires, bells, and intricate mandala finials, this luminous whitewashed stupa rises serenely above manicured gardens and crimson-roofed prayer-wheel pavilions.\n\n" +
                    "From sunrise until twilight, elderly Bhutanese dressed in traditional ghos and kiras gather here to circumambulate clockwise, counting prayer beads, turning colossal painted prayer wheels, and chatting kindly with neighbors between mantras.\n\n" +
                    "Inside its three story sanctuaries, richly painted mandalas and serene statues invite quiet contemplation for world peace.",
                "थिम्पू शहर के हरे-भरे केंद्र में सुशोभित राष्ट्रीय स्मारक चोर्टेन राजधानी का सबसे प्रमुख धार्मिक स्थल और दैनिक भूटानी भक्ति का जीवंत दर्पण है। स्वर्ण शिखरों और सुंदर घंटियों से अलंकृत यह श्वेत स्तूप शांत उद्यानों और विशाल प्रार्थना चक्र मंडपों के बीच खड़ा है।\n\n" +
                    "सूर्योदय से सूर्यास्त तक पारंपरिक घो और किरा परिधानों में सजे श्रद्धालु यहाँ माला जपते हुए और विशाल चित्रित प्रार्थना चक्र घुमाते हुए स्तूप की दक्षिणावर्त परिक्रमा करते हैं।\n\n" +
                    "इसके तीन-मंजिला भीतरी कक्षों में भव्य मंडल चित्र और शांत प्रतिमाएँ विश्व शांति का संदेश देती हैं।"
            ),
            historyAndOrigin = LocalizedText(
                "Conceived by Bhutan's visionary Third Dragon King, Jigme Dorji Wangchuck, as a monument to global peace and prosperity, the chorten was completed in 1974 by his mother, Royal Grandmother Ashi Phuntsho Choden, in loving memory of the beloved monarch following his passing in 1972.",
                "भूटान के तृतीय नरेश जिग्मे दोर्जी वांगचुक द्वारा विश्व शांति और समृद्धि के स्मारक के रूप में परिकल्पित इस चोर्टेन को उनके निधन के पश्चात 1974 में राजमाता आशी फुन्त्शो चोदेन द्वारा उनकी पावन स्मृति में पूर्ण कराया गया।"
            ),
            currentScenarioAndCulture = LocalizedText(
                "Today, the Memorial Chorten is far more than a monument—it is Thimphu's spiritual living room. Travelers find extraordinary warmth watching elders spin giant prayer wheels alongside young schoolchildren, offering a genuine glimpse of Bhutan's Gross National Happiness ethos in daily action.",
                "आज यह स्मारक थिम्पू का आध्यात्मिक मिलन केंद्र है, जहाँ बुजुर्गों और बच्चों को एक साथ शांतिपूर्वक परिक्रमा करते देखना भूटान के 'सकल राष्ट्रीय सुख' दर्शन का जीवंत अनुभव कराता है।"
            ),
            travelTipsAndHighlights = LocalizedText(
                "• Visit in the early morning or late afternoon (4–6 PM) when the courtyard is most vibrant with local pilgrims circumambulating together.\n• Walk clockwise around the chorten and gently turn the rows of massive ornate prayer wheels lining the garden pavilion.\n• Step inside the ground-floor and upper shrines to admire vivid Buddhist artwork and delicate wooden carvings.\n• Walk easily from here to Thimphu's craft street and Clock Tower Square just minutes away.",
                "• प्रातःकाल या संध्या (4 से 6 बजे) के समय आएँ जब बड़ी संख्या में स्थानीय श्रद्धालु परिक्रमा करते दिखाई देते हैं।\n• सदैव दक्षिणावर्त परिक्रमा करें और मंडप में लगे विशाल प्रार्थना चक्रों को धीरे से घुमाएँ।\n• भीतर के पावन कक्षों में सुंदर बौद्ध कलाकृतियों और काष्ठ नक्काशी का अवलोकन करें।\n• यहाँ से पैदल ही थिम्पू का शिल्प बाजार और क्लॉक टावर स्क्वायर घूमा जा सकता है।"
            ),
            bestTimeToVisit = LocalizedText("All Year Round", "वर्ष भर"),
            howToReach = HowToReach(
                train = LocalizedText("Via Hasimara / Phuentsholing border onward to Thimphu.", "हसीमारा और फुएंत्शोलिंग सीमा से थिम्पू पहुँचें।"),
                flight = LocalizedText("Paro International Airport (PBH) is 50 km west (~1 hr scenic drive).", "पारो हवाई अड्डा (PBH) 50 किमी (1 घंटे) दूर है।"),
                bus = LocalizedText("Right in central Thimphu on Doeboom Lam—walkable from almost all central hotels.", "थिम्पू के केंद्र में स्थित—अधिकांश प्रमुख होटलों से पैदल दूरी पर।")
            ),
            nearbyAttractions = listOf(
                LocalizedText("Buddha Dordenma Statue (5 km)", "बुद्ध दोर्देनमा प्रतिमा (5 किमी)"),
                LocalizedText("Authentic Bhutanese Crafts Bazaar (1 km)", "भूटानी हस्तशिल्प बाजार (1 किमी)"),
                LocalizedText("Changlimithang Archery Ground (1.2 km)", "चांगलिमिथांग तीरंदाजी मैदान (1.2 किमी)")
            ),
            latitude = 27.4666,
            longitude = 89.6378,
            rating = 4.9,
            wikiTitle = "Memorial_Chorten,_Thimphu",
            commonsQuery = "National Memorial Chorten Thimphu Bhutan stupa"
        )
    )
}
