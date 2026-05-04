public class Product
{
    private String ID;
    private String name;
    private String description;
    private double cost;

    /**
     * Constructor that sets all fields of the product.
     * @param ID The product ID
     * @param name The name of the product
     * @param description The description of the product
     * @param cost The cost of the product
     */
    public Product(String ID, String name, String description, double cost)
    {
        this.ID = ID;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }
    /**
     * Overloaded constructor that sets only ID and name.
     * @param ID The product ID
     * @param name The name of the product
     */
    public Product(String ID, String name)
    {
        this(ID, name, "", 0.0);
    }

    /**
     * Gets the product ID.
     * @return The ID of the product
     */
    public String getID()
    {
        return ID;
    }
    /**
     * Gets the product name.
     * @return The name of the product
     */
    public String getName()
    {
        return name;
    }
    /**
     * Gets the product description.
     * @return The description of the product
     */
    public String getDescription()
    {
        return description;
    }
    /**
     * Gets the product cost.
     * @return The cost of the product
     */
    public double getCost()
    {
        return cost;
    }
    /**
     * Sets the product name.
     * @param name The new name of the product
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Sets the product description.
     * @param description The new description of the product
     */
    public void setDescription(String description) {
        this.description = description;
    }
    /**
     * Sets the product cost.
     * @param cost The new cost of the product
     */
    public void setCost(double cost) {
        this.cost = cost;
    }

    /**
     * Returns a string representation of the product.
     * @return A string containing product details
     */
    @Override
    public String toString()
    {
        return ID + " " + name + " " + description + " $" + cost;
    }

    /**
     * Converts the product object to a CSV formatted string.
     * @return A CSV string representing the product
     */
    public String toCSV()
    {
        return ID + "," + name + "," + description + "," + cost;
    }
    /**
     * Converts the product object to a JSON formatted string.
     * @return A JSON string representing the product
     */
    public String toJSON()
    {
        return "{\"ID\":\"" + ID + "\", \"name\":\"" + name + "\", \"description\":\"" + description + "\", \"cost\":" + cost + "}";
    }
    /**
     * Converts the product object to an XML formatted string.
     * @return An XML string representing the product
     */
    public String toXML()
    {
        return "<product><ID>" + ID + "</ID><name>" + name + "</name><description>" + description + "</description><cost>" + cost + "</cost></product>";
    }
    /**
     * Compares this product to another object for equality.
     * @param o The object to compare to
     * @return true if the products have the same ID, false otherwise
     */
    @Override
    public boolean equals(Object o)
    {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return ID.equals(product.ID);
    }
    // Constants for fixed-length records
    public static final int NAME_LENGTH = 35;
    public static final int DESCRIPTION_LENGTH = 75;
    public static final int ID_LENGTH = 6;

    // Pads or trims a string to a fixed length
    public static String padString(String str, int length)
    {
        if(str.length() > length)
        {
            return str.substring(0, length);
        }

        while(str.length() < length)
        {
            str += " ";
        }

        return str;
    }
}