import java.util.*;

public class reversearray {
    public static void reverse(int nums[]){
        int f  = 0, l = nums.length - 1;

        while(f < l){
            int temp = nums[l];
            nums[l] = nums[f];
            nums[f] = temp;

            f++;
            l--;
        }

        for(int i = 0; i < nums.length ; i++){
            System.out.print(" "+nums[i]);
        }
    }

        public static void main(String[] args) {
            int nums[] = {2,4,6,8,75};
            reverse(nums);
        }
    
    }
