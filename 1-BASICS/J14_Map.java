/*

 ============================================================
                            Map Notes
 ============================================================

 - Map is an interface in java.util package that represents a collection of **key-value pairs**.
 - Each key maps to **at most one value** (no duplicate keys allowed).
 - Allows **null values**, but rules for null keys depend on implementation:
   → HashMap: Allows one null key and multiple null values.
   → LinkedHashMap: Same as HashMap, maintains insertion order.
   → TreeMap: Does **not allow null keys**, but allows null values. Maintains sorted order of keys.

 - Being an interface, it cannot be instantiated directly.
 - Common implementations include:
   → HashMap: No order, fast operations.
   → LinkedHashMap: Maintains insertion order.
   → TreeMap: Maintains sorted order based on keys.
   → Hashtable: Synchronized version, no null keys or values allowed.

 - Example declaration:
   Map<Integer, String> map = new HashMap<>();
   Map<Integer, String> map = new LinkedHashMap<>();
   Map<Integer, String> map = new TreeMap<>();
   Map<Integer, String> map = new Hashtable<>();

*/
















/*
 ============================================================
                          HashMap Notes
 ============================================================

- HashMap is a class in java.util package implementing Map interface.
- Stores key-value pairs with **unique keys** (values can be duplicate).
- Internally uses a hash table (array of buckets) with linked list or tree (for high collision buckets).
- Does NOT maintain any order (neither insertion nor sorted order).
- Allows one null key and multiple null values.
- Not synchronized (not thread-safe by default).
- Fail-fast iterator (throws ConcurrentModificationException if modified during iteration).
- Best for fast search, insertion, and deletion using keys.

- Operations like put, get, remove have average time complexity O(1).
- When multiple keys have same hash (collision), they are stored as linked list initially, later as tree nodes (if nodes > TREEIFY_THRESHOLD).

- Default initial capacity: 16
- Default load factor: 0.75
- When size exceeds (capacity × load factor), capacity doubles (rehashing).


Constructors:
- HashMap<>();                                      // default capacity (16) & load factor (0.75)
- HashMap<>(int initialCapacity);                   // with specified initial capacity
- HashMap<>(int initialCapacity, float loadFactor); // with capacity & load factor
- HashMap<>(Map<? extends K, ? extends V> m);       // initializes with entries from given map


// HashMap Methods and Time Complexities (Ordered by Add, Access, Update, Remove, Others)

// ======================= Add ========================= 
- put(K key, V value): O(1) average                 // adds or replaces value for specified key
- putIfAbsent(K key, V value): O(1)                 // adds value only if key not already mapped
- putAll(Map<? extends K, ? extends V> m): O(n)     // copies all mappings from given map

// ======================= Access ====================== 
- get(Object key): O(1) average                     // returns value mapped to key, or null if none
- getOrDefault(Object key, V defaultValue): O(1)    // returns value if key exists, else returns defaultValue
- containsKey(Object key): O(1) average             // checks if key is present
- containsValue(Object value): O(n)                 // checks if any key maps to specified value
- size(): O(1)                                      // number of key-value mappings
- isEmpty(): O(1)                                   // checks if map has no entries
- keySet(): O(n)                                    // returns Set view of keys
- values(): O(n)                                    // returns Collection view of values
- entrySet(): O(n)                                  // returns Set view of key-value pairs

// ======================= Update ====================== 
- replace(K key, V value): O(1)                     // replaces value for key if mapped
- replace(K key, V oldValue, V newValue): O(1)      // replaces value only if currently mapped to oldValue
- compute(K key, BiFunction): O(1)                  // computes new value for key using function
- computeIfAbsent(K key, Function): O(1)            // computes and adds value if key not present
- computeIfPresent(K key, BiFunction): O(1)         // computes and replaces value if key present
- merge(K key, V value, BiFunction): O(1)           // merges value for key using BiFunction

// ======================= Remove ======================
- remove(Object key): O(1) average                  // removes mapping for key if present
- remove(Object key, Object value): O(1)            // removes entry only if key maps to specified value
- clear(): O(n)                                     // removes all entries

// ======================= Others ======================
- equals(Object o): O(n)                            // compares map with specified object for equality
- toString(): O(n)                                  // string representation of map
- iteration (for-each or iterator): O(n)            // iterate through all key-value pairs

*/






