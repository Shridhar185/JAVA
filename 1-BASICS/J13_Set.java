/*

 ============================================================
                            Set Notes
 ============================================================

 - Set is an interface in java.util package that extends Collection.
 - Represents a collection of unique elements (no duplicates allowed).
 - Allows at most one null element (HashSet and LinkedHashSet allow null, TreeSet does not).

 - Being an interface, it cannot be instantiated directly.
 - Common implementations include:
   → HashSet: No order, fast operations.
   → LinkedHashSet: Maintains insertion order.
   → TreeSet: Maintains sorted order.

 - Example declaration:
   Set<String> fruits = new HashSet<>();
   Set<String> set = new LinkedHashSet<>();
   Set<String> set = new TreeSet<>();

*/








/*
 ============================================================
                          HashSet Notes
 ============================================================

- **HashSet** is a class in java.util package that implements the Set interface.
- Stores a collection of **unique elements** (no duplicates allowed).
- Internally backed by a **HashMap** (each element is stored as a key with a dummy value).
- Does **NOT maintain any order** (neither insertion nor sorted order).
- Allows **only one null element**.
- Not synchronized (thread-unsafe by default).
- Fail-fast iterator (throws ConcurrentModificationException if structurally modified during iteration).

- Best for:
  → **Fast search**, insertion, and deletion when uniqueness is needed.
  → Ignoring duplicates silently without errors.

- Operations like add, remove, contains have average time complexity **O(1)**.

- **Default initial capacity:** 16  
- **Default load factor:** 0.75  
- When size exceeds (capacity × load factor), capacity increases via **rehashing**.


// ======================= Constructors =======================
- HashSet<>();                                         // default capacity (16) & load factor (0.75)
- HashSet<>(Collection<? extends E> c);                // initializes with elements from given collection
- HashSet<>(int initialCapacity);                      // with specified initial capacity
- HashSet<>(int initialCapacity, float loadFactor);    // with capacity & load factor

Example Declaration:
HashSet<String> set = new HashSet<>();


// ======================= HashSet Methods (Time Complexity O(1) unless noted) =======================

// ----------------------- Add -----------------------
- add(E e):                        // adds element if not present, returns true if set changed
- addAll(Collection<? extends E> c): O(n) // adds all elements from specified collection

// ----------------------- Access -----------------------
- contains(Object o):             // checks if set contains specified element
- size():                         // returns number of elements in set
- isEmpty():                      // checks if set is empty
- iterator(): O(n)                // returns iterator over elements (order not guaranteed)
- toArray(): O(n)                 // returns array containing all elements
- toArray(T[] a): O(n)            // returns array with runtime type of specified array

// ----------------------- Remove -----------------------
- remove(Object o):                // removes specified element if present, returns true if removed
- removeAll(Collection<?> c): O(n) // removes all elements in set that are contained in specified collection
- clear(): O(n)                    // removes all elements from set

// ----------------------- Update -----------------------
- retainAll(Collection<?> c): O(n) // retains only elements in set that are also in specified collection

// ----------------------- Others -----------------------
- equals(Object o): O(n)           // compares specified object with set for equality
- hashCode(): O(n)                 // returns hash code value for set
- spliterator(): O(1)              // creates a Spliterator over elements
- stream(): O(n)                   // returns sequential stream
- parallelStream(): O(n)           // returns parallel stream
- toString(): O(n)                 // string representation
- iteration (for-each or iterator): O(n) // iterate through all elements


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use Collections.synchronizedSet for thread safety)
- Maintains order:  NO
- Allows null:      YES (only one null element)
- Stable ordering:  NO (no guaranteed order)

===================================================================================================================================
*/





