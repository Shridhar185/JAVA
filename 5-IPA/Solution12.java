
/*
Problem:

Create a class Grain with the following attributes:
- grainid (int)
- grainName (String)
- state (String)
- qtyinQuintal (int)

Tasks:

1. Write getters, setters, and a parameterized constructor in the above-mentioned attribute sequence.

2. Create a class Solution with main method.

Implement two static methods in Solution:

➤ countGrainByGivenName:
- Input: array of Grain objects, String name
- Return: count of Grain objects matching the given name (case-insensitive)
- If no Grain with the given name is present, return 0

➤ getMinGrainFromMaharashtra:
- Input: array of Grain objects
- Return: Grain object having minimum qtyinQuintal from Maharashtra (case-insensitive match for state)
- If found, print Grain object details in main method
- If not found, return null

Main method tasks:

- Take input as per below format:

Sample Input:
4
111
Rice
TamilNadu
500
112
WHEAT
Maharashtra
300
113
RICE
MAHARASHTRA
200
114
Millet
TamilnNadu
400
rice

Sample Output:
2
113
RICE
MAHARASHTRA
200

Print:
- For countGrainByGivenName:
  If returned value > 0, print value
  Else, print: "No Grains with matching names are found"

- For getMinGrainFromMaharashtra:
  If not null, print Grain object details in format:
    grainid
    grainName
    state
    qtyinQuintal
  Else, print: "No Grains with matching names are found"

Note:
- All string comparisons should be case-insensitive.
- Do not apply extra formatting to output. Just invoke the methods and print as specified.

*/

 







import java.util.*;

class Grain {
    private int grainid;
    private String grainName;
    private String state;
    private int qtyinQuintal;

    // Parameterized constructor
    public Grain(int grainid, String grainName, String state, int qtyinQuintal) {
        this.grainid = grainid;
        this.grainName = grainName;
        this.state = state;
        this.qtyinQuintal = qtyinQuintal;
    }

    // Getters and Setters
    public int getGrainid() {
        return grainid;
    }
    public void setGrainid(int grainid) {
        this.grainid = grainid;
    }

    public String getGrainName() {
        return grainName;
    }
    public void setGrainName(String grainName) {
        this.grainName = grainName;
    }

    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }

    public int getQtyinQuintal() {
        return qtyinQuintal;
    }
    public void setQtyinQuintal(int qtyinQuintal) {
        this.qtyinQuintal = qtyinQuintal;
    }
}

public class Solution12 {

    public static int countGrainByGivenName(Grain[] grains, String name) {
        int count = 0;
        for (Grain g : grains) {
            if (g.getGrainName().equalsIgnoreCase(name)) {
                count++;
            }
        }
        return count;
    }

    public static Grain getMinGrainFromMaharashtra(Grain[] grains) {
        Grain minGrain = null;
        for (Grain g : grains) {
            if (g.getState().equalsIgnoreCase("Maharashtra")) {
                if (minGrain == null || g.getQtyinQuintal() < minGrain.getQtyinQuintal()) {
                    minGrain = g;
                }
            }
        }
        return minGrain;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        Grain[] grains = new Grain[n];

        for (int i = 0; i < n; i++) {
            int id = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            String state = sc.nextLine();
            int qty = Integer.parseInt(sc.nextLine());
            grains[i] = new Grain(id, name, state, qty);
        }

        String searchName = sc.nextLine();

        // Task 1: countGrainByGivenName
        int count = countGrainByGivenName(grains, searchName);
        if (count > 0) {
            System.out.println(count);
        } else {
            System.out.println("No Grains with matching names are found");
        }

        // Task 2: getMinGrainFromMaharashtra
        Grain minGrain = getMinGrainFromMaharashtra(grains);
        if (minGrain != null) {
            System.out.println(minGrain.getGrainid());
            System.out.println(minGrain.getGrainName());
            System.out.println(minGrain.getState());
            System.out.println(minGrain.getQtyinQuintal());
        } else {
            System.out.println("No Grains with matching names are found");
        }

        sc.close();
    }
}
