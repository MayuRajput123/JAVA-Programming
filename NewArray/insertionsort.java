import java.util.*;
public class insertionsort{
public static void insertionsort(int arr[]){

    for(int i = 1; i <arr.length-1 ; i++){
        int curr = arr[i];
        int prev = i-1;
        //finding out the correct position to insert
        while (prev >= 0 && arr[prev] > curr) {
            arr[prev+ 1] = arr[prev];
            prev--;
        }
        //insertion
        arr[prev+1] =curr;
    }
}



public static void countingsort(int arr[]){
    int largest = Integer.MIN_VALUE;
    for(int i = 0;i<arr.length;i++){
        largest = Math.max(largest,arr[i]);
    }

    int count[] = new int [largest + 1];
    for(int i = 0; i <arr.length; i++){
        count[arr[i]]++;
    }

    int j = 0;
    for(int i = 0; i < count.length; i++){
        while(count[i] > 0);{
            arr[j] = i;
            j++;
            count[i]--;
        }
    }
}

public static void printarr(int arr[]){

    for(Integer i=0; i < arr.length ; i++){
        System.out.print(arr[i] + " ");
    }
    //System.out.print();
}
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        //insertionsort(arr);
        //Arrays.sort(arr,Collections.reverseOrder());
        
        countingsort(arr);
        printarr(arr);

    }
}
