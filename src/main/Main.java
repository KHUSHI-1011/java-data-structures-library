package main;

import array.DynamicArray;
import list.SinglyLinkedList;
import stack.Stack;
import queue.Queue;
import tree.BinarySearchTree;
import graph.Graph;
import algorithms.BinarySearch;
import algorithms.Sorting;

/**
 * Demonstrates all data structures and algorithms with example operations and output.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Java Data Structures Library Demo ===\n");

        demoDynamicArray();
        demoSinglyLinkedList();
        demoStack();
        demoQueue();
        demoBinarySearchTree();
        demoGraph();
        demoAlgorithms();

        System.out.println("\n=== Demo complete ===");
    }

    private static void demoDynamicArray() {
        System.out.println("--- Dynamic Array ---");
        DynamicArray arr = new DynamicArray();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        System.out.println("After add 10, 20, 30: size = " + arr.size());
        System.out.println("Get(1) = " + arr.get(1));
        int removed = arr.remove(1);
        System.out.println("Remove(1) = " + removed + ", size = " + arr.size());
        System.out.println();
    }

    private static void demoSinglyLinkedList() {
        System.out.println("--- Singly Linked List ---");
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertAtBeginning(30);
        list.insertAtBeginning(20);
        list.insertAtEnd(40);
        System.out.println("List: " + list.display());
        System.out.println("Search 20: " + list.search(20));
        list.delete(20);
        System.out.println("After delete 20: " + list.display());
        System.out.println();
    }

    private static void demoStack() {
        System.out.println("--- Stack Operations ---");
        Stack stack = new Stack();
        stack.push(10);
        System.out.println("Push: 10");
        stack.push(20);
        System.out.println("Push: 20");
        System.out.println("Pop: " + stack.pop());
        System.out.println("Peek: " + stack.peek());
        System.out.println("Empty: " + stack.isEmpty());
        System.out.println();
    }

    private static void demoQueue() {
        System.out.println("--- Queue Operations ---");
        Queue queue = new Queue();
        queue.enqueue(5);
        System.out.println("Enqueue: 5");
        queue.enqueue(7);
        System.out.println("Enqueue: 7");
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("Peek: " + queue.peek());
        System.out.println("Empty: " + queue.isEmpty());
        System.out.println();
    }

    private static void demoBinarySearchTree() {
        System.out.println("--- Binary Search Tree ---");
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        System.out.println("Inorder:   " + bst.inorder());
        System.out.println("Preorder:  " + bst.preorder());
        System.out.println("Postorder: " + bst.postorder());
        System.out.println("Search 40: " + bst.search(40));
        bst.delete(30);
        System.out.println("After delete 30, Inorder: " + bst.inorder());
        System.out.println();
    }

    private static void demoGraph() {
        System.out.println("--- Graph (BFS / DFS) ---");
        Graph g = new Graph(5);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(2, 3);
        g.addEdge(3, 4);
        System.out.println("BFS from 2: " + g.bfs(2));
        System.out.println("DFS from 2: " + g.dfs(2));
        System.out.println();
    }

    private static void demoAlgorithms() {
        System.out.println("--- Algorithms ---");
        int[] a = { 5, 2, 8, 1, 9, 3 };
        System.out.print("Array before sort: ");
        printArr(a);
        Sorting.bubbleSort(a);
        System.out.print("After bubble sort: ");
        printArr(a);
        int key = 8;
        int idx = BinarySearch.search(a, key);
        System.out.println("Binary search for " + key + ": index = " + idx);

        int[] b = { 12, 7, 3, 15, 1, 9 };
        System.out.print("Array before quicksort: ");
        printArr(b);
        Sorting.quicksort(b);
        System.out.print("After quicksort: ");
        printArr(b);
    }

    private static void printArr(int[] a) {
        for (int i = 0; i < a.length; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(a[i]);
        }
        System.out.println();
    }
}