/* 
import java.util.HashMap;
import java.util.Map;

public class J14_Map {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        // ======================= Add ========================= 
        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");
        students.put(101, "David");         // replaces value for key=101

        students.putIfAbsent(104, "Eve");

        HashMap<Integer, String> newStudents = new HashMap<>();
        newStudents.put(201, "Sam");
        newStudents.put(202, "Tom");
        students.putAll(newStudents);

        // ======================= Access ======================
        System.out.println("Student with roll 101:   " + students.get(101));
        System.out.println("Contains roll 102?       " + students.containsKey(102));
        System.out.println("Contains student 'Bob'?  " + students.containsValue("Bob"));
        System.out.println("Get roll 105 or default: " + students.getOrDefault(105, "Not Found"));
        System.out.println("Size:                    " + students.size());
        System.out.println("Is empty?                " + students.isEmpty());
        System.out.println("All entries:             " + students);
        System.out.println("Keys:                    " + students.keySet());
        System.out.println("Values:                  " + students.values());

        // ======================= Update ======================
        students.replace(103, "Carol");                         // replace value for key 103
        students.replace(103, "Carol", "Charlie");              // replace only if oldValue matches

        // ======================= Remove ======================
        students.remove(102);
        students.remove(103, "Charlie");                        // remove only if key maps to value
        System.out.println("After removals:           " + students);

        // ======================= Others ======================
        System.out.println("Entries (roll,name):");
        for (Map.Entry<Integer, String> entry : students.entrySet())
            System.out.println(entry.getKey() + " -> " + entry.getValue());

        System.out.println("Equals newStudents?       " + students.equals(newStudents));

        students.clear();
        System.out.println("After clear:              " + students);
    }
}

 */



































/*
 ============================================================
                        LinkedHashMap Notes
 ============================================================

- LinkedHashMap is a class in java.util package implementing Map interface.
- Stores key-value pairs with **unique keys** (values can be duplicate).
- Maintains **insertion order** of keys (or access order if access-order mode enabled).
- Internally uses a hash table + doubly linked list to maintain order.
- Allows one null key and multiple null values.
- Not synchronized (not thread-safe by default).
- Fail-fast iterator (throws ConcurrentModificationException if modified during iteration).
- Best when insertion order iteration is needed with hash table performance.

- Operations like put, get, remove have average time complexity O(1).

- Default initial capacity: 16
- Default load factor: 0.75
- When size exceeds (capacity × load factor), capacity doubles (rehashing).

Constructors:
- LinkedHashMap<>();                                                            // default capacity (16), load factor (0.75), insertion-order
- LinkedHashMap<>(int initialCapacity);                                         // with specified initial capacity
- LinkedHashMap<>(int initialCapacity, float loadFactor);                       // with capacity & load factor
- LinkedHashMap<>(int initialCapacity, float loadFactor, boolean accessOrder);  // with capacity, load factor, access order
- LinkedHashMap<>(Map<? extends K, ? extends V> m);                             // initializes with entries from given map


// LinkedHashMap Methods and Time Complexities (Ordered by Add, Access, Update, Remove, Others)

// ======================= Add ========================= 
- put(K key, V value): O(1) average                 // adds or replaces value for specified key
- putIfAbsent(K key, V value): O(1)                 // adds value only if key not already mapped
- putAll(Map<? extends K, ? extends V> m): O(n)     // copies all mappings from given map

// ======================= Access ====================== 
- get(Object key): O(1) average                     // returns value mapped to key, or null if none
- getOrDefault(Object key, V defaultValue): O(1)    // returns value if key exists, else returns defaultValue
- containsKey(Object key): O(1) average             // checks if key is present
- containsValue(Object value): O(n)                 // checks if any key maps to specified value
- size(): O(1)                                      // number of key-value mappings
- isEmpty(): O(1)                                   // checks if map has no entries
- keySet(): O(n)                                    // returns Set view of keys in insertion order
- values(): O(n)                                    // returns Collection view of values in insertion order
- entrySet(): O(n)                                  // returns Set view of key-value pairs in insertion order

// ======================= Update ====================== 
- replace(K key, V value): O(1)                     // replaces value for key if mapped
- replace(K key, V oldValue, V newValue): O(1)      // replaces value only if currently mapped to oldValue
- compute(K key, BiFunction): O(1)                  // computes new value for key using function
- computeIfAbsent(K key, Function): O(1)            // computes and adds value if key not present
- computeIfPresent(K key, BiFunction): O(1)         // computes and replaces value if key present
- merge(K key, V value, BiFunction): O(1)           // merges value for key using BiFunction

// ======================= Remove ======================
- remove(Object key): O(1) average                  // removes mapping for key if present
- remove(Object key, Object value): O(1)            // removes entry only if key maps to specified value
- clear(): O(n)                                     // removes all entries

// ======================= Others ======================
- equals(Object o): O(n)                            // compares map with specified object for equality
- toString(): O(n)                                  // string representation of map
- iteration (for-each or iterator): O(n)            // iterate through all key-value pairs in insertion order
*/






