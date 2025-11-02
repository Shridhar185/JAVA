/* 

public class J4_Character {

    public static void main(String[] args) {

        // ===========================
        // Basic Character Operations
        // ===========================

        char c = 100;           // ASCII for 'd'
        System.out.println("Initial value of c (char): " + c);          // d

        c = (char)(c + 1);      // Increment to 'e'
        System.out.println("Incremented value of c: " + c);             // e

        c = 'z';
        System.out.println("Assigned value of c: " + c);                // z

        int i = 'a';            // ASCII for 'a' is 97
        System.out.println("ASCII value of 'a': " + i);

        i = 'y';
        System.out.println("ASCII value of 'y': " + i);                 // 121

        i = i + 1;
        System.out.println("Incremented ASCII value: " + i);            // 122

        // Type & Size: In Java, primitive types have fixed size
        int a = 100;
        System.out.println("\nDatatype of a: int");
        System.out.println("Size of int: " + Integer.BYTES + " bytes");
        System.out.println("Value of a: " + a);

        char temp = (char)a;
        System.out.println("Value of a (as char): " + temp);            // d

        a = temp + 1;  // promote to int + 1
        System.out.println("Value of a (as int): " + a);                // 101
        System.out.println("Value of a (as char): " + (char)a);         // e

        char ch = (char)a;
        System.out.println("\nDatatype of ch: char");
        System.out.println("Size of char: " + Character.BYTES + " bytes");
        System.out.println("Value of ch (as char): " + ch);             // e
        System.out.println("Value of ch (as int): " + (int)ch);         // 101
        System.out.println("Value of ch + 1: " + (int)(ch + 1));        // 102

        ch = (char)(ch + 1);  // increment to 'f'
        System.out.println("Value of ch after increment: " + ch);       // f
        System.out.println("Value of ch as int: " + (int)ch);           // 102
        System.out.println("Value of ch + 1 as int: " + (int)(ch + 1)); // 103

    }
}

 */











// ===========================
// Character Classification
// ===========================



//Hexadeciaml---numbers(0-9), alphabets(A-F or a-f)

//Printable: A, 1, !, (space).
//Not Printable: \n (newline), \t (tab), control characters like \0 (null).

//Control Characters     : \n, \t, \0 (null character).  or  ASCII(0-31  and  127)
//Not Control Characters : A, 1, (space).

//Punctuation     : !, @, #, $, %, ^, &, *, (, ), -, +, ., ,, ;, : 
//Not Punctuation : A, 1, (space).

//Graphical: A, 1, ! (visible symbols).
//Not Graphical: (space), \n (newline), control characters.


/* 
public class J4_Character {
    public static void main(String[] args) {

        System.out.println("\n=== Character Classification ===");
        char[] testChars = {'A', 'a', '5', '!', ' ', '\n', '0', '\t', 'F', 'z', '#', '8'};

        for (char ch : testChars) {
            System.out.println("Testing: '" + ch + "' (ASCII: " + (int)ch + ")");
            if (Character.isLetterOrDigit(ch))  System.out.println("- Alphanumeric");
            if (Character.isLetter(ch))         System.out.println("- Alphabetic letter");
            if (Character.isLowerCase(ch))      System.out.println("- Lowercase letter");
            if (Character.isUpperCase(ch))      System.out.println("- Uppercase letter");
            if (Character.isDigit(ch))          System.out.println("- Decimal digit");
            if (Character.isWhitespace(ch))     System.out.println("- Whitespace character");
            if (Character.isISOControl(ch))     System.out.println("- Control character");
            
            
            // Java does not have isHexDigit, so check manually:
            if (Character.isDigit(ch) || "abcdefABCDEF".indexOf(ch) >= 0)
                System.out.println("- Hexadecimal digit");
            if (!Character.isISOControl(ch) && !Character.isWhitespace(ch))
                System.out.println("- Printable / Graphical character");
            if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)
                    && !Character.isISOControl(ch))
                System.out.println("- Punctuation character");
            System.out.println();
        }

        // Lowercase & Uppercase conversion:
        char lower = Character.toLowerCase('A');
        char upper = Character.toUpperCase('a');
        System.out.println("Lowercase of 'A': " + lower);
        System.out.println("Uppercase of 'a': " + upper);

    }
}

 */



  













// ==================================
// Character Array Operations in Java
// ==================================

public class J4_Character {
    public static void main(String[] args) {

        char[] arr1 = "Hello".toCharArray();                    // Initialize from String
        char[] arr2 = {'H', 'e', 'l', 'l', 'o', '\0'};          // C-style, explicit null (not needed in Java)
        char[] arr3 = {'H', 'e', 'l', 'l', 'o'};                // No explicit null terminator in Java needed

        System.out.println("arr1: " + new String(arr1));        // Hello
        System.out.println("arr2: " + new String(arr2));        // Hello    ( \0 not printed )
        System.out.println("arr3: " + new String(arr3));        // Hello

        System.out.println("Length of arr1:  " + arr1.length);   // 5    ( Includes all chars )
        System.out.println("Length of arr2:  " + arr2.length);   // 6    ( Includes \0 )
        System.out.println("Length of arr3:  " + arr3.length);   // 5

        // Modifying a char[] array _________________________
        String str = "Hello";
        char[] modArr = str.toCharArray();
        modArr[0] = 'M';
        System.out.println("Modified String: " + new String(modArr));  // Mello

        // Traversing char[] arrays _________________________
        System.out.print("Using enhanced for-loop: ");
        for (char ch : arr1) {
            System.out.print(ch + " ");
        }
        System.out.print("\nUsing index access:      ");
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        // Filling a char array manually ____________________
        char[] filled = new char[20];
        for (int i = 0; i < 5; i++) {
            filled[i] = (char) ('a' + i);  // Fill with a, b, c, d, e
        }
        System.out.println("\nFilling a char array:    " +new String(filled).trim());


    }
}


 