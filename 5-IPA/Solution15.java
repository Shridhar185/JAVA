/*
Problem Statement:

Create a class `Player` with the following private attributes:
- playerId: int
- skill: String
- level: String
- points: int

Tasks for Player class:
1. All attributes must be private.
2. Implement public getters and setters for each attribute.
3. Create a parameterized constructor that initializes all the attributes in the above sequence.

Create another class `Solution` with a `main` method.

In the `Solution` class, implement the following two static methods:

1. findPointsForGivenSkill(Player[] players, String skill):
   - This method accepts an array of Player objects and a skill string.
   - It returns the **sum of the `points`** for all players whose `skill` matches the given skill.
   - Skill matching should be case-insensitive.
   - If no player has the given skill, return 0.

2. getPlayerBasedOnLevel(Player[] players, String level, String skill):
   - This method takes an array of Player objects, a level string, and a skill string.
   - It returns the Player object whose:
     a. skill matches the input skill,
     b. level matches the input level,
     c. points are greater than or equal to 20.
   - All string comparisons must be case-insensitive.
   - If no such player is found, return null.

Main Method Instructions:
- Use `Scanner` to read input for **four Player objects** (in the attribute order: playerId, skill, level, points).
- Read two additional strings: `skill` and `level`.
- Call `findPointsForGivenSkill()`:
   - If the return value is greater than 0, print the sum.
   - Else, print: "The given Skill is not available".
- Call `getPlayerBasedOnLevel()`:
   - If a valid Player object is returned, print the `playerId`.
   - Else, print: "No player is available with specified level, skill and eligibility points".

Constraints:
- All players have points > 0.
- No two players will have the same combination of skill and level.
- All comparisons are **case-insensitive**.

Sample Input:
--------------
101
Cricket
Basic
20
102
Cricket
Intermediate
25
111
Football
Intermediate
50
113
BaseBall
Advanced
100
Cricket
Intermediate

Sample Output:
---------------
45
102
*/


