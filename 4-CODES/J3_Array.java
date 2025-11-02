// Finding the Single Number in an Array : O(n)
// Find Maximum Profit from Stock Prices : O(n) 
// Find Buying and Selling Days for Maximum Profit : O(n)
// Find Equilibrium Indices in an Array : O(n)
// Finding Leaders in an Array : O(n)
// Find the Smallest Positive Missing Number : O(nlogn)
// Push All Zeroes to the End : O(n)
// Separating 0s, 1s, and 2s in an Array : O(n)
// Find Insert Position in Sorted Array : O(logn)
// Minimize Height Difference After Modification by k : O(nlog n)
// Maximum Consecutive Ones with k Zero Flips : O(N) 
// Rotate an Array Left or Right by num positions : O(n) 
// Sorting First Half in Ascending and Second Half in Descending Order : O(nlogn) 
// Previous Smaller Element (Left Side) : O(N) 
// Previous Greater Element (Left Side) : O(N) 
// Next Smaller Element : O(N)
// Next Greater Element : O(N)
// Length of Longest consecutive numbers present on Array : O(N) 
// Kth Largest Element Using Min Heap : O(NlogK)
// Kth Smallest Element Using Max Heap : O(NlogK) 
// Finding Duplicates in an Array using HashSet and HashMap : O(N) 
// Finding the Majority Element : O(n)
// Replace elements by its rank in the array in Sorted array : O(n log n)
// Number of Good Pairs : O(N) 
// Two Sum - Check Pair with Given Sum : O(N)
// Two Sum — Return Indices of Two Numbers That Add Up to Target: O(N)
// All Target Sum Pairs Indices : O(n)
// Find All Pairs with Given Sum in an Array and Sort Them : O(N^2 + K log K)
// NOT DONE____________
// Merge Overlapping Intervals : O(n log n)
// Check Can You Reach the End of the Array : O(N) 
// Minimum Jumps to Reach the End of an Array : O(N)











// Finding the Single Number in an Array : O(N) ===============================================================
// https://leetcode.com/problems/single-element-in-a-sorted-array/

/* 
public class J3_Array {
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num; // XOR with each element
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 2, 4, 4};
        System.out.println("Single number is: " + singleNumber(arr)); // Output: 3
    }
}
 */














// Find Maximum Profit from Stock Prices : O(n) =====================================================================          
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

/* 
public class J3_Array {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;                           // update minimum price so far
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;               // update max profit
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Maximum Profit: " + maxProfit(prices)); // Output: 5
    }
}
 */















// Find Buying and Selling Days for Maximum Profit : O(n) ==========================================================================

/* 
public class J3_Array {
    public static void findBestDays(int[] prices) {
        int minPrice = prices[0];
        int minDay = 0;
        int maxProfit = 0;
        int buyDay = 0;
        int sellDay = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                minDay = i; // update buying day
            }

            int profit = prices[i] - minPrice;
            if (profit > maxProfit) {
                maxProfit = profit;
                buyDay = minDay;
                sellDay = i; // update selling day
            }
        }

        if (maxProfit > 0) {
            System.out.println("Buy on Day: " + buyDay + ", Sell on Day: " + sellDay + ", Profit: " + maxProfit);
        } else {
            System.out.println("No profitable transaction possible.");
        }
    }

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        findBestDays(prices); // Output: Buy on Day: 1, Sell on Day: 4, Profit: 5
    }
}
 */














// Find Equilibrium Indices in an Array : O(n) =====================================================================================               
// https://www.geeksforgeeks.org/problems/equilibrium-point-1587115620/1

/* 
public class J3_Array {
    public static int findEquilibrium(int arr[]) {
        int rightsum = 0, leftsum = 0;

        for (int num : arr){
            rightsum += num;
        }

        for (int i = 0; i < arr.length; i++) {
            rightsum -= arr[i];
            if (leftsum == rightsum) return i;
            leftsum += arr[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {-7, 1, 5, 2, -4, 3, 0};
        int index = findEquilibrium(arr);
        if (index != -1)
            System.out.println("Equilibrium Index: " + index);
        else
            System.out.println("No Equilibrium Index Found");
    }
}
 */












