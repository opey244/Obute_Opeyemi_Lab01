/**
 * Person class represents a person with basic identifying information.
 */
public class Person {
    String firstName;
    String lastName;
    String ID;    // should never change sequence of digits
    String title; // prefix such as Mr., Mrs., Ms., Dr., etc.
    int YOB;      // Year of birth, must be 1940–2010


    /**
     * Constructor for Person.
     *
     * @param firstName The first name of the person
     * @param lastName The last name of the person
     * @param ID The unique ID of the person
     * @param title The title/prefix of the person
     * @param YOB The year of birth of the person (1940–2010)
     */
    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        this.YOB = YOB;
    }

    /**
     * Returns the full name of the person.
     *
     * @return firstName + " " + lastName
     */
    public String fullName() {
        return firstName + " " + lastName;
    }

    /**
     * Returns the formal name of the person.
     *
     * @return title + " " + fullName
     */
    public String formalName() {
        return title + " " + fullName();
    }

    /**
     * Calculates the person's age in the current year.
     *
     * @return the current age
     */
    public String getAge() {
        int currentYear = java.time.Year.now().getValue();
        return String.valueOf(currentYear - YOB);
    }

    /**
     * Calculates the person's age in a given year.
     *
     * @param year the year in which to calculate the age
     * @return the age in the specified year
     */
    public String getAge(int year) {
        return String.valueOf(year - YOB);
    }

    /**
     * converts object to CSV
     *
     *
     * @return toCSV conversion
     */

    public String toCSV() {

        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;

    }

    /**
     * converts object to JSON
     *
     *
     * @return toJSON conversion
     */


    public String toJSON() {
        return "{"
                + "\"firstName\":\"" + firstName + "\","
                + "\"lastName\":\"" + lastName + "\","
                + "\"ID\":\"" + ID + "\","
                + "\"title\":\"" + title + "\","
                + "\"YOB\":" + YOB
                + "}";
    }

    /**
     * converts object to XML
     *
     *
     * @return toXML conversion
     */


    public String toXML() {
        return "<Person>"
                + "<firstName>" + firstName + "</firstName>"
                + "<lastName>" + lastName + "</lastName>"
                + "<ID>" + ID + "</ID>"
                + "<title>" + title + "</title>"
                + "<YOB>" + YOB + "</YOB>"
                + "</Person>";
    }


}