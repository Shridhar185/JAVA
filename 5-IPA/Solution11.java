/*
Problem:

Create a class Bike with the following attributes:
- id (int)
- quantity (int)
- name (String)
- price (int)

Tasks:
1. Write getters, setters, and a parameterized constructor in the above-mentioned attribute sequence.

2. Create a class Solution with main method.

Implement two static methods in Solution:

➤ findMaxPriceOfBike:
- Input: array of Bike objects
- Return: Bike object with max price if found, else return null
- Print: if returned value is not null, print Bike object details in format:
  id-<id>
  quantity-<quantity>
  name-<name>
  price-<price>
  Else print: "No Bike found with mentioned attribute"

➤ searchBikeByName:
- Input: array of Bike objects, String name
- Return: Bike object with mentioned name (case-insensitive) if found; else return null
- Print: if returned value is not null, print Bike object details in format:
  id-<id>
  quantity-<quantity>
  name-<name>
  price-<price>
  Else print: "No Bike found with mentioned attribute"

Main method tasks:

- Take input as per below format:

Sample Input 1:
4
101
2
TVS Rider
110000
102
3
Yamaha FZ
150000
103
11
Royal Enfield
300000
104
20
Dominar
230000
Dominar

Sample Output 1:
id-103
quantity-11
name-Royal Enfield
price-300000
id-104
quantity-20
name-Dominar
price-230000

Note:
- All string comparisons should be case-insensitive.
- Do not apply extra formatting to output. Just invoke the methods and print as specified.
- First input is number of Bike objects. Next inputs are id, quantity, name, price for each Bike. Last input is bike name to search.

*/


 















import java.util.*;

class Bike {
    private int id;
    private int quantity;
    private String name;
    private int price;

    // Parameterized constructor
    public Bike(int id, int quantity, String name, int price) {
        this.id = id;
        this.quantity = quantity;
        this.name = name;
        this.price = price;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
}

public class Solution11 {

    public static Bike findMaxPriceOfBike(Bike[] bikes) {
        if (bikes.length == 0) {
            return null;
        }

        Bike maxBike = bikes[0];
        for (int i = 1; i < bikes.length; i++) {
            if (bikes[i].getPrice() > maxBike.getPrice()) {
                maxBike = bikes[i];
            }
        }
        return maxBike;
    }

    public static Bike searchBikeByName(Bike[] bikes, String name) {
        for (Bike b : bikes) {
            if (b.getName().equalsIgnoreCase(name)) {
                return b;
            }
        }
        return null;
    }

    public static void printBikeDetails(Bike b) {
        System.out.println("id-" + b.getId());
        System.out.println("quantity-" + b.getQuantity());
        System.out.println("name-" + b.getName());
        System.out.println("price-" + b.getPrice());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        Bike[] bikes = new Bike[n];

        for (int i = 0; i < n; i++) {
            int id = Integer.parseInt(sc.nextLine());
            int quantity = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            int price = Integer.parseInt(sc.nextLine());
            bikes[i] = new Bike(id, quantity, name, price);
        }

        String searchName = sc.nextLine();

        // Task 1: findMaxPriceOfBike
        Bike maxPriceBike = findMaxPriceOfBike(bikes);
        if (maxPriceBike != null) {
            printBikeDetails(maxPriceBike);
        } else {
            System.out.println("No Bike found with mentioned attribute");
        }

        // Task 2: searchBikeByName
        Bike searchedBike = searchBikeByName(bikes, searchName);
        if (searchedBike != null) {
            printBikeDetails(searchedBike);
        } else {
            System.out.println("No Bike found with mentioned attribute");
        }

        sc.close();
    }
}
