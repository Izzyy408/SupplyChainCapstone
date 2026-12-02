
import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SupplyChain {

    private HashMap<String, IngredientNode> nodes;

    public SupplyChain() {
        nodes = new HashMap<>();
    }

    public void addNode(String name, String type) {
        nodes.putIfAbsent(name, new IngredientNode(name, type));
    }

    public IngredientNode getNode(String name) {
        return nodes.get(name);
    }

    public void addRelationship(String parent, String child) {
        IngredientNode parentNode = nodes.get(parent);
        IngredientNode childNode = nodes.get(child);

        if (parentNode != null && childNode != null) {
            parentNode.addChild(childNode);
        }
    }

    public List<String> findAffectedProducts(String ingredient) {
        List<String> affectedProducts = new ArrayList<>();

        for (IngredientNode node : nodes.values()) {
            if (node.getType().equalsIgnoreCase("Product")) {
                if (containsIngredient(node, ingredient, new HashSet<>())) {
                    affectedProducts.add(node.getName());
                }
            }
        }

        return affectedProducts;
    }

    private boolean containsIngredient(IngredientNode node,
                                       String ingredient,
                                       Set<IngredientNode> visited) {

        if (!visited.add(node)) {
            return false;
        }

        if (node.getName().equalsIgnoreCase(ingredient)) {
            return true;
        }

        for (IngredientNode child : node.getChildren()) {
            if (containsIngredient(child, ingredient, visited)) {
                return true;
            }
        }

        return false;
    }
}