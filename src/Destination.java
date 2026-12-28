public class Destination
{
    private String name;
    private String state;
    private String type;
    private double costPerDay;
    private String description;
    private String categories;

    public Destination(
        String name,
        String state,
        String type,
        double costPerDay,
        String description,
        String categories)
    {
        this.name = name;
        this.state = state;
        this.type = type;
        this.costPerDay = costPerDay;
        this.description = description;
        this.categories = categories;
    }

    public String getName()
    {
        return name;
    }

    public String getState()
    {
        return state;
    }

    public String getType()
    {
        return type;
    }

    public double getCostPerDay()
    {
        return costPerDay;
    }

    public String getDescription()
    {
        return description;
    }

    public String getCategories()
    {
        return categories;
    }

    public boolean hasCategory(String category)
    {
        if(category == null)
        {
            return false;
        }

        return categories
            .toLowerCase()
            .contains(category.toLowerCase());
    }
}