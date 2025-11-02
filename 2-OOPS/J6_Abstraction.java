/*
Abstraction

Definition:
- Abstraction is the OOP concept of hiding complex implementation details and showing only essential features to the user.

Purpose:
• Hides internal implementation details and shows only necessary features.
• Focuses on **what an object does** rather than **how it does it**.
• Helps manage complexity by simplifying the interface exposed to the user.
• Enhances maintainability by separating interface (abstract methods) from implementation (concrete classes).
• Provides security by restricting direct access to internal logic.
• Enables scalable and flexible system design using abstract classes and interfaces.

Implementation in Java:
- Achieved using **abstract classes** and **interfaces**.

Abstract Class:
• Declared with the `abstract` keyword.
• Can have abstract methods (without body) and concrete methods (with implementation).
• Cannot be instantiated directly.
• Subclasses must provide implementation for all abstract methods.

Example:
*/






/* 

abstract class Animal {
    abstract void sound();  // abstract method - no body

    void eat() {            // concrete method with implementation
        System.out.println("Animal eats");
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

public class J6_Abstraction {
    public static void main(String[] args) {
        Animal a1 = new Dog();  // base class reference to derived class object
        Animal a2 = new Cat();

        a1.sound();  // Output: Dog barks
        a2.sound();  // Output: Cat meows

        a1.eat();    // Calls concrete method in abstract class
        a2.eat();
    }
}
 */






















/*
Interfaces (Additional Note for Java):

- Interface is a completely abstract class that contains only abstract methods (Java 7) or abstract + default/static methods (Java 8+).
- Implemented using 'implements' keyword.
- Supports multiple inheritance (a class can implement multiple interfaces).
- All methods in an interface are public and abstract by default.
- From Java 8 onwards, interfaces can have default and static methods with body.

Key Differences (Abstract Class vs Interface in Java):
• Abstract class can have both abstract and concrete methods; interface methods are abstract by default (till Java 7).
• Abstract class supports single inheritance; interface supports multiple inheritance.
• Abstract class can have constructors; interfaces cannot.
• A class extends only one abstract class but can implement multiple interfaces.

Advantages of Abstraction:
• Reduces complexity by hiding implementation details.
• Increases security by exposing only relevant operations.
• Enhances maintainability and scalability.
• Essential for designing frameworks, APIs, and large-scale systems using OOP principles.

Summary:
- **Abstraction** = Hiding internal details, exposing only functionality.
- Achieved via **abstract classes and interfaces** in Java.

*/



interface Shape {
    void draw();  // abstract method
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

public class J6_Abstraction {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.draw();   // Output: Drawing Circle
    }
}
