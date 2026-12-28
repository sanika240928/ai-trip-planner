import java.util.HashMap;

public class TravelKnowledge
{
    private HashMap<String,String> history;
    private HashMap<String,String> stories;
    private HashMap<String,String> culture;
    private HashMap<String,String> food;
    private HashMap<String,String> nearby;
    private HashMap<String,String> festivals;
    private HashMap<String,String> architecture;
    private HashMap<String,String> nature;
    private HashMap<String,String> facts;

    public TravelKnowledge()
    {
        history = new HashMap<String,String>();
        stories = new HashMap<String,String>();
        culture = new HashMap<String,String>();
        food = new HashMap<String,String>();
        nearby = new HashMap<String,String>();
        festivals = new HashMap<String,String>();
        architecture = new HashMap<String,String>();
        nature = new HashMap<String,String>();
        facts = new HashMap<String,String>();

        // ==========================================
        // PANDHARPUR
        // ==========================================

        history.put(
            "pandharpur",
            "Pandharpur is an important pilgrimage town in Maharashtra "
            + "associated with Lord Vitthal and Rukmini.");

        stories.put(
            "pandharpur",
            "Pandharpur is strongly connected with the devotional "
            + "traditions of Lord Vitthal and the Warkari movement. "
            + "Devotees travel to the town during important pilgrimage periods.");

        culture.put(
            "pandharpur",
            "Pandharpur is closely associated with Warkari culture, "
            + "bhajans, abhangs and pilgrimage traditions.");

        food.put(
            "pandharpur",
            "Visitors can explore Maharashtrian vegetarian food, "
            + "traditional snacks and local meals.");

        nearby.put(
            "pandharpur",
            "The Chandrabhaga river area and temple surroundings "
            + "are important places to explore around Pandharpur.");

        festivals.put(
            "pandharpur",
            "Ashadhi Ekadashi and Kartiki Ekadashi are important "
            + "pilgrimage periods associated with Pandharpur.");

        architecture.put(
            "pandharpur",
            "The main temple complex has traditional religious "
            + "architecture and is an important part of the town.");

        nature.put(
            "pandharpur",
            "The Chandrabhaga river and surrounding rural landscape "
            + "provide the natural setting of Pandharpur.");

        facts.put(
            "pandharpur",
            "Pandharpur is one of Maharashtra's best-known pilgrimage "
            + "destinations and is strongly connected with Warkari tradition.");

        // ==========================================
        // HAMPI
        // ==========================================

        history.put(
            "hampi",
            "Hampi was an important centre of the Vijayanagara Empire "
            + "and is famous for its archaeological remains.");

        stories.put(
            "hampi",
            "Hampi has traditional legends associated with the Ramayana, "
            + "local sacred geography and the Tungabhadra region.");

        culture.put(
            "hampi",
            "Hampi reflects South Indian temple traditions, sculpture, "
            + "music and the cultural history of Vijayanagara.");

        food.put(
            "hampi",
            "Visitors can explore South Indian and Karnataka dishes.");

        nearby.put(
            "hampi",
            "Virupaksha Temple, Vittala Temple, royal enclosures "
            + "and the Tungabhadra region are important areas.");

        festivals.put(
            "hampi",
            "Hampi Utsav is a major cultural event associated with the region.");

        architecture.put(
            "hampi",
            "Hampi is known for temple complexes, stone structures, "
            + "mandapas and Vijayanagara architecture.");

        nature.put(
            "hampi",
            "Rocky hills, the Tungabhadra river and open landscapes "
            + "give Hampi a distinctive natural setting.");

        facts.put(
            "hampi",
            "Hampi is a UNESCO World Heritage cultural site.");

        // ==========================================
        // VARANASI
        // ==========================================

        history.put(
            "varanasi",
            "Varanasi is one of India's oldest continuously inhabited cities "
            + "and has a long association with Hindu religious traditions.");

        stories.put(
            "varanasi",
            "Varanasi has many religious traditions and stories associated "
            + "with Shiva, the Ganges and pilgrimage.");

        culture.put(
            "varanasi",
            "The city is known for temples, ghats, music, traditional arts "
            + "and spiritual practices.");

        food.put(
            "varanasi",
            "Popular local foods include kachori-sabzi, lassi "
            + "and traditional North Indian snacks.");

        nearby.put(
            "varanasi",
            "Sarnath is an important nearby historical and Buddhist destination.");

        festivals.put(
            "varanasi",
            "Diwali, Dev Deepawali and Maha Shivaratri are important festivals.");

        architecture.put(
            "varanasi",
            "The city has historic temples, ghats, palaces and traditional buildings.");

        nature.put(
            "varanasi",
            "The Ganges riverfront is a major natural feature of the city.");

        facts.put(
            "varanasi",
            "Varanasi is also known as Kashi and Banaras.");

        // ==========================================
        // GOA
        // ==========================================

        history.put(
            "goa",
            "Goa has a long history shaped by local kingdoms, maritime "
            + "trade and Portuguese colonial influence.");

        stories.put(
            "goa",
            "Goa has local stories and traditions connected with villages, "
            + "temples, churches and coastal life.");

        culture.put(
            "goa",
            "Goa has a distinctive blend of Konkani culture, coastal traditions "
            + "and Portuguese-influenced heritage.");

        food.put(
            "goa",
            "Goan cuisine includes seafood as well as vegetarian preparations "
            + "and local sweets.");

        nearby.put(
            "goa",
            "Panaji, Old Goa, beaches and historic areas are popular places.");

        festivals.put(
            "goa",
            "Carnival, Christmas celebrations and local cultural festivals "
            + "are important parts of Goa's culture.");

        architecture.put(
            "goa",
            "Goa contains Portuguese-influenced buildings, churches "
            + "and traditional houses.");

        nature.put(
            "goa",
            "Goa is known for beaches, coastal landscapes, greenery "
            + "and waterfalls.");

        facts.put(
            "goa",
            "Goa is a major coastal tourism destination in India.");

        // ==========================================
        // JAIPUR
        // ==========================================

        history.put(
            "jaipur",
            "Jaipur was founded in the 18th century by Maharaja Sawai Jai Singh II "
            + "and became an important planned city.");

        stories.put(
            "jaipur",
            "Rajput traditions and stories associated with forts, rulers "
            + "and royal families are important to Jaipur's heritage.");

        culture.put(
            "jaipur",
            "Jaipur is known for Rajasthani crafts, textiles, jewellery, "
            + "music and cuisine.");

        food.put(
            "jaipur",
            "Popular foods include dal baati churma and other Rajasthani dishes.");

        nearby.put(
            "jaipur",
            "Amber Fort, Jaigarh, Nahargarh and nearby heritage areas "
            + "are important attractions.");

        festivals.put(
            "jaipur",
            "Cultural festivals and the Jaipur Literature Festival "
            + "are associated with the city.");

        architecture.put(
            "jaipur",
            "Jaipur is famous for forts, palaces, gateways and planned urban architecture.");

        nature.put(
            "jaipur",
            "The surrounding Aravalli landscape gives Jaipur a distinctive setting.");

        facts.put(
            "jaipur",
            "Jaipur is popularly known as the Pink City.");

        // ==========================================
        // MANALI
        // ==========================================

        history.put(
            "manali",
            "Manali developed as an important Himalayan settlement "
            + "and later became a major tourism destination.");

        stories.put(
            "manali",
            "Local traditions connect the region with Manu and Himalayan mythology.");

        culture.put(
            "manali",
            "The region reflects Himachali traditions, handicrafts, local temples "
            + "and mountain culture.");

        food.put(
            "manali",
            "Visitors can explore Himachali, North Indian and "
            + "Tibetan-influenced food.");

        nearby.put(
            "manali",
            "Solang Valley, Old Manali and surrounding mountain areas "
            + "are popular places.");

        festivals.put(
            "manali",
            "Local Himachali festivals and temple celebrations "
            + "are part of the regional culture.");

        architecture.put(
            "manali",
            "Traditional wooden houses and Himalayan temple architecture "
            + "can be found in the region.");

        nature.put(
            "manali",
            "Mountains, valleys, forests and rivers are major attractions.");

        facts.put(
            "manali",
            "Manali is one of Himachal Pradesh's best-known hill destinations.");

        // ==========================================
        // MUMBAI
        // ==========================================

        history.put(
            "mumbai",
            "Mumbai developed from a group of coastal islands into "
            + "a major port and modern city.");

        stories.put(
            "mumbai",
            "The city has many stories connected with coastal communities, "
            + "trade and its transformation into a metropolitan centre.");

        culture.put(
            "mumbai",
            "Mumbai is a major centre for cinema, theatre, music, arts "
            + "and business.");

        food.put(
            "mumbai",
            "Popular foods include vada pav, pav bhaji, bhel "
            + "and many regional cuisines.");

        nearby.put(
            "mumbai",
            "Gateway of India, Marine Drive, Elephanta Caves "
            + "and city museums are major attractions.");

        festivals.put(
            "mumbai",
            "Ganesh Chaturthi is one of the city's most prominent festivals.");

        architecture.put(
            "mumbai",
            "The city has colonial-era buildings, Art Deco architecture "
            + "and modern structures.");

        nature.put(
            "mumbai",
            "The Arabian Sea coastline and nearby green areas "
            + "provide natural attractions.");

        facts.put(
            "mumbai",
            "Mumbai is one of India's major financial and entertainment centres.");

        // ==========================================
        // MUNNAR
        // ==========================================

        history.put(
            "munnar",
            "Munnar developed as a major hill and tea-growing region in Kerala.");

        stories.put(
            "munnar",
            "The Western Ghats around Munnar have local traditions and folklore.");

        culture.put(
            "munnar",
            "The area reflects Kerala's hill-region culture and plantation communities.");

        food.put(
            "munnar",
            "Visitors can try Kerala cuisine, tea products and local snacks.");

        nearby.put(
            "munnar",
            "Tea estates, viewpoints, waterfalls and natural areas "
            + "are popular attractions.");

        festivals.put(
            "munnar",
            "Local Kerala festivals and temple celebrations "
            + "are important to nearby communities.");

        architecture.put(
            "munnar",
            "Plantation-era buildings and traditional Kerala structures "
            + "can be found in the region.");

        nature.put(
            "munnar",
            "Tea plantations, forests, mountains, waterfalls "
            + "and wildlife define Munnar's scenery.");

        facts.put(
            "munnar",
            "Munnar is located in Kerala's Western Ghats.");

        // ==========================================
        // UDAIPUR
        // ==========================================

        history.put(
            "udaipur",
            "Udaipur was historically associated with the Mewar kingdom "
            + "and Rajput heritage.");

        stories.put(
            "udaipur",
            "Traditional stories are connected with rulers "
            + "and the cultural history of Mewar.");

        culture.put(
            "udaipur",
            "The city is known for Rajput heritage, folk music, painting "
            + "and handicrafts.");

        food.put(
            "udaipur",
            "Rajasthani dishes such as dal baati churma and local snacks are popular.");

        nearby.put(
            "udaipur",
            "City Palace, Lake Pichola and surrounding heritage locations "
            + "are popular.");

        festivals.put(
            "udaipur",
            "Mewar cultural festivals and traditional celebrations are important.");

        architecture.put(
            "udaipur",
            "Palaces, lakeside buildings and Rajput architectural elements "
            + "are major attractions.");

        nature.put(
            "udaipur",
            "Lakes and the surrounding Aravalli hills create the city's scenic setting.");

        facts.put(
            "udaipur",
            "Udaipur is widely known as the City of Lakes.");

        // ==========================================
        // MADURAI
        // ==========================================

        history.put(
            "madurai",
            "Madurai is an ancient South Indian city with a long cultural "
            + "and literary history.");

        stories.put(
            "madurai",
            "Traditional stories connect the city with Shiva "
            + "and the Meenakshi tradition.");

        culture.put(
            "madurai",
            "Temple traditions, Tamil literature, music, festivals "
            + "and food are important parts of the city.");

        food.put(
            "madurai",
            "Popular foods include South Indian meals, parotta and local snacks.");

        nearby.put(
            "madurai",
            "Meenakshi Temple, Thirumalai Nayak Palace "
            + "and nearby heritage areas are important.");

        festivals.put(
            "madurai",
            "Chithirai Festival is an important cultural and religious celebration.");

        architecture.put(
            "madurai",
            "The Meenakshi Temple complex is known for monumental towers "
            + "and detailed sculpture.");

        nature.put(
            "madurai",
            "The region has a warm landscape with rural areas "
            + "and nearby natural attractions.");

        facts.put(
            "madurai",
            "Madurai is one of Tamil Nadu's major cultural and pilgrimage cities.");

        // ==========================================
        // RISHIKESH
        // ==========================================

        history.put(
            "rishikesh",
            "Rishikesh has long been associated with pilgrimage, "
            + "ashrams and spiritual traditions.");

        stories.put(
            "rishikesh",
            "Many Hindu traditions associate the region with sages, "
            + "meditation and the Ganges.");

        culture.put(
            "rishikesh",
            "Yoga, spirituality, meditation and river-based traditions "
            + "are central to local culture.");

        food.put(
            "rishikesh",
            "Vegetarian food, North Indian dishes and wellness-oriented "
            + "food are common.");

        nearby.put(
            "rishikesh",
            "Haridwar, riverside ghats, temples and Himalayan foothill areas "
            + "are nearby attractions.");

        festivals.put(
            "rishikesh",
            "Spiritual festivals and traditional Hindu celebrations are important.");

        architecture.put(
            "rishikesh",
            "Ashrams, temples, bridges and riverside religious structures are common.");

        nature.put(
            "rishikesh",
            "The Ganges, forests and Himalayan foothills provide natural attractions.");

        facts.put(
            "rishikesh",
            "Rishikesh is internationally known for yoga and spiritual tourism.");

        // ==========================================
        // AMRITSAR
        // ==========================================

        history.put(
            "amritsar",
            "Amritsar developed as an important centre of Sikh history and culture.");

        stories.put(
            "amritsar",
            "The city has traditions connected with Sikh Gurus and the Golden Temple.");

        culture.put(
            "amritsar",
            "Punjabi music, food, hospitality and Sikh traditions are central "
            + "to the city's identity.");

        food.put(
            "amritsar",
            "Popular foods include Amritsari kulcha, lassi and Punjabi dishes.");

        nearby.put(
            "amritsar",
            "Golden Temple, Jallianwala Bagh and the Wagah-area border ceremony "
            + "are major attractions.");

        festivals.put(
            "amritsar",
            "Gurpurabs and Sikh religious festivals are especially important.");

        architecture.put(
            "amritsar",
            "The Golden Temple complex combines religious architecture "
            + "with a sacred water tank.");

        nature.put(
            "amritsar",
            "The city has a flat agricultural-region landscape typical of Punjab.");

        facts.put(
            "amritsar",
            "Amritsar is one of the major cultural centres of Punjab.");
    }

    public String getHistory(String place)
    {
        return get(history,place);
    }

    public String getStory(String place)
    {
        return get(stories,place);
    }

    public String getCulture(String place)
    {
        return get(culture,place);
    }

    public String getFood(String place)
    {
        return get(food,place);
    }

    public String getNearby(String place)
    {
        return get(nearby,place);
    }

    public String getFestivals(String place)
    {
        return get(festivals,place);
    }

    public String getArchitecture(String place)
    {
        return get(architecture,place);
    }

    public String getNature(String place)
    {
        return get(nature,place);
    }

    public String getFact(String place)
    {
        return get(facts,place);
    }

    private String get(
        HashMap<String,String> map,
        String place)
    {
        if(place == null)
        {
            return "";
        }

        String answer =
            map.get(place.toLowerCase());

        if(answer == null)
        {
            return
                "Detailed offline information for "
                + place
                + " is not yet stored in the knowledge database.";
        }

        return answer;
    }
}