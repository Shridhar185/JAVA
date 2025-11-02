// DequeOperations.java

public class J5_Deque {
    final int MAX = 5;
    int[] arr;
    int front, rear;

    // Constructor
    public J5_Deque() {
        arr = new int[MAX];
        front = -1;
        rear = -1;
    }

    // Check if deque is full
    boolean isFull() {
        return ((front == 0 && rear == MAX - 1) || (front == rear + 1));
    }

    // Check if deque is empty
    boolean isEmpty() {
        return (front == -1);
    }

    // Insert at front
    void insertFront(int value) {
        if (isFull()) {
            System.out.println("Deque Overflow");
            return;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else if (front == 0) {
            front = MAX - 1;
        } else {
            front--;
        }

        arr[front] = value;
        System.out.println(value + " inserted at front");
    }

    // Insert at rear
    void insertRear(int value) {
        if (isFull()) {
            System.out.println("Deque Overflow");
            return;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else if (rear == MAX - 1) {
            rear = 0;
        } else {
            rear++;
        }

        arr[rear] = value;
        System.out.println(value + " inserted at rear");
    }

    // Delete from front
    void deleteFront() {
        if (isEmpty()) {
            System.out.println("Deque Underflow");
            return;
        }

        System.out.println(arr[front] + " deleted from front");

        if (front == rear) {
            front = rear = -1; // Only one element
        } else if (front == MAX - 1) {
            front = 0;
        } else {
            front++;
        }
    }

    // Delete from rear
    void deleteRear() {
        if (isEmpty()) {
            System.out.println("Deque Underflow");
            return;
        }

        System.out.println(arr[rear] + " deleted from rear");

        if (front == rear) {
            front = rear = -1;
        } else if (rear == 0) {
            rear = MAX - 1;
        } else {
            rear--;
        }
    }

    // Get front element
    int getFront() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return -1;
        }
        return arr[front];
    }

    // Get rear element
    int getRear() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return -1;
        }
        return arr[rear];
    }

    // Display deque elements
    void display() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return;
        }

        System.out.print("Deque: ");
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % MAX;
        }
        System.out.println();
    }

    // Main method to test deque operations
    public static void main(String[] args) {
        J5_Deque dq = new J5_Deque();

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertFront(5);
        dq.insertFront(2);
        dq.display(); // Expected: 2 5 10 20

        dq.deleteRear(); // Deletes 20
        dq.deleteFront(); // Deletes 2
        dq.display(); // Expected: 5 10

        System.out.println("Front: " + dq.getFront()); // 5
        System.out.println("Rear: " + dq.getRear()); // 10
    }
}
