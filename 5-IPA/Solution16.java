/*
Problem Statement:

Create a class `Medicine` with the following private attributes:
- MedicineName: String
- batch: String
- disease: String
- price: int

Tasks for Medicine class:
1. Define all attributes as private.
2. Implement public getters and setters for each attribute.
3. Create a parameterized constructor to initialize all fields in the specified order.

Create another class named `Solution` with a `main` method.

In the `Solution` class, implement the following static method:

1. getPriceByDisease(Medicine[] medicines, String disease):
   - This method accepts:
     a. An array of Medicine objects
     b. A string representing the disease name
   - It performs a case-insensitive match of the disease with the `disease` attribute of each Medicine.
   - For every matching Medicine, it collects the `price`.
   - The collected prices are sorted in ascending order and returned as an array of `Integer` objects.
   - If no medicines match the disease, return an empty array.

Main Method Instructions:
- Use Scanner to read inputs for **four Medicine objects** (in the sequence: MedicineName, batch, disease, price).
- Then read one string representing the disease to be searched.
- Call `getPriceByDisease()` method.
- Print each price in the resulting array on a new line.

Note:
- Matching of disease names should be **case-insensitive**.
- If no match is found, output should be blank (no output line).

Sample Input:
-------------
dolo650
FAC124W
fever
100
paracetamol
PAC545B
bodypain
150
almox
ALM747S
fever
200
aspirin
ASP849Q
flu
250
fever

Sample Output:
--------------
100
200
*/
