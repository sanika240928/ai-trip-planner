public class Trip
{
    private String destination;
    private int days;
    private int travelers;
    private double budget;
    private String preference;

    private String travelType;
    private String budgetType;
    private String accommodationType;
    private String foodPreference;
    private String activityPreference;

    // =====================================================
    // 5 PARAMETER CONSTRUCTOR
    // =====================================================

    public Trip(
        String destination,
        int days,
        int travelers,
        double budget,
        String preference)
    {
        this.destination = destination;
        this.days = days;
        this.travelers = travelers;
        this.budget = budget;
        this.preference = preference;

        if(travelers == 1)
        {
            this.travelType = "Solo";
        }
        else
        {
            this.travelType = "Family";
        }

        this.budgetType = "Moderate";
        this.accommodationType = "Hotel";
        this.foodPreference = "Any";
        this.activityPreference = "Mixed";
    }

    // =====================================================
    // 10 PARAMETER CONSTRUCTOR
    // =====================================================

    public Trip(
        String destination,
        int days,
        int travelers,
        double budget,
        String preference,
        String travelType,
        String budgetType,
        String accommodationType,
        String foodPreference,
        String activityPreference)
    {
        this.destination = destination;
        this.days = days;
        this.travelers = travelers;
        this.budget = budget;
        this.preference = preference;
        this.travelType = travelType;
        this.budgetType = budgetType;
        this.accommodationType = accommodationType;
        this.foodPreference = foodPreference;
        this.activityPreference = activityPreference;
    }

    // =====================================================
    // GET DESTINATION
    // =====================================================

    public String getDestination()
    {
        return destination;
    }

    // =====================================================
    // GET DAYS
    // =====================================================

    public int getDays()
    {
        return days;
    }

    // =====================================================
    // GET TRAVELLERS
    // =====================================================

    public int getTravelers()
    {
        return travelers;
    }

    // =====================================================
    // GET BUDGET
    // =====================================================

    public double getBudget()
    {
        return budget;
    }

    // =====================================================
    // GET PREFERENCE
    // =====================================================

    public String getPreference()
    {
        return preference;
    }

    // =====================================================
    // GET TRAVEL TYPE
    // =====================================================

    public String getTravelType()
    {
        return travelType;
    }

    // =====================================================
    // GET BUDGET TYPE
    // =====================================================

    public String getBudgetType()
    {
        return budgetType;
    }

    // =====================================================
    // GET ACCOMMODATION
    // =====================================================

    public String getAccommodationType()
    {
        return accommodationType;
    }

    // =====================================================
    // GET FOOD
    // =====================================================

    public String getFoodPreference()
    {
        return foodPreference;
    }

    // =====================================================
    // GET ACTIVITY
    // =====================================================

    public String getActivityPreference()
    {
        return activityPreference;
    }

    // =====================================================
    // SET TRAVEL TYPE
    // =====================================================

    public void setTravelType(
        String value)
    {
        travelType = value;
    }

    // =====================================================
    // SET BUDGET TYPE
    // =====================================================

    public void setBudgetType(
        String value)
    {
        budgetType = value;
    }

    // =====================================================
    // SET ACCOMMODATION
    // =====================================================

    public void setAccommodationType(
        String value)
    {
        accommodationType = value;
    }

    // =====================================================
    // SET FOOD
    // =====================================================

    public void setFoodPreference(
        String value)
    {
        foodPreference = value;
    }

    // =====================================================
    // SET ACTIVITY
    // =====================================================

    public void setActivityPreference(
        String value)
    {
        activityPreference = value;
    }

    // =====================================================
    // SET DESTINATION
    // =====================================================

    public void setDestination(
        String value)
    {
        destination = value;
    }

    // =====================================================
    // SET DAYS
    // =====================================================

    public void setDays(
        int value)
    {
        days = value;
    }

    // =====================================================
    // SET TRAVELLERS
    // =====================================================

    public void setTravelers(
        int value)
    {
        travelers = value;
    }

    // =====================================================
    // SET BUDGET
    // =====================================================

    public void setBudget(
        double value)
    {
        budget = value;
    }

    // =====================================================
    // SET PREFERENCE
    // =====================================================

    public void setPreference(
        String value)
    {
        preference = value;
    }
}