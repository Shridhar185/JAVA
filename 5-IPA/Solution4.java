/* 
Write main method in Solution class. 
In the main method, read five values for an integer array and two int values which are the limits (limit1 and limit2). 
The main method should print the average of integer values which are greater than limit1 and less than limit2.

For example if the values are 1,2,3,4,5 and the limits are 2 and 6 then the average is 4((3+4+5)/3). 
The output should be in the format of sample output.
Note: The returned average value should be of int data type.

Sample input 1:
1
2
3
4
5
2
6
Output:
4


Sample input 2:
100
200
300
400
500
100
500
Output:
300 
*/






/* 
import java.util.Scanner;

public class Solution2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        
        int[] arr = new int[5];

        // Reading 5 integers
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
         // Reading limits
        int limit1 = sc.nextInt();
        int limit2 = sc.nextInt();

        int total = 0;
        int count = 0;

        // Calculating total and count of elements between limits
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > limit1 && arr[i] < limit2) {
                total += arr[i];
                count++;
            }
        }

        // Printing integer average or 0 if no such elements
        if (count > 0) {
            System.out.println(total / count);
        } else {
            System.out.println(0);
        }

        sc.close();
    }
}
 */

































/*

Problem:
The problem requires you to create two classes: Player and Solution.

1. Player Class:

Attributes (Private):
- playerId (int)
- playerName (String)
- runs (int)
- playerType (String)
- matchType (String)

Methods: 
- Required getters and setters for all attributes.
- A parameterized constructor to initialize all attributes.

2. Solution Class:

Main Method:
- Needs to read input using a Scanner object.
- Read values for four Player objects. The order of attributes for input will be playerId, playerName, runs, playerType, matchType.
- Read two String parameters: playerType (for findPlayerWithLowestRuns) and matchType (for findPlayerByMatchType).
- Call the two static methods (findPlayerWithLowestRuns and findPlayerByMatchType) with the appropriate arguments.
- Print the results as specified in the output format.

Static Methods:

findPlayerWithLowestRuns(Player[] players, String playerType):
- Takes an array of Player objects and a String playerType as input.
- Returns the least runs of the Player from the array of Player objects for the given playerType.
- If no Player with the given playerType is present, it should return 0.
- All searches should be case-insensitive.
- Output in main method: Print the returned runs as it is if the value is greater than 0, otherwise print "No such player".

findPlayerByMatchType(Player[] players, String matchType):
- Takes an array of Player objects and a String matchType as input.
- Returns an array of Player objects belonging to the matching matchType passed as input parameter, sorted in descending order of playerId.
- If no Player with the above condition is present, it should return null.
- All searches should be case-insensitive.
- Output in main method: For each Player in the returned array (if not null), print the playerId. If the returned array is null, print "No Player with given matchType".

Sample Input 1:
11
Sachin
100
International
One day
12
Shewag
133
International
One day
13
Varun
78
State
Test
14
Ashwin
67
State
One day
State
One day

Sample Output 1:
67
14
11

Sample Input 2:
11
Sachin
100
International
One day
12
Shewag
133
International
One day
13
Varun
78
State
Test
14
Ashwin
67
State
One day
District
T20

Sample Output 2:
No such player
No Player with given matchType

*/
















import java.util.*;

class Player {
    private int playerId;
    private String playerName;
    private int runs;
    private String playerType;
    private String matchType;

    // Parameterized constructor
    public Player(int playerId, String playerName, int runs, String playerType, String matchType) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.runs = runs;
        this.playerType = playerType;
        this.matchType = matchType;
    }

    // Getters
    public int getPlayerId() {
        return playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getRuns() {
        return runs;
    }

    public String getPlayerType() {
        return playerType;
    }

    public String getMatchType() {
        return matchType;
    }

    // Setters
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public void setPlayerType(String playerType) {
        this.playerType = playerType;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }
}

public class Solution4 {


    // Method to find player with lowest runs for given playerType
    public static int findPlayerWithLowestRuns(Player[] players, String playerType) {
        int lowest = Integer.MAX_VALUE;
        for (Player p : players) {
            if (p.getPlayerType().equalsIgnoreCase(playerType)) {
                if (p.getRuns() < lowest) {
                    lowest = p.getRuns();
                }
            }
        }
        if (lowest == Integer.MAX_VALUE) {
            return 0;
        }
        return lowest;
    }

    // Method to find players by matchType and sort them descending by playerId
    public static Player[] findPlayerByMatchType(Player[] players, String matchType) {
        ArrayList<Player> list = new ArrayList<>();

        for (Player p : players) {
            if (p.getMatchType().equalsIgnoreCase(matchType)) {
                list.add(p);
                
            }
        }

        if (list.size() == 0) {
            return null;
        }

        // Convert to array for sorting
        Player[] arr = list.toArray(new Player[list.size()]);

        // Sort in descending order of playerId
        Arrays.sort(arr, (a, b) -> b.getPlayerId() - a.getPlayerId());
        return arr;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player[] players = new Player[4];

        // Reading 4 players data
        for (int i = 0; i < 4; i++) {
            int playerId = sc.nextInt();
            sc.nextLine(); // consume newline
            String playerName = sc.nextLine();
            int runs = sc.nextInt();
            sc.nextLine();
            String playerType = sc.nextLine();
            String matchType = sc.nextLine();

            players[i] = new Player(playerId, playerName, runs, playerType, matchType);
        }

        String searchPlayerType = sc.nextLine();
        String searchMatchType = sc.nextLine();

        // Method 1: findPlayerWithLowestRuns
        int lowestRuns = findPlayerWithLowestRuns(players, searchPlayerType);
        if (lowestRuns > 0) {
            System.out.println(lowestRuns);
        } else {
            System.out.println("No such player");
        }

        // Method 2: findPlayerByMatchType
        Player[] matchedPlayers = findPlayerByMatchType(players, searchMatchType);
        if (matchedPlayers != null) {
            for (Player p : matchedPlayers) {
                System.out.println(p.getPlayerId());
            }
        } else {
            System.out.println("No Player with given matchType");
        }

        sc.close();
    }

}
