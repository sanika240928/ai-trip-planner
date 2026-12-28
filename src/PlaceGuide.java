import java.util.HashMap;

/**
 * PlaceGuide
 *
 * Holds REAL, named tourist places (with their location/area) for each
 * destination. Places are stored in visiting order, 3 places per day:
 *
 *      1st place of the day = Morning
 *      2nd place of the day = Afternoon
 *      3rd place of the day = Evening
 *
 * Every entry has the format  "Place name|Location / area".
 *
 * To add or change a place, just edit the list for that destination.
 * To add a new destination, add one more  put(...)  line.
 */
public class PlaceGuide
{
    private HashMap<String, String[]> guide;

    public PlaceGuide()
    {
        guide = new HashMap<String, String[]>();

        // ==========================================
        // MAHARASHTRA
        // ==========================================

        put("Mumbai",
            // Day 1
            "Gateway of India|Apollo Bunder, Colaba",
            "CSMT (Chhatrapati Shivaji Maharaj Terminus)|Fort",
            "Marine Drive and Girgaon Chowpatty|Nariman Point to Girgaon",
            // Day 2
            "Haji Ali Dargah|Worli Bay",
            "Siddhivinayak Temple|Prabhadevi",
            "Juhu Beach|Juhu",
            // Day 3
            "Elephanta Caves|Elephanta Island (ferry from Gateway of India)",
            "Dr. Bhau Daji Lad Museum|Byculla",
            "Colaba Causeway Market|Colaba",
            // Day 4
            "Kanheri Caves, Sanjay Gandhi National Park|Borivali East",
            "Bandra Fort|Bandra West",
            "Bandstand Promenade|Bandra West");

        put("Pune",
            "Shaniwar Wada|Kasba Peth, Old Pune",
            "Dagdusheth Halwai Ganpati Temple|Budhwar Peth",
            "Laxmi Road and Tulshi Baug Market|Peth area",
            "Aga Khan Palace|Yerawada",
            "Raja Dinkar Kelkar Museum|Shukrawar Peth",
            "Koregaon Park cafes and Osho Garden|Koregaon Park",
            "Sinhagad Fort|Sinhagad, about 25 km from Pune",
            "Parvati Hill and Temple|Parvati",
            "Khadakwasla Dam|Khadakwasla");

        put("Lonavala",
            "Bhushi Dam|Bhushi Lake, Lonavala",
            "Karla Caves|Karla, near Lonavala",
            "Tiger Point|Lonavala hills",
            "Lohagad Fort|Near Malavli",
            "Bhaja Caves|Near Malavli",
            "Lonavala Market (chikki shopping)|Main Market, Lonavala");

        put("Mahabaleshwar",
            "Venna Lake|Mahabaleshwar",
            "Mapro Garden|Mahabaleshwar-Panchgani road",
            "Bombay Point (Sunset Point)|Mahabaleshwar",
            "Arthur's Seat|Mahabaleshwar",
            "Pratapgad Fort|About 24 km from Mahabaleshwar",
            "Mahabaleshwar Market|Main Market");

        put("Nashik",
            "Trimbakeshwar Jyotirlinga Temple|Trimbak, about 28 km from Nashik",
            "Kalaram Temple|Panchavati",
            "Ramkund and Godavari Ghat|Panchavati",
            "Pandavleni Caves|Trirashmi Hills",
            "Someshwar Temple and Waterfall|Gangapur Road",
            "Sula Vineyards|Gangapur");

        put("Shirdi",
            "Sai Baba Samadhi Mandir|Shirdi",
            "Dwarkamai Masjid|Shirdi",
            "Chavadi and Gurusthan|Shirdi",
            "Shani Shingnapur Temple|About 70 km from Shirdi",
            "Lendi Baug|Shirdi",
            "Sai Heritage Village|Shirdi");

        put("Pandharpur",
            "Vitthal-Rukmini Temple|Pandharpur",
            "Chandrabhaga River Ghat|Chandrabhaga River",
            "Pundalik Temple|Chandrabhaga riverbank",
            "Vishnupad Temple|Chandrabhaga riverbank",
            "Kaikadi Maharaj Math|Pandharpur",
            "Gopalpur Temple|Gopalpur, near Pandharpur");

        put("Aurangabad",
            "Bibi Ka Maqbara|Begumpura",
            "Panchakki|Near Bibi Ka Maqbara",
            "Aurangabad Caves|Hill north of the city",
            "Daulatabad Fort|About 15 km from Aurangabad",
            "Ellora Caves|Verul, about 30 km from Aurangabad",
            "Grishneshwar Jyotirlinga Temple|Verul");

        put("Ajanta Caves",
            "Cave 1 (Bodhisattva wall paintings)|Ajanta Caves complex",
            "Caves 16 and 17|Ajanta Caves complex",
            "Ajanta View Point|Across the Waghora gorge");

        put("Ellora Caves",
            "Kailasa Temple (Cave 16)|Verul",
            "Buddhist Caves 1 to 12|Verul",
            "Grishneshwar Jyotirlinga Temple|Verul",
            "Daulatabad Fort|About 13 km from Ellora",
            "Bibi Ka Maqbara|Aurangabad",
            "Panchakki|Aurangabad");

        put("Alibaug",
            "Kolaba Fort|Alibaug beach",
            "Alibaug Beach|Alibaug",
            "Varsoli Beach|Varsoli",
            "Kashid Beach|Kashid",
            "Murud-Janjira Fort (boat ride)|Murud",
            "Nagaon Beach|Nagaon");

        put("Tadoba",
            "Jeep Safari, Moharli Gate|Moharli",
            "Tadoba Lake|Tadoba core area",
            "Irai Dam|Near Chandrapur",
            "Jeep Safari, Kolara Gate|Kolara",
            "Telia Lake|Tadoba",
            "Moharli Village walk|Moharli");

        put("Kolhapur",
            "Mahalakshmi (Ambabai) Temple|Bhawani Mandap",
            "New Palace (Shahu Museum)|Kolhapur",
            "Rankala Lake|Rankala",
            "Panhala Fort|About 20 km from Kolhapur",
            "Jyotiba Temple|Wadi Ratnagiri, about 18 km",
            "Kolhapuri Chappal shopping|Mahadwar Road");

        put("Bhimashankar",
            "Bhimashankar Jyotirlinga Temple|Bhimashankar",
            "Bhimashankar Wildlife Sanctuary trek|Bhimashankar",
            "Nagphani Point|Bhimashankar",
            "Gupt Bhimashankar|Bhimashankar",
            "Hanuman Lake|Bhimashankar",
            "Kamalaja Mata Temple|Bhimashankar");

        // ==========================================
        // GOA
        // ==========================================

        put("Goa",
            "Basilica of Bom Jesus|Old Goa",
            "Se Cathedral|Old Goa",
            "Fontainhas Latin Quarter|Panaji",
            "Fort Aguada|Candolim",
            "Calangute Beach|Calangute",
            "Baga Beach|Baga",
            "Dudhsagar Waterfalls|Mollem",
            "Spice Plantation|Ponda",
            "Anjuna Beach (Wednesday flea market)|Anjuna",
            "Chapora Fort|Chapora",
            "Vagator Beach|Vagator",
            "Mandovi River Cruise|Panaji");

        // ==========================================
        // GUJARAT
        // ==========================================

        put("Ahmedabad",
            "Sabarmati Ashram|Sabarmati",
            "Adalaj Stepwell|Adalaj",
            "Kankaria Lake|Kankaria",
            "Sidi Saiyyed Mosque|Lal Darwaza",
            "Jama Masjid|Manek Chowk",
            "Manek Chowk night food market|Old City");

        put("Dwarka",
            "Dwarkadhish Temple|Dwarka",
            "Gomti Ghat|Dwarka",
            "Dwarka Beach|Dwarka",
            "Bet Dwarka (boat from Okha)|Bet Dwarka",
            "Nageshwar Jyotirlinga|About 17 km from Dwarka",
            "Rukmini Devi Temple|Dwarka");

        put("Somnath",
            "Somnath Temple|Somnath",
            "Triveni Sangam|Somnath",
            "Somnath Beach and Light and Sound Show|Somnath",
            "Bhalka Tirth|Bhalka",
            "Prabhas Patan Museum|Somnath",
            "Veraval Port|Veraval");

        put("Rann of Kutch",
            "Aina Mahal|Bhuj",
            "Prag Mahal|Bhuj",
            "Kalo Dungar (Black Hill)|Kutch",
            "Dhordo Tent City|Dhordo",
            "Great Rann (White Desert)|Dhordo",
            "White Rann sunset|Dhordo");

        put("Gir",
            "Gir Jungle Safari|Sasan Gir",
            "Devaliya Safari Park|Sasan Gir",
            "Kankai Mata Temple|Inside Gir forest",
            "Kamleshwar Dam|Gir",
            "Tulsishyam Temple|Gir",
            "Sasan Gir village walk|Sasan Gir");

        // ==========================================
        // RAJASTHAN
        // ==========================================

        put("Jaipur",
            "Amber Fort|Amer",
            "City Palace|Old Jaipur",
            "Hawa Mahal and Johari Bazaar|Pink City",
            "Jantar Mantar|Old City",
            "Nahargarh Fort|Aravalli hills",
            "Jal Mahal|Man Sagar Lake",
            "Albert Hall Museum|Ram Niwas Garden",
            "Birla Mandir|Moti Dungri",
            "Chokhi Dhani|Tonk Road");

        put("Udaipur",
            "City Palace|Lake Pichola",
            "Jagdish Temple|Old City",
            "Lake Pichola boat ride|Lake Pichola",
            "Saheliyon Ki Bari|Fatehpura",
            "Fateh Sagar Lake|Fatehpura",
            "Sajjangarh (Monsoon Palace) sunset|Sajjangarh");

        put("Jodhpur",
            "Mehrangarh Fort|Mehrangarh",
            "Jaswant Thada|Near Mehrangarh",
            "Clock Tower and Sardar Market|Old City",
            "Umaid Bhawan Palace Museum|Chittar Hill",
            "Mandore Gardens|Mandore",
            "Toorji Ka Jhalra Stepwell|Old City");

        put("Jaisalmer",
            "Jaisalmer Fort|Old City",
            "Patwon Ki Haveli|Near the Fort",
            "Gadisar Lake|Gadisar",
            "Bada Bagh|Jaisalmer",
            "Kuldhara Village|About 18 km from Jaisalmer",
            "Sam Sand Dunes (camel ride and sunset)|About 42 km from Jaisalmer");

        put("Pushkar",
            "Brahma Temple|Pushkar",
            "Pushkar Lake and Ghats|Pushkar",
            "Savitri Mata Temple (sunset view)|Ratnagiri Hill",
            "Rangji Temple|Pushkar",
            "Pushkar Bazaar|Main Bazaar",
            "Pushkar Lake sunset aarti|Gau Ghat");

        put("Mount Abu",
            "Dilwara Jain Temples|Dilwara",
            "Nakki Lake|Mount Abu",
            "Sunset Point|Mount Abu",
            "Guru Shikhar|Mount Abu",
            "Achalgarh Fort|Achalgarh",
            "Toad Rock|Near Nakki Lake");

        // ==========================================
        // DELHI / UTTAR PRADESH
        // ==========================================

        put("New Delhi",
            "India Gate|Kartavya Path",
            "Humayun's Tomb|Nizamuddin",
            "Lotus Temple|Kalkaji",
            "Red Fort|Old Delhi",
            "Jama Masjid|Old Delhi",
            "Chandni Chowk food walk|Old Delhi",
            "Qutub Minar|Mehrauli",
            "Akshardham Temple|Noida Mor",
            "Connaught Place|Central Delhi",
            "Lodhi Garden|Lodhi Road",
            "National Museum|Janpath",
            "Dilli Haat|INA");

        put("Agra",
            "Taj Mahal (sunrise)|Taj Ganj",
            "Agra Fort|Agra",
            "Mehtab Bagh|Across the Yamuna, opposite Taj Mahal",
            "Fatehpur Sikri|About 40 km from Agra",
            "Itmad-ud-Daulah's Tomb|Agra",
            "Kinari Bazaar|Near Jama Masjid, Agra");

        put("Varanasi",
            "Kashi Vishwanath Temple|Vishwanath Gali, Godowlia",
            "Dashashwamedh Ghat|Godowlia",
            "Ganga Aarti|Dashashwamedh Ghat",
            "Sunrise boat ride|Assi Ghat to Manikarnika Ghat",
            "Sarnath|About 10 km from Varanasi",
            "Assi Ghat evening|Assi",
            "Vishwanath Temple, BHU|Banaras Hindu University",
            "Sankat Mochan Hanuman Temple|Near Assi",
            "Ramnagar Fort|Ramnagar, across the Ganga");

        put("Ayodhya",
            "Ram Janmabhoomi Mandir|Ayodhya",
            "Hanuman Garhi|Ayodhya",
            "Saryu Ghat aarti|Ram Ki Paidi",
            "Kanak Bhawan|Ayodhya",
            "Nageshwarnath Temple|Ayodhya",
            "Guptar Ghat|About 9 km from Ayodhya");

        put("Mathura",
            "Krishna Janmabhoomi|Mathura",
            "Dwarkadhish Temple|Mathura",
            "Vishram Ghat aarti|Yamuna, Mathura",
            "Govardhan Hill (Parikrama)|Govardhan, about 22 km",
            "Radha Kund|Near Govardhan",
            "Kusum Sarovar|Near Govardhan");

        put("Vrindavan",
            "Banke Bihari Temple|Vrindavan",
            "ISKCON Temple (Krishna Balaram Mandir)|Raman Reti",
            "Prem Mandir (evening light show)|Vrindavan",
            "Nidhivan|Vrindavan",
            "Radha Raman Temple|Vrindavan",
            "Seva Kunj|Vrindavan");

        put("Prayagraj",
            "Triveni Sangam|Arail / Sangam",
            "Allahabad Fort|Sangam",
            "Bade Hanuman Temple|Near Sangam",
            "Anand Bhawan|Civil Lines",
            "Khusro Bagh|Khusro Bagh",
            "Allahabad Museum|Chandrashekhar Azad Park");

        // ==========================================
        // UTTARAKHAND
        // ==========================================

        put("Rishikesh",
            "Triveni Ghat|Rishikesh",
            "Lakshman Jhula|Tapovan",
            "Ganga Aarti|Triveni Ghat",
            "Neelkanth Mahadev Temple|About 32 km from Rishikesh",
            "River Rafting|Shivpuri",
            "Ram Jhula|Sivananda Nagar",
            "Beatles Ashram (Chaurasi Kutia)|Muni Ki Reti",
            "Neer Garh Waterfall|Rishikesh",
            "Parmarth Niketan Ganga Aarti|Muni Ki Reti");

        put("Haridwar",
            "Mansa Devi Temple|Bilwa Parvat",
            "Chandi Devi Temple|Neel Parvat",
            "Har Ki Pauri Ganga Aarti|Har Ki Pauri",
            "Daksha Mahadev Temple|Kankhal",
            "Maya Devi Temple|Haridwar",
            "Bharat Mata Mandir|Haridwar");

        put("Nainital",
            "Naini Lake boating|Mallital / Tallital",
            "Naina Devi Temple|Mallital",
            "Mall Road|Nainital",
            "Snow View Point|Nainital",
            "Tiffin Top|Nainital",
            "Bhimtal Lake|Bhimtal");

        put("Mussoorie",
            "Kempty Falls|About 15 km from Mussoorie",
            "Gun Hill|Mall Road",
            "Mall Road|Mussoorie",
            "Camel's Back Road|Mussoorie",
            "Lal Tibba|Landour",
            "Company Garden|Mussoorie");

        put("Kedarnath",
            "Trek from Gaurikund|Gaurikund",
            "Kedarnath Temple darshan|Kedarnath",
            "Bhairavnath Temple|Kedarnath",
            "Chorabari Tal (Gandhi Sarovar)|About 3 km from Kedarnath",
            "Shankaracharya Samadhi|Behind Kedarnath Temple",
            "Tapt Kund|Gaurikund");

        put("Badrinath",
            "Badrinath Temple|Badrinath",
            "Tapt Kund|Badrinath",
            "Mana Village|About 3 km from Badrinath",
            "Vasudhara Falls|About 9 km from Badrinath",
            "Charan Paduka|Badrinath",
            "Bheem Pul|Mana");

        // ==========================================
        // HIMACHAL PRADESH
        // ==========================================

        put("Manali",
            "Hadimba Devi Temple|Old Manali road",
            "Manu Temple|Old Manali",
            "Mall Road|Manali",
            "Solang Valley|About 13 km from Manali",
            "Atal Tunnel and Sissu|Rohtang side",
            "Vashisht Hot Springs|Vashisht",
            "Rohtang Pass (permit required, seasonal)|About 51 km from Manali",
            "Jogini Waterfall|Vashisht",
            "Old Manali cafes|Old Manali");

        put("Shimla",
            "Jakhu Temple|Jakhu Hill",
            "The Ridge and Christ Church|The Ridge",
            "Mall Road|Shimla",
            "Kufri|About 16 km from Shimla",
            "Viceregal Lodge (Rashtrapati Niwas)|Observatory Hill",
            "Lakkar Bazaar|Shimla");

        put("Dharamshala",
            "Tsuglagkhang Complex (Dalai Lama Temple)|McLeod Ganj",
            "Namgyal Monastery|McLeod Ganj",
            "Bhagsu Waterfall|Bhagsu",
            "Triund Trek|McLeod Ganj",
            "HPCA Cricket Stadium|Dharamshala",
            "Dal Lake|Tota Rani, near McLeod Ganj");

        put("Kasol",
            "Parvati River Walk|Kasol",
            "Manikaran Sahib Gurudwara|Manikaran, about 4 km",
            "Kasol Market|Kasol",
            "Chalal Village Trek|Chalal",
            "Tosh Village|Tosh",
            "Riverside cafes|Kasol");

        // ==========================================
        // JAMMU AND KASHMIR / PUNJAB
        // ==========================================

        put("Srinagar",
            "Dal Lake Shikara ride|Dal Lake",
            "Mughal Gardens (Shalimar Bagh and Nishat Bagh)|Dal Lake",
            "Lal Chowk|Srinagar",
            "Shankaracharya Temple|Zabarwan Hills",
            "Hazratbal Shrine|Hazratbal",
            "Nigeen Lake sunset|Nigeen Lake",
            "Pari Mahal|Zabarwan Hills",
            "Tulip Garden (seasonal, March-April)|Zabarwan foothills",
            "Jamia Masjid|Old City");

        put("Gulmarg",
            "Gulmarg Gondola Phase 1|Gulmarg",
            "Gulmarg Gondola Phase 2 (Apharwat Peak)|Apharwat",
            "Maharani Temple|Gulmarg",
            "Alpather Lake|Gulmarg",
            "Gulmarg Golf Course|Gulmarg",
            "Strawberry Valley|Gulmarg");

        put("Pahalgam",
            "Betaab Valley|Pahalgam",
            "Aru Valley|About 12 km from Pahalgam",
            "Lidder River Walk|Pahalgam",
            "Chandanwari|About 16 km from Pahalgam",
            "Pahalgam Golf Course|Pahalgam",
            "Pahalgam Market|Pahalgam");

        put("Amritsar",
            "Golden Temple (Harmandir Sahib)|Amritsar",
            "Jallianwala Bagh|Near Golden Temple",
            "Partition Museum|Town Hall",
            "Durgiana Temple|Amritsar",
            "Gobindgarh Fort|Amritsar",
            "Wagah Border Beating Retreat Ceremony|Attari-Wagah, about 30 km");

        // ==========================================
        // EAST INDIA
        // ==========================================

        put("Kolkata",
            "Victoria Memorial|Maidan",
            "St. Paul's Cathedral|Maidan",
            "Princep Ghat|Strand Road",
            "Howrah Bridge and Flower Market|Howrah",
            "Dakshineswar Kali Temple|Dakshineswar",
            "Belur Math|Howrah",
            "Indian Museum|Park Street area",
            "College Street Boi Para (book market)|College Street",
            "Park Street food walk|Park Street");

        put("Darjeeling",
            "Tiger Hill sunrise|Ghum",
            "Batasia Loop and War Memorial|Ghum",
            "Chowrasta and Mall Road|Darjeeling",
            "Happy Valley Tea Estate|Darjeeling",
            "Darjeeling Himalayan Railway Joy Ride|Darjeeling Station",
            "Japanese Peace Pagoda|Jalapahar");

        put("Puri",
            "Jagannath Temple|Puri",
            "Gundicha Temple|Puri",
            "Puri Beach|Swargadwar",
            "Konark Sun Temple|About 35 km from Puri",
            "Chandrabhaga Beach|Konark",
            "Swargadwar Beach sunset|Puri");

        put("Konark",
            "Konark Sun Temple|Konark",
            "Konark Archaeological Museum|Konark",
            "Chandrabhaga Beach|Konark",
            "Ramachandi Temple|Konark",
            "Astaranga Beach|Astaranga",
            "Konark village walk|Konark");

        // ==========================================
        // MADHYA PRADESH
        // ==========================================

        put("Khajuraho",
            "Western Group of Temples|Khajuraho",
            "Khajuraho Archaeological Museum|Khajuraho",
            "Light and Sound Show|Western Group, Khajuraho",
            "Eastern Group (Jain Temples)|Khajuraho",
            "Raneh Falls|About 20 km from Khajuraho",
            "Pandav Falls|Near Panna National Park");

        put("Pachmarhi",
            "Pandav Caves|Pachmarhi",
            "Bee Falls|Pachmarhi",
            "Dhoopgarh Sunset Point|Dhoopgarh",
            "Jata Shankar Cave|Pachmarhi",
            "Handi Khoh|Pachmarhi",
            "Pachmarhi Lake|Pachmarhi");

        put("Ujjain",
            "Mahakaleshwar Jyotirlinga Temple|Ujjain",
            "Harsiddhi Temple|Ujjain",
            "Ram Ghat Shipra Aarti|Shipra River",
            "Kal Bhairav Temple|Bhairavgarh",
            "Sandipani Ashram|Ujjain",
            "Mangalnath Temple|Ujjain");

        // ==========================================
        // SOUTH INDIA
        // ==========================================

        put("Hampi",
            "Virupaksha Temple|Hampi Bazaar",
            "Vittala Temple and Stone Chariot|Vittala Temple Complex",
            "Hemakuta Hill sunset|Hampi",
            "Matanga Hill sunrise|Hampi",
            "Royal Enclosure, Lotus Mahal and Elephant Stables|Royal Centre",
            "Tungabhadra River coracle ride|Near Vittala Temple",
            "Anjanadri Hill (Hanuman Temple)|Anegundi",
            "Pampa Sarovar|Anegundi",
            "Sanapur Lake|Sanapur");

        put("Mysore",
            "Mysore Palace|Sayyaji Rao Road",
            "Chamundi Hills and Temple|Chamundi Hill",
            "Brindavan Gardens Musical Fountain|KRS Dam, about 19 km",
            "St. Philomena's Church|Lashkar Mohalla",
            "Mysore Zoo|Indira Nagar",
            "Devaraja Market|Mysore");

        put("Coorg",
            "Abbey Falls|Madikeri",
            "Raja's Seat|Madikeri",
            "Madikeri Fort|Madikeri",
            "Dubare Elephant Camp|Kushalnagar",
            "Namdroling Monastery (Golden Temple)|Bylakuppe",
            "Harangi Dam|Harangi, near Kushalnagar");

        put("Gokarna",
            "Mahabaleshwar Temple|Gokarna",
            "Om Beach|Gokarna",
            "Kudle Beach sunset|Kudle",
            "Half Moon Beach|Gokarna",
            "Paradise Beach|Gokarna",
            "Gokarna Main Beach|Gokarna");

        put("Munnar",
            "Tea Gardens and Tea Museum|Nallathanni",
            "Mattupetty Dam|Mattupetty",
            "Echo Point|Mattupetty",
            "Eravikulam National Park|Rajamalai",
            "Attukal Waterfalls|Attukal",
            "Top Station viewpoint|Top Station");

        put("Alleppey",
            "Backwater Houseboat Cruise|Punnamada",
            "Vembanad Lake|Kuttanad",
            "Alappuzha Beach and Lighthouse|Alappuzha",
            "Marari Beach|Mararikulam",
            "Krishnapuram Palace|Kayamkulam",
            "Pathiramanal Island (boat trip)|Vembanad Lake");

        put("Kochi",
            "Chinese Fishing Nets|Fort Kochi",
            "Mattancherry Palace|Mattancherry",
            "Kathakali performance|Fort Kochi",
            "Jew Town and Paradesi Synagogue|Mattancherry",
            "Marine Drive|Ernakulam",
            "Cherai Beach|Vypin Island");

        put("Chennai",
            "Marina Beach|Marina",
            "Fort St. George Museum|Fort St. George",
            "Kapaleeshwarar Temple|Mylapore",
            "San Thome Basilica|Mylapore",
            "Government Museum|Egmore",
            "Elliot's Beach|Besant Nagar");

        put("Madurai",
            "Meenakshi Amman Temple|Madurai",
            "Thirumalai Nayakkar Mahal|Madurai",
            "Meenakshi Temple evening ceremony|Madurai",
            "Gandhi Memorial Museum|Tamukkam",
            "Alagar Kovil|Alagarkovil",
            "Vandiyur Mariamman Teppakulam|Vandiyur");

        put("Rameswaram",
            "Ramanathaswamy Temple|Rameswaram",
            "Agni Theertham|Rameswaram",
            "Dhanushkodi Beach|About 20 km from Rameswaram",
            "Pamban Bridge|Pamban",
            "Dr. APJ Abdul Kalam Memorial|Pamban",
            "Gandamadana Parvatham|Rameswaram");

        put("Ooty",
            "Government Botanical Gardens|Ooty",
            "Ooty Lake|Ooty",
            "Doddabetta Peak|Doddabetta",
            "Nilgiri Mountain Railway|Ooty Station",
            "Pykara Lake and Falls|Pykara",
            "Rose Garden|Ooty");

        put("Kanyakumari",
            "Sunrise View Point|Kanyakumari",
            "Vivekananda Rock Memorial|Island off Kanyakumari",
            "Thiruvalluvar Statue|Island off Kanyakumari",
            "Kumari Amman Temple|Kanyakumari",
            "Padmanabhapuram Palace|Thuckalay, about 35 km",
            "Sunset View Point|Kanyakumari");

        put("Tirupati",
            "Tirumala Venkateswara Temple|Tirumala",
            "Akasa Ganga|Tirumala",
            "Silathoranam|Tirumala",
            "Sri Padmavathi Ammavari Temple|Tiruchanur",
            "Kapila Theertham|Tirupati",
            "Govindaraja Swamy Temple|Tirupati");

        put("Visakhapatnam",
            "Kailasagiri|Kailasagiri Hill",
            "Submarine Museum (INS Kurusura)|RK Beach",
            "RK Beach|Ramakrishna Beach",
            "Simhachalam Temple|Simhachalam",
            "Rushikonda Beach|Rushikonda",
            "Yarada Beach|Yarada",
            "Borra Caves|Ananthagiri, about 90 km",
            "Araku Valley Coffee Plantations|Araku",
            "Padmapuram Gardens|Araku");

        put("Hyderabad",
            "Charminar|Old City",
            "Chowmahalla Palace|Khilwat",
            "Laad Bazaar|Near Charminar",
            "Golconda Fort|Golconda",
            "Salar Jung Museum|Darulshifa",
            "Hussain Sagar Lake and Buddha Statue|Tank Bund",
            "Qutb Shahi Tombs|Ibrahim Bagh",
            "Ramoji Film City|Abdullapurmet",
            "Shilparamam|Madhapur");

        // ==========================================
        // NORTH EAST
        // ==========================================

        put("Kaziranga",
            "Elephant Safari, Central Range|Kohora",
            "Jeep Safari, Western Range|Bagori",
            "Kaziranga Orchid and Biodiversity Park|Kaziranga",
            "Jeep Safari, Eastern Range|Agoratoli",
            "Kakochang Waterfall|Bokakhat",
            "Tea Garden walk|Near Kohora");

        put("Guwahati",
            "Kamakhya Temple|Nilachal Hill",
            "Umananda Temple|Peacock Island",
            "Brahmaputra Sunset Cruise|Guwahati",
            "Assam State Museum|Guwahati",
            "Basistha Temple|Basistha",
            "Fancy Bazaar|Guwahati");

        put("Gangtok",
            "Tsomgo (Changu) Lake (permit required)|About 38 km from Gangtok",
            "Baba Mandir|Nathula road",
            "MG Marg|Gangtok",
            "Rumtek Monastery|Rumtek",
            "Enchey Monastery|Gangtok",
            "Hanuman Tok|Gangtok");

        // ==========================================
        // BIHAR / JHARKHAND / CHHATTISGARH
        // ==========================================

        put("Bodh Gaya",
            "Mahabodhi Temple|Bodh Gaya",
            "Great Buddha Statue|Bodh Gaya",
            "Evening meditation at Mahabodhi Temple|Bodh Gaya",
            "Dungeshwari Cave Temples|Mahakala",
            "Sujata Kuti|Bakraur",
            "Thai Monastery|Bodh Gaya");

        put("Rajgir",
            "Vishwa Shanti Stupa (ropeway)|Ratnagiri Hill",
            "Brahma Kund Hot Springs|Rajgir",
            "Griddhakuta Hill|Rajgir",
            "Nalanda University Ruins|Nalanda, about 12 km",
            "Nalanda Archaeological Museum|Nalanda",
            "Pawapuri Jal Mandir|Pawapuri");

        put("Deoghar",
            "Baidyanath Jyotirlinga Temple|Deoghar",
            "Basukinath Temple|Dumka, about 43 km",
            "Naulakha Mandir|Deoghar",
            "Trikut Hill Ropeway|Trikut, about 15 km",
            "Tapovan Caves|Tapovan",
            "Nandan Pahar|Deoghar");

        put("Chitrakote",
            "Chitrakote Waterfalls|Chitrakote",
            "Tirathgarh Waterfall|Kanger Valley National Park",
            "Dalpat Sagar Lake|Jagdalpur",
            "Kutumsar Caves|Kanger Valley National Park",
            "Kailash Caves|Kanger Valley National Park",
            "Jagdalpur Palace|Jagdalpur");

        // ==========================================
        // ISLANDS
        // ==========================================

        put("Andaman",
            "Cellular Jail|Port Blair",
            "Corbyn's Cove Beach|Port Blair",
            "Cellular Jail Light and Sound Show|Port Blair",
            "Ross Island|Port Blair (short ferry)",
            "North Bay Island (snorkelling)|Port Blair (ferry)",
            "Chidiya Tapu sunset|Chidiya Tapu",
            "Radhanagar Beach|Havelock (Swaraj Dweep)",
            "Elephant Beach (snorkelling)|Havelock (Swaraj Dweep)",
            "Kalapathar Beach sunset|Havelock (Swaraj Dweep)",
            "Bharatpur Beach|Neil Island (Shaheed Dweep)",
            "Laxmanpur Beach|Neil Island (Shaheed Dweep)",
            "Natural Bridge (Howrah Bridge)|Neil Island (Shaheed Dweep)");

        put("Lakshadweep",
            "Agatti Island Lagoon|Agatti",
            "Snorkelling at Agatti|Agatti",
            "Agatti Beach sunset|Agatti",
            "Bangaram Island|Bangaram",
            "Kadmat Island (scuba and kayaking)|Kadmat",
            "Ujra Mosque|Kavaratti");
    }

