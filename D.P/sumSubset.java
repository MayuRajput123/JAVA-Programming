import java.util.*;
public class sumSubset {
    public static boolean targetsum(int arr[],int sum){
        int n = arr.length;
        boolean dp[][] = new boolean[n+1][sum+1];
        for(int i = 0; i < n+1; i++){//i -> items
            dp[i][0] = true;
        }

        for(int i = 1; i < n+1; i++){//i -> items
            
            for(int j = 1; j < sum+1; j++){//j ->sum
                int v = arr[i-1];
                //inc
                if(v <= j && dp[i-1][j-v] == true){
                    dp[i][j] = true;
                }
                //exc
                else if(dp[i-1][j] == true){
                    dp[i][j] = true;
                }
            }
            
        }
        printDpTable(dp, n, sum);
        return dp[n][sum];
    }

    public static void printDpTable(boolean[][] dp, int n, int sum) {
        System.out.println("\nDP Table:");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= sum; j++) {
                System.out.print((dp[i][j] ? "T " : "F ") + " ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int arr[] = {4,2,7,1,3};
        int sum = 10;
        System.out.println(targetsum(arr,sum));
    }
}
