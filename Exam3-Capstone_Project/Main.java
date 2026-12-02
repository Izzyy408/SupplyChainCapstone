
import java.util.List;

public class Main {

    public static void main(String[] args) {

        SupplyChain supplyChain = new SupplyChain();

        // Add finished products
        supplyChain.addNode("Chocolate Cake", "Product");
        supplyChain.addNode("Chocolate Cookies", "Product");
        supplyChain.addNode("Vanilla Cake", "Product");

        // Add intermediate ingredients
        supplyChain.addNode("Chocolate Mix", "Component");

        // Add raw ingredients
        supplyChain.addNode("Cocoa Powder", "Ingredient");
        supplyChain.addNode("Sugar", "Ingredient");
        supplyChain.addNode("Flour", "Ingredient");

        // Build the supply chain hierarchy
        supplyChain.addRelationship("Chocolate Cake", "Chocolate Mix");
        supplyChain.addRelationship("Chocolate Cookies", "Chocolate Mix");
        supplyChain.addRelationship("Chocolate Mix", "Cocoa Powder");
        supplyChain.addRelationship("Chocolate Mix", "Sugar");
        supplyChain.addRelationship("Vanilla Cake", "Flour");
        supplyChain.addRelationship("Vanilla Cake", "Sugar");

        // Simulate a contaminated ingredient
        String contaminatedIngredient = "Cocoa Powder";

        System.out.println("Supply Chain Traceability & Product Recall");
        System.out.println("------------------------------------------");
        System.out.println("Contaminated ingredient: " + contaminatedIngredient);

        List<String> affectedProducts =
                supplyChain.findAffectedProducts(contaminatedIngredient);

        System.out.println("\nProducts requiring recall:");

        for (String product : affectedProducts) {
            System.out.println("- " + product);
        }

        System.out.println("\nTotal affected products: "
                + affectedProducts.size());
    }
}