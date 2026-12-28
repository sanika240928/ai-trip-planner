public class BudgetCalculator
{
    // ==========================================
    // OLD COMPATIBLE METHODS
    // ==========================================

    public double calculateHotelCost(
        int days,
        int travelers)
    {
        return days * 1000 * travelers;
    }

    public double calculateFoodCost(
        int days,
        int travelers)
    {
        return days * 500 * travelers;
    }

    public double calculateTravelCost(
        int travelers)
    {
        return travelers * 1400;
    }

    public double calculateActivityCost(
        int days,
        int travelers)
    {
        return days * 350 * travelers;
    }

    // ==========================================
    // ACCOMMODATION
    // ==========================================

    public double calculateAccommodationCost(
        Trip trip)
    {
        double rate = 1200;

        String type =
            trip.getAccommodationType();

        if(type.equalsIgnoreCase("Hostel"))
        {
            rate = 500;
        }
        else if(type.equalsIgnoreCase("Homestay"))
        {
            rate = 800;
        }
        else if(type.equalsIgnoreCase("Resort"))
        {
            rate = 2500;
        }

        return
            trip.getDays()
            *
            trip.getTravelers()
            *
            rate;
    }

    // ==========================================
    // FOOD
    // ==========================================

    public double calculateFoodCost(
        Trip trip)
    {
        double rate = 550;

        String food =
            trip.getFoodPreference();

        if(food.equalsIgnoreCase("Vegetarian"))
        {
            rate = 450;
        }
        else if(food.equalsIgnoreCase("Local Food"))
        {
            rate = 500;
        }
        else if(food.equalsIgnoreCase("Street Food"))
        {
            rate = 300;
        }

        return
            trip.getDays()
            *
            trip.getTravelers()
            *
            rate;
    }

    // ==========================================
    // TRAVEL
    // ==========================================

    public double calculateTravelCost(
        Trip trip)
    {
        double rate = 1400;

        String type =
            trip.getBudgetType();

        if(type.equalsIgnoreCase("Budget"))
        {
            rate = 800;
        }
        else if(type.equalsIgnoreCase("Luxury"))
        {
            rate = 2500;
        }

        return
            trip.getTravelers()
            *
            rate;
    }

    // ==========================================
    // ACTIVITIES
    // ==========================================

    public double calculateActivityCost(
        Trip trip)
    {
        double rate = 350;

        String activity =
            trip.getActivityPreference();

        if(activity.equalsIgnoreCase("Adventure"))
        {
            rate = 900;
        }
        else if(activity.equalsIgnoreCase("Relaxation"))
        {
            rate = 200;
        }
        else if(activity.equalsIgnoreCase("Food"))
        {
            rate = 500;
        }
        else if(activity.equalsIgnoreCase("Sightseeing"))
        {
            rate = 400;
        }

        return
            trip.getDays()
            *
            trip.getTravelers()
            *
            rate;
    }

    // ==========================================
    // TOTAL
    // ==========================================

    public double calculateTotal(
        Trip trip)
    {
        return
            calculateAccommodationCost(trip)
            +
            calculateFoodCost(trip)
            +
            calculateTravelCost(trip)
            +
            calculateActivityCost(trip);
    }

    // ==========================================
    // REPORT
    // ==========================================

    public String getBudgetBreakdown(
        Trip trip)
    {
        if(trip == null)
        {
            return
                "Please create a trip first.";
        }

        double accommodation =
            calculateAccommodationCost(trip);

        double food =
            calculateFoodCost(trip);

        double travel =
            calculateTravelCost(trip);

        double activities =
            calculateActivityCost(trip);

        double total =
            accommodation
            +
            food
            +
            travel
            +
            activities;

        double budget =
            trip.getBudget();

        double difference =
            budget - total;

        String status;

        if(difference >= 0)
        {
            status =
                "WITHIN YOUR PLANNED BUDGET";
        }
        else
        {
            status =
                "ABOVE YOUR PLANNED BUDGET";
        }

        return
            "============================================\n"
            + "          AI TRIP BUDGET REPORT\n"
            + "============================================\n\n"

            + "Destination     : "
            + trip.getDestination()
            + "\n"

            + "Days            : "
            + trip.getDays()
            + "\n"

            + "Travellers      : "
            + trip.getTravelers()
            + "\n"

            + "Travel Type     : "
            + trip.getTravelType()
            + "\n"

            + "Budget Type     : "
            + trip.getBudgetType()
            + "\n"

            + "Accommodation   : "
            + trip.getAccommodationType()
            + "\n"

            + "Food Preference : "
            + trip.getFoodPreference()
            + "\n"

            + "Activity Type   : "
            + trip.getActivityPreference()
            + "\n\n"

            + "--------------------------------------------\n"

            + "Accommodation   : Rs. "
            + String.format("%.2f",accommodation)
            + "\n"

            + "Food            : Rs. "
            + String.format("%.2f",food)
            + "\n"

            + "Travel          : Rs. "
            + String.format("%.2f",travel)
            + "\n"

            + "Activities      : Rs. "
            + String.format("%.2f",activities)
            + "\n"

            + "--------------------------------------------\n"

            + "Estimated Total : Rs. "
            + String.format("%.2f",total)
            + "\n"

            + "Your Budget     : Rs. "
            + String.format("%.2f",budget)
            + "\n\n"

            + "Difference      : Rs. "
            + String.format(
                "%.2f",
                Math.abs(difference))
            + "\n"

            + "Status          : "
            + status
            + "\n\n"

            + "This is an estimated offline calculation.";
    }
}