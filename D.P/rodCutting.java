import java.util.*;

public class rodCutting {
    public static int rodCut(int rod[], int price[], int length) {
        int n = rod.length;
        int dp[][] = new int[n + 1][length + 1];

        // Fill DP table iteratively
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= length; w++) {
                if (i == 0 || w == 0) {
                    dp[i][w] = 0; // Base case: no items or no capacity
                } else if (rod[i - 1] <= w) {
                    // Include or exclude item i-1
                    dp[i][w] = Math.max(price[i - 1] + dp[i][w - rod[i - 1]], dp[i - 1][w]);
                } else {
                    // Cannot include item i-1
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        
        printDpTable(dp, n, length);
        return dp[n][length]; // ✅ Corrected return statement
    }

    public static void printDpTable(int[][] dp, int n, int length) {
        System.out.println("\nDP Table:");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= length; j++) {
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) { // ✅ Fixed method signature
        int rod[] = {1,2,3,4,5,6,7,8};
        int price[] = {1,5,8,9,10,17,17,20};
        int rodLength = 8;

        System.out.println("Maximum Profit: " + rodCut(rod, price, rodLength)); // ✅ Corrected print statement
    }
}
