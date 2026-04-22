package com.example.zedquest.repository

import com.example.zedquest.models.Category
import com.example.zedquest.models.Difficulty
import com.example.zedquest.models.Question

object QuestionRepository {
    private val questions = mutableListOf<Question>()

    init {
        loadGeographyQuestions()
        loadHistoryQuestions()
        loadCultureQuestions()
        loadPoliticsQuestions()
        loadEconomyQuestions()
        loadWildlifeQuestions()
        loadSportsQuestions()
        loadAgricultureQuestions()
        loadFoodQuestions()
        loadEducationQuestions()
    }

    fun getQuestions(category: Category, difficulty: Difficulty): List<Question> {
        return questions.filter { it.category == category && it.difficulty == difficulty }.shuffled()
    }

    private fun loadGeographyQuestions() {
        val cat = Category.GEOGRAPHY
        val geographyQuestions = listOf(
            // Easy (17)
            Question(1, "Where is Zambia located?", listOf("West Africa", "North Africa", "Southern Africa", "East Africa"), 2, cat, Difficulty.EASY, "Zambia is a landlocked country in Southern Africa."),
            Question(2, "Which country borders Zambia to the south?", listOf("Tanzania", "Zimbabwe", "Angola", "DRC"), 1, cat, Difficulty.EASY, "Zimbabwe shares its northern border with Zambia at the Zambezi River."),
            Question(3, "What is the capital city of Zambia?", listOf("Ndola", "Kitwe", "Lusaka", "Livingstone"), 2, cat, Difficulty.EASY, "Lusaka is the capital and largest city of Zambia."),
            Question(4, "Which river forms Zambia’s southern boundary?", listOf("Congo River", "Nile River", "Zambezi River", "Kafue River"), 2, cat, Difficulty.EASY, "The Zambezi is the fourth-longest river in Africa and forms the southern border."),
            Question(5, "Zambia is classified as what type of country geographically?", listOf("Coastal", "Island", "Landlocked", "Peninsula"), 2, cat, Difficulty.EASY, "Zambia is surrounded by 8 other countries and has no direct access to the ocean."),
            Question(6, "Which lake is shared between Zambia and Tanzania?", listOf("Lake Kariba", "Lake Victoria", "Lake Tanganyika", "Lake Malawi"), 2, cat, Difficulty.EASY, "Lake Tanganyika is the world's longest freshwater lake."),
            Question(7, "What is the climate of Zambia mainly described as?", listOf("Desert", "Tropical", "Polar", "Mediterranean"), 1, cat, Difficulty.EASY, "Zambia has a tropical climate with three distinct seasons."),
            Question(8, "How many main seasons does Zambia have?", listOf("2", "3", "4", "5"), 1, cat, Difficulty.EASY, "The seasons are: cool-dry, hot-dry, and rainy."),
            Question(9, "Which season is characterized by heavy rainfall?", listOf("Cool dry", "Hot dry", "Rainy", "Winter"), 2, cat, Difficulty.EASY, "The rainy season typically runs from November to April."),
            Question(10, "Which province receives the highest rainfall?", listOf("Lusaka", "Southern", "Western", "Northern"), 3, cat, Difficulty.EASY, "The northern parts of Zambia generally receive more rainfall than the south."),
            Question(11, "What is Zambia’s largest waterfall?", listOf("Ngonye Falls", "Kalambo Falls", "Victoria Falls", "Kundalila Falls"), 2, cat, Difficulty.EASY, "Victoria Falls is one of the world's largest and most famous waterfalls."),
            Question(12, "Victoria Falls is also known as:", listOf("Smoke of thunder", "Great Falls", "River Edge", "Mighty Waters"), 0, cat, Difficulty.EASY, "The rising mist from the falls looks like smoke and sounds like thunder."),
            Question(13, "What is the local name for Victoria Falls?", listOf("Kariba", "Mosi-oa-Tunya", "Luangwa", "Bangweulu"), 1, cat, Difficulty.EASY, "Mosi-oa-Tunya translates to 'The Smoke That Thunders'."),
            Question(14, "Which national park is near Victoria Falls?", listOf("Kafue National Park", "South Luangwa", "Mosi-oa-Tunya National Park", "Lower Zambezi"), 2, cat, Difficulty.EASY, "Mosi-oa-Tunya National Park is a UNESCO World Heritage site."),
            Question(15, "What is the Kafue National Park known for?", listOf("Mining", "Wildlife", "Cities", "Farming"), 1, cat, Difficulty.EASY, "Kafue is the oldest and largest national park in Zambia."),
            Question(16, "What type of vegetation is common in Zambia?", listOf("Tundra", "Savannah", "Desert", "Rainforest"), 1, cat, Difficulty.EASY, "Zambia is mostly covered by Miombo woodland and Savannah."),
            Question(17, "What are dambos?", listOf("Mountains", "Wetlands", "Rivers", "Forests"), 1, cat, Difficulty.EASY, "Dambos are shallow, grass-covered wetlands found throughout the plateau."),

            // Medium (17)
            Question(18, "Which region is known for copper mining?", listOf("Western", "Copperbelt", "Southern", "Eastern"), 1, cat, Difficulty.MEDIUM, "The Copperbelt Province is the hub of Zambia's mining industry."),
            Question(19, "What is the Barotse Floodplain used for?", listOf("Mining", "Flood agriculture", "Industry", "Transport"), 1, cat, Difficulty.MEDIUM, "The Lozi people use the floodplain for farming and cattle grazing."),
            Question(20, "Which lake was created by a dam?", listOf("Tanganyika", "Bangweulu", "Kariba", "Mweru"), 2, cat, Difficulty.MEDIUM, "Lake Kariba is the world's largest man-made lake by volume."),
            Question(21, "What is the main use of rivers in Zambia?", listOf("Tourism only", "Transport and energy", "Decoration", "Borders only"), 1, cat, Difficulty.MEDIUM, "Rivers are vital for hydroelectric power and some navigation."),
            Question(22, "What causes droughts?", listOf("Excess rain", "Lack of rainfall", "Flooding", "Snow"), 1, cat, Difficulty.MEDIUM, "Droughts occur when there is significantly lower than average rainfall."),
            Question(23, "What is soil erosion?", listOf("Soil formation", "Soil movement", "Soil coloring", "Soil drying"), 1, cat, Difficulty.MEDIUM, "Erosion is the displacement of the upper layer of soil."),
            Question(24, "What is climate change?", listOf("Weather staying same", "Long-term weather change", "Daily weather", "Rainfall only"), 1, cat, Difficulty.MEDIUM, "It refers to significant changes in global temperatures and weather patterns."),
            Question(25, "Which area is prone to flooding?", listOf("Mountains", "Floodplains", "Deserts", "Cities"), 1, cat, Difficulty.MEDIUM, "Low-lying areas near rivers are most susceptible to seasonal floods."),
            Question(26, "What is the importance of wetlands?", listOf("Destroy crops", "Support biodiversity", "Reduce rainfall", "Increase heat"), 1, cat, Difficulty.MEDIUM, "Wetlands act as sponges and provide habitat for many species."),
            Question(27, "What is Zambia’s terrain mostly?", listOf("Flat plateau", "Mountains", "Desert", "Ice"), 0, cat, Difficulty.MEDIUM, "Zambia sits on a high plateau, averaging 1,200 meters above sea level."),
            Question(28, "What is the main tourist attraction in Zambia?", listOf("Mines", "Waterfalls", "Roads", "Factories"), 1, cat, Difficulty.MEDIUM, "The natural beauty, especially waterfalls and safari, draws many tourists."),
            Question(29, "What is desertification?", listOf("Increase in forests", "Land becoming desert-like", "More rainfall", "River formation"), 1, cat, Difficulty.MEDIUM, "It is the process by which fertile land becomes desert."),
            Question(30, "What influences settlement patterns?", listOf("Only politics", "Geography", "Music", "Weather only"), 1, cat, Difficulty.MEDIUM, "Water sources and fertile land are key geographical drivers of settlement."),
            Question(31, "Which province is driest?", listOf("Northern", "Southern", "Western", "Luapula"), 1, cat, Difficulty.MEDIUM, "Southern province typically receives the least amount of annual rainfall."),
            Question(32, "What is the Great North Road used for?", listOf("Farming", "Transport", "Fishing", "Mining"), 1, cat, Difficulty.MEDIUM, "It is a major route connecting Lusaka to the northern border and beyond."),
            Question(33, "What is the importance of Lake Kariba?", listOf("Fishing only", "Hydropower", "Tourism only", "Transport only"), 1, cat, Difficulty.MEDIUM, "Kariba Dam provides the majority of electricity for Zambia and Zimbabwe."),
            Question(34, "What is the Muchinga Escarpment?", listOf("River", "Plateau edge", "Lake", "Forest"), 1, cat, Difficulty.MEDIUM, "It forms the divide between the Zambezi and Congo drainage basins."),

            // Hard (16)
            Question(35, "What type of country is Zambia?", listOf("Coastal", "Landlocked", "Island", "Desert"), 1, cat, Difficulty.HARD, "A landlocked country is entirely surrounded by land."),
            Question(36, "What is a major river in Zambia?", listOf("Nile", "Congo", "Zambezi", "Amazon"), 2, cat, Difficulty.HARD, "The Zambezi is the longest east-flowing river in Africa."),
            Question(37, "What is the role of forests?", listOf("Destroy soil", "Protect environment", "Cause drought", "Increase heat"), 1, cat, Difficulty.HARD, "Forests prevent erosion and regulate the water cycle."),
            Question(38, "What causes flooding?", listOf("Lack of rain", "Excess rain", "Wind", "Cold"), 1, cat, Difficulty.HARD, "Extreme weather events lead to rapid rising of water levels."),
            Question(39, "What is a natural resource?", listOf("Man-made item", "Resource from nature", "Imported goods", "Factory products"), 1, cat, Difficulty.HARD, "Natural resources include minerals, water, and forests."),
            Question(40, "What is the importance of geography?", listOf("No importance", "Helps understand environment", "Only for maps", "Only for travel"), 1, cat, Difficulty.HARD, "It helps us understand the physical world and human impact."),
            Question(41, "What is rainfall measured in?", listOf("Degrees", "Millimeters", "Liters", "Tons"), 1, cat, Difficulty.HARD, "Rain gauges measure the depth of precipitation in mm."),
            Question(42, "What is Zambia’s vegetation mainly used for?", listOf("Decoration", "Farming and habitat", "Transport", "Industry"), 1, cat, Difficulty.HARD, "Vegetation supports local ecosystems and agriculture."),
            Question(43, "What is the main feature of Zambia’s land?", listOf("Mountains", "Plateau", "Desert", "Ice"), 1, cat, Difficulty.HARD, "The plateau covers most of the country's surface area."),
            Question(44, "What is a floodplain?", listOf("Dry land", "Area that floods", "Mountain", "Desert"), 1, cat, Difficulty.HARD, "Floodplains are areas of low-lying ground adjacent to a river."),
            Question(45, "What is the role of rivers in farming?", listOf("Destroy crops", "Provide water", "Increase heat", "Block roads"), 1, cat, Difficulty.HARD, "Rivers are essential for irrigation in Zambian agriculture."),
            Question(46, "What is environmental conservation?", listOf("Destroy nature", "Protect nature", "Ignore nature", "Build cities"), 1, cat, Difficulty.HARD, "It is the sustainable use and protection of natural resources."),
            Question(47, "What is a landmark?", listOf("Building only", "Natural or man-made feature", "Road", "Animal"), 1, cat, Difficulty.HARD, "Landmarks are easily recognizable features used for navigation."),
            Question(48, "What is Zambia known for globally?", listOf("Snow", "Victoria Falls", "Icebergs", "Volcanoes"), 1, cat, Difficulty.HARD, "Victoria Falls is one of the Seven Natural Wonders of the World."),
            Question(49, "What is the role of lakes?", listOf("Only fishing", "Water supply and fishing", "Decoration", "Industry only"), 1, cat, Difficulty.HARD, "Lakes support livelihoods through food and water."),
            Question(50, "Why is Zambia landlocked?", listOf("No rivers", "No ocean access", "No lakes", "No mountains"), 1, cat, Difficulty.HARD, "Zambia has no coastline on any sea or ocean.")
        )
        questions.addAll(geographyQuestions)
    }

