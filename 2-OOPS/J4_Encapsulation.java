/*
Encapsulation

Definition:
- Encapsulation is the concept of wrapping data (variables) and code (methods) together into a single unit called a class.
- It binds data and methods that operate on the data, and keeps both safe from outside interference and misuse.

Purpose:
• Data hiding: Protects internal data by declaring variables as private, preventing direct access from outside the class.
• Control access: Access and modification of data are only allowed via public methods (getters and setters).
• Improves maintainability: Internal implementation of a class can change without affecting external code using that class.
• Increases security: Sensitive data is shielded from unauthorized access or modification.
• Flexibility: Validation logic can be included within setters to ensure proper data assignment (e.g., age > 0).
• Abstraction support: Encapsulation is a way to implement abstraction by exposing only required functionality and hiding internal details.
• Code reusability: Once encapsulated, the class can be reused safely without worrying about its internal data being misused.

How is encapsulation achieved in Java?
- By declaring class variables as private.
- By providing public getter and setter methods to access and update private variables.

Advantages:
• Prevents unauthorized access and modification of data.
• Enhances code modularity and readability.
• Makes debugging and maintenance easier due to controlled access.


*/



class Person {
    // Private data members (data hiding)
    private String name;
    private int age;

    // Setter for name
    public void setName(String n) {
        name = n;
    }
 
    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for age with validation
    public void setAge(int a) {
        if (a > 0) {
            age = a;
        } else {
            System.out.println("Invalid age");
        }
    }

    // Getter for age
    public int getAge() {
        return age;
    }
}

public class J4_Encapsulation {
    public static void main(String[] args) {
        Person p = new Person();     // create object of Person
        p.setName("Shridhar");       // set name using setter
        p.setAge(25);                // set age using setter with validation

        System.out.println("Name: " + p.getName());  // get name using getter
        System.out.println("Age: " + p.getAge());    // get age using getter
    }
}
