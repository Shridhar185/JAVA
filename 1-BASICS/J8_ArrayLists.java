/*
 ============================================================
                          ArrayList Notes
 ============================================================

- **ArrayList** is a class in java.util package that implements the List interface.
- It is a **resizable (dynamic) array** – grows automatically when capacity is exceeded.
- Maintains **insertion order** of elements.
- Allows **duplicate elements** and **null entries**.
- Provides **fast random access** using index (time complexity O(1)).
- Slower for inserting or removing elements in the **middle or beginning** (requires shifting elements).

- **Default capacity:** 10 when created with the default constructor.
- When internal array becomes full:
  → Capacity increases by ~50% (Java 8+) or (oldCapacity + oldCapacity >> 1).  
  → Elements are copied to a new larger array (old array becomes eligible for GC).

- **Best for:**
  → Frequent random access using index
  → Maintaining ordered list with possible duplicates
  → Low insert/delete operations in the middle


// ======================= Constructors =======================
- ArrayList<>();                                  // default initial capacity (10)
- ArrayList<>(int initialCapacity);               // with specified initial capacity
- ArrayList<>(Collection<? extends E> c);         // creates list containing elements of specified collection

Example Declaration:
List<String> fruits = new ArrayList<>();
ArrayList<Integer> numbers = new ArrayList<>(20);


// ======================= ArrayList Methods (Time Complexity) =======================

// ----------------------- Add -----------------------
- add(E e): O(1) amortized                   // adds element to end of list, resizes if needed
- add(int index, E element): O(n)            // inserts element at specified index, shifts subsequent elements
- addAll(Collection<? extends E> c): O(n)    // appends all elements from collection to end
- addAll(int index, Collection<? extends E> c): O(n) // inserts all elements from collection at specified index

// ----------------------- Access -----------------------
- get(int index): O(1)                       // returns element at specified index
- size(): O(1)                               // returns number of elements in list
- isEmpty(): O(1)                            // checks if list has no elements
- contains(Object o): O(n)                   // checks if list contains specified element
- indexOf(Object o): O(n)                    // returns index of first occurrence of element, or -1 if not found
- lastIndexOf(Object o): O(n)                // returns index of last occurrence of element, or -1 if not found
- iterator(): O(1)                           // returns iterator over elements in order
- listIterator(): O(1)                       // returns list iterator over elements
- listIterator(int index): O(1)              // returns list iterator starting at specified index
- toArray(): O(n)                            // returns array containing all elements
- toArray(T[] a): O(n)                       // returns array with runtime type of specified array

// ----------------------- Update -----------------------
- set(int index, E element): O(1)            // replaces element at specified index with new element

// ----------------------- Remove -----------------------
- remove(int index): O(n)                    // removes element at specified index, shifts subsequent elements left
- remove(Object o): O(n)                     // removes first occurrence of specified element if present
- removeAll(Collection<?> c): O(n)           // removes all elements in list that are also contained in specified collection
- retainAll(Collection<?> c): O(n)           // retains only elements in list that are contained in specified collection
- clear(): O(n)                              // removes all elements from list

// ----------------------- Others -----------------------
- ensureCapacity(int minCapacity): O(n)      // increases capacity if needed to ensure minCapacity
- trimToSize(): O(n)                         // trims capacity to current size to reduce memory usage
- subList(int fromIndex, int toIndex): O(1)  // returns view of portion of list between fromIndex (inclusive) and toIndex (exclusive)
- equals(Object o): O(n)                     // compares list with specified object for equality
- hashCode(): O(n)                           // returns hash code value for list
- forEach(Consumer action): O(n)             // performs action for each element
- replaceAll(UnaryOperator operator): O(n)   // replaces each element with result of applying operator
- sort(Comparator<? super E> c): O(n log n)  // sorts list according to specified comparator
- removeIf(Predicate filter): O(n)           // removes all elements matching the given predicate
- stream(): O(1)                             // returns sequential stream
- parallelStream(): O(1)                     // returns parallel stream
- spliterator(): O(1)                        // creates a Spliterator over elements
- toString(): O(n)                           // string representation of list
- iteration (for-each or iterator): O(n)     // iterate through all elements in order


// ======================= Key Properties =======================
- Dynamic/Static:   DYNAMIC (auto-resizing, unbounded unless memory exhausted)
- Thread-safe:      NO (use synchronizedList for thread safety)
- Maintains order:  YES (insertion order)
- Allows null:      YES
- Stable ordering:  YES (insertion order preserved)

===================================================================================================================================
*/










import java.util.ArrayList;

public class J8_ArrayLists {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();         // creates an empty ArrayList

        // ======================= Add =========================
        fruits.add("Apple");                                // adds "Apple" to end of list
        fruits.add("Banana");                               // adds "Banana" to end of list
        fruits.add("Cherry");                               // adds "Cherry" to end of list
        fruits.add(1, "Mango");                 // inserts "Mango" at index 1 (shifts others right)
        fruits.add("Cherry");                               // adds another "Cherry" (duplicates allowed)

        // ======================= Access ======================
        System.out.println("Element at index 2:       " + fruits.get(2));             // gets element at index 2
        System.out.println("Contains 'Cherry'?        " + fruits.contains("Cherry"));     // checks if "Cherry" is in list
        System.out.println("Index of 'Cherry':        " + fruits.indexOf("Cherry"));      // first index of "Cherry"
        System.out.println("Last index of 'Cherry':   " + fruits.lastIndexOf("Cherry"));  // last index of "Cherry"
        System.out.println("Size of list:             " + fruits.size());                   // total number of items
        System.out.println("Is list empty?            " + fruits.isEmpty());                // checks if list is empty
        System.out.println("All elements:             " + fruits);                          // prints entire list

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
        fruits.set(2, "Orange");                        // replaces element at index 2 with "Orange"

        // ======================= Remove ======================
        fruits.remove("Apple");                                     // removes first occurrence of "Apple"
        fruits.remove(1);                                       // removes element at index 1 (based on current state)
        System.out.println("After removals:            " + fruits);

        // ======================= Others ======================
        ArrayList<String> subList = new ArrayList<>(fruits.subList(0, 2));  // creates sublist from index 0 (inclusive) to 2 (exclusive)
        System.out.println("SubList:                   " + subList);  // prints sublist

        fruits.clear();                                               // removes all elements
        System.out.println("List after clear:          " + fruits);   // prints empty list

        System.out.println("\nArrayList Demo Completed");
    }
}







