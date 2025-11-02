/*
==================================================================================
                      Java String, StringBuilder, and StringBuffer – Notes
==================================================================================

In Java 8, String is backed by a char[] — means it stores characters using a character array.
In Java 9 and later, String is backed by a byte[] — it stores characters using a byte array instead.
"Backed by" means the internal data structure used to hold the actual content of the String.
This change helps reduce memory usage and improves performance, especially for simple (Latin-1) characters.



1. String (Immutable)
- A String in Java is a sequence of characters.
- It is a built-in object defined in the java.lang package.
- Strings are used to store text such as words, sentences, or any group of characters.

Key Properties of Strings:
- Strings in Java are objects, not primitive types.
- Strings are immutable, meaning once a string is created, its value cannot be changed.
- Any operation that modifies a string actually creates a new string in memory.
- A string variable always takes O(N) space complexity as it stores N characters.
- This space complexity is applicable to all – whether it is String (immutable), StringBuilder, or StringBuffer (both mutable).

- String s = "hello";               TC: O(1)  ->  Assigns reference to it.       
  -> Creates a string literal (if not already present) and stores it in the string pool. 
    
- String s = new String("hello");   TC: O(N)  ->  Copies N characters to the new object. 
  -> Creates a new String object in the heap with the same content as the literal "hello" (which is in the pool). 

Memory Management:
- Java maintains a special memory area called the String Constant Pool.
- When a string is created using double quotes (" "), Java first checks the pool to reuse existing objects.
- Strings created using 'new' are stored in the heap, not in the pool, and are always unique.

Why Strings Are Immutable:
- Immutability helps in security, thread safety, and performance.
- It allows Java to reuse strings (interning), which saves memory.
- Immutable strings prevent accidental changes in shared or sensitive data like file paths, URLs, etc.

Important Note:
- Even though string content cannot be changed, the string variable can point to a different string.

Thread Safety:
- Strings are inherently thread-safe due to immutability.
- They can be shared across threads without synchronization.



----------------------------------------------------------------------------------

2. StringBuilder (Mutable, Not Thread-Safe)
- StringBuilder is used to create mutable (modifiable) strings.
- It is more memory and CPU efficient than String when performing many string changes.
- All operations are performed on the same object — no new objects are created.
- Not synchronized, so not thread-safe.
- Faster than String and StringBuffer in single-threaded environments.

Use When:
- You need to perform many changes to strings (append, insert, delete).
- Thread safety is not a concern (e.g., local use in a method).

----------------------------------------------------------------------------------

3. StringBuffer (Mutable, Thread-Safe)
- Similar to StringBuilder, but it is thread-safe due to synchronized methods.
- Slightly slower than StringBuilder due to the overhead of synchronization.
- Safe to use when multiple threads may access or modify the string.

Use When:
- You need mutable strings in a multi-threaded environment.

==================================================================================
*/






 

