/*
import java.util.HashSet;
import java.util.Set;

public class J9_Set {

    public static void main(String[] args) {

        HashSet<String> fruits = new HashSet<>();           // create an empty HashSet to store fruit names

        // ======================= Add =========================
        fruits.add("Apple");                                // add "Apple" to the set
        fruits.add("Banana");                               // add "Banana" to the set
        fruits.add("Cherry");                               // add "Cherry" to the set
        fruits.add("Apple");                                // duplicate "Apple" is ignored silently

        HashSet<String> moreFruits = new HashSet<>();
        moreFruits.add("Mango");
        moreFruits.add("Papaya");
        fruits.addAll(moreFruits);                          // adds all elements from moreFruits

        // ======================= Access ======================
        System.out.println("Contains 'Apple'?         " + fruits.contains("Apple"));    // check if "Apple" is in the set
        System.out.println("Size of set:              " + fruits.size());               // print total number of unique items
        System.out.println("Is set empty?             " + fruits.isEmpty());            // check whether the set has any elements
        System.out.println("All elements:             " + fruits);                      // print entire set

        // Iterating through the set using enhanced for loop
        System.out.println("Iterating over set:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // ======================= Update ======================
        // No direct update method in HashSet; update requires remove old + add new if changing value

        // ======================= Remove ======================
        fruits.remove("Banana");                                                   // removes "Banana" if present
        fruits.removeAll(moreFruits);                                              // removes all elements that exist in moreFruits
        System.out.println("After removals:           " + fruits);

        // ======================= Others ======================
        System.out.println("Equals moreFruits?        " + fruits.equals(moreFruits)); // compares sets for equality

        fruits.clear();                                                            // removes all elements from the set
        System.out.println("Set after clear:          " + fruits);                 // prints empty set

        System.out.println("\n HashSet Demo Completed");
    }
}





























/*
 ============================================================
                      LinkedHashSet Notes
 ============================================================

- **LinkedHashSet** is a class in java.util package that implements the Set interface and extends HashSet.
- Stores a collection of **unique elements (no duplicates allowed)**.
- Internally uses a **hash table + doubly linked list** to maintain insertion order.
- Maintains **insertion order** of elements (elements are returned in the order they were added).
- Allows only **one null element**.
- Not synchronized (thread-unsafe by default).
- Fail-fast iterator (throws ConcurrentModificationException if structurally modified during iteration).

- Slightly slower than HashSet due to maintaining insertion order.

- **Best for:**
  → Storing unique elements with predictable iteration order.
  → When HashSet performance is needed but insertion order is important.

- Operations like add, remove, contains have average time complexity **O(1)**.

- **Default initial capacity:** 16  
- **Default load factor:** 0.75  
- When size exceeds (capacity × load factor), capacity increases via **rehashing**.


// ======================= Constructors =======================
- LinkedHashSet<>();                                      // default capacity (16) & load factor (0.75)
- LinkedHashSet<>(Collection<? extends E> c);             // initializes with elements from given collection
- LinkedHashSet<>(int initialCapacity);                   // with specified initial capacity
- LinkedHashSet<>(int initialCapacity, float loadFactor); // with capacity & load factor

Example Declaration:
LinkedHashSet<String> set = new LinkedHashSet<>();


// ======================= LinkedHashSet Methods (Time Complexity O(1) unless noted) =======================

// ----------------------- Add -----------------------
- add(E e):                        // adds element if not present, maintains insertion order
- addAll(Collection<? extends E> c): O(n) // adds all elements from specified collection

// ----------------------- Access -----------------------
- contains(Object o):             // checks if set contains specified element
- size():                         // returns number of elements in set
- isEmpty():                      // checks if set is empty
- iterator(): O(n)                // returns iterator over elements in insertion order
- toArray(): O(n)                 // returns array containing all elements in insertion order
- toArray(T[] a): O(n)            // returns array with runtime type of specified array in insertion order

// ----------------------- Remove -----------------------
- remove(Object o):                // removes specified element if present, returns true if removed
- removeAll(Collection<?> c): O(n) // removes all elements in set that are contained in specified collection
- clear(): O(n)                    // removes all elements from set

// ----------------------- Update -----------------------
- retainAll(Collection<?> c): O(n) // retains only elements in set that are also in specified collection

// ----------------------- Others -----------------------
- equals(Object o): O(n)           // compares specified object with set for equality
- hashCode(): O(n)                 // returns hash code value for set
- spliterator(): O(1)              // creates a Spliterator over elements
- stream(): O(n)                   // returns sequential stream
- parallelStream(): O(n)           // returns parallel stream
- toString(): O(n)                 // string representation
- iteration (for-each or iterator): O(n) // iterate through all elements in insertion order


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use Collections.synchronizedSet for thread safety)
- Maintains order:  YES (insertion order preserved)
- Allows null:      YES (only one null element)
- Stable ordering:  YES (insertion order is stable)

===================================================================================================================================
*/








