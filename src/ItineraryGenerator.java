import java.util.ArrayList;

public class ItineraryGenerator
{
    private PlaceGuide placeGuide = new PlaceGuide();

    public String generate(
        Trip trip,
        ArrayList<Destination> places)
    {
        if(trip == null)
        {
            return "Please create a trip first.";
        }

        if(places == null ||
           places.size() == 0)
        {
            return
                "Destination information is not available.";
        }

        Destination d =
            places.get(0);

        String result =
            "============================================\n"
            + "              SMART ITINERARY\n"
            + "============================================\n\n";

        result +=
            "Destination : "
            + d.getName()
            + "\n";

        result +=
            "State       : "
            + d.getState()
            + "\n";

        result +=
            "Days        : "
            + trip.getDays()
            + "\n";

        result +=
            "Travellers  : "
            + trip.getTravelers()
            + "\n";

        result +=
            "Travel Type : "
            + trip.getTravelType()
            + "\n";

        result +=
            "Suggestion  : "
            + trip.getPreference()
            + "\n";

        result +=
            "Accommodation: "
            + trip.getAccommodationType()
            + "\n";

        result +=
            "Food        : "
            + trip.getFoodPreference()
            + "\n";

        result +=
            "Activity    : "
            + trip.getActivityPreference()
            + "\n\n";

        for(int day = 1;
            day <= trip.getDays();
            day++)
        {
            result +=
                createDayPlan(
                    day,
                    d,
                    trip);
        }

        if(placeGuide.hasGuide(d.getName()))
        {
            result +=
                "Tip - check opening days and timings before you visit, "
                + "as some places close one day a week.\n";
        }

        return result;
    }

    private String createDayPlan(
        int day,
        Destination d,
        Trip trip)
    {
        String result =
            "DAY "
            + day
            + "\n";

        // ---- Specific named places with locations ----
        String m = placeGuide.getPlace(d.getName(), day, 0);
        String a = placeGuide.getPlace(d.getName(), day, 1);
        String e = placeGuide.getPlace(d.getName(), day, 2);

        if(m != null)
        {
            result += "Morning   : " + m + "\n";

            if(a != null)
            {
                result += "Afternoon : " + a + "\n";
            }

            if(e != null)
            {
                result += "Evening   : " + e + "\n";
            }

            return result + "\n";
        }

        if(day == 1)
        {
            result +=
                morningPlan(
                    d,
                    trip)
                + "\n";

            result +=
                afternoonPlan(
                    d,
                    trip)
                + "\n";

            result +=
                eveningPlan(
                    d,
                    trip)
                + "\n\n";

            return result;
        }

        if(day == 2)
        {
            result +=
                secondMorning(
                    d,
                    trip)
                + "\n";

            result +=
                secondAfternoon(
                    d,
                    trip)
                + "\n";

            result +=
                secondEvening(
                    d,
                    trip)
                + "\n\n";

            return result;
        }

        if(day == 3)
        {
            result +=
                thirdMorning(
                    d)
                + "\n";

            result +=
                thirdAfternoon(
                    d,
                    trip)
                + "\n";

            result +=
                "Evening   : Relax, final meal and prepare for departure\n\n";

            return result;
        }

        result +=
            extraMorning(d)
            + "\n";

        result +=
            extraAfternoon(d,trip)
            + "\n";

        result +=
            extraEvening(d)
            + "\n\n";

        return result;
    }

    private String morningPlan(
        Destination d,
        Trip trip)
    {
        if(d.hasCategory("Temple"))
        {
            return
                "Morning   : Visit major temple and spiritual attractions";
        }

        if(d.hasCategory("Beaches"))
        {
            return
                "Morning   : Beach sightseeing and coastal exploration";
        }

        if(d.hasCategory("Mountains"))
        {
            return
                "Morning   : Explore mountain viewpoints and scenic areas";
        }

        if(d.hasCategory("Historical"))
        {
            return
                "Morning   : Visit historical and heritage attractions";
        }

        if(d.hasCategory("Wildlife"))
        {
            return
                "Morning   : Nature and wildlife sightseeing";
        }

        return
            "Morning   : Explore major local attractions";
    }

