/*
Problem Statement:

Create a class `Movie` with the following private attributes:
- movieName: String
- company: String
- genre: String
- budget: int

Tasks for Movie class:
1. Define all attributes as private.
2. Provide public getters and setters for all attributes.
3. Create a parameterized constructor that initializes all fields in the order mentioned above.

Create another class named `Solution` with a `main` method.

In the `Solution` class, implement the following static method:

1. getMovieByGenre(Movie[] movies, String searchGenre):
   - This method accepts an array of Movie objects and a string `searchGenre`.
   - It returns a new array of Movie objects where the `genre` (case-insensitive) matches `searchGenre`.
   - If no such movie is found, return an empty array.

Main Method Instructions:
- Use Scanner to read input for **four Movie objects** (attributes in order: movieName, company, genre, budget).
- Then read a string for `searchGenre`.
- Call `getMovieByGenre()` with the above inputs.
- Iterate through the returned array:
   - For each movie:
     - If `budget > 80000000`, print: `"High Budget Movie"`
     - Else, print: `"Low Budget Movie"`

Note:
- All string matching for genre must be **case-insensitive**.
- Print one line per movie in the result.

Sample Input:
---------------
aaa
Marvel
Action
250000000
bbb
Marvel
Comedy
25000000
ccc
Marvel
Comedy
2000000
ddd
Marvel
Action
300000000
Action

Sample Output:
---------------
High Budget Movie
High Budget Movie
*/