// Finding Leaders in an Array : O(N) ==============================================================================================          
// A leader in an array is an element that is greater than all elements to its right. 
// https://www.geeksforgeeks.org/problems/leaders-in-an-array-1587115620/1

/* 
import java.util.ArrayList;
import java.util.Collections;

public class J3_Array {
    static ArrayList<Integer> leaders(int arr[]) {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();
        int maxright = arr[n - 1];
        ans.add(maxright);

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= maxright) {  // include equal elements
                maxright = arr[i];
                ans.add(maxright);
            }
        }
        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {61, 6, 61, 17, 10, 5};
        ArrayList<Integer> result = leaders(arr);
        System.out.println("Leaders: " + result);
    }
}
 */










// Find the Smallest Positive Missing Number (NOT OPTIMISED) : O(nlogn) ============================================================================ 
// https://leetcode.com/problems/first-missing-positive/

/* 
import java.util.Arrays;
public class J3_Array {
    public static int smallestMissingPositive(int[] nums) {
        Arrays.sort(nums);

        int smallest = 1;           // The smallest positive number to check

        for (int num : nums) {
            if (num == smallest) {
                smallest++;         // If found, check next number
            }
        }

        return smallest;
    }

    public static void main(String[] args) {
        int[] nums = {3, 4, -1, 1,};
        System.out.println("Smallest Missing Positive: " + smallestMissingPositive(nums)); // Output: 2

        int[] nums2 = {1, 2, 0};
        System.out.println("Smallest Missing Positive: " + smallestMissingPositive(nums2)); // Output: 3
    }
}
 */








// Push All Zeroes to the End : O(N) ===============================================================================================
// https://leetcode.com/problems/move-zeroes/

/* 
import java.util.Arrays;
public class J3_Array {

    public static void moveZeroes(int[] nums) {
        int indx = 0; 
        // Step 1: Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[indx++] = nums[i];
            }
        }
        // Step 2: Fill remaining positions with zeros
        for (int i = indx; i < nums.length; i++) {
            nums[indx++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {0, 1, 0, 3, 12};
        moveZeroes(nums1);
        System.out.println("After moving zeros: " + Arrays.toString(nums1)); // [1, 3, 12, 0, 0]
    }
}
 */












// Separating 0s, 1s, and 2s in an Array : O(n) ==================================================================================== 
// https://www.geeksforgeeks.org/problems/sort-an-array-of-0s-1s-and-2s4231/1

/* 
import java.util.Arrays;
public class J3_Array {

    public static void swap(int[] arr, int low, int high) {
        int temp = arr[low];
        arr[low] = arr[high];
        arr[high] = temp;
    }

    public static void sort012(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                swap(arr, low, mid);
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else { // arr[mid] == 2
                swap(arr, mid, high);
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {0, 1, 2, 1, 0, 2, 1, 0};
        sort012(arr1);
        System.out.println("Sorted Array: " + Arrays.toString(arr1)); // [0, 0, 0, 1, 1, 1, 2, 2]
    }
}
 */













// Find Insert Position in Sorted Array : O(logn) ==================================================================================
// https://leetcode.com/problems/search-insert-position/

/* 
import java.util.Arrays;
public class J3_Array {
    
    public static int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;         // Found target
            } else if (nums[mid] < target) {
                left = mid + 1;     // Search right half
            } else {
                right = mid - 1;    // Search left half
            }
        }

        return left;                // If not found, left is the insert position
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 6};
        System.out.println("Original Array: " + Arrays.toString(nums));
        int target1 = 5;
        int target2 = 2;
        System.out.println("Insert position of " + target1 + " : " + searchInsert(nums, target1)); // Output: 2
        System.out.println("Insert position of " + target2 + " : " + searchInsert(nums, target2)); // Output: 1
        
    }
}
 */













// Minimize Height Difference After Modification by k : O(Nlog N) ==================================================================
// https://www.geeksforgeeks.org/problems/minimize-the-heights-i/1

