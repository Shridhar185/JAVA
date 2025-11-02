/*

Problem:
The problem requires you to create two classes: Sim and Solution.

1. Sim Class:

Attributes (Private):
- simId (int)
- customerName (String)
- balance (double)
- ratePerSecond (double)
- circle (String)

Methods:
- Required getters and setters for all attributes.
- A parameterized constructor to initialize all attributes.

2. Solution Class:

Main Method:
- Already created with Scanner code to read inputs and test. Do not modify it.

Static Method:

transferCustomerCircle(Sim[] sims, String circle1, String circle2):
- Takes an array of Sim objects, a String circle1, and a String circle2 as input.
- Transfers customers to the new circle (circle2) where circle attribute matches circle1 (case-sensitive).
- Returns an array of Sim objects for which the circle is transferred.
- The returned array should be sorted in descending order of ratePerSecond.

Output Requirements:
- In the main method, for each Sim object returned by transferCustomerCircle:
  - Print simId, customerName, circle, and ratePerSecond separated by space (as shown in sample output).

Sample Input:
1
raj
100
1.5
KOL
2
chetan
200
1.6
AHD
3
asha
150
1.7
MUM
4
kiran
50
2.2
AHD
5
vijay
130
1.8
AHD
AHD
KOL

Sample Output:
4 kiran KOL 2.2
5 vijay KOL 1.8
2 chetan KOL 1.6

*/









import java.util.*;

class Sim {
    private int simId;
    private String customerName;
    private double balance;
    private double ratePerSecond;
    private String circle;

    // Parameterized constructor
    public Sim(int simId, String customerName, double balance, double ratePerSecond, String circle) {
        this.simId = simId;
        this.customerName = customerName;
        this.balance = balance;
        this.ratePerSecond = ratePerSecond;
        this.circle = circle;
    }

    // Getters
    public int getSimId() {
        return simId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public double getRatePerSecond() {
        return ratePerSecond;
    }

    public String getCircle() {
        return circle;
    }

    // Setters
    public void setSimId(int simId) {
        this.simId = simId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setRatePerSecond(double ratePerSecond) {
        this.ratePerSecond = ratePerSecond;
    }

    public void setCircle(String circle) {
        this.circle = circle;
    }
}

public class Solution6 {
    public static Sim[] transferCustomerCircle(Sim[] sims, String circle1, String circle2) {
        ArrayList<Sim> transferred = new ArrayList<>();

        for (Sim s : sims) {
            if (s.getCircle().equals(circle1)) {
                s.setCircle(circle2);
                transferred.add(s);
            }
        }

        // Sort in descending order of ratePerSecond for double datatype
        transferred.sort((s1, s2) -> Double.compare(s2.getRatePerSecond(), s1.getRatePerSecond()));
 
        return transferred.toArray(new Sim[transferred.size()]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sim[] sims = new Sim[5];
            
        // Reading 5 sim objects
        for (int i = 0; i < 5; i++) {
            int simId = Integer.parseInt(sc.nextLine());
            String customerName = sc.nextLine();
            double balance = Double.parseDouble(sc.nextLine());
            double ratePerSecond = Double.parseDouble(sc.nextLine());
            String circle = sc.nextLine();

            sims[i] = new Sim(simId, customerName, balance, ratePerSecond, circle);
        }

        String circle1 = sc.nextLine();
        String circle2 = sc.nextLine();

        Sim[] result = transferCustomerCircle(sims, circle1, circle2);

        for (Sim s : result) {
            System.out.println(s.getSimId() + " " + s.getCustomerName() + " " + s.getCircle() + " " + s.getRatePerSecond());
        }

        sc.close();
    }
}