/*
import java.util.LinkedHashSet;

public class J10_LinkedHashSet {

    public static void main(String[] args) {

        LinkedHashSet<String> fruits = new LinkedHashSet<>();    // maintains insertion order

        // ======================= Add =========================
        fruits.add("Apple");                                     // adds "Apple" to the set
        fruits.add("Banana");                                    // adds "Banana" to the set
        fruits.add("Cherry");                                    // adds "Cherry" to the set
        fruits.add("Apple");                                     // duplicate "Apple" ignored
        fruits.add(null);                                        // allows one null value

        LinkedHashSet<String> moreFruits = new LinkedHashSet<>();
        moreFruits.add("Mango");
        moreFruits.add("Papaya");
        fruits.addAll(moreFruits);                               // adds all elements from moreFruits

        // ======================= Access ======================
        System.out.println("Contains 'Apple'?           " + fruits.contains("Apple"));  // checks if "Apple" exists
        System.out.println("Size of set:                " + fruits.size());             // total number of unique items
        System.out.println("Is set empty?               " + fruits.isEmpty());          // checks if set is empty
        System.out.println("All elements:               " + fruits);                    // prints entire set

        // Iterating using enhanced for loop
        System.out.println("\nIterating using enhanced for loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Iterating using iterator
        System.out.println("\nIterating using iterator:");
        var iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // ======================= Update ======================
        // No direct update method in LinkedHashSet;
        // To "update" an element, remove old value and add new value.

        // ======================= Remove ======================
        fruits.remove("Banana");                                // removes "Banana" if present
        fruits.removeAll(moreFruits);                           // removes all elements also present in moreFruits
        System.out.println("After removals:              " + fruits);

        fruits.clear();                                          // removes all elements from the set
        System.out.println("Set after clear:             " + fruits);

        // ======================= Others ======================
        System.out.println("Does fruits equal moreFruits? " + fruits.equals(moreFruits)); // compares two sets for equality

        moreFruits.retainAll(fruits);                           // retains only elements common with fruits (fruits is empty here)
        System.out.println("moreFruits after retainAll(fruits): " + moreFruits);

        moreFruits.removeAll(fruits);                           // removes all elements also present in fruits
        System.out.println("moreFruits after removeAll(fruits): " + moreFruits);

        System.out.println("\nLinkedHashSet Demo Completed");
    }
}


































/*
 ============================================================
                          TreeSet Notes
 ============================================================

- **TreeSet** is a class in java.util package that implements the NavigableSet interface (which extends SortedSet and Set).
- Stores a collection of **unique elements (no duplicates allowed)**.
- Internally uses a **Red-Black Tree** (self-balancing binary search tree).
- Maintains elements in **sorted (ascending) order** by default (natural ordering of elements or via custom comparator).
- Does **NOT allow null elements** (throws NullPointerException if added).
- Not synchronized (thread-unsafe by default).
- Fail-fast iterator (throws ConcurrentModificationException if structurally modified during iteration).

- **Best for:**
  → Storing unique elements with automatic sorting  
  → NavigableSet operations like ceiling, floor, higher, lower, subset queries

- Operations like add, remove, contains have time complexity **O(log n)**.

- **Duplicate elements** are ignored silently (no error or exception).


// ======================= Constructors =======================
- TreeSet<>();                                  // creates empty TreeSet with natural ordering
- TreeSet<>(Comparator<? super E> comparator);  // creates TreeSet with custom comparator for ordering
- TreeSet<>(Collection<? extends E> c);         // initializes TreeSet with elements from collection (sorted)
- TreeSet<>(SortedSet<E> s);                    // initializes TreeSet with elements from another sorted set

Example Declaration:
TreeSet<Integer> set = new TreeSet<>();
TreeSet<String> set = new TreeSet<>(Collections.reverseOrder());


// ======================= TreeSet Methods (Time Complexity O(log n) unless noted) =======================

// ----------------------- Add -----------------------
- add(E e):                                     // adds element if not present, maintains sorted order
- addAll(Collection<? extends E> c): O(n log n) // adds all elements from specified collection

// ----------------------- Access -----------------------
- contains(Object o):                           // checks if set contains specified element
- size(): O(1)                                  // returns number of elements in set
- isEmpty(): O(1)                               // checks if set is empty
- iterator(): O(n)                              // returns iterator over elements in ascending order
- descendingIterator(): O(n)                    // returns iterator over elements in descending order
- toArray(): O(n)                               // returns array containing all elements in sorted order
- toArray(T[] a): O(n)                          // returns array with runtime type of specified array in sorted order
- first():                                      // returns first (lowest) element
- last():                                       // returns last (highest) element
- higher(E e):                                  // returns least element strictly greater than given element, else null
- lower(E e):                                   // returns greatest element strictly less than given element, else null
- ceiling(E e):                                 // returns least element greater than or equal to given element, else null
- floor(E e):                                   // returns greatest element less than or equal to given element, else null

// ----------------------- Remove -----------------------
- remove(Object o):                             // removes specified element if present
- removeAll(Collection<?> c): O(n log n)        // removes all elements in set that are contained in specified collection
- clear(): O(n)                                 // removes all elements from set

// ----------------------- Update -----------------------
- retainAll(Collection<?> c): O(n log n)        // retains only elements in set that are also in specified collection

// ----------------------- Others -----------------------
- equals(Object o): O(n)                        // compares specified object with set for equality
- hashCode(): O(n)                              // returns hash code value for set
- comparator(): O(1)                            // returns comparator used for ordering, or null if natural ordering
- clone(): O(n)                                 // returns a shallow copy of TreeSet
- subSet(E fromElement, E toElement): O(log n)  // returns view of portion from fromElement (inclusive) to toElement (exclusive)
- headSet(E toElement): O(log n)                // returns view of elements less than toElement
- tailSet(E fromElement): O(log n)              // returns view of elements greater than or equal to fromElement
- pollFirst(): O(log n)                         // retrieves and removes first (lowest) element, or null if empty
- pollLast(): O(log n)                          // retrieves and removes last (highest) element, or null if empty
- stream(): O(n)                                // returns sequential stream
- parallelStream(): O(n)                        // returns parallel stream
- spliterator(): O(1)                           // creates a Spliterator over elements
- toString(): O(n)                              // string representation
- iteration (for-each or iterator): O(n)        // iterate through all elements in ascending order


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use Collections.synchronizedSortedSet for thread safety)
- Maintains order:  YES (natural or comparator order)
- Allows null:      NO
- Stable ordering:  YES (always sorted order)

===================================================================================================================================
*/







