package list;

/**
 * Singly linked list. No use of Java's built-in LinkedList.
 * Insert at beginning/end, delete by value, search, display.
 */
public class SinglyLinkedList {
    private Node head;
    private int size;

    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    /** Insert at beginning. */
    public void insertAtBeginning(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
        size++;
    }

    /** Insert at end. */
    public void insertAtEnd(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    /** Delete first node with given value. Returns true if found and removed. */
    public boolean delete(int value) {
        if (head == null) return false;
        if (head.data == value) {
            head = head.next;
            size--;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data == value) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /** Search for value. Returns true if present. */
    public boolean search(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) return true;
            current = current.next;
        }
        return false;
    }

    /** Display list as string, e.g. "10 -> 20 -> 30". */
    public String display() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        while (current != null) {
            if (sb.length() > 0) sb.append(" -> ");
            sb.append(current.data);
            current = current.next;
        }
        return sb.length() == 0 ? "(empty)" : sb.toString();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
