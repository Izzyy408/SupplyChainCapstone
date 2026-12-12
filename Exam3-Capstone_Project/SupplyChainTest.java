
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class SupplyChainTest {

    private SupplyChain chain;

    @BeforeEach
    public void setUp() {
        chain = new SupplyChain();

        chain.addNode("Cake", "Product");
        chain.addNode("Cookies", "Product");
        chain.addNode("Bread", "Product");
        chain.addNode("Frosting", "Ingredient");
        chain.addNode("Milk", "Ingredient");
        chain.addNode("Flour", "Ingredient");

        chain.addRelationship("Cake", "Frosting");
        chain.addRelationship("Frosting", "Milk");
        chain.addRelationship("Cookies", "Milk");
        chain.addRelationship("Bread", "Flour");
    }

    // Boundary test
    @Test
    public void testEmptySupplyChain() {
        SupplyChain empty = new SupplyChain();

        assertTrue(
            empty.findAffectedProducts("Milk").isEmpty()
        );
    }

    // Logic validation
    @Test
    public void testDirectIngredientRecall() {
        assertTrue(
            chain.findAffectedProducts("Milk")
                 .contains("Cookies")
        );
    }

    // Recursive DFS validation
    @Test
    public void testIndirectIngredientRecall() {
        assertTrue(
            chain.findAffectedProducts("Milk")
                 .contains("Cake")
        );
    }

    // Edge case
    @Test
    public void testNonexistentIngredient() {
        assertTrue(
            chain.findAffectedProducts("Sugar").isEmpty()
        );
    }

    @Test
    public void testUnaffectedProduct() {
        assertFalse(
            chain.findAffectedProducts("Milk")
                 .contains("Bread")
        );
    }

    // Cycle prevention
    @Test
    public void testCyclePrevention() {
        chain.addRelationship("Milk", "Frosting");

        assertTrue(
            chain.findAffectedProducts("Sugar").isEmpty()
        );
    }

    @Test
    public void testMultipleAffectedProducts() {
        List<String> results =
                chain.findAffectedProducts("Milk");

        assertEquals(2, results.size());
        assertTrue(results.contains("Cake"));
        assertTrue(results.contains("Cookies"));
    }
}