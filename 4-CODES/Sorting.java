// Given a list of non-negative integers, arrange them such that they form the largest number.


// in oops
// transferred.sort((s1, s2) -> Double.compare(s2.getRatePerSecond(), s1.getRatePerSecond()));  for double comparion sort in desc 
// Arrays.sort(result, (a, b) -> a.getPlayerName().compareTo(b.getPlayerName()));               for string type comparision
// Collections.sort(playersList, (a, b) -> a.getPlayerId() - b.getPlayerId());                  for int type for asce or desc









// Sort an array of integers in ascending order for array: O(n log n)
// Sort an array of integers in ascending and descending order for collection: O(n log n) 
// Sort an array of strings lexicographically : O(n log n) 
// Sort an array of strings by length ascending : O(n log n) 
// Sort an array of strings by length ascending, and lexicographically if same length : O(n log n)
// Sort an array of strings by length descending, and reverse lex order if same length : O(n log n)
// Sort an array of strings by last character, lex if same : O(n log n)
// Sort an array of strings by number of vowels, lex order if same : O(n log n)
// Sort array elements by frequency (ascending), then by number (ascending) — O(n log n)
// Sort list of pairs by first element (ascending), then by second element (ascending) — O(n log n)
// Sort pairs by second element (descending), and if equal, by first element (ascending) — O(n log n)
// Sort 2D points by their distance from origin (ascending) — O(n log n)





// Sort an array of integers in ascending order : O(n log n) ================================================

/* 
import java.util.Arrays;

public class Sorting {

    public static void sortAscending(int[] arr) {
        Arrays.sort(arr);                           // sorts in-place in ascending order
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3};
        sortAscending(arr);

        System.out.println("Sorted array in ascending order:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
 */













// Sort an array of integers in ascending and descending order : O(n log n) ===================================================
// Reason: Collections.reverse() works only on List<Integer>, not on int[].

/* 
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Sorting {

    public static void sortDescending(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            list.add(num);
        }

        Collections.sort(list);         // sort List Ascending
        Collections.reverse(list);      // reverse List to Descending

        // Copy back to original array
        for (int i = 0; i < arr.length; i++) {
            arr[i] = list.get(i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3};
        sortDescending(arr);

        System.out.println("Sorted array in descending order:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
 */














// Sort an array of strings lexicographically : O(n log n) ===================================================

/* 
import java.util.Arrays;

public class Sorting {

    public static void sortStringsLex(String[] arr) {
        Arrays.sort(arr); // sorts strings lexicographically
    }

    public static void main(String[] args) {
        String[] arr = {"banana", "apple", "grape", "orange"};

        sortStringsLex(arr);

        System.out.println("Sorted array of strings lexicographically:");
        for (String str : arr) {
            System.out.print(str + " ");
        }
    }
}
 */













// Sort an array of strings by length ascending : O(n log n) ==========================================================

/* 
import java.util.Arrays;
public class Sorting {

    public static void sortByLength(String[] arr) {
        Arrays.sort(arr, (a, b) -> a.length() - b.length());
    }

    public static void main(String[] args) {
        String[] arr = {"Tiger","Lion","Cat","Bat","Dog"};
        sortByLength(arr);

        System.out.println("Sorted array of strings by length:");
        for (String s : arr) {
            System.out.print(s + " ");
        }
    }
}
 */

















// Sort an array of strings by length, and lexicographically if same length : O(n log n) =====================

/* 
import java.util.Arrays;

public class Sorting {
    public static void sortByLength(String[] arr) {
        Arrays.sort(arr, (a, b) -> {
            if (a.length() != b.length()) {
                return a.length() - b.length();     // sort by length
            } else {
                return a.compareTo(b);              // sort lexicographically if same length
            }
        });
    }

    public static void main(String[] args) {
        String[] arr = {"Tiger","Lion","Cat","Bat","Dog"};
        sortByLength(arr);

        System.out.println("Sorted array of strings by length and lex order:");
        for (String s : arr) {
            System.out.print(s + " ");
        }
    }
}
 */














// Sort an array of strings by length descending, and reverse lex order if same length : O(n log n) ===========

/* 
import java.util.Arrays;
public class Sorting {

    public static void sortByLengthReverse(String[] arr) {
        Arrays.sort(arr, (a, b) -> {
            if (b.length() != a.length()) {
                return b.length() - a.length();     // length descending
            } else {
                return b.compareTo(a);              // reverse lexicographical order if same length
            }
        });
    }

    public static void main(String[] args) {
        String[] arr = {"Tiger","Lion","Cat","Bat","Dog"};
        sortByLengthReverse(arr);

        System.out.println("Sorted array by length descending and reverse lex order:");
        for (String s : arr) {
            System.out.print(s + " ");
        }
    }
}
 */