/* 
import java.util.Arrays;
public class J3_Array {

    public static int getMinDifference(int[] arr, int k) {
        int n = arr.length;
        if (n == 1) return 0;

        Arrays.sort(arr);

        int result = arr[n - 1] - arr[0]; // Initial difference

        for (int i = 1; i < n; i++) {
            int maxHeight = Math.max(arr[i-1] + k, arr[n-1] - k);
            int minHeight = Math.min(arr[0] + k, arr[i] - k);
            result = Math.min(result, maxHeight - minHeight);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 5, 8, 10};
        int k1 = 2;
        System.out.println(getMinDifference(arr1, k1)); // Output: 5
    }
}
 */

















// Maximum Consecutive Ones with k Zero Flips : O(N) ======================================================= 
// https://leetcode.com/problems/max-consecutive-ones-iii/

/* 
public class J3_Array {
    
    public static int longestOnes(int[] nums, int k) {
        int left = 0, right = 0;
        int zeroCount = 0;
        int maxLen = 0;

        while (right < nums.length) {
            if (nums[right] == 0) {
                zeroCount++;
            }
            while (zeroCount > k) {
                if (nums[left] == 0) {
                    zeroCount--;
                }
                left++;  
            }
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 0, 0, 1, 1, 1, 0, 1};
        int k = 2;
        System.out.println("Maximum Consecutive Ones: " + longestOnes(nums, k));
    }
}
 */










// Rotate an Array Left or Right by k positions : O(n) ========================================================================
// https://leetcode.com/problems/rotate-array/

/* 
import java.util.Arrays;
public class J3_Array {

    // Helper function to reverse a subarray
    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // Rotate array k times clockwise (right rotation)
    public static void rotateRight(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;
        k = k % n;  // handle k > n
        if (k == 0) return;

        reverse(arr, 0, n - 1);      // Reverse whole array
        reverse(arr, 0, k - 1);      // Reverse first k elements
        reverse(arr, k, n - 1);      // Reverse remaining n-k elements
    }

    // Rotate array k times anticlockwise (left rotation)
    public static void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;
        k = k % n;  // handle k > n
        if (k == 0) return;

        reverse(arr, 0, k - 1);      // Reverse first k elements
        reverse(arr, k, n - 1);      // Reverse remaining n-k elements
        reverse(arr, 0, n - 1);      // Reverse whole array
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int k1 = 2;
        rotateRight(arr1, k1);
        System.out.println("Clockwise Rotation: " + Arrays.toString(arr1)); // [5, 6, 1, 2, 3, 4]

        int[] arr2 = {1, 2, 3, 4, 5, 6};
        int k2 = 2;
        rotateLeft(arr2, k2);
        System.out.println("Anticlockwise Rotation: " + Arrays.toString(arr2)); // [3, 4, 5, 6, 1, 2]
    }
}
 */













// Sorting First Half in Ascending and Second Half in Descending Order : O(nlogn) ================================================
// https://www.geeksforgeeks.org/problems/sort-first-half-in-ascending-and-second-half-in-descending1714/1

/* 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class J3_Array {

    // Function to sort first half ascending and second half descending
    public static void sortHalfAscDesc(ArrayList<Integer> list) {
        int n = list.size();
        int mid = n / 2;

        Collections.sort(list.subList(0, mid));                               // Sort first half ascending
        Collections.sort(list.subList(mid, n), Collections.reverseOrder());   // Sort second half descending
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4));

        System.out.println("Original list:                                                 " + list);
        sortHalfAscDesc(list);
        System.out.println("After sorting first half ascending and second half descending: " + list);
    }
}
 */













// Previous Smaller Element (Left Side) : O(N) ==============================================================
// https://www.geeksforgeeks.org/problems/previous-smaller-element/1

/* 
import java.util.ArrayList;
import java.util.Stack;

public class J3_Array {

    public static ArrayList<Integer> prevSmaller(int[] arr) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                ans.add(-1);
            } else {
                ans.add(st.peek());
            }
            st.push(arr[i]);
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};
        ArrayList<Integer> result = prevSmaller(arr);

        System.out.print("Previous Smaller Elements: ");
        System.out.println(result);
    }
}
 */
















