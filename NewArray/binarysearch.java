import java.util.*;

public class binarysearch {

    public static int binary_search(int nums[], int key){   
        int start = 0, end = nums.length -1;
        while( start <= end){
            int mid =(start + end)/2;
            if(key == nums[mid]){
                return mid;
            }
            if(key < nums[mid]){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int nums[] = {2,4,6,8,10,12,14,16,18,20};
        int key = 14;
        System.out.println("element found at "+ binary_search(nums,key));
    }
}
