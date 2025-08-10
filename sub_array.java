public class sub_array {

    public static void sub_array(int array[]){
        int ts = 0;
        int sum = 0;
        int curr_sum = 0;
        int sum_larger = Integer.MIN_VALUE;
        int sum_smaller = Integer.MAX_VALUE;
        
        for(int i = 0; i < array.length; i++){
            int start = i;

            for(int j = i ; j < array.length; j++){
                int end = j;
                curr_sum = 0;

                for(int k = start ; k <= end; k++){
                    System.out.print(array[k]+" " );
                    curr_sum += array[k]; //subarray sum
                }
                ts ++;
                System.out.println("The sum is :"+curr_sum);
                System.out.println();
                if(sum_larger < curr_sum){
                    sum_larger = curr_sum;
                }
                if(sum_smaller > curr_sum){
                    sum_smaller = curr_sum;
                }
            }
            System.out.println();
        }
        System.out.println("the total sub array is : "+ts);
        System.out.println("the maximum sum  is : "+sum_larger);
        System.out.println("the minimum sum  is : "+sum_smaller);


    }
    public static void main(String args[]){
        int array[] = {1,-2,6,-1,3};
        sub_array(array);
    }
}
