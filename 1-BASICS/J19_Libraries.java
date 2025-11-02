
/*
 

➤ What are Libraries?
Libraries are collections of predefined classes and interfaces grouped as packages to perform common tasks efficiently.

➤ Why use Libraries?
• Reusability: Avoids rewriting code for common operations.
• Reliability: Pre-tested and optimized by Java community.
• Productivity: Faster development with ready-to-use classes.

➤ Common Libraries:
1. java.lang – Contains fundamental classes (String, Math, System, Object, Wrapper classes), imported by default.
2. java.util – Contains utility classes: Collections Framework, Scanner, Date, Arrays
3. java.io   – For input and output operations: File handling, Streams, Readers, Writers
4. java.nio  – Advanced I/O operations (Non-blocking I/O)
5. java.net  – Networking: Socket programming, URL connections
6. java.awt & javax.swing – GUI development: Windows, buttons, frames, applets
7. java.sql  – Database connectivity using JDBC
8. java.time – Date and Time API (Java 8 onwards)

➤ Importing:
import java.util.Scanner; // specific class
import java.util.*;       // entire package

➤ Custom Libraries:
• Users can create their own packages for reusability.

➤ Example:
import java.util.Scanner; 
import java.util.Arrays;

 */






 
import java.util.Scanner;      // for input
import java.util.Arrays;       // for array utility methods
import java.lang.Math;         // for mathematical functions

public class J19_Libraries {

    public static void main(String[] args) {

        // ➤ Using Scanner (java.util) for input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("You entered: " + n);

        // ➤ Using Math (java.lang) functions
        System.out.println("Square root of " + n + ": " + Math.sqrt(n));
        System.out.println("Power (n^2): " + Math.pow(n,2));
        System.out.println("Absolute value: " + Math.abs(-n));

        // ➤ Using Arrays (java.util) class
        int[] arr = {5, 2, 8, 1, 3};
        Arrays.sort(arr); // sorts array in ascending order

        System.out.print("Sorted array: ");
        for(int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        // ➤ Using System class (java.lang)
        System.out.println("Current time in milliseconds: " + System.currentTimeMillis());

        sc.close(); // closing Scanner
    }
}