    // ------------------------------------------------------
    // Helper to store places
    // ------------------------------------------------------

    private void put(String destination, String... places)
    {
        guide.put(destination.toLowerCase(), places);
    }

    // ------------------------------------------------------
    // Public methods
    // ------------------------------------------------------

    /**
     * Returns true if we have specific places for this destination.
     */
    public boolean hasGuide(String destination)
    {
        if(destination == null)
        {
            return false;
        }

        return guide.containsKey(destination.trim().toLowerCase());
    }

    /**
     * How many full days of specific places are available
     * (3 places = 1 day).
     */
    public int getAvailableDays(String destination)
    {
        if(!hasGuide(destination))
        {
            return 0;
        }

        return guide.get(destination.trim().toLowerCase()).length / 3;
    }

    /**
     * Returns the place for the given day (1,2,3...) and slot
     * (0 = Morning, 1 = Afternoon, 2 = Evening).
     *
     * The result is shown as:  "Place name - Location"
     * Returns null if no place is available for that day / slot.
     */
    public String getPlace(String destination, int day, int slot)
    {
        if(!hasGuide(destination) || day < 1 || slot < 0 || slot > 2)
        {
            return null;
        }

        String[] list = guide.get(destination.trim().toLowerCase());

        int index = (day - 1) * 3 + slot;

        if(index >= list.length)
        {
            return null;
        }

        String[] parts = list[index].split("\\|");

        if(parts.length < 2)
        {
            return parts[0];
        }

        return parts[0] + "  -  " + parts[1];
    }
}
