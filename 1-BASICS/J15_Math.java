/*

 ============================================================
                          Math Notes
 ============================================================

- Math is a final class in java.lang package with only **static methods**.
- Provides methods for **numeric operations, trigonometry, logarithms, exponentiation, roots, rounding, random generation**.
- Cannot be instantiated (private constructor).

- To use: Math.methodName()

// ======================= Constants =========================
- PI: double                          // value of π (3.141592...)
- E: double                           // value of e (2.718281...)

// ======================= Basic Operations ==================
- abs(double a): double               // absolute value |a|
- max(double a, double b): double     // larger of a and b
- min(double a, double b): double     // smaller of a and b
- signum(double d): double            // sign as -1.0, 0.0, or 1.0

// ======================= Rounding ==========================
- ceil(double a): double              // smallest double ≥ a (round up)
- floor(double a): double             // largest double ≤ a (round down)
- round(double a): long               // closest long value to a
→ round(float a): int returns closest int value

- rint(double a): double              // closest double to a (ties to even)

// ======================= Exponential & Log =================
- exp(double a): double               // e^a
- log(double a): double               // natural log (base e)
- log10(double a): double             // log base 10
- pow(double a, double b): double     // a^b
- sqrt(double a): double              // square root
- cbrt(double a): double              // cube root
- hypot(double x, double y): double   // sqrt(x² + y²) without overflow

// ======================= Trigonometry ======================
- sin(double a): double               // sine (radians)
- cos(double a): double               // cosine (radians)
- tan(double a): double               // tangent (radians)
- asin(double a): double              // arc sine (radians)
- acos(double a): double              // arc cosine (radians)
- atan(double a): double              // arc tangent (radians)
- atan2(double y, double x): double   // angle theta from x-axis to (x,y) (radians)

// ======================= Degree/Radian =====================
- toDegrees(double rad): double       // radians → degrees
- toRadians(double deg): double       // degrees → radians

// ======================= Random =============================
- random(): double                    // value ≥ 0.0 and < 1.0

// ======================= Other Utilities ====================
- copySign(double magnitude, double sign): double   // returns magnitude with sign of sign
- copySign(float magnitude, float sign): float      // returns float magnitude with sign of sign

- ulp(double d): double                             // spacing between floating point numbers
- ulp(float f): float                               // spacing for float

- nextAfter(double start, double direction): double // next floating point towards direction
- nextAfter(float start, double direction): float   // for float

- nextUp(double d): double                          // next floating point towards +∞
- nextUp(float f): float                            // for float

- nextDown(double d): double                        // next floating point towards -∞
- nextDown(float f): float                          // for float

- IEEEremainder(double f1, double f2): double       // IEEE 754 standard remainder

// ======================= Summary ============================
- All methods are **static**.
- Random number in range [min,max]:
  → (int)(Math.random() * (max - min + 1)) + min;

*/









/* 
public class J15_Math {

    public static void main(String[] args) {

        // ========== Constants ==========
        System.out.println("PI:             " + Math.PI);                 // 3.141592653589793
        System.out.println("E:              " + Math.E);                  // 2.718281828459045

        // ========== Basic Operations ==========
        double a = -9.7;
        double b = 3.2;

        System.out.println("abs(a):         " + Math.abs(a));             // 9.7
        System.out.println("max(a, b):      " + Math.max(a, b));          // 3.2
        System.out.println("min(a, b):      " + Math.min(a, b));          // -9.7
        System.out.println("signum(a):      " + Math.signum(a));          // -1.0

        // ========== Rounding ==========
        System.out.println("ceil(b):        " + Math.ceil(b));            // 4.0
        System.out.println("floor(b):       " + Math.floor(b));           // 3.0
        System.out.println("round(b):       " + Math.round(b));           // 3
        System.out.println("rint(b):        " + Math.rint(b));            // 3.0

        // ========== Exponential & Log ==========
        System.out.println("exp(1):         " + Math.exp(1));             // 2.718281828459045
        System.out.println("log(Math.E):    " + Math.log(Math.E));        // 1.0
        System.out.println("log10(100):     " + Math.log10(100));         // 2.0
        System.out.println("pow(2, 3):      " + Math.pow(2, 3));          // 8.0
        System.out.println("sqrt(16):       " + Math.sqrt(16));           // 4.0
        System.out.println("cbrt(27):       " + Math.cbrt(27));           // 3.0
        System.out.println("hypot(3, 4):    " + Math.hypot(3, 4));        // 5.0

        // ========== Trigonometry ==========
        System.out.println("sin(PI/2):      " + Math.sin(Math.PI/2));     // 1.0
        System.out.println("cos(PI):        " + Math.cos(Math.PI));       // -1.0
        System.out.println("tan(PI/4):      " + Math.tan(Math.PI/4));     // 1.0
        System.out.println("asin(1):        " + Math.asin(1));            // PI/2
        System.out.println("acos(0):        " + Math.acos(0));            // PI/2
        System.out.println("atan(1):        " + Math.atan(1));            // PI/4
        System.out.println("atan2(1,1):     " + Math.atan2(1,1));         // PI/4

        // ========== Degree/Radian ==========
        System.out.println("toDegrees(PI):  " + Math.toDegrees(Math.PI)); // 180.0
        System.out.println("toRadians(180): " + Math.toRadians(180));     // PI

        // ========== Random ==========
        System.out.println("random():       " + Math.random());           // random value between 0.0 and 1.0

        // Random in range [min, max]
        int min = 5, max = 10;
        int randInRange = (int)(Math.random() * (max - min + 1)) + min;
        System.out.println("Random between 5 and 10: " + randInRange);

        // ========== Other Utilities ==========
        System.out.println("copySign(3.5, -2.0):    " + Math.copySign(3.5, -2.0));     // -3.5
        System.out.println("ulp(1.0):               " + Math.ulp(1.0));                // 2.220446049250313E-16

        System.out.println("nextAfter(1.0, 2.0):    " + Math.nextAfter(1.0, 2.0));     // next towards 2.0
        System.out.println("nextUp(1.0):            " + Math.nextUp(1.0));             // next towards +∞
        System.out.println("nextDown(1.0):          " + Math.nextDown(1.0));           // next towards -∞

        System.out.println("IEEEremainder(10, 3):   " + Math.IEEEremainder(10, 3));    // 1.0

    }
}
 */






