import java.util.ArrayList;

public class RecommendationEngine
{
    private ArrayList<Destination> places;

    public RecommendationEngine()
    {
        places = new ArrayList<Destination>();

        // ==========================================
        // MAHARASHTRA
        // ==========================================

        add("Mumbai","Maharashtra","City",2200,
            "Major city with beaches, heritage, museums and food.",
            "City,Beaches,Historical,Museums,Food,Culture,Shopping");

        add("Pune","Maharashtra","City",1700,
            "Educational and cultural city with forts and museums.",
            "City,Historical,Forts,Culture,Food,Shopping");

        add("Lonavala","Maharashtra","Nature",1500,
            "Hill destination with valleys, viewpoints and waterfalls.",
            "Nature,Waterfalls,Mountains,Weekend Getaway,Photography");

        add("Mahabaleshwar","Maharashtra","Nature",1800,
            "Hill destination with viewpoints, valleys and lakes.",
            "Nature,Mountains,Lakes,Waterfalls,Weekend Getaway");

        add("Nashik","Maharashtra","Spiritual",1600,
            "Spiritual destination with temples and riverfront areas.",
            "Temple,Spiritual,Historical,Culture,Nature,Food");

        add("Shirdi","Maharashtra","Temple",1500,
            "Important pilgrimage destination associated with Sai Baba.",
            "Temple,Spiritual,Culture,Historical");

        add("Pandharpur","Maharashtra","Temple",1400,
            "Important pilgrimage destination associated with Lord Vitthal.",
            "Temple,Spiritual,Historical,Culture,Religious");

        add("Aurangabad","Maharashtra","Historical",1700,
            "Historic city associated with major heritage monuments.",
            "Historical,Heritage,Caves,Culture,Photography");

        add("Ajanta Caves","Maharashtra","Historical",1600,
            "Ancient rock-cut caves famous for Buddhist art.",
            "Historical,Heritage,Caves,Culture,Photography");

        add("Ellora Caves","Maharashtra","Historical",1600,
            "Major rock-cut cave complex with heritage architecture.",
            "Historical,Heritage,Caves,Temple,Culture");

        add("Alibaug","Maharashtra","Beaches",1700,
            "Coastal getaway with beaches and forts.",
            "Beaches,Historical,Forts,Nature,Photography");

        add("Tadoba","Maharashtra","Wildlife",2500,
            "Wildlife destination with forest and safari experiences.",
            "Wildlife,Jungle Safari,Nature,Adventure,Photography");

        add("Kolhapur","Maharashtra","Temple",1500,
            "Cultural and spiritual destination with temples and food.",
            "Temple,Spiritual,Culture,Historical,Food");

        add("Bhimashankar","Maharashtra","Temple",1500,
            "Spiritual destination surrounded by forests and hills.",
            "Temple,Spiritual,Nature,Mountains,Historical");

        // ==========================================
        // GOA
        // ==========================================

        add("Goa","Goa","Beaches",2500,
            "Coastal destination with beaches, forts, food and culture.",
            "Beaches,Historical,Forts,Food,Culture,Nature,Shopping,Photography");

        // ==========================================
        // GUJARAT
        // ==========================================

        add("Ahmedabad","Gujarat","Culture",1700,
            "Major city with heritage, food and museums.",
            "Culture,Historical,Heritage,Museums,Food,Shopping");

        add("Dwarka","Gujarat","Temple",1800,
            "Important pilgrimage destination associated with Krishna.",
            "Temple,Spiritual,Historical,Culture");

        add("Somnath","Gujarat","Temple",1800,
            "Famous coastal pilgrimage destination.",
            "Temple,Spiritual,Historical,Beaches,Culture");

        add("Rann of Kutch","Gujarat","Desert",2200,
            "Distinctive salt desert landscape and cultural destination.",
            "Desert,Culture,Nature,Photography,Food");

        add("Gir","Gujarat","Wildlife",2300,
            "Wildlife destination with forest experiences.",
            "Wildlife,Jungle Safari,Nature,Adventure,Photography");

        // ==========================================
        // RAJASTHAN
        // ==========================================

        add("Jaipur","Rajasthan","Historical",1800,
            "Heritage city known for forts, palaces and culture.",
            "Historical,Heritage,Forts,Palaces,Culture,Food,Shopping");

        add("Udaipur","Rajasthan","Lakes",2000,
            "City of lakes with palaces and scenic views.",
            "Lakes,Historical,Heritage,Palaces,Culture,Photography");

        add("Jodhpur","Rajasthan","Historical",1900,
            "Historic city famous for forts and old-city culture.",
            "Historical,Heritage,Forts,Palaces,Culture,Photography");

        add("Jaisalmer","Rajasthan","Desert",1900,
            "Desert destination famous for fort and desert experiences.",
            "Desert,Historical,Heritage,Forts,Culture,Adventure,Photography");

        add("Pushkar","Rajasthan","Spiritual",1700,
            "Spiritual and cultural town with temples and lake.",
            "Temple,Spiritual,Culture,Lakes,Historical");

        add("Mount Abu","Rajasthan","Nature",1800,
            "Hill destination with forests, viewpoints and temples.",
            "Nature,Mountains,Temple,Photography,Weekend Getaway");

        // ==========================================
        // DELHI / UTTAR PRADESH
        // ==========================================

        add("New Delhi","Delhi","Historical",2000,
            "Capital city with museums, monuments and markets.",
            "Historical,Heritage,Museums,Culture,Food,Shopping");

        add("Agra","Uttar Pradesh","Historical",1800,
            "Historic city famous for major Mughal heritage monuments.",
            "Historical,Heritage,Architecture,Culture,Photography");

        add("Varanasi","Uttar Pradesh","Temple",1700,
            "Ancient spiritual city known for temples and ghats.",
            "Temple,Spiritual,Historical,Culture,River,Food,Photography");

        add("Ayodhya","Uttar Pradesh","Temple",1600,
            "Important pilgrimage destination with temples and heritage.",
            "Temple,Spiritual,Culture,Historical,Heritage");

        add("Mathura","Uttar Pradesh","Temple",1600,
            "Important spiritual destination associated with Krishna traditions.",
            "Temple,Spiritual,Culture,Historical");

        add("Vrindavan","Uttar Pradesh","Temple",1600,
            "Major pilgrimage town known for temples.",
            "Temple,Spiritual,Culture,Historical");

        add("Prayagraj","Uttar Pradesh","Spiritual",1600,
            "Historic city associated with pilgrimage traditions.",
            "Spiritual,Historical,Culture,River,Temple");

        // ==========================================
        // UTTARAKHAND
        // ==========================================

        add("Rishikesh","Uttarakhand","Adventure",1700,
            "Destination known for rivers, spirituality and outdoor activities.",
            "Adventure,Spiritual,Nature,Rivers,Mountains,Photography");

        add("Haridwar","Uttarakhand","Temple",1500,
            "Major pilgrimage city on the Ganges.",
            "Temple,Spiritual,River,Culture,Historical");

        add("Nainital","Uttarakhand","Lakes",1800,
            "Hill destination centered around a scenic lake.",
            "Lakes,Mountains,Nature,Photography,Weekend Getaway");

        add("Mussoorie","Uttarakhand","Mountains",1800,
            "Popular hill station with mountain scenery.",
            "Nature,Mountains,Waterfalls,Photography,Weekend Getaway");

        add("Kedarnath","Uttarakhand","Temple",2000,
            "Major Himalayan pilgrimage destination.",
            "Temple,Spiritual,Mountains,Nature,Historical");

        add("Badrinath","Uttarakhand","Temple",2000,
            "Important Himalayan pilgrimage destination.",
            "Temple,Spiritual,Mountains,Nature,Historical");

        // ==========================================
        // HIMACHAL PRADESH
        // ==========================================

        add("Manali","Himachal Pradesh","Mountains",2200,
            "Mountain destination with valleys and adventure activities.",
            "Mountains,Nature,Adventure,Photography,Weekend Getaway");

        add("Shimla","Himachal Pradesh","Mountains",2000,
            "Popular hill station with mountain views and heritage.",
            "Mountains,Nature,Historical,Heritage,Shopping,Photography");

        add("Dharamshala","Himachal Pradesh","Mountains",1900,
            "Mountain destination with monasteries and scenic surroundings.",
            "Mountains,Nature,Spiritual,Culture,Photography");

        add("Kasol","Himachal Pradesh","Nature",1800,
            "Scenic Himalayan destination known for valleys and nature.",
            "Nature,Mountains,Adventure,Photography");

        // ==========================================
        // JAMMU AND KASHMIR
        // ==========================================

        add("Srinagar","Jammu and Kashmir","Lakes",2500,
            "Scenic destination known for lakes and mountains.",
            "Lakes,Mountains,Nature,Culture,Photography");

        add("Gulmarg","Jammu and Kashmir","Mountains",2800,
            "Mountain destination with scenic landscapes.",
            "Mountains,Nature,Adventure,Photography");

        add("Pahalgam","Jammu and Kashmir","Nature",2500,
            "Scenic valley surrounded by mountains and rivers.",
            "Nature,Mountains,Rivers,Photography");

        // ==========================================
        // PUNJAB
        // ==========================================

        add("Amritsar","Punjab","Temple",1800,
            "Cultural and spiritual destination with heritage attractions.",
            "Temple,Spiritual,Historical,Culture,Food,Photography");

        // ==========================================
        // WEST BENGAL
        // ==========================================

        add("Kolkata","West Bengal","Culture",1900,
            "Cultural city with museums, heritage and food.",
            "Culture,Historical,Museums,Food,Heritage,Shopping");

        add("Darjeeling","West Bengal","Mountains",1900,
            "Mountain destination known for scenic views and tea gardens.",
            "Mountains,Nature,Food,Photography,Culture");

        // ==========================================
        // ODISHA
        // ==========================================

        add("Puri","Odisha","Temple",1700,
            "Coastal pilgrimage destination with temples and beaches.",
            "Temple,Spiritual,Beaches,Culture,Food");

        add("Konark","Odisha","Historical",1600,
            "Heritage destination famous for temple architecture.",
            "Historical,Heritage,Temple,Culture,Architecture");

        // ==========================================
        // MADHYA PRADESH
        // ==========================================

        add("Khajuraho","Madhya Pradesh","Historical",1600,
            "Heritage destination known for temple architecture.",
            "Historical,Heritage,Temple,Culture,Photography");

        add("Pachmarhi","Madhya Pradesh","Nature",1600,
            "Hill destination with forests, caves and waterfalls.",
            "Nature,Mountains,Waterfalls,Caves,Photography");

        add("Ujjain","Madhya Pradesh","Temple",1500,
            "Important spiritual destination with historic temples.",
            "Temple,Spiritual,Historical,Culture");

        // ==========================================
        // KARNATAKA
        // ==========================================

        add("Hampi","Karnataka","Historical",1400,
            "Major heritage destination known for ruins and temples.",
            "Historical,Heritage,Temple,Culture,Photography");

        add("Mysore","Karnataka","Historical",1800,
            "Cultural city known for palace architecture.",
            "Historical,Heritage,Palaces,Culture,Food");

        add("Coorg","Karnataka","Nature",1700,
            "Green hill destination with coffee plantations.",
            "Nature,Mountains,Waterfalls,Food,Photography");

        add("Gokarna","Karnataka","Beaches",1800,
            "Coastal destination known for beaches and temples.",
            "Beaches,Temple,Spiritual,Nature,Photography");

        // ==========================================
        // KERALA
        // ==========================================

        add("Munnar","Kerala","Nature",2000,
            "Scenic hill destination surrounded by tea plantations.",
            "Nature,Mountains,Waterfalls,Photography,Food");

        add("Alleppey","Kerala","Lakes",2300,
            "Backwater destination known for waterways and houseboats.",
            "Lakes,Nature,Rivers,Relaxation,Photography");

        add("Kochi","Kerala","Culture",1900,
            "Coastal cultural city with heritage streets and food.",
            "Culture,Historical,Beaches,Food,Heritage");

        // ==========================================
        // TAMIL NADU
        // ==========================================

        add("Chennai","Tamil Nadu","City",2000,
            "Coastal city with beaches, temples and culture.",
            "City,Beaches,Temple,Culture,Food,Shopping");

        add("Madurai","Tamil Nadu","Temple",1600,
            "Historic spiritual city known for temple architecture.",
            "Temple,Spiritual,Historical,Culture,Food");

        add("Rameswaram","Tamil Nadu","Temple",1700,
            "Important pilgrimage destination with coastal attractions.",
            "Temple,Spiritual,Beaches,Historical,Culture");

        add("Ooty","Tamil Nadu","Nature",1800,
            "Hill station with gardens, lakes and mountain scenery.",
            "Nature,Mountains,Lakes,Gardens,Photography");

        add("Kanyakumari","Tamil Nadu","Beaches",1800,
            "Coastal destination with scenic and cultural attractions.",
            "Beaches,Temple,Historical,Nature,Photography");

        // ==========================================
        // ANDHRA PRADESH
        // ==========================================

        add("Tirupati","Andhra Pradesh","Temple",1800,
            "Major pilgrimage destination known for Tirumala temple.",
            "Temple,Spiritual,Historical,Culture");

        add("Visakhapatnam","Andhra Pradesh","Beaches",1900,
            "Coastal city with beaches, hills and culture.",
            "Beaches,Nature,City,Culture,Photography");

        // ==========================================
        // TELANGANA
        // ==========================================

        add("Hyderabad","Telangana","City",1900,
            "Major city with historic monuments and cuisine.",
            "City,Historical,Heritage,Food,Culture,Shopping");

        // ==========================================
        // ASSAM
        // ==========================================

        add("Kaziranga","Assam","Wildlife",2400,
            "Wildlife destination associated with national park.",
            "Wildlife,Jungle Safari,Nature,Photography,Adventure");

        add("Guwahati","Assam","Temple",1800,
            "Northeastern city with temples and cultural attractions.",
            "Temple,Culture,Historical,Nature");

        // ==========================================
        // SIKKIM
        // ==========================================

        add("Gangtok","Sikkim","Mountains",2200,
            "Mountain destination with scenic landscapes and monasteries.",
            "Mountains,Nature,Spiritual,Culture,Photography");

        // ==========================================
        // BIHAR
        // ==========================================

        add("Bodh Gaya","Bihar","Spiritual",1600,
            "Major Buddhist pilgrimage destination.",
            "Spiritual,Historical,Culture,Temple");

        add("Rajgir","Bihar","Historical",1500,
            "Historic destination with spiritual and cultural heritage.",
            "Historical,Spiritual,Culture,Nature");

        // ==========================================
        // JHARKHAND
        // ==========================================

        add("Deoghar","Jharkhand","Temple",1500,
            "Important pilgrimage destination.",
            "Temple,Spiritual,Culture");

        // ==========================================
        // CHHATTISGARH
        // ==========================================

        add("Chitrakote","Chhattisgarh","Waterfalls",1600,
            "Scenic waterfall destination.",
            "Waterfalls,Nature,Photography");

        // ==========================================
        // ISLANDS
        // ==========================================

        add("Andaman","Andaman and Nicobar Islands","Islands",3500,
            "Island destination with beaches and marine scenery.",
            "Islands,Beaches,Nature,Adventure,Water Activities,Photography");

        add("Lakshadweep","Lakshadweep","Islands",4000,
            "Island destination with beaches and marine landscapes.",
            "Islands,Beaches,Nature,Water Activities,Relaxation,Photography");
    }

