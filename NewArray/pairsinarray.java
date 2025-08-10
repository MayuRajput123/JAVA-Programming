import java.util.*;
public class pairsinarray {
    
    public static void pairsinarray(int nums[]){
        for(int i = 0; i < nums.length; i++){
            int count = 0;
            int curr = nums[i];
            for(int j = i+1; j < nums.length; j++){
                System.out.print("(" + curr + "," + nums[j] + ") ");
                count++;
            }
            System.out.println();
         }
         System.out.println("Total pairs :"+count);
    }
    
    public static void main(String args[]){
        int nums[] = {1,2,3,4,5,6};
        pairsinarray(nums);

    }
}
