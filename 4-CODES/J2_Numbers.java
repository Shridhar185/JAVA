// Middle of Three Numbers : O(1) 
// Greatest of Three Numbers : O(1) 
// Minimum and Maximum Digits in a Number : O(n) 
// Sum of Cubes in a Range : O(n) 
// Sum of the First 10 Multiples of a Number : O(n) 
// Sum of first N natural numbers : O(1) 
// Find Sum of AP Series : O(1) 
// Find sum of GP Series : O(1) 
// GCD of 2 numbers : O(log(n)) (n = min(a, b))
// Finding LCM of Array Elements : O(nlog(m))
// Find Factors of a number : O(sqrt(n)) 
// Find Prime Factors of a number : O(nlog(n))
// Program to add two fractions : O(log(min(a * d, b * c))) 
// Counting Total Digits in a Range of Numbers : O(n)
// Check if Y is a Power of X : O(log(n)) 
// Find trailing zeros in factorial of n : O(log n)



 







// Middle of Three Numbers : O(1) ====================================================================================================

/* 
public class J2_Numbers {

    public static int middle(int a, int b, int c) {
        if ((a > b && a < c) || (a < b && a > c))
            return a;
        else if ((b > a && b < c) || (b < a && b > c))
            return b;
        else
            return c;
    }

    public static void main(String[] args) {
        int a = 20, b = 10, c = 30;
        System.out.println("Middle number is: " + middle(a, b, c));
    }
}
 */














// Greatest of Three Numbers : O(1) ==================================================================================================

/* 
public class J2_Numbers {

    public static int greatest(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        int a = 20, b = 10, c = 30;
        System.out.println("Greatest number is: " + greatest(a, b, c));
    }
}
 */














// Minimum and Maximum Digits in a Number : O(n) =====================================================================================

/* 
public class J2_Numbers {

    public static void findMinMaxDigits(int num) {
        int min = 9;
        int max = 0;

        num = Math.abs(num);
        if (num == 0) {
            min = max = 0;
        }
        while (num > 0) {
            int digit = num % 10;
            if (digit < min)
                min = digit;
            if (digit > max)
                max = digit;
            num /= 10;
        }
        System.out.println("Minimum digit: " + min);
        System.out.println("Maximum digit: " + max);
    }

    public static void main(String[] args) {
        int num = 395602;
        findMinMaxDigits(num);
    }
}
 */













// Sum of Cubes in a Range : O(n) ====================================================================================================

/* 
public class J2_Numbers {

    public static int sumOfCubes(int start, int end) {
        int sum = 0;
        for (int i = start; i <= end; i++) {
            sum += i * i * i; // cube of i
        }
        return sum;
    }

    public static void main(String[] args) {
        int start = 1, end = 5;
        System.out.println("Sum of cubes from " + start + " to " + end + " is: " + sumOfCubes(start, end));
    }
}
 */
















// Sum of the First 10 Multiples of a Number : O(n) ===================================================================================

/* 
public class J2_Numbers {
    public static int sum(int num) {
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += num * i;
        }
        return sum;
    }

    public static void main(String[] args) {
        int num = 5;
        System.out.println("Sum of the first 10 multiples of " + num + " is: " + sum(num));
    }
}
 */











// Sum of first N natural numbers, squares, and cubes : O(1) =========================================================================

/* 
public class J2_Numbers {

    public static int sum(int n) {
        return n * (n + 1) / 2;
    }

    public static int sumOfSquares(int n) {
        return n * (n + 1) * (2 * n + 1) / 6;
    }

    public static int sumOfCubes(int n) {
        int sum = n * (n + 1) / 2;
        return sum * sum;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Sum of first " + n + " natural numbers is: " + sum(n));
        System.out.println("Sum of squares of first " + n + " natural numbers is: " + sumOfSquares(n));
        System.out.println("Sum of cubes of first " + n + " natural numbers is: " + sumOfCubes(n));
    }
}
 */











// Find Sum of AP Series : O(1) ======================================================================================================

/* 
public class J2_Numbers {

    public static int sumOfAP(int a, int d, int n) {
        return n * (2 * a + (n - 1) * d) / 2;                   // Formula: S = n/2 * [2a + (n-1)d]
    }

    public static void main(String[] args) {
        int a = 2;  // first term
        int d = 3;  // common difference
        int n = 5;  // number of terms

        System.out.println("Sum of AP series is: " + sumOfAP(a, d, n));
    }
}
 */











// Find sum of GP Series : O(1) ==========================================================================================

/* 
public class J2_Numbers {

    public static double sumOfGP(double a, double r, int n) {
        if (r == 1)
            return a * n;
        else
            return a * (1 - Math.pow(r, n)) / (1 - r);
    }

    public static void main(String[] args) {
        double a = 2;  // first term
        double r = 3;  // common ratio
        int n = 4;     // number of terms

        System.out.println("Sum of GP series is: " + sumOfGP(a, r, n));
    }
}
 */











// GCD of 2 numbers : All Methods ==========================================================================================

