/*

Problem:
The problem requires you to create two classes: Inventory and Solution.

1. Inventory Class:

Attributes (Private):
- inventoryId (String)
- maximumQuantity (int)
- currentQuantity (int)
- threshold (int)

Methods:
- Required getters and setters for all attributes.
- A parameterized constructor to initialize all attributes.

2. Solution Class:

Main Method:
- Needs to read input using a Scanner object.
- Read values for four Inventory objects. The order of attributes for input will be inventoryId, maximumQuantity, currentQuantity, threshold.
- Read an int parameter for limit.
- Call the static method (replenish) with the appropriate arguments.
- Print the results as specified in the output format.

Static Method:

replenish(Inventory[] inventories, int limit):
- Takes an array of Inventory objects and an int limit as input.
- Returns an array of Inventory objects where the threshold attribute is less than or equal to the limit parameter passed.

Output Requirements:
- In the main method, for each Inventory object returned by replenish:
  - Print inventoryId followed by Filling status.
  - Filling status rules:
    - If threshold >= 75 ➔ print "Critical Filling"
    - If threshold is between 50 to 74 ➔ print "Moderate Filling"
    - If threshold < 50 ➔ print "Non-Critical Filling"

Sample Input:
1
100
50
40
2
100
50
50
3
100
40
45
4
100
80
25
45

Sample Output:
1 Non-Critical Filling
3 Non-Critical Filling
4 Non-Critical Filling

*/


















import java.util.*;

class Inventory {
    private String inventoryId;
    private int maximumQuantity;
    private int currentQuantity;
    private int threshold;

    // Parameterized constructor
    public Inventory(String inventoryId, int maximumQuantity, int currentQuantity, int threshold) {
        this.inventoryId = inventoryId;
        this.maximumQuantity = maximumQuantity;
        this.currentQuantity = currentQuantity;
        this.threshold = threshold;
    }

    // Getters
    public String getInventoryId() {
        return inventoryId;
    }

    public int getMaximumQuantity() {
        return maximumQuantity;
    }

    public int getCurrentQuantity() {
        return currentQuantity;
    }

    public int getThreshold() {
        return threshold;
    }

    // Setters
    public void setInventoryId(String inventoryId) {
        this.inventoryId = inventoryId;
    }

    public void setMaximumQuantity(int maximumQuantity) {
        this.maximumQuantity = maximumQuantity;
    }

    public void setCurrentQuantity(int currentQuantity) {
        this.currentQuantity = currentQuantity;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }
}

public class Solution7 {

    public static Inventory[] replenish(Inventory[] inventories, int limit) {
        ArrayList<Inventory> list = new ArrayList<>();

        for (Inventory inv : inventories) {
            if (inv.getThreshold() <= limit) {
                list.add(inv);
            }
        }

        if (list.size() == 0) {
            return null;
        }

        return list.toArray(new Inventory[list.size()]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory[] inventories = new Inventory[4];

        // Reading 4 inventory objects
        for (int i = 0; i < 4; i++) {
            String inventoryId = sc.nextLine();
            int maximumQuantity = Integer.parseInt(sc.nextLine());
            int currentQuantity = Integer.parseInt(sc.nextLine());
            int threshold = Integer.parseInt(sc.nextLine());

            inventories[i] = new Inventory(inventoryId, maximumQuantity, currentQuantity, threshold);
        }

        int limit = Integer.parseInt(sc.nextLine());

        Inventory[] result = replenish(inventories, limit);

        if (result != null && result.length > 0) {
            for (Inventory inv : result) {
                System.out.print(inv.getInventoryId() + " ");
                int th = inv.getThreshold();
                if (th >= 75) {
                    System.out.println("Critical Filling");
                } else if (th >= 50 && th <= 74) {
                    System.out.println("Moderate Filling");
                } else {
                    System.out.println("Non-Critical Filling");
                }
            }
        } else {
            System.out.println("No Inventory Found");
        }

        sc.close();
    }

}
