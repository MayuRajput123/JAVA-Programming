import java.util.*;
public class unboundedKnapsack {

    public static int knapsacktab(int val[], int wt[], int W) {
        int n = val.length;
        int dp[][] = new int[n + 1][W + 1];

        // Fill DP table iteratively
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0) {
                    dp[i][w] = 0; // Base case: no items or no capacity
                } else if (wt[i - 1] <= w) {
                    // Include or exclude item i-1
                    dp[i][w] = Math.max(val[i - 1] + dp[i][w - wt[i - 1]], dp[i - 1][w]);
                } else {
                    // Cannot include item i-1
                    dp[i][w] = dp[i - 1][w];
                }
            }
            
        }
        printDpTable(dp, n, W);
        return dp[n][W]; // Max profit for given weight limit
    }

    public static void printDpTable(int[][] dp, int n, int W) {
        System.out.println("\nDP Table:");
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                System.out.print(dp[i][w] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int val[] = {15, 14, 10, 45, 30};
        int wt[] = {2, 5, 1, 3, 4};
        int w = 7;
        int n = wt.length;
        System.out.println(knapsacktab(val,wt,w));
    }
}
