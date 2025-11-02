/*

Problem:
The problem requires you to create two classes: Player and Solution.

1. Player Class:

Attributes (Private):
- playerId (int)
- playerName (String)
- iccRank (int)
- noOfMatchesPlayed (int)
- totalRunsScored (int)

Methods:
- Required getters and setters for all attributes.
- A parameterized constructor to initialize all attributes.

2. Solution Class:

Main Method:
- Needs to read input using a Scanner object.
- Read values for four Player objects in the order: playerId, playerName, iccRank, noOfMatchesPlayed, totalRunsScored.
- Read an int parameter for target (noOfMatchesPlayed limit).
- Call the static method findAverageScoreOfPlayers with the appropriate arguments.
- For each value in the returned double array, print the Grade based on the following condition:
  - If averageRunRate >= 80 ➔ print "Grade A Player"
  - If averageRunRate is between 50 to 79 ➔ print "Grade B Player"
  - If averageRunRate < 50 ➔ print "Grade C Player"

Static Method:

findAverageScoreOfPlayers(Player[] players, int target):
- Takes an array of Player objects and an int target as input.
- Calculates the average runrate for each Player where noOfMatchesPlayed >= target.
- Returns a double array of average runrates for such Players.

Output Requirements:
- In the main method, print the Grade for each Player based on their average runrate as explained above.

Sample Input:
100
Sachin
1
102
13000
101
Shewag
2
110
10000
102
Dhoni
3
80
7500
104
Kholi
4
70
7000
100

Sample Output:
Grade A Player
Grade A Player

*/







import java.util.*;

class Player {
    private int playerId;
    private String playerName;
    private int iccRank;
    private int noOfMatchesPlayed;
    private int totalRunsScored;

    // Parameterized constructor
    public Player(int playerId, String playerName, int iccRank, int noOfMatchesPlayed, int totalRunsScored) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.iccRank = iccRank;
        this.noOfMatchesPlayed = noOfMatchesPlayed;
        this.totalRunsScored = totalRunsScored;
    }

    // Getters
    public int getPlayerId() {
        return playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getIccRank() {
        return iccRank;
    }

    public int getNoOfMatchesPlayed() {
        return noOfMatchesPlayed;
    }

    public int getTotalRunsScored() {
        return totalRunsScored;
    }

    // Setters
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setIccRank(int iccRank) {
        this.iccRank = iccRank;
    }

    public void setNoOfMatchesPlayed(int noOfMatchesPlayed) {
        this.noOfMatchesPlayed = noOfMatchesPlayed;
    }

    public void setTotalRunsScored(int totalRunsScored) {
        this.totalRunsScored = totalRunsScored;
    }
}

public class Solution2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player[] players = new Player[4];

        // Reading 4 player objects
        for (int i = 0; i < 4; i++) {
            int playerId = Integer.parseInt(sc.nextLine());
            String playerName = sc.nextLine();
            int iccRank = Integer.parseInt(sc.nextLine());
            int noOfMatchesPlayed = Integer.parseInt(sc.nextLine());
            int totalRunsScored = Integer.parseInt(sc.nextLine());

            players[i] = new Player(playerId, playerName, iccRank, noOfMatchesPlayed, totalRunsScored);
        }

        int target = Integer.parseInt(sc.nextLine());

        double[] avgScores = findAverageScoreOfPlayers(players, target);

        // Displaying grades
        for (double avg : avgScores) {
            if (avg >= 80) {
                System.out.println("Grade A Player");
            } else if (avg >= 50 && avg <= 79) {
                System.out.println("Grade B Player");
            } else {
                System.out.println("Grade C Player");
            }
        }

        sc.close();
    }

    public static double[] findAverageScoreOfPlayers(Player[] players, int target) {
        ArrayList<Double> avgList = new ArrayList<>();

        for (Player p : players) {
            if (p.getNoOfMatchesPlayed() >= target) {
                double avg = (double)p.getTotalRunsScored() / p.getNoOfMatchesPlayed();
                avgList.add(avg);
            }
        }

        double[] avgArr = new double[avgList.size()];
        for (int i = 0; i < avgList.size(); i++) {
            avgArr[i] = avgList.get(i);
        }

        return avgArr;
    }
}
