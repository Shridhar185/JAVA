/*

 ============================================================
                           Queue Notes
 ============================================================

 - Queue is an interface in java.util package that extends Collection.
 - Represents a collection designed for holding elements prior to processing (FIFO – First In First Out).
 - Being an interface, it cannot be instantiated directly.

 - Common implementations include:
   → LinkedList: Implements both List and Queue interfaces, allows null elements.
   → PriorityQueue: Orders elements according to their natural ordering or a provided comparator (does not allow null).

 - Example declaration:
   Queue<String> queue = new LinkedList<>();
   Queue<Integer> pq = new PriorityQueue<>();

*/








/*
 ============================================================
                        LinkedList Queue Notes
 ============================================================

- LinkedList is a class in java.util package implementing List, Deque, and Queue interfaces.
- When used as a **Queue**, stores elements in **FIFO order (First In First Out)**.
- Internally uses a **doubly linked list**.
- Allows **null elements**.
- Maintains **insertion order**.
- Not synchronized (thread-unsafe by default).
- Fail-fast iterator (throws ConcurrentModificationException if structurally modified during iteration).

- Dynamic Structure:
  → **Auto-resizing (unbounded)**, grows/shrinks as elements are added/removed.
  → Limited only by available memory.
  → No fixed size required at creation.

- Best for:
  → Frequent insertion/deletion at both ends.
  → Implementing queues or deques efficiently.

- Time Complexity:
  → offer, add, poll, remove, peek, element: **O(1)**


Constructors:
- LinkedList<>();                           // creates empty LinkedList
- LinkedList(Collection<? extends E> c);    // initializes with elements from collection

Example Declaration:
Queue<String> queue = new LinkedList<>();


// LinkedList Queue Methods (Ordered by Add, Access, Remove, Others)

// ======================= Add =========================
- offer(E e): O(1)                         // inserts at end, returns true if successful
- add(E e): O(1)                           // inserts at end, throws exception if fails
- addAll(Collection<? extends E> c): O(n)  // adds all elements from collection

// ======================= Access ======================
- peek(): O(1)                             // retrieves but does not remove head, returns null if empty
- element(): O(1)                          // retrieves but does not remove head, throws exception if empty
- contains(Object o): O(n)                 // checks if queue contains element
- size(): O(1)                             // number of elements
- isEmpty(): O(1)                          // checks if queue is empty
- iterator(): O(n)                         // returns iterator in insertion order
- toArray(): O(n)                          // returns array of elements

// ======================= Remove ======================
- poll(): O(1)                             // retrieves and removes head, returns null if empty
- remove(): O(1)                           // retrieves and removes head, throws exception if empty
- remove(Object o): O(n)                   // removes first occurrence of specified element
- clear(): O(n)                            // removes all elements

// ======================= Others ======================
- equals(Object o): O(n)                   // compares queue with specified object
- toString(): O(n)                         // string representation
- stream(): O(n)                           // returns sequential stream
- parallelStream(): O(n)                   // returns parallel stream


// ======================= Summary ======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use Collections.synchronizedList if needed)
- Maintains order:  YES (insertion order)
- Allows null:      YES

===================================================================================================================================
*/






/* 
import java.util.LinkedList;
import java.util.Queue;

public class J13_Queue {

    public static void main(String[] args) {

        Queue<String> fruits = new LinkedList<>();

        // ======================= Add =========================
        fruits.offer("Banana");                         // adds element to queue, returns false if fails
        fruits.offer("Apple");
        fruits.offer("Cherry");
        fruits.add("Mango");                            // adds element, throws exception if fails

        // ======================= Access ======================
        System.out.println("Queue Elements:        " + fruits);           // [Banana, Apple, Cherry, Mango]
        System.out.println("Peek (head):           " + fruits.peek());    // Banana (returns null if empty)
        System.out.println("Element (head):        " + fruits.element()); // Banana (throws exception if empty)
        System.out.println("Contains 'Apple'?      " + fruits.contains("Apple"));   // true
        System.out.println("Size of queue:         " + fruits.size());              // 4
        System.out.println("Is queue empty?        " + fruits.isEmpty());           // false

        // ======================= Update ======================
        // (Queue does not support direct value update; modify by removal and re-adding)

        // ======================= Remove ======================
        String removed1 = fruits.poll();                              // removes and returns head, null if empty
        System.out.println("Removed using poll():  " + removed1);     // Banana
        System.out.println("Queue after poll:      " + fruits);       // [Apple, Cherry, Mango]

        String removed2 = fruits.remove();                            // removes and returns head, throws exception if empty
        System.out.println("Removed using remove(): " + removed2);    // Apple
        System.out.println("Queue after remove():   " + fruits);      // [Cherry, Mango]

        // ======================= Others ======================
        System.out.println("Iterating through queue:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        fruits.clear();                                             // removes all elements
        System.out.println("Queue after clear:     " + fruits);     // []

        System.out.println("\nLinkedList Queue Demo Completed");
    }
}
 */






