// Previous Greater Element (Left Side) : O(N) ==============================================================================
// https://www.geeksforgeeks.org/problems/previous-greater-element/1

/* 
import java.util.ArrayList;
import java.util.Stack;

public class J3_Array {

    static ArrayList<Integer> preGreaterEle(int[] arr) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                ans.add(-1);
            } else {
                ans.add(st.peek());
            }
            st.push(arr[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {10, 4, 2, 20, 40, 12, 30};
        ArrayList<Integer> result = preGreaterEle(arr);
        System.out.print("Previous Greater Elements: ");
        System.out.println(result);
    }
}
 */










// Next Smaller Element : O(N) ===============================================================
// https://www.geeksforgeeks.org/problems/immediate-smaller-element1142/1

/* 
import java.util.ArrayList;
import java.util.Stack;
import java.util.Collections;

public class J3_Array {

    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) ans.add(-1);
            else ans.add(st.peek());
            st.push(arr[i]);
        }
        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {4, 8, 5, 2, 25};
        System.out.print("Next Smaller Elements: ");
        System.out.println(nextSmallerEle(arr));
    }
}
 */











// Next Greater Element : O(N) =============================================================================
// https://www.geeksforgeeks.org/problems/next-larger-element-1587115620/1

/* 
import java.util.ArrayList;
import java.util.Stack;
import java.util.Collections;

public class J3_Array {

    public static ArrayList<Integer> nextLargerElement(int[] arr) {
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) ans.add(-1);
            else ans.add(st.peek());
            st.push(arr[i]);
        }
        Collections.reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 25};
        System.out.print("Next Greater Elements: ");
        System.out.println(nextLargerElement(arr));
    }
}
 */













// Length of Longest consecutive numbers present on Array : O(N) ================================================================
// https://leetcode.com/problems/longest-consecutive-sequence/

/* 
import java.util.HashSet;
public class J3_Array {
    public static void main(String[] args) {
        int[] nums1 = {100, 4, 200, 1, 3, 2};
        int[] nums2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};

        System.out.println("Output 1: " + longestConsecutive(nums1)); // 4
        System.out.println("Output 2: " + longestConsecutive(nums2)); // 9
    }

    public static int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int longest = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1;

                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }
                longest = Math.max(longest, currentLength);
            }
        }
        return longest;
    }
}
 */










// Kth Largest Element Using Min Heap : O(NlogK) ===============================================================
// https://www.geeksforgeeks.org/problems/kth-smallest-element5635/1

/* 
import java.util.PriorityQueue;
public class J3_Array {

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // Min Heap

        for (int num : nums) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // remove smallest to keep size k
            }
        }

        return minHeap.peek(); // Root of minHeap is kth largest
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int k1 = 2;
        System.out.println("2nd largest element: " + findKthLargest(nums1, k1)); // 5

    }
}
 */

















// Kth Smallest Element Using Max Heap : O(NlogK) ============================================================
// https://www.geeksforgeeks.org/problems/kth-smallest-element5635/1

/* 
import java.util.PriorityQueue;
import java.util.Collections;

public class J3_Array {

    public static int findKthSmallest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : nums) {
            maxHeap.add(num);
            if (maxHeap.size() > k) {
                maxHeap.poll(); // remove largest in heap to keep size k
            }
        }

        return maxHeap.peek();  // Root of maxHeap is kth smallest
    }

    public static void main(String[] args) {
        int[] nums1 = {10, 5, 4, 3, 48, 6, 2, 33, 53, 10};
        int k1 = 4;
        System.out.println("4th smallest element: " + findKthSmallest(nums1, k1)); // 5
    }
}
 */













// Finding Duplicates in an Array using HashSet and HashMap : O(N) ====================================================================

