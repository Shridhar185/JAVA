/*

Problem:
The problem requires you to create two classes: Player and Solution.

1. Player Class:

Attributes (Private):
- id (int)
- country (String)
- side (String)
- price (double)

Methods:
- Required getters and setters for all attributes.
- A parameterized constructor to initialize all attributes.

2. Solution Class:

Main Method:
- Needs to read input using a Scanner object.
- Read values for four Player objects in the order: id, country, side, price.
- Read one String parameter as search parameter.
- Call the static method searchPlayerForMatch with the appropriate arguments.
- Sort the returned Player objects by id in ascending order.
- Print the id of each Player object in the sorted array as per output format.

Static Method:

searchPlayerForMatch(Player[] players, String side):
- Takes an array of Player objects and a String side as input.
- Returns an array of Player objects where the side attribute matches the input String (case-insensitive search).
- If no Player matches, returns null.

Output Requirements:
- In the main method, if the returned array is not null, print the id of each Player in ascending order.
- If no Player matches, print "No Player Found".

Sample Input:
1
India
Batting
2500000
2
Australia
Batting
1000000
3
Srilanka
Bowling
1700000
4
England
Bowling
2000000
Batting

Sample Output:
1
2

*/










import java.util.*;

class Player {
    private int id;
    private String country;
    private String side;
    private double price;

    // Parameterized constructor
    public Player(int id, String country, String side, double price) {
        this.id = id;
        this.country = country;
        this.side = side;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getCountry() {
        return country;
    }

    public String getSide() {
        return side;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setSide(String side) {
        this.side = side;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

public class Solution5 {

    public static Player[] searchPlayerForMatch(Player[] players, String side) {
        ArrayList<Player> list = new ArrayList<>();

        for (Player p : players) {
            if (p.getSide().equalsIgnoreCase(side)) {
                list.add(p);
            }
        }
        if (list.size() == 0) {
            return null;
        }

        return list.toArray(new Player[list.size()]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player[] players = new Player[4];

        // Reading 4 player objects
        for (int i = 0; i < 4; i++) {
            int id = Integer.parseInt(sc.nextLine());
            String country = sc.nextLine();
            String side = sc.nextLine();
            double price = Double.parseDouble(sc.nextLine());
            players[i] = new Player(id, country, side, price);
        }
  
        String searchSide = sc.nextLine();
        Player[] result = searchPlayerForMatch(players, searchSide);

        if (result != null && result.length > 0) {
            Arrays.sort(result, (a, b) -> a.getId() - b.getId()); // Simple lambda sorting for player ids Ascending
            for (Player p : result) {
                System.out.println(p.getId());
            }
        }
        else {
            System.out.println("No Player Found");
        }

        sc.close();
    }
}