// Sort array of strings by last character, lex if same : O(n log n) ==========================================
// Reason: Uses custom comparator comparing last char, then lexicographical order.

/* 
import java.util.Arrays;

public class Sorting {

    public static void sortByLastChar(String[] arr) {
        Arrays.sort(arr, (a, b) -> {
            char lastA = a.charAt(a.length() - 1);
            char lastB = b.charAt(b.length() - 1);

            if (lastA != lastB) {
                return lastA - lastB; // compare by last character
            } else {
                return a.compareTo(b); // lexicographical if same last char
            }
        });
    }

    public static void main(String[] args) {
        String[] arr = {"Tiger","Lion","Cat","Bat","Dog","Zebra"};
        sortByLastChar(arr);

        System.out.println("Sorted array by last character and lex order:");
        for (String s : arr) {
            System.out.print(s + " ");
        }
    }
}
 */

















// Sort array of strings by number of vowels, lex order if same : O(n log n) ================================

/* 
import java.util.Arrays;
public class Sorting {

    public static void sortByVowelCount(String[] arr) {
        Arrays.sort(arr, (a, b) -> {
            int vowelsA = countVowels(a);
            int vowelsB = countVowels(b);
            if (vowelsA != vowelsB) {
                return vowelsA - vowelsB;   // sort by vowel count
            } else {
                return a.compareTo(b);      // lex order if same vowel count
            }
        });
    }

    public static int countVowels(String s) {
        int count = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String[] arr = {"Tiger","Lion","Cat","Bat","Elephant","Zebra"};
        sortByVowelCount(arr);

        System.out.println("Sorted by number of vowels:");
        for (String s : arr) {
            System.out.print(s + " ");
        }
    }
}
 */
















// Sort List array based on frequency, then by number ascending : O(n log n) ===============================

/* 
import java.util.*;
public class Sorting {

    public static void sortByFrequency(List<Integer> list) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : list) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        Collections.sort(list, (a, b) -> {
            int f1 = freq.get(a);
            int f2 = freq.get(b);
            if (f1 != f2) {
                return f1 - f2;     // ascending frequency
            } else {
                return a - b;       // ascending number
            }
        });
    }

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(4, 5, 6, 5, 4, 3, 6, 8);
        sortByFrequency(list);

        System.out.println("Sorted by frequency then number:");
        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}
 */














// Sort List array based on frequency, then by number ascending : O(n log n)
// Sort all pairs by first element, then second element : O(n log n) ==========================================
// ➡ Primitive arrays (int[]) cannot use comparator.
// ➡ Object arrays (Integer[], int[][], String[]) can use comparator.

/* 
import java.util.Arrays;

public class Sorting {

    public static void sortPairs(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0]; // sort by first element
            } else {
                return a[1] - b[1]; // if same, sort by second element
            }
        });
    }

    public static void main(String[] args) {
        int[][] pairs = { {1,4}, {3,2}, {1,2}, {2,5} };
        sortPairs(pairs);

        System.out.println("Sorted pairs:");
        for (int[] pair : pairs) {
            System.out.println(pair[0] + " " + pair[1]);
        }
    }
}
 */








// Sort pairs by second element descending, first element ascending if same : O(n log n) ======================
// Reason: Arrays.sort supports comparator for int[][] as it is Object[], each element being int[].

/* 
import java.util.Arrays;

public class Sorting {

    public static void sortPairsBySecondDesc(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> {
            if (a[1] != b[1]) {
                return b[1] - a[1]; // second element descending
            } else {
                return a[0] - b[0]; // first element ascending if same second
            }
        });
    }

    public static void main(String[] args) {
        int[][] pairs = { {1,4}, {3,2}, {2,4}, {1,2} };
        sortPairsBySecondDesc(pairs);

        System.out.println("Pairs sorted by second descending, first ascending:");
        for (int[] pair : pairs) {
            System.out.println(pair[0] + " " + pair[1]);
        }
    }
}
 */














// Sort 2D points by distance from origin : O(n log n) ========================================================
// Distance from origin calculated as x^2 + y^2 (no sqrt needed since relative order remains same).

/* 
import java.util.Arrays;
public class Sorting {

    public static void sortByDistance(int[][] points) {
        Arrays.sort(points, (a, b) -> {
            int distA = a[0]*a[0] + a[1]*a[1];
            int distB = b[0]*b[0] + b[1]*b[1];
            return distA - distB; // ascending order
        });
    }

    public static void main(String[] args) {
        int[][] points = { {1,2}, {3,4}, {0,0} };
        sortByDistance(points);

        System.out.println("Points sorted by distance from origin:");
        for (int[] point : points) {
            System.out.println(point[0] + " " + point[1]);
        }
    }
}
 */
