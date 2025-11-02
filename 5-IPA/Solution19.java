/*
Problem Statement:

Create a class `Phone` with the following private attributes:
- phoneId: int
- os: String
- brand: String
- price: int

Tasks for Phone class:
1. All attributes must be declared as private.
2. Provide public getters and setters for each attribute.
3. Create a parameterized constructor to initialize all fields in the order:
   phoneId, os, brand, price.

Create another class named `Solution` with a `main` method.

In the `Solution` class, implement the following two static methods:

1. findPriceForGivenBrand(Phone[] phones, String brand):
   - This method accepts an array of Phone objects and a string `brand`.
   - It calculates and returns the **sum of the `price`** for all phones with the given brand (case-insensitive).
   - If no such phone exists, return 0.

2. getPhoneIdBasedOnOs(Phone[] phones, String os):
   - This method accepts an array of Phone objects and a string `os`.
   - It returns the **Phone object** whose `os` matches the input (case-insensitive) and whose `price` is **greater than or equal to 50000**.
   - If no such object is found, return null.

Main Method Instructions:
- Use Scanner to read inputs for **four Phone objects** (attributes in the order: phoneId, os, brand, price).
- Then read one string for `brand` and one for `os`.
- Call `findPriceForGivenBrand()`:
   - If return value > 0, print the sum.
   - Else, print: "The given Brand is not available".
- Call `getPhoneIdBasedOnOs()`:
   - If the returned Phone object is not null, print the `phoneId`.
   - Else, print: "No phones are available with specified os and price range".

Constraints:
- No two phone objects have the same `os` value.
- All `price` values are greater than 0.
- All string comparisons must be **case-insensitive**.

Sample Input:
---------------
111
iOS
Apple
30000
222
android
Samsung
50000
333
Symbian
HTC
12000
444
Paranoid
HTC
89000
Blackberry
aNdRoid

Sample Output:
---------------
The given Brand is not available
222
*/
