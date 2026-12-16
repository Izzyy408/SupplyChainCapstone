
# Capstone Project: Supply Chain Traceability & Product Recall

## Phase 1: Requirements & Design

**Project Track:** Option D - Trees & Hierarchies

## 1. Project Overview

The purpose of this project is to develop a Java application
that helps food companies identify products containing
contaminated raw materials.

Food products are often made from multiple ingredients and
sub-assemblies. When a supplier reports a contaminated
ingredient, identifying every affected finished product
manually can be difficult and time-consuming.

My application will use a hierarchical tree structure to
organize finished products, intermediate ingredients, and
raw materials. Recursive traversal will allow the system
to identify ingredients and determine which products need
to be recalled.

## 2. Functional Requirements

The application will be designed to:

- Register finished food products.
- Construct multi-level product trees.
- Add intermediate ingredients and raw materials.
- Look up finished products by name.
- Recursively list all raw materials in a finished product.
- Identify affected products using the flagRecall() method.
- Return each affected finished product only once.
- Handle missing products and empty product collections.

## 3. Example Product Hierarchy

    Chicken Spinach Pasta
    ├── Pasta Mix
    │   ├── Pasta
    │   └── Spinach
    └── Chicken Sauce
        ├── Chicken
        └── Cream

    Spinach Salad
    ├── Vegetable Mix
    │   ├── Spinach
    │   └── Carrots
    └── Salad Dressing
        ├── Olive Oil
        └── Vinegar

    Beef Rice Bowl
    ├── Beef Mix
    │   ├── Beef
    │   └── Onions
    └── Rice Mix
        ├── Rice
        └── Salt

If spinach is reported as contaminated, the application
should identify Chicken Spinach Pasta and Spinach Salad
as affected products. Beef Rice Bowl should remain
unaffected.

## 4. UML Class Diagram
```mermaid
classDiagram
    class IngredientNode {
        -String name
        -String type
        -List~IngredientNode~ children
        +IngredientNode(String name, String type)
        +getName() String
        +getType() String
        +getChildren() List~IngredientNode~
        +addChild(IngredientNode child) void
        +toString() String
    }

    class SupplyChain {
        -HashMap~String, IngredientNode~ nodes
        +SupplyChain()
        +addNode(String name, String type) void
        +getNode(String name) IngredientNode
        +addRelationship(String parent, String child) void
        +findAffectedProducts(String ingredient) List~String~
        -containsIngredient(IngredientNode node, String ingredient, Set~IngredientNode~ visited) boolean
    }

    class Main {
        +main(String[] args) void
    }

    class SupplyChainTest {
        -SupplyChain chain
        +setUp() void
    }

    Main ..> SupplyChain : uses
    SupplyChain "1" --> "0..*" IngredientNode : manages
    IngredientNode "0..*" --> "0..*" IngredientNode : dependencies
    SupplyChainTest ..> SupplyChain : tests
```
### Class Responsibilities

#### IngredientNode

Represents a finished product, intermediate ingredient,
or raw material. Each node contains a name, a type,
and a list of child nodes.

Raw materials are leaf nodes and do not have children.
Each child belongs to one parent, and cycles are not allowed.

#### SupplyChain

Manages the collection of finished products and provides
methods for product registration, ingredient lookup,
recursive traversal, and product recall searches.

#### Main

Serves as the driver class that will demonstrate the
application using realistic food contamination scenarios
in a later development phase.

## 5. Data Structure Selection

### Hierarchical Tree

A tree was selected because food products naturally
contain multiple levels of ingredients. Unlike a binary
tree, a general tree allows each node to have more than
two children.

This provides a flexible way to represent complex food
products and their individual components.

### ArrayList and List

Each IngredientNode will contain a List of child nodes,
implemented using an ArrayList.

ArrayList was selected because it supports dynamic
storage, efficient iteration, and amortized O(1)
insertion at the end of the list.

