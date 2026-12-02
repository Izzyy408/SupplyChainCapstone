
import java.util.ArrayList;
import java.util.List;

public class IngredientNode {

    private String name;
    private String type;
    private List<IngredientNode> children;

    public IngredientNode(String name, String type) {
        this.name = name;
        this.type = type;
        this.children = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public List<IngredientNode> getChildren() {
        return children;
    }

    public void addChild(IngredientNode child) {
        children.add(child);
    }

    @Override
    public String toString() {
        return name + " (" + type + ")";
    }
}