
// Count all Distinct Substrings in a String:  O(N^2) 
// Find All Substrings of a String : O(N^2)
// Check if One String is a Substring of Another : O(N) 
// Count the Number of Binary Substrings Starting and Ending with '1' : O(N)
// Find and Sort Unique Substrings of Fixed Length : O(N)
// Finding Maximum Occurrences of a Character in Substrings of Fixed Length K : O(N*K) 
// Count substrings with exactly k distinct characters : O(N^2) 
// Find the Largest Odd Integer Substring : O(N) 
// Length of Longest Substring Without Repeating Characters : O(N)
// Length of Longest Palindrome in String : O(N^2) 
// Print Longest Palindrome in String : O(N^2)
// Maximize partitions such that no two substrings have any common character : O(N)












// Count all Distinct Substrings in a String:  O(N^2) ===================================================

/* 
import java.util.HashSet;

public class SubString {

    public static int countDistinctSubstrings(String s) {
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                set.add(s.substring(i, j));
            }
        }

        return set.size();
    }

    public static void main(String[] args) {
        String s = "abcab";
        System.out.println(countDistinctSubstrings(s)); // Output: 12
    }
}
 */














// Find All Substrings of a String : O(N^2) ===================================================

/* 
public class SubString {
    public static void findAllSubstrings(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                System.out.println(s.substring(i, j));
            }
        }
    }

    public static void main(String[] args) {
        String s = "abc";
        findAllSubstrings(s);
    }
}
 */












// Check if One String is a Substring of Another : O(N) ===================================================

/* 
public class SubString {
    public static boolean isSubstring(String s1, String s2) {
        return s1.contains(s2);
    }

    public static void main(String[] args) {
        String s1 = "helloworld";
        String s2 = "world";
        System.out.println(isSubstring(s1, s2)); // Output: true

        String s3 = "java";
        System.out.println(isSubstring(s1, s3)); // Output: false
    }
}
 */















// Count the Number of Binary Substrings Starting and Ending with '1' : O(N) ===================================================

/* 
public class SubString {

    public static int countBinarySubstrings(String s) {
        int count = 0;
        int ones = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
        }
        count = (ones * (ones - 1)) / 2 + ones;

        return count;
    }

    public static void main(String[] args) {
        String s = "10101";
        System.out.println(countBinarySubstrings(s)); // Output: 6

    }
}
 */














// Find and Sort Unique Substrings of Fixed Length : O(N) ===================================================

/* 
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SubString {

    public static List<String> findAndSortUniqueSubstrings(String s, int k) {
        HashSet<String> set = new HashSet<>();
        List<String> result = new ArrayList<>();

        // Generate all substrings of length k
        for (int i = 0; i <= s.length() - k; i++) {
            set.add(s.substring(i, i + k));
        }

        result.addAll(set);
        Collections.sort(result);

        return result;
    }

    public static void main(String[] args) {
        String s = "abacab";
        int k = 2;
        List<String> uniqueSubstrings = findAndSortUniqueSubstrings(s, k);

        System.out.println(uniqueSubstrings); 
    }
}
 */














// Finding Maximum Occurrences of a Character in Substrings of Fixed Length K : O(N*K) ===================================================

/* 
public class SubString {

    public static int maxCharOccurrences(String s, char ch, int k) {
        int maxCount = 0;
        for (int i = 0; i <= s.length() - k; i++) {
            String sub = s.substring(i, i + k);
            int count = 0;
            for (int j = 0; j < sub.length(); j++) {
                if (sub.charAt(j) == ch) {
                    count++;
                }
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

    public static void main(String[] args) {
        String s = "abacabad";
        char ch = 'a';
        int k = 3;
        System.out.println(maxCharOccurrences(s, ch, k)); // Output: 2
    }
}
 */















// Count substrings with exactly k distinct characters : O(N^2) ===================================================

/* 
import java.util.HashSet;
public class SubString {

    public static int countSubstringsWithKDistinct(String s, int k) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                set.add(s.charAt(j));
                if (set.size() == k) {
                    count++;
                } else if (set.size() > k) {
                    break;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String s = "pqpqs";
        int k = 2;
        System.out.println(countSubstringsWithKDistinct(s, k)); // Output: 7
    }
}
 */
















// Find the Largest Odd Integer Substring : O(N) ===================================================

/* 
public class SubString {

    public static String largestOddSubstring(String s) {
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if ((c - '0') % 2 == 1) {                       // check if digit is odd
                return s.substring(0, i + 1);
            }
        }
        return ""; 
    }

    public static void main(String[] args) {
        String s = "4206";
        System.out.println(largestOddSubstring(s)); // Output: ""

        s = "35427";
        System.out.println(largestOddSubstring(s)); // Output: "35427"
    }
}
 */

















// Length of Longest Substring Without Repeating Characters : O(N) ===================================================

/* 
import java.util.HashSet;

public class SubString {

    public static int lengthOfLongestUniqueSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLen = 0, left = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        String s = "abcabcdbb";
        System.out.println(lengthOfLongestUniqueSubstring(s)); // Output: 3 ("abc")
    }
}
 */













// Length of Longest Palindrome in String : O(N^2) ===================================================

/* 
public class SubString {

    public static int longestPalindromeLength(String s) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            maxLen = Math.max(maxLen, expandAroundCenter(s, i, i));         // Check for odd length palindrome
            maxLen = Math.max(maxLen, expandAroundCenter(s, i, i + 1));     // Check for even length palindrome
        }
        return maxLen;
    }

    public static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;                            // Length of palindrome = right - left - 1
    }

    public static void main(String[] args) {
        String s = "babad";
        System.out.println(longestPalindromeLength(s));     // Output: 3 ("bab" or "aba")
    }
}
 */
















// Print Longest Palindrome in String : O(N^2) ===================================================

/* 
public class SubString {
    public static String longestPalindrome(String s) {
        String maxPal = "";
        for (int i = 0; i < s.length(); i++) {
            String pal1 = expandAroundCenter(s, i, i);          // Check for odd length palindrome
            if (pal1.length() > maxPal.length()) {
                maxPal = pal1;
            }
            String pal2 = expandAroundCenter(s, i, i + 1);      // Check for even length palindrome
            if (pal2.length() > maxPal.length()) {
                maxPal = pal2;
            }
        }
        return maxPal;
    }

    public static String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return s.substring(left + 1, right);        // Substring between left+1 and right is the palindrome
    }

    public static void main(String[] args) {
        String s = "babaabd";
        System.out.println(longestPalindrome(s));   // Output: "bab" or "aba"
    }
}
 */











// Maximize String Partitions Such That No Two Substrings Have Any Common Character : O(N) =============================================
// https://www.geeksforgeeks.org/problems/maximize-partitions-in-a-string/1

/* 
public class SubString{
    public static void main(String[] args) {
        String s = "abacd";
        System.out.println("Maximum substrings: " + maxSubstrings(s));
    }

    public static int maxSubstrings(String s) {
        int n = s.length();
        int[] last = new int[26];

        // Step 1: Record last index of each character
        for (int i = 0; i < n; i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        int count = 0, end = 0;

        // Step 2: Traverse and partition
        for (int i = 0; i < n; i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) { // Found a complete partition
                count++;
            }
        }

        return count;
    }
}
 */