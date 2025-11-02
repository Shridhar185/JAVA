/*
 ============================================================
                          Vector Notes
 ============================================================

- **Vector** is a class in java.util package that implements the **List interface**.
- Represents a **growable dynamic array**, similar to ArrayList but **synchronized by default**.
- Maintains **insertion order** of elements.
- Allows **duplicate elements** and **null entries**.

- **Thread-safe:** All methods are synchronized → safe for multithreaded environments.  
- **Slower than ArrayList** in single-threaded programs due to synchronization overhead.

- Internally uses an **Object[] array**:
  → Automatically grows when full.  
  → Default growth: doubles capacity unless specified otherwise.

- **Implements:**
  → List, RandomAccess, Cloneable, Serializable interfaces

// ======================= Constructors =======================
- Vector<>();                                       // default capacity (10)
- Vector<>(int initialCapacity);                    // with specified initial capacity
- Vector<>(int initialCapacity, int capacityIncrement); // with capacity increment specified
- Vector<>(Collection<? extends E> c);              // initializes with elements from collection

Example Declaration:
List<String> vector = new Vector<>();
Vector<Integer> numbers = new Vector<>(20);


// ======================= Vector Methods (Time Complexity) =======================

// ----------------------- Add -----------------------
- add(E e): O(1) amortized                    // adds element to end of vector
- add(int index, E element): O(n)             // inserts element at specified index
- addAll(Collection<? extends E> c): O(n)     // appends all elements from collection to end
- addAll(int index, Collection<? extends E> c): O(n) // inserts all elements from collection at specified index
- addElement(E obj): O(1)                     // legacy method; adds element to end (same as add)

// ----------------------- Access -----------------------
- get(int index): O(1)                        // returns element at specified index
- size(): O(1)                                // returns number of elements
- isEmpty(): O(1)                             // checks if vector has no elements
- contains(Object o): O(n)                    // checks if vector contains specified element
- indexOf(Object o): O(n)                     // index of first occurrence, or -1 if not found
- indexOf(Object o, int index): O(n)          // index of first occurrence after specified index
- lastIndexOf(Object o): O(n)                 // index of last occurrence, or -1 if not found
- lastIndexOf(Object o, int index): O(n)      // index of last occurrence before specified index
- firstElement(): O(1)                        // returns first element
- lastElement(): O(1)                         // returns last element
- elementAt(int index): O(1)                  // legacy; returns element at index (same as get)
- elements(): O(1)                            // returns Enumeration of vector elements
- toArray(): O(n)                             // returns array containing all elements
- toArray(T[] a): O(n)                        // returns array with runtime type of specified array

// ----------------------- Update -----------------------
- set(int index, E element): O(1)             // replaces element at specified index
- setElementAt(E obj, int index): O(1)        // legacy; replaces element at index (same as set)
- setSize(int newSize): O(n)                  // sets size of vector (truncates or appends nulls)

// ----------------------- Remove -----------------------
- remove(int index): O(n)                     // removes element at specified index
- remove(Object o): O(n)                      // removes first occurrence of specified element
- removeAll(Collection<?> c): O(n)            // removes all elements contained in specified collection
- removeAllElements(): O(n)                   // legacy; removes all elements (same as clear)
- removeElement(Object obj): O(n)             // legacy; removes first occurrence of specified element
- removeElementAt(int index): O(n)            // legacy; removes element at specified index
- clear(): O(n)                               // removes all elements

// ----------------------- Others -----------------------
- ensureCapacity(int minCapacity): O(n)       // increases capacity if needed
- trimToSize(): O(n)                          // trims capacity to current size
- capacity(): O(1)                            // returns current capacity of vector
- clone(): O(n)                               // returns shallow copy of vector
- equals(Object o): O(n)                      // compares vector with specified object for equality
- hashCode(): O(n)                            // returns hash code value for vector
- retainAll(Collection<?> c): O(n)            // retains only elements in vector that are contained in specified collection
- toString(): O(n)                            // string representation of vector
- iterator(): O(1)                            // returns iterator over elements
- listIterator(): O(1)                        // returns list iterator over elements
- listIterator(int index): O(1)               // returns list iterator starting at specified index
- forEach(Consumer action): O(n)              // performs action for each element
- replaceAll(UnaryOperator operator): O(n)    // replaces each element with result of applying operator
- sort(Comparator<? super E> c): O(n log n)   // sorts vector according to specified comparator
- removeIf(Predicate filter): O(n)            // removes all elements matching given predicate
- stream(): O(1)                              // returns sequential stream
- parallelStream(): O(1)                      // returns parallel stream
- spliterator(): O(1)                         // creates Spliterator over elements
- iteration (for-each or iterator): O(n)      // iterate through all elements in order


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing)
- Thread-safe:      YES (all methods synchronized)
- Maintains order:  YES (insertion order)
- Allows null:      YES
- Stable ordering:  YES (insertion order preserved)

===================================================================================================================================
*/





