


/*

 ============================================================
                  Collections & Arrays Notes
 ============================================================

- java.util.Collections and java.util.Arrays are utility classes.
- Collections: methods for **manipulating collections (List, Set, etc)**.
- Arrays: methods for **manipulating arrays**.
- All methods are **static**.

- To use: Collections.methodName() or Arrays.methodName()

// ======================= Collections ========================
- sort(List<T> list): void                                  // sorts list in natural order
- sort(List<T> list, Comparator): void                      // sorts list using comparator
- reverse(List<?> list): void                               // reverses order of elements
- shuffle(List<?> list): void                               // randomly shuffles elements
- swap(List<?> list, int i, int j): void                    // swaps elements at indices i and j
- fill(List<? super T> list, T obj): void                   // replaces all elements with obj
- frequency(Collection<?> c, Object o): int                 // counts occurrences of o in c
- disjoint(Collection<?> c1, Collection<?> c2): boolean     // true if no common elements
- copy(List<? super T> dest, List<? extends T> src): void   // copies src into dest
- binarySearch(List<? extends Comparable> list, key): int   // index of key or negative insertion point
- min(Collection<? extends T> coll): T                      // minimum element
- max(Collection<? extends T> coll): T                      // maximum element
- synchronizedList(List<T> list): List<T>                   // thread-safe list wrapper
- synchronizedSet(Set<T> s): Set<T>                         // thread-safe set wrapper
- synchronizedMap(Map<K,V> m): Map<K,V>                     // thread-safe map wrapper
- unmodifiableList(List<? extends T> list): List<T>         // read-only list
- unmodifiableSet(Set<? extends T> s): Set<T>               // read-only set
- unmodifiableMap(Map<? extends K, ? extends V> m): Map<K,V> // read-only map

// ======================= Arrays =============================
- sort(array): void                             // sorts entire array in ascending order
- sort(array, fromIndex, toIndex): void         // sorts array from fromIndex (inclusive) to toIndex (exclusive)
- binarySearch(array, key): int                 // index of key or negative insertion point
- fill(array, value): void                      // fills entire array with value
- fill(array, fromIndex, toIndex, value): void  // fills part of array
- copyOf(array, newLength): array               // copies array to new array with specified length
- copyOfRange(array, from, to): array           // copies specified range to new array
- equals(array1, array2): boolean               // checks if arrays are equal
- toString(array): String                       // returns string representation of array
- deepEquals(array1, array2): boolean           // compares nested arrays
- deepToString(array): String                   // string representation of nested array

// ======================= Summary ============================
- Collections: For **List/Set/Map manipulations**.
- Arrays: For **array operations**.
- All methods are **static** and used as utility helpers in programs.

*/














import java.util.*;
import java.util.Arrays;

public class J16_Methods {

    public static void main(String[] args) {

        // ======================= Collections ========================

        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 9, 1, 7));

        // Sorting
        Collections.sort(numbers);                            // [1, 2, 5, 7, 9]
        System.out.println("Sorted: " + numbers);

        // Reversing
        Collections.reverse(numbers);                         // [9, 7, 5, 2, 1]
        System.out.println("Reversed: " + numbers);

        // Shuffling
        Collections.shuffle(numbers);                         // random order
        System.out.println("Shuffled: " + numbers);

        // Swapping
        Collections.swap(numbers, 0, numbers.size() - 1);   // swaps first and last
        System.out.println("Swapped first and last: " + numbers);

        // Filling
        Collections.fill(numbers, 10);                    // fills all with 10
        System.out.println("Filled with 10: " + numbers);

        // Frequency
        int freq = Collections.frequency(numbers, 10);      // counts occurrences of 10
        System.out.println("Frequency of 10: " + freq);

        // Disjoint
        List<Integer> listA = Arrays.asList(1, 2, 3);
        List<Integer> listB = Arrays.asList(4, 5, 6);
        System.out.println("Disjoint: " + Collections.disjoint(listA, listB)); // true

        // Copying
        List<Integer> src = Arrays.asList(11, 22, 33);
        List<Integer> dest = new ArrayList<>(Arrays.asList(0, 0, 0));
        Collections.copy(dest, src);
        System.out.println("Copied List: " + dest);

        // Binary Search
        List<Integer> sortedList = Arrays.asList(1, 3, 5, 7, 9);
        int index = Collections.binarySearch(sortedList, 5);   // returns 2
        System.out.println("Index of 5: " + index);

        // Min & Max
        System.out.println("Min: " + Collections.min(sortedList)); // 1
        System.out.println("Max: " + Collections.max(sortedList)); // 9

        // Synchronized Wrapper
        List<Integer> syncList = Collections.synchronizedList(new ArrayList<>());
        syncList.add(100);
        System.out.println("Synchronized List: " + syncList);

        // Unmodifiable Wrapper
        List<Integer> readOnlyList = Collections.unmodifiableList(sortedList);
        System.out.println("Unmodifiable List: " + readOnlyList);
        // readOnlyList.add(10); // throws UnsupportedOperationException

    
    
    
    
    
    
    
    
        // ======================= Arrays =============================

        int[] arr = {5, 2, 8, 1, 9};

        // Sorting
        Arrays.sort(arr);                                               // [1, 2, 5, 8, 9]
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // Binary Search
        int idx = Arrays.binarySearch(arr, 5);                      // returns 2
        System.out.println("Index of 5: " + idx);

        // Filling
        Arrays.fill(arr, 7);                                        // fills all with 7
        System.out.println("Filled Array: " + Arrays.toString(arr));

        // Copying
        int[] copied = Arrays.copyOf(arr, 3);                 // copies first 3 elements
        System.out.println("Copied Array: " + Arrays.toString(copied));

        int[] rangeCopy = Arrays.copyOfRange(arr, 1, 4);        // copies index 1 to 3
        System.out.println("Copy of Range: " + Arrays.toString(rangeCopy));

        // Equals
        int[] arr2 = {7, 7, 7, 7, 7};
        System.out.println("Arrays equal: " + Arrays.equals(arr, arr2)); // true

        // To String
        System.out.println("Array as String: " + Arrays.toString(arr));

        // Deep Equals & Deep ToString
        int[][] deepArr1 = {{1,2}, {3,4}};
        int[][] deepArr2 = {{1,2}, {3,4}};
        System.out.println("Deep Equals: " + Arrays.deepEquals(deepArr1, deepArr2)); // true
        System.out.println("Deep ToString: " + Arrays.deepToString(deepArr1));

    }

}
