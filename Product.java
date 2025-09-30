public class Product {
//String name
//        String description
//        String ID // should never change
//double cost

    String name = "";
    String description = "";
    String ID = "";
    double cost = 0.0;

    /**
     * Constructor for Product.
     *
     * @param name the name of product
     * @param description the description of the product
     * @param ID The unique ID of the product
     * @param cost the cost of the product

     */

    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;

    }

    /**
     * converts object to CSV
     *
     *
     * @return toCSV conversion
     */


    public String toCSV() {
        return name + "," + description + "," + ID + "," + cost;
    }

    /**
     * converts object to JSON
     *
     *
     * @return toJSON conversion
     */

    public String toJSON() {
        return "{"
                + "\"name\":\"" + name + "\","
                + "\"description\":\"" + description + "\","
                + "\"ID\":\"" + ID + "\","
                + "\"cost\":" + cost
                + "}";
    }

    /**
     * converts object to XML
     *
     *
     * @return toXML conversion
     */

    public String toXML() {
        return "<Product>\n"
                + "  <name>" + name + "</name>\n"
                + "  <description>" + description + "</description>\n"
                + "  <ID>" + ID + "</ID>\n"
                + "  <cost>" + cost + "</cost>\n"
                + "</Product>";
    }





}
