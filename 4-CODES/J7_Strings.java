// ASCII Value and Character Conversion : O(1)
// Calculate the Sum of ASCII Values of a String  : O(N) 
// Reversing String : O(N) 
// Check if a string is a palindrome : O(N)
// Remove Spaces from a String : O(N) 
// Trimming Extra Spaces from a Sentence : O(N)
// Remove characters from a string except alphabets : O(N)
// Finding First and Last Occurrence of a Character in a String : O(N) 
// Toggles the case of each character in a string : O(N) 
// Check if a String is a Palindrome (Ignoring Non-Alphanumeric Characters) : O(N)
// Find the Sum of Numbers in a String : O(N) 
// Replace Vowels in a Sentence with the Next Corresponding Vowel : O(N)
// Lexicographically Next String : O(N) 

// String Compression (Character + Count): O(N) 
// Find Words Starting with a Capital Letter: O(N)
// Find Unique Characters in a String : O(N) 


// Remove All Duplicates from a String : O(N) 
// Roman to Integer Conversion : O(n)
// Integer to Roman Conversion : O(1) 
// Character Frequency — Sorted by Character Key (Using TreeMap) : O(N log K)
// Character Frequency — Maintaining Original Order (Using LinkedHashMap) : O(N)








// NOT DONE________________________________
// Removing Leading Zeros Without Extra Memory : O(N) 
// Print All Permutations of a String in Lexicographical Order : O(N*N!) 
// find number of permutations if vowels position fixed
// Character Frequency by Increasing Order and Maintaining Original order : O(N)
// Custom Binary Encoding and Decoding for Letters : O(N) 
// String Decryption based on Character Repetition : O(N) 
// Encoding by Character Frequency with Order Preservation : O(N) 
// Encrypting a String with Character Frequency Encoding : O(N) 
// Sorting Characters by Frequency : O(N)
// _________________________________________


















// ============================================================================================================================
// In Java, you cannot access a character of a string using str[i] (like in C or C++).




















// ASCII Value and Character Conversion : O(1) ===============================================================================================

/* 
import java.util.Scanner;
public class J7_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Convert character to ASCII value............
        System.out.print("Enter a character: ");
        char c = sc.next().charAt(0);
        int n = c; 
        System.out.println("ASCII value of character by method 1: " + n);       // Implicit type casting
        System.out.println("ASCII value of character by method 2: " + (int)c);  // Explicit type casting

        // Convert ASCII value to character ............
        System.out.print("Enter ASCII value: ");
        int num = sc.nextInt();
        if (num > 127) {
            System.out.println("Number should be less than or equal to 127.");
        } else {
            System.out.println("Character of ASCII value by method 2: " + (char)num);   // Explicit
        }

        sc.close();
    }
}
 */













// Calculate the Sum of ASCII Values of a String  : O(N) ========================================================================================

/* 
public class J7_Strings {
    public static void main(String[] args) {
        String str = "hello";
        int sum = 0;
        
        for(int i = 0; i < str.length(); i++) {     // Traverse each character
            sum += (int)str.charAt(i);              // Add ASCII value to sum
        }

        // Enhanced for-loop to traverse each character directly
        for (char c : str.toCharArray()) {          // Convert String to char array
            sum += (int) c;                         // Add ASCII value of each character
        }

        System.out.println("String:              " + str);
        System.out.println("Sum of ASCII values: " + sum);
    }
}
 */










// Reverse a string in-place using a character array : O(N) =======================================================================
// https://leetcode.com/problems/reverse-string/

/* 
public class J7_Strings {

    public static void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        reverseString(s1);
        System.out.println("Reversed String 1: " + String.valueOf(s1));
    }
}
 */













// Reversing String =======================================================================================================================
// TC : O(N^2)  Each concatenation creates a new string because String is immutable, leading to copying of existing characters each time
// SC : O(N)    Stores the reversed string of size N in addition to input string.

/* 
public class J7_Strings {
    public static void main(String[] args) {
        String str = "hello"; 
        String reversed = "";   
        for(int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversed);
    }
}
 */











// Reversing String using StringBuilder ===================================================================================================
// TC : O(N)   Each append operation is O(1) because StringBuilder is mutable, so no new string is created each time
// SC : O(N)   Stores the reversed string of size N in addition to input string

/*
public class J7_Strings {
    public static void main(String[] args) {
        String str = "hello";
        StringBuilder reversed = new StringBuilder();

        for(int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));             // Efficient append due to mutability
        }

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversed.toString());
    }
}
*/