/* 
import java.util.LinkedHashMap;
import java.util.Map;

public class J14_Map {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

        // ======================= Add ========================= 
        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");
        students.put(101, "David");         // replaces value for key=101

        students.putIfAbsent(104, "Eve");

        LinkedHashMap<Integer, String> newStudents = new LinkedHashMap<>();
        newStudents.put(201, "Sam");
        newStudents.put(202, "Tom");
        students.putAll(newStudents);

        // ======================= Access ======================
        System.out.println("Student with roll 101:   " + students.get(101));
        System.out.println("Contains roll 102?       " + students.containsKey(102));
        System.out.println("Contains student 'Bob'?  " + students.containsValue("Bob"));
        System.out.println("Get roll 105 or default: " + students.getOrDefault(105, "Not Found"));
        System.out.println("Size:                    " + students.size());
        System.out.println("Is empty?                " + students.isEmpty());
        System.out.println("All entries:             " + students);
        System.out.println("Keys:                    " + students.keySet());
        System.out.println("Values:                  " + students.values());

        // ======================= Update ======================
        students.replace(103, "Carol");                         // replace value for key 103
        students.replace(103, "Carol", "Charlie");              // replace only if oldValue matches

        // ======================= Remove ======================
        students.remove(102);
        students.remove(103, "Charlie");                        // remove only if key maps to value
        System.out.println("After removals:           " + students);

        // ======================= Others ======================
        System.out.println("Entries (roll,name) in insertion order:");
        for (Map.Entry<Integer, String> entry : students.entrySet())
            System.out.println(entry.getKey() + " -> " + entry.getValue());

        System.out.println("Equals newStudents?       " + students.equals(newStudents));

        students.clear();
        System.out.println("After clear:              " + students);
    }
}
 */



































/*
 ============================================================
                          TreeMap Notes
 ============================================================

- TreeMap is a class in java.util package implementing the NavigableMap interface (which extends SortedMap).
- Stores **key-value pairs** with keys in **sorted (ascending) order** by default.
- Internally implemented using a **Red-Black Tree** (self-balancing BST).
- Does NOT allow null keys (throws NullPointerException if added); allows multiple null values.
- Not synchronized (not thread-safe by default).
- Fail-fast iterator (throws ConcurrentModificationException if modified during iteration).
- Best when **sorted order of keys** is needed with log(n) performance.

- Operations like put, get, remove have time complexity **O(log n)** due to tree traversal.

Constructors:
- TreeMap<>();                                          // creates empty TreeMap with natural ordering of keys
- TreeMap<>(Comparator<? super K> comparator);          // creates TreeMap with custom comparator for keys
- TreeMap<>(Map<? extends K, ? extends V> m);           // initializes with entries from given map (ordered by keys)
- TreeMap<>(SortedMap<K, ? extends V> m);               // initializes with entries from SortedMap

// TreeMap Methods and Time Complexities (Ordered by Add, Access, Update, Remove, Others)

// ======================= Add =========================
- put(K key, V value): O(log n)                         // associates specified value with key, replaces old value if exists
- putAll(Map<? extends K, ? extends V> m): O(n log n)   // copies all mappings from given map

// ======================= Access ======================
- get(Object key): O(log n)                             // returns value to which key is mapped, or null if none
- containsKey(Object key): O(log n)                     // checks if map contains mapping for key
- containsValue(Object value): O(n)                     // checks if map maps one or more keys to specified value
- firstKey(): O(log n)                                  // returns first (lowest) key
- lastKey(): O(log n)                                   // returns last (highest) key
- higherKey(K key): O(log n)                            // returns least key strictly greater than given key, or null
- lowerKey(K key): O(log n)                             // returns greatest key strictly less than given key, or null
- ceilingKey(K key): O(log n)                           // returns least key greater than or equal to given key, or null
- floorKey(K key): O(log n)                             // returns greatest key less than or equal to given key, or null
- getOrDefault(Object key, V defaultValue): O(log n)    // returns value if key exists, else returns defaultValue
- size(): O(1)                                          // number of key-value mappings
- isEmpty(): O(1)                                       // checks if map has no entries
- keySet(): O(n)                                        // returns NavigableSet view of keys in ascending order
- values(): O(n)                                        // returns Collection view of values in key order
- entrySet(): O(n)                                      // returns Set view of key-value pairs in ascending key order

// ======================= Update ======================
- replace(K key, V value): O(log n)                     // replaces value for key if mapped
- replace(K key, V oldValue, V newValue): O(log n)      // replaces only if currently mapped to oldValue
- compute(K key, BiFunction): O(log n)                  // computes new value for key using function
- computeIfAbsent(K key, Function): O(log n)            // computes and inserts value if key not present
- computeIfPresent(K key, BiFunction): O(log n)         // computes and replaces value if key present
- merge(K key, V value, BiFunction): O(log n)           // merges value for key using BiFunction
- putIfAbsent(K key, V value): O(log n)                 // puts value only if key is not already mapped

// ======================= Remove ======================
- remove(Object key): O(log n)                          // removes mapping for key if present
- remove(Object key, Object value): O(log n)            // removes entry only if key maps to specified value
- clear(): O(n)                                         // removes all entries

// ======================= Others ======================
- comparator(): O(1)                                    // returns comparator used for ordering, or null if natural ordering
- clone(): O(n)                                         // returns shallow copy of TreeMap
- subMap(K fromKey, K toKey): O(log n)                  // returns view of portion from fromKey (inclusive) to toKey (exclusive)
- headMap(K toKey): O(log n)                            // returns view of portion whose keys are strictly less than toKey
- tailMap(K fromKey): O(log n)                          // returns view of portion whose keys are greater than or equal to fromKey
- descendingKeySet(): O(n)                              // returns NavigableSet view of keys in descending order
- descendingMap(): O(n)                                 // returns reverse order view of the map
- equals(Object o): O(n)                                // compares map with specified object for equality
- toString(): O(n)                                      // string representation of map
- iteration (for-each or iterator): O(n)                // iterate through all key-value pairs in order

*/







