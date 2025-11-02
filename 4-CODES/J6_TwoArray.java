// Merge 2 sorted arrays without using extra space : O(NlogN)
// Merge 2 Sorted Arrays In-Place : O(M + N)
// Merge K Sorted Arrays — O(N*Mlog(N*M)) 
// Intersection of Two Arrays – No Duplicates Allowed : O(m+n)  
// Intersection of Two Arrays (with Duplicate Elements Allowed): O(m + n) 
// Union of Two Arrays – Duplicates not Allowed : O(m+n)
// Scalar Product (Dot Product) of Two Vectors : O(N)
// Minimum and Maximum Scalar Product: O(n log n)
// Median of Two Sorted Arrays: (O(n + m)) 
// Sort one array (A1) according to another array (A2) : O(n log n + m) 













// Merge 2 sorted arrays without using extra space : O(NlogN) ========================================================
// https://www.geeksforgeeks.org/problems/merge-k-sorted-arrays/1

/* 
import java.util.Arrays;
public class J6_TwoArray {
    public static void merge(long[] a, long[] b, int n, int m) {
        int i = n - 1;
        int j = 0;

        while (i >= 0 && j < m) {
            if (a[i] > b[j]) {
                long temp = a[i];
                a[i] = b[j];
                b[j] = temp;
            }
            i--;
            j++;
        }
        Arrays.sort(a);
        Arrays.sort(b);
    }

    public static void main(String[] args) {
        long[] a = {1, 5, 9, 10, 15, 20};
        long[] b = {2, 3, 8, 13};
        int n = a.length, m = b.length;

        merge(a, b, n, m);

        System.out.print("a[] = ");
        for (long x : a) System.out.print(x + " ");
        System.out.print("\nb[] = ");
        for (long x : b) System.out.print(x + " ");
    }
}
 */











// Merge 2 Sorted Arrays In-Place : O(M + N) ___________________________________________________________________
// https://leetcode.com/problems/merge-sorted-array/

/* 
public class J6_TwoArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;          
        int k = m + n - 1;      

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5, 7, 0, 0, 0}; // nums1 has extra space for nums2
        int[] nums2 = {2, 6, 8};
        int m = 4, n = 3;

        merge(nums1, m, nums2, n);

        System.out.print("Merged Array: ");
        for (int num : nums1) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
 */











// Merge K Sorted Arrays — O(N*Mlog(N*M)) ==================================================================================
// https://www.geeksforgeeks.org/problems/merge-k-sorted-arrays/1

/* 
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class J6_TwoArray {
    public static List<Integer> mergeArrays(int[][] mat) {
        List<Integer> merged = new ArrayList<>();

        for (int[] row : mat) {
            for (int num : row) {
                merged.add(num);
            }
        }

        Collections.sort(merged);       // Sort the combined list
        return merged;
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 3, 5, 7},
            {2, 4, 6, 8},
            {0, 9, 10, 11}
        };

        List<Integer> result = mergeArrays(mat);
        System.out.println(result);
    }
}
 */








 
// Intersection of Two Arrays – No Duplicates Allowed : O(m+n) =========================================================================
// https://www.geeksforgeeks.org/problems/intersection-of-two-arrays-with-duplicate-elements/1

/* 
import java.util.ArrayList;
import java.util.HashSet;

public class J6_TwoArray {
    public static ArrayList<Integer> intersect(int[] a, int[] b) {
        HashSet<Integer> setA = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int num : a) {
            setA.add(num);
        }

        for (int num : b) {
            if (setA.contains(num)) {
                result.add(num);
            }
        }

        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 1, 3, 1};
        int[] b = {3, 1, 3, 4, 1};

        System.out.println(intersect(a, b));
    }
}
 */












// Intersection of Two Arrays (with Duplicate Elements Allowed): O(m + n) ====================================================

/* 
import java.util.ArrayList;
import java.util.HashMap;

public class J6_TwoArray {
    public static ArrayList<Integer> intersect(int[] a, int[] b) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : a) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int num : b) {
            if (freq.containsKey(num) && freq.get(num) > 0) {
                result.add(num);
                freq.put(num, freq.get(num) - 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 1, 3, 1};
        int[] b = {3, 1, 3, 4, 1};

        System.out.println(intersect(a, b));
    }
}
 */












// Union of Two Arrays – Duplicates not Allowed : O(m+n) ================================================================
// https://www.geeksforgeeks.org/problems/union-of-two-arrays3538/1

