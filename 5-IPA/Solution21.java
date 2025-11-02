/*
Problem:

Create a class Student with the following attributes:
- rollNo (int)
- name (String)
- subject (String)
- grade (char)
- date (String) [Format: DD/MM/YYYY]

Tasks:
1. Make all attributes private.
2. Write public getters and setters for all attributes.
3. Provide a parameterized constructor with attributes in the given order.

Create another class called Solution with a main method.

Implement one static method in the Solution class:

➤ findStudentByGradeAndMonth:
   - Input: An array of Student objects, a character 'grade', and an integer 'month'.
   - Output: Return an array of Student objects who match the given grade **AND** the month extracted from the 'date' field.
     - The month is the MM part in DD/MM/YYYY.
     - Match the month by comparing it to the integer parameter (e.g., "03" == 3).
   - Return the matched students **sorted by rollNo in ascending order**.
   - If no student matches, return null.

Additional Notes:
- Use `sc.nextLine().charAt(0)` to read the `char` grade input.
- For checking month, convert int month to String using:
  `String.valueOf(month).length() == 1 ? "0" + month : String.valueOf(month);`
- If the result is not null, print:
   - Student name
   - Student subject
   - Total matched students (result array length)
- If result is null, print: `"No student found"`

=================================================================
Sample Input 1:
111
Arijit
Math
B
22/09/2023
101
Priyanka
English
A
30/03/2022
107
Shreosi
History
C
13/05/2022
105
Tatan
Physics
A
27/03/2022
A
3

Sample Output 1:
Priyanka  
English  
Tatan  
Physics  
2

=================================================================
Sample Input 2:
111
Sohel
Math
B
22/09/2022
101
Priyanka
English
A
30/03/2022
107
Gopa
History
C
12/05/2022
105
Kamal
Physics
A
27/03/2022
A
7

Sample Output 2:
No student found
*/
