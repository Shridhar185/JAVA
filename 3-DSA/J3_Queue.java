
// QueueOperations.java

public class J3_Queue {
    final int MAX = 100; // Maximum queue size
    int[] arr;
    int front, rear;

    // Constructor
    public J3_Queue() {
        arr = new int[MAX];
        front = -1;
        rear = -1;
    }

    // Enqueue operation (insert at rear)
    void enqueue(int value) {
        if (rear == MAX - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        if (front == -1) front = 0; // First element insertion
        arr[++rear] = value;
        System.out.println(value + " enqueued");
    }

    // Dequeue operation (remove from front)
    void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
            return;
        }
        System.out.println(arr[front++] + " dequeued");
    }

    // Peek (returns front element)
    int peek() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    // Check if queue is empty
    boolean isEmpty() {
        return (front == -1 || front > rear);
    }

    // Display queue elements
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method to test the queue
    public static void main(String[] args) {
        J3_Queue q = new J3_Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();            // Expected: 10 20 30

        q.dequeue();            // Removes 10
        q.display();            // Expected: 20 30

        System.out.println("Front element: " + q.peek()); // 20
    }
}
