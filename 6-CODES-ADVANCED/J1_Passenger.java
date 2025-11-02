



/*
--------------------------------------------------------------
💡 Problem: Maximum Passengers
--------------------------------------------------------------

🧩 Problem Statement:
A taxi can take multiple passengers to the railway station at the same time.
On the way back to the starting point, the taxi driver may pick up additional passengers
for his next trip to the airport. A map of passenger location is represented as a square matrix.

Each cell in the matrix has an integer value:
-  1 → A passenger is present at that location.
-  0 → An empty path (no passenger, no obstruction).
- -1 → An obstruction (cannot pass through this cell).

--------------------------------------------------------------
🚖 Taxi Movement Rules:
--------------------------------------------------------------
1. The taxi starts from the top-left corner cell (0,0).
2. The destination (railway station) is the bottom-right cell (n-1, n-1).
3. The taxi can move **only right or down** on the way to the destination.
4. On the return trip back to (0,0), it can move **only left or up**.
5. If the taxi passes through a cell with a passenger (value 1), the passenger is picked up
   and that cell becomes an empty path (value 0).
6. If no valid path exists between (0,0) and (n-1,n-1), the result should be 0.
7. The goal is to **collect as many passengers as possible** during the full trip.

--------------------------------------------------------------
🎯 Objective:
Return the maximum number of passengers that can be collected by the taxi.

--------------------------------------------------------------
🧮 Example 1:
Input:
4
4
0 0 0 1
1 0 0 0
0 0 0 0
0 0 0 0

Output:
2

Explanation:
Path followed by taxi:
(0,0) → (0,1) → (0,2) → (0,3) → (1,3) → (2,3) → (3,3)
Return path:
(3,2) → (3,1) → (3,0) → (2,0) → (1,0) → (0,0)
Passengers picked: 2 (at cells (0,3) and (1,0))

--------------------------------------------------------------
🧮 Example 2:
Input:
3
3
0 1 -1
1 0 -1
1 1 1

Output:
5

Explanation:
Maximum 5 passengers can be collected with an optimal route.

--------------------------------------------------------------
🧠 Approach:
--------------------------------------------------------------
This is a Dynamic Programming problem similar to "Cherry Pickup".

We imagine two taxis moving from (0,0) to (n-1,n-1) **simultaneously**.
Both take the same number of steps (right or down), and the total passengers
collected by both combined represent the total passengers picked in both trips.

Let:
  dp[r1][c1][r2] = maximum passengers collected when:
  - Taxi 1 is at (r1, c1)
  - Taxi 2 is at (r2, c2), where c2 = r1 + c1 - r2 (same number of steps)

Base Case:
  If any taxi goes out of bounds or hits an obstacle (-1) → return -∞
  If both reach destination → return grid value

Transition:
  Choose the maximum of all 4 move combinations:
     1. (r1+1, c1) and (r2+1, c2)
     2. (r1, c1+1) and (r2, c2)
     3. (r1+1, c1) and (r2, c2+1)
     4. (r1, c1+1) and (r2+1, c2)

Time Complexity:  O(n³)
Space Complexity: O(n³)

--------------------------------------------------------------
*/


























import java.util.*;

public class J1_Passenger {

    // Function to calculate maximum passengers collectible
    public static int maxPassengers(int[][] grid) {
        int n = grid.length;
        Integer[][][] dp = new Integer[n][n][n]; // 3D DP cache
        return Math.max(0, helper(grid, 0, 0, 0, dp));
    }

    // Recursive helper function with memoization
    private static int helper(int[][] grid, int r1, int c1, int r2, Integer[][][] dp) {
        int n = grid.length;
        int c2 = r1 + c1 - r2;  // since both have taken the same total number of steps

        // Out of bounds or blocked cell
        if (r1 >= n || c1 >= n || r2 >= n || c2 >= n ||
            grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return Integer.MIN_VALUE;
        }

        // Base case: both reached destination
        if (r1 == n - 1 && c1 == n - 1) {
            return grid[r1][c1];
        }

        // Memoization check
        if (dp[r1][c1][r2] != null) {
            return dp[r1][c1][r2];
        }

        int passengers = grid[r1][c1];

        // Avoid double counting if both taxis are on the same cell
        if (r1 != r2 || c1 != c2) {
            passengers += grid[r2][c2];
        }

        // Explore all 4 move combinations and pick the best
        int bestNext = Math.max(
            Math.max(helper(grid, r1 + 1, c1, r2 + 1, dp), helper(grid, r1, c1 + 1, r2, dp)),
            Math.max(helper(grid, r1 + 1, c1, r2, dp), helper(grid, r1, c1 + 1, r2 + 1, dp))
        );

        passengers += bestNext;
        dp[r1][c1][r2] = passengers;  // Memoize result
        return passengers;
    }

    // Main method to handle input and output
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();  // rows
        int m = sc.nextInt();  // columns (same as n for square matrix)
        int[][] grid = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        sc.close();
        System.out.println(maxPassengers(grid));
    }
}
