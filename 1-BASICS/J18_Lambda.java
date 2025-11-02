

/* 

Lambda Expressions in Java

A Lambda Expression is a short block of code that takes in parameters and returns a value.
Introduced in Java 8 to support functional programming
It is used mainly to implement functional interfaces (interfaces with only one abstract method).
It provides a clear and concise way to represent one method interface using an expression, making code more readable and less cluttered.


Every Lambda Expression must implement exactly one abstract method and that method comes from a Functional Interface.
interface Message {
    void printMessage();  // Only one abstract method
}

Types of Lambdas
1. No parameter -> () -> ...
2. Single parameter -> n -> ...
3. Multiple parameters -> (a, b) -> ...
4. With block body -> (a, b) -> { return a+b; }
 
Components:
Parameters: Inputs to the lambda (like method parameters).
Arrow token (->): Separates parameters and body.
Body: Code executed when the lambda is called.

Message msg = () -> System.out.println("Hello, Lambda!");



Advantages:
- Reduces code verbosity
- Easier to read and maintain
- Works well with Streams & Collections
- Eliminates need for anonymous classes

Limitations:
- Can only be used with Functional Interfaces
- Harder to debug

 
*/





// 1. Lambda without Parameters __________________________________________________________________

/* 
@FunctionalInterface
interface Message {
    void printMessage();
}

public class J18_Lambda  {
    public static void main(String[] args) {
        Message msg = () -> System.out.println("Hello from Lambda with no parameters!");
        msg.printMessage();
    }
}
 */







// 2. Lambda with Single Parameter ______________________________________________________________

/* 
@FunctionalInterface
interface Greeting {
    void sayHello(String name);
}

public class J18_Lambda  {
    public static void main(String[] args) {
        Greeting greet = (name) -> System.out.println("Hello, " + name + "!");
        greet.sayHello("Shridhar");
    }
}
 */





// 3. Lambda with Multiple Parameters ____________________________________________________________

/* 
@FunctionalInterface
interface Addition {
    int add(int a, int b);
}

public class J18_Lambda   {
    public static void main(String[] args) {
        Addition sum = (a, b) -> a + b; // single-line lambda
        System.out.println("Sum: " + sum.add(10, 20));
    }
}
 */







// 4. Lambda with Return Statement _______________________________________________________________

/* 
@FunctionalInterface
interface Subtraction {
    int subtract(int a, int b);
}

public class J18_Lambda  {
    public static void main(String[] args) {
        Subtraction sub = (a, b) -> {
            System.out.println("Performing subtraction...");
            return a - b;
        };
        System.out.println("Result: " + sub.subtract(30, 10));
    }
}
 */







// 5. Lambda Used with forEach (Collection Example) ______________________________________________


import java.util.*;

public class J18_Lambda  {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Shridhar", "Amit", "Ravi");

        // Using lambda to iterate list
        names.forEach(name -> System.out.println("Name: " + name));
    }
}










 