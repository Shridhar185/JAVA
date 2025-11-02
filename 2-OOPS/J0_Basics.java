/*

============================================================
                   Java OOP Notes
============================================================

About OOP in Java

- Object-Oriented Programming (OOP) in Java is a programming approach that uses classes and objects to structure and organize code.
- Java is a pure object-oriented language (except for primitive types), strongly following OOP principles.
- Uses a bottom-up approach, focusing on creating reusable objects that represent real-world things.
- Organizes code by combining data (fields) and behavior (methods) into objects.
- Allows multiple developers to work on different classes or objects simultaneously.
- Supports Encapsulation to protect data from outside interference and misuse.
- Uses Inheritance to acquire properties and behavior from existing classes.
- Uses Polymorphism to perform a single action in different ways (method overloading and overriding).
- Supports Abstraction to hide unnecessary details and show only essential features.
- Breaks complex problems into smaller, manageable classes and objects.
- Java OOP allows interfaces and abstract classes to define common behaviors without implementation details.
- Java enforces OOP principles strictly to improve security, scalability, and maintainability.

Advantages of OOP in Java

- Code Reusability: Using inheritance and interfaces, common code is reused, saving development time and effort.
- Modularity: Programs are divided into classes and objects, making them easier to manage.
- Maintenance: Easier to maintain and update due to modular design.
- Scalability: Helps manage and scale large, complex projects effectively.
- Flexibility: Easier to add new features without affecting existing code.
- Security: Encapsulation hides internal data details, improving data security.
- Real-world modeling: Makes software design intuitive by modeling real-world entities.
- Testing & Debugging: Easier by isolating functionality into classes.
- Improved productivity: Cleaner structure allows faster development by teams.

Disadvantages of OOP in Java

- Learning curve: Difficult for beginners due to abstract concepts like inheritance, polymorphism, and abstraction.
- Performance: May increase memory usage and reduce performance compared to procedural programming due to object creation overhead.
- Complexity: Designing a proper class structure requires time and planning.
- Overhead: Extra lines of code for defining classes, getters/setters, etc., compared to procedural programs.
- Overuse: Excessive inheritance or misuse of OOP features can lead to complex, tightly coupled code.
- Not universal: Some simple problems may not require an object-oriented approach, leading to unnecessary complexity.
- Debugging: Can be more difficult due to multiple object interactions and dynamic binding.

============================================================
              Java OOP – Four Pillars Summary
============================================================

1. Encapsulation: Binding data (variables) and methods into a single unit (class) and restricting access to some components using access modifiers (private, protected, public).
2. Inheritance: One class (subclass) acquires properties and behavior of another class (superclass) using 'extends' keyword. Supports code reuse and hierarchical classification.
3. Polymorphism: Ability of an object to take many forms. Achieved via:
   - Method Overloading (compile-time polymorphism)
   - Method Overriding (runtime polymorphism)
4. Abstraction: Hiding internal implementation details and showing only necessary features. Achieved using abstract classes and interfaces in Java.



Special Points (Java-specific)

- In Java, class definitions do not end with a semicolon unlike C++.
- To define a method outside the main method but inside the class, declare it as a normal method; Java does not use the scope resolution operator (::) like C++.
- The 'main' method is the entry point for execution in Java programs.
- Java supports method overloading within classes but does not support defining functions entirely outside class definitions.
- Java uses garbage collection for memory management instead of destructors.
- Java does not support multiple inheritance with classes to avoid ambiguity but supports it through interfaces.
- Constructors in Java are not inherited by subclasses.
- Abstract classes cannot be instantiated directly; they must be subclassed.
- Final classes cannot be extended (inherited) by other classes.
- Static methods cannot directly access non-static (instance) variables or methods.
- Primitive data types are not objects but can be converted to objects using wrapper classes (e.g. int -> Integer).
- All classes in Java implicitly inherit from the Object class as the root of the class hierarchy.
- Anonymous classes can be created for quick one-time implementation of interfaces or subclasses.



============================================================
*/

