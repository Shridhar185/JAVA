/*
============================================================
                   Java Constructors Notes
============================================================

Constructor:
A constructor is a special method of a class that is automatically called when an object is created.
Its main purpose is to initialize objects with default or specific values.

Key Characteristics of Constructors in Java:

- The name of the constructor must be the same as the class name.
- It has no return type, not even void.
- Used to set initial values for data members.
- Automatically called when an object is created.
- Generally placed in the public section to allow object creation from outside the class.
- If no constructor is defined, the compiler provides a default constructor that takes no arguments and performs default initialization.
- Constructors can be overloaded; a class can have multiple constructors with different parameter lists (constructor overloading).
- Constructors cannot be abstract, static, final, or synchronized.
- Java does not have copy constructors like C++, but similar functionality can be implemented using parameterized constructors.
- Constructors cannot be inherited but can be called from child classes using super().
- Constructors can call other constructors in the same class using this().
- Constructors can call parent class constructors using super().
- Only one constructor call (this() or super()) is allowed as the first statement in a constructor.
- If neither this() nor super() is called explicitly, Java inserts a default super() call in subclass constructors.
- Constructors can have any access modifier (public, protected, default, private).

============================================================
Access Specifiers for Constructors:
- public: accessible from anywhere.
- protected: accessible within the same package and subclasses.
- default (package-private): accessible only within the same package.
- private: accessible only within the class itself; used to restrict object creation (e.g., Singleton pattern).

============================================================
Final with Constructors:
- Constructors cannot be declared as final.
- final variables can be initialized within constructors (blank final variables must be initialized in every constructor).
- final methods: cannot be overridden in subclasses.
- final class: cannot be inherited.

============================================================
Types of Constructors:
1. Default Constructor: Takes no arguments.
2. Parameterized Constructor: Takes one or more parameters to initialize objects with specific values.

============================================================
Constructor Overloading:
- A class can have multiple constructors with different parameter lists (constructor overloading).
- Helps in initializing objects in different ways based on input.
- Overloading is determined by different parameter types, numbers, or order.
- Return type is not considered for constructor overloading.

============================================================
Constructor Chaining:
- Calling one constructor from another constructor in the same class using this().
- Helps in avoiding code duplication and centralizing initialization logic.
- Must be the first statement when used.

============================================================
Calling super():
- Used to call parent class constructors from subclass constructors.
- Must be the first statement in the constructor if used.
- If not explicitly called, Java inserts a default super() call (only if parent has a no-arg constructor).
- Ensures parent class fields are initialized before subclass fields.

============================================================
Destructor:
Java does not have destructors like C++. Instead:
- Uses a garbage collector to automatically free memory when objects are no longer referenced.
- finalize() method was used earlier as a destructor equivalent but is deprecated and not recommended in modern Java.

============================================================
*/
























/*
============================================================
                 Types of Constructors in Java
============================================================

1. Default Constructor: Takes no arguments.
   - Automatically called when an object is created without any parameters.
   - Sets data members to default values (e.g., 0 for int, null for objects).
   - If no constructor is defined, Java provides a default constructor implicitly.

2. Parameterized Constructor: Takes one or more parameters to initialize objects with specific values.
   - Allows different objects to be initialized with different data.
   
============================================================
Additional Notes:

✔ Constructors can be **overloaded** (multiple constructors with different parameter lists) in the same class.  
✔ If any constructor is defined explicitly, **Java does not provide the default constructor** automatically.  
✔ Both types are called automatically when an object is created using `new`.  
✔ Used for setting initial values or performing setup tasks during object creation.  
✔ Java does not support **copy constructors** like C++, but similar functionality can be achieved using parameterized constructors.

============================================================
*/



/* 
class Car {
    String brand;
    int year;

    // 1. Default Constructor
    Car() {
        this("Unknown", 0);  // Calling parameterized constructor using this()
        System.out.println("Default constructor called");
    }

    // 2. Parameterized Constructor
    Car(String b, int y) {
        brand = b;
        year = y;
        System.out.println("Parameterized constructor called");
    }

    void display() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}

public class J2_Constructor {
    public static void main(String[] args) {
        Car car1 = new Car();                       // Using Default Constructor
        car1.display();                             // Output: Brand: Unknown, Year: 0

        Car car2 = new Car("Toyota", 2020);         // Using Parameterized Constructor
        car2.display();                             // Output: Brand: Toyota, Year: 2020
    }
}

 */























/*
============================================================
        Constructor Access Specifiers
============================================================

✔ Constructors can have any valid access modifier.  
✔ Access modifier controls **where the constructor can be called** to create objects.  
✔ If no constructor is defined, compiler provides a **default public constructor** (only if no other constructor exists).  
✔ Private constructors are often used in:
   - Singleton design pattern (restricts to one object)
   - Utility/helper classes to prevent instantiation

✔ protected constructors are useful in inheritance hierarchies when:
   - You want subclasses to call the constructor
   - But restrict outside package classes from direct instantiation

✔ default (package-private) constructor:
   - Used when you want classes within the same package to create objects
   - But prevent usage from other packages

✔ Constructors cannot be abstract, static, final, or synchronized.

Shows:
✔ public constructor – accessible everywhere
✔ protected constructor – accessible in same package & subclasses
✔ default constructor – accessible only within same package
✔ private constructor – accessible only within the class
============================================================
*/


