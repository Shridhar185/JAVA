// LinkedListOperations.java

class Node {
    int data;
    Node next;

    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class J6_LinkedList {
    Node head;

    // Constructor
    public J6_LinkedList() {
        head = null;
    }

    // Insert at start
    void insertAtStart(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    // Insert at end
    void insertAtEnd(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Insert at specific position (0-based index)
    void insertAtPosition(int index, int value) {
        if (index < 0) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 0) {
            insertAtStart(value);
            return;
        }

        Node temp = head;
        for (int i = 0; i < index - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Index out of bounds");
            return;
        }

        Node newNode = new Node(value);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete at start
    void deleteAtStart() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }

    // Delete at end
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    // Delete at specific position
    void deleteAtPosition(int index) {
        if (head == null || index < 0) {
            System.out.println("Invalid operation");
            return;
        }

        if (index == 0) {
            deleteAtStart();
            return;
        }

        Node temp = head;
        for (int i = 0; i < index - 1 && temp.next != null; i++) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Index out of bounds");
            return;
        }

        temp.next = temp.next.next;
    }

    // Display list
    void display() {
        Node temp = head;
        System.out.print("List: ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Main method to test linked list operations
    public static void main(String[] args) {
        J6_LinkedList list = new J6_LinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtStart(5);
        list.insertAtPosition(1, 15); // 5 -> 15 -> 10 -> 20
        list.display();

        list.deleteAtStart();         // 15 -> 10 -> 20
        list.display();

        list.deleteAtEnd();           // 15 -> 10
        list.display();

        list.deleteAtPosition(0);     // 10
        list.display();
    }
}
