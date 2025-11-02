// Print All Subarrays of an Array and Count Them : O(n^3) 
// Maximum Subarray Sum (Kadane’s Algorithm) : O(N) 
// Maximum Subarray Product : O(n) 
// Check Subarray Sum Equals Target : O(n) 
// Count Subarrays with Sum Equal to K : O(n)
// Length of the Largest Subarray with Sum k : O(n) 
// Find Subarray with Given Sum (Only for positive elements) : O(n)
// Print Subarrays with Sum Equal to Target : O(N)
// Sum of All Subarrays : O(n)
// Subarrays with Even Sums : O(n) 
// Subarrays with Odd Sums : O(n) 
// Finding Maximum value in subarray of size k in Sliding Window : O(n)  





// ============================================================== SubSet ==================================================================

// Maximum Subset Sum : O(N) 
// Maximum product of a triplet in array : O(nlogn) 
// Determine if array arr can be split into three equal sum sets : O(n)













// Print All Subarrays of an Array and Count Them : O(n^3) =========================================================
// https://www.geeksforgeeks.org/problems/generating-all-subarrays/1

/* 
import java.util.ArrayList;
import java.util.List;

public class J4_SubArray {
    static List<List<Integer>> getAllSubarrays(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        int n = arr.length;

        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                List<Integer> ans = new ArrayList<>();
                for (int i = start; i <= end; i++) {
                    ans.add(arr[i]);
                }
                res.add(ans);
            }
        }
        return res;
    }

    static int countSubarrays(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> res = getAllSubarrays(arr);
        for (List<Integer> sub : res) {
            System.out.println(sub);
        }
        System.out.println("Total subarrays: " + res.size());
        int n = arr.length;
        System.out.println("Total subarrays: " + countSubarrays(n));
    }
}
 */













// Maximum Subarray Sum (Kadane’s Algorithm) : O(N) =====================================================================
// https://www.geeksforgeeks.org/problems/kadanes-algorithm-1587115620/1

/* 
public class J4_SubArray {
    static int maxSubarraySum(int[] arr) {
        int maxSoFar = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSoFar = Math.max(maxSoFar, currentSum);
        }

        return maxSoFar;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxSum = maxSubarraySum(arr);
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }
}
 */












// Maximum Subarray Product : O(n) ====================================================================================
// https://www.geeksforgeeks.org/problems/maximum-product-subarray3604/1

/* 
public class J4_SubArray {

    static int maxProductSubarray(int[] arr) {
        int n = arr.length;
        int maxProd = arr[0];
        int minProd = arr[0];
        int result = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(arr[i], maxProd * arr[i]);
            minProd = Math.min(arr[i], minProd * arr[i]);
            result = Math.max(result, maxProd);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4};
        int maxProduct = maxProductSubarray(arr);
        System.out.println("Maximum Product Subarray: " + maxProduct);
    }
}
 */










// Check Subarray Sum Equals Target : O(n) ==========================================================================

/* 
import java.util.HashMap;
public class J4_SubArray {

    static boolean checkSubarraySum(int[] arr, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == target){
                return true;
            }     
            if (mp.containsKey(sum - target)){
                return true;
            }
            mp.put(sum, i);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int target = 33;
        boolean exists = checkSubarraySum(arr, target);
        System.out.println("Subarray with sum " + target + " exists: " + exists);
    }
}
 */










// Count Subarrays with Sum Equal to K : O(N) ========================================================================
// https://www.geeksforgeeks.org/problems/subarrays-with-sum-k/1

/* 
import java.util.HashMap;
public class J4_SubArray {

    public static int countSubarraySum(int[] arr, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);

        int sum = 0, count = 0;

        for (int num : arr) {
            sum += num;
            if (mp.containsKey(sum - target)){
                count += mp.get(sum - target);
            }   
            mp.put(sum, mp.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 1};
        int target = 2;
        int result = countSubarraySum(arr, target);
        System.out.println("Count of Subarrays with Sum " + target + ": " + result);
    }
}
 */












// Length of the Largest Subarray with Sum k : O(N) ======================================================================= 
// https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1

/* 
import java.util.HashMap;
public class J4_SubArray {
    public static int longestSubarray(int[] arr, int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int maxlen = 0, sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == k){
                maxlen = i + 1;
            }
            if (!mp.containsKey(sum)){
                mp.put(sum, i);
            }
            if (mp.containsKey(sum - k)){
                maxlen = Math.max(maxlen, i - mp.get(sum - k));
            }
        }
        return maxlen;
    }

    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, -10};
        int k = 15;
        System.out.println("Longest Subarray Length: " + longestSubarray(arr, k));
    }
}
 */














