import java.util.*;
public class subarray {


    public static void subarray(int nums[]){
        int count = 0;
        int max = Integer.MIN_VALUE; 
        for(int i = 0; i < nums.length; i++){
            for(int j = i; j < nums.length; j++){
                int sum = 0;
                
                for(int k = i; k <= j; k++){
                
                    System.out.print(nums[k]+" ");
                    sum += nums[k];
                }
                System.out.println("The sum is "+sum);
                if(max < sum){
                    max = sum;
                }
            }
                
                count++;
                System.out.println();
        }
        System.out.println(); 
        System.out.println("The count is "+count);
        System.out.println("The maximum subarry sum is : " + max);
    }
        

    public static void main (String[] args){
        int nums[] = {2,4,6,8};
        subarray(nums);
    }
}

