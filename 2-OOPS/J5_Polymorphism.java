/*
Polymorphism

Definition:
- Polymorphism is the ability of a single function, operator, or object to take multiple forms.
- The word polymorphism means "many forms".

Purpose:
• Flexibility: Allows the same interface to be used for different underlying forms (data types or classes).
• Code reusability: Same method name can perform different tasks based on input or object type.
• Scalability: Easy to extend by adding new classes or behaviors.
• Enhances readability and maintainability by reducing code duplication.
• Supports dynamic method binding at runtime (runtime polymorphism).

Advantages of Polymorphism:
• Reduces coupling between modules.
• Provides flexibility to add new classes with minimal code changes.
• Supports abstraction and extensibility in OOP designs.
• Enables interface-based programming where actual implementation can vary.

Additional:
- Abstract classes and interfaces heavily use polymorphism in Java to achieve abstraction and multiple forms of method implementation.

*/










/*

Types of Polymorphism in Java:

1. Compile-time Polymorphism (Static Polymorphism)
- The method to be executed is determined at compile time.
- Achieved via **Method Overloading**.
- Early binding: Method call is resolved at compile time.
- Efficient execution due to no runtime resolution.
- Less flexible compared to runtime polymorphism.


Method Overloading:
- Multiple methods with the same name but different parameter lists in the same class.
- Compiler differentiates based on number, type, or order of parameters.

Note:
- Java does not support operator overloading (unlike C++). Only '+' is overloaded internally for String concatenation.
*/


class Calculator {
    // Method to add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Overloaded method to add three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Overloaded method to add two floats
    float add(float a, float b) {
        return a + b;
    }
}

public class J5_Polymorphism {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Add 2 and 3: " + calc.add(2, 3));                // calls int, int
        System.out.println("Add 2, 3 and 4: " + calc.add(2, 3, 4));          // calls int, int, int
        System.out.println("Add 1.5 and 2.5: " + calc.add(1.5f, 2.5f));      // calls float, float
    }
}








/*

2. Runtime Polymorphism (Dynamic Polymorphism)
- The method to be executed is determined at runtime.
- Achieved via **Method Overriding** and **dynamic method dispatch**.
- Late binding: Method call is resolved at runtime.
- Enables extensibility by allowing derived classes to provide specific implementations.

Key Points for Runtime Polymorphism in Java:
• Uses method overriding with inheritance.
• Reference type is of parent class but object type is of subclass.
• Enables dynamic method dispatch at runtime.
• Java does not use virtual keyword like C++. All non-static overridden methods are virtual by default.
• Final methods cannot be overridden.
• Static methods are not overridden; they are hidden (static binding).


Method Overriding:
- When a subclass provides its own implementation of a method defined in its superclass.
- Both methods must have the same name, return type, and parameter list.
- Uses @Override annotation to ensure correctness.
- Implemented through inheritance.

Example:
*/



/* 

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class RuntimePolyDemo {
    public static void main(String[] args) {
        Animal a;       // reference of type Animal

        a = new Dog();  // Animal reference to Dog object
        a.sound();      // calls Dog's sound()

        a = new Cat();  // Animal reference to Cat object
        a.sound();      // calls Cat's sound()
    }
}






 */