/* 
import java.util.*;
public class J3_Array {
    
    public static List<Integer> findDuplicatesWithSet(int[] arr) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {       // add returns false if num already present
                duplicates.add(num);
            }
        }
        return new ArrayList<>(duplicates);
    }

    public static List<Integer> findDuplicatesWithMap(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> duplicates = new ArrayList<>();

        for (int num : arr) {
            int count = map.getOrDefault(num, 0) + 1
            map.put(num, count); // count frequency
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 3};
        System.out.println(findDuplicatesWithSet(arr)); // Output: [2, 3]
        System.out.println(findDuplicatesWithMap(arr)); // Output: [2, 3]
    }
}
 */













// Finding the Majority Element : O(n) ================================================================================================
// https://leetcode.com/problems/majority-element/

/* 
import java.util.*;
public class J3_Array {

    // Approach 1: Using HashMap to count frequencies
    public static int majorityElementWithMap(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > n / 2) {
                return num;  
            }
        }

        return -1; 
    }

    // Approach 2: Boyer-Moore Voting Algorithm
    public static int majorityElementBoyerMoore(int[] nums) {
        int count = 0, candidate = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num; // set new candidate
            }
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2, 2, 3};

        System.out.println(majorityElementWithMap(nums)); // Output: 2
        System.out.println(majorityElementBoyerMoore(nums)); // Output: 2
    }
}
 */













// Replace elements by its rank in the array in Sorted array : O(n log n) ===========================================================
// https://leetcode.com/problems/rank-transform-of-an-array/

/* 
import java.util.TreeSet;
import java.util.HashMap;
import java.util.Arrays;

public class J3_Array {
    public static int[] arrayRank(int[] arr) {
        // Step 1: Copy to TreeSet to get unique sorted elements
        TreeSet<Integer> set = new TreeSet<>();
        for (int num : arr) {
            set.add(num);
        }

        // Step 2: Map each unique value to its rank
        HashMap<Integer, Integer> rankMap = new HashMap<>();
        int rank = 1;
        for (int num : set) {
            rankMap.put(num, rank++);
        }

        // Step 3: Replace elements with their rank
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rankMap.get(arr[i]);
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {40, 10, 20, 30, 20};
        System.out.println("Original Array:      " + Arrays.toString(arr));
        int[] rankedArr = arrayRank(arr);
        System.out.println("Rank Replaced Array: " + Arrays.toString(rankedArr));
    }
}
 */









// Number of Good Pairs : O(N) =============================================================================
// https://leetcode.com/problems/number-of-good-pairs/

/* 
import java.util.HashMap;
public class J3_Array {

    public static int numIdenticalPairs(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int count = 0;
        for (int num : nums) {
            count += freq.getOrDefault(num, 0);
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 1, 3};
        System.out.println(numIdenticalPairs(nums)); // 4
    }
}
 */












// Two Sum - Check Pair with Given Sum : O(N) ========================================================================
// https://www.geeksforgeeks.org/problems/key-pair5616/1

/* 
import java.util.HashSet;
import java.util.Set;

public class J3_Array {
    public static boolean isTargetSumPresent(int[] nums, int target) {
        Set<Integer> set = new HashSet<>();
        
        for (int num : nums) {
            int diff = target - num;
            if (set.contains(diff)) {
                return true;  
            }
            set.add(num);  
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        System.out.println("Is target sum present: " + isTargetSumPresent(arr, target)); // Output: true
    }
}
 */











// Two Sum — Return Indices of Two Numbers That Add Up to Target: O(N) =================================
// https://leetcode.com/problems/two-sum/

/* 
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class J3_Array {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey(diff)) {
                return new int[]{map.get(diff), i};
            }
            map.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 7, 11, 15};
        System.out.println(Arrays.toString(twoSum(nums1, 9)));
    }
}
 */














// All Target Sum Pairs Indices : O(n) =============================================================================

/* 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class J3_Array {
    public static List<int[]> allTwoSum(int[] nums, int target) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int rem = target - nums[i];
            if (map.containsKey(rem)) {
                result.add(new int[]{map.get(rem), i}); // add each pair
            }
            map.put(nums[i], i); // store current number with its index
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, -2, 9, 3, 6};
        int target = 9;
        List<int[]> pairs = allTwoSum(arr, target);
        
        if (!pairs.isEmpty()) {
            for (int[] pair : pairs) {
                System.out.println(pair[0] + " " + pair[1]);
            }
        } else {
            System.out.println("No pairs found");
        }
    }
}
 */
















