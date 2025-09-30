import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    Product product;

    @BeforeEach
    void setUp() {
        product = new Product("Laptop", "High-end gaming laptop", "P12345", 1499.99);
    }

    @Test
    void testConstructorAndFields() {
        assertEquals("Laptop", product.name, "Name should be set correctly by constructor");
        assertEquals("High-end gaming laptop", product.description, "Description should be set correctly by constructor");
        assertEquals("P12345", product.ID, "ID should be set correctly by constructor");
        assertEquals(1499.99, product.cost, 0.001, "Cost should be set correctly by constructor");
    }

    @Test
    void testToCSV() {
        String expectedCSV = "Laptop,High-end gaming laptop,P12345,1499.99";
        assertEquals(expectedCSV, product.toCSV(), "toCSV() should return CSV formatted string");
    }

    @Test
    void testToJSON() {
        String expectedJSON = "{\"name\":\"Laptop\",\"description\":\"High-end gaming laptop\",\"ID\":\"P12345\",\"cost\":1499.99}";
        assertEquals(expectedJSON, product.toJSON(), "toJSON() should return correct JSON string");
    }

    @Test
    void testToXML() {
        String expectedXML =
                "<Product>\n" +
                        "  <name>Laptop</name>\n" +
                        "  <description>High-end gaming laptop</description>\n" +
                        "  <ID>P12345</ID>\n" +
                        "  <cost>1499.99</cost>\n" +
                        "</Product>";
        assertEquals(expectedXML, product.toXML(), "toXML() should return correct XML string");
    }
}