// Check if a string is a palindrome : O(N) ========================================================================================= 

/* 
public class J7_Strings {
    public static void main(String[] args) {
        String str = "madam";
        boolean isPalindrome = true;
        int n = str.length();
        for(int i = 0; i < n/2; i++) {
            if(str.charAt(i) != str.charAt(n - i - 1)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println("String: " + str);
        if(isPalindrome)
            System.out.println("It is a palindrome");
        else
            System.out.println("It is not a palindrome");
    }
}
 */














// Remove Spaces from a String : O(N) ===========================================================================================================

/* 
public class J7_Strings {
    public static void main(String[] args) {
        String str = "He llo Wo rld";
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) != ' ') {
                result.append(str.charAt(i));
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("String without spaces: " + result.toString());
    }
}
 */











// Trimming Extra Spaces from a Sentence : O(N) ===============================================================================================
// str.trim()   : Removes leading and trailing whitespace from str.
// \\s+         : one or more whitespace characters (spaces, tabs, newlines).

/* 
public class J7_Strings {
    public static void main(String[] args) {
        String str = "   Hello     World   Java   ";
        String trimmed = str.trim().replaceAll("\\s+", " ");

        System.out.println("Original String: \"" + str + "\"");
        System.out.println("Trimmed String : \"" + trimmed + "\"");
    }
}
 */













// Remove characters from a string except alphabets : O(N) =======================================================================================
// https://www.geeksforgeeks.org/problems/remove-all-characters-other-than-alphabets4923/1

/* 
public class J7_Strings {

    public static String removeSpecialCharacter(String s) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                result.append(c);
            }
        }
        if (result.length() == 0) {
            return "-1";
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String s1 = "$Gee*k;s..fo, r'Ge^eks?";
        String s2 = "{{{}}> *& ^%*)";

        System.out.println(removeSpecialCharacter(s1)); // Output: GeeksforGeeks
        System.out.println(removeSpecialCharacter(s2)); // Output: -1
    }
}
 */













// Finding First and Last Occurrence of a Character in a String : O(N) ==========================================================================

/* 
public class J7_Strings {

    public static void main(String[] args) {
        String str = "programming";
        char target = 'g';

        int first = -1;
        int last = -1;

        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == target) {
                if(first == -1) {
                    first = i;
                }
                last = i;
            }
        }

        System.out.println("String: " + str);
        System.out.println("First occurrence of '" + target + "': " + first);
        System.out.println("Last occurrence of '" + target + "' : " + last);
    }
}
 */












// Toggles the case of each character in a string : O(N) ========================================================================================

/* 
public class J7_Strings {

    public static void main(String[] args) {
        String str = "Hello World";
        StringBuilder toggled = new StringBuilder();

        for(int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(Character.isUpperCase(c)) {
                toggled.append(Character.toLowerCase(c));
            } else if(Character.isLowerCase(c)) {
                toggled.append(Character.toUpperCase(c));
            } else {
                toggled.append(c);
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("Toggled String:  " + toggled);
    }
}
 */










// Check if a String is a Palindrome (Ignoring Non-Alphanumeric Characters) : O(N) ============================================================
// https://leetcode.com/problems/valid-palindrome/

/* 
public class J7_Strings {

    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama";
        boolean isPalindrome = checkPalindrome(str);

        System.out.println("String:        " + str);
        System.out.println("Is Palindrome: " + isPalindrome);
    }

    public static boolean checkPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while(left < right) {
            // Move left to next alphanumeric
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Move right to previous alphanumeric
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            // Compare ignoring case
            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
 */












// Find the Sum of Numbers in a String : O(N) ===============================================================================================
// https://www.geeksforgeeks.org/problems/sum-of-numbers-in-string-1587115621/1

/* 
public class J7_Strings {
    public static int sumOfNumbers(String s) {
        int sum = 0;
        int num = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else {
                sum += num;
                num = 0;
            }
        }
        sum += num; // Add the last number if present
        return sum;
    }

    public static void main(String[] args) {
        String s1 = "1abc23";
        String s2 = "geeks4geeks";

        System.out.println("Sum for \"" + s1 + "\": " + sumOfNumbers(s1)); // Output: 24
        System.out.println("Sum for \"" + s2 + "\": " + sumOfNumbers(s2)); // Output: 4
    }
}
 */












// Replace Vowels in a Sentence with the Next Corresponding Vowel : O(N) =======================================================================

