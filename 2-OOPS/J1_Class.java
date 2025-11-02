/*

============================================================
                     Java Class and Object Notes
============================================================

Class

A class in Java is a user-defined data type that serves as a blueprint for creating objects.
- A class defines properties (attributes/fields) and behaviors (methods) for objects.
- Attributes are variables inside a class and methods are functions inside a class.
- In Java, members (fields and methods) are by default package-private (accessible within the same package) if no access specifier is given.
- It serves as a template to create multiple objects with the same structure.
- Objects are instances of a class created during program execution.
- Classes help organize code and promote reusability.
- Access specifiers (public, private, protected) control visibility of class members.
- Classes enable abstraction by hiding internal details from the user.
- A class itself doesn’t occupy memory until an object is created.

Components of a Class in Java

1. Data Members (Attributes): Variables that hold the data or properties of the class.
2. Member Functions (Methods): Functions defined inside a class that describe the behaviors or actions the objects can perform.
3. Access Specifiers: Control the accessibility of class members from outside the class.
   public: Members accessible from anywhere.
   private: Members accessible only within the class.
   protected: Members accessible within the class, same package, and subclasses.
4. Constructor: A special method called automatically when an object is created. Used to initialize object data members. It has the same name as the class and no return type.
5. Destructor: Java does not have destructors. It uses a garbage collector to handle memory cleanup automatically.
6. Static Members: Belong to the class itself rather than any particular object. Shared by all objects of the class.
7. Inheritance: Allows a class (child/subclass) to inherit properties and behaviors from another class (parent/superclass) using the 'extends' keyword.



Object

An object is an instance of a class. It represents a real-world entity and contains actual values for the attributes defined in the class.
- An object is created from a class using the 'new' keyword in Java.
- Objects use the structure (blueprint) provided by the class to store data and perform actions.
- Memory is allocated for all non-static data members of the class.
- Each object has its own copy of data members (variables) defined in the class.
- It can use the methods (functions) defined in the class to perform actions.
- Multiple objects of the same class can exist, each with independent data.
- Objects help implement real-world modeling in programming.
- In memory, an object occupies space based on its data members.
- Objects interact with each other by calling methods and sharing data.
- They support code reuse, encapsulation, and modularity.

Special Points (Java-specific)

- In Java, class definitions do not end with a semicolon unlike C++.
- In Java, methods are always defined inside classes without using the scope resolution operator (::) like in C++.
- The 'main' method is the entry point for execution in Java programs.
- Java supports method overloading within classes but does not support defining functions entirely outside class definitions.
- Java uses garbage collection for memory management instead of destructors.

*/






// ============================================================
// Example: Simple Java Class and Object
// ============================================================


class Car {                        // Class definition
    String brand;                  // Data member (attribute)

    void display() {               // Member function (method)
        System.out.println("Brand: " + brand);
    }
}

public class J1_Class {
    public static void main(String[] args) {
        Car myCar = new Car();     // Creating an object myCar of class Car
        myCar.brand = "BMW";       // Accessing data member using object

        // Calling member function using object
        myCar.display();           // Output: Brand: BMW
    }
}


