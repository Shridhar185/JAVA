// Check if a number is Perfect Square : O(1)
// Check if a number is Fibonacci Number : O(logn) 
// Check if a number is palindrome or not : O(logn)
// Check if a number is Prime number or not : 
// Check if a number is Perfect Number or not  : 
// Check if a number is armstrong number or not
// Check if a number is Strong number or not : O(d * n)   d(no of digits)
// Check if a Number is Automorphic : O(d)
// Check if a number is Harshad number : O(d)
// Check if a number is abundant number or not : O(n)
// Check if a number is Deficient number or not : O(n)


// Generate all primes up to n (Sieve of Eratosthenes) : O(n log log n)
// Find all Prime Numbers in a given range : O(nlog(n))
// Find the nth Prime Number : O(n * sqrt(n))
// Check a number is sum of two prime numbers : O(n * sqrt(n))
// Find all Twin Primes in a given range : O(n * sqrt(n))
// Find twin primes near a given number : O(n * sqrt(n))










// Check if a number is a Perfect Square : O(1) ==========================================================================================
// A Perfect Square is a number whose square root is an integer

/* 
public class J1_Number {

    public static boolean isPerfectSquare(int num) {
        int sqrt = (int) Math.sqrt(num);
        return (sqrt * sqrt == num);
    }

    public static void main(String[] args) {
        int num = 48;
        if (isPerfectSquare(num))
            System.out.println(num + " is a Perfect Square.");
        else
            System.out.println(num + " is not a Perfect Square.");
    }
}
 */













// Check if a number is a Fibonacci Number using Iteration : O(log n) ==========================================================================================

/* 
public class J1_Number {

    public static boolean isFibonacci(int num) {
        if (num == 0 || num == 1){
            return true;
        }
        int a = 0, b = 1, c = 1;
        while (c < num) {
            c = a + b;
            a = b;
            b = c;
        }
        return c == num;
    }

    public static void main(String[] args) {
        int num = 21;
        if (isFibonacci(num))
            System.out.println(num + " is a Fibonacci number.");
        else
            System.out.println(num + " is not a Fibonacci number.");
    }
}
 */












// Check if a number is palindrome or not : O(logn) ==========================================================================================

/* 
public class J1_Number {

    public static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        int num = 12321;
        if (isPalindrome(num))
            System.out.println(num + " is a palindrome.");
        else
            System.out.println(num + " is not a palindrome.");
    }
}
 */










// Check if a number is Prime or not : O(sqrt(n)) ==========================================================================================

/* 
public class J1_Number {
    public static boolean isPrime(int num) {
        if (num <= 1)   return false;
        if (num == 2)   return true;

        if (num % 2 == 0 || num % 3 == 0)
            return false;

        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int num = 29;
        if (isPrime(num))
            System.out.println(num + " is a prime number.");
        else
            System.out.println(num + " is not a prime number.");
    }
}
 */










// Check if a number is Perfect Number or not : O(n) ==========================================================================================
// A Perfect Number is a number whose sum of proper divisors equals itself

/* 
public class J1_Number {

    public static boolean isPerfect(int num) {
        if (num <= 1)
            return false;

        int sum = 1;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                sum += i;
        }

        return sum == num;
    }

    public static void main(String[] args) {
        int num = 28;
        if (isPerfect(num))
            System.out.println(num + " is a perfect number.");
        else
            System.out.println(num + " is not a perfect number.");
    }
}
 */














// Check if a number is Armstrong number or not : O(log n) ==========================================================================================
// An Armstrong number is a number that is equal to the sum of its own digits raised to the power of number of digits

/* 
public class J1_Number {

    public static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;

        int digits = String.valueOf(num).length();

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        int num = 153;
        if (isArmstrong(num))
            System.out.println(num + " is an Armstrong number.");
        else
            System.out.println(num + " is not an Armstrong number.");
    }
}
 */












