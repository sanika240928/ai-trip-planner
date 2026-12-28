import java.util.ArrayList;

public class AIAssistant
{
    private RecommendationEngine engine;
    private TravelKnowledge knowledge;

    private String lastTopic;
    private String lastDestination;

    public AIAssistant()
    {
        engine =
            new RecommendationEngine();

        knowledge =
            new TravelKnowledge();

        lastTopic = "";
        lastDestination = "";
    }

    public String getResponse(
        String question,
        Trip trip)
    {
        if(question == null)
        {
            return "Please enter a question.";
        }

        String original =
            question.trim();

        if(original.equals(""))
        {
            return "Please type a question.";
        }

        String q =
            original
            .toLowerCase()
            .replace("?","")
            .replace("!","")
            .replace(",","")
            .replace(".","");

        if(trip != null)
        {
            lastDestination =
                trip.getDestination();
        }

        Destination found =
            engine.searchDestination(original);

        if(found != null)
        {
            lastDestination =
                found.getName();
        }

        // ==========================================
        // GREETING
        // ==========================================

        if(isGreeting(q))
        {
            return
                "Hello! I am your AI Trip Planner Assistant.\n\n"
                + "I can help with:\n"
                + "• Destinations\n"
                + "• History\n"
                + "• Stories\n"
                + "• Food\n"
                + "• Culture\n"
                + "• Nearby places\n"
                + "• Festivals\n"
                + "• Architecture\n"
                + "• Nature\n"
                + "• Safety\n"
                + "• Budget\n"
                + "• Itinerary\n"
                + "• Trip preparation";
        }

        // ==========================================
        // HELP
        // ==========================================

        if(q.equals("help") ||
           q.contains("what can you do"))
        {
            return
                "You can ask:\n\n"
                + "History of Pandharpur\n"
                + "Story of Hampi\n"
                + "Food in Goa\n"
                + "Culture of Jaipur\n"
                + "Places near Pandharpur\n"
                + "Festivals in Varanasi\n"
                + "Architecture of Hampi\n"
                + "Nature of Manali\n"
                + "Is solo travel safe?\n"
                + "What should I do before travelling?\n"
                + "Give me budget\n"
                + "Create itinerary\n"
                + "Compare Goa and Manali";
        }

        // ==========================================
        // THANKS
        // ==========================================

        if(hasAny(q,
            "thanks",
            "thank you",
            "thank"))
        {
            return
                "You're welcome! I am ready to help "
                + "with your travel planning.";
        }

        // ==========================================
        // HISTORY
        // ==========================================

        if(hasAny(q,
            "history",
            "historical background",
            "past of",
            "historically"))
        {
            lastTopic = "history";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.\n"
                    + "Example: History of Pandharpur";
            }

            return
                knowledge.getHistory(place);
        }

        // ==========================================
        // STORY
        // ==========================================

        if(hasAny(q,
            "story",
            "legend",
            "mythology",
            "myth",
            "religious story"))
        {
            lastTopic = "story";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getStory(place);
        }

        // ==========================================
        // CULTURE
        // ==========================================

        if(hasAny(q,
            "culture",
            "tradition",
            "local culture",
            "local tradition"))
        {
            lastTopic = "culture";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getCulture(place);
        }

        // ==========================================
        // FOOD
        // ==========================================

        if(hasAny(q,
            "food",
            "eat",
            "dish",
            "dishes",
            "cuisine",
            "street food",
            "what to eat"))
        {
            lastTopic = "food";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getFood(place);
        }

        // ==========================================
        // NEARBY
        // ==========================================

        if(hasAny(q,
            "nearby",
            "near",
            "around",
            "close to"))
        {
            lastTopic = "nearby";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getNearby(place);
        }

        // ==========================================
        // FESTIVALS
        // ==========================================

        if(hasAny(q,
            "festival",
            "festivals",
            "celebration"))
        {
            lastTopic = "festivals";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getFestivals(place);
        }

        // ==========================================
        // ARCHITECTURE
        // ==========================================