/*
public class J7_Strings {
    public static void main(String[] args) {
        String str = "hello universe";
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            result.append(nextVowel(c));
        }
        System.out.println("Original String: " + str);
        System.out.println("After replacing vowels: " + result.toString());
    }

    public static char nextVowel(char c) {
        switch(c) {
            case 'a': return 'e';
            case 'e': return 'i';
            case 'i': return 'o';
            case 'o': return 'u';
            case 'u': return 'a';
            case 'A': return 'E';
            case 'E': return 'I';
            case 'I': return 'O';
            case 'O': return 'U';
            case 'U': return 'A';
            default : return c;      // Non-vowels remain unchanged
        }
    }
}
*/












// Lexicographically Next String : O(N) ========================================================================================================

/* 
public class J7_Strings {
    public static void main(String[] args) {
        String str = "abc";

        System.out.println("Original String: " + str);
        System.out.println("Lexicographically Next String: " + Next(str)); // Output: "abd"
    }

    public static String Next(String s) {
        char[] arr = s.toCharArray();

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] >= 'a' && arr[i] <= 'z') {
                if(arr[i] == 'z') {
                    arr[i] = 'a';
                } else {
                    arr[i]++;
                }
            }
        }
        return new String(arr);
    }
}
 */















// Find Words Starting with a Capital Letter: O(N) ========================================================================================================

/* 
public class CapitalWordFinder {

    public static void findCapitalWords(String sentence) {
        String[] words = sentence.split(" ");

        for (String word : words) {
            if (!word.isEmpty() && Character.isUpperCase(word.charAt(0))) {
                System.out.println(word);
            }
        }
    }

    public static void main(String[] args) {
        String sentence1 = "Alice and Bob are Going to New York";

        System.out.println("Input: " + sentence1);
        findCapitalWords(sentence1);

    }
}
 */














// Find Unique Characters in a String : O(N) ========================================================================================================

/* 
public class Strings {

    public static void main(String[] args) {
        String input = "programming";

        System.out.println("Input: " + input);
        System.out.print("Unique Characters: ");
        printUniqueCharacters(input); // Output: p o a i n
    }

    public static void printUniqueCharacters(String str) {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.print(ch + " ");
            }
        }
    }
}
 */














// *****String Compression (Character + Count): O(N) ========================================================================================================

/* 
public class J7_Strings {

    public static String compressString(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        // Loop through the string to count consecutive characters
        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(input.charAt(i - 1)).append(count);
                count = 1;
            }
        }

        // Append the last character and its count
        compressed.append(input.charAt(input.length() - 1)).append(count);

        return compressed.toString();
    }

    public static void main(String[] args) {
        String str1 = "aaabbbcc";
        String str2 = "abbccc";
        
        System.out.println("Compressed '" + str1 + "': " + compressString(str1));  // Output: a2b3c2
        System.out.println("Compressed '" + str2 + "': " + compressString(str2));  // Output: a1b2c3

    }
}
 */
















// Remove All Duplicates Characters from a String : O(N) ===============================================================================================

/* 
import java.util.HashSet;

public class Strings {
    public static void main(String[] args) {
        String str = "programming";
        StringBuilder result = new StringBuilder();
        HashSet<Character> seen = new HashSet<>();

        for(int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(!seen.contains(c)) {
                seen.add(c);
                result.append(c);
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("String without duplicates: " + result.toString());
    }
}
 */












// Roman to Integer Conversion =========================================================================================================
// TC : O(N)   Traverses each character once
// SC : O(1)   Uses only variables and constant size map

/* 
import java.util.*;
public class Strings {
    public static void main(String[] args) {
        String roman = "MCMXCIV";                   // 1994
        System.out.println("Roman:   " + roman);
        System.out.println("Integer: " + romanToInt(roman));
    }

    public static int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int total = 0;
        int prev = 0;
        for(int i = s.length() - 1; i >= 0; i--) {
            int curr = map.get(s.charAt(i));
            if(curr < prev) {
                total -= curr;  // Subtract if smaller before larger (e.g. IV = 5-1)
            } else {
                total += curr;  // Else add normally
            }
            prev = curr;
        }
        return total;
    }
}
 */












// Integer to Roman Conversion =========================================================================================================
// TC : O(1)   Constant time as the number of Roman symbols is fixed (max ~13 iterations)
// SC : O(1)   Uses only fixed arrays and variables

