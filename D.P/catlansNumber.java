import java.util.*;
public class catlansNumber {
    public static int catlanRec(int n){
        if(n ==0 || n == 1){

            return 1;
        }
        int ans = 0;
        for(int i = 0; i < n; i++){
            ans += catlanRec(i) * catlanRec(n-i-1);
        }
        return ans;
    }

    public static int catlanMemo(int n,int dp[]){
        if(n ==0 || n == 1){

            return 1;
        }
        if(dp[n] != -1){
            return dp[n];
        }
        int ans = 0;
        for(int i = 0; i < n; i++){
            ans += catlanMemo(i,dp) * catlanMemo(n-i-1,dp);
        }
        return dp[n] = ans;
    }

    public static int catlanTab(int n,int dp[]){
        
        dp[0] = 1;
        dp[1] = 1;

        if(dp[n] != -1){
            return dp[n];
        }
        
       for (int i = 2; i <= n; i++) {
            dp[i] = 0; // Ensure it's reset before accumulation
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - j - 1]; 
            }
        }
        return dp[n];
    }    
    public static void main(String args[]){
        int n = 3;
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(catlanTab(n,dp));

    }
}