/*
import java.util.TreeSet;

public class J9_Set {

    public static void main(String[] args) {

        TreeSet<String> fruits = new TreeSet<>();             // stores elements in sorted (natural) order

        // ======================= Add =========================
        fruits.add("Banana");                                 // adds "Banana" in sorted order
        fruits.add("Apple");                                  // adds "Apple" in sorted order
        fruits.add("Cherry");                                 // adds "Cherry" in sorted order
        fruits.add("Apple");                                  // duplicate ignored

        // fruits.add(null);                                  // throws NullPointerException (TreeSet does not allow null)

        TreeSet<String> moreFruits = new TreeSet<>();
        moreFruits.add("Mango");
        moreFruits.add("Papaya");
        fruits.addAll(moreFruits);                            // adds all elements from moreFruits

        // ======================= Access ======================
        System.out.println("Contains 'Apple'?           " + fruits.contains("Apple"));   // checks if "Apple" exists
        System.out.println("Size of set:                " + fruits.size());              // total number of unique items
        System.out.println("Is set empty?               " + fruits.isEmpty());           // checks if set is empty
        System.out.println("All elements (sorted):      " + fruits);                     // prints entire set in sorted order

        System.out.println("\nFirst element:             " + fruits.first());            // first (lowest) element
        System.out.println("Last element:                " + fruits.last());             // last (highest) element
        System.out.println("Element higher than 'Apple': " + fruits.higher("Apple"));    // least element > "Apple"
        System.out.println("Element lower than 'Cherry': " + fruits.lower("Cherry"));    // greatest element < "Cherry"
        System.out.println("Ceiling of 'Apple':          " + fruits.ceiling("Apple"));   // least element >= "Apple"
        System.out.println("Floor of 'Blueberry':        " + fruits.floor("Blueberry")); // greatest element <= "Blueberry"

        // Iterating using enhanced for loop
        System.out.println("\nIterating using enhanced for loop (sorted order):");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Iterating using iterator
        System.out.println("\nIterating using iterator (sorted order):");
        var iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // ======================= Update ======================
        // No direct update method in TreeSet;
        // To "update" an element, remove old value and add new value (maintains sorted order).

        // ======================= Remove ======================
        fruits.remove("Banana");                               // removes "Banana" if present
        fruits.removeAll(moreFruits);                         // removes all elements that exist in moreFruits
        System.out.println("After removals:              " + fruits);

        fruits.clear();                                        // removes all elements
        System.out.println("Set after clear:             " + fruits);

        // ======================= Others ======================
        System.out.println("Does fruits equal moreFruits? " + fruits.equals(moreFruits)); // compares sets for equality

        moreFruits.retainAll(fruits);                         // retains only elements common with fruits (fruits is empty here)
        System.out.println("moreFruits after retainAll(fruits): " + moreFruits);

        moreFruits.removeAll(fruits);                         // removes all elements also present in fruits
        System.out.println("moreFruits after removeAll(fruits): " + moreFruits);

        System.out.println("\nTreeSet Demo Completed");
    }
}

 */