    private void add(
        String name,
        String state,
        String type,
        double cost,
        String description,
        String categories)
    {
        places.add(
            new Destination(
                name,
                state,
                type,
                cost,
                description,
                categories));
    }

    public ArrayList<Destination> getAllPlaces()
    {
        return places;
    }

    public ArrayList<Destination> getRecommendations(
        String category)
    {
        ArrayList<Destination> result =
            new ArrayList<Destination>();

        for(Destination d : places)
        {
            if(d.hasCategory(category))
            {
                result.add(d);
            }
        }

        return result;
    }

    public ArrayList<Destination> getSmartRecommendations(
        String category,
        double budget,
        int days,
        int travelers)
    {
        ArrayList<Destination> result =
            new ArrayList<Destination>();

        if(days <= 0 || travelers <= 0)
        {
            return result;
        }

        double dailyBudget =
            budget / days / travelers;

        for(Destination d : places)
        {
            if(d.hasCategory(category) &&
               d.getCostPerDay() <= dailyBudget)
            {
                result.add(d);
            }
        }

        return result;
    }

    public ArrayList<Destination> getPersonalizedRecommendations(
        String category,
        double budget,
        int days,
        int travelers,
        String travelType,
        String budgetType,
        String accommodation,
        String food,
        String activity)
    {
        ArrayList<Destination> result =
            new ArrayList<Destination>();

        if(days <= 0 || travelers <= 0)
        {
            return result;
        }

        double dailyBudget =
            budget / days / travelers;

        for(Destination d : places)
        {
            int score = 0;

            if(d.hasCategory(category))
            {
                score += 40;
            }

            if(d.getCostPerDay() <= dailyBudget)
            {
                score += 25;
            }

            if(budgetType.equalsIgnoreCase("Budget") &&
               d.getCostPerDay() <= 1800)
            {
                score += 10;
            }

            if(budgetType.equalsIgnoreCase("Moderate") &&
               d.getCostPerDay() <= 2500)
            {
                score += 10;
            }

            if(budgetType.equalsIgnoreCase("Luxury") &&
               d.getCostPerDay() >= 1800)
            {
                score += 10;
            }

            if(travelType.equalsIgnoreCase("Solo"))
            {
                if(d.hasCategory("Nature") ||
                   d.hasCategory("Adventure") ||
                   d.hasCategory("Culture"))
                {
                    score += 10;
                }
            }

            if(travelType.equalsIgnoreCase("Family"))
            {
                if(d.hasCategory("Nature") ||
                   d.hasCategory("Historical") ||
                   d.hasCategory("Culture"))
                {
                    score += 10;
                }
            }

            if(travelType.equalsIgnoreCase("Friends"))
            {
                if(d.hasCategory("Adventure") ||
                   d.hasCategory("Beaches") ||
                   d.hasCategory("Food"))
                {
                    score += 10;
                }
            }

            if(travelType.equalsIgnoreCase("Group"))
            {
                if(d.hasCategory("Nature") ||
                   d.hasCategory("Historical") ||
                   d.hasCategory("Temple"))
                {
                    score += 8;
                }
            }

            if(food.equalsIgnoreCase("Local Food") &&
               d.hasCategory("Food"))
            {
                score += 7;
            }

            if(food.equalsIgnoreCase("Street Food") &&
               d.hasCategory("Food"))
            {
                score += 7;
            }

            if(activity.equalsIgnoreCase("Adventure") &&
               d.hasCategory("Adventure"))
            {
                score += 10;
            }

            if(activity.equalsIgnoreCase("Sightseeing") &&
               (d.hasCategory("Historical") ||
                d.hasCategory("Culture")))
            {
                score += 10;
            }

            if(activity.equalsIgnoreCase("Relaxation") &&
               (d.hasCategory("Nature") ||
                d.hasCategory("Beaches") ||
                d.hasCategory("Lakes")))
            {
                score += 10;
            }

            if(activity.equalsIgnoreCase("Food") &&
               d.hasCategory("Food"))
            {
                score += 10;
            }

            if(score >= 40)
            {
                result.add(d);
            }
        }

        return result;
    }

    public Destination searchDestination(
        String text)
    {
        if(text == null)
        {
            return null;
        }

        String query =
            text.trim().toLowerCase();

        if(query.equals(""))
        {
            return null;
        }

        for(Destination d : places)
        {
            if(d.getName()
                .toLowerCase()
                .equals(query))
            {
                return d;
            }
        }

        for(Destination d : places)
        {
            if(d.getName()
                .toLowerCase()
                .contains(query))
            {
                return d;
            }
        }

        return null;
    }

    public Destination getDestination(
        String name)
    {
        return searchDestination(name);
    }
}