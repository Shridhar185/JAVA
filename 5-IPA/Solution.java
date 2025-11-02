/*
Create a class Bill with below attributes:

billNo - int
name - String
typeOfConnection - String
billAmount - double
status - boolean

where:
- billNo is the bill number
- name is the name of the customer
- typeOfConnection is the type of the connection (prepaid, postpaid)
- billAmount is the bill amount
- status indicates whether the bill is paid (true) or not (false).

Write getters, setters, and parameterized constructor as required. Keep all attributes private.

Create a class Solution with main method.
Implement two static methods in Solution class:

1. findBillWithMaxBillAmountBasedOnStatus:
- Takes an array of Bill objects and a boolean parameter as input.
- Returns a Bill object with the maximum billAmount among the bills having the given status.
- If multiple bills have the same max billAmount, return the one with the lowest billNo.
- If no Bill with the given status is present, return null.

2. getCountWithTypeOfConnection:
- Takes an array of Bill objects and a String parameter (typeOfConnection) as input.
- Returns the count of bills matching the given typeOfConnection (case-insensitive).
- If no such bill exists, return 0.

Main method:
- Reads number of Bill objects, then reads their attributes in order (billNo, name, typeOfConnection, billAmount, status).
- Reads one boolean value for status and one String value for typeOfConnection.
- Calls both static methods and prints results:

Output:
- For findBillWithMaxBillAmountBasedOnStatus:
    - If result is not null, print billNo followed by # and name (e.g., 222#Rekha Kumar)
    - If result is null, print "There are no bill with the given status"

- For getCountWithTypeOfConnection:
    - If result > 0, print the count
    - Else, print "There are no bills with given type of connection"

Sample Input:
4
111
Aman Mittal
Prepaid
914.25
true
222
Rekha Kumar
Prepaid
1425.75
false
333
Samyra Gupta
Prepaid
1305.00
true
444
Mohit Saxena
Postpaid
1300.50
false
false
Prepaid

Sample Output:
222#Rekha Kumar
3
*/
















 






















import java.util.*;

class Bill {
    private int billNo;
    private String name;
    private String typeOfConnection;
    private double billAmount;
    private boolean status;

    public Bill(int billNo, String name, String typeOfConnection, double billAmount, boolean status) {
        this.billNo = billNo;
        this.name = name;
        this.typeOfConnection = typeOfConnection;
        this.billAmount = billAmount;
        this.status = status;
    }

    public int getBillNo() {
        return billNo;
    }

    public String getName() {
        return name;
    }

    public String getTypeOfConnection() {
        return typeOfConnection;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public boolean getStatus() {
        return status;
    }

    public void setBillNo(int billNo) {
        this.billNo = billNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTypeOfConnection(String typeOfConnection) {
        this.typeOfConnection = typeOfConnection;
    }

    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Bill[] bills = new Bill[n];

        for (int i = 0; i < n; i++) {
            int billNo = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            String typeOfConnection = sc.nextLine();
            double billAmount = Double.parseDouble(sc.nextLine());
            boolean status = Boolean.parseBoolean(sc.nextLine());

            bills[i] = new Bill(billNo, name, typeOfConnection, billAmount, status);
        }

        boolean inputStatus = Boolean.parseBoolean(sc.nextLine());
        String inputTypeOfConnection = sc.nextLine();

        // Calling methods and displaying results
        Bill maxBill = findBillWithMaxBillAmountBasedOnStatus(bills, inputStatus);
        if (maxBill != null) {
            System.out.println(maxBill.getBillNo() + "#" + maxBill.getName());
        } else {
            System.out.println("There are no bill with the given status");
        }

        int count = getCountWithTypeOfConnection(bills, inputTypeOfConnection);
        if (count > 0) {
            System.out.println(count);
        } else {
            System.out.println("There are no bills with given type of connection");
        }

        sc.close();
    }

    public static Bill findBillWithMaxBillAmountBasedOnStatus(Bill[] bills, boolean statusVal) {
        Bill maxBill = null;
        for (Bill b : bills) {
            if (b.getStatus() == statusVal) {
                if (maxBill == null || b.getBillAmount() > maxBill.getBillAmount()) {
                    maxBill = b;
                } else if (b.getBillAmount() == maxBill.getBillAmount()) {
                    if (b.getBillNo() < maxBill.getBillNo()) {
                        maxBill = b;
                    }
                }
            }
        }
        return maxBill;
    }

    public static int getCountWithTypeOfConnection(Bill[] bills, String typeOfConnection) {
        int count = 0;
        for (Bill b : bills) {
            if (b.getTypeOfConnection().equalsIgnoreCase(typeOfConnection)) {
                count++;
            }
        }
        return count;
    }
}
