// Java primitive types always have the same size across all platforms.
// This makes Java portable and platform-independent.
// Java primitive types are stored on the stack for fast access.

// Unlike C/C++, Java has NO 'sizeof' operator. Sizes are constant and given by wrapper classes.
// Java uses wrapper classes (Byte, Short, Integer, Long, Float, Double, Character, Boolean) to provide constants like SIZE and BYTES, and utility methods.
// Java’s integer types (byte, short, int, long) are always signed — they can store negative and positive numbers.
// Java does not allow unsigned primitive types except for char (which is always unsigned).
// 'char' uses UTF-16, so it can store any Unicode character up to 16 bits.

// Java supports widening conversions automatically (e.g., int → long → float → double); narrowing conversions require explicit casting.

// Java automatically converts between primitives and their wrapper classes; this is called autoboxing (primitive → wrapper) and unboxing (wrapper → primitive).
// Primitive types are the basic built-in data types (like int, char, float); they are simple and fast.
// Wrapper classes (like Integer, Character, Double) are object versions of primitives; they add useful methods and work with collections.


// String is NOT a primitive type; it is a built-in class in java.lang package.
// Strings in Java are immutable — once created, they cannot be changed.


public class J1_DataTypes {
    public static void main(String[] args) {

        // ✅ Boolean values
        boolean myBoolean = true;
        System.out.println("Boolean value: " + myBoolean);
        System.out.println("Boolean true (1):  " + myBoolean);
        myBoolean = false;
        System.out.println("Boolean false (0): " + myBoolean);
        myBoolean = (2342 != 0);
        System.out.println("Boolean true (non-zero):  " + myBoolean);
        // Note: Boolean does not have BYTES or SIZE constants in Java.
        // Its size is JVM-dependent, but logically it's just 1 bit or 1 byte for practical use.
        System.out.println("Size of boolean (approx.): 1 byte\n");


        // ✅ Character data
        char myChar = 'D';
        System.out.println("Character: " + myChar);
        System.out.println("Char min (code): " + (int) Character.MIN_VALUE);
        System.out.println("Char max (code): " + (int) Character.MAX_VALUE);
        System.out.println("Size of char (bytes): " + Character.BYTES);
        System.out.println("Size of char (bits): " + Character.SIZE + "\n");

        // ✅ Short integer
        short myShort = 100;
        System.out.println("Short integer: " + myShort);
        System.out.println("Short min: " + Short.MIN_VALUE);
        System.out.println("Short max: " + Short.MAX_VALUE);
        System.out.println("Size of short (bytes): " + Short.BYTES);
        System.out.println("Size of short (bits): " + Short.SIZE + "\n");

        // ✅ Integer
        int myInt = 100;
        System.out.println("Integer: " + myInt);
        System.out.println("Int min: " + Integer.MIN_VALUE);
        System.out.println("Int max: " + Integer.MAX_VALUE);
        System.out.println("Size of int in bytes: " + Integer.BYTES);
        System.out.println("Size of int in bits: " + Integer.SIZE + "\n");

        // ✅ Long integer
        long myLong = 1234567890L;
        System.out.println("Long integer: " + myLong);
        System.out.println("Long min: " + Long.MIN_VALUE);
        System.out.println("Long max: " + Long.MAX_VALUE);
        System.out.println("Size of long (bytes): " + Long.BYTES);
        System.out.println("Size of long (bits): " + Long.SIZE + "\n");

        // ✅ Long long integer (same as long in Java)
        long bigNumber = 9223372036854775807L;
        System.out.println("Long long integer: " + bigNumber);
        System.out.println("Long long min: " + Long.MIN_VALUE);
        System.out.println("Long long max: " + Long.MAX_VALUE);
        System.out.println("Size of long long (bytes): " + Long.BYTES);
        System.out.println("Size of long long (bits): " + Long.SIZE + "\n");

        // ✅ Floating-point numbers
        float myFloat = 3.14159f;
        double myDouble = 3.141592653589793;
        double myLongDouble = 3.14159265358979323846; // Java uses double

        System.out.println("Float: " + myFloat);
        System.out.println("Double: " + myDouble);
        System.out.println("Long double: " + myLongDouble);
        System.out.println("Size of float (bytes): " + Float.BYTES);
        System.out.println("Size of float (bits): " + Float.SIZE);
        System.out.println("Size of double (bytes): " + Double.BYTES);
        System.out.println("Size of double (bits): " + Double.SIZE);
        System.out.println("Size of long double (same as double in Java)\n");

    }
}





