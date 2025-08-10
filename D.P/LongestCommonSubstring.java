import java.util.*;

public class LongestCommonSubstring {

    public static int lcs(String s1, String s2, int n, int m, int dp[][]) {
        int ans = 0;
        for (int i = 1; i < n + 1; i++) { // Start from 1
            for (int j = 1; j < m + 1; j++) { // Start from 1
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) { // Compare characters
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    ans = Math.max(ans, dp[i][j]); // Store maximum length
                } else {
                    dp[i][j] = 0;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s1 = "AABCDE";
        String s2 = "ABGCE";
        int n = s1.length();
        int m = s2.length();
        int dp[][] = new int[n + 1][m + 1];

        System.out.println("Longest Common Substring Length: " + lcs(s1, s2, n, m, dp));
    }
}
