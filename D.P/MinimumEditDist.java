import java.util.*;
public class MinimumEditDist {
    public static int med(String str1,String str2,int n ,int m){
        int dp[][] = new int[n+1][m+1];
        for(int i = 0; i <= n ; i++){
            for(int j = 0 ; j <= m ; j++){
                if(i == 0){
                    dp[i][j] = j;
                }else{
                    dp[i][j] = i;
                }
            }
        }
        for(int i = 1; i <= n ; i++){
            for(int j = 1 ; j <= m ; j++){
                if(str1.charAt(i-1) == str2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                }else{
                    int add = dp[i][j-1] + 1;
                    int del = dp[i-1][j] + 1;
                    int replace = dp[i-1][j-1] + 1;


                    dp[i][j] = Math.min(add,Math.min(del,replace));
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String args[]){
        String str1 = "intention";
        String str2 = "execution";
        int n = str1.length();
        int m = str2.length();
        System.out.println(med(str1,str2,n,m));
    }
}