        if(hasAny(q,
            "architecture",
            "architectural",
            "monument",
            "monuments",
            "building",
            "buildings"))
        {
            lastTopic = "architecture";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getArchitecture(place);
        }

        // ==========================================
        // NATURE
        // ==========================================

        if(hasAny(q,
            "nature",
            "scenery",
            "scenic",
            "natural beauty",
            "landscape"))
        {
            lastTopic = "nature";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getNature(place);
        }

        // ==========================================
        // FACT
        // ==========================================

        if(hasAny(q,
            "fact about",
            "facts about",
            "interesting fact",
            "tell me a fact"))
        {
            lastTopic = "fact";

            String place =
                findPlace(q,trip);

            if(place.equals(""))
            {
                return
                    "Tell me the destination.";
            }

            return
                knowledge.getFact(place);
        }

        // ==========================================
        // SOLO
        // ==========================================

        if(hasAny(q,
            "solo",
            "alone",
            "solo trip",
            "solo travel"))
        {
            return
                getSoloAdvice(trip);
        }

        // ==========================================
        // FAMILY
        // ==========================================

        if(hasAny(q,
            "family",
            "family trip",
            "parents",
            "children"))
        {
            return
                getFamilyAdvice(trip);
        }

        // ==========================================
        // FRIENDS
        // ==========================================

        if(hasAny(q,
            "friends",
            "friend group",
            "friends trip"))
        {
            return
                getFriendsAdvice(trip);
        }

        // ==========================================
        // SAFETY
        // ==========================================

        if(hasAny(q,
            "safety",
            "safe",
            "unsafe",
            "security",
            "secure"))
        {
            return
                getSafetyAdvice(trip);
        }

        // ==========================================
        // CRIME
        // ==========================================

        if(hasAny(q,
            "crime",
            "crime rate",
            "theft"))
        {
            return
                getCrimeAdvice(trip);
        }

        // ==========================================
        // BEFORE TRIP
        // ==========================================

        if(hasAny(q,
            "before trip",
            "before travel",
            "prepare",
            "preparation",
            "before going",
            "before i travel"))
        {
            return
                getBeforeTripAdvice();
        }

        // ==========================================
        // PACKING
        // ==========================================

        if(hasAny(q,
            "packing",
            "pack",
            "what to carry",
            "things to carry",
            "luggage"))
        {
            return
                getPackingAdvice(trip);
        }

        // ==========================================
        // WEATHER
        // ==========================================

        if(hasAny(q,
            "weather",
            "climate",
            "temperature",
            "rain"))
        {
            return
                "This is an offline application, so it does "
                + "not have live weather access.\n\n"
                + "Check the current weather forecast before travelling.";
        }

        // ==========================================
        // MONEY SAVING
        // ==========================================

        if(hasAny(q,
            "save money",
            "save cost",
            "cheap",
            "reduce cost",
            "low budget"))
        {
            return
                "========== MONEY SAVING ==========\n\n"
                + "Choose budget accommodation.\n"
                + "Compare transport options.\n"
                + "Use reliable local restaurants.\n"
                + "Plan activities in advance.\n"
                + "Avoid unnecessary last-minute expenses.";
        }

        // ==========================================
        // ACCOMMODATION
        // ==========================================

        if(hasAny(q,
            "hotel",
            "hostel",
            "accommodation",
            "stay",
            "resort",
            "homestay"))
        {
            return
                getAccommodationAdvice(trip);
        }

        // ==========================================
        // TRANSPORT
        // ==========================================

        if(hasAny(q,
            "transport",
            "bus",
            "train",
            "flight",
            "how to reach"))
        {
            return
                getTransportAdvice(trip);
        }

        // ==========================================
        // ACTIVITIES
        // ==========================================

        if(hasAny(q,
            "activity",
            "activities",
            "things to do",
            "what can i do",
            "places to visit"))
        {
            return
                getActivities(trip);
        }

        // ==========================================
        // ITINERARY
        // ==========================================

