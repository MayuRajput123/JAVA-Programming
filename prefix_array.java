public class prefix_array {

    public static void prefixarray(int array[]){
       
       
        int curr_sum = 0;
        int sum_larger = Integer.MIN_VALUE;
        int sum_smaller = Integer.MAX_VALUE;

        int prefix[] = new int[array.length];
        prefix[0] = array[0];


        //calculate prifix array
        for(int i = 1; i < prefix.length; i++){
            prefix[i] = prefix[i - 1] + array[i];
        }


        for(int i = 0; i < array.length; i++){
            int start = i;

            for(int j = i ; j < array.length; j++){
                int end = j;
                curr_sum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

               
              
                if(sum_larger < curr_sum){
                    sum_larger = curr_sum;
                }
                if(sum_smaller > curr_sum){
                    sum_smaller = curr_sum;
                }
            }
            System.out.println();
        }
        
        System.out.println("the maximum sum  is : "+sum_larger);
        System.out.println("the minimum sum  is : "+sum_smaller);
    }
 
    public static void main(String args[]){
        int array[] = {1,-2,6,-1,3};
        prefixarray(array);
    }
}
// T.C = O(n^ 2)
    