/*
 ============================================================
                        PriorityQueue Notes
 ============================================================

- PriorityQueue is a class in java.util package implementing the Queue interface.
- Internally uses a **binary heap** (min-heap by default).
- Orders elements based on:
  → **Natural ordering** (e.g., ascending numbers, lexicographical strings), or
  → **Custom comparator** provided during construction.
- Does NOT allow null elements.
- Does NOT maintain insertion order; maintains **heap order** based on priority.
- Not synchronized (thread-unsafe by default).
- Fail-fast iterator (throws ConcurrentModificationException if structurally modified during iteration).

- Dynamic Structure:
  → Auto-resizing (unbounded, grows/shrinks as elements are added/removed).
  → No fixed size required (initial capacity can be specified but queue expands as needed).

- Best for:
  → Efficient retrieval of **highest/lowest priority elements** (e.g. scheduling, task queues).


Constructors:
- PriorityQueue<>();                                        // creates empty queue with natural ordering
- PriorityQueue<>(int initialCapacity);                     // with specified initial capacity
- PriorityQueue<>(int initialCapacity, Comparator c);       // with capacity and custom comparator
- PriorityQueue<>(Comparator<? super E> comparator);        // with custom comparator
- PriorityQueue<>(Collection<? extends E> c);               // initializes with elements from collection
- PriorityQueue<>(PriorityQueue<? extends E> c);            // initializes with another PriorityQueue
- PriorityQueue<>(SortedSet<? extends E> c);                // initializes with elements from SortedSet

Example Declaration:
PriorityQueue<String> queue = new PriorityQueue<>();


// PriorityQueue Methods (Ordered by Add, Access, Remove, Others)

// ======================= Add =========================
- offer(E e): O(log n)                      // inserts element into queue, returns true if successful
- add(E e): O(log n)                        // inserts element into queue, throws exception if fails
- addAll(Collection<? extends E> c): O(n log n) // adds all elements from given collection

// ======================= Access ======================
- peek(): O(1)                              // retrieves but does not remove head, returns null if empty
- element(): O(1)                           // retrieves but does not remove head, throws exception if empty
- contains(Object o): O(n)                  // checks if queue contains specified element
- size(): O(1)                              // number of elements
- isEmpty(): O(1)                           // checks if queue is empty
- iterator(): O(n)                          // returns iterator over elements (order not guaranteed)
- toArray(): O(n)                           // returns array of elements
- toArray(T[] a): O(n)                      // returns array with runtime type of specified array

// ======================= Remove ======================
- poll(): O(log n)                          // retrieves and removes head, returns null if empty
- remove(): O(log n)                        // retrieves and removes head, throws exception if empty
- remove(Object o): O(n)                    // removes specified object if present
- clear(): O(n)                             // removes all elements

// ======================= Others ======================
- comparator(): O(1)                        // returns comparator used for ordering, or null if natural ordering
- equals(Object o): O(n)                    // compares specified object with queue for equality
- spliterator(): O(1)                       // creates a Spliterator over the elements
- stream(): O(n)                            // returns sequential stream
- parallelStream(): O(n)                    // returns parallel stream
- toString(): O(n)                          // string representation

// ======================= Summary ======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use PriorityBlockingQueue for thread safety)
- Maintains order:  NO (orders by priority only)
- Allows null:      NO
- Stable ordering:  NO (equal-priority elements may appear in any order)

===================================================================================================================================
*/







/* 
import java.util.PriorityQueue;
import java.util.Queue;

public class J14_PriorityQueue {

    public static void main(String[] args) {

        Queue<String> fruits = new PriorityQueue<>();

        // ======================= Add =========================
        fruits.offer("Banana");                       // adds element to queue, returns false if fails
        fruits.offer("Apple");
        fruits.offer("Cherry");
        fruits.add("Mango");                          // adds element, throws exception if fails

        // ======================= Access ======================
        System.out.println("PriorityQueue Elements:    " + fruits);           // [Apple, Banana, Cherry, Mango] – order not guaranteed
        System.out.println("Peek (head):               " + fruits.peek());    // Apple (smallest lexicographically)
        System.out.println("Element (head):            " + fruits.element()); // Apple (throws exception if empty)
        System.out.println("Contains 'Apple'?          " + fruits.contains("Apple")); // true
        System.out.println("Size of queue:             " + fruits.size());            // 4
        System.out.println("Is queue empty?            " + fruits.isEmpty());         // false

        // ======================= Update ======================
        // (PriorityQueue does not support direct value update; modify by removal and re-adding)

        // ======================= Remove ======================
        String removed1 = fruits.poll();                                // removes and returns head, null if empty
        System.out.println("Removed using poll():       " + removed1);  // Apple
        System.out.println("Queue after poll:           " + fruits);    // order not guaranteed

        String removed2 = fruits.remove();                              // removes and returns head, throws exception if empty
        System.out.println("Removed using remove():     " + removed2);  // Banana
        System.out.println("Queue after remove():       " + fruits);    // order not guaranteed

        // ======================= Others ======================
        System.out.println("Iterating through PriorityQueue:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        fruits.clear();                                               // removes all elements
        System.out.println("Queue after clear:          " + fruits);  // []

        System.out.println("\nPriorityQueue Demo Completed");
    }
}
 */









































 