// Check if a number is a Strong Number or not : O(d * n) ==========================================================================================
// A Strong Number is a number for which the sum of factorials of its digits is equal to the number itself

/* 
public class J1_Number {

    public static int factorial(int n) {
        int fact = 1;
        for (int i = 2; i <= n; i++)
            fact *= i;
        return fact;
    }

    public static boolean isStrong(int num) {
        int original = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += factorial(digit);
            num /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        int num = 145;
        if (isStrong(num))
            System.out.println(num + " is a Strong number.");
        else
            System.out.println(num + " is not a Strong number.");
    }
}
 */













// Check if a Number is Automorphic : O(d) ==========================================================================================
// An Automorphic number is a number whose square ends with the same digits as the number itself

/* 
public class J1_Number {

    public static boolean isAutomorphic(int num) {
        int square = num * num;

        int temp = num;
        while (temp > 0) {
            if (temp % 10 != square % 10)
                return false;

            temp /= 10;
            square /= 10;
        }

        return true;
    }

    public static void main(String[] args) {
        int num = 76;
        if (isAutomorphic(num))
            System.out.println(num + " is an Automorphic number.");
        else
            System.out.println(num + " is not an Automorphic number.");
    }
}
 */











// Check if a number is Harshad number : O(d) ==========================================================================================
// A Harshad number (Niven number) is divisible by the sum of its digits

/* 
public class J1_Number {

    public static boolean isHarshad(int num) {
        int temp = num;
        int sum = 0;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        return (num % sum == 0);
    }

    public static void main(String[] args) {
        int num = 18;
        if (isHarshad(num))
            System.out.println(num + " is a Harshad number.");
        else
            System.out.println(num + " is not a Harshad number.");
    }
}
 */











// Check if a number is Abundant number or not : O(n) ==========================================================================================
// An Abundant number is a number for which the sum of its proper divisors is greater than the number itself

/* 
public class J1_Number {

    public static boolean isAbundant(int num) {
        int sum = 1;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                sum += i;
        }
        return (sum > num);
    }

    public static void main(String[] args) {
        int num = 12;
        if (isAbundant(num))
            System.out.println(num + " is an Abundant number.");
        else
            System.out.println(num + " is not an Abundant number.");
    }
}
 */












// Check if a number is a Deficient number or not : O(n) ==========================================================================================
// A Deficient number is a number where the sum of its proper divisors is less than the number itself

/* 
public class J1_Number {

    public static boolean isDeficient(int num) {
        int sum = 1;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0)
                sum += i;
        }
        return (sum < num);
    }

    public static void main(String[] args) {
        int num = 14;
        if (isDeficient(num))
            System.out.println(num + " is a Deficient number.");
        else
            System.out.println(num + " is not a Deficient number.");
    }
}
 */










































// Generate all primes up to n (Sieve of Eratosthenes) : O(n log log n)
// Find all Prime Numbers in a given range : O(nlog(n))
// Find the nth Prime Number : O(n * sqrt(n))
// Check a number is sum of two prime numbers : O(n * sqrt(n))
// Find all Twin Primes in a given range : O(n * sqrt(n))
// Find twin primes near a given number : O(n * sqrt(n))





// Generate all primes up to n (Sieve of Eratosthenes) : O(n log log n) ==========================================================================================

/* 
public class J1_Number {

    public static void sieveOfEratosthenes(int n) {
        boolean[] isPrime = new boolean[n + 1];

        // Initialize all entries as true
        for (int i = 0; i <= n; i++)
            isPrime[i] = true;

        isPrime[0] = false;
        isPrime[1] = false;

        for (int p = 2; p * p <= n; p++) {
            if (isPrime[p]) {
                for (int i = p * p; i <= n; i += p)
                    isPrime[i] = false;
            }
        }

        System.out.println("Prime numbers up to " + n + " are:");
        for (int i = 2; i <= n; i++) {
            if (isPrime[i])
                System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        int n = 50;
        sieveOfEratosthenes(n);
    }
}
 */











