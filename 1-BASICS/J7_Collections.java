/*
==================================================================================
                           Java Collections – Conceptual Notes
==================================================================================

1. What is Java Collections Framework?
- Java Collections is a framework that provides **predefined classes and interfaces** to store and manipulate groups of objects.
- It includes data structures like **List, Set, Queue, Map** and utilities for sorting, searching, and modifying data.
- All collection classes are present in the **java.util** package.




Interface
Package: java.lang
Purpose: Defines an object that can be iterated using the enhanced for-loop (for-each loop).
Note: Root interface for all collections (enables enhanced for-loop).


Iterable (interface)
  └── Collection (interface)                    // Base interface for List, Set, Queue
        ├── List (interface)                    // Ordered collection with index access, allows duplicates
        │     ├── ArrayList (class)             // Resizable array implementation
        │     ├── LinkedList (class)            // Doubly linked list, also implements Deque
        │     ├── Vector (class)                // Legacy synchronized resizable array
        │     │     └── Stack (class)           // Subclass of Vector, LIFO stack (legacy)
        │     └── CopyOnWriteArrayList (class)  // Thread-safe ArrayList (java.util.concurrent)
        │
        ├── Set (interface)                     // Collection with no duplicate elements
        │     ├── HashSet (class)               // Hash table, no order guaranteed
        │     │     └── LinkedHashSet (class)   // Maintains insertion order
        │     ├── TreeSet (class)               // Sorted set using Red-Black tree
        │     └── EnumSet (class)               // High-performance set for enum types
        │
        └── Queue (interface)                   // FIFO collection for processing elements
              ├── Deque (interface)             // Double-ended queue, insert/remove at both ends
              │     ├── LinkedList (class)      // Implements Deque and List
              │     └── ArrayDeque (class)      // Resizable array implementation of Deque
              ├── PriorityQueue (class)         // Elements ordered by priority
              ├── ConcurrentLinkedQueue (class) // Thread-safe linked node queue (java.util.concurrent)
              └── BlockingQueue (interface)     // Thread-safe blocking queues (java.util.concurrent)
                    ├── ArrayBlockingQueue (class)
                    ├── LinkedBlockingQueue (class)
                    └── PriorityBlockingQueue (class)





Map Hierarchy (not part of Collection)
Package: java.util
Purpose: Represents a collection of key-value pairs (entries). Used to store mappings.
Note: Map is a separate root interface (not a child of Collection).

Map (interface)                                 // Stores key-value pairs (does NOT extend Collection)
  ├── HashMap (class)                           // Hash table, no order guaranteed
  │     └── LinkedHashMap (class)               // Maintains insertion order
  ├── TreeMap (class)                           // Sorted map using Red-Black tree
  ├── Hashtable (class)                         // Legacy synchronized hash table
  │     └── Properties (class)                  // Subclass for property files (String key-value)
  ├── WeakHashMap (class)                       // Keys can be garbage collected if no references elsewhere
  ├── IdentityHashMap (class)                   // Uses == instead of equals() for keys
  ├── ConcurrentHashMap (class)                 // Thread-safe hash table (java.util.concurrent)
  └── EnumMap (class)                           // Specialized map for enum keys





// Sorted & Navigable interfaces

SortedSet (interface)               // Extends Set, sorted elements
  └── TreeSet (class)               // Implements SortedSet using Red-Black tree

NavigableSet (interface)            // Extends SortedSet, provides navigation methods
  └── TreeSet (class)               // Implements NavigableSet

SortedMap (interface)               // Extends Map, sorted keys
  └── TreeMap (class)               // Implements SortedMap

NavigableMap (interface)            // Extends SortedMap, provides navigation methods
  └── TreeMap (class)               // Implements NavigableMap





// Notes:
// - List: ordered, allows duplicates.
// - Set: unique elements, no duplicates.
// - Queue: FIFO (first-in-first-out).
// - Deque: double-ended queue (insert/remove at both ends).
// - Map: stores key-value pairs (unique keys).
// - TreeSet / TreeMap: sorted order.
// - LinkedHashSet / LinkedHashMap: maintains insertion order.
// - Vector, Stack, Hashtable: legacy classes (older, synchronized).
// - Prefer ArrayList / LinkedList / HashMap over legacy classes for new code.
// - Use concurrent classes (e.g. CopyOnWriteArrayList, ConcurrentHashMap) for thread safety.
// - Stack and Vector are legacy; prefer Deque for stack or queue operations.
// - EnumSet and EnumMap: highly efficient for enum types.
// - BlockingQueue and its implementations (ArrayBlockingQueue, LinkedBlockingQueue) are essential for concurrent programming.
// - TreeSet and TreeMap implement SortedSet / SortedMap and NavigableSet / NavigableMap for sorted and navigable operations.
// - LinkedList implements both List and Deque (can act as queue, stack, or list).

















----------------------------------------------------------------------------------

2. Why Use Collections?
- To store and process dynamic data (unlike arrays, which are fixed in size).
- To use **ready-made data structures** like ArrayList, HashMap, HashSet, etc.
- To perform operations like **searching, sorting, filtering, iterating, and converting** with ease.

----------------------------------------------------------------------------------

3. Core Interfaces in Collections

| Interface  | Description                                 | Implementations                  |
|------------|---------------------------------------------|----------------------------------|
| Collection | Root of all collection interfaces           | List, Set, Queue                 |
| List       | Ordered collection with duplicates allowed  | ArrayList, LinkedList, Vector    |
| Set        | Unordered, no duplicate elements            | HashSet, LinkedHashSet, TreeSet  |
| Queue      | FIFO (First-In-First-Out) structure         | LinkedList, PriorityQueue        |
| Map        | Stores key-value pairs                      | HashMap, TreeMap, LinkedHashMap  |

Note: `Map` is not a part of `Collection` interface but belongs to the framework.

----------------------------------------------------------------------------------

4. Important Classes and Their Uses:

- **ArrayList**: Dynamic array, maintains insertion order, allows duplicates.
- **LinkedList**: Doubly linked list, good for frequent insertion/deletion.
- **HashSet**: Unordered, no duplicates, based on HashMap.
- **LinkedHashSet**: Maintains insertion order, no duplicates.
- **TreeSet**: Sorted set in natural order (or comparator), no duplicates.
- **HashMap**: Stores key-value pairs, unordered, allows one null key.
- **LinkedHashMap**: Maintains insertion order of keys.
- **TreeMap**: Sorted keys in natural/comparator order.

----------------------------------------------------------------------------------

5. Common Operations:
- Add / Remove elements
- Check if element exists
- Get size of collection
- Iterate over elements using loops or iterators
- Sort and search collections using `Collections` utility class

----------------------------------------------------------------------------------

6. Advantages:
- **Reusable**: Built-in data structures save time.
- **Flexible**: Growable size, unlike arrays.
- **Type-Safe**: With Generics (e.g., `ArrayList<String>`).
- **Powerful Utilities**: Sorting, shuffling, reversing, etc.

----------------------------------------------------------------------------------

7. Important Utility Class – Collections
- `Collections.sort(list)` – Sorts a list
- `Collections.reverse(list)` – Reverses a list
- `Collections.max(list)` / `min(list)` – Gets max/min element
- `Collections.frequency(list, element)` – Counts frequency of an element
- `Collections.shuffle(list)` – Randomly shuffles elements

==================================================================================
*/













