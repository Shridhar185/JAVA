/*
==================================================================================
                           Java Exceptions – Conceptual Notes
==================================================================================

1. What is an Exception?
- An **exception** is an unwanted event that occurs during program execution,
  disrupting the normal flow of instructions.
- Exceptions are **objects** that represent errors or unusual conditions.
- In Java, all exceptions are derived from the **Throwable** class.

 
Exception Types ___________________________________________________
1. Checked Exceptions (Compile-time)
   - Checked by compiler; must be handled or declared.
   - Typically related to external resources (files, DB, network).
   - Examples: IOException, SQLException, ClassNotFoundException.

2. Unchecked Exceptions (Runtime)
   - Not checked at compile time.
   - Usually caused by logical/programming mistakes.
   - Examples: NullPointerException, ArithmeticException, ArrayIndexOutOfBoundsException.

3. Errors (Serious system issues)
   - Represent system-level failures.
   - Not handled by applications.
   - Examples: StackOverflowError, OutOfMemoryError, VirtualMachineError.


Throwable (class)
 ├── Error (class)           // Serious issues; should NOT be handled in code
 └── Exception (class)       // Can be handled using try-catch or declared with throws




----------------------------------------------------------------------------------
 Exception Hierarchy Structure
----------------------------------------------------------------------------------

Throwable (java.lang)
 ├── Error (java.lang)
 │     ├── OutOfMemoryError
 │     ├── StackOverflowError
 │     ├── AssertionError
 │     └── VirtualMachineError
 │
 └── Exception (java.lang)
       ├── IOException (java.io)
       │     ├── FileNotFoundException
       │     ├── EOFException
       │     └── InterruptedIOException
       │
       ├── SQLException (java.sql)
       │
       ├── ClassNotFoundException
       ├── CloneNotSupportedException
       ├── InterruptedException
       ├── NoSuchMethodException
       ├── InstantiationException
       │
       ├── RuntimeException (java.lang)
       │     ├── ArithmeticException
       │     ├── NullPointerException
       │     ├── ArrayIndexOutOfBoundsException
       │     ├── StringIndexOutOfBoundsException
       │     ├── NumberFormatException
       │     ├── IllegalArgumentException
       │     ├── IllegalStateException
       │     ├── ClassCastException
       │     └── UnsupportedOperationException
       │
       └── Custom User-Defined Exceptions (extends Exception or RuntimeException)



5. Important Exception Handling Keywords 
try       : Block of code that might generate an exception.
catch     : Block used to handle a specific type of exception.
finally   : Always executes (used for cleanup code like closing files).
throw     : Used to throw an exception explicitly.
throws    : Declares exceptions that a method can throw.




6. Best Practices 
- Always catch specific exceptions first.
- Use `finally` or try-with-resources for cleanup.
- Avoid empty catch blocks.
- Create custom exceptions for meaningful messages.
- Log exceptions for debugging.

*/





public class J17_Exceptions {

    // Example 1: Basic try-catch block _____________________________________________________________
    static void basicTryCatch() {
        try {
            int result = 10 / 0; // Will cause ArithmeticException
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero! Exception caught: " + e);
        }
    }

    // Example 2: Multiple catch blocks _____________________________________________________________
    static void multipleCatch() {
        try {
            int[] arr = {10, 20};
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Error!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds!");
        } catch (Exception e) {
            System.out.println("General Exception!");
        }
    }

    // Example 3: Finally block demonstration ________________________________________________________
    static void finallyBlock() {
        try {
            int data = 50 / 5;
            System.out.println("Division successful: " + data);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught.");
        } finally {
            System.out.println("Finally block executed (always runs).");
        }
    }

    // Example 4: Throw keyword (manually throwing exception) _______________________________________
    static void checkAge(int age) {
        if (age < 18) {
            throw new ArithmeticException("Not eligible to vote!");
        } else {
            System.out.println("Eligible to vote.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Java Exception Examples ===\n");

        basicTryCatch();
        multipleCatch();
        finallyBlock();

        try {
            checkAge(16);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

    }
}




































    // // ----------------------------------------------------------------------------------
    // // Example 5: Throws keyword demonstration
    // // ----------------------------------------------------------------------------------
    // static void methodWithThrows() throws ClassNotFoundException {
    //     Class.forName("MyClass"); // Checked Exception
    // }

    // // ----------------------------------------------------------------------------------
    // // Example 6: Custom Exception
    // // ----------------------------------------------------------------------------------
    // static class InvalidAgeException extends Exception {
    //     InvalidAgeException(String message) {
    //         super(message);
    //     }
    // }

    // static void validateAge(int age) throws InvalidAgeException {
    //     if (age < 18)
    //         throw new InvalidAgeException("Age must be 18 or above!");
    //     else
    //         System.out.println("Valid age.");
    // }

    // // ----------------------------------------------------------------------------------
    // // Example 7: Try-with-resources (Java 7+)
    // // ----------------------------------------------------------------------------------
    // static void tryWithResourcesExample() {
    //     try (java.io.FileReader fr = new java.io.FileReader("sample.txt")) {
    //         int i;
    //         while ((i = fr.read()) != -1) {
    //             System.out.print((char) i);
    //         }
    //     } catch (java.io.IOException e) {
    //         System.out.println("Error handling file: " + e);
    //     }
    // }

    //   try {
    //         methodWithThrows();
    //     } catch (ClassNotFoundException e) {
    //         System.out.println("Caught Checked Exception: " + e.getMessage());
    //     }

    //     try {
    //         validateAge(15);
    //     } catch (InvalidAgeException e) {
    //         System.out.println("Custom Exception: " + e.getMessage());
    //     }

    //     tryWithResourcesExample();