ArrayList will also be used to store raw material
search results and affected product names.

### HashMap

A HashMap<String, IngredientNode> will store finished
products using their names as unique keys.

HashMap was selected because it provides average O(1)
lookup and insertion. This allows the application to
locate a finished product without searching through
every product tree.

### Recursive Depth-First Search

Recursive depth-first search will be used to traverse
each product hierarchy.

The algorithm will visit a node and recursively examine
its children until it reaches the raw materials.

For product recalls, the search can stop exploring an
individual product as soon as the contaminated raw
material is found.

## 6. Big-O Expectations

| Operation | Time Complexity | Explanation |
| --- | --- | --- |
| Register a finished product | O(1) average | HashMap insertion |
| Look up a finished product | O(1) average | HashMap lookup |
| Add a child node | O(1) amortized | ArrayList append |
| Construct one product tree | O(n) | Create and connect all nodes |
| List all raw materials | O(n) | Traverse the product tree |
| Search one product | O(n) worst case | May visit every node |
| Flag all affected products | O(N) worst case | Search all product trees |

Where:

- n = Number of nodes in one product tree.
- N = Total number of nodes across all product trees.
- h = Maximum height of a product tree.

Recursive traversal requires O(h) auxiliary stack space.
In the worst case, an unbalanced tree may require O(n)
stack space.

The overall storage requirement is O(N), excluding
temporary search results.

## 7. Expected Behavior and Edge Cases

- If a contaminated ingredient exists in multiple
  products, all affected products will be returned.
- If an ingredient appears multiple times in one product,
  that product will only appear once in the recall results.
- If no products contain the contaminated ingredient,
  an empty result list will be returned.
- If the product collection is empty, the recall search
  will return an empty result list.
- If a requested product does not exist, the application
  will handle the missing product without crashing.

## 8. Design Assumptions

Finished product names will be unique. Each product
will have its own ingredient tree.

The application will identify recalls by raw material
name rather than supplier identification or batch number.

The initial design prioritizes simplicity and recursive
tree traversal. Recall searches may require examining
all product trees, so they are not constant-time
operations.

## 9. Conclusion

For this project, I selected trees, ArrayList, and
HashMap because they provide an efficient and organized
way to represent food product hierarchies.

By combining these data structures with recursive
traversal, the application will be able to identify raw
materials and determine which finished products are
affected by contamination.

This design provides the foundation for implementing
the Java classes and algorithms in the upcoming phases
of the Software Development Life Cycle.

## 10. Final Implementation and Design Evolution

During the implementation phase, the original hierarchical tree design evolved into a directed graph structure to support shared ingredient dependencies between multiple finished products.

The final SupplyChain class uses a HashMap to store all ingredient and product nodes. Relationships between nodes are established using the addRelationship() method.

The original flagRecall() method was implemented as findAffectedProducts(), which uses recursive Depth-First Search to identify direct and indirect ingredient dependencies.

A HashSet was introduced to track visited nodes during each traversal. This prevents infinite recursion when circular dependencies are present.

### Final Time Complexity

- Node insertion: O(1) expected.
- Node retrieval: O(1) expected.
- Visited-node checking: O(1) expected.
- DFS traversal for one product: O(V + E).
- Complete affected-product search: O(V + P(V + E)).
- Auxiliary search space: O(V), excluding the returned results.

V represents the number of vertices, E represents the number of edges, and P represents the number of finished products.

The final implementation prioritizes correctness, simplicity, and cycle-safe traversal. A trade-off is that separate searches for each product may revisit shared dependencies.

### Final Verification

The completed application was verified using both the Main.java driver and JUnit 5 automated tests.

- Main.java: 7 out of 7 tests passed.
- JUnit: 7 out of 7 tests passed.
- Failed tests: 0.

The test scenarios include empty supply chains, direct and indirect recalls, nonexistent ingredients, unaffected products, cycle prevention, and multiple affected products.