/* 
import java.util.ArrayList;
import java.util.HashSet;

public class J6_TwoArray {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        HashSet<Integer> set = new HashSet<>();

        // Add all elements from both arrays
        for (int num : a) set.add(num);
        for (int num : b) set.add(num);

        // Convert set to ArrayList
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 1};
        int[] b = {3, 2, 2, 3, 3, 2};

        System.out.println(findUnion(a, b)); // Output: [1, 2, 3]
    }
}
 */














// Scalar Product (Dot Product) of Two Vectors : O(N) =====================================================

/* 
import java.util.Scanner;

public class J6_TwoArray {

    public static long scalarProduct(int[] v1, int[] v2) {
        long product = 0;
        for (int i = 0; i < v1.length; i++) {
            product += (long) v1[i] * v2[i];
        }
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] v1 = new int[n];
        int[] v2 = new int[n];

        System.out.print("Enter elements of first vector: ");
        for (int i = 0; i < n; i++) v1[i] = sc.nextInt();

        System.out.print("Enter elements of second vector: ");
        for (int i = 0; i < n; i++) v2[i] = sc.nextInt();

        System.out.println("Scalar Product: " + scalarProduct(v1, v2));
        sc.close();
    }
}
 */












// Minimum and Maximum Scalar Product: O(n log n) ==================================================================

/* 
import java.util.Arrays;

public class J6_TwoArray {

    public static long minScalarProduct(int[] v1, int[] v2) {
        Arrays.sort(v1);
        Arrays.sort(v2);

        // Reverse v2 to descending for minimum product
        for (int i = 0, j = v2.length - 1; i < j; i++, j--) {
            int temp = v2[i];
            v2[i] = v2[j];
            v2[j] = temp;
        }

        long product = 0;
        for (int i = 0; i < v1.length; i++) {
            product += (long) v1[i] * v2[i];
        }
        return product;
    }
 
    public static long maxScalarProduct(int[] v1, int[] v2) {
        Arrays.sort(v1);
        Arrays.sort(v2);   

        long product = 0;
        for (int i = 0; i < v1.length; i++) {
            product += (long) v1[i] * v2[i];
        }
        return product;
    }

    // Main Method
    public static void main(String[] args) {
        int[] v1 = {1, 2, 1, 3, 1};
        int[] v2 = {3, 1, 3, 4, 1};

        System.out.println("Minimum Scalar Product: " + minScalarProduct(v1, v2));
        System.out.println("Maximum Scalar Product: " + maxScalarProduct(v1, v2));
    }
}
 */
















// Median of Two Sorted Arrays: (O(n + m)) =================================================================
// https://leetcode.com/problems/median-of-two-sorted-arrays/

/* 
public class J6_TwoArray {

    public static double findMedianSorted2(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        int[] merged = new int[n + m];
        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (nums1[i] < nums2[j]){
                merged[k++] = nums1[i++];
            } else{
                merged[k++] = nums2[j++];
            }
        }

        while (i < n) merged[k++] = nums1[i++];
        while (j < m) merged[k++] = nums2[j++];

        int total = merged.length;
        if (total % 2 == 0)
            return (merged[total / 2 - 1] + merged[total / 2]) / 2.0;
        else
            return merged[total / 2];
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3};
        int[] nums2 = {2};

        System.out.println("Median (Merged Approach): " + findMedianSorted2(nums1, nums2));
    }
}
 */











// Sort one array (A1) according to another array (A2) : O(n log n + m) ==========================================
// https://www.geeksforgeeks.org/problems/relative-sorting4323/1

/* 
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class J6_TwoArray {

    static void relativeSort(int[] a1, int[] a2) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : a1){
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        int index = 0;
        for (int num : a2) {
            if (count.containsKey(num)) {
                int freq = count.get(num);
                for (int i = 0; i < freq; i++)
                    a1[index++] = num;

                count.remove(num);
            }
        }
        List<Integer> remaining = new ArrayList<>(count.keySet());
        Collections.sort(remaining);
        for (int num : remaining) {
            int freq = count.get(num);
            for (int i = 0; i < freq; i++)
                a1[index++] = num;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {4, 1, 3, 3,2, 1, 2};
        int[] a2 = {3, 2, 1};

        relativeSort(a1, a2);

        System.out.print("Sorted a1 according to a2: ");
        for (int num : a1)      System.out.print(num + " ");
    }
}
 */
