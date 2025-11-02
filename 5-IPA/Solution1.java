



/* 


Write the main method in the Solution class.

In the main method, read an integer value and print "TRUE" if it contains at least 3 odd digits. Else it should print "FALSE".

For example, if the value is 123456 and it contains 3 odd digits such as 1,3,5. So it should print "TRUE". 
The output should be in the format of sample output.

Sample Input 1:
123456

Output:
TRUE

Sample Input 2:
123

Output:
FALSE

 */









/* 

import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the integer value
        int number = sc.nextInt();

        // Convert the integer to a string to easily iterate through its digits
        String numberStr = String.valueOf(number);

        int oddDigitCount = 0;

        // Iterate through each character (digit) in the string
        for (int i = 0; i < numberStr.length(); i++) {
            char digitChar = numberStr.charAt(i);
            // Convert character digit to integer
            int digit = Character.getNumericValue(digitChar);

            // Check if the digit is odd
            if (digit % 2 != 0) {
                oddDigitCount++;
            }
        }

        // Check if the count of odd digits is at least 3
        if (oddDigitCount >= 3) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }

        sc.close();
    }
} */





























/*

Question:

Create a class Projector with below attributes:
- projectId: int
- projectName: String
- price: int (per unit)
- rating: int
- availableIn: String (Amazon, Flipkart, TataCliq)
The above attributes should be private.
Write getters, setters, and a parameterized constructor as required.


Create class Solution with main method.
Implement one static method in Solution class:
 
1. findMaximumPriceByRating
- This method will take an array of Projector objects and an int rating value as input.
- It will return the **maximum priced Projector object** among those with:
  - rating greater than the given rating
  - and available in **TataCliq** (case-insensitive).
- If no Projector with the above conditions is present in the array, then the method should return **null**.

Note:
- No two Projectors will have the same price.
- All searches should be case insensitive.


The above mentioned static method should be called from the main method.

For findMaximumPriceByRating method:
- The main method should print the **projectId** from the returned object if it is not null.
- Else it should print "No such Projector".

Eg:
1001
where 1001 is the projectId of the Projector with maximum price satisfying conditions.


Before calling these static methods in main, use Scanner object to read the values of **four Projector objects** referring attributes in the above mentioned sequence.
Next, read the value of one int parameter for capturing rating value.

---

Sample Input 1:

1001
Epson
30000
5
TataCliq
1002
BenQ
40000
4
Amazon
1003
Sony
80000
5
TataCliq
1004
Optomo
7000
3
Flipkart
3

Sample Output 1:
1003

---

Sample Input 2:

1001
Epson
30000
5
Flipkart
1002
BenQ
40000
4
Amazon
1003
Sony
80000
5
TataCliq
1004
Optomo
7000
3
Flipkart
5

Sample Output 2:
No such Projector

*/



















import java.util.Scanner;

class Projector {
    private int projectId;
    private String projectName;
    private int price;
    private int rating;
    private String availableIn;

    public Projector(int projectId, String projectName, int price, int rating, String availableIn) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.price = price;
        this.rating = rating;
        this.availableIn = availableIn;
    }

    // Getters
    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public int getPrice() {
        return price;
    }

    public int getRating() {
        return rating;
    }

    public String getAvailableIn() {
        return availableIn;
    }

    // Setters (not required for this problem, but included for completeness)
    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setAvailableIn(String availableIn) {
        this.availableIn = availableIn;
    }
}

public class Solution1 {

    public static Projector findMaximumPriceByRating(Projector[] projectors, int requiredRating) {
        Projector maxProjector = null;

        for (Projector projector : projectors) {
            if (projector.getRating() > requiredRating && projector.getAvailableIn().equalsIgnoreCase("TataCliq")) {
                if (maxProjector == null || projector.getPrice() > maxProjector.getPrice()) {
                    maxProjector = projector;
                }
            }
        }

        return maxProjector;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Projector[] projectors = new Projector[4];

        // Read input for 4 Projector objects
        for (int i = 0; i < projectors.length; i++) {
            int projectId = Integer.parseInt(sc.nextLine());
            String projectName = sc.nextLine();
            int price = Integer.parseInt(sc.nextLine());
            int rating = Integer.parseInt(sc.nextLine());
            String availableIn = sc.nextLine();
            projectors[i] = new Projector(projectId, projectName, price, rating, availableIn);
        }

        // Read the required rating value
        int requiredRating = Integer.parseInt(sc.nextLine());

        // Call findMaximumPriceByRating
        Projector resultProjector = findMaximumPriceByRating(projectors, requiredRating);

        if (resultProjector != null) {
            System.out.println(resultProjector.getProjectId());
        } else {
            System.out.println("No such Projector");
        }

        sc.close();
    }
}





