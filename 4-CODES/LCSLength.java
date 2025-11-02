// Check if Two Strings are Rotations of Each Other : O(N)
// Find Occurrences of Characters from s2 in s1 : O(N)



// ========================== SubString =============================
// Check for Common Substring in Two Strings : O(N)
// Counting Common Substrings in Two Strings : O(N^2)
// Find Length of Longest Common Substring : O(N^2)
// Find the Longest Common Substring : O(N^2) 





// ========================== Subsequence ============================
// Check for Common Subsequence in Two Strings  : O(N)
// Counting Common Subsequences in Two Strings  : O(N^2) 
// Find Length of Longest Common Subsequence : O(N^2)
// Find the Longest Common Subsequence String : O(N^2)

















// Check if Two Strings are Rotations of Each Other : O(N) =================================================================

/* 
public class StringRotation {
    public static void main(String[] args) {
        String s1 = "ABCD";
        String s2 = "CDAB";

        if (areRotations(s1, s2))
            System.out.println("Yes, they are rotations of each other.");
        else
            System.out.println("No, they are not rotations of each other.");
    }

    public static boolean areRotations(String s1, String s2) {
        // If lengths differ, they cannot be rotations
        if (s1.length() != s2.length())
            return false;

        // Concatenate s1 with itself
        String temp = s1 + s1;

        // If s2 exists as substring in s1+s1, it’s a rotation
        return temp.contains(s2);
    }
}
 */














// Find Occurrences of Characters from s2 in s1 : O(N) ========================================================================

/* 
public class FindOccurrences {
    public static void main(String[] args) {
        String s1 = "banana";
        String s2 = "pan";

        System.out.println("Occurrences: " + countOccurrences(s1, s2));
    }

    public static int countOccurrences(String s1, String s2) {
        int[] freq = new int[26];               // for lowercase letters a-z

        for (char ch : s1.toCharArray()) {      // Count frequencies in s1
            if (ch >= 'a' && ch <= 'z')
                freq[ch - 'a']++;
        }
        int count = 0;
        for (char ch : s2.toCharArray()) {      // Count total occurrences of s2's characters in s1
            if (ch >= 'a' && ch <= 'z')
                count += freq[ch - 'a'];
        }

        return count;
    }
}
 */

























// Check for Common Substring in Two Strings : O(N) ===========================================================================

/* 
public class CommonSubstringSimple {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "world";

        if (hasCommonSubstring(s1, s2))
            System.out.println("Yes");
        else
            System.out.println("No");
    }

    public static boolean hasCommonSubstring(String s1, String s2) {
        boolean[] seen = new boolean[26]; 

        for (char c : s1.toCharArray()) {
            seen[c - 'a'] = true;
        }
        for (char c : s2.toCharArray()) {       // check if any char in s2 exists in s1
            if (seen[c - 'a'])
                return true;
        }
        return false;
    }
}
 */














// Count Common Substrings in Two Strings : O(N^2) ===========================================================================

/* 
public class CountCommonSubstrings {
    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "ab";

        System.out.println("Number of common substrings: " + countCommonSubstrings(s1, s2));
    }

    public static int countCommonSubstrings(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int count = 0;

        // dp[i][j] = length of longest common suffix ending at s1[i-1] and s2[j-1]
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    count += dp[i][j];      // each dp[i][j] adds all substrings ending here
                } else {
                    dp[i][j] = 0;           // no common suffix
                }
            }
        }

        return count;
    }
}
 */













// Length of Longest Common Substring : O(N^2) ===========================================================================

/* 
public class LongestCommonSubstringLength {
    public static void main(String[] args) {
        String s1 = "abcdxyz";
        String s2 = "xyzabcd";

        System.out.println("Length of Longest Common Substring: " +
                           longestCommonSubstring(s1, s2));
    }

    public static int longestCommonSubstring(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int maxLen = 0;

        // dp[i][j] = length of longest common suffix ending at s1[i-1] and s2[j-1]
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    maxLen = Math.max(maxLen, dp[i][j]);
                } else {
                    dp[i][j] = 0; // substring must be contiguous
                }
            }
        }

        return maxLen;
    }
}
 */














// Finding the Longest Common Substring : O(N^2) ========================================================================

/* 
public class LongestCommonSubstring {
    public static void main(String[] args) {
        String s1 = "abcdxyz";
        String s2 = "xyzabcd";

        System.out.println("Longest Common Substring: " + longestCommonSubstring(s1, s2));
    }

    public static String longestCommonSubstring(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int maxLen = 0;
        int endIndex = 0; // end index in s1

        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;

                    if (dp[i][j] > maxLen) {
                        maxLen = dp[i][j];
                        endIndex = i;                       // store end position of substring in s1
                    }
                } else {
                    dp[i][j] = 0;
                }
            }
        }

        return s1.substring(endIndex - maxLen, endIndex);       // extract substring from s1
    }
}
 */































// Check for Common Subsequence in Two Strings (O(N)) ===================================================================

/* 
public class CommonSubsequence {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "world";

        if (hasCommonSubsequence(s1, s2))
            System.out.println("Yes");
        else
            System.out.println("No");
    }

    public static boolean hasCommonSubsequence(String s1, String s2) {
        boolean[] present = new boolean[26]; 

        for (char c : s1.toCharArray()) {
            present[c - 'a'] = true;
        }
        for (char c : s2.toCharArray()) {
            if (present[c - 'a'])
                return true; 
        }
        return false; 
    }
}
 */













// Counting Common Subsequences in Two Strings : O(N^2) ==================================================================

/* 
public class CountCommonSubsequences {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "ac";

        System.out.println("Number of common subsequences: " + countCommonSubsequences(s1, s2));
    }

    public static int countCommonSubsequences(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // dp[i][j] = number of common subsequences in s1[0..i-1] and s2[0..j-1]
        int[][] dp = new int[n + 1][m + 1];

        // initialize dp[0][*] and dp[*][0] = 0 (no subsequence possible with empty string)

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    // include current character + exclude cases
                    dp[i][j] = 1 + dp[i - 1][j] + dp[i][j - 1];
                } else {
                    // sum possibilities from left and top, subtract overlap
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1] - dp[i - 1][j - 1];
                }
            }
        }

        return dp[n][m];
    }
}
 */














// Find the Length of Longest Common Subsequence : O(N^2) ==================================================

/* 
public class LCSLength {
    public static void main(String[] args) {
        String s1 = "abcde";
        String s2 = "ace";

        System.out.println("Length of LCS: " + longestCommonSubsequenceLength(s1, s2));
    }

    public static int longestCommonSubsequenceLength(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int[][] dp = new int[n + 1][m + 1];

        // Build the DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        return dp[n][m];
    }
}
 */













// Finding the Longest Common Subsequence String : O(N^2) ========================================================

/* 
public class LCSString {
    public static void main(String[] args) {
        String s1 = "abcde";
        String s2 = "ace";

        System.out.println("Longest Common Subsequence: " + longestCommonSubsequence(s1, s2));
    }

    public static String longestCommonSubsequence(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int[][] dp = new int[n + 1][m + 1];

        // Build DP table (same as LCS length)
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        // Reconstruct LCS string by backtracking
        StringBuilder lcs = new StringBuilder();
        int i = n, j = m;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1])
                i--;
            else
                j--;
        }

        return lcs.reverse().toString(); // reverse to get correct order
    }
}
 */