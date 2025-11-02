/*
============================================================
                      Inheritance in Java
============================================================

Inheritance:

Inheritance is an OOP concept where one class (called the child or subclass) inherits properties and behaviors (fields and methods) from another class (called the parent or superclass).

Key Points about Inheritance:

• Code Reusability: Inheritance promotes reuse of existing code, reducing duplication.  
• "Is-a" Relationship: Represents a relationship like Dog is an Animal.  
• Access Control: public and protected members are inherited in the subclass; private members are not directly accessible but can be accessed via getters/setters.  
• Base Class Constructor is called before Subclass Constructor.  
• Java does not have destructors; garbage collection handles object destruction.  
• Method Overriding is possible with inheritance to provide specific implementation in subclass.  
• Inheritance enables runtime polymorphism (method overriding with dynamic binding).  
• Multiple inheritance is **not supported with classes** in Java but can be achieved using interfaces.  
• Helps create a logical class hierarchy reflecting real-world relationships.  
• The `super` keyword is used to call parent class constructors and methods.
• **Multiple inheritance with classes is not allowed** to avoid ambiguity (Diamond problem).  


============================================================

Types of Inheritance in Java:

1. Single Inheritance: A class inherits from only one superclass.  
2. Multilevel Inheritance: A class is derived from a class which is also derived from another class.  
3. Hierarchical Inheritance: Multiple classes inherit from a single superclass.  
(Note: Multiple inheritance with classes is **not supported** directly in Java; hybrid inheritance is achieved via interfaces.)

============================================================
*/


/* 

// Base class
class A {
    void showA() {
        System.out.println("Class A method");
    }
}

// Single Inheritance: B inherits from A
class B extends A {
    void showB() {
        System.out.println("Class B method (Single Inheritance)");
    }
}

// Multilevel Inheritance: C inherits from B, which inherits from A
class C extends B {
    void showC() {
        System.out.println("Class C method (Multilevel Inheritance)");
    }
}

// Hierarchical Inheritance: D and E both inherit from A
class D extends A {
    void showD() {
        System.out.println("Class D method (Hierarchical Inheritance)");
    }
}

class E extends A {
    void showE() {
        System.out.println("Class E method (Hierarchical Inheritance)");
    }
}

public class J3_Inheritance {
    public static void main(String[] args) {

        // Single Inheritance
        B objB = new B();
        objB.showA();  // inherited from A
        objB.showB();

        // Multilevel Inheritance
        C objC = new C();
        objC.showA();  // inherited from A
        objC.showB();  // inherited from B
        objC.showC();

        // Hierarchical Inheritance
        D objD = new D();
        objD.showA();  // inherited from A
        objD.showD();

        E objE = new E();
        objE.showA();  // inherited from A
        objE.showE();
    }
}
 */























/*
============================================================
Constructor Execution Order:

✔ In inheritance, **parent class constructor is called first** before child class constructor.  
✔ Java has no destructors; garbage collection destroys objects when unreferenced.  
✔ Finalize method was used earlier like destructor but is deprecated.


// Output:
// Parent Constructor
// Child Constructor
============================================================
*/



/* 
class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child Constructor");
    }
}

public class J3_Inheritance {
    public static void main(String[] args) {
        Child c = new Child();
    }
}
 */
































/*
============================================================
                Method Overriding in Java
============================================================

Purpose:
✔ Allows a subclass to provide a specific implementation for a method already defined in its superclass.

Key Points:
✔ Method name, return type, and parameters must be the same as in the parent class.
✔ Access modifier cannot be more restrictive than the overridden method.
✔ Only inherited methods can be overridden (not static, final, or private methods).
✔ Use `@Override` annotation to indicate overriding.
✔ Enables runtime polymorphism (dynamic method dispatch).

============================================================
Example:
class Parent {
    void show() { System.out.println("Parent show"); }
}

class Child extends Parent {
    @Override
    void show() { System.out.println("Child show"); }
}
============================================================
*/


