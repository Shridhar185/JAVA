/*

Problem:
The problem requires you to create two classes: Medicine and Solution.

1. Medicine Class:

Attributes (Private):
- medicineName (String)
- batchNo (String)
- disease (String)
- price (int)

Methods:
- Required getters and setters for all attributes.
- A parameterized constructor to initialize all attributes.

2. Solution Class:

Main Method:
- Already created with Scanner code to read inputs and test. Do not modify it.
- Calls the static method medicinePriceForGivenDisease.

Static Method:

medicinePriceForGivenDisease(Medicine[] medicines, String disease):
- Takes an array of Medicine objects and a String disease as input.
- Returns an array of Integer containing the price of medicines where disease matches (case-insensitive).
- The returned array should be sorted in ascending order of price.

Output Requirements:
- In the main method, print each price from the returned Integer array in separate lines.

Notes:
- Same disease can have more than one medicine.
- Disease search should be case-insensitive.

Sample Input:
Hyadry
FHW0602
EyeDryness
140
Dolo
FHW0603
Fever
10
OpsionHA
P5011
EyeDryness
435
Mucinex
C0011
Cold
15
EyeDryness

Sample Output:
140
435

*/








import java.util.*;

class Medicine {
    private String medicineName;
    private String batchNo;
    private String disease;
    private int price;

    // Parameterized constructor
    public Medicine(String medicineName, String batchNo, String disease, int price) {
        this.medicineName = medicineName;
        this.batchNo = batchNo;
        this.disease = disease;
        this.price = price;
    }

    // Getters
    public String getMedicineName() {
        return medicineName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public String getDisease() {
        return disease;
    }

    public int getPrice() {
        return price;
    }

    // Setters
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}

public class Solution3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Medicine[] medicines = new Medicine[4];

        // Reading 4 medicine objects
        for (int i = 0; i < 4; i++) {
            String medicineName = sc.nextLine();
            String batchNo = sc.nextLine();
            String disease = sc.nextLine();
            int price = Integer.parseInt(sc.nextLine());

            medicines[i] = new Medicine(medicineName, batchNo, disease, price);
        }

        String searchDisease = sc.nextLine();

        Integer[] prices = medicinePriceForGivenDisease(medicines, searchDisease);

        // Displaying output
        if (prices != null && prices.length > 0) {
            for (int p : prices) {
                System.out.println(p);
            }
        } else {
            System.out.println("No Medicine Found");
        }

        sc.close();
    }

    public static Integer[] medicinePriceForGivenDisease(Medicine[] medicines, String disease) {
        ArrayList<Integer> priceList = new ArrayList<>();

        // Collect matching prices
        for (Medicine m : medicines) {
            if (m.getDisease().equalsIgnoreCase(disease)) {
                priceList.add(m.getPrice());
            }
        }

        if (priceList.size() == 0) {
            return null;
        }

        // Sort prices in ascending order
        Collections.sort(priceList);

        return priceList.toArray(new Integer[priceList.size()]);
    }
}
