/*
Problem:

Create a class NavalVessel with the following attributes:
- vesselId (int)
- vesselName (String)
- noOfVoyagesPlanned (int)
- noOfVoyagesCompleted (int)
- purpose (String)
- classification (String) → This is not passed via constructor but derived and set later

Tasks:

1. Write getters, setters, and a parameterized constructor in the following sequence (excluding classification):
   NavalVessel(int vesselId, String vesselName, int noOfVoyagesPlanned, int noOfVoyagesCompleted, String purpose)

2. Create a class Solution with main method.

Implement two static methods in Solution:

➤ findAvgVoyagesByPct:
- Input: array of NavalVessel objects, int percentage
- Output: int (average of noOfVoyagesCompleted)
- Description:
  - Calculate completion percentage of each vessel as:
    (noOfVoyagesCompleted * 100) / noOfVoyagesPlanned
  - If this calculated percentage is greater than or equal to the input percentage,
    include it in average calculation.
  - If no vessel matches the condition, return 0.

➤ findVesselByGrade:
- Input: array of NavalVessel objects, String purpose
- Output: NavalVessel object or null
- Description:
  - Find the vessel whose purpose matches the given purpose (case-sensitive).
  - Calculate its completion percentage as:
    (noOfVoyagesCompleted * 100) / noOfVoyagesPlanned
  - Based on the percentage, assign classification:
      - 100%     → "Star"
      - 80-99%   → "Leader"
      - 55-79%   → "Inspirer"
      - below 55% → "Striver"
  - Set classification and return the vessel.
  - If no matching purpose found, return null.
    Print: "No Naval Vessel is available with the specified purpose"

Input:
- Read data for 4 NavalVessel objects (vesselId, vesselName, noOfVoyagesPlanned, noOfVoyagesCompleted, purpose)
- Read one int value (percentage threshold)
- Read one String value (purpose to search)

Sample Input:
111
Rojer
100
100
Passenger
222
Kalam
200
100
Goods
333
Yashwin
400
300
Army
444
Thanishwini
500
500
Welfare
75
Army

Sample Output:
300
Yashwin%Inspirer
*/




















