# Java Data Structures Library

A small library that implements common data structures and algorithms **from scratch** in Java, without using built-in collection classes (no `ArrayList`, `LinkedList`, `Stack`, `HashMap`, etc.).

## Project Description

This project demonstrates core data structures and OOP design. Each structure is implemented in its own class with clear methods and comments. The main program runs a short demo of every structure and algorithm.

## Implemented Data Structures

| Structure | Class | Operations |
|-----------|--------|------------|
| **Dynamic Array** | `array.DynamicArray` | add, remove, get by index, automatic resize |
| **Singly Linked List** | `list.SinglyLinkedList` | insert at beginning/end, delete node, search, display |
| **Stack (LIFO)** | `stack.Stack` | push, pop, peek, isEmpty |
| **Queue (FIFO)** | `queue.Queue` | enqueue, dequeue, peek, isEmpty |
| **Binary Search Tree** | `tree.BinarySearchTree` | insert, search, delete, inorder/preorder/postorder traversal |
| **Graph (adjacency list)** | `graph.Graph` | add edge, BFS traversal, DFS traversal (vertices 0..n-1, created with n vertices) |

## Algorithms

| Algorithm | Class | Description |
|-----------|--------|-------------|
| **Binary search** | `algorithms.BinarySearch` | Search in a sorted array; returns index or -1 |
| **Bubble sort** | `algorithms.Sorting` | In-place comparison sort, O(n²) |
| **Quicksort** | `algorithms.Sorting` | Partition-based sort, O(n log n) average |

## Project Structure

```
java-data-structures-library
├── src
│   ├── array
│   │   └── DynamicArray.java
│   ├── list
│   │   ├── Node.java
│   │   └── SinglyLinkedList.java
│   ├── stack
│   │   └── Stack.java
│   ├── queue
│   │   └── Queue.java
│   ├── tree
│   │   └── BinarySearchTree.java
│   ├── graph
│   │   └── Graph.java
│   ├── algorithms
│   │   ├── BinarySearch.java
│   │   └── Sorting.java
│   └── main
│       └── Main.java
├── README.md
└── .gitignore
```

## How to Run the Demo

From the project root, compile and run (Java 11+):

```bash
cd /home/aman/khushi-projects/java-data-structures-library

# Compile (order matters: dependencies first)
javac -d out \
  src/array/*.java \
  src/list/*.java \
  src/stack/*.java \
  src/queue/*.java \
  src/tree/*.java \
  src/graph/*.java \
  src/algorithms/*.java \
  src/main/*.java

# Run
java -cp out main.Main
```

Or compile all at once (javac compiles dependencies automatically):

```bash
mkdir -p out
javac -d out src/array/*.java src/list/*.java src/stack/*.java src/queue/*.java src/tree/*.java src/graph/*.java src/algorithms/*.java src/main/*.java
java -cp out main.Main
```

## Example Output

```
=== Java Data Structures Library Demo ===

--- Dynamic Array ---
After add 10, 20, 30: size = 3
Get(1) = 20
Remove(1) = 20, size = 2

--- Singly Linked List ---
List: 20 -> 30 -> 40
Search 20: true
After delete 20: 30 -> 40

--- Stack Operations ---
Push: 10
Push: 20
Pop: 20
Peek: 10
Empty: false

--- Queue Operations ---
Enqueue: 5
Enqueue: 7
Dequeue: 5
Peek: 7
Empty: false

--- Binary Search Tree ---
Inorder:   20 30 40 50 70
Preorder:  50 30 20 40 70
Postorder: 20 40 30 70 50
Search 40: true
After delete 30, Inorder: 20 40 50 70

--- Graph (BFS / DFS) ---
BFS from 2: 2 0 3 1 4
DFS from 2: 2 0 1 3 4

--- Algorithms ---
Array before sort: 5, 2, 8, 1, 9, 3
After bubble sort: 1, 2, 3, 5, 8, 9
Binary search for 8: index = 4
Array before quicksort: 12, 7, 3, 15, 1, 9
After quicksort: 1, 3, 7, 9, 12, 15

=== Demo complete ===
```

## Design Notes

- **No built-in collections** are used inside the implementations (no `java.util` list/map/set for the core logic).
- **Stack** and **Queue** are implemented with a linked list of `list.Node`.
- **Graph** uses an array of `DynamicArray` for adjacency lists; vertices are created at construction (e.g. `new Graph(5)` gives vertices 0–4).
- **Sorting** and **Binary search** operate on plain `int[]` arrays.

## License

For learning and educational use.
