/*
Problem Statement:

Create the class `Course` with the following private attributes:
- courseId: int
- courseName: String
- courseAdmin: String
- quiz: int
- handson: int

Tasks for Course class:
1. Define all attributes as private.
2. Implement getters and setters for all attributes.
3. Provide a parameterized constructor to initialize all fields in the order mentioned above.

Create another class named `CourseProgram` with a `main` method.

In `CourseProgram`, implement the following two static methods:

1. findAvgOfQuizByAdmin(Course[] courses, String admin):
   - This method takes an array of Course objects and a string representing the courseAdmin.
   - It calculates the average (as int) of the `quiz` attribute for courses with the given admin name.
   - If at least one such course exists, return the average.
   - If no such course exists, return 0.

2. sortCourseByHandsOn(Course[] courses, int handsonLimit):
   - This method takes an array of Course objects and an integer value `handsonLimit`.
   - It filters the courses whose `handson` is less than `handsonLimit` and returns them in ascending order of `handson`.
   - If no such course exists, return null.

Main Method Behavior:
- Call `findAvgOfQuizByAdmin()`:
    - If result is not 0, print the average.
    - If result is 0, print "No Course found."

- Call `sortCourseByHandsOn()`:
    - If result is not null, print each courseName from the resulting array.
    - If result is null, print "No Course found with mentioned attribute."


input1:
111
kubernetes
Nisha
40
10
321
cassandra
Roshini
30
15
457
Apache Spark
Nisha
30
12
987
site core
Tirth
50
20
Nisha
17

output1:
35
kubernetes
Apache Spark
cassandra

input2:
111
kubernetes
Nisha
40
10
321
cassandra
Roshini
30
15
457
Apache Spark
Nisha
30
12
987
site core
Tirth
50
20
Shubhamk
5

output 2:
No Course found
No Course found with mentioned attributes.
*/
