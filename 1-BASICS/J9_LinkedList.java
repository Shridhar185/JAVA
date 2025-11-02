
/*
 ============================================================
                          LinkedList Notes
 ============================================================

- **LinkedList** is a class in java.util package that implements **List, Deque, and Queue interfaces**.
- It is a **doubly linked list**:
  → Each node stores data and pointers to both previous and next nodes.
- Maintains **insertion order** of elements.
- Allows **duplicate elements** and **null entries**.

- Provides **slower random access** using index (time complexity O(n)) compared to ArrayList (O(1)).
- Best for **frequent insertions/deletions** at the beginning, middle, or end of the list:
  → O(1) for adding/removing at head or tail  
  → O(n) for adding/removing in the middle or accessing by index

- Each element (node) is stored as a separate object → **higher memory usage** than ArrayList.
- Does **not require resizing** (unlike ArrayList).
- Not synchronized — **not thread-safe by default** (use external synchronization if needed).

- Implements **Deque methods** → can be used as Stack, Queue, or Double-ended Queue (Deque).

// ======================= Constructors =======================
- LinkedList<>();                                  // creates an empty linked list
- LinkedList<>(Collection<? extends E> c);         // creates linked list with elements from specified collection

Example Declaration:
List<String> fruits = new LinkedList<>();
LinkedList<Integer> numbers = new LinkedList<>(List.of(1,2,3));


// ======================= LinkedList Methods (Time Complexity) =======================

// ----------------------- Add -----------------------
- add(E e): O(1)                            // adds element to end of list
- add(int index, E element): O(n)           // inserts element at specified index
- addFirst(E e): O(1)                       // adds element at beginning of list
- addLast(E e): O(1)                        // adds element at end of list
- offer(E e): O(1)                          // adds element to end (Queue)
- offerFirst(E e): O(1)                     // inserts element at front of deque
- offerLast(E e): O(1)                      // inserts element at end of deque
- addAll(Collection<? extends E> c): O(n)   // appends all elements from collection to end
- addAll(int index, Collection<? extends E> c): O(n) // inserts all elements from collection at specified index

// ----------------------- Access -----------------------
- get(int index): O(n)                      // returns element at specified index
- getFirst(): O(1)                          // returns first element
- getLast(): O(1)                           // returns last element
- peek(): O(1)                              // retrieves head (Queue), null if empty
- peekFirst(): O(1)                         // retrieves first element, null if empty
- peekLast(): O(1)                          // retrieves last element, null if empty
- element(): O(1)                           // retrieves head (Queue), throws exception if empty
- size(): O(1)                              // number of elements
- isEmpty(): O(1)                           // checks if list is empty
- contains(Object o): O(n)                  // checks if list contains specified element
- indexOf(Object o): O(n)                   // returns index of first occurrence
- lastIndexOf(Object o): O(n)               // returns index of last occurrence
- iterator(): O(1)                          // returns iterator over elements
- descendingIterator(): O(n)                // returns iterator in reverse order
- toArray(): O(n)                           // returns array containing all elements
- toArray(T[] a): O(n)                      // returns array with runtime type of specified array

// ----------------------- Update -----------------------
- set(int index, E element): O(n)           // replaces element at specified index

// ----------------------- Remove -----------------------
- remove(): O(1)                            // removes head (Queue), throws exception if empty
- remove(int index): O(n)                   // removes element at specified index
- remove(Object o): O(n)                    // removes first occurrence of specified element
- removeFirst(): O(1)                       // removes and returns first element
- removeLast(): O(1)                        // removes and returns last element
- poll(): O(1)                              // retrieves and removes head (Queue), null if empty
- pollFirst(): O(1)                         // retrieves and removes first element, null if empty
- pollLast(): O(1)                          // retrieves and removes last element, null if empty
- clear(): O(n)                             // removes all elements

// ----------------------- Others -----------------------
- push(E e): O(1)                           // pushes element onto stack represented by list (addFirst)
- pop(): O(1)                               // pops element from stack (removeFirst)
- clone(): O(n)                             // returns shallow copy of LinkedList
- equals(Object o): O(n)                    // compares list with specified object for equality
- hashCode(): O(n)                          // returns hash code for list
- retainAll(Collection<?> c): O(n^2)        // retains only elements contained in specified collection
- removeAll(Collection<?> c): O(n^2)        // removes all elements contained in specified collection
- addAll(Collection<? extends E> c): O(n)   // adds all elements from specified collection to end
- toString(): O(n)                          // string representation of list
- forEach(Consumer action): O(n)            // performs action for each element
- replaceAll(UnaryOperator operator): O(n)  // replaces each element with result of applying operator
- sort(Comparator<? super E> c): O(n log n) // sorts list according to specified comparator
- removeIf(Predicate filter): O(n)          // removes all elements matching given predicate
- stream(): O(1)                            // returns sequential stream
- parallelStream(): O(1)                    // returns parallel stream
- spliterator(): O(1)                       // creates Spliterator over elements
- iteration (for-each or iterator): O(n)    // iterate through all elements in order


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing, no fixed size)
- Thread-safe:      NO (use Collections.synchronizedList for thread safety)
- Maintains order:  YES (insertion order)
- Allows null:      YES
- Stable ordering:  YES (insertion order preserved)

===================================================================================================================================
*/