/* 
class AccessExample {

    // 1. Public Constructor
    public AccessExample(String msg) {
        System.out.println("Public Constructor called: " + msg);
    }

    // 2. Protected Constructor
    protected AccessExample(int num) {
        System.out.println("Protected Constructor called: " + num);
    }

    // 3. Default (Package-Private) Constructor
    AccessExample(double val) {
        System.out.println("Default Constructor called: " + val);
    }

    // 4. Private Constructor
    private AccessExample() {
        System.out.println("Private Constructor called");
    }

    // Static method to demonstrate private constructor usage (singleton-style)
    public static AccessExample createInstance() {
        return new AccessExample(); // allowed here as it's within the same class
    }
}

public class J2_Constructor {
    public static void main(String[] args) {
        AccessExample obj1 = new AccessExample("Hello");   // public – accessible everywhere
        AccessExample obj2 = new AccessExample(10);        // protected – accessible (same package)
        AccessExample obj3 = new AccessExample(3.14);      // default – accessible (same package)
        // AccessExample obj4 = new AccessExample();      //  private – cannot be accessed here

        AccessExample obj4 = AccessExample.createInstance(); // private constructor called via method
    }
}
 */
























// - super() is used for parent constructor call.  
// - this() is used for calling another constructor in same class.  
// - Only one constructor call (this() or super()) is allowed as the first statement in a constructor.







/*
============================================================
                    super() Keyword in Java
============================================================

Purpose:
✔ Used to call the **parent class constructor** from a subclass constructor.
✔ Initializes parent class members before executing subclass constructor body.

Key Points:
✔ Syntax: super(); or super(parameters);
✔ Must be the **first statement** in the subclass constructor.
✔ If not explicitly called, Java automatically inserts a **default super()** call (only if parent has a no-arg constructor).
✔ Cannot be used after any other statement in constructor.
✔ Ensures parent class fields are initialized first.
✔ If parent class does **not have a default constructor** and super() is not called explicitly with parameters, compilation error occurs.
✔ Can only be used inside a constructor to call parent constructor.

Additional Usage:
✔ `super` (without parentheses) can be used to access **parent class methods or variables** when overridden in subclass.
✔ Helps in method overriding to access the overridden method of parent class using super.methodName().

============================================================
*/




/* 
class Animal {
    String type;

    // Parent class constructor
    Animal(String t) {
        type = t;
        System.out.println("Animal constructor called, Type: " + type);
    }
}

class Dog extends Animal {
    String breed;

    // Subclass constructor using super()
    Dog(String t, String b) {
        super(t);                      // calls Animal(String t) constructor first
        breed = b;                     // initializes subclass field
        System.out.println("Dog constructor called, Breed: " + breed);
    }
}

public class J2_Constructor {
    public static void main(String[] args) {
        Dog d = new Dog("Mammal", "German Shepherd");

        // Output:
        // Animal constructor called, Type: Mammal
        // Dog constructor called, Breed: German Shepherd
    }
}
 */
















/*
============================================================
                    this() Keyword in Java
============================================================

Purpose:
✔ Used to call **another constructor in the same class**.
✔ Helps in **constructor chaining** to avoid code duplication.

Key Points:
✔ Syntax: this(); or this(parameters);
✔ Must be the **first statement** in the constructor.
✔ Cannot be used after any other statement in constructor.
✔ Only one constructor call (this() or super()) is allowed as the first statement.
✔ Useful when multiple constructors share common initialization code.
✔ this() improves code reusability and maintainability by centralizing initialization logic.

============================================================
*/


/* 
class Student {
    String name;
    int age;

    // 1. Default Constructor
    Student() {
        this("Unknown", 0);                  // calls parameterized constructor with default values
        System.out.println("Default Constructor called");
    }

    // 2. Parameterized Constructor
    Student(String n, int a) {
        name = n;
        age = a;
        System.out.println("Parameterized Constructor called");
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class J2_Constructor {
    public static void main(String[] args) {
        Student s1 = new Student();                // calls Default Constructor
        s1.display();                              // Output: Name: Unknown, Age: 0

        Student s2 = new Student("Rahul", 20);     // calls Parameterized Constructor
        s2.display();                              // Output: Name: Rahul, Age: 20
    }
}
 */















/*
============================================================
                    final Keyword in Java
============================================================

Purpose:
✔ Used to declare **constants** or variables whose value cannot be changed once assigned.
✔ Ensures immutability for variables, preventing accidental modification.

Key Points:
✔ Syntax: final dataType variableName = value;
✔ A final variable **must be initialized** at the time of declaration or within the constructor.
✔ If not initialized at declaration, it is called a **blank final variable** and must be initialized in every constructor.
✔ Ensures blank final variables always have a value before use.
✔ Once assigned, the value of a final variable cannot be changed.
✔ Useful for defining constants, immutable fields, or enforcing mandatory initialization.
✔ Helps in creating immutable class designs.
✔ Can also be used with methods and classes.

Types:
✔ final variable: value cannot be changed once assigned.  
✔ final method: cannot be overridden in subclasses.  
✔ final class: cannot be inherited.

Additional Notes:
✔ When used with methods, prevents overriding and ensures implementation cannot be changed by subclasses.  
✔ When used with classes, prevents inheritance to protect the class design from extension.

============================================================
*/


/* 
class Student {
    final String collegeName;       // blank final variable
    String name;
    int age;

    // Constructor to initialize final variable
    Student(String n, int a) {
        collegeName = "ABC College";   // final variable initialized
        name = n;
        age = a;
        System.out.println("Parameterized Constructor called");
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", College: " + collegeName);
    }
}

public class J2_Constructor {
    public static void main(String[] args) {
        Student s1 = new Student("Rahul", 20);    // calls Parameterized Constructor
        s1.display();                             // Output: Name: Rahul, Age: 20, College: ABC College

        // s1.collegeName = "XYZ College";       // Error: cannot assign a value to final variable
    }
}
 */




























