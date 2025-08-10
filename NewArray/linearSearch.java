import java.util.*;

public class linearSearch {

    public static int linearSearch(int nums[], int key){
        for(int i = 0; i <nums.length ; i++){
            if(  nums[i] ==  key){
                return i;
            }

        }
        return -1;
    }

    public static int largest_num(int nums[]){
        int largest_num = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i ++){
            if(largest_num < nums[i]){
                largest_num = nums[i];
            }
        } 

        return largest_num;
    }
    public static void main(String[] args) {
        int nums[] = {2,7,9,5,6,12,45,11};
        int key = 5 ;
        int index = linearSearch(nums, key);
        if(index == -1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element found at index " + index);
        }

        System.out.println(largest_num(nums));
    }
    
}
