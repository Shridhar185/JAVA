
/*
 ===================================================================================================================================
                                                    Deque Notes
 ===================================================================================================================================

- **Deque** stands for "double-ended queue".
- It is an interface in java.util package extending Queue.
- Supports insertion, removal, and access from **both ends (head and tail)**.
- Can function as:
    → **Queue** (FIFO – First In First Out)
    → **Stack** (LIFO – Last In First Out)
- Maintains **insertion order**.
- Does NOT support indexed access like List.
- Dynamic (auto-resizing) data structure; grows/shrinks as needed.
- Not synchronized (thread-unsafe by default).
- Fail-fast iterator (throws ConcurrentModificationException if structurally modified during iteration).


// ======================= Implementations =======================
1. **ArrayDeque (java.util.ArrayDeque)**
   - Faster and more memory-efficient for adding/removing at both ends.
   - Uses **resizable array** internally.
   - Does **NOT allow null elements**.

2. **LinkedList (java.util.LinkedList)**
   - Allows null elements.
   - Uses **doubly linked list** internally (higher memory usage due to node pointers).
   - Supports additional List operations (indexed access, middle insertions/removals).

→ **Which to use?**
   - Prefer **ArrayDeque** for general Deque operations.
   - Use **LinkedList** if you need indexed access or frequent middle insertions.


// ======================= Constructors =======================
- ArrayDeque<>();                      // creates empty ArrayDeque with default capacity
- ArrayDeque<>(int initialCapacity);   // with specified initial capacity

- LinkedList<>();                      // creates empty LinkedList

Example Declarations:
Deque<String> deque = new ArrayDeque<>();
Deque<String> deque = new LinkedList<>();


// ======================= Deque Methods (Time Complexity O(1) unless noted) =======================

// ----------------------- Add -----------------------
- offerFirst(E e):           // insert at front, returns true if successful
- offerLast(E e):            // insert at end, returns true if successful
- addFirst(E e):             // insert at front, throws exception if fails
- addLast(E e):              // insert at end, throws exception if fails
- addAll(Collection c): O(n) // adds all elements from collection

// ----------------------- Access -----------------------
- peekFirst():               // retrieve but do not remove first element, returns null if empty
- peekLast():                // retrieve but do not remove last element, returns null if empty
- getFirst():                // retrieve but do not remove first element, throws exception if empty
- getLast():                 // retrieve but do not remove last element, throws exception if empty
- contains(Object o): O(n)   // check if deque contains specified element
- size():                    // number of elements
- isEmpty():                 // check if deque is empty
- iterator(): O(n)           // returns iterator in order
- descendingIterator(): O(n) // returns iterator in reverse order
- toArray(): O(n)            // returns array of elements

// ----------------------- Remove -----------------------
- pollFirst():               // retrieve & remove first element, returns null if empty
- pollLast():                // retrieve & remove last element, returns null if empty
- removeFirst():             // retrieve & remove first element, throws exception if empty
- removeLast():              // retrieve & remove last element, throws exception if empty
- remove(Object o): O(n)     // removes specified object if present
- clear(): O(n)              // removes all elements

// ----------------------- Others -----------------------
- equals(Object o): O(n)     // compares deque with specified object for equality
- toString(): O(n)           // string representation
- stream(): O(n)             // returns sequential stream
- parallelStream(): O(n)     // returns parallel stream
- spliterator(): O(1)        // creates a Spliterator over the elements


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use ConcurrentLinkedDeque for thread safety)
- Maintains order:  YES (insertion order preserved)
- Allows null:      NO (ArrayDeque), YES (LinkedList)

===================================================================================================================================
*/













/*
-----------------------------------------------------------------------------------------------
 ArrayDeque Implementation
 Notes:
- ArrayDeque uses a resizable array (no null elements allowed).
- Faster and more memory-efficient for both-end operations.
- Does NOT support indexed access.
-----------------------------------------------------------------------------------------------
*/



