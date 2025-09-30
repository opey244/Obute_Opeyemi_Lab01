import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    Person person;

    @BeforeEach
    void setUp() {
        // Sample person
        person = new Person("John", "Doe", "123456", "Mr.", 1990);
    }

    @Test
    void testFullName() {
        assertEquals("John Doe", person.fullName(), "fullName() should return firstName + ' ' + lastName");
    }

    @Test
    void testFormalName() {
        assertEquals("Mr. John Doe", person.formalName(), "formalName() should return title + ' ' + fullName()");
    }

    @Test
    void testGetAgeCurrentYear() {
        int currentYear = Year.now().getValue();
        assertEquals(String.valueOf(currentYear - 1990), person.getAge(), "getAge() should calculate age correctly for current year");
    }

    @Test
    void testGetAgeSpecifiedYear() {
        assertEquals("30", person.getAge(2020), "getAge(2020) should return 30");
        assertEquals("50", person.getAge(2040), "getAge(2040) should return 50");
    }

    @Test
    void testToCSV() {
        String expectedCSV = "John,Doe,123456,Mr.,1990";
        assertEquals(expectedCSV, person.toCSV(), "toCSV() should return CSV formatted string");
    }

    @Test
    void testToJSON() {
        String expectedJSON = "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"ID\":\"123456\",\"title\":\"Mr.\",\"YOB\":1990}";
        assertEquals(expectedJSON, person.toJSON(), "toJSON() should return correct JSON string");
    }

    @Test
    void testToXML() {
        String expectedXML = "<Person><firstName>John</firstName><lastName>Doe</lastName><ID>123456</ID><title>Mr.</title><YOB>1990</YOB></Person>";
        assertEquals(expectedXML, person.toXML(), "toXML() should return correct XML string");
    }

    @Test
    void testConstructor() {
        assertEquals("John", person.firstName);
        assertEquals("Doe", person.lastName);
        assertEquals("123456", person.ID);
        assertEquals("Mr.", person.title);
        assertEquals(1990, person.YOB);
    }
    @Test
    void testSetters() {
        person.firstName = "Jane";
        person.lastName = "Smith";
        person.title = "Dr.";

        assertEquals("Jane", person.firstName);
        assertEquals("Smith", person.lastName);
        assertEquals("Dr.", person.title);
    }


    @org.junit.jupiter.api.Test
    void fullName() {
    }

    @org.junit.jupiter.api.Test
    void formalName() {
    }

    @org.junit.jupiter.api.Test
    void getAge() {
    }

    @org.junit.jupiter.api.Test
    void testGetAge() {
    }

    @org.junit.jupiter.api.Test
    void toCSV() {
    }

    @org.junit.jupiter.api.Test
    void toJSON() {
    }

    @org.junit.jupiter.api.Test
    void toXML() {
    }
}