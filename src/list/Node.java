package list;

/**
 * Node for singly linked list: holds data and reference to next node.
 */
public class Node {
    public int data;
    public Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
