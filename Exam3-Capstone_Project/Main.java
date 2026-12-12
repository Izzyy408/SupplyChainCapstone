
import java.util.List;

public class Main {

    private static int passed = 0;
    private static int total = 0;

    private static void check(String testName, boolean result) {
        total++;

        if (result) {
            passed++;
            System.out.println(testName + ": PASS");
        } else {
            System.out.println(testName + ": FAIL");
        }
    }

    public static void main(String[] args) {

        System.out.println("=== PHASE 4: TESTING AND VERIFICATION ===");
        System.out.println();

        // Test 1: Empty supply chain
        SupplyChain empty = new SupplyChain();

        check("Test 1 - Empty Supply Chain",
                empty.findAffectedProducts("Milk").isEmpty());

        // Create supply chain
        SupplyChain chain = new SupplyChain();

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

        List<String> affected =
                chain.findAffectedProducts("Milk");

        // Test 2: Direct contamination
        check("Test 2 - Direct Ingredient Recall",
                affected.contains("Cookies"));

        // Test 3: Indirect contamination
        check("Test 3 - Indirect Ingredient Recall",
                affected.contains("Cake"));

        // Test 4: Nonexistent ingredient
        check("Test 4 - Nonexistent Ingredient",
                chain.findAffectedProducts("Sugar").isEmpty());

        // Test 5: Unaffected product
        check("Test 5 - Unaffected Product",
                !affected.contains("Bread"));

        // Test 6: Cycle prevention
        chain.addRelationship("Milk", "Frosting");

        check("Test 6 - Cycle Prevention",
                chain.findAffectedProducts("Sugar").isEmpty());

        // Test 7: Multiple affected products
        List<String> results =
                chain.findAffectedProducts("Milk");

        check("Test 7 - Multiple Affected Products",
                results.size() == 2
                && results.contains("Cake")
                && results.contains("Cookies"));

        System.out.println();
        System.out.println("Total Passed: " + passed + "/" + total);
        System.out.println("Total Failed: " + (total - passed));
    }
}
