// CircularQueueOperations.java

public class J4_CircularQueue {
    final int MAX = 5; // Maximum size of circular queue
    int[] arr;
    int front, rear;

    // Constructor
    public J4_CircularQueue() {
        arr = new int[MAX];
        front = -1;
        rear = -1;
    }

    // Check if the queue is full
    boolean isFull() {
        return (front == (rear + 1) % MAX);
    }

    // Check if the queue is empty
    boolean isEmpty() {
        return (front == -1);
    }

    // Enqueue operation
    void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Overflow");
            return;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % MAX;
        }

        arr[rear] = value;
        System.out.println(value + " enqueued");
    }

    // Dequeue operation
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println(arr[front] + " dequeued");

        if (front == rear) {
            // Queue becomes empty after removal
            front = rear = -1;
        } else {
            front = (front + 1) % MAX;
        }
    }

    // Peek operation
    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    // Display the queue elements
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % MAX;
        }
        System.out.println();
    }

    // Main method to test the circular queue
    public static void main(String[] args) {
        J4_CircularQueue cq = new J4_CircularQueue();

        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.enqueue(40);
        cq.enqueue(50); // Should show overflow message

        cq.display();   // 10 20 30 40

        cq.dequeue();   // removes 10
        cq.dequeue();   // removes 20

        cq.enqueue(60);
        cq.enqueue(70); // Adds elements after dequeue

        cq.display();   // Expected queue status

        System.out.println("Front element: " + cq.peek()); // Front element
    }
}

