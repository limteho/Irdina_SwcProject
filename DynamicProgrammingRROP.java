import java.util.*;

public class DynamicProgrammingRROP {

    // Distance matrix representing nautical miles between ports and relief centers
    static int[][] distanceMatrix = {
            {0, 15, 25, 35},
            {15, 0, 30, 28},
            {25, 30, 0, 20},
            {35, 28, 20, 0}
        };

    // Names of the ports and relief centers corresponding to distance matrix indices
    static String[] locations = {"Port A", "Port B", "Relief Center C", "Relief Center D"};

    public static void main(String[] args) {
        // Call the dynamic programming TSP function and print the result
        System.out.println(dynamicProgrammingTSP(distanceMatrix));
    }

    public static String dynamicProgrammingTSP(int[][] dist) {
        int n = dist.length; // number of locations
        int VISITED_ALL = (1 << n) - 1; // bitmask representing all cities visited
        int[][] memo = new int[n][1 << n]; // memoization table for storing minimum cost for each state
        String[][] path = new String[n][1 << n]; // table to store the optimal path for each state

        // Initialize memoization table with -1 to indicate unvisited states
        for (int[] row : memo) Arrays.fill(row, -1);

        // Start DP from city 0 (Port A) with only city 0 visited
        int minCost = dynamicProgrammingTSPHelper(0, 1, dist, memo, VISITED_ALL, path);

        // Reconstruct the full route from the stored path
        String route = path[0][1] != null ? "Port A → " + path[0][1] + " → Port A" : "No route found";

        // Return formatted result with optimal route and total distance on separate lines
        return "Dynamic Programming TSP Route: " + route + "\nTotal Distance: " + minCost + " nm";
    }

    private static int dynamicProgrammingTSPHelper(int pos, int mask, int[][] dist,
    int[][] memo, int VISITED_ALL,
    String[][] path) {
        int n = dist.length;

        // Base case: all cities visited, return distance back to start (Port A)
        if (mask == VISITED_ALL) return dist[pos][0];

        // If result already computed for this state, return it
        if (memo[pos][mask] != -1) return memo[pos][mask];

        int ans = Integer.MAX_VALUE; // initialize minimum cost to a large value
        String bestPath = ""; // initialize best path as empty

        // Try visiting all unvisited cities from current position
        for (int city = 0; city < n; city++) {
            if ((mask & (1 << city)) == 0) { // check if city is not visited
                // Calculate total cost if visiting this city next
                int newCost = dist[pos][city] +
                    dynamicProgrammingTSPHelper(city, mask | (1 << city),
                        dist, memo, VISITED_ALL, path);
                // Update minimum cost and path 
                if (newCost < ans) {
                    ans = newCost;
                    bestPath = locations[city] +
                    (path[city][mask | (1 << city)] != null ? " → " + path[city][mask | (1 << city)] : "");
                }
            }
        }

        // Store the best path and minimum cost for the current state
        path[pos][mask] = bestPath;
        return memo[pos][mask] = ans;
    }
}