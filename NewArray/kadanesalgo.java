import java.util.*;
public class kadanesalgo {
    
    public static void kasanes(int num[]){
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for(int i = 0; i < num.length; i++){
            cs += num[i];
            if(cs < 0){
                cs = 0;
            }
             ms = Math.max(cs, ms);
        }
        System.out.println("max subarray sum is : "+ms);
    }

    public static void main(String[] args){
        int num[] = {-5,-3,-9};
        kasanes(num);
    }
}