// Find all Prime Numbers in a given range : O(nlog(n)) ========================================================================================

/* 
public class J1_Number {

    public static boolean isPrime(int num) {
        if (num <= 1)       return false;
        if (num == 2)       return true;
        if (num % 2 == 0)   return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void findPrimesInRange(int start, int end) {
        System.out.println("Prime numbers between " + start + " and " + end + " are:");
        for (int i = start; i <= end; i++) {
            if (isPrime(i))
                System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        int start = 10, end = 50;
        findPrimesInRange(start, end);
    }
}
 */










// Find the nth Prime Number : O(n * sqrt(n)) ==========================================================================================

/* 
public class J1_Number {

    public static boolean isPrime(int num) {
        if (num <= 1)       return false;
        if (num == 2)       return true;
        if (num % 2 == 0)   return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static int findNthPrime(int n) {
        int count = 0;
        int num = 1;
        while (count < n) {
            num++;
            if (isPrime(num))
                count++;
        }
        return num;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("The " + n + "th prime number is: " + findNthPrime(n));
    }
}
 */













// Check a number is sum of two prime numbers : O(n * sqrt(n)) ==========================================================================================

/* 
public class J1_Number {

    public static boolean isPrime(int num) {
        if (num <= 1)       return false;
        if (num == 2)       return true;
        if (num % 2 == 0)   return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void checkNum(int num) {
        boolean found = false;
        for (int i = 2; i <= num / 2; i++) {
            if (isPrime(i) && isPrime(num - i)) {
                System.out.println(num + " can be expressed as sum of " + i + " and " + (num - i));
                found = true;
                break; 
            }
        }
        if (!found)
            System.out.println(num + " cannot be expressed as sum of two prime numbers.");
    }

    public static void main(String[] args) {
        int num = 34;
        checkNum(num);
    }
}
 */











// Find all Twin Primes in a given range : O(n * sqrt(n)) ==========================================================================================
// Twin Primes are pairs of prime numbers that differ by 2 (e.g., 3 & 5, 11 & 13)

/* 
public class J1_Number {

    public static boolean isPrime(int num) {
        if (num <= 1)       return false;
        if (num == 2)       return true;
        if (num % 2 == 0)   return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void findTwinPrimes(int start, int end) {
        System.out.println("Twin primes between " + start + " and " + end + " are:");
        for (int i = start; i <= end - 2; i++) {
            if (isPrime(i) && isPrime(i + 2)) {
                System.out.println("[" + i + ", " + (i + 2) + "]");
            }
        }
    }

    public static void main(String[] args) {
        int start = 2, end = 50;
        findTwinPrimes(start, end);
    }
}
 */












// Find twin primes near a given number : O(n * sqrt(n)) ==========================================================================================
// Twin Primes are pairs of prime numbers that differ by 2 (e.g., 3 & 5, 11 & 13)

/* 
public class J1_Number {

    public static boolean isPrime(int num) {
        if (num <= 1)       return false;
        if (num == 2)       return true;
        if (num % 2 == 0)   return false;

        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void findTwinPrimeNear(int num) {
        int lower = num - 1;    // Check downwards
        while (lower >= 2) {
            if (isPrime(lower) && isPrime(lower + 2)) {
                System.out.println("Nearest twin prime pair below or equal to " + num + " is: (" + lower + ", " + (lower + 2) + ")");
                break;
            }
            lower--;
        }

        int upper = num;         // Check upwards
        while (true) {
            if (isPrime(upper) && isPrime(upper + 2)) {
                System.out.println("Nearest twin prime pair above or equal to " + num + " is: (" + upper + ", " + (upper + 2) + ")");
                break;
            }
            upper++;
        }
    }

    public static void main(String[] args) {
        int num = 30;
        findTwinPrimeNear(num);
    }
}
 */














