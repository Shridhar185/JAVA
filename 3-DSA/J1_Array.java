// ArrayOperations.java

public class J1_Array {
    final int MAX_SIZE = 100; // Maximum array size
    int[] arr;
    int size;

    // Constructor
    public J1_Array() {
        arr = new int[MAX_SIZE];
        size = 0;
    }

    void insertAtStart(int value) {
        if (size >= MAX_SIZE) {
            System.out.println("Array overflow");
            return;
        }
        for (int i = size; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = value;
        size++;
    }

    void insertAtEnd(int value) {
        if (size >= MAX_SIZE) {
            System.out.println("Array overflow");
            return;
        }
        arr[size++] = value;
    }

    void insertAtPosition(int index, int value) {
        if (index < 0 || index > size || size >= MAX_SIZE) {
            System.out.println("Invalid index or overflow");
            return;
        }
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = value;
        size++;
    }

    void deleteAtStart() {
        if (size == 0) {
            System.out.println("Array underflow");
            return;
        }
        for (int i = 0; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    void deleteAtEnd() {
        if (size == 0) {
            System.out.println("Array underflow");
            return;
        }
        size--;
    }

    void deleteAtPosition(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid index");
            return;
        }
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    void display() {
        System.out.print("Array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method to test
    public static void main(String[] args) {
        J1_Array a = new J1_Array();

        a.insertAtEnd(10);
        a.insertAtEnd(20);
        a.insertAtStart(5);
        a.insertAtPosition(1, 15); // Insert 15 at index 1
        a.display();               // 5 15 10 20

        a.deleteAtStart();
        a.display();               // 15 10 20

        a.deleteAtEnd();
        a.display();               // 15 10

        a.deleteAtPosition(0);
        a.display();               // 10
    }
}
