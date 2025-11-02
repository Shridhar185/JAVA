// StackUsingLinkedList.java

class Node{
    int data;
    Node next;

    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
};

public class J7_LLStack {
    Node top;

    // Constructor
    public J7_LLStack() {
        top = null;
    }

    // Push operation
    void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println(value + " pushed to stack");
    }

    // Pop operation
    void pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println(top.data + " popped from stack");
        top = top.next;
    }

    // Peek operation
    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    // Check if stack is empty
    boolean isEmpty() {
        return top == null;
    }

    // Display the stack
    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node temp = top;
        System.out.print("Stack elements (top to bottom): ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Main method to test stack operations
    public static void main(String[] args) {
        J7_LLStack s = new J7_LLStack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.display(); // Expected: 30 20 10

        s.pop();     // Pops 30
        s.display(); // Expected: 20 10

        System.out.println("Top element is: " + s.peek()); // 20
    }
}