import java.util.Vector;

public class J10_Vector {

    public static void main(String[] args) {

        Vector<String> fruits = new Vector<>();                     // creates an empty Vector

        // ======================= Add =========================
        fruits.add("Apple");                                      // adds "Apple" to end
        fruits.add("Banana");                                     // adds "Banana" to end
        fruits.add("Cherry");                                     // adds "Cherry" to end
        fruits.add(1, "Mango");                       // inserts "Mango" at index 1
        fruits.add("Cherry");                                     // adds duplicate "Cherry"
        fruits.addElement("Grapes");                            // Vector-specific: adds "Grapes" to end
        fruits.insertElementAt("Pineapple", 0);           // Vector-specific: inserts "Pineapple" at index 0

        // ======================= Access ======================
        System.out.println("Element at index 1:         " + fruits.get(1));             // gets element using get()
        System.out.println("Element at index 0:         " + fruits.elementAt(0));       // Vector-specific: gets element at index 0
        System.out.println("First element:              " + fruits.firstElement());           // gets first element
        System.out.println("Last element:               " + fruits.lastElement());            // gets last element
        System.out.println("Contains 'Banana'?          " + fruits.contains("Banana"));     // checks if "Banana" exists
        System.out.println("Index of 'Cherry':          " + fruits.indexOf("Cherry"));      // index of first "Cherry"
        System.out.println("Last index of 'Banana':     " + fruits.lastIndexOf("Banana"));  // last index of "Banana"
        System.out.println("Size of vector:             " + fruits.size());                   // number of elements
        System.out.println("Is vector empty?            " + fruits.isEmpty());                // checks if vector is empty
        System.out.println("Capacity of vector:         " + fruits.capacity());               // current capacity

        // Iterating using for loop
        System.out.println("\nIterating using for loop:");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("Element at " + i + ": " + fruits.get(i));
        }

        // Iterating using enhanced for loop
        System.out.println("\nIterating using enhanced for loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // ======================= Update ======================
        fruits.set(2, "Orange");                        // replaces element at index 2 with "Orange"
        fruits.setElementAt("Kiwi", 1);                     // Vector-specific: replaces element at index 1 with "Kiwi"

        // ======================= Remove ======================
        fruits.remove("Apple");                                     // removes first occurrence of "Apple"
        fruits.remove(2);                                       // removes element at index 2
        fruits.removeElement("Grapes");                           // Vector-specific: removes first occurrence of "Grapes"
        fruits.removeElementAt(0);                              // Vector-specific: removes element at index 0
        fruits.removeAllElements();                                   // Vector-specific: removes all elements

        System.out.println("After removals:                " + fruits);

        // ======================= Others ======================
        // Add back elements to show sublist and capacity methods
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Cherry");

        fruits.ensureCapacity(20);                                 // ensures minimum capacity of 20
        System.out.println("Capacity after ensure:        " + fruits.capacity());  

        fruits.trimToSize();                                       // trims capacity to current size
        System.out.println("Capacity after trim:          " + fruits.capacity());  

        Vector<String> subList = new Vector<>(fruits.subList(0, 2));  // creates sublist from index 0 (inclusive) to 2 (exclusive)
        System.out.println("SubList:                     " + subList);  

        fruits.clear();                                            // removes all elements
        System.out.println("Vector after clear:           " + fruits); 

        System.out.println("\nVector Demo Completed");
    }
}


