/* 
import java.util.ArrayDeque;
import java.util.Deque;

public class J15_ArrayDeque {

    public static void main(String[] args) {

        Deque<String> fruits = new ArrayDeque<>();

        // ======================= Add =========================
        fruits.offer("Banana");                   // adds at end (tail)
        fruits.offer("Apple");
        fruits.offer("Cherry");

        fruits.addFirst("Mango");                 // adds at front (head)
        fruits.addLast("Orange");                 // adds at end

        fruits.push("Grapes");                    // adds at front (equivalent to addFirst)

        // ======================= Access ======================
        System.out.println("ArrayDeque Elements:   " + fruits);
        System.out.println("Peek First:            " + fruits.peekFirst()); // head
        System.out.println("Peek Last:             " + fruits.peekLast());  // tail
        System.out.println("Contains 'Apple'?      " + fruits.contains("Apple"));
        System.out.println("Size:                  " + fruits.size());
        System.out.println("Is empty?              " + fruits.isEmpty());

        // ======================= Update ======================
        // (ArrayDeque does not support direct element update by index; use removal and re-adding if needed)

        // ======================= Remove ======================
        System.out.println("Removed First (poll):  " + fruits.pollFirst()); // removes head
        System.out.println("Removed Last (poll):   " + fruits.pollLast());  // removes tail

        System.out.println("Pop (remove head):     " + fruits.pop());       // removes head (equivalent to removeFirst)
        System.out.println("Remove First:          " + fruits.removeFirst()); // removes head
        System.out.println("Remove Last:           " + fruits.removeLast());  // removes tail

        // ======================= Others ======================
        System.out.println("After removals:        " + fruits);
        fruits.clear();
        System.out.println("After clear:           " + fruits);

        System.out.println("✅ ArrayDeque Demo Completed");
    }
}
 */







/*
-----------------------------------------------------------------------------------------------
LinkedList Implementation
Notes:
- LinkedList uses a doubly linked list internally.
- Allows null elements and supports indexed access.
- Slightly more memory usage due to node pointers.
-----------------------------------------------------------------------------------------------
*/

/* 
import java.util.Deque;
import java.util.LinkedList;

public class J16_LinkedListDeque {
    public static void main(String[] args) {

        Deque<String> fruits = new LinkedList<>();

        // ======================= Add =========================
        fruits.offer("Banana");                   // adds at end
        fruits.offer("Apple");
        fruits.offer("Cherry");

        fruits.addFirst("Mango");                 // adds at front
        fruits.addLast("Orange");                 // adds at end
        fruits.push("Grapes");                    // adds at front (same as addFirst)

        // ======================= Access ======================
        System.out.println("LinkedList Deque Elements: " + fruits);
        System.out.println("Peek First:                " + fruits.peekFirst()); // head
        System.out.println("Peek Last:                 " + fruits.peekLast());  // tail
        System.out.println("Contains 'Apple'?          " + fruits.contains("Apple"));
        System.out.println("Size:                      " + fruits.size());
        System.out.println("Is empty?                  " + fruits.isEmpty());
        System.out.println("Get First (head):          " + fruits.getFirst());  // throws exception if empty
        System.out.println("Get Last (tail):           " + fruits.getLast());   // throws exception if empty

        // ======================= Update ======================
        // (LinkedList allows indexed update if used as List, not as Deque interface)

        // ======================= Remove ======================
        System.out.println("Removed First (poll):      " + fruits.pollFirst()); // removes head
        System.out.println("Removed Last (poll):       " + fruits.pollLast());  // removes tail
        System.out.println("Pop (remove head):         " + fruits.pop());       // removes head (same as removeFirst)
        System.out.println("Remove First:              " + fruits.removeFirst());
        System.out.println("Remove Last:               " + fruits.removeLast());

        // ======================= Others ======================
        System.out.println("After removals:            " + fruits);
        fruits.clear();
        System.out.println("After clear:               " + fruits);

        System.out.println("✅ LinkedList Deque Demo Completed");
    }
}
 */

