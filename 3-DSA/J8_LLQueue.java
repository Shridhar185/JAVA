// QueueUsingLinkedList.java



class Node {
    int data;
    Node next;

    // Constructor
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class J8_LLQueue {
    Node front, rear;

    // Constructor
    public J8_LLQueue() {
        front = rear = null;
    }

    // Enqueue operation (insert at rear)
    void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(value + " enqueued");
    }

    // Dequeue operation (remove from front)
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println(front.data + " dequeued");
        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // Check if queue is empty
    boolean isEmpty() {
        return front == null;
    }

    // Peek front element
    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return front.data;
    }

    // Display queue elements
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = front;
        System.out.print("Queue: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Main method to test the queue
    public static void main(String[] args) {
        J8_LLQueue q = new J8_LLQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display(); // Expected: 10 20 30

        q.dequeue(); // Removes 10
        q.display(); // Expected: 20 30

        System.out.println("Front element: " + q.peek()); // 20
    }
}