        if(hasAny(q,
            "itinerary",
            "schedule",
            "day plan",
            "daily plan",
            "create itinerary",
            "make itinerary"))
        {
            return
                generateItinerary(trip);
        }

        // ==========================================
        // BUDGET
        // ==========================================

        if(hasAny(q,
            "budget",
            "cost",
            "expense",
            "expenses",
            "total cost",
            "how much"))
        {
            return
                calculateBudget(trip);
        }

        // ==========================================
        // MY TRIP
        // ==========================================

        if(hasAny(q,
            "my trip",
            "trip details",
            "show my trip",
            "my destination"))
        {
            return
                getTripDetails(trip);
        }

        // ==========================================
        // COMPARE
        // ==========================================

        if(q.contains("compare"))
        {
            return
                compareDestinations(q);
        }

        // ==========================================
        // FOLLOW UP
        // ==========================================

        if(hasAny(q,
            "tell me more",
            "more information",
            "more about it",
            "what else",
            "anything else",
            "continue"))
        {
            return
                answerFollowUp();
        }

        // ==========================================
        // CATEGORY
        // ==========================================

        String category =
            detectCategory(q);

        if(!category.equals(""))
        {
            return
                getCategoryResults(category);
        }

        // ==========================================
        // DESTINATION
        // ==========================================

        Destination destination =
            engine.searchDestination(original);

        if(destination != null)
        {
            lastDestination =
                destination.getName();

            return
                "========== DESTINATION ==========\n\n"
                + "Name       : "
                + destination.getName()
                + "\n"
                + "State      : "
                + destination.getState()
                + "\n"
                + "Type       : "
                + destination.getType()
                + "\n"
                + "Daily Cost : Rs. "
                + destination.getCostPerDay()
                + "\n\n"
                + destination.getDescription()
                + "\n\n"
                + "Categories:\n"
                + destination.getCategories()
                + "\n\n"
                + "Ask me about history, story, food, culture, "
                + "safety or nearby places.";
        }