    private fun loadHistoryQuestions() {
        val cat = Category.HISTORY
        val historyQuestions = listOf(
            // Easy (17)
            Question(51, "Who were the earliest inhabitants of Zambia?", listOf("Europeans", "San people", "Asians", "Arabs"), 1, cat, Difficulty.EASY, "The San people, also known as Bushmen, were the original inhabitants."),
            Question(52, "What age came before the Iron Age?", listOf("Bronze Age", "Stone Age", "Modern Age", "Industrial Age"), 1, cat, Difficulty.EASY, "The Stone Age preceded the use of metals like iron."),
            Question(53, "Who introduced iron tools in Zambia?", listOf("Europeans", "Bantu people", "Arabs", "Egyptians"), 1, cat, Difficulty.EASY, "Bantu-speaking migrants brought iron-working technology to the region."),
            Question(54, "Who were the Bantu?", listOf("Traders", "Migrants", "Farmers only", "Warriors only"), 1, cat, Difficulty.EASY, "The Bantu expansion was a major series of migrations across Africa."),
            Question(55, "What was Northern Rhodesia?", listOf("A kingdom", "A colony", "A river", "A tribe"), 1, cat, Difficulty.EASY, "Zambia was known as Northern Rhodesia during the colonial era."),
            Question(56, "Who colonized Zambia?", listOf("France", "Portugal", "Britain", "Germany"), 2, cat, Difficulty.EASY, "Zambia was a British protectorate until 1964."),
            Question(57, "Who was David Livingstone?", listOf("Politician", "Missionary explorer", "Soldier", "Farmer"), 1, cat, Difficulty.EASY, "He was a Scottish missionary and one of the first Europeans to see Victoria Falls."),
            Question(58, "What was the British South Africa Company?", listOf("Church", "Trading company", "School", "Army"), 1, cat, Difficulty.EASY, "The BSAC, led by Cecil Rhodes, administered the territory initially."),
            Question(59, "Who was Cecil Rhodes?", listOf("Farmer", "Colonial leader", "Teacher", "Chief"), 1, cat, Difficulty.EASY, "Rhodesia was named after him due to his colonial influence."),
            Question(60, "What was the Federation of Rhodesia and Nyasaland?", listOf("Trade group", "Political union", "Military group", "Church"), 1, cat, Difficulty.EASY, "It was a semi-independent state in Southern Africa from 1953 to 1963."),
            Question(61, "When did Zambia gain independence?", listOf("1950", "1964", "1970", "1980"), 1, cat, Difficulty.EASY, "Zambia became independent on October 24, 1964."),
            Question(62, "Who was Zambia’s first president?", listOf("Levy Mwanawasa", "Frederick Chiluba", "Kenneth Kaunda", "Michael Sata"), 2, cat, Difficulty.EASY, "Kenneth Kaunda led Zambia for 27 years after independence."),
            Question(63, "What was UNIP?", listOf("School", "Political party", "Army", "Church"), 1, cat, Difficulty.EASY, "The United National Independence Party was the leading party during the struggle."),
            Question(64, "What was Zambia after independence?", listOf("Colony", "Republic", "Kingdom", "Empire"), 1, cat, Difficulty.EASY, "Zambia was established as a sovereign Republic."),
            Question(65, "What system followed independence?", listOf("Multi-party", "One-party", "Military", "Monarchy"), 1, cat, Difficulty.EASY, "Zambia became a one-party state under Kaunda for many years."),
            Question(66, "When did Zambia return to multi-party democracy?", listOf("1980", "1991", "2000", "1975"), 1, cat, Difficulty.EASY, "The movement for multi-party democracy led to elections in 1991."),
            Question(67, "What is Heroes Day?", listOf("Religious day", "Honors freedom fighters", "Farming day", "Sports day"), 1, cat, Difficulty.EASY, "It honors those who died in the struggle for independence."),

            // Medium (17)
            Question(68, "What is Unity Day?", listOf("Political rally", "National unity celebration", "School event", "Trade day"), 1, cat, Difficulty.MEDIUM, "It celebrates the unity of Zambia's various ethnic groups."),
            Question(69, "What was the TAZARA railway?", listOf("Road", "Railway", "Airport", "Bridge"), 1, cat, Difficulty.MEDIUM, "The Tanzania-Zambia Railway was built with Chinese assistance."),
            Question(70, "What was its purpose?", listOf("Tourism", "Trade link", "Farming", "Mining"), 1, cat, Difficulty.MEDIUM, "It provided a trade route to the sea bypassing white-minority ruled territories."),
            Question(71, "What role did missionaries play?", listOf("Mining", "Education and religion", "War", "Trade"), 1, cat, Difficulty.MEDIUM, "Missionaries established many of Zambia's early schools and hospitals."),
            Question(72, "What is oral history?", listOf("Written records", "Spoken tradition", "Drawings", "Music"), 1, cat, Difficulty.MEDIUM, "Knowledge passed down through speech from one generation to another."),
            Question(73, "What is the Lumpa uprising?", listOf("War", "Religious conflict", "Election", "Trade issue"), 1, cat, Difficulty.MEDIUM, "A conflict involving Alice Lenshina's Lumpa Church in 1964."),
            Question(74, "What is Barotseland?", listOf("Province", "Kingdom", "City", "Lake"), 1, cat, Difficulty.MEDIUM, "A traditional kingdom within what is now Western Province."),
            Question(75, "What is colonialism?", listOf("Independence", "Foreign control", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "The policy or practice of acquiring full or partial political control over another country."),
            Question(76, "What is independence?", listOf("Control", "Freedom", "Trade", "War"), 1, cat, Difficulty.MEDIUM, "The state of being free from outside control."),
            Question(77, "What are liberation movements?", listOf("Trade groups", "Freedom groups", "Schools", "Churches"), 1, cat, Difficulty.MEDIUM, "Organizations that fought against colonial rule across Africa."),
            Question(78, "What was Zambia’s role in Africa’s liberation?", listOf("None", "Supported neighbors", "Opposed", "Ignored"), 1, cat, Difficulty.MEDIUM, "Zambia hosted many freedom fighters from neighboring countries."),
            Question(79, "What is post-independence?", listOf("Before 1964", "After 1964", "During colonial", "Before colonial"), 1, cat, Difficulty.MEDIUM, "The period in a country's history after gaining independence."),
            Question(80, "What is a historical site?", listOf("Market", "Important place", "Farm", "School"), 1, cat, Difficulty.MEDIUM, "A location that is preserved because of its historical significance."),
            Question(81, "What is Kalambo Falls known for?", listOf("Tourism only", "Early human activity", "Mining", "Trade"), 1, cat, Difficulty.MEDIUM, "It is an important archaeological site with evidence of early humans."),
            Question(82, "What is a monarchy?", listOf("Democracy", "King rule", "Military", "Republic"), 1, cat, Difficulty.MEDIUM, "A form of government with a monarch (king or queen) at the head."),
            Question(83, "What is democracy?", listOf("Rule by people", "King rule", "Military rule", "Church rule"), 0, cat, Difficulty.MEDIUM, "A system of government by the whole population."),
            Question(84, "What is colonization?", listOf("Freedom", "Settlement control", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "The action of appropriating a place or domain for one's own use."),

            // Hard (16)
            Question(85, "What is nationalism?", listOf("Trade", "Love for country", "Religion", "Farming"), 1, cat, Difficulty.HARD, "Identification with one's own nation and support for its interests."),
            Question(86, "What is federation collapse?", listOf("Formation", "End of union", "Growth", "Trade"), 1, cat, Difficulty.HARD, "The dissolution of the Federation of Rhodesia and Nyasaland in 1963."),
            Question(87, "What is independence struggle?", listOf("War for control", "Fight for freedom", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The political and sometimes physical effort to end colonial rule."),
            Question(88, "What is heritage?", listOf("Money", "History and culture", "Trade", "Industry"), 1, cat, Difficulty.HARD, "Valued objects and qualities such as cultural traditions and historical buildings."),
            Question(89, "What is preservation?", listOf("Destroy", "Protect", "Ignore", "Change"), 1, cat, Difficulty.HARD, "The act of keeping something in its original state."),
            Question(90, "What is tradition?", listOf("New ideas", "Old practices", "Trade", "Politics"), 1, cat, Difficulty.HARD, "The transmission of customs or beliefs from generation to generation."),
            Question(91, "What is archaeology?", listOf("Study of history", "Trade", "Politics", "Farming"), 0, cat, Difficulty.HARD, "The study of human history through the excavation of sites and analysis of artifacts."),
            Question(92, "What is artifact?", listOf("Natural object", "Historical object", "Animal", "Food"), 1, cat, Difficulty.HARD, "An object made by a human being, typically one of cultural or historical interest."),
            Question(93, "What is migration?", listOf("Staying", "Movement", "Trade", "War"), 1, cat, Difficulty.HARD, "Movement from one part of something to another."),
            Question(94, "What is settlement?", listOf("Movement", "Living area", "War", "Trade"), 1, cat, Difficulty.HARD, "A place, typically one which has previously been uninhabited, where people establish a community."),
            Question(95, "What is tribe?", listOf("Nation", "Social group", "Company", "Army"), 1, cat, Difficulty.HARD, "A social division in a traditional society consisting of families or communities."),
            Question(96, "What is chiefdom?", listOf("Democracy", "Traditional leadership", "Army", "School"), 1, cat, Difficulty.HARD, "A form of hierarchical political organization in non-industrial societies."),
            Question(97, "What is colonial rule?", listOf("Self-rule", "Foreign rule", "Democracy", "Trade"), 1, cat, Difficulty.HARD, "Control by one power over a dependent area or people."),
            Question(98, "What is reform?", listOf("Change", "Stop", "Destroy", "Ignore"), 0, cat, Difficulty.HARD, "The improvement or amendment of what is wrong, corrupt, or unsatisfactory."),
            Question(99, "What is revolution?", listOf("Small change", "Major change", "Trade", "Farming"), 1, cat, Difficulty.HARD, "A forcible overthrow of a government or social order in favor of a new system."),
            Question(100, "Why is history important?", listOf("No reason", "Learn from past", "Only exams", "Only books"), 1, cat, Difficulty.HARD, "It helps us understand the present and prepare for the future.")
        )
        questions.addAll(historyQuestions)
    }

    private fun loadCultureQuestions() {
        val cat = Category.CULTURE
        val cultureQuestions = listOf(
            // Easy (17)
            Question(101, "What is culture?", listOf("Farming", "Way of life", "Politics", "Trade"), 1, cat, Difficulty.EASY, "Culture is the total way of life of a group of people."),
            Question(102, "How many ethnic groups are in Zambia?", listOf("10", "25", "50", "70+"), 3, cat, Difficulty.EASY, "Zambia is home to more than 70 ethnic groups speaking different languages."),
            Question(103, "What is the official language of Zambia?", listOf("Bemba", "Nyanja", "English", "Tonga"), 2, cat, Difficulty.EASY, "English is used for official business and education in Zambia."),
            Question(104, "What is a chitenge?", listOf("Food", "Cloth", "Dance", "Instrument"), 1, cat, Difficulty.EASY, "A chitenge is a colorful African wax-print fabric widely used in Zambia."),
            Question(105, "What is the Kuomboka ceremony?", listOf("War", "Migration ceremony", "Wedding", "Harvest"), 1, cat, Difficulty.EASY, "It celebrates the King's move from the winter to summer home in the floodplain."),
            Question(106, "Which people celebrate Kuomboka?", listOf("Bemba", "Lozi", "Tonga", "Ngoni"), 1, cat, Difficulty.EASY, "The Lozi people of Western Province celebrate the Kuomboka."),
            Question(107, "What is Ncwala ceremony?", listOf("Harvest ceremony", "Wedding", "War", "Trade"), 0, cat, Difficulty.EASY, "The Ngoni people celebrate Ncwala as a first fruits harvest ceremony."),
            Question(108, "What is Mutomboko?", listOf("Dance ceremony", "Food", "Trade", "War"), 0, cat, Difficulty.EASY, "The Lunda people celebrate this ceremony of victory and conquest."),
            Question(109, "What is lobola?", listOf("Tax", "Bride price", "Gift", "Food"), 1, cat, Difficulty.EASY, "Lobola is a traditional payment made by a groom to his bride's family."),
            Question(110, "What is storytelling?", listOf("Writing", "Oral tradition", "Singing", "Drawing"), 1, cat, Difficulty.EASY, "Oral tradition passes down history and values through stories."),
            Question(111, "What are proverbs?", listOf("Songs", "Wise sayings", "Stories", "Laws"), 1, cat, Difficulty.EASY, "Proverbs are short, well-known sayings that state a general truth or piece of advice."),
            Question(112, "What is respect in culture?", listOf("Ignoring elders", "Valuing others", "Fighting", "Talking loudly"), 1, cat, Difficulty.EASY, "Respect for elders and others is a cornerstone of Zambian traditional values."),
            Question(113, "What is traditional dance?", listOf("Modern music", "Cultural expression", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Dances like Kalela and Kalindula are vital forms of cultural expression."),
            Question(114, "What is ancestral worship?", listOf("Ignoring ancestors", "Honoring ancestors", "Fighting", "Trading"), 1, cat, Difficulty.EASY, "Many traditional beliefs involve honoring those who came before."),
            Question(115, "What is communal living?", listOf("Living alone", "Living together", "Traveling", "Working"), 1, cat, Difficulty.EASY, "Traditional Zambian society emphasizes sharing and community over the individual."),
            Question(116, "What are taboos?", listOf("Allowed actions", "Forbidden actions", "Foods", "Songs"), 1, cat, Difficulty.EASY, "Taboos are actions or behaviors forbidden by custom or religion."),
            Question(117, "What is traditional healing?", listOf("Hospital", "Herbal treatment", "Surgery", "Injection"), 1, cat, Difficulty.EASY, "It uses local herbs and traditional knowledge to treat ailments."),

            // Medium (17)
            Question(118, "What is basket weaving?", listOf("Farming", "Craft", "Trade", "Cooking"), 1, cat, Difficulty.MEDIUM, "Basketry is a widespread traditional craft in Zambia."),
            Question(119, "What is pottery?", listOf("Cooking", "Clay art", "Dance", "Music"), 1, cat, Difficulty.MEDIUM, "Zambian pottery is known for its utility and beautiful traditional designs."),
            Question(120, "What is beadwork?", listOf("Food", "Decoration", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Beads are used for clothing, decoration, and ceremonial items."),
            Question(121, "What is cultural diversity?", listOf("Same culture", "Many cultures", "No culture", "Foreign culture"), 1, cat, Difficulty.MEDIUM, "The presence of several distinct cultural or ethnic groups in a society."),
            Question(122, "What is national motto?", listOf("Song", "Statement", "Dance", "Law"), 1, cat, Difficulty.MEDIUM, "Zambia's motto is 'One Zambia, One Nation'."),
            Question(123, "What is cultural festival?", listOf("Market", "Celebration", "War", "School"), 1, cat, Difficulty.MEDIUM, "An event celebrating a particular culture's traditions and art."),
            Question(124, "What is hospitality?", listOf("Fighting", "Welcoming others", "Ignoring", "Trading"), 1, cat, Difficulty.MEDIUM, "Zambians are known for their warm and friendly welcome to visitors."),
            Question(125, "What is globalization?", listOf("Isolation", "Global interaction", "Farming", "War"), 1, cat, Difficulty.MEDIUM, "The process by which businesses or other organizations develop international influence."),
            Question(126, "What is youth culture?", listOf("Elder culture", "Young people's lifestyle", "Old traditions", "Trade"), 1, cat, Difficulty.MEDIUM, "The way of life and interests of younger generations."),
            Question(127, "What is traditional leadership?", listOf("President", "Chiefs", "Police", "Teachers"), 1, cat, Difficulty.MEDIUM, "Traditional leaders like Chiefs play a vital role in local governance."),
            Question(128, "What is religion’s role?", listOf("No role", "Moral guidance", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Religion provides a framework for ethics and community behavior."),
            Question(129, "What is Christianity?", listOf("Religion", "Tribe", "Culture", "Trade"), 0, cat, Difficulty.MEDIUM, "Zambia is constitutionally a Christian nation."),
            Question(130, "What is Islam?", listOf("Tribe", "Religion", "Culture", "Trade"), 1, cat, Difficulty.MEDIUM, "Islam is one of the various minority religions practiced in Zambia."),
            Question(131, "What is art?", listOf("Farming", "Creative work", "Trade", "Politics"), 1, cat, Difficulty.MEDIUM, "The expression of human creative skill and imagination."),
            Question(132, "What is carving?", listOf("Wood shaping", "Cooking", "Farming", "Singing"), 0, cat, Difficulty.MEDIUM, "Wood and stone carving is a significant artistic tradition in Zambia."),
            Question(133, "What is cultural preservation?", listOf("Destroy culture", "Protect culture", "Ignore", "Change"), 1, cat, Difficulty.MEDIUM, "The effort to keep cultural traditions and artifacts safe for the future."),
            Question(134, "What is identity?", listOf("Name", "Who you are", "Work", "Age"), 1, cat, Difficulty.MEDIUM, "The fact of being who or what a person or thing is."),

            // Hard (16)
            Question(135, "What is marriage custom?", listOf("Law", "Tradition", "Trade", "School"), 1, cat, Difficulty.HARD, "Traditional wedding ceremonies involve various unique steps and gifts."),
            Question(136, "What is funeral tradition?", listOf("Celebration", "Burial practice", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Burial practices vary by tribe but generally involve community mourning."),
            Question(137, "What is music?", listOf("Sound art", "Trade", "Farming", "Politics"), 0, cat, Difficulty.HARD, "Music is a fundamental part of all Zambian celebrations and rituals."),
            Question(138, "What is instrument?", listOf("Tool", "Music tool", "Farm tool", "Weapon"), 1, cat, Difficulty.HARD, "Drums, xylophones, and thumb pianos (kalimba) are traditional instruments."),
            Question(139, "What is dance?", listOf("Movement", "Trade", "Farming", "Writing"), 0, cat, Difficulty.HARD, "Dance is used to celebrate life events, harvests, and spiritual connection."),
            Question(140, "What is language?", listOf("Sound", "Communication", "Trade", "Writing"), 1, cat, Difficulty.HARD, "Language is the primary way cultural knowledge is shared."),
            Question(141, "What is cultural change?", listOf("Same culture", "Evolving culture", "No culture", "Trade"), 1, cat, Difficulty.HARD, "Cultures naturally change and adapt to new influences over time."),
            Question(142, "What is heritage?", listOf("Money", "Culture and history", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Heritage includes all the things we inherit from our ancestors."),
            Question(143, "What is tradition?", listOf("New idea", "Old practice", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The transmission of customs from generation to generation."),
            Question(144, "What is belief?", listOf("Doubt", "Faith", "Trade", "Law"), 1, cat, Difficulty.HARD, "An acceptance that something is true or that something exists."),
            Question(145, "What is community?", listOf("Individual", "Group", "Trade", "Politics"), 1, cat, Difficulty.HARD, "A group of people living in the same place or having a particular characteristic in common."),
            Question(146, "What is social norm?", listOf("Rule", "Trade", "Farming", "War"), 0, cat, Difficulty.HARD, "Behaviors and cues within a society or group."),
            Question(147, "What is value?", listOf("Price", "Importance", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The regard that something is held to deserve."),
            Question(148, "What is custom?", listOf("Law", "Practice", "Trade", "War"), 1, cat, Difficulty.HARD, "A traditional and widely accepted way of behaving."),
            Question(149, "What is ritual?", listOf("Habit", "Ceremony", "Trade", "Farming"), 1, cat, Difficulty.HARD, "A religious or solemn ceremony consisting of a series of actions."),
            Question(150, "Why is culture important?", listOf("No reason", "Identity", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Culture provides a sense of belonging and defines our unique identity.")
        )
        questions.addAll(cultureQuestions)
    }

    private fun loadPoliticsQuestions() {
        val cat = Category.POLITICS
        val politicsQuestions = listOf(
            // Easy (17)
            Question(151, "Zambia is a:", listOf("Monarchy", "Democracy", "Dictatorship", "Empire"), 1, cat, Difficulty.EASY, "Zambia is a representative democratic republic."),
            Question(152, "Who is head of state?", listOf("Chief", "President", "Judge", "Mayor"), 1, cat, Difficulty.EASY, "The President is both the head of state and head of government."),
            Question(153, "What is the constitution?", listOf("Law book", "Story", "Map", "Plan"), 0, cat, Difficulty.EASY, "The Constitution is the supreme law of the Republic of Zambia."),
            Question(154, "How many branches of government?", listOf("2", "3", "4", "5"), 1, cat, Difficulty.EASY, "The government consists of the Executive, Legislative, and Judicial branches."),
            Question(155, "Executive branch does:", listOf("Make laws", "Enforce laws", "Judge laws", "Trade"), 1, cat, Difficulty.EASY, "The Executive branch, led by the President, carries out and enforces laws."),
            Question(156, "Legislature does:", listOf("Enforce", "Make laws", "Judge", "Trade"), 1, cat, Difficulty.EASY, "The Legislature (Parliament) is responsible for creating and amending laws."),
            Question(157, "Judiciary does:", listOf("Enforce", "Judge laws", "Make laws", "Trade"), 1, cat, Difficulty.EASY, "The Judiciary interprets the laws and ensures justice is served."),
            Question(158, "Parliament is:", listOf("Court", "Law-making body", "Police", "School"), 1, cat, Difficulty.EASY, "Parliament is the legislative body of the country."),
            Question(159, "Elections are for:", listOf("Trade", "Choosing leaders", "Farming", "War"), 1, cat, Difficulty.EASY, "Elections allow citizens to vote for their preferred leaders."),
            Question(160, "Democracy means:", listOf("Rule by king", "Rule by people", "Rule by army", "Rule by church"), 1, cat, Difficulty.EASY, "Democracy comes from Greek words meaning 'rule by the people'."),
            Question(161, "What is voting?", listOf("Choosing leaders", "Fighting", "Trading", "Farming"), 0, cat, Difficulty.EASY, "Voting is the formal expression of a choice in an election."),
            Question(162, "Political parties are:", listOf("Groups", "Schools", "Farms", "Churches"), 0, cat, Difficulty.EASY, "Political parties are organized groups that seek to influence government policy."),
            Question(163, "What is corruption?", listOf("Honesty", "Dishonesty", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Corruption is the abuse of entrusted power for private gain."),
            Question(164, "Transparency means:", listOf("Hidden", "Open", "Closed", "Secret"), 1, cat, Difficulty.EASY, "Transparency ensures that government actions are open to public scrutiny."),
            Question(165, "Accountability means:", listOf("Ignore", "Responsibility", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Accountability means being responsible for your actions and decisions."),
            Question(166, "Human rights are:", listOf("Optional", "Basic rights", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Basic rights and freedoms that belong to every person."),
            Question(167, "Freedom of speech is:", listOf("Silence", "Expression", "Trade", "Law"), 1, cat, Difficulty.EASY, "The right to express opinions without censorship or restraint."),

            // Medium (17)
            Question(168, "National security protects:", listOf("Farms", "Country", "Trade", "School"), 1, cat, Difficulty.MEDIUM, "Protection of the state and its citizens against all types of 'national' threats."),
            Question(169, "Foreign policy deals with:", listOf("Local", "Other countries", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "A government's strategy in dealing with other nations."),
            Question(170, "Diplomacy is:", listOf("War", "Negotiation", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "The profession or activity of managing international relations."),
            Question(171, "African Union is:", listOf("School", "Organization", "Farm", "Company"), 1, cat, Difficulty.MEDIUM, "A continental union consisting of 55 member states on the African continent."),
            Question(172, "SADC is:", listOf("Club", "Regional group", "Farm", "School"), 1, cat, Difficulty.MEDIUM, "Southern African Development Community, a regional economic community."),
            Question(173, "United Nations is:", listOf("Local group", "Global organization", "Farm", "Trade"), 1, cat, Difficulty.MEDIUM, "An international organization formed in 1945 to promote international cooperation."),
            Question(174, "Governance is:", listOf("Farming", "Leadership", "Trade", "War"), 1, cat, Difficulty.MEDIUM, "The process of interactions through the laws, norms, power or language."),
            Question(175, "Policy-making is:", listOf("Law creation", "Trade", "Farming", "War"), 0, cat, Difficulty.MEDIUM, "The process of creating a new set of rules or guidelines."),
            Question(176, "Civil service is:", listOf("Army", "Government workers", "Farmers", "Traders"), 1, cat, Difficulty.MEDIUM, "The permanent professional branches of a government's administration."),
            Question(177, "Taxation is:", listOf("Payment", "Trade", "Farming", "War"), 0, cat, Difficulty.MEDIUM, "The levying of tax by a government to fund public spending."),
            Question(178, "Budget is:", listOf("Plan", "Trade", "Farming", "War"), 0, cat, Difficulty.MEDIUM, "An estimate of income and expenditure for a set period of time."),
            Question(179, "Law enforcement is:", listOf("Ignoring law", "Applying law", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "The activity of some members of government who act in an organized manner to enforce the law."),
            Question(180, "Police maintain:", listOf("Trade", "Order", "Farming", "War"), 1, cat, Difficulty.MEDIUM, "The civil force of a state, responsible for the prevention and detection of crime."),
            Question(181, "Army defends:", listOf("Trade", "Nation", "Farming", "School"), 1, cat, Difficulty.MEDIUM, "An organized force armed for fighting on land."),
            Question(182, "Citizenship means:", listOf("Visitor", "Member", "Trader", "Farmer"), 1, cat, Difficulty.MEDIUM, "The position or status of being a citizen of a particular country."),
            Question(183, "Civic duties are:", listOf("Optional", "Responsibilities", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "The responsibilities of a citizen, such as voting and obeying laws."),
            Question(184, "Elections in Zambia are:", listOf("Rare", "Regular", "Never", "Daily"), 1, cat, Difficulty.MEDIUM, "Zambia holds general elections every five years."),

            // Hard (16)
            Question(185, "Participation means:", listOf("Ignore", "Involvement", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The action of taking part in something."),
            Question(186, "Rule of law means:", listOf("No law", "Law applies to all", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The principle that all people and institutions are subject to and accountable to law."),
            Question(187, "Constitution protects:", listOf("Crops", "Rights", "Trade", "Farming"), 1, cat, Difficulty.HARD, "It safeguards the fundamental rights and freedoms of individuals."),
            Question(188, "Local councils manage:", listOf("Nation", "Local areas", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Body of people elected to manage the affairs of a town, city, or local area."),
            Question(189, "Ward is:", listOf("Country", "Area", "Farm", "School"), 1, cat, Difficulty.HARD, "An administrative division of a city or borough that typically elects and is represented by a counselor."),
            Question(190, "Constituency is:", listOf("Nation", "Voting area", "Farm", "School"), 1, cat, Difficulty.HARD, "An area whose voters elect a representative to a legislative body."),
            Question(191, "Decentralization means:", listOf("Central control", "Power sharing", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The transfer of control of an activity or organization to several local offices or authorities."),
            Question(192, "Law is:", listOf("Suggestion", "Rule", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The system of rules which a particular country or community recognizes as regulating the actions of its members."),
            Question(193, "Media freedom is:", listOf("Controlled", "Free press", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The principle that communication and expression through various media should be considered a right."),
            Question(194, "Political participation is:", listOf("Ignoring", "Involvement", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Taking part in political activities like voting and campaigning."),
            Question(195, "National unity is:", listOf("Division", "Togetherness", "Trade", "Farming"), 1, cat, Difficulty.HARD, "A sense of togetherness and common identity among citizens."),
            Question(196, "Justice means:", listOf("Fairness", "Trade", "Farming", "War"), 0, cat, Difficulty.HARD, "Just behavior or treatment."),
            Question(197, "Leadership is:", listOf("Following", "Guiding", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The action of leading a group of people or an organization."),
            Question(198, "Election commission organizes:", listOf("Trade", "Elections", "Farming", "War"), 1, cat, Difficulty.HARD, "The ECZ is the body that oversees the electoral process in Zambia."),
            Question(199, "Government serves:", listOf("Itself", "People", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The group of people with the authority to govern a country or state."),
            Question(200, "Good governance means:", listOf("Bad leadership", "Effective leadership", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Relates to how public institutions conduct public affairs and manage public resources.")
        )
        questions.addAll(politicsQuestions)
    }

    private fun loadEconomyQuestions() {
        val cat = Category.ECONOMY
        val economyQuestions = listOf(
            // Easy (17)
            Question(201, "What is an economy?", listOf("Political system", "System of production and trade", "Culture", "Religion"), 1, cat, Difficulty.EASY, "Economy is the system of trade and industry by which the wealth of a country is made and used."),
            Question(202, "Zambia’s economy is mainly based on:", listOf("Tourism", "Mining", "Fishing", "Manufacturing"), 1, cat, Difficulty.EASY, "Mining, especially copper, is the backbone of Zambia's economy."),
            Question(203, "What is Zambia’s main mineral?", listOf("Gold", "Copper", "Diamond", "Iron"), 1, cat, Difficulty.EASY, "Copper is Zambia's largest export and a major source of foreign exchange."),
            Question(204, "GDP stands for:", listOf("Gross Domestic Product", "General Development Plan", "Global Data Price", "Growth Development Policy"), 0, cat, Difficulty.EASY, "GDP is the total value of goods and services produced in a country in a year."),
            Question(205, "Inflation is:", listOf("Price decrease", "Price increase", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Inflation is the rate at which the general level of prices for goods and services is rising."),
            Question(206, "Unemployment means:", listOf("Working", "No jobs", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Unemployment occurs when people who are able and willing to work cannot find jobs."),
            Question(207, "Export means:", listOf("Buy", "Sell outside", "Trade inside", "Farm"), 1, cat, Difficulty.EASY, "Exporting is sending goods or services to another country for sale."),
            Question(208, "Import means:", listOf("Sell", "Buy from outside", "Trade inside", "Farm"), 1, cat, Difficulty.EASY, "Importing is bringing goods or services into a country from abroad for sale."),
            Question(209, "Agriculture contributes to:", listOf("Culture", "Economy", "Religion", "Politics"), 1, cat, Difficulty.EASY, "Agriculture provides food, jobs, and raw materials for industry."),
            Question(210, "Manufacturing is:", listOf("Farming", "Production", "Trade", "Politics"), 1, cat, Difficulty.EASY, "Manufacturing is the processing of raw materials into finished products."),
            Question(211, "Tourism involves:", listOf("Farming", "Travel", "Trade", "Politics"), 1, cat, Difficulty.EASY, "Tourism involves people traveling to and staying in places outside their usual environment."),
            Question(212, "Investment is:", listOf("Spending", "Putting money for gain", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Investment is the allocation of resources, usually money, with the expectation of generating an income or profit."),
            Question(213, "FDI means:", listOf("Foreign Direct Investment", "Federal Development Income", "Financial Data Index", "Farm Development Initiative"), 0, cat, Difficulty.EASY, "FDI is an investment made by a firm or individual in one country into business interests located in another country."),
            Question(214, "Entrepreneurship is:", listOf("Farming", "Business creation", "Trade", "Politics"), 1, cat, Difficulty.EASY, "Entrepreneurship is the activity of setting up a business or businesses, taking on financial risks in the hope of profit."),
            Question(215, "Informal sector is:", listOf("Registered", "Unregistered", "Formal", "Government"), 1, cat, Difficulty.EASY, "The informal sector is the part of an economy that is neither taxed nor monitored by any form of government."),
            Question(216, "Infrastructure includes:", listOf("Roads", "Crops", "Animals", "Culture"), 0, cat, Difficulty.EASY, "Infrastructure refers to the basic physical and organizational structures and facilities (e.g., buildings, roads, power supplies) needed for the operation of a society."),
            Question(217, "Hydropower uses:", listOf("Wind", "Water", "Fire", "Soil"), 1, cat, Difficulty.EASY, "Hydropower is electricity produced from generators driven by turbines that convert the potential energy of falling or fast-flowing water into mechanical energy."),

            // Medium (17)
            Question(218, "Currency of Zambia is:", listOf("Dollar", "Kwacha", "Rand", "Euro"), 1, cat, Difficulty.MEDIUM, "The Zambian Kwacha is the official currency of Zambia."),
            Question(219, "Tax is:", listOf("Donation", "Payment to government", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Tax is a compulsory contribution to state revenue, levied by the government on workers' income and business profits."),
            Question(220, "Poverty means:", listOf("Wealth", "Lack of resources", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Poverty is the state of being extremely poor."),
            Question(221, "Diversification means:", listOf("One activity", "Many activities", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Economic diversification is the process of shifting an economy away from a single income source toward multiple sources."),
            Question(222, "Globalization is:", listOf("Isolation", "Global trade", "Farming", "War"), 1, cat, Difficulty.MEDIUM, "Globalization is the process by which businesses or other organizations develop international influence."),
            Question(223, "Privatization is:", listOf("Government control", "Private control", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Privatization is the transfer of a business, industry, or service from public to private ownership and control."),
            Question(224, "Trade balance is:", listOf("Equal trade", "Difference between exports and imports", "Farming", "War"), 1, cat, Difficulty.MEDIUM, "The balance of trade is the difference between the value of a country's exports and the value of its imports for a given period."),
            Question(225, "Debt is:", listOf("Savings", "Borrowed money", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Debt is an amount of money borrowed by one party from another."),
            Question(226, "Economic growth is:", listOf("Decline", "Increase", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Economic growth is an increase in the production of economic goods and services, compared from one period of time to another."),
            Question(227, "Productivity is:", listOf("Laziness", "Output efficiency", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Productivity measures how efficiently production inputs, such as labor and capital, are being used in an economy to produce a given level of output."),
            Question(228, "Innovation is:", listOf("Old idea", "New idea", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Innovation is the practical implementation of ideas that result in the introduction of new goods or services."),
            Question(229, "Sustainable development is:", listOf("Harmful growth", "Balanced growth", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Sustainable development is the organizing principle for meeting human development goals while simultaneously sustaining the ability of natural systems."),
            Question(230, "Banking involves:", listOf("Storage of money", "Farming", "Trade", "Politics"), 0, cat, Difficulty.MEDIUM, "Banking is the business of receiving, safeguarding and lending money."),
            Question(231, "Energy supply supports:", listOf("Culture", "Economy", "Religion", "Politics"), 1, cat, Difficulty.MEDIUM, "A reliable energy supply is essential for industrial production and economic growth."),
            Question(232, "Industrialization means:", listOf("Farming", "Industry growth", "Trade", "Politics"), 1, cat, Difficulty.MEDIUM, "Industrialization is the period of social and economic change that transforms a human group from an agrarian society into an industrial one."),
            Question(233, "Employment means:", listOf("No job", "Having job", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Employment is a relationship between two parties, usually based on a contract where work is paid for."),
            Question(234, "Informal jobs are:", listOf("Government", "Small-scale", "Corporate", "Formal"), 1, cat, Difficulty.MEDIUM, "Informal jobs are typically small-scale and not regulated by the state."),

            // Hard (16)
            Question(235, "Economic policy is:", listOf("Rule", "Trade", "Farming", "War"), 0, cat, Difficulty.HARD, "Economic policy refers to the actions that governments take in the economic field."),
            Question(236, "Export crops are:", listOf("Local", "Sold abroad", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Export crops are agricultural products that are sold to other countries."),
            Question(237, "Transport supports:", listOf("Trade", "Culture", "Religion", "Politics"), 0, cat, Difficulty.HARD, "A good transport system is vital for moving goods and people for trade."),
            Question(238, "Inflation control is:", listOf("Increase prices", "Stabilize prices", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Stabilizing prices is a key goal of economic policy."),
            Question(239, "Job creation means:", listOf("Removing jobs", "Creating jobs", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Job creation is the process by which the number of jobs in an economy increases."),
            Question(240, "Economy depends on:", listOf("Nothing", "Resources", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The economy is built on natural, human, and capital resources."),
            Question(241, "Public sector is:", listOf("Private", "Government", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The public sector is the part of the economy concerned with providing various government services."),
            Question(242, "Private sector is:", listOf("Government", "Individuals", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The private sector is the part of the economy that is run by individuals and companies."),
            Question(243, "Supply chain is:", listOf("Transport system", "Farming", "Trade", "Politics"), 0, cat, Difficulty.HARD, "A supply chain is the network of all the individuals, organizations, resources, activities and technology involved in the creation and sale of a product."),
            Question(244, "Market is:", listOf("School", "Place of trade", "Farm", "Church"), 1, cat, Difficulty.HARD, "A market is a place where two parties can gather to facilitate the exchange of goods and services."),
            Question(245, "Production is:", listOf("Consumption", "Creation", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Production is the process of combining various material inputs and immaterial inputs in order to make something for consumption."),
            Question(246, "Consumption is:", listOf("Use", "Trade", "Farming", "War"), 0, cat, Difficulty.HARD, "Consumption is the act of using up resources or products."),
            Question(247, "Resources are:", listOf("Waste", "Useful materials", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Resources are the materials, money, and other things that can be used by a person or organization in order to function effectively."),
            Question(248, "Capital is:", listOf("City", "Money", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Capital is typically money or assets owned by a person or organization."),
            Question(249, "Labor is:", listOf("Work", "Trade", "Farming", "War"), 0, cat, Difficulty.HARD, "Labor is the effort that people contribute to the production of goods and services."),
            Question(250, "Economy is important because:", listOf("No reason", "Supports life", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The economy provides the means for people to meet their needs and improve their quality of life.")
        )
        questions.addAll(economyQuestions)
    }

    private fun loadWildlifeQuestions() {
        val cat = Category.WILDLIFE
        val wildlifeQuestions = listOf(
            // Easy (17)
            Question(251, "Wildlife refers to:", listOf("Plants", "Animals", "Water", "Soil"), 1, cat, Difficulty.EASY, "Wildlife typically refers to undomesticated animal species."),
            Question(252, "Conservation means:", listOf("Destroy", "Protect", "Ignore", "Trade"), 1, cat, Difficulty.EASY, "Conservation is the act of protecting and preserving the natural environment and wildlife."),
            Question(253, "Biodiversity is:", listOf("One species", "Many species", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Biodiversity refers to the variety of all living things on Earth."),
            Question(254, "Poaching is:", listOf("Farming", "Illegal hunting", "Trade", "Fishing"), 1, cat, Difficulty.EASY, "Poaching is the illegal hunting or capturing of wild animals."),
            Question(255, "Deforestation is:", listOf("Planting trees", "Cutting trees", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Deforestation is the permanent removal of trees to make room for something besides forest."),
            Question(256, "Pollution is:", listOf("Clean environment", "Dirty environment", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Pollution is the introduction of harmful materials into the environment."),
            Question(257, "Climate change is:", listOf("Stable weather", "Long-term weather change", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Climate change refers to long-term shifts in temperatures and weather patterns."),
            Question(258, "Ecosystem is:", listOf("Living system", "Trade", "Farming", "War"), 0, cat, Difficulty.EASY, "An ecosystem is a geographic area where plants, animals, and other organisms, as well as weather and landscape, work together to form a bubble of life."),
            Question(259, "Habitat is:", listOf("Food", "Natural home of organisms", "Trade", "Farming"), 1, cat, Difficulty.EASY, "A habitat is the natural home or environment of a plant, animal, or other organism."),
            Question(260, "Recycling is:", listOf("Throwing away waste", "Reusing materials", "Burning waste", "Ignoring waste"), 1, cat, Difficulty.EASY, "Recycling is the process of converting waste materials into new materials and objects."),
            Question(261, "Endangered species are:", listOf("Common animals", "At risk of extinction", "Farm animals", "Pets"), 1, cat, Difficulty.EASY, "An endangered species is a species that is very likely to become extinct in the near future."),
            Question(262, "Game reserves are:", listOf("Farms", "Protected wildlife areas", "Cities", "Roads"), 1, cat, Difficulty.EASY, "A game reserve is a large area of land where wild animals are kept safely and may be hunted in a controlled way."),
            Question(263, "National parks are for:", listOf("Farming", "Wildlife protection", "Mining", "Housing"), 1, cat, Difficulty.EASY, "National parks are areas of land protected by the government for the preservation of the natural environment and wildlife."),
            Question(264, "Soil erosion is:", listOf("Soil formation", "Loss of soil", "Soil coloring", "Soil increase"), 1, cat, Difficulty.EASY, "Soil erosion is the displacement of the upper layer of soil."),
            Question(265, "Desertification is:", listOf("More rainfall", "Land becoming desert", "Forest growth", "Flooding"), 1, cat, Difficulty.EASY, "Desertification is a type of land degradation in drylands in which biological productivity is lost due to natural processes or induced by human activities."),
            Question(266, "Wetlands are:", listOf("Dry land", "Waterlogged areas", "Mountains", "Forests"), 1, cat, Difficulty.EASY, "Wetlands are areas where water covers the soil, or is present either at or near the surface of the soil all year or for varying periods of time during the year."),
            Question(267, "Renewable energy is:", listOf("Non-replaceable", "Naturally replaced", "Expensive", "Imported"), 1, cat, Difficulty.EASY, "Renewable energy is energy from sources that are naturally replenishing but flow-limited."),

            // Medium (17)
            Question(268, "Solar energy comes from:", listOf("Water", "Sun", "Wind", "Soil"), 1, cat, Difficulty.MEDIUM, "Solar energy is radiant light and heat from the Sun that is harnessed using a range of technologies."),
            Question(269, "Hydropower uses:", listOf("Wind", "Water", "Fire", "Soil"), 1, cat, Difficulty.MEDIUM, "Hydropower is energy derived from the power of moving water."),
            Question(270, "Air pollution affects:", listOf("Soil", "Atmosphere", "Water only", "Plants only"), 1, cat, Difficulty.MEDIUM, "Air pollution is the presence of substances in the atmosphere that are harmful to the health of humans and other living beings."),
            Question(271, "Water pollution affects:", listOf("Air", "Water bodies", "Soil", "Roads"), 1, cat, Difficulty.MEDIUM, "Water pollution is the contamination of water bodies, usually as a result of human activities."),
            Question(272, "Reforestation is:", listOf("Cutting trees", "Planting trees", "Burning trees", "Ignoring trees"), 1, cat, Difficulty.MEDIUM, "Reforestation is the natural or intentional restocking of existing forests and woodlands that have been depleted."),
            Question(273, "Conservation education means:", listOf("Ignoring environment", "Learning to protect nature", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Conservation education aims to help people understand the value of natural resources and how to protect them."),
            Question(274, "Wildlife tourism is:", listOf("Farming", "Visiting animals", "Trade", "Mining"), 1, cat, Difficulty.MEDIUM, "Wildlife tourism is tourism undertaken to view wild animals in their natural habitat."),
            Question(275, "Ecotourism is:", listOf("Harmful tourism", "Responsible tourism", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Ecotourism is responsible travel to natural areas that conserves the environment and improves the well-being of local people."),
            Question(276, "Habitat destruction is:", listOf("Building homes", "Destroying ecosystems", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Habitat destruction is the process by which a natural habitat becomes incapable of supporting its native species."),
            Question(277, "Human-wildlife conflict occurs when:", listOf("Animals live freely", "Humans and animals clash", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Human-wildlife conflict refers to negative interactions between people and wild animals, with impacts on both."),
            Question(278, "Food chain shows:", listOf("Trade", "Energy flow", "Farming", "Politics"), 1, cat, Difficulty.MEDIUM, "A food chain is a linear network of links in a food web starting from producer organisms and ending at apex predator species."),
            Question(279, "Natural resources are:", listOf("Man-made", "From nature", "Imported", "Artificial"), 1, cat, Difficulty.MEDIUM, "Natural resources are resources that exist without any actions of humankind."),
            Question(280, "Environmental protection is:", listOf("Destroying nature", "Protecting nature", "Ignoring nature", "Trading"), 1, cat, Difficulty.MEDIUM, "Environmental protection is the practice of protecting the natural environment by individuals, organizations and governments."),
            Question(281, "Waste management is:", listOf("Ignoring waste", "Handling waste properly", "Burning everything", "Throwing anywhere"), 1, cat, Difficulty.MEDIUM, "Waste management refers to the various schemes to manage and dispose of waste."),
            Question(282, "Land degradation is:", listOf("Improving land", "Damaging land", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Land degradation is a process in which the value of the biophysical environment is affected by a combination of human-induced processes acting upon the land."),
            Question(283, "Climate adaptation is:", listOf("Ignoring climate", "Adjusting to climate change", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Climate change adaptation is the process of adjusting to current or expected climate change and its effects."),
            Question(284, "Carbon footprint is:", listOf("Foot size", "Emissions level", "Soil type", "Trade"), 1, cat, Difficulty.MEDIUM, "A carbon footprint is the total amount of greenhouse gases (including carbon dioxide and methane) that are generated by our actions."),

            // Hard (16)
            Question(285, "Ecosystem balance means:", listOf("Equal trade", "Stable environment", "Farming", "Politics"), 1, cat, Difficulty.HARD, "Ecological balance is a state of dynamic equilibrium within a community of organisms."),
            Question(286, "Wildlife migration is:", listOf("Staying", "Movement of animals", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Animal migration is the relatively long-distance movement of individual animals, usually on a seasonal basis."),
            Question(287, "Conservation policy is:", listOf("Ignoring environment", "Rules for protection", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Conservation policies are the rules and guidelines set by governments or organizations to protect natural resources."),
            Question(288, "Environmental awareness is:", listOf("Ignoring issues", "Understanding environment", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Environmental awareness means being aware of the natural environment and making choices that benefit the earth, rather than hurt it."),
            Question(289, "Renewable resources include:", listOf("Coal", "Solar energy", "Oil", "Gas"), 1, cat, Difficulty.HARD, "Renewable resources are resources that can be replenished naturally over time."),
            Question(290, "Non-renewable resources include:", listOf("Sun", "Oil", "Wind", "Water"), 1, cat, Difficulty.HARD, "Non-renewable resources are resources that cannot be replaced once they are used up."),
            Question(291, "Soil conservation prevents:", listOf("Growth", "Erosion", "Rain", "Trade"), 1, cat, Difficulty.HARD, "Soil conservation is the prevention of soil loss from erosion or reduced fertility caused by over usage, acidification, salinization or other chemical soil contamination."),
            Question(292, "Forests help by:", listOf("Causing drought", "Supporting life", "Reducing oxygen", "Blocking rain"), 1, cat, Difficulty.HARD, "Forests provide habitat for animals, protect soil, and regulate the climate."),
            Question(293, "Wetlands are important because they:", listOf("Dry land", "Support biodiversity", "Reduce water", "Destroy crops"), 1, cat, Difficulty.HARD, "Wetlands are among the most productive ecosystems in the world, comparable to rain forests and coral reefs."),
            Question(294, "Pollution control aims to:", listOf("Increase pollution", "Reduce pollution", "Ignore pollution", "Spread pollution"), 1, cat, Difficulty.HARD, "Pollution control is the process of reducing or eliminating the release of pollutants into the environment."),
            Question(295, "Sustainable use means:", listOf("Overuse", "Careful use", "No use", "Trade"), 1, cat, Difficulty.HARD, "Sustainable use means using components of biological diversity in a way and at a rate that does not lead to the long-term decline of biological diversity."),
            Question(296, "Environmental law is:", listOf("Optional", "Rules for environment", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Environmental laws are a collective term encompassing aspects of the law that provide protection to the environment."),
            Question(297, "Green economy focuses on:", listOf("Pollution", "Sustainability", "Trade", "Farming"), 1, cat, Difficulty.HARD, "A green economy is an economy that aims at reducing environmental risks and ecological scarcities, and that aims for sustainable development without degrading the environment."),
            Question(298, "Biodiversity loss means:", listOf("More species", "Fewer species", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Biodiversity loss is the extinction of species worldwide, and also the local reduction or loss of species in a certain habitat."),
            Question(299, "Natural habitat is:", listOf("Zoo", "Wild home", "Farm", "House"), 1, cat, Difficulty.HARD, "A natural habitat is the environment in which a particular species of animal, plant, or other organism lives and grows."),
            Question(300, "Why is the environment important?", listOf("No reason", "Supports life", "Trade", "Farming"), 1, cat, Difficulty.HARD, "The environment provides the essential resources and services that support all life on Earth.")
        )
        questions.addAll(wildlifeQuestions)
    }

    private fun loadSportsQuestions() {
        val cat = Category.SPORTS
        val sportsQuestions = listOf(
            // Easy (17)
            Question(301, "What is the most popular sport in Zambia?", listOf("Rugby", "Basketball", "Football", "Tennis"), 2, cat, Difficulty.EASY, "Football is widely regarded as the most popular sport in Zambia."),
            Question(302, "Zambia’s national football team is called:", listOf("Eagles", "Chipolopolo", "Lions", "Warriors"), 1, cat, Difficulty.EASY, "The team is affectionately known as 'Chipolopolo' which means 'The Copper Bullets'."),
            Question(303, "AFCON stands for:", listOf("African Football Confederation", "Africa Cup of Nations", "African Competition", "Football Nations League"), 1, cat, Difficulty.EASY, "The Africa Cup of Nations is the main international men's association football competition in Africa."),
            Question(304, "When did Zambia win AFCON?", listOf("2008", "2012", "2015", "2020"), 1, cat, Difficulty.EASY, "Zambia won their first AFCON title in 2012, defeating Ivory Coast in the final."),
            Question(305, "Who was Godfrey Chitalu?", listOf("Coach", "Football legend", "Referee", "Politician"), 1, cat, Difficulty.EASY, "Godfrey 'Ucar' Chitalu is a Zambian football legend known for his incredible goal-scoring record."),
            Question(306, "Athletics involves:", listOf("Swimming", "Running and field events", "Football", "Boxing"), 1, cat, Difficulty.EASY, "Athletics is a collection of sporting events that involve competitive running, jumping, throwing, and walking."),
            Question(307, "Boxing is a:", listOf("Team sport", "Combat sport", "Field sport", "Water sport"), 1, cat, Difficulty.EASY, "Boxing is a combat sport in which two people, usually wearing protective gloves, throw punches at each other for a predetermined amount of time in a boxing ring."),
            Question(308, "Basketball is played with:", listOf("Bat", "Ball", "Stick", "Net only"), 1, cat, Difficulty.EASY, "Basketball is a team sport in which two teams, most commonly of five players each, opposing one another on a rectangular court, compete with the primary objective of shooting a ball through the defender's hoop."),
            Question(309, "Netball is mainly played by:", listOf("Men only", "Women", "Children only", "Elders"), 1, cat, Difficulty.EASY, "Netball is a ball sport played by two teams of seven players, and it is very popular among women in Zambia."),
            Question(310, "Rugby is a:", listOf("Water sport", "Contact sport", "Indoor sport", "Solo sport"), 1, cat, Difficulty.EASY, "Rugby is a team sport played with an oval-shaped ball, known for its physical contact."),
            Question(311, "Cricket uses:", listOf("Ball and bat", "Net", "Stick", "Rope"), 0, cat, Difficulty.EASY, "Cricket is a bat-and-ball game played between two teams of eleven players on a field."),
            Question(312, "Olympic Games are:", listOf("Local games", "International competition", "School games", "Village games"), 1, cat, Difficulty.EASY, "The Olympic Games are the leading international sporting events featuring summer and winter sports competitions in which thousands of athletes from around the world participate."),
            Question(313, "Sports development means:", listOf("Ending sports", "Growing sports", "Ignoring sports", "Selling sports"), 1, cat, Difficulty.EASY, "Sports development is the process of increasing participation and improving performance in sports."),
            Question(314, "Youth sports involve:", listOf("Adults", "Young people", "Elders", "Officials"), 1, cat, Difficulty.EASY, "Youth sports are organized sports for children and adolescents."),
            Question(315, "Coaching is:", listOf("Playing", "Training others", "Watching", "Refereeing"), 1, cat, Difficulty.EASY, "A coach is a person involved in the direction, instruction and training of the operations of a sports team or of individual athletes."),
            Question(316, "Training improves:", listOf("Weakness", "Skills", "Laziness", "Noise"), 1, cat, Difficulty.EASY, "Regular training is essential for athletes to improve their skills and performance."),
            Question(317, "Fitness is:", listOf("Illness", "Physical health", "Weakness", "Injury"), 1, cat, Difficulty.EASY, "Physical fitness is a state of health and well-being and, more specifically, the ability to perform aspects of sports, occupations and daily activities."),

            // Medium (17)
            Question(318, "Recreation means:", listOf("Work", "Leisure activities", "Farming", "Trading"), 1, cat, Difficulty.MEDIUM, "Recreation is an activity of leisure, leisure being discretionary time."),
            Question(319, "Leisure activities are:", listOf("Work", "Free-time activities", "School", "Farming"), 1, cat, Difficulty.MEDIUM, "Leisure has often been defined as a quality of experience or as free time."),
            Question(320, "Sportsmanship means:", listOf("Cheating", "Fair play", "Fighting", "Ignoring rules"), 1, cat, Difficulty.MEDIUM, "Sportsmanship is an aspiration or ethos that a sport or activity will be enjoyed for its own sake, with proper consideration for fairness, ethics, respect, and a sense of fellowship with one's competitors."),
            Question(321, "Teamwork is:", listOf("Individual work", "Working together", "Ignoring others", "Fighting"), 1, cat, Difficulty.MEDIUM, "Teamwork is the collaborative effort of a group to achieve a common goal or to complete a task in the most effective and efficient way."),
            Question(322, "Competition means:", listOf("Cooperation", "Contest", "Rest", "Farming"), 1, cat, Difficulty.MEDIUM, "Competition is a rivalry where two or more parties strive for a common goal which cannot be shared: where one's gain is the other's loss."),
            Question(323, "Sports facilities include:", listOf("Farms", "Stadiums", "Shops", "Roads"), 1, cat, Difficulty.MEDIUM, "A sports venue is a building, structure, or place in which a sporting competition is held."),
            Question(324, "Sports management is:", listOf("Playing", "Organizing sports", "Watching", "Coaching only"), 1, cat, Difficulty.MEDIUM, "Sports management is the field of business dealing with sports and recreation."),
            Question(325, "Sports funding provides:", listOf("Problems", "Money support", "Injuries", "Rules"), 1, cat, Difficulty.MEDIUM, "Funding is essential for the growth and maintenance of sports at all levels."),
            Question(326, "Talent identification means:", listOf("Ignoring talent", "Finding talent", "Training only", "Playing only"), 1, cat, Difficulty.MEDIUM, "Talent identification is the process of recognizing individuals who have the potential to succeed in a particular sport."),
            Question(327, "Physical education is:", listOf("Theory only", "Body training", "Reading", "Writing"), 1, cat, Difficulty.MEDIUM, "Physical education is an educational course related to maintaining the human body through physical exercises."),
            Question(328, "Sports tourism involves:", listOf("Farming", "Traveling for sports", "Trade", "School"), 1, cat, Difficulty.MEDIUM, "Sports tourism refers to travel which involves either observing or participating in a sporting event."),
            Question(329, "Community sport is:", listOf("National only", "Local participation", "Professional only", "School only"), 1, cat, Difficulty.MEDIUM, "Community sport refers to physical activity and sport that is organized at a local level."),
            Question(330, "Women in sports refers to:", listOf("Men", "Female participation", "Children", "Elders"), 1, cat, Difficulty.MEDIUM, "Women's sports include both amateur and professional sports played by women."),
            Question(331, "Disability sport includes:", listOf("Only able-bodied", "Inclusive sports", "No sports", "Trade"), 1, cat, Difficulty.MEDIUM, "Parasports are sports played by people with physical or intellectual disabilities."),
            Question(332, "Fair play means:", listOf("Cheating", "Honesty", "Fighting", "Ignoring rules"), 1, cat, Difficulty.MEDIUM, "Fair play is a complex concept that comprises and embodies a number of fundamental values that are not only integral to sport but relevant in everyday life."),
            Question(333, "Doping is:", listOf("Training", "Illegal drug use", "Exercise", "Rest"), 1, cat, Difficulty.MEDIUM, "In competitive sports, doping is the use of banned athletic performance-enhancing drugs by athletic competitors."),
            Question(334, "Sports ethics is:", listOf("Cheating", "Moral behavior", "Fighting", "Ignoring"), 1, cat, Difficulty.MEDIUM, "Sports ethics is the study of ethical issues that arise in sports."),

            // Hard (16)
            Question(335, "Fan culture refers to:", listOf("Players", "Supporters", "Coaches", "Referees"), 1, cat, Difficulty.HARD, "Fan culture is the social practices and shared beliefs of sports fans."),
            Question(336, "Sports media includes:", listOf("Farming", "News coverage", "Trade", "Politics"), 1, cat, Difficulty.HARD, "Sports journalism is a form of writing that reports on matters pertaining to sporting topics and competitions."),
            Question(337, "National pride in sports is:", listOf("Shame", "Patriotism", "Trade", "Farming"), 1, cat, Difficulty.HARD, "National pride is the positive affect that the public feels towards their country as a result of their national identity."),
            Question(338, "Grassroots development means:", listOf("Elite level", "Beginner level", "Professional only", "International"), 1, cat, Difficulty.HARD, "Grassroots sport is physical and sporting activity practiced regularly at non-professional level by people of all ages for health, educational or social purposes."),
            Question(339, "Sports infrastructure includes:", listOf("Crops", "Facilities", "Animals", "Trade"), 1, cat, Difficulty.HARD, "Sports infrastructure refers to the physical assets needed for the operation of sports, such as stadiums and training centers."),
            Question(340, "Sports policy is:", listOf("Rule", "Game", "Farming", "Trade"), 0, cat, Difficulty.HARD, "A sports policy is a set of rules and guidelines that govern the operation of sports within a country or organization."),
            Question(341, "Refereeing involves:", listOf("Playing", "Officiating", "Coaching", "Training"), 1, cat, Difficulty.HARD, "A referee is an official, in a variety of sports and games, who is responsible for interpreting and enforcing the rules from a neutral perspective."),
            Question(342, "Sports injuries occur from:", listOf("Rest", "Physical activity", "Sleep", "Reading"), 1, cat, Difficulty.HARD, "Sports injuries are injuries that occur when playing sports or exercising."),
            Question(343, "Recovery is:", listOf("Injury", "Healing", "Playing", "Training"), 1, cat, Difficulty.HARD, "Recovery is the process of restoring the body to its normal state after exercise or injury."),
            Question(344, "Training programs are:", listOf("Random", "Planned", "Ignored", "Short"), 1, cat, Difficulty.HARD, "A training program is a structured plan for improving physical fitness or sports performance."),
            Question(345, "Sports psychology deals with:", listOf("Body", "Mind", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Sports psychology is a proficiency that uses psychological knowledge and skills to address optimal performance and well-being of athletes."),
            Question(346, "Motivation in sports is:", listOf("Laziness", "Drive to succeed", "Rest", "Sleep"), 1, cat, Difficulty.HARD, "Motivation is the internal or external drive that prompts an athlete to act and work towards a goal."),
            Question(347, "Physical health is:", listOf("Weakness", "Body wellness", "Illness", "Injury"), 1, cat, Difficulty.HARD, "Physical health is the state of your body, and how well it is functioning."),
            Question(348, "Competition level can be:", listOf("Only local", "Local and international", "Only international", "None"), 1, cat, Difficulty.HARD, "Sports competitions can range from small local events to massive international tournaments."),
            Question(349, "Sports can help:", listOf("Harm health", "Improve health", "Reduce fitness", "Cause laziness"), 1, cat, Difficulty.HARD, "Participating in sports has numerous health benefits, including improved cardiovascular health and reduced risk of disease."),
            Question(350, "Why are sports important?", listOf("No reason", "Health and unity", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Sports promote physical health, mental well-being, and social cohesion.")
        )
        questions.addAll(sportsQuestions)
    }

    private fun loadAgricultureQuestions() {
        val cat = Category.AGRICULTURE
        val agricultureQuestions = listOf(
            // Easy (17)
            Question(351, "What is agriculture?", listOf("Mining", "Farming", "Trading", "Teaching"), 1, cat, Difficulty.EASY, "Agriculture is the science or practice of farming, including cultivation of the soil for the growing of crops and the rearing of animals to provide food, wool, and other products."),
            Question(352, "What is the main staple crop in Zambia?", listOf("Wheat", "Rice", "Maize", "Barley"), 2, cat, Difficulty.EASY, "Maize is the primary staple food crop in Zambia."),
            Question(353, "Subsistence farming is:", listOf("Farming for sale", "Farming for own use", "Large-scale farming", "Industrial farming"), 1, cat, Difficulty.EASY, "Subsistence farming is a form of farming in which nearly all of the crops or livestock raised are used to maintain the farmer and the farmer's family."),
            Question(354, "Commercial farming is:", listOf("Small-scale", "For sale", "For home", "For culture"), 1, cat, Difficulty.EASY, "Commercial farming is the large-scale production of crops and livestock for sale."),
            Question(355, "Irrigation is:", listOf("Rainfall", "Artificial watering", "Soil", "Harvesting"), 1, cat, Difficulty.EASY, "Irrigation is the artificial application of water to the soil through various systems of tubes, pumps, and sprays."),
            Question(356, "Livestock farming involves:", listOf("Crops", "Animals", "Water", "Soil"), 1, cat, Difficulty.EASY, "Livestock farming is the management and breeding of domestic, livestock or farm animals for the purpose of obtaining their meat and products."),
            Question(357, "Which is a livestock animal?", listOf("Maize", "Cow", "Rice", "Cassava"), 1, cat, Difficulty.EASY, "Cows are common livestock animals raised for meat and milk."),
            Question(358, "Crop rotation means:", listOf("Same crop", "Changing crops", "No crops", "Selling crops"), 1, cat, Difficulty.EASY, "Crop rotation is the practice of growing a series of dissimilar or unrelated types of crops in the same area in sequential seasons."),
            Question(359, "Fertilizer is used to:", listOf("Reduce soil", "Improve soil fertility", "Dry soil", "Destroy soil"), 1, cat, Difficulty.EASY, "A fertilizer is any material of natural or synthetic origin that is applied to soil or to plant tissues to supply one or more plant nutrients essential to the growth of plants."),
            Question(360, "Soil fertility means:", listOf("Poor soil", "Productive soil", "Dry soil", "Wet soil"), 1, cat, Difficulty.EASY, "Soil fertility refers to the ability of soil to sustain agricultural plant growth."),
            Question(361, "Land preparation involves:", listOf("Harvesting", "Preparing soil", "Selling", "Cooking"), 1, cat, Difficulty.EASY, "Land preparation involves activities like plowing and harrowing to make the soil ready for planting."),
            Question(362, "Planting season is:", listOf("Dry season", "Rainy season", "Cold season", "Hot season"), 1, cat, Difficulty.EASY, "The rainy season is the primary planting season in Zambia."),
            Question(363, "Harvesting is:", listOf("Planting", "Collecting crops", "Selling", "Cooking"), 1, cat, Difficulty.EASY, "Harvesting is the process of gathering a ripe crop from the fields."),
            Question(364, "Mechanization uses:", listOf("Hands", "Machines", "Animals", "Water"), 1, cat, Difficulty.EASY, "Agricultural mechanization is the process of using agricultural machinery to mechanize the work of agriculture."),
            Question(365, "Food security means:", listOf("No food", "Enough food", "Trade", "Farming only"), 1, cat, Difficulty.EASY, "Food security exists when all people, at all times, have physical and economic access to sufficient safe and nutritious food."),
            Question(366, "Drought is:", listOf("Heavy rain", "Lack of rain", "Flood", "Wind"), 1, cat, Difficulty.EASY, "A drought is a period of below-average precipitation in a given region, resulting in prolonged shortages in the water supply."),
            Question(367, "Pest control is:", listOf("Ignoring pests", "Managing pests", "Feeding pests", "Growing pests"), 1, cat, Difficulty.EASY, "Pest control is the regulation or management of a species defined as a pest."),

            // Medium (17)
            Question(368, "Agroforestry combines:", listOf("Crops only", "Trees and crops", "Animals only", "Water"), 1, cat, Difficulty.MEDIUM, "Agroforestry is a land use management system in which trees or shrubs are grown around or among crops or pastureland."),
            Question(369, "Organic farming uses:", listOf("Chemicals", "Natural inputs", "Machines", "Water"), 1, cat, Difficulty.MEDIUM, "Organic farming is an agricultural system that uses fertilizers of organic origin such as compost manure, green manure, and bone meal."),
            Question(370, "Extension services provide:", listOf("Money", "Advice", "Food", "Tools"), 1, cat, Difficulty.MEDIUM, "Agricultural extension is the application of scientific research and new knowledge to agricultural practices through farmer education."),
            Question(371, "Market access means:", listOf("No market", "Selling opportunities", "Farming", "Cooking"), 1, cat, Difficulty.MEDIUM, "Market access refers to the ability of farmers to sell their products to buyers."),
            Question(372, "Storage prevents:", listOf("Growth", "Loss of crops", "Planting", "Water"), 1, cat, Difficulty.MEDIUM, "Proper storage is essential to prevent post-harvest losses due to pests and spoilage."),
            Question(373, "Value addition is:", listOf("Selling raw", "Improving product", "Ignoring", "Cooking only"), 1, cat, Difficulty.MEDIUM, "Value addition involves processing raw agricultural products into higher-value goods."),
            Question(374, "Agribusiness is:", listOf("Farming only", "Farming business", "Trade", "Cooking"), 1, cat, Difficulty.MEDIUM, "Agribusiness is the business of agricultural production."),
            Question(375, "Fisheries involve:", listOf("Crops", "Fish", "Animals", "Soil"), 1, cat, Difficulty.MEDIUM, "A fishery is an entity engaged in raising or harvesting fish."),
            Question(376, "Aquaculture is:", listOf("Fishing", "Fish farming", "Hunting", "Trading"), 1, cat, Difficulty.MEDIUM, "Aquaculture is the farming of fish, crustaceans, molluscs, aquatic plants, algae, and other organisms."),
            Question(377, "Poultry farming involves:", listOf("Fish", "Chickens", "Cows", "Goats"), 1, cat, Difficulty.MEDIUM, "Poultry farming is the form of animal husbandry which raises domesticated birds such as chickens, ducks, turkeys and geese to produce meat or eggs for food."),
            Question(378, "Dairy farming produces:", listOf("Meat", "Milk", "Eggs", "Crops"), 1, cat, Difficulty.MEDIUM, "Dairy farming is a class of agriculture for long-term production of milk, which is processed for eventual sale of a dairy product."),
            Question(379, "Farm management is:", listOf("Ignoring farm", "Running farm", "Selling only", "Cooking"), 1, cat, Difficulty.MEDIUM, "Farm management involves the various management strategies and methods that are employed to keep a farm productive and profitable."),
            Question(380, "Rural development focuses on:", listOf("Cities", "Villages", "Trade", "Industry"), 1, cat, Difficulty.MEDIUM, "Rural development is the process of improving the quality of life and economic well-being of people living in rural areas."),
            Question(381, "Farm inputs include:", listOf("Roads", "Seeds", "Houses", "Schools"), 1, cat, Difficulty.MEDIUM, "Farm inputs are the resources that are used in farm production, such as chemicals, equipment, feed, seed, and energy."),
            Question(382, "Supply chain is:", listOf("Storage", "Movement of goods", "Farming", "Cooking"), 1, cat, Difficulty.MEDIUM, "In agriculture, the supply chain is the network of all the individuals, organizations, resources, activities and technology involved in the creation and sale of a product."),
            Question(383, "Export crops are:", listOf("Local", "Sold abroad", "Ignored", "Wasted"), 1, cat, Difficulty.MEDIUM, "Export crops are agricultural products produced for sale to other countries."),
            Question(384, "Cassava is a:", listOf("Fruit", "Root crop", "Grain", "Vegetable"), 1, cat, Difficulty.MEDIUM, "Cassava is a major root crop and staple food in many parts of Zambia."),

            // Hard (16)
            Question(385, "Groundnuts are:", listOf("Fruits", "Legumes", "Vegetables", "Grains"), 1, cat, Difficulty.HARD, "Groundnuts (peanuts) are an important legume crop in Zambia, providing both food and oil."),
            Question(386, "Conservation farming is:", listOf("Harmful", "Sustainable", "Wasteful", "Ignored"), 1, cat, Difficulty.HARD, "Conservation agriculture is a farming system that can prevent losses of arable land while regenerating degraded lands."),
            Question(387, "Mechanized farming uses:", listOf("Hands", "Machines", "Animals", "Water"), 1, cat, Difficulty.HARD, "Mechanization helps increase productivity and reduce the physical labor required for farming."),
            Question(388, "Irrigation farming uses:", listOf("Rain", "Artificial water", "Wind", "Soil"), 1, cat, Difficulty.HARD, "Irrigation allows for farming to continue during dry periods and can increase crop yields."),
            Question(390, "Cooperative farming involves:", listOf("One farmer", "Group farming", "No farming", "Trade"), 1, cat, Difficulty.HARD, "A farming cooperative is an agricultural cooperative where people pool their resources for farming."),
            Question(391, "Farm finance is:", listOf("Crops", "Money", "Soil", "Water"), 1, cat, Difficulty.HARD, "Agricultural finance is the provision of financial services to farmers and agribusinesses."),
            Question(392, "Agricultural technology is:", listOf("Old methods", "Modern tools", "Trade", "Cooking"), 1, cat, Difficulty.HARD, "Agricultural technology refers to the use of technology in agriculture, horticulture, and aquaculture with the aim of improving yield, efficiency, and profitability."),
            Question(393, "Climate-smart agriculture is:", listOf("Harmful", "Adaptive farming", "Ignored", "Trade"), 1, cat, Difficulty.HARD, "Climate-smart agriculture is an integrated approach to managing landscapes to help adapt agricultural methods, livestock and crops to the ongoing effects of climate change."),
            Question(394, "Soil erosion control prevents:", listOf("Growth", "Soil loss", "Rain", "Trade"), 1, cat, Difficulty.HARD, "Soil conservation is the prevention of soil loss from erosion."),
            Question(395, "Livestock diseases affect:", listOf("Crops", "Animals", "Soil", "Water"), 1, cat, Difficulty.HARD, "Managing livestock diseases is crucial for a healthy and productive farm."),
            Question(396, "Irrigation helps during:", listOf("Rain", "Drought", "Flood", "Wind"), 1, cat, Difficulty.HARD, "Irrigation provides a reliable water source for crops when there is not enough rain."),
            Question(397, "Farm tools include:", listOf("Books", "Hoe", "Clothes", "Phones"), 1, cat, Difficulty.HARD, "The hoe is a fundamental hand tool used in Zambian agriculture for soil preparation and weeding."),
            Question(398, "Agriculture contributes to:", listOf("Culture", "Economy", "Religion", "Politics"), 1, cat, Difficulty.HARD, "Agriculture is a significant contributor to Zambia's GDP and employs a large portion of the population."),
            Question(399, "Farming challenges include:", listOf("Easy work", "Drought", "Rain", "Growth"), 1, cat, Difficulty.HARD, "Drought, pests, and limited access to finance are significant challenges for Zambian farmers."),
            Question(400, "Sustainable farming means:", listOf("Harmful", "Long-term farming", "Ignored", "Trade"), 1, cat, Difficulty.HARD, "Sustainable agriculture is farming in sustainable ways, which means meeting society's present food and textile needs, without compromising the ability of future generations to meet their own needs."),
            Question(401, "Why is agriculture important?", listOf("No reason", "Provides food", "Trade", "Politics"), 1, cat, Difficulty.HARD, "Agriculture is essential for providing food, livelihoods, and raw materials for industry.")
        )
        questions.addAll(agricultureQuestions)
    }


    private fun loadFoodQuestions() {
        val cat = Category.FOOD
        val foodQuestions = listOf(

            // Easy (17)
            Question(402, "What is the staple food in Zambia?", listOf("Rice", "Nshima", "Bread", "Pasta"), 1, cat, Difficulty.EASY, "Nshima is the staple food in Zambia."),
            Question(403, "Nshima is made from:", listOf("Wheat", "Maize flour", "Rice", "Cassava leaves"), 1, cat, Difficulty.EASY, "Nshima is made from maize flour."),
            Question(404, "What is a common relish served with nshima?", listOf("Cake", "Vegetables", "Bread", "Ice cream"), 1, cat, Difficulty.EASY, "Vegetables are commonly served with nshima."),
            Question(405, "Kapenta is a type of:", listOf("Meat", "Small fish", "Vegetable", "Fruit"), 1, cat, Difficulty.EASY, "Kapenta are small dried fish."),
            Question(406, "Ifisashi is made using:", listOf("Milk", "Groundnuts", "Sugar", "Rice"), 1, cat, Difficulty.EASY, "Ifisashi is prepared using groundnuts."),
            Question(407, "Chikanda is also known as:", listOf("Meat", "African polony", "Bread", "Rice"), 1, cat, Difficulty.EASY, "Chikanda is often called African polony."),
            Question(408, "Cassava is a:", listOf("Fruit", "Root crop", "Grain", "Meat"), 1, cat, Difficulty.EASY, "Cassava is a root crop."),
            Question(409, "Sweet potatoes are:", listOf("Meat", "Root vegetables", "Fruits", "Grains"), 1, cat, Difficulty.EASY, "Sweet potatoes are root vegetables."),
            Question(410, "Groundnut sauce provides:", listOf("Vitamins", "Protein", "Water", "Sugar"), 1, cat, Difficulty.EASY, "Groundnuts are rich in protein."),
            Question(411, "Meal preparation involves:", listOf("Eating", "Cooking food", "Selling", "Buying"), 1, cat, Difficulty.EASY, "Meal preparation includes cooking food."),
            Question(412, "Food preservation helps to:", listOf("Spoil food", "Keep food longer", "Waste food", "Burn food"), 1, cat, Difficulty.EASY, "Preservation extends shelf life."),
            Question(413, "Fermentation is used to:", listOf("Dry food", "Change food using microorganisms", "Cook food", "Freeze food"), 1, cat, Difficulty.EASY, "Fermentation uses microorganisms."),
            Question(414, "Traditional drinks include:", listOf("Soda", "Local brews", "Juice", "Milk"), 1, cat, Difficulty.EASY, "Traditional drinks include local brews."),
            Question(415, "Street food is:", listOf("Home food", "Sold in public places", "Expensive food", "Imported food"), 1, cat, Difficulty.EASY, "Street food is sold in public places."),
            Question(416, "Nutrition is:", listOf("Eating anything", "Proper diet", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Nutrition refers to a proper diet."),
            Question(417, "Balanced diet includes:", listOf("One food group", "All nutrients", "Only proteins", "Only carbohydrates"), 1, cat, Difficulty.EASY, "A balanced diet contains all nutrients."),
            Question(418, "Protein helps in:", listOf("Energy only", "Body building", "Digestion only", "Water supply"), 1, cat, Difficulty.EASY, "Protein builds body tissues."),

            // Medium (17)
            Question(419, "Carbohydrates provide:", listOf("Strength", "Energy", "Vitamins", "Minerals"), 1, cat, Difficulty.MEDIUM, "Carbohydrates provide energy."),
            Question(420, "Vitamins help:", listOf("Growth and health", "Energy only", "Water only", "Fat only"), 0, cat, Difficulty.MEDIUM, "Vitamins support growth and health."),
            Question(421, "Food hygiene means:", listOf("Dirty cooking", "Clean food handling", "Fast cooking", "Raw food"), 1, cat, Difficulty.MEDIUM, "Hygiene ensures clean handling of food."),
            Question(422, "Food safety prevents:", listOf("Growth", "Illness", "Cooking", "Trade"), 1, cat, Difficulty.MEDIUM, "Food safety prevents diseases."),
            Question(423, "Boiling is a method of:", listOf("Frying", "Cooking in water", "Baking", "Grilling"), 1, cat, Difficulty.MEDIUM, "Boiling cooks food in water."),
            Question(424, "Frying uses:", listOf("Water", "Oil", "Air", "Soil"), 1, cat, Difficulty.MEDIUM, "Frying uses oil."),
            Question(425, "Roasting is:", listOf("Cooking with heat", "Boiling", "Frying", "Freezing"), 0, cat, Difficulty.MEDIUM, "Roasting uses dry heat."),
            Question(426, "Grilling uses:", listOf("Water", "Direct heat", "Oil", "Soil"), 1, cat, Difficulty.MEDIUM, "Grilling uses direct heat."),
            Question(427, "Food culture refers to:", listOf("Cooking only", "Eating habits", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Food culture includes eating habits."),
            Question(428, "Hospitality in food means:", listOf("Eating alone", "Sharing food", "Selling food", "Buying food"), 1, cat, Difficulty.MEDIUM, "Hospitality involves sharing food."),
            Question(429, "Festive food is:", listOf("Daily food", "Special occasion food", "Street food", "Imported food"), 1, cat, Difficulty.MEDIUM, "Festive food is for special occasions."),
            Question(430, "Maize meal is used for:", listOf("Bread", "Nshima", "Rice", "Pasta"), 1, cat, Difficulty.MEDIUM, "Maize meal is used to make nshima."),
            Question(431, "Food security means:", listOf("No food", "Enough food supply", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Food security ensures availability."),
            Question(432, "Malnutrition is:", listOf("Good diet", "Poor nutrition", "Healthy eating", "Balanced diet"), 1, cat, Difficulty.MEDIUM, "Malnutrition is poor nutrition."),
            Question(433, "Healthy eating means:", listOf("Junk food", "Balanced diet", "Sugar only", "Fat only"), 1, cat, Difficulty.MEDIUM, "Healthy eating is balanced."),
            Question(434, "Food diversity means:", listOf("One food", "Variety of foods", "No food", "Same food"), 1, cat, Difficulty.MEDIUM, "Diversity means variety."),
            Question(435, "Local markets sell:", listOf("Imported food", "Local food", "Only meat", "Only drinks"), 1, cat, Difficulty.MEDIUM, "Markets sell local food."),

            // Hard (16)
            Question(436, "Food pricing depends on:", listOf("Nothing", "Supply and demand", "Weather only", "Culture only"), 1, cat, Difficulty.HARD, "Prices depend on supply and demand."),
            Question(437, "Imported food comes from:", listOf("Local farms", "Other countries", "Villages", "Markets"), 1, cat, Difficulty.HARD, "Imported goods come from abroad."),
            Question(438, "Food industry involves:", listOf("Farming only", "Production and sale", "Cooking only", "Eating only"), 1, cat, Difficulty.HARD, "It includes production and sale."),
            Question(439, "Catering involves:", listOf("Farming", "Preparing food for events", "Trading", "Teaching"), 1, cat, Difficulty.HARD, "Catering prepares food for events."),
            Question(440, "Restaurant culture is:", listOf("Eating at home", "Eating out", "Farming", "Trading"), 1, cat, Difficulty.HARD, "Restaurant culture is eating out."),
            Question(441, "Home cooking is:", listOf("Restaurant food", "Cooking at home", "Street food", "Imported food"), 1, cat, Difficulty.HARD, "Home cooking is preparing food at home."),
            Question(442, "Food traditions are:", listOf("Modern only", "Cultural practices", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Traditions are cultural practices."),
            Question(443, "Regional dishes vary by:", listOf("Weather", "Location", "Trade", "Politics"), 1, cat, Difficulty.HARD, "Food varies by location."),
            Question(444, "Diet change means:", listOf("Same food", "Changing eating habits", "No food", "Trade"), 1, cat, Difficulty.HARD, "Diet change alters eating habits."),
            Question(445, "Fast food is:", listOf("Slow cooking", "Quick meals", "Raw food", "Traditional food"), 1, cat, Difficulty.HARD, "Fast food is quick to prepare."),
            Question(446, "Food preservation methods include:", listOf("Cooking", "Drying", "Eating", "Buying"), 1, cat, Difficulty.HARD, "Drying preserves food."),
            Question(447, "Cooking improves:", listOf("Taste and safety", "Pollution", "Waste", "Trade"), 0, cat, Difficulty.HARD, "Cooking improves taste and safety."),
            Question(448, "Food nutrients are:", listOf("Waste", "Useful substances", "Dirt", "Trade"), 1, cat, Difficulty.HARD, "Nutrients are useful substances."),
            Question(449, "Protein sources include:", listOf("Sugar", "Meat", "Water", "Salt"), 1, cat, Difficulty.HARD, "Meat is a protein source."),
            Question(450, "Balanced diet helps:", listOf("Illness", "Health", "Weakness", "Hunger"), 1, cat, Difficulty.HARD, "Balanced diet supports health."),
            Question(451, "Why is food important?", listOf("No reason", "Sustains life", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Food sustains life.")

        )
        questions.addAll(foodQuestions)
    }


    private fun loadEducationQuestions() {
        val cat = Category.EDUCATION
        val educationQuestions = listOf(

            // Easy (17)
            Question(452, "What is education?", listOf("Farming", "Learning process", "Trading", "Mining"), 1, cat, Difficulty.EASY, "Education is the process of learning."),
            Question(453, "Zambia’s education system is mainly:", listOf("5-3-3-4", "7-5-4", "6-6-4", "8-4-4"), 1, cat, Difficulty.EASY, "Zambia follows the 7-5-4 system."),
            Question(454, "What are primary schools for?", listOf("University learning", "Basic education", "Trade", "Farming"), 1, cat, Difficulty.EASY, "Primary schools provide basic education."),
            Question(455, "Secondary education follows:", listOf("University", "Primary", "Nursery", "College only"), 1, cat, Difficulty.EASY, "Secondary education comes after primary."),
            Question(456, "Universities provide:", listOf("Basic education", "Higher education", "Farming skills", "Trade only"), 1, cat, Difficulty.EASY, "Universities offer higher education."),
            Question(457, "Literacy means:", listOf("Farming", "Ability to read and write", "Trading", "Cooking"), 1, cat, Difficulty.EASY, "Literacy is the ability to read and write."),
            Question(458, "Curriculum is:", listOf("School building", "Study program", "Exam paper", "Teacher"), 1, cat, Difficulty.EASY, "Curriculum is the study program."),
            Question(459, "ECZ stands for:", listOf("Education Council of Zambia", "Examination Council of Zambia", "Education Class Zone", "Exam Center Zambia"), 1, cat, Difficulty.EASY, "ECZ is the Examination Council of Zambia."),
            Question(460, "Examinations are used to:", listOf("Punish students", "Assess knowledge", "Stop learning", "Trade results"), 1, cat, Difficulty.EASY, "Exams assess knowledge."),
            Question(461, "Technical education focuses on:", listOf("Theory only", "Practical skills", "Politics", "Farming only"), 1, cat, Difficulty.EASY, "Technical education builds practical skills."),
            Question(462, "Vocational training teaches:", listOf("Academic theory only", "Job skills", "Politics", "Religion"), 1, cat, Difficulty.EASY, "Vocational training focuses on job skills."),
            Question(463, "E-learning uses:", listOf("Chalk only", "Technology", "Farming tools", "Books only"), 1, cat, Difficulty.EASY, "E-learning uses technology."),
            Question(464, "ICT in education means:", listOf("Cooking tools", "Technology in learning", "Farming", "Politics"), 1, cat, Difficulty.EASY, "ICT integrates technology in education."),
            Question(465, "Dropout rate refers to:", listOf("Passing students", "Leaving school early", "Graduating", "Teaching"), 1, cat, Difficulty.EASY, "Dropout means leaving school early."),
            Question(466, "Gender equality means:", listOf("Men only", "Equal rights", "Women only", "Children only"), 1, cat, Difficulty.EASY, "Gender equality means equal rights."),
            Question(467, "Free education policy means:", listOf("Paid school", "No school fees", "Private school", "Church school"), 1, cat, Difficulty.EASY, "Free education removes fees."),
            Question(468, "Teacher training prepares:", listOf("Farmers", "Teachers", "Traders", "Doctors only"), 1, cat, Difficulty.EASY, "Teacher training prepares educators."),

            // Medium
            Question(469, "School infrastructure includes:", listOf("Roads", "Classrooms", "Farms", "Rivers"), 1, cat, Difficulty.MEDIUM, "Infrastructure includes classrooms."),
            Question(470, "Academic success means:", listOf("Failure", "Good performance", "Dropout", "Absence"), 1, cat, Difficulty.MEDIUM, "Success means good performance."),
            Question(471, "Research is:", listOf("Guessing", "Systematic study", "Trading", "Cooking"), 1, cat, Difficulty.MEDIUM, "Research is systematic study."),
            Question(472, "Digital literacy is:", listOf("Farming skills", "Computer skills", "Driving", "Cooking"), 1, cat, Difficulty.MEDIUM, "Digital literacy involves computer skills."),
            Question(473, "Life skills include:", listOf("Exam writing only", "Problem-solving", "Farming", "Trading"), 1, cat, Difficulty.MEDIUM, "Life skills include problem-solving."),
            Question(474, "Social inequality means:", listOf("Equal society", "Unequal society", "Farming", "Education only"), 1, cat, Difficulty.MEDIUM, "Inequality means unequal conditions."),
            Question(475, "Poverty means:", listOf("Wealth", "Lack of resources", "Trade", "Education"), 1, cat, Difficulty.MEDIUM, "Poverty is lack of resources."),
            Question(476, "Urbanization is:", listOf("Moving to villages", "Growth of cities", "Farming", "Trading"), 1, cat, Difficulty.MEDIUM, "Urbanization is city growth."),
            Question(477, "Rural life refers to:", listOf("City life", "Village life", "Industry", "Trade"), 1, cat, Difficulty.MEDIUM, "Rural life is village life."),
            Question(478, "Employment means:", listOf("No job", "Having a job", "Farming", "Studying"), 1, cat, Difficulty.MEDIUM, "Employment means having a job."),
            Question(479, "Unemployment means:", listOf("Working", "No jobs", "Studying", "Trading"), 1, cat, Difficulty.MEDIUM, "Unemployment is lack of jobs."),
            Question(480, "Youth empowerment is:", listOf("Ignoring youth", "Supporting young people", "Farming", "Trading"), 1, cat, Difficulty.MEDIUM, "Empowerment supports youth."),
            Question(481, "Community development improves:", listOf("Individuals only", "Society", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Development improves society."),
            Question(482, "Public health deals with:", listOf("Animals", "Health of population", "Trade", "Politics"), 1, cat, Difficulty.MEDIUM, "Public health focuses on populations."),
            Question(483, "HIV/AIDS awareness promotes:", listOf("Ignorance", "Prevention", "Farming", "Trade"), 1, cat, Difficulty.MEDIUM, "Awareness promotes prevention."),
            Question(484, "Sanitation means:", listOf("Dirty environment", "Clean environment", "Trade", "Farming"), 1, cat, Difficulty.MEDIUM, "Sanitation ensures cleanliness."),
            Question(485, "Social services include:", listOf("Farming", "Welfare support", "Trade", "Mining"), 1, cat, Difficulty.MEDIUM, "Social services provide support."),

            // Hard
            Question(486, "Family structure refers to:", listOf("Buildings", "Family system", "Trade", "Politics"), 1, cat, Difficulty.HARD, "Family structure is the family system."),
            Question(487, "Gender roles are:", listOf("Random tasks", "Social expectations", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Gender roles are social expectations."),
            Question(488, "Social change means:", listOf("No change", "Change in society", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Social change alters society."),
            Question(489, "Law and order ensures:", listOf("Chaos", "Peace", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Law ensures peace."),
            Question(490, "Crime is:", listOf("Legal action", "Illegal activity", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Crime is illegal activity."),
            Question(491, "Rehabilitation helps:", listOf("Criminals improve", "Increase crime", "Trade", "Farming"), 0, cat, Difficulty.HARD, "Rehabilitation helps reform."),
            Question(492, "Civic education teaches:", listOf("Cooking", "Citizenship rights", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Civic education teaches rights."),
            Question(493, "National development means:", listOf("Decline", "Growth of country", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Development is growth."),
            Question(494, "Innovation in education means:", listOf("Old methods", "New ideas", "Ignoring school", "Farming"), 1, cat, Difficulty.HARD, "Innovation introduces new ideas."),
            Question(495, "School attendance means:", listOf("Skipping", "Going to school", "Trading", "Farming"), 1, cat, Difficulty.HARD, "Attendance means going to school."),
            Question(496, "Academic performance is measured by:", listOf("Age", "Exams", "Farming", "Trade"), 1, cat, Difficulty.HARD, "Performance is measured by exams."),
            Question(497, "Education challenges include:", listOf("Too many schools", "Lack of resources", "Too much learning", "No students"), 1, cat, Difficulty.HARD, "Challenges include lack of resources."),
            Question(498, "Society refers to:", listOf("Individual", "Group of people", "Farm", "Trade"), 1, cat, Difficulty.HARD, "Society is a group of people."),
            Question(499, "Social responsibility means:", listOf("Ignoring others", "Helping society", "Farming", "Trading"), 1, cat, Difficulty.HARD, "Responsibility involves helping society."),
            Question(500, "Education improves:", listOf("Illiteracy", "Knowledge", "Poverty only", "Farming"), 1, cat, Difficulty.HARD, "Education improves knowledge."),
            Question(501, "Why is education important?", listOf("No reason", "Development and knowledge", "Trade", "Farming"), 1, cat, Difficulty.HARD, "Education drives development and knowledge.")

        )
        questions.addAll(educationQuestions)
    }
}
