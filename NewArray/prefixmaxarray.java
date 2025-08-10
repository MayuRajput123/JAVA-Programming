public class prefixmaxarray {
    public static void subarray(int nums[]){
        int count = 0;
        int max = Integer.MIN_VALUE; 
        int prefix[] = new int[nums.length];
        prefix[0] = 0;

        //caalculaate prefix array
        for(int i = 1; i <nums.length ; i++){
            prefix[i] = prefix[i - 1] + nums[i];
        }
        
        for(int i = 0; i < nums.length; i++){
            for(int j = i; j < nums.length; j++){
                int sum = i == 0 ? prefix[j] : prefix[j] - prefix[i -1];
            
                // for(int k = i; k <= j; k++){
                
                //     System.out.print(nums[k]+" ");
                //     sum += nums[k];
                // }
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

