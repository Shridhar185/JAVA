
// StackOperations.java

public class J2_Stack {
    final int MAX = 100; // Maximum stack size
    int[] arr;
    int top;

    // Constructor
    public J2_Stack() {
        arr = new int[MAX];
        top = -1; // Initialize top to -1 (empty stack)
    }

    // Push operation
    void push(int value) {
        if (top >= MAX - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top] = value;
        System.out.println(value + " pushed to stack");
    }

    // Pop operation
    void pop() {
        if (top < 0) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println(arr[top--] + " popped from stack");
    }

    // Peek operation (returns top element)
    int peek() {
        if (top < 0) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return arr[top];
    }

    // Check if stack is empty
    boolean isEmpty() {
        return top == -1;
    }

    // Display stack elements
    void display() {
        if (top < 0) {
            System.out.println("Stack is Empty");
            return;
        }
        System.out.print("Stack: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method to test
    public static void main(String[] args) {
        J2_Stack s = new J2_Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();             // Expected: 30 20 10

        s.pop();                 // Pops 30
        s.display();             // Expected: 20 10

        System.out.println("Top element: " + s.peek()); // 20
    }
}