import java.util.*;
import java.util.concurrent.*; // For concurrent collections
import java.util.EnumSet;
import java.util.EnumMap;

public class J7_Collections {
    public static void main(String[] args) {

        // ✅ List Interface Implementations (ordered, allows duplicates)
        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();
        List<String> vector = new Vector<>();                               // legacy synchronized list
        List<String> stack = new Stack<>();                                 // legacy stack (extends Vector)
        List<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();   // thread-safe list

        // ✅ Set Interface Implementations (unique elements, no duplicates)
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        Set<String> treeSet = new TreeSet<>();
        EnumSet<Day> enumSet = EnumSet.of(Day.MONDAY, Day.TUESDAY);         // efficient set for enums

        // ✅ Queue Interface Implementations (FIFO)
        Queue<Integer> linkedQueue = new LinkedList<>();                    // also implements Deque
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        Queue<Integer> concurrentLinkedQueue = new ConcurrentLinkedQueue<>(); // thread-safe queue

        // ✅ BlockingQueue Interface Implementations (concurrent queues with blocking)
        BlockingQueue<Integer> arrayBlockingQueue = new ArrayBlockingQueue<>(10);
        BlockingQueue<Integer> linkedBlockingQueue = new LinkedBlockingQueue<>();
        BlockingQueue<Integer> priorityBlockingQueue = new PriorityBlockingQueue<>();

        // ✅ Deque Interface Implementations (double-ended queue)
        Deque<Integer> arrayDeque = new ArrayDeque<>();
        Deque<Integer> linkedDeque = new LinkedList<>();

        // ✅ Map Interface Implementations (key-value pairs)
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();
        Map<Integer, String> hashtable = new Hashtable<>();                 // legacy synchronized map
        Map<Integer, String> concurrentHashMap = new ConcurrentHashMap<>(); // thread-safe map
        EnumMap<Day, String> enumMap = new EnumMap<>(Day.class);    // efficient map for enums

        // ✅ Utility Class
        Collections collectionsUtil; // (Used for utility methods like sort, reverse, shuffle, etc.)

    }

    // Example enum for EnumSet and EnumMap usage
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
}