/* 
public class J2_Numbers {

    // Method 1: Loop-based brute force : O(min(a,b))
    public static int gcd1(int a, int b) {
        int gcd = 1;
        int min = Math.min(a, b);
        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0)
                gcd = i;
        }
        return gcd;
    }

    // Method 2: Euclidean algorithm (iterative) : O(log(min(a,b)))
    public static int gcd2(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Method 3: Euclidean algorithm (recursive) : O(log(min(a,b)))
    public static int gcd3(int a, int b) {
        if (b == 0)
            return a;
        return gcd3(b, a % b);
    }

    public static void main(String[] args) {
        int a = 48, b = 18;

        System.out.println("GCD using Loop method:         " + gcd1(a, b));
        System.out.println("GCD using Euclidean Iterative: " + gcd2(a, b));
        System.out.println("GCD using Euclidean Recursive: " + gcd3(a, b));
    }
}
 */













// Finding LCM of Array Elements : O(nlog(m)) ==========================================================================================

/* 
public class J2_Numbers {

    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    public static int lcmOfArray(int[] arr) {
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            result = lcm(result, arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 3, 9, 4};
        System.out.println("LCM of array elements is: " + lcmOfArray(arr));
    }
}
 */














// Find Factors of a number : O(sqrt(n)) ==========================================================================================

/* 
public class J2_Numbers {

    public static void findFactors(int n) {
        System.out.print("Factors of " + n + " are: ");
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                if (i != n / i) // To avoid duplicate for perfect squares
                    System.out.print((n / i) + " ");
            }
        }
    }

    public static void main(String[] args) {
        int n = 36;
        findFactors(n);
    }
}
 */












// Find Prime Factors of a number : O(nlog(n)) ==========================================================================================

/* 
public class J2_Numbers {

    public static void primeFactors(int n) {
        System.out.print("Prime factors of " + n + " are: ");
        while (n % 2 == 0) {
            System.out.print(2 + " ");
            n /= 2;
        }
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {                        // While i divides n, print i and divide n
                System.out.print(i + " ");
                n /= i;
            }
        }
        if (n > 2)
            System.out.print(n);
    }

    public static void main(String[] args) {
        int n = 315;
        primeFactors(n);
    }
}
 */












// Program to add two fractions : O(log(min(a * d, b * c))) =================================================================================

/* 
public class J2_Numbers {

    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public static void addFractions(int num1, int den1, int num2, int den2) {
        int num = num1 * den2 + num2 * den1;
        int den = den1 * den2;

        int g = gcd(num, den);
        num /= g;
        den /= g;
        System.out.println("Sum of fractions = " + num + "/" + den);
    }

    public static void main(String[] args) {
        int num1 = 1, den1 = 3;
        int num2 = 1, den2 = 6;
        addFractions(num1, den1, num2, den2);
    }
}
 */














// Counting Total Digits in a Range of Numbers : O(n) ==========================================================================================

/* 
public class Numbers {
    public static int countTotalDigits(int start, int end) {
        int totalDigits = 0;

        for (int i = start; i <= end; i++) {
            int num = i;
            if (num == 0) {
                totalDigits += 1; // If number is 0, it has 1 digit
            } else {
                while (num != 0) {
                    totalDigits++;
                    num /= 10;
                }
            }
        }

        return totalDigits;
    }

    public static void main(String[] args) {
        int start = 10, end = 15;
        System.out.println("Total number of digits from " + start + " to " + end + " is: " + countTotalDigits(start, end));
    }
}
 */








// Check if Y is a Power of X : O(log(n)) ==========================================================================================

/* 
public class J2_Numbers {

    // Method 1: Iterative division method : O(log y)
    public static boolean isPowerIterative(int x, int y) {
        if (x == 1)
            return (y == 1);

        int temp = y;
        while (temp % x == 0) {
            temp /= x;
        }

        return (temp == 1);
    }

    // Method 2: Using logarithms : O(1)
    public static boolean isPowerLog(int x, int y) {
        if (x == 1)
            return (y == 1);

        double logValue = Math.log(y) / Math.log(x);
        return (logValue == (int) logValue);
    }

    public static void main(String[] args) {
        int x = 3, y = 27;

        if (isPowerIterative(x, y))
            System.out.println(y + " is a power of " + x + " (Method 1 - Iterative)");
        else
            System.out.println(y + " is not a power of " + x + " (Method 1 - Iterative)");

        if (isPowerLog(x, y))
            System.out.println(y + " is a power of " + x + " (Method 2 - Logarithmic)");
        else
            System.out.println(y + " is not a power of " + x + " (Method 2 - Logarithmic)");
    }
}
 */













// Find trailing zeros in factorial of n : O(log n) ==========================================================================================
// Trailing zeros are caused by multiples of 10, i.e., pairs of 2 and 5. Since there are more 2's than 5's, count the number of 5's.

/* 
public class J2_Numbers {

    public static int countTrailingZeros(int n) {
        int count = 0;
        for (int i = 5; n / i >= 1; i *= 5) {
            count += n / i;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 100;
        System.out.println("Number of trailing zeros in " + n + "! is: " + countTrailingZeros(n));
    }
}
 */