// Find All Pairs with Given Sum in an Array and Sort Them : O(N^2 + K log K) ================================================================================

/* 
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class J3_Array {
    public static List<int[]> findPairs(int[] arr, int target) {
        List<int[]> pairs = new ArrayList<>();

        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    int[] pair = new int[2];
                    pair[0] = Math.min(arr[i], arr[j]);
                    pair[1] = Math.max(arr[i], arr[j]);
                    pairs.add(pair);
                }
            }
        }

        // Sort the pairs based on first element, then second element
        Collections.sort(pairs, (a, b) -> {
            if(a[0] != b[0]) {
                return a[0] - b[0];
            } else {
                return a[1] - b[1];
            }
        });

        return pairs;
    }

    public static void printPairs(List<int[]> pairs) {
        for(int[] pair : pairs) {
            System.out.println(pair[0] + " " + pair[1]);
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 7, -1, 5};
        int target = 6;

        System.out.println("Array:");
        for(int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Pairs with sum " + target + " sorted:");
        List<int[]> result = findPairs(arr, target);
        printPairs(result);
    }
}
 */











// below not done 







// Merge Overlapping Intervals : O(n log n) =============================================================================
// https://leetcode.com/problems/merge-intervals/

/* 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class J3_Array {
    public static int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) return intervals;
        
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]); // sort by start time
        
        List<int[]> result = new ArrayList<>();
        int[] current = intervals[0];
        result.add(current);
        
        for (int[] interval : intervals) {
            if (interval[0] <= current[1]) {
                current[1] = Math.max(current[1], interval[1]); // merge overlapping
            } else {
                current = interval;
                result.add(current);
            }
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        int[][] merged = merge(intervals);
        
        for (int[] interval : merged) {
            System.out.println(interval[0] + " " + interval[1]);
        }
    }
}
 */


























// Check Can You Reach the End of the Array : O(N) ==================================================
// https://leetcode.com/problems/jump-game/

/* 
public class J3_Array {

    public static boolean canReachEnd(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            // If current index is beyond the furthest reachable point
            if (i > maxReach) {
                return false;
            }
            // Update the maximum reachable index
            maxReach = Math.max(maxReach, i + nums[i]);
        }

        return true; // You can reach the end
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 3, 1, 1, 4};
        int[] nums2 = {3, 2, 1, 0, 4};

        System.out.println("Can reach end (nums1): " + canReachEnd(nums1)); // true
        System.out.println("Can reach end (nums2): " + canReachEnd(nums2)); // false
    }
}
 */










// Minimum Jumps to Reach the End of an Array : O(N) ==================================================
// https://www.geeksforgeeks.org/problems/minimum-number-of-jumps-1587115620/1


/* 
public class J3_Array {

    public static int minJumps(int[] arr) {
        int n = arr.length;
        
        // If array has only one element, we are already at the end
        if (n <= 1) return 0;
        
        // If the first element is 0, we can’t move anywhere
        if (arr[0] == 0) return -1;

        int jumps = 0;       // Count of jumps
        int farthest = 0;    // Farthest index reachable
        int currentEnd = 0;  // End of the range for the current jump

        for (int i = 0; i < n - 1; i++) {
            farthest = Math.max(farthest, i + arr[i]);

            // When we reach the end of the current range
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;

                // If we have reached or passed the end
                if (currentEnd >= n - 1)
                    return jumps;
            }
        }

        return -1; // If end is not reachable
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9};
        int[] arr2 = {1, 4, 3, 2, 6, 7};
        int[] arr3 = {0, 10, 20};

        System.out.println("Minimum jumps (arr1): " + minJumps(arr1)); // 3
        System.out.println("Minimum jumps (arr2): " + minJumps(arr2)); // 2
        System.out.println("Minimum jumps (arr3): " + minJumps(arr3)); // -1
    }
}
 */





