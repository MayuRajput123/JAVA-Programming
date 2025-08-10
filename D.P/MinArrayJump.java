import java.util.*;

public class MinArrayJump {
    public static int minJump(int arr[]) {
        int n = arr.length;
        int dp[] = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[n - 1] = 0; // Last position requires 0 jumps.

        for (int i = n - 2; i >= 0; i--) {
            int steps = arr[i];
            int ans = Integer.MAX_VALUE;
            for (int j = i + 1; j <= i + steps && j < n; j++) {
                if (dp[j] != Integer.MAX_VALUE) {
                    ans = Math.min(ans, dp[j] + 1);
                }
            }
            if (ans != Integer.MAX_VALUE) {
                dp[i] = ans;
            }
        }
        return dp[0] == Integer.MAX_VALUE ? -1 : dp[0]; // If unreachable, return -1.
    }

    public static void main(String[] args) {
        int arr[] = {2, 3, 1, 1, 4};
        System.out.println(minJump(arr)); // Output: 2
    }
}