/* 
public class J5_String {
    public static void main(String[] args) {

         // ________________________________ Initialization _________________________________
        String str = "hello";                                               // direct assignment
        String str1 = new String("hello");                                  // new String object
        System.out.println("Initial str:    " + str);                       // hello
        System.out.println("Initial str1:   " + str1);                      // hello

        // ________________________________ Element Access __________________________________
        char ch = str.charAt(2);                                            // char at index 2
        char first = str.charAt(0);                                         // first char
        char last = str.charAt(str.length() - 1);                           // last char
        System.out.println("Char at index 2: " + ch);                       // l
        System.out.println("First char:      " + first);                    // h
        System.out.println("Last char:       " + last);                     // o

        // ________________________________ Concatenation ___________________________________
        str1 = str1 + " World";                                             // using +
        str1 = str1.concat("!");                                            // using concat()
        System.out.println("After concat: " + str1);                        // hello World!

        // ________________________________ Substring _______________________________________
        String str4 = "HelloWorld";
        System.out.println("String from index 5 to end: " + str4.substring(5));                 // World (index 5 to end)
        System.out.println("String from index 2 to 6:   " + str4.substring(2, 7));              // lloWo (index 2 to 6)


        String str = "this is my world";
        // ________________________________ Basic Properties ________________________________
        System.out.println("Length:                   " + str.length());                        // 16 (number of characters)
        System.out.println("Is empty:                 " + str.isEmpty());                       // false (true if string length is 0)
        System.out.println("Is blank:                 " + str.isBlank());                       // false (true if empty or only whitespace, Java 11+)

        // ________________________________ Search Operations ________________________________
        System.out.println("Index of 'world':         " + str.indexOf("world"));                // 11 (first occurrence index, -1 if not found)
        System.out.println("Last index of 'is':       " + str.lastIndexOf("is"));               // 5 (last occurrence index)
        System.out.println("Contains 'my':            " + str.contains("my"));                  // true (checks substring existence)
        System.out.println("Starts with 'this':       " + str.startsWith("this"));              // true (starts with given prefix)
        System.out.println("Ends with 'world':        " + str.endsWith("world"));               // true (ends with given suffix)
        System.out.println("Matches '.*world.*':      " + str.matches(".*world.*"));            // true (matches regex pattern)

        // ________________________________ Comparison Operations ____________________________
        System.out.println("Equals:                   " + "apple".equals("apple"));                 //  true (exact equality)
        System.out.println("Equals ignore case:       " + "Apple".equalsIgnoreCase("apple"));       //  true (case-insensitive equality)
        System.out.println("CompareTo 'banana':       " + "apple".compareTo("banana"));             // negative (lexicographical, <0 if less)
        System.out.println("CompareToIgnoreCase 'APPLE': " + "apple".compareToIgnoreCase("APPLE")); // 0 (ignores case)

        // ________________________________ Replace & Modify ________________________________
        System.out.println("Replace 'p' with 'b':     " + "apple".replace('p', 'b'));           // abble (char replace)
        System.out.println("Replace 'app' with 'gr':  " + "apple".replace("app", "gr"));        // grle (substring replace)
        System.out.println("ReplaceAll regex 'is':    " + str.replaceAll("is", "XX"));          // thXX XX my world
        System.out.println("ReplaceFirst 'is':        " + str.replaceFirst("is", "XX"));        // thXX is my world

        // ________________________________ Case Conversion ________________________________
        System.out.println("To Upper Case:            " + "apple".toUpperCase());               // APPLE
        System.out.println("To Lower Case:            " + "APPLE".toLowerCase());               // apple

        // ________________________________ Repeat & Remove ________________________________
        System.out.println("Repeat 3 times:           " + "ab".repeat(3));                     // ababab (repeats string)
        System.out.println("Remove 'a':               " + "banana".replace("a", ""));          // bnn (removes all 'a')

        // ________________________________ Trimming & Stripping ___________________________
        String str6 = "   Java  ";
        System.out.println("Trim both sides:          \"" + str6.trim() + "\"");                // "Java" (removes normal left & right spaces)
        System.out.println("Strip both sides:         \"" + str6.strip() + "\"");               // "Java" (removes all Unicode left & right spaces, Java 11+)
        System.out.println("Strip leading:            \"" + str6.stripLeading() + "\"");        // "Java  " (removes left spaces)
        System.out.println("Strip trailing:           \"" + str6.stripTrailing() + "\"");       // "   Java" (removes right spaces)

        // ________________________________ Padding & Joining ______________________________
        // format() is a String method used to create formatted strings;
        // "%-10s" means make the string 10 characters wide by padding spaces on the right (left-align(-))
        System.out.println("Pad left:                 '" + String.format("%10s", "Cat") + "'");             // '       Cat'
        System.out.println("Pad right:                '" + String.format("%-10s", "Dog") + "'");            // 'Dog       '
        System.out.println("Join with ' - ':           " + String.join(" - ", "Java", "Python", "C++"));    // Java - Python - C++

    }
}
 */

















 






/* 
public class J5_String {
    public static void main(String[] args) {

        // ✅ Initialization
        StringBuilder sb = new StringBuilder("Hello");      // Initialize with a string
        StringBuilder sb2 = new StringBuilder();            // Empty StringBuilder
        StringBuilder sb3 = new StringBuilder(50);          // Initial capacity of 50 characters

        System.out.println("Initial: " + sb);
        System.out.println("Empty: " + sb2);
        System.out.println("With capacity: " + sb3.capacity());   // Capacity is 50

        sb.append(" Java");                             // Adds to end
        System.out.println(sb);                         // Hello Java

        sb.insert(5, "_World_");                        // Inserts at index
        System.out.println(sb);                         // Hello_World_ Java

        sb.setCharAt(0, 'h');                           // Modify character at specific index
        System.out.println(sb);                         // hello_World_ Java

        sb.delete(5, 12);                               // Removes from index 5 to 11
        System.out.println(sb);                         // hello Java

        sb.deleteCharAt(5);                             // Removes char at index 5, Delete single character
        System.out.println(sb);                         // helloJava

        sb.reverse();                                   // Reverse content
        System.out.println(sb);                         // avaJolleh

        sb = new StringBuilder("Programming");          // Replace a range of characters with another string
        sb.replace(0, 6, "Re");                         // Replace "Progra" with "Re"
        System.out.println(sb);                         // Remming

        String result = sb.toString();                  // Convert to String (immutable)
        System.out.println("Final: " + result);         // Remming


        //Additional Methods

        System.out.println("Length: " + sb.length());           // Prints current number of characters in StringBuilder (e.g. 7)
        System.out.println("Capacity: " + sb.capacity());       // Prints current capacity (default + growth factor, e.g. 27)

        sb.ensureCapacity(100);                                 // Ensure StringBuilder has at least the specified capacity (allocates space if needed)
        System.out.println("New capacity: " + sb.capacity());   // Prints updated capacity (e.g. 100 if increased)

        // Set the length of StringBuilder:
        // - If new length < current length, content is truncated.
        // - If new length > current length, null characters (\0) are added.
        sb.setLength(5);                              
        System.out.println("After setLength(5): " + sb);        // Prints content truncated to 5 characters

        sb.setLength(0);                                        // Set length to 0 to clear all content             
        System.out.println("After clear: '" + sb + "'");        // Prints empty content ('')

    }
}
 */

