/*
============================================================
                The super Keyword Usage
============================================================

Purpose:
✔ Used to refer to the immediate parent class object.

Key Points:
✔ super(); calls parent class constructor.
✔ super.variable; accesses parent class variable hidden by subclass variable.
✔ super.method(); calls parent class method overridden in subclass.

============================================================
*/


/*
============================================================
           Object Class and Inheritance in Java
============================================================

Key Points:
✔ All classes in Java implicitly inherit from `java.lang.Object`.
✔ Common methods from Object class:
   - toString(): returns string representation of object.
   - equals(Object o): checks equality.
   - hashCode(): returns hash value of object.
   - clone(): creates and returns copy of object (Cloneable interface needed).
   - finalize(): called by garbage collector before object is destroyed (deprecated).

============================================================
*/


/*
============================================================
          Abstract Classes and Inheritance in Java
============================================================

Key Points:
✔ Abstract class cannot be instantiated.
✔ Can have abstract and non-abstract methods.
✔ Subclasses must implement all abstract methods or remain abstract themselves.
✔ Used to provide partial implementation and enforce method implementation in subclasses.

============================================================
*/


/*
============================================================
         Interfaces and Inheritance (Multiple Inheritance)
============================================================

Key Points:
✔ Java uses interfaces to achieve multiple inheritance.
✔ A class can implement multiple interfaces.
✔ All methods in interface are abstract by default (Java 8 onwards allows default/static methods).
✔ Interface provides a contract to implement methods.

============================================================
*/


/*
============================================================
             Final Keyword and Inheritance in Java
============================================================

Key Points:
✔ final class: cannot be inherited.
✔ final method: cannot be overridden in subclass.
✔ final variable: value cannot be changed once assigned.

============================================================
*/


/*
============================================================
           Polymorphism via Inheritance in Java
============================================================

Key Points:
✔ Compile-time polymorphism: method overloading.
✔ Runtime polymorphism: method overriding.
✔ Upcasting: reference of parent class refers to subclass object.
✔ Downcasting: typecasting parent reference back to subclass type (unsafe without instanceof check).

============================================================
*/


/*
============================================================
            Dynamic Method Dispatch in Java
============================================================

Key Points:
✔ Process where overridden method is called based on object type at runtime.
✔ Enables runtime polymorphism.
✔ Parent class reference calls overridden method of subclass at runtime.

============================================================
Example:
Parent p = new Child();
p.show(); // Calls Child's overridden show() method
============================================================
*/


/*
============================================================
       Access Modifiers Effect on Inheritance in Java
============================================================

Key Points:
✔ private: not accessible in subclass.
✔ protected: accessible within same package and in subclass (even if subclass is outside package).
✔ public: accessible everywhere.
✔ default (no modifier): accessible only within same package.

============================================================
*/


/*
============================================================
        Constructors and Inheritance in Java
============================================================

Key Points:
✔ Parent class constructor is called first before subclass constructor.
✔ `super()` is used to call parent constructor explicitly.
✔ If not called explicitly, Java inserts a default super() call (only if parent has a no-arg constructor).
✔ Constructors are not inherited but can be called via super().

============================================================
*/


/*
============================================================
          Diamond Problem (Multiple Inheritance Issue)
============================================================

Key Points:
✔ Occurs when a class inherits from two classes having a common parent, leading to ambiguity.
✔ Java avoids diamond problem by not supporting multiple inheritance with classes.
✔ Interfaces solve it by allowing multiple inheritance of type, and ambiguity is resolved by overriding methods.

============================================================
*/


/*
============================================================
                 Shadowing / Hiding in Java
============================================================

Key Points:
✔ When subclass defines a variable with same name as parent class variable, it hides (shadows) the parent variable.
✔ Access parent variable using `super.variableName`.

============================================================
*/

