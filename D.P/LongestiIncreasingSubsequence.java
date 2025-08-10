import java.util.*;

public class LongestiIncreasingSubsequence {

    public static int lcs(int arr1[], int arr2[]) {
        int n = arr1.length;
        int m = arr2.length;
        int dp[][] = new int[n + 1][m + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                }
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (arr1[i - 1] == arr2[j - 1]) {  // ✅ Fix: Compare integers, not characters
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][m];
    }

    public static int lis(int arr[]) {
        HashSet<Integer> set = new HashSet<>();  // ✅ Fix: Correct HashSet initialization
        for (int num : arr) {
            set.add(num);
        }

        int arr2[] = new int[set.size()];
        int i = 0;
        for (int num : set) {
            arr2[i] = num;
            i++;
        }
        Arrays.sort(arr2);  // ✅ Fix: Sort the unique elements to form LIS order
        return lcs(arr, arr2);  // ✅ Fix: Return LCS length
    }

    public static void main(String args[]) {
        int arr[] = {50, 30, 10, 7, 40, 70, 80};
        System.out.println("Length of LIS: " + lis(arr));  // ✅ Fix: Print meaningful output
    }
}