public class J5_Strings {

    public static void main(String[] args) {

        // =============================
        // ✅ TO STRING CONVERSIONS
        // =============================

        byte byteNum = 10;
        boolean boolVal = true;
        char c = 'A';
        int intNum = 12345;
        short shortNum = 123;
        long longNum = 987654321L;
        float floatNum = 12.34f;
        double doubleNum = 56.78;


        String byteStr   = String.valueOf(byteNum);             // Byte to String
        String boolStr   = String.valueOf(boolVal);             // Boolean to String
        String shortStr  = String.valueOf(shortNum);            // Short to String        
        String intStr2   = String.valueOf(intNum);              // Integer to String
        String longStr   = String.valueOf(longNum);             // Long to String
        String floatStr  = String.valueOf(floatNum);            // Float to String
        String doubleStr = String.valueOf(doubleNum);           // Double to String

        String charStr1  = Character.toString(c);               // Char to String
        String intStr1   = Integer.toString(intNum);            // Integer to String
        String charStr2  = c + "";                              // Char to String
        String intStr3   = intNum + "";                         // Integer to String
 
        System.out.println("Byte to String:     " + byteStr);
        System.out.println("Boolean to String:  " + boolStr);
        System.out.println("Char to String:     " + charStr1 + " " + charStr2);
        System.out.println("Short to String:    " + shortStr);
        System.out.println("Integer to String:  " + intStr1 + " " + intStr2 + " " + intStr3);
        System.out.println("Long to String:     " + longStr);
        System.out.println("Float to String:    " + floatStr); 
        System.out.println("Double to String:   " + doubleStr);



        // =============================
        // ✅ FROM STRING CONVERSIONS
        // =============================
        String strByte = "10";
        String strBool = "true";
        String name = "Java";
        String strShort = "123";
        String strInt = "5678";
        String strLong = "123456789";
        String strFloat = "12.34";
        String strDouble = "56.78";

        byte parsedByte     = Byte.parseByte(strByte);              // String to Byte
        boolean parsedBool  = Boolean.parseBoolean(strBool);        // String to Boolean
        char firstChar      = name.charAt(0);                       // String to Char 
        short parsedShort   = Short.parseShort(strShort);           // String to Short
        int parsedInt       = Integer.parseInt(strInt);             // String to Integer
        long parsedLong     = Long.parseLong(strLong);              // String to Long
        float parsedFloat   = Float.parseFloat(strFloat);           // String to Float
        double parsedDouble = Double.parseDouble(strDouble);        // String to Double
 
        System.out.println("String to Byte:     " + parsedByte);
        System.out.println("String to Boolean:  " + parsedBool);
        System.out.println("String to Char:     " + firstChar);
        System.out.println("String to Short:    " + parsedShort);
        System.out.println("String to Integer:  " + parsedInt);
        System.out.println("String to Long:     " + parsedLong);
        System.out.println("String to Float:    " + parsedFloat);
        System.out.println("String to Double:   " + parsedDouble);
    }
}



















/* 

import java.util.*;

public class J5_String {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read a single word
        System.out.print("Enter a single word: ");
        String word = scanner.next();                   // Reads a word (stops at space)
        scanner.nextLine();                             // Clears leftover newline

        // Read a full sentence
        System.out.print("Enter a full sentence: ");
        String sentence = scanner.nextLine();           // Reads full sentence
        System.out.println("Word: " + word);
        System.out.println("Sentence: " + sentence);

        // Split sentence into words
        String[] words = sentence.split(" ");
        System.out.println("Words in sentence:");
        for (String w : words) {
            System.out.println(w);
        }

        // Convert array to List
        List<String> wordList = Arrays.asList(words);
        System.out.println("Total words: " + wordList.size());

        scanner.close();
    }
}

 */





 