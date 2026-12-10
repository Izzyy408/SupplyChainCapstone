
import java.util.List;
import java.util.HashSet;
import java.util.Arrays;

public class SupplyChainTest {

    public static void main(String[] args) {

        SupplyChain supplyChain = new SupplyChain();

        // Create finished products
        supplyChain.addNode("Chocolate Cake", "Product");
        supplyChain.addNode("Chocolate Cookies", "Product");
        supplyChain.addNode("Vanilla Cake", "Product");

        // Create components and ingredients
        supplyChain.addNode("Chocolate Mix", "Component");
        supplyChain.addNode("Cocoa Powder", "Ingredient");
        supplyChain.addNode("Sugar", "Ingredient");
        supplyChain.addNode("Flour", "Ingredient");

        // Build supply chain relationships
        supplyChain.addRelationship("Chocolate Cake", "Chocolate Mix");
        supplyChain.addRelationship("Chocolate Cookies", "Chocolate Mix");
        supplyChain.addRelationship("Chocolate Mix", "Cocoa Powder");
        supplyChain.addRelationship("Chocolate Mix", "Sugar");
        supplyChain.addRelationship("Vanilla Cake", "Flour");
        supplyChain.addRelationship("Vanilla Cake", "Sugar");

        System.out.println("Phase 3 - DFS Algorithm Testing");
        System.out.println("--------------------------------");

        // Test 1: Indirect contamination
        runTest(supplyChain, "Cocoa Powder",
                "Chocolate Cake", "Chocolate Cookies");

        // Test 2: Direct contamination
        runTest(supplyChain, "Flour", "Vanilla Cake");

        // Test 3: Shared ingredient contamination
        runTest(supplyChain, "Sugar",
                "Chocolate Cake", "Chocolate Cookies", "Vanilla Cake");

        // Test 4: Nonexistent ingredient
        runTest(supplyChain, "Salt");

        // Test 5: Circular relationship
        supplyChain.addRelationship("Chocolate Mix", "Chocolate Cake");
        runTest(supplyChain, "Cocoa Powder",
                "Chocolate Cake", "Chocolate Cookies");
    }

    private static void runTest(SupplyChain supplyChain,
                                String ingredient,
                                String... expected) {

        List<String> affected =
                supplyChain.findAffectedProducts(ingredient);

        boolean passed = affected.size() == expected.length
                && new HashSet<>(affected).equals(
                        new HashSet<>(Arrays.asList(expected)));

        System.out.println("\nTesting ingredient: " + ingredient);
        System.out.println("Affected products: " + affected);
        System.out.println("Total affected: " + affected.size());
        System.out.println("Result: " + (passed ? "PASS" : "FAIL"));
    }
}
