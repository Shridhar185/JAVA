/*
Problem Statement:

Create a class called `Employee` with the following private attributes:
- employeeld: int
- name: String
- branch: String
- rating: double
- companyTransport: boolean

Tasks for Employee class:
1. Define all attributes as private.
2. Implement getters and setters for all attributes.
3. Provide a parameterized constructor to initialize all fields in the order mentioned above.

Create another class named `MyClass` with a `main` method.

In `MyClass`, implement the following two static methods:

1. findCountOfEmployeesUsingCompTransport(Employee[] employees, String branch):
   - This method takes an array of Employee objects and a String parameter for branch.
   - It calculates and returns the count of Employees who are using company transport (`companyTransport == true`) in the specified branch.
   - If no such employee exists, return 0.

2. findEmployeeWithSecondHighestRating(Employee[] employees):
   - This method takes an array of Employee objects as input.
   - It returns the Employee object with the **second highest rating** among those who are **not using company transport** (`companyTransport == false`).
   - If all employees use company transport, return null.

Main Method Behavior:
- Use Scanner to take input for 4 Employee objects (5 inputs per employee: int, String, String, double, boolean).
- Then, read 1 string value for the branch name.
- Call `findCountOfEmployeesUsingCompTransport()`:
    - If the result > 0, print the result directly.
    - If the result == 0, print "No such Employees".
- Call `findEmployeeWithSecondHighestRating()`:
    - If the result is not null, print the `employeeld` and `name`.
    - If result is null, print "All Employees using company transport".

Note:
- Searches should be case-sensitive.
- Each Employee has a unique combination of `companyTransport` and `rating`.

Sample Input:
-------------
1001
Ashwa
IT
5
true
1002
Preeti
IT
4
true
1003
Uma
Admin
3
false
1004
Akash
Hardware
4.5
false
IT

Sample Output:
--------------
2
1003
Uma
*/
