





public class J3_Integer {

    public static void main(String[] args) {
        
        // =======================================
        // Implicit & Explicit Conversions
        // =======================================

        int num1 = 85;
        char c = (char) num1;                    // Explicit cast required in Java for int to char
        System.out.println(c);                   // U
        System.out.println((char) num1);         // U (Explicit)

        char c1 = 'A';
        int n1 = c1;                             // Implicit widening (char to int)
        System.out.println(n1);                  // 65
        System.out.println((int) c1);            // 65 (Explicit, same result)

        int num2 = 1000;
        String strNum = Integer.toString(num2);  // int to String
        System.out.println(strNum);              // "1000"

        String str = "100";
        int parsed = Integer.parseInt(str);      // String to int
        System.out.println(parsed);              // 100

        int x = 10;
        double y = x;                            // Implicit widening (int to double)
        System.out.println(y);                   // 10.0

        double d1 = 85.85;
        System.out.println((int) d1);            // C-style cast: double to int (truncates decimal part)
        // No static_cast in Java, so use explicit cast syntax only








        // =======================================
        // Integer Overflow in Java
        // =======================================

        System.out.println("\n== Integer Overflow ==");
        System.out.println("Range of int: [" + Integer.MIN_VALUE + ", " + Integer.MAX_VALUE + "]");
        
        int nMax = Integer.MAX_VALUE;
        System.out.println("int max value:         " + nMax);
        System.out.println("Overflow: max + 1:     " + (nMax + 1));             // wraps around
        System.out.println("Overflow: max + 2:     " + (nMax + 2));             // wraps around
        System.out.println("Product max * max:     " + (nMax * nMax));          // overflow
        System.out.println("Product with long:     " + ((long) nMax * nMax));   // correct result

        int nMin = Integer.MIN_VALUE;
        System.out.println("int min value:         " + nMin);
        System.out.println("Underflow: min - 1:    " + (nMin - 1));
        System.out.println("Underflow: min - 2:    " + (nMin - 2));
        System.out.println("Product min * min:     " + (nMin * nMin));          // overflow
        System.out.println("Product with long:     " + ((long) nMin * nMin));   // correct result








        // =======================================
        // Binary Conversion (built-in)
        // =======================================

        int num = 100;
        String binary = Integer.toBinaryString(num);
        System.out.println("\n== Binary Conversion (built-in) ==");
        System.out.println("Binary: " + binary);               // without leading zeros
        String paddedBinary = String.format("%32s", binary).replace(' ', '0'); // pad to 32 bits
        System.out.println("Binary (32-bit): " + paddedBinary);

        // Convert binary string to int
        String strBin = "1001011";
        System.out.println("Binary String to Int: " + Integer.parseInt(strBin, 2)); // 75








        // =======================================
        // Integer Type Representations (built-in)
        // =======================================

        int decimal = 100;                     // Decimal (base 10)
        int octal = 0100;                      // In Java, leading zero works but it's discouraged (deprecated style)
        int hex = 0x100;                       // Hexadecimal
        int binaryLiteral = 0b100;             // Binary (Java 7+)

        System.out.println("\n== Integer Representations ==");
        System.out.println("Decimal:      " + decimal);            // 100
        System.out.println("Octal (0100): " + octal);              // 64
        System.out.println("Hexadecimal:  " + hex);                // 256
        System.out.println("Binary:       " + binaryLiteral);      // 4

        // Convert decimal to other bases using built-in methods
        System.out.println("Decimal to Octal String: "  + Integer.toOctalString(decimal));     // 144
        System.out.println("Decimal to Hex String:   "  + Integer.toHexString(decimal));       // 64
        System.out.println("Decimal to Binary String: " + Integer.toBinaryString(decimal));   // 1100100

    }
}




















// =======================================
// Custom Manual Conversion Methods
// Decimal to Binary, Octal, Hexadecimal
// =======================================

/* 
public class J3_Integer {

    // Manual method: Decimal to Binary (returns String)
    static String toBinary(int num) {
        if (num == 0) return "0";
        StringBuilder binary = new StringBuilder();
        while (num > 0) {
            binary.insert(0, num % 2);                  // prepend remainder
            num /= 2;                                          // divide by 2
        }
        return binary.toString();
    }

    // Manual method: Decimal to Octal (returns String)
    static String toOctal(int num) {
        if (num == 0) return "0";
        StringBuilder octal = new StringBuilder();
        while (num > 0) {
            octal.insert(0, num % 8);                   // prepend remainder
            num /= 8;                                          // divide by 8
        }
        return octal.toString();
    }

    // Manual method: Decimal to Hexadecimal (returns String)
    static String toHexadecimal(int num) {
        if (num == 0) return "0";
        StringBuilder hex = new StringBuilder();
        char[] hexDigits = "0123456789ABCDEF".toCharArray();
        while (num > 0) {
            hex.insert(0, hexDigits[num % 16]);         // prepend digit
            num /= 16;                                         // divide by 16
        }
        return hex.toString();
    }

    public static void main(String[] args) {

        int num = 85;
        System.out.println("Number: " + num);
        System.out.println("Binary:      " + toBinary(num));
        System.out.println("Octal:       " + toOctal(num));
        System.out.println("Hexadecimal: " + toHexadecimal(num));
    }

    
}
 */





