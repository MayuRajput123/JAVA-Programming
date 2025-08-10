
public class reverse_array {

    public static void reverse_array(int array[]){
        int first = 0 ,last = array.length - 1;

        while (first < last) {
            int temp = array[last];
            array[last] = array[first];
            array[first] = temp;

            first++;
            last--;
        }
    }
    
    public static void main(String args[]){
        int array[] = { 2,4,6,8,10,12,14,16,18,20};
        reverse_array(array);

        //print the array
        for(int i = 0; i <= array.length-1; i++){
        System.out.print(array[i]+" " );
        }
         
    }
       
}