    private String afternoonPlan(
        Destination d,
        Trip trip)
    {
        if(trip.getActivityPreference()
            .equalsIgnoreCase("Adventure"))
        {
            return
                "Afternoon : Adventure and outdoor activity";
        }

        if(d.hasCategory("Historical"))
        {
            return
                "Afternoon : Heritage exploration and photography";
        }

        if(d.hasCategory("Beaches"))
        {
            return
                "Afternoon : Coastal exploration and relaxation";
        }

        return
            "Afternoon : Local sightseeing and exploration";
    }

    private String eveningPlan(
        Destination d,
        Trip trip)
    {
        if(trip.getFoodPreference()
            .equalsIgnoreCase("Street Food"))
        {
            return
                "Evening   : Explore local street food";
        }

        if(trip.getFoodPreference()
            .equalsIgnoreCase("Local Food"))
        {
            return
                "Evening   : Try traditional local cuisine";
        }

        return
            "Evening   : Explore local markets and relax";
    }

    private String secondMorning(
        Destination d,
        Trip trip)
    {
        if(d.hasCategory("Temple"))
        {
            return
                "Morning   : Visit another important spiritual location";
        }

        if(d.hasCategory("Historical"))
        {
            return
                "Morning   : Explore another heritage attraction";
        }

        if(d.hasCategory("Nature"))
        {
            return
                "Morning   : Nature sightseeing and photography";
        }

        return
            "Morning   : Continue local sightseeing";
    }

    private String secondAfternoon(
        Destination d,
        Trip trip)
    {
        if(trip.getActivityPreference()
            .equalsIgnoreCase("Adventure"))
        {
            return
                "Afternoon : Adventure and outdoor activities";
        }

        if(trip.getActivityPreference()
            .equalsIgnoreCase("Relaxation"))
        {
            return
                "Afternoon : Rest and relaxation";
        }

        if(trip.getActivityPreference()
            .equalsIgnoreCase("Food"))
        {
            return
                "Afternoon : Explore local food and cultural areas";
        }

        return
            "Afternoon : Local exploration and sightseeing";
    }

    private String secondEvening(
        Destination d,
        Trip trip)
    {
        if(d.hasCategory("Beaches"))
        {
            return
                "Evening   : Sunset and beachside relaxation";
        }

        if(d.hasCategory("Culture"))
        {
            return
                "Evening   : Experience local culture and food";
        }

        return
            "Evening   : Relax and explore the destination";
    }

    private String thirdMorning(
        Destination d)
    {
        if(d.hasCategory("Temple"))
        {
            return
                "Morning   : Complete remaining pilgrimage activities";
        }

        if(d.hasCategory("Historical"))
        {
            return
                "Morning   : Visit remaining historical attractions";
        }

        if(d.hasCategory("Nature"))
        {
            return
                "Morning   : Final nature sightseeing";
        }

        return
            "Morning   : Explore remaining attractions";
    }

    private String thirdAfternoon(
        Destination d,
        Trip trip)
    {
        return
            "Afternoon : Free time, shopping and local exploration";
    }

    private String extraMorning(
        Destination d)
    {
        if(d.hasCategory("Waterfalls"))
        {
            return
                "Morning   : Visit waterfalls and natural attractions";
        }

        if(d.hasCategory("Wildlife"))
        {
            return
                "Morning   : Wildlife and nature sightseeing";
        }

        if(d.hasCategory("Caves"))
        {
            return
                "Morning   : Explore caves and heritage locations";
        }

        if(d.hasCategory("Lakes"))
        {
            return
                "Morning   : Lakeside sightseeing";
        }

        return
            "Morning   : Explore additional attractions";
    }

    private String extraAfternoon(
        Destination d,
        Trip trip)
    {
        if(d.hasCategory("Adventure"))
        {
            return
                "Afternoon : Outdoor and adventure activities";
        }

        return
            "Afternoon : Local sightseeing and free time";
    }

    private String extraEvening(
        Destination d)
    {
        if(d.hasCategory("Food"))
        {
            return
                "Evening   : Explore local cuisine and markets\n\n";
        }

        return
            "Evening   : Relax and prepare for the next day\n\n";
    }
}