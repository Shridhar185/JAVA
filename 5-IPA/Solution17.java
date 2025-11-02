/*
Problem Statement:

Create a class `AutonomousCar` with the following private attributes:
- carId: int
- brand: String
- noOfTestsConducted: int
- noOfTestsPassed: int
- environment: String
- grade: String (Note: grade is not passed in the constructor, but is set later in logic)

Tasks for AutonomousCar class:
1. All attributes must be private.
2. Provide public getters and setters for all attributes.
3. Define a parameterized constructor (in the order: carId, brand, noOfTestsConducted, noOfTestsPassed, environment)
   – Do not include grade in the constructor.

Create another class named `Solution` with a `main` method.

In the `Solution` class, implement the following two static methods:

1. findTestPassedByEnv(AutonomousCar[] cars, String environment):
   - This method receives an array of AutonomousCar objects and a string for environment.
   - It returns the **sum of the noOfTestsPassed** for all cars with the given environment (case-sensitive).
   - If no such car exists, return 0.

2. updateCarGrade(AutonomousCar[] cars, String brand):
   - This method takes an array of AutonomousCar objects and a brand string.
   - It returns the AutonomousCar object matching the brand (case-sensitive).
   - It calculates the **rating** as:  
     rating = (noOfTestsPassed * 100) / noOfTestsConducted
   - Based on rating:
     - If rating >= 80 → grade = "A1"
     - Else → grade = "B2"
   - Grade should be set using a setter before returning the object.
   - If no such car is found, return null.

Main Method Instructions:
- Use Scanner to read input for 4 AutonomousCar objects (fields in order: carId, brand, noOfTestsConducted, noOfTestsPassed, environment)
- Read two more inputs: one for environment (to be used in `findTestPassedByEnv`) and one for brand (to be used in `updateCarGrade`)
- Call and handle results from both static methods as follows:

Output Rules:
-------------
For `findTestPassedByEnv`:
- If result > 0 → print result
- If result == 0 → print: "There are no tests passed in this particular environment"

For `updateCarGrade`:
- If result is not null → print: brand::grade (e.g., Tesla::A1)
- If result is null → print: "No Car is available with the specified brand"

Sample Input:
-------------
100
Tesla
1000
500
Hills
200
Ford
2000
1500
Desert
300
Royce
3000
1700
Hills
400
Mercedez
1000
400
Desert
Desert
Mercedez

Sample Output:
--------------
1900
Mercedez::B2
*/
