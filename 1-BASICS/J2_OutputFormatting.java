
// %s : for Strings (System.out.printf("%s%n", "Hello");)
// %c : for characters (System.out.printf("%c%n", 'A');)
// %n : newline character, platform-independent (better than \n on Windows/Linux)
// You can mix different specifiers in one line:
// Example: System.out.printf("Num: %d, Pi: %.2f, Flag: %b%n", num, pi, flag);
// String.format() returns formatted string instead of printing directly.
// You can use System.out.printf or System.out.format — they are the same.



public class J2_OutputFormatting {
    public static void main(String[] args) {
        
        // ============================
        // Basic Escape Sequences
        // ============================

        System.out.println("Hello world");               // println: adds newline automatically
        System.out.print("Hello world\n");               // \n: newline inside print
        System.out.println("Hello\tworld");              // \t: tab character
        System.out.println("This is \"Java\"");          // \": escape double quotes
        System.out.println("C:\\Users\\Public\\");       // \\: backslash escape
        System.out.println();



        // ============================
        // Integer Formatting
        // ============================

        int num = 10000;
        System.out.printf("%d%n", num);             // %d: decimal integer
        System.out.printf("%+d%n", num);            // %+d: show sign (+/-)
        System.out.printf("%x%n", num);             // %x: hexadecimal (lowercase)
        System.out.printf("%X%n", num);             // %X: hexadecimal (UPPERCASE)
        System.out.printf("%o%n", num);             // %o: octal

        System.out.printf("0x%x%n", num);           // Add base manually for hex
        System.out.printf("0%o%n", num);            // Add base manually for octal
        System.out.println();



        // ============================
        // Floating-Point Formatting
        // ============================

        double pi = 3.1415926535;
        System.out.printf("%f%n", pi);              // %f: fixed-point format, shows 6 decimal places by default
        System.out.printf("%e%n", pi);              // %e: scientific notation (e.g., 3.141593e+00)
        System.out.printf("%.8f%n", pi);            // %.8f: fixed-point with exactly 10 decimal places
        System.out.println();



        // ============================
        // Width & Alignment
        // ============================

        System.out.printf("|%12.5f|%n", pi);        // %12.5f: total width 12, right-aligned, 5 decimal places
        System.out.printf("|%-12.5f|%n", pi);       // %-12.5f: total width 15, left-aligned, 5 decimal places
        System.out.println();


        // Java does not directly support custom fill; workaround:
        String padded = String.format("%15.10f", pi).replace(' ', '*');
        System.out.println("|" + padded + "|");            // Custom fill character (*)





        // ============================
        // Boolean Formatting
        // ============================

        boolean flag = false;

        System.out.printf("%b%n", flag);            // Java default: true/false
        System.out.println(flag ? 1 : 0);                  // Show as 0 or 1 (like C++)
    }
}

