// Indexes of Subarray Sum (Only for positive elements) : O(N) ===========================================================
// https://www.geeksforgeeks.org/problems/subarray-with-given-sum-1587115621/1

/* 
import java.util.ArrayList;
import java.util.Arrays;

public class J4_SubArray {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        int n = arr.length;
        int left = 0, right = 0;
        int sum = 0;

        while (right < n) {
            sum += arr[right];
            while (sum > target && left <= right) {
                sum -= arr[left];
                left++;
            }
            if (sum == target) {
                return new ArrayList<>(Arrays.asList(left + 1, right + 1));
            }
            right++;
        }
        return new ArrayList<>(Arrays.asList(-1));
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int target = 12;
        System.out.println(subarraySum(arr, target)); // [2, 4]
    }
}
 */












// *** Indexes of Subarray Sum : O(N) ===========================================================

/* 
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;
import java.util.Map;

public class J4_SubArray {

    static List<Integer> subarraySum(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == target){
                return Arrays.asList(1, i + 1);
            }
            if (map.containsKey(sum - target)){
                return Arrays.asList(map.get(sum - target) + 2, i + 1);
            }
            map.putIfAbsent(sum, i);
        }

        return Arrays.asList(-1);
    }

    public static void main(String[] args) {
        int[] arr = {10, -5, 2, 7, 0, 15};
        int target = 15;
        System.out.println(subarraySum(arr, target)); 
    }
}
 */







// ****Print all subarrays whose sum equals the target : O(N^2) ===========================================================================

/* 
import java.util.ArrayList;
import java.util.List;

public class J4_SubArray {

    static List<List<Integer>> subarraySum(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            List<Integer> sub = new ArrayList<>();

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                sub.add(arr[j]);

                if (sum == target)
                    result.add(new ArrayList<>(sub));
            }
        }

        return result.isEmpty() ? List.of(List.of(-1)) : result;
    }

    public static void main(String[] args) {
        int[] arr = {1, -1, 2, 3, -2, 4};
        int target = 3;

        System.out.println(subarraySum(arr, target));
    }
}
 */












// Sum of All Subarrays : O(N) ===============================================================================
// https://www.geeksforgeeks.org/problems/sum-of-subarrays2229/1

/* 
public class J4_SubArray {
    static int sumOfAllSubarrays(int[] arr) {
        int totalSum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            totalSum += arr[i] * (i + 1) * (n - i);
        }
        return totalSum;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println(sumOfAllSubarrays(arr));
    }
}
 */






// Number of Subarrays with Even Sums : O(N) ====================================================================== 
// https://www.geeksforgeeks.org/problems/find-the-number-of-sub-arrays-having-even-sum1533/1

/* 
public class J4_SubArray {
    public static long countEvenSum(int[] arr) {
        int sum = 0;
        long count = 0;
        long even = 1;
        long odd = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum % 2 == 0) {
                count += even;
                even++;
            } else {
                count += odd;
                odd++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3};
        System.out.println(countEvenSum(arr));
    }
}
 */










// Number of Subarrays with Odd Sum : O(N) ==============================================================================
// https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/

/* 
public class J4_SubArray {
    public static int numOfSubarrays(int[] arr) {
        int mod = 1_000_000_007;
        int sum = 0;
        long count = 0;
        long even = 1; // prefix sum 0 is even
        long odd = 0;

        for (int num : arr) {
            sum += num;
            if (sum % 2 == 0) {
                count = (count + odd) % mod; // add previous odd prefix sums
                even++;
            } else {
                count = (count + even) % mod; // add previous even prefix sums
                odd++;
            }
        }
        return (int) count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5};
        System.out.println(numOfSubarrays(arr));  // Output: 4

    }
}
 */












// ****Find Maximum value in subarray of size k in Sliding Window : O(n) =====================================================
// https://www.geeksforgeeks.org/problems/maximum-of-all-subarrays-of-size-k3101/1

import java.util.ArrayList;
import java.util.List;

public class J4_SubArray {

    public static List<Integer> maxSlidingWindow(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i <= arr.length - k; i++) {
            int maxVal = arr[i];
            for (int j = i; j < i + k; j++) {
                if (arr[j] > maxVal) {
                    maxVal = arr[j];
                }
            }
            result.add(maxVal);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        System.out.println(maxSlidingWindow(arr, k));   // Output: [3, 3, 5, 5, 6, 7]
    }
}