import java.util.*;
public class trapwater {
    public static int trapwater(int height[]){
        int trapWater = 0;
        int n = height.length;
        //calculate LMB

        int lM[] = new int[n];
        lM[0] = height[0];
        for(int i = 1; i < n; i++){
            lM[i] = Math.max(height[i],lM[i-1]);
        }
        //calculate RMB
        int rM[] = new int[n];
        rM[n - 1] = height[n - 1];
        for(int i =n-2 ; i >= 0; i--){
        rM[i] = Math.max(height[i],rM[i+1]);
        }
        //loop
        for(int i = 0; i <n ; i ++){
            //wl = min(lMB,RMB)
            int wL = Math.min(lM[i],rM[i]);
            //tw = wl = height[i]
            trapWater += wL - height[i];
        }
        return trapWater;
    }

    public static void main (String[] args){
        int height[] = {4,2,0,6,0,3,2,5};
        System.out.println(trapwater(height));
    }
}
