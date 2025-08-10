import java.util.* ;

public class bubble_sort {
    public static void bubble_sort(int array[]){
        for(int turn = 0; turn < array.length - 1 ;turn ++ ){
        
            for(int j = 0; j < array.length - 1 - turn; j++){
                if (array[j] > array[j+1]){
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp; 
                    
                }
            } 
           
        }
    }

    //selection sort

    public static void selectionsort(int array[]){
        for (int i = 0 ; i < (array.length - 1); i++){
            int minpos = i;
            for(int j = i+1; j < array.length; j++){
                if( array[minpos] > array[i]){
                    minpos = j;
                }
            }
            int temp = array[minpos];
            array[minpos] = array[i];
            array[i] = temp;
        }
        for( int i = 0; i<array.length ; i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }

    public static void insertion(int array[]){
        for(int i = 1; i < array.length; i++ ){
            int curr = array[i];
            int prev = i - 1;
            //finding out the correct position
            while(prev >= 0 && array[prev] > curr){
                array[prev + 1] = array[prev];
                prev--;
            }
            array[prev + 1] = curr;
        }
    }


    public static void countingsort(int array[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i < array.length; i++){
            largest = Math.max(largest,array[i]);
        }

        int count[] = new int [largest + 1];
        for(int i = 0; i < array.length; i++){
            count[array[i]]++;
        }
        //sorting
        int j  = 0;
        for(int i = 0; i <count.length; i++){
            while(count[i] > 0) {
                array[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void printarray(int array[]){
        for( int i = 0; i<array.length ; i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int array[] = {1,4,3,2,7};
        //selectionsort(array);
        //bubble_sort(array);
        //insertion(array);
        // Arrays.sort(array,0,3);
        // printarray(array);
        // Arrays.sort(array,0,3,Collections.reverseOrder());
        // printarray(array);
        countingsort(array);
        printarray(array);
    }
}