/*
 ============================================================
                      Stack Notes
 ============================================================

- **Stack** is a class in java.util package that **extends Vector**.
- Represents a **Last-In-First-Out (LIFO) stack** of objects.
- The **last element inserted is the first one removed**.

- **Thread-safe:** Inherits synchronization from Vector → safe for multithreaded environments.  
- **Slower than ArrayDeque** in single-threaded programs due to synchronization overhead.

- Allows **duplicate elements** and **null entries**.
- Maintains **insertion order internally** (from Vector).

- **Implements:**
  → List, RandomAccess, Cloneable, Serializable interfaces (via Vector)

Example Declaration:
Stack<Integer> stack = new Stack<>();
List<String> stackList = new Stack<>();       // recommended for abstraction
Vector<String> stackVector = new Stack<>();   // technically valid but not recommended

// ======================= Constructors =======================

- Stack<>();                              // creates an empty stack

// ======================= Stack Methods (Time Complexity) =======================

- push(E item): O(1)                      // pushes item onto top of stack
- pop(): O(1)                             // removes and returns top item (throws EmptyStackException if empty)
- peek(): O(1)                            // returns top item without removing (throws EmptyStackException if empty)
- empty(): O(1)                           // returns true if stack is empty
- search(Object o): O(n)                  // returns 1-based position from top of stack, or -1 if not found

// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing via Vector)
- Thread-safe:      YES (all methods synchronized via Vector)
- Maintains order:  YES (insertion order via Vector)
- Allows null:      YES
- Stable ordering:  YES (insertion order preserved)

// ======================= Usage Notes ==========================
- Stack inherits **all Vector methods** (add, remove, get, set, etc.) but its primary stack-specific methods are push, pop, peek, empty, and search.
- Better alternatives: **ArrayDeque** (no synchronization overhead, faster for stack operations).
- Use Stack when:
  → LIFO operations are required.
  → Compatibility with legacy code relying on Stack API.

- Common applications:
  → Expression evaluation (postfix, prefix, infix conversions)
  → Undo operations
  → Parentheses balancing
  → Recursion simulation
  → Backtracking algorithms

===================================================================================================================================
*/











/*
import java.util.Stack;

public class J8_List {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();                         // creates an empty Stack

        // ======================= Add =========================
        stack.push("Apple");                                         // pushes "Apple" onto stack
        stack.push("Banana");                                        // pushes "Banana" onto stack
        stack.push("Cherry");                                        // pushes "Cherry" onto stack
        stack.push("Mango");                                         // pushes "Mango" onto stack
        stack.push("Banana");                                        // pushes another "Banana" (duplicates allowed)

        // ======================= Access ======================
        System.out.println("Top element (peek):       " + stack.peek());              // views top element without removing
        System.out.println("Element at index 1:       " + stack.get(1));              // gets element at index 1
        System.out.println("Contains 'Apple'?         " + stack.contains("Apple"));   // checks if "Apple" exists
        System.out.println("Index from top (Apple):   " + stack.search("Apple"));     // 1-based position from top (or -1 if not found)
        System.out.println("Size of stack:            " + stack.size());              // number of elements
        System.out.println("Is stack empty?           " + stack.empty());             // checks if stack is empty
        System.out.println("All elements:             " + stack);                     // prints entire stack

        // Iterating using for loop
        System.out.println("\nIterating using for loop:");
        for (int i = 0; i < stack.size(); i++) {
            System.out.println("Element at " + i + ": " + stack.get(i));
        }

        // Iterating using enhanced for loop
        System.out.println("\nIterating using enhanced for loop:");
        for (String s : stack) {
            System.out.println(s);
        }

        // ======================= Update ======================
        stack.set(1, "Orange");                                                     // replaces element at index 1 with "Orange"
        System.out.println("After set at index 1:        " + stack);

        // ======================= Remove ======================
        System.out.println("Pop element:                " + stack.pop());            // removes and returns top element
        stack.remove("Banana");                                                     // removes first occurrence of "Banana"
        stack.remove(1);                                                            // removes element at index 1
        System.out.println("After removals:             " + stack);

        // ======================= Others ======================
        stack.clear();                                                              // removes all elements
        System.out.println("Stack after clear:          " + stack);                 // prints empty stack

        System.out.println("\nStack Demo Completed");
    }
}
 
 */