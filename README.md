# Supply Chain Dependency Tracker

**Author:** Isabel González  
**Course:** Data Structures  
**Project:** Final Capstone Project

## Project Overview

The Supply Chain Dependency Tracker is a Java application designed to identify products affected by an ingredient recall. In a real-world supply chain, multiple products may depend on the same ingredient, either directly or indirectly.

This application uses a graph data structure to represent relationships between ingredients and products and determines which products are affected when an ingredient is recalled.

## Project Architecture

- **IngredientNode.java:** Represents individual ingredients and products and their dependency relationships.
- **SupplyChain.java:** Manages the graph and implements the search algorithm.
- **Main.java:** Demonstrates the program and verifies seven test scenarios.
- **SupplyChainTest.java:** Contains automated JUnit tests.
- **DESIGN.md:** Contains project requirements, architecture, and design documentation.
- **lib:** Contains the JUnit testing library.

## Data Structures

The application uses the following Java collections:

- **HashMap:** Stores nodes by name and provides efficient insertion and retrieval.
- **ArrayList:** Stores the results of affected product searches.
- **HashSet:** Tracks visited nodes during graph traversal to prevent infinite recursion caused by circular dependencies.
- **List and Set:** Provide flexible collection interfaces.

## Algorithm

The application uses recursive Depth-First Search (DFS) to identify direct and indirect ingredient dependencies.

The findAffectedProducts method examines each product in the supply chain and calls the containsIngredient method to determine whether the product depends on the recalled ingredient.

A HashSet tracks visited nodes during each search, preventing repeated visits and infinite recursion when circular dependencies exist.

## Time Complexity

| Operation | Time Complexity |
|---|---|
| Add a node | O(1) expected |
| Retrieve a node | O(1) expected |
| Check a visited node | O(1) expected |
| DFS traversal per product | O(V + E) |
| Find all affected products | O(V + P(V + E)) |

V represents the number of vertices, E represents the number of edges, and P represents the number of product nodes.

## Testing and Verification

The application was tested using both the Main.java driver and JUnit 5.

| Test Scenario | Result |
|---|---|
| Empty Supply Chain | PASS |
| Direct Ingredient Recall | PASS |
| Indirect Ingredient Recall | PASS |
| Nonexistent Ingredient | PASS |
| Unaffected Product | PASS |
| Cycle Prevention | PASS |
| Multiple Affected Products | PASS |

Main.java Results: 7/7 passed.

JUnit Results: 7/7 passed.

## How to Run

1. Clone the GitHub repository.
2. Open the SupplyChainCapstone folder in Visual Studio Code.
3. Ensure Java and the Extension Pack for Java are installed.
4. Open Main.java and select Run.
5. View the test results in the terminal.

## How to Run JUnit Tests

1. Open SupplyChainTest.java.
2. Select Run Test.
3. Open the Testing panel in Visual Studio Code.
4. Verify that all seven tests pass.

## Challenges and Solutions

One of the main challenges was handling circular dependencies within the supply chain. Without tracking visited nodes, recursive graph traversal could continue indefinitely.

This issue was resolved by implementing a HashSet to track visited nodes during each search.

## Conclusion

This project demonstrates the practical application of graph data structures, recursive algorithms, hash-based collections, algorithm complexity analysis, and software testing.

The project follows the Software Development Life Cycle, including requirements analysis, design, implementation, testing, verification, and final presentation.