/* 
import java.util.TreeMap;
import java.util.Map;

public class J14_Map {

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        // ======================= Add =========================
        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");
        students.put(101, "David");         // replaces value for key=101

        students.putIfAbsent(104, "Eve");

        TreeMap<Integer, String> newStudents = new TreeMap<>();
        newStudents.put(201, "Sam");
        newStudents.put(202, "Tom");
        students.putAll(newStudents);

        // ======================= Access ======================
        System.out.println("Student with roll 101:   " + students.get(101));
        System.out.println("Contains roll 102?       " + students.containsKey(102));
        System.out.println("Contains student 'Bob'?  " + students.containsValue("Bob"));
        System.out.println("Get roll 105 or default: " + students.getOrDefault(105, "Not Found"));
        System.out.println("First key:               " + students.firstKey());
        System.out.println("Last key:                " + students.lastKey());
        System.out.println("Higher key than 103:     " + students.higherKey(103));
        System.out.println("Lower key than 103:      " + students.lowerKey(103));
        System.out.println("Ceiling key 103:         " + students.ceilingKey(103));
        System.out.println("Floor key 103:           " + students.floorKey(103));
        System.out.println("Size:                    " + students.size());
        System.out.println("Is empty?                " + students.isEmpty());
        System.out.println("All entries:             " + students);
        System.out.println("Keys:                    " + students.keySet());
        System.out.println("Values:                  " + students.values());

        // ======================= Update ======================
        students.replace(103, "Carol");                             // replace value for key 103
        students.replace(103, "Carol", "Charlie");                  // replace only if oldValue matches

        // compute, computeIfAbsent, computeIfPresent examples
        students.compute(102, (k,v) -> v + " Updated");             // updates value for key 102
        students.computeIfAbsent(105, k -> "Frank");                // adds if key absent
        students.computeIfPresent(101, (k,v) -> v + " Edited");     // updates if key present

        students.merge(106, "Grace", (oldVal, newVal) -> oldVal + ", " + newVal); // adds new entry
        students.merge(102, "Extra", (oldVal, newVal) -> oldVal + ", " + newVal); // updates existing entry

        // ======================= Remove ======================
        students.remove(102);
        students.remove(103, "Charlie");                   // remove only if key maps to value
        System.out.println("After removals:           " + students);

        // ======================= Others ======================
        System.out.println("Comparator used:          " + students.comparator()); // null -> natural ordering

        System.out.println("Entries (roll,name) in sorted order:");
        for (Map.Entry<Integer, String> entry : students.entrySet())
            System.out.println(entry.getKey() + " -> " + entry.getValue());

        System.out.println("Descending key set:       " + students.descendingKeySet());
        System.out.println("SubMap 101 to 200:        " + students.subMap(101, 200));
        System.out.println("HeadMap (<200):           " + students.headMap(200));
        System.out.println("TailMap (>=103):          " + students.tailMap(103));

        System.out.println("Equals newStudents?       " + students.equals(newStudents));

        students.clear();
        System.out.println("After clear:              " + students);
    }
}




 */