        return
            "I did not understand the question.\n\n"
            + "Try:\n"
            + "History of Pandharpur\n"
            + "Story of Hampi\n"
            + "Food in Goa\n"
            + "Places near Jaipur\n"
            + "Is solo travel safe?\n"
            + "Give me a budget\n"
            + "Create itinerary";
    }

    // ==========================================
    // FIND DESTINATION
    // ==========================================

    private String findPlace(
        String q,
        Trip trip)
    {
        for(Destination d :
            engine.getAllPlaces())
        {
            if(q.contains(
                d.getName()
                .toLowerCase()))
            {
                lastDestination =
                    d.getName();

                return
                    d.getName();
            }
        }

        if(trip != null)
        {
            lastDestination =
                trip.getDestination();

            return
                trip.getDestination();
        }

        if(!lastDestination.equals(""))
        {
            return
                lastDestination;
        }

        return "";
    }

    // ==========================================
    // CATEGORY
    // ==========================================

    private String detectCategory(
        String q)
    {
        if(hasAny(q,
            "temple",
            "pilgrimage",
            "spiritual",
            "religious"))
        {
            return "Temple";
        }

        if(hasAny(q,
            "wildlife",
            "jungle",
            "safari"))
        {
            return "Wildlife";
        }

        if(hasAny(q,
            "beach",
            "beaches",
            "sea",
            "coastal"))
        {
            return "Beaches";
        }

        if(hasAny(q,
            "mountain",
            "mountains",
            "hill",
            "hills",
            "snow"))
        {
            return "Mountains";
        }

        if(hasAny(q,
            "waterfall",
            "waterfalls"))
        {
            return "Waterfalls";
        }

        if(hasAny(q,
            "lake",
            "lakes"))
        {
            return "Lakes";
        }

        if(hasAny(q,
            "adventure",
            "trek",
            "trekking"))
        {
            return "Adventure";
        }

        if(hasAny(q,
            "fort",
            "forts"))
        {
            return "Forts";
        }

        if(hasAny(q,
            "cave",
            "caves"))
        {
            return "Caves";
        }

        if(hasAny(q,
            "museum",
            "museums"))
        {
            return "Museums";
        }

        if(hasAny(q,
            "culture",
            "cultural"))
        {
            return "Culture";
        }

        if(hasAny(q,
            "food",
            "foodie"))
        {
            return "Food";
        }

        if(hasAny(q,
            "island",
            "islands"))
        {
            return "Islands";
        }

        if(hasAny(q,
            "desert"))
        {
            return "Desert";
        }

        if(hasAny(q,
            "garden",
            "gardens"))
        {
            return "Gardens";
        }

        if(hasAny(q,
            "nature",
            "natural"))
        {
            return "Nature";
        }

        if(hasAny(q,
            "history",
            "historical",
            "heritage"))
        {
            return "Historical";
        }

        return "";
    }

    // ==========================================
    // CATEGORY RESULTS
    // ==========================================

    private String getCategoryResults(
        String category)
    {
        ArrayList<Destination> result =
            engine.getRecommendations(category);

        if(result.size() == 0)
        {
            return
                "No destinations found for "
                + category
                + ".";
        }

        String answer =
            "========== "
            + category.toUpperCase()
            + " DESTINATIONS ==========\n\n";

        int count = 0;

        for(Destination d : result)
        {
            answer +=
                (count + 1)
                + ". "
                + d.getName()
                + " - "
                + d.getState()
                + "\n";

            answer +=
                "   "
                + d.getDescription()
                + "\n\n";

            count++;

            if(count >= 10)
            {
                break;
            }
        }

        return answer;
    }

    // ==========================================
    // TRIP DETAILS
    // ==========================================

    private String getTripDetails(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "No trip has been created yet.";
        }

        return
            "========== YOUR TRIP ==========\n\n"
            + "Destination : "
            + trip.getDestination()
            + "\n"
            + "Days        : "
            + trip.getDays()
            + "\n"
            + "Travellers  : "
            + trip.getTravelers()
            + "\n"
            + "Travel Type : "
            + trip.getTravelType()
            + "\n"
            + "Suggestion  : "
            + trip.getPreference()
            + "\n"
            + "Budget      : Rs. "
            + trip.getBudget()
            + "\n"
            + "Budget Type : "
            + trip.getBudgetType()
            + "\n"
            + "Stay        : "
            + trip.getAccommodationType()
            + "\n"
            + "Food        : "
            + trip.getFoodPreference()
            + "\n"
            + "Activity    : "
            + trip.getActivityPreference();
    }

    // ==========================================
    // BUDGET
    // ==========================================

    private String calculateBudget(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "Please create a trip first.";
        }

        BudgetCalculator calculator =
            new BudgetCalculator();

        return
            calculator.getBudgetBreakdown(trip);
    }

    // ==========================================
    // ACCOMMODATION
    // ==========================================

    private String getAccommodationAdvice(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "Create a trip first.";
        }

        return
            "========== ACCOMMODATION ==========\n\n"
            + "Selected: "
            + trip.getAccommodationType()
            + "\n\n"
            + "Hostel   : useful for budget travel.\n"
            + "Hotel    : standard comfort.\n"
            + "Resort   : leisure-focused stay.\n"
            + "Homestay : local-style experience.\n\n"
            + "Check recent reviews, location and booking conditions.";
    }

    // ==========================================
    // TRANSPORT
    // ==========================================

    private String getTransportAdvice(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "Create a trip first.";
        }

        return
            "========== TRANSPORT ==========\n\n"
            + "Destination: "
            + trip.getDestination()
            + "\n\n"
            + "Compare train, bus and flight options where available.\n"
            + "For local travel, use reliable transport options.\n\n"
            + "Live transport schedules are not available offline.";
    }

    // ==========================================
    // ACTIVITIES
    // ==========================================

    private String getActivities(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "Create a trip first.";
        }

        Destination d =
            engine.searchDestination(
                trip.getDestination());

        if(d == null)
        {
            return
                "Destination information is not available.";
        }

        return
            "========== ACTIVITIES ==========\n\n"
            + d.getName()
            + "\n\n"
            + "Categories:\n"
            + d.getCategories()
            + "\n\n"
            + d.getDescription();
    }

    // ==========================================
    // ITINERARY
    // ==========================================

    private String generateItinerary(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "Please create a trip first.";
        }

        Destination d =
            engine.searchDestination(
                trip.getDestination());

        if(d == null)
        {
            return
                "Destination information is not available.";
        }

        ArrayList<Destination> list =
            new ArrayList<Destination>();

        list.add(d);

        ItineraryGenerator generator =
            new ItineraryGenerator();

        return
            generator.generate(
                trip,
                list);
    }

    // ==========================================
    // PACKING
    // ==========================================

    private String getPackingAdvice(
        Trip trip)
    {
        String destination =
            trip == null
            ? "your destination"
            : trip.getDestination();

        return
            "========== PACKING LIST ==========\n\n"
            + "Destination: "
            + destination
            + "\n\n"
            + "• Identity documents\n"
            + "• Booking details\n"
            + "• Phone and charger\n"
            + "• Comfortable clothes\n"
            + "• Personal hygiene items\n"
            + "• Necessary medicines\n"
            + "• Water bottle\n"
            + "• Emergency contacts\n"
            + "• Weather-appropriate items";
    }

    // ==========================================
    // SAFETY
    // ==========================================

    private String getSafetyAdvice(
        Trip trip)
    {
        String destination =
            trip == null
            ? "your destination"
            : trip.getDestination();

        return
            "========== TRAVEL SAFETY ==========\n\n"
            + "Destination: "
            + destination
            + "\n\n"
            + "Keep important documents secure.\n"
            + "Use trusted accommodation and transport.\n"
            + "Stay aware of your surroundings.\n"
            + "Keep emergency contacts available.\n"
            + "Avoid isolated areas when appropriate.\n"
            + "Check current local advisories before travelling.\n\n"
            + "This offline application does not provide live incident data.";
    }

    // ==========================================
    // CRIME
    // ==========================================

    private String getCrimeAdvice(
        Trip trip)
    {
        String destination =
            trip == null
            ? "the destination"
            : trip.getDestination();

        return
            "========== SAFETY / CRIME ==========\n\n"
            + "Destination: "
            + destination
            + "\n\n"
            + "This offline chatbot does not contain live or official "
            + "crime statistics.\n\n"
            + "For current information, check official government "
            + "or police sources before travelling.";
    }

    // ==========================================
    // BEFORE TRIP
    // ==========================================

    private String getBeforeTripAdvice()
    {
        return
            "========== BEFORE YOUR TRIP ==========\n\n"
            + "1. Confirm destination and dates.\n"
            + "2. Check current weather.\n"
            + "3. Confirm transportation.\n"
            + "4. Confirm accommodation.\n"
            + "5. Prepare important documents.\n"
            + "6. Save emergency contacts.\n"
            + "7. Prepare a realistic budget.\n"
            + "8. Pack according to destination and season.\n"
            + "9. Save booking information offline.\n"
            + "10. Share your basic itinerary with a trusted person.";
    }

    // ==========================================
    // SOLO
    // ==========================================

    private String getSoloAdvice(
        Trip trip)
    {
        String destination =
            trip == null
            ? "your destination"
            : trip.getDestination();

        return
            "========== SOLO TRAVEL ==========\n\n"
            + "For "
            + destination
            + ":\n\n"
            + "Plan your route in advance.\n"
            + "Choose established accommodation.\n"
            + "Keep important contacts available.\n"
            + "Keep someone informed of your itinerary.\n"
            + "Protect your valuables.\n"
            + "Check current local conditions before travelling.";
    }

    // ==========================================
    // FAMILY
    // ==========================================

    private String getFamilyAdvice(
        Trip trip)
    {
        String destination =
            trip == null
            ? "the destination"
            : trip.getDestination();

        return
            "========== FAMILY TRAVEL ==========\n\n"
            + "For "
            + destination
            + ":\n\n"
            + "Choose comfortable accommodation.\n"
            + "Keep the schedule realistic.\n"
            + "Include rest breaks.\n"
            + "Carry important documents.\n"
            + "Choose attractions suitable for everyone.";
    }

    // ==========================================
    // FRIENDS
    // ==========================================

    private String getFriendsAdvice(
        Trip trip)
    {
        return
            "========== FRIENDS TRIP ==========\n\n"
            + "Decide the common budget.\n"
            + "Divide expenses clearly.\n"
            + "Agree on major activities.\n"
            + "Keep a shared itinerary.\n"
            + "Maintain emergency contacts.";
    }

    // ==========================================
    // COMPARISON
    // ==========================================

    private String compareDestinations(
        String q)
    {
        ArrayList<Destination> matches =
            new ArrayList<Destination>();

        for(Destination d :
            engine.getAllPlaces())
        {
            if(q.contains(
                d.getName()
                .toLowerCase()))
            {
                matches.add(d);
            }
        }

        if(matches.size() < 2)
        {
            return
                "Type two destinations.\n"
                + "Example: Compare Goa and Manali";
        }

        Destination a =
            matches.get(0);

        Destination b =
            matches.get(1);

        return
            "========== COMPARISON ==========\n\n"
            + a.getName()
            + " - "
            + a.getState()
            + "\n"
            + a.getDescription()
            + "\n"
            + "Daily Cost: Rs. "
            + a.getCostPerDay()
            + "\n\n"
            + "--------------------------------\n\n"
            + b.getName()
            + " - "
            + b.getState()
            + "\n"
            + b.getDescription()
            + "\n"
            + "Daily Cost: Rs. "
            + b.getCostPerDay();
    }

    // ==========================================
    // FOLLOW UP
    // ==========================================

    private String answerFollowUp()
    {
        if(lastDestination.equals(""))
        {
            return
                "Please select or create a trip first.";
        }

        if(lastTopic.equals("history"))
        {
            return
                knowledge.getHistory(lastDestination);
        }

        if(lastTopic.equals("story"))
        {
            return
                knowledge.getStory(lastDestination);
        }

        if(lastTopic.equals("culture"))
        {
            return
                knowledge.getCulture(lastDestination);
        }

        if(lastTopic.equals("food"))
        {
            return
                knowledge.getFood(lastDestination);
        }

        if(lastTopic.equals("nearby"))
        {
            return
                knowledge.getNearby(lastDestination);
        }

        if(lastTopic.equals("festivals"))
        {
            return
                knowledge.getFestivals(lastDestination);
        }

        if(lastTopic.equals("architecture"))
        {
            return
                knowledge.getArchitecture(lastDestination);
        }

        if(lastTopic.equals("nature"))
        {
            return
                knowledge.getNature(lastDestination);
        }

        if(lastTopic.equals("fact"))
        {
            return
                knowledge.getFact(lastDestination);
        }

        return
            "Ask me about "
            + lastDestination
            + "'s history, story, food, culture, "
            + "nearby places, festivals or nature.";
    }

    // ==========================================
    // GREETING
    // ==========================================

    private boolean isGreeting(
        String q)
    {
        return
            q.equals("hi") ||
            q.equals("hii") ||
            q.equals("hiii") ||
            q.equals("hello") ||
            q.equals("helo") ||
            q.equals("hey") ||
            q.equals("heyy") ||
            q.contains("good morning") ||
            q.contains("good afternoon") ||
            q.contains("good evening") ||
            q.contains("good night");
    }

    // ==========================================
    // KEYWORD CHECK
    // ==========================================

    private boolean hasAny(
        String q,
        String... words)
    {
        for(String word : words)
        {
            if(q.contains(word))
            {
                return true;
            }
        }

        return false;
    }
}