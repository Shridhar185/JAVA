/* 
Write main method in Solution class.

In the main method, read a String value and print the count of lower case characters present in the input String value. 
If no lower case characters are present in the String value then it should print "No lower case characters present" as a String.

Sample input1: XpLore
Output: 4

Sample input2: XPLORE
Output: No lower case characters present 

*/



/* 
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        System.out.println("Enter a String: ");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int count = 0;

        for (char c : input.toCharArray()) {
            if (Character.isLowerCase(c)) {
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No lower case characters present");
        } else {
            System.out.println(count);
        }
        sc.close();
    }
}
 */
























/*

Question:

Create a class Headsets with below attributes:
- headsetName: String
- brand: String
- price: int
- available: boolean
The above attributes should be private.
Write getters, setters, and a parameterized constructor as required.


Create class Solution with main method.
Implement two static methods in Solution class:

1. findTotalPriceForGivenBrand
- This method will take an array of Headsets objects and a brand (String parameter) as input.
- It will return the total price of Headsets from the array for the given brand.
- If no Headsets with the given brand are present in the array, then the method should return 0.

2. findAvailableHeadsetWithSecondMinPrice
- This method will take an array of Headsets objects as input.
- It will return the available Headsets object with the second lowest price from the given array.
- If no Headsets with the above condition is present (i.e. less than two available headsets), then the method should return null.

Note:
- No two Headsets will have the same price.
- All searches should be case insensitive.


The above mentioned static methods should be called from the main method.

For findTotalPriceForGivenBrand method:
- Print the returned total price as it is if the returned value is greater than 0.
- Else print "No Headsets available with the given brand".

Eg:
4500
where 4500 is the total Headsets price.

---

For findAvailableHeadsetWithSecondMinPrice method:
- Print the headsetName and price from the returned Headsets object if the returned value is not null.
- If the returned value is null then print "No Headsets available".

Eg:
Logitech Wired
1500

where Logitech Wired is the headsetName and 1500 is the price.

---

Before calling these static methods in main, use Scanner object to read the values of four Headsets objects referring attributes in the above mentioned attribute sequence.
Next, read the value of String parameter for capturing brand.

---

Sample Input 1:

boAt BassHeads
boAt
1220
false
Over Ear Wired
boAt
1549
false
In Ear with Mic
JBL
450
false
Buds 2 Neo
RealMe
500
false

boAt

Sample Output 1:
2769
No Headsets available

---

Sample Input 2:

boAt BassHeads
boAt
1220
true
Over Ear Wired
boAt
549
true
In Ear with Mic
JBL
450
true
Buds 2 Neo
RealMe
500
true

boAt

Sample Output 2:
1769
Buds 2 Neo
500

*/
















import java.util.Scanner;
class Headsets {
    private String headsetName;
    private String brand;
    private int price;
    private boolean available;
    public Headsets(String headsetName, String brand, int price, boolean available) {
        this.headsetName = headsetName;
        this.brand = brand;
        this.price = price;
        this.available = available;
    }
    // Getters
    public String getHeadsetName() {
        return headsetName;
    }
    public String getBrand() {
        return brand;
    }
    public int getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return available;
    }
    // Setters
    public void setHeadsetName(String headsetName) {
        this.headsetName = headsetName;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
}

public class Solution8 {

    public static int findTotalPriceForGivenBrand(Headsets[] headsets, String brandToSearch) {
        int totalPrice = 0;
        for (Headsets headset : headsets) {
            if (headset.getBrand().equalsIgnoreCase(brandToSearch)) {
                totalPrice += headset.getPrice();
            }
        }
        return totalPrice;
    }

    public static Headsets findAvailableHeadsetWithSecondMinPrice(Headsets[] headsets) {
        Headsets firstMin = null;
        Headsets secondMin = null;

        for (Headsets headset : headsets) {
            if (headset.isAvailable()) {
                if (firstMin == null || headset.getPrice() < firstMin.getPrice()) {
                    // Update secondMin before changing firstMin
                    secondMin = firstMin;
                    firstMin = headset;
                } 
                else if (secondMin == null || headset.getPrice() < secondMin.getPrice()) {
                    secondMin = headset;
                }
            }
        }

        return secondMin;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Headsets[] headsets = new Headsets[4];

        // Read input for 4 Headset objects
        for (int i = 0; i < headsets.length; i++) {
            String headsetName = sc.nextLine();
            String brand = sc.nextLine();
            int price = Integer.parseInt(sc.nextLine());
            boolean available = Boolean.parseBoolean(sc.nextLine());
            headsets[i] = new Headsets(headsetName, brand, price, available);
        }
        // Read the brand to search for
        String brandToSearch = sc.nextLine();

        // Call findTotalPriceForGivenBrand
        int totalPrice = findTotalPriceForGivenBrand(headsets, brandToSearch);
        if (totalPrice > 0) {
            System.out.println(totalPrice);
        } else {
            System.out.println("No Headsets available with the given brand");
        }

        // Call findAvailableHeadsetWithSecondMinPrice
        Headsets secondMinPriceHeadset = findAvailableHeadsetWithSecondMinPrice(headsets);
        if (secondMinPriceHeadset != null) {
            System.out.println(secondMinPriceHeadset.getHeadsetName());
            System.out.println(secondMinPriceHeadset.getPrice());
        } else {
            System.out.println("No Headsets available");
        }

        sc.close();
    }
}