import java.util.LinkedList;
public class J9_LinkedList {

    public static void main(String[] args) {

        LinkedList<String> fruits = new LinkedList<>();         // creates an empty LinkedList

        // ======================= Add =========================
        fruits.add("Apple");                                    // adds "Apple" to end of list
        fruits.add("Banana");                                   // adds "Banana" to end of list
        fruits.add("Cherry");                                   // adds "Cherry" to end of list
        fruits.add(1, "Mango");                     // inserts "Mango" at index 1
        fruits.add("Cherry");                                   // adds another "Cherry" (duplicates allowed)
        fruits.addFirst("Pineapple");                           // inserts "Pineapple" at the beginning
        fruits.addLast("Grapes");                               // adds "Grapes" to end (same as add())

        // ======================= Access ======================
        System.out.println("Element at index 2:         " + fruits.get(2));               // gets element at index 2
        System.out.println("First element:              " + fruits.getFirst());                 // gets first element
        System.out.println("Last element:               " + fruits.getLast());                  // gets last element
        System.out.println("Contains 'Cherry'?          " + fruits.contains("Cherry"));       // checks if "Cherry" exists
        System.out.println("Index of 'Cherry':          " + fruits.indexOf("Cherry"));        // index of first "Cherry"
        System.out.println("Last index of 'Cherry':     " + fruits.lastIndexOf("Cherry"));    // index of last "Cherry"
        System.out.println("Size of list:               " + fruits.size());                     // total number of elements
        System.out.println("Is list empty?              " + fruits.isEmpty());                  // checks if list is empty
        System.out.println("All elements:               " + fruits);                            // prints entire list

        // Iterating using for loop (index-based)
        System.out.println("\nIterating using for loop:");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(fruits.get(i));
        }

        // Iterating using enhanced for loop
        System.out.println("\nIterating using enhanced for loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // ======================= Update ======================
        fruits.set(2, "Orange");                  // replaces element at index 2 with "Orange"

        // ======================= Remove ======================
        fruits.remove("Apple");                               // removes first occurrence of "Apple"
        fruits.remove(1);                                 // removes element at index 1 (current state)
        fruits.removeFirst();                                   // removes first element
        fruits.removeLast();                                    // removes last element
        System.out.println("After removals:              " + fruits);

        // ======================= Others ======================
        LinkedList<String> subList = new LinkedList<>(fruits.subList(0, 2));    // creates sublist from index 0 to 2 (exclusive)
        System.out.println("SubList:                     " + subList);          // prints sublist

        fruits.clear();                                                         // removes all elements
        System.out.println("List after clear:            " + fruits);           // prints empty list

        System.out.println("\nLinkedList Demo Completed");
    }
}