/* 
public class Strings {
    public static void main(String[] args) {
        int num = 1900;
        System.out.println("Integer: " + num);
        System.out.println("Roman: " + intToRoman(num)); // Output: MCMXCIV
    }

    public static String intToRoman(int num) {
        int[] values =    {1000, 900, 500, 400, 100, 90,  50, 40,  10, 9,   5, 4,  1};
        String[] symbols ={"M",  "CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < values.length; i++) {
            while(num >= values[i]) {
                num -= values[i];
                sb.append(symbols[i]);
            }
        }
        return sb.toString();
    }
}
*/
















// Character Frequency — Sorted by Character Key (Using TreeMap) : O(N log K) ===============================================================
/* 
import java.util.TreeMap;
import java.util.Map;

public class Strings {
    public static void main(String[] args) {
        String s = "shridhar";

        System.out.println("Character Frequency (Sorted by Character Key):");
        findFrequency(s);
    }

    public static void findFrequency(String s) {
        TreeMap<Character, Integer> map = new TreeMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
 */














// Character Frequency — Maintaining Original Order (Using LinkedHashMap) : O(N) ===========================================================

/* 
import java.util.LinkedHashMap;
import java.util.Map;

public class Strings {
    public static void main(String[] args) {
        String s = "shridhar";

        System.out.println("Character Frequency (Maintaining Original Order):");
        findFrequency1(s);
    }

    public static void findFrequency1(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
 */





















































































// Find the Largest Odd Integer Substring : O(n)
// Swap the First and Last Digit of a Number : O(log(n))
// Rearrange Digits to Form the Largest Number : O(nlog(n))
// Rearrange Digits to Form the Smallest Number : O(nlog(n))












// Find the Largest Odd Integer Substring : O(n) ==============================================================

/* 
public class Strings {
    public static String largestOddSubstring(String num) {
        // Traverse from end to find first odd digit
        for (int i = num.length() - 1; i >= 0; i--) {
            char c = num.charAt(i);
            if ((c - '0') % 2 == 1) {
                return num.substring(0, i + 1);
            }
        }
        return ""; // No odd digit found
    }

    public static void main(String[] args) {
        String num = "4206";
        System.out.println("Original number: " + num);

        String largestOdd = largestOddSubstring(num);
        if (!largestOdd.equals("")) {
            System.out.println("Largest odd integer substring: " + largestOdd);
        } else {
            System.out.println("No odd number found");
        }
    }
}
 */














// Swap the First and Last Digit of a Number : O(log(n)) ==============================================================

/* 
public class Strings {
    public static int swapFirstLast(int num) {
        String s = String.valueOf(num);

        if (s.length() <= 1) return num;

        char first = s.charAt(0);
        char last = s.charAt(s.length() - 1);
        String swappedStr = last + s.substring(1, s.length() - 1) + first;

        return Integer.parseInt(swappedStr);
    }
    public static void main(String[] args) {
        int num = 12345;
        System.out.println("Original number: " + num);

        int swappedNum = swapFirstLast(num);
        System.out.println("Number after swapping first and last  digit: " + swappedNum);
    }
}
 */















// Rearrange Digits to Form the Largest Number : O(nlog(n)) ==============================================================

/* 
import java.util.Arrays;
public class Strings {
    public static int largestNumber(int num) {
        // Convert to char array
        char[] digits = String.valueOf(num).toCharArray();

        // Sort in descending order
        Arrays.sort(digits);
        StringBuilder sb = new StringBuilder(new String(digits)).reverse();

        // Convert back to int
        return Integer.parseInt(sb.toString());
    }

    public static void main(String[] args) {
        int num = 40312;
        System.out.println("Original number:        " + num);

        int largestNum = largestNumber(num);
        System.out.println("Largest number formed:  " + largestNum);
    }
}
 */













// Rearrange Digits to Form the Smallest Number : O(nlog(n)) ==============================================================

/* 
import java.util.Arrays;
public class Strings {
    public static int smallestNumber(int num) {
        char[] digits = String.valueOf(num).toCharArray();
        Arrays.sort(digits);    // Sort in ascending order

        // Handle leading zero case
        if (digits[0] == '0') {
            for (int i = 1; i < digits.length; i++) {
                if (digits[i] != '0') {
                    // Swap first non-zero with zero
                    char temp = digits[0];
                    digits[0] = digits[i];
                    digits[i] = temp;
                    break;
                }
            }
        }
        return Integer.parseInt(new String(digits));
    }

    public static void main(String[] args) {
        int num = 43120;
        System.out.println("Original number: " + num);

        int smallestNum = smallestNumber(num);
        System.out.println("Smallest number formed: " + smallestNum);
    }
}
 */















































































