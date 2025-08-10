import java.util.*;
public class staircase_search {

    public static boolean staircase_search(int matrix[][],int key){
        // int i = 0, j = matrix[0].length - 1; //row & column
        // while(i < matrix.length && j >= 0){
        //     if(key == matrix[i][j]){
        //         System.out.println("["+i+" "+j+']');
        //         return true;
        //     }
            // else if ( key < matrix[i][j]){
            //     j = j-1;            
            // }
            // else if(key > matrix[i][j]){
            //     i++;
            // }
        // }
        // System.out.println("Element is not found");
        // return false;       
        
        int i = matrix.length -1 , j = 0;

        while(j < matrix[0].length && i >=0){
            if(key == matrix[i][j]){
                System.out.println("["+i+" "+j+']');
                return true;
            }
            else if ( key < matrix[i][j]){
                i--;            
            }
            else if(key > matrix[i][j]){
                j++;
            }
        }
        System.out.println("Element is not found");
        return false; 
    }


    public static void main(String args[]){
        int matrix[][] = {{1,2,3,4},
                          {5,6,7,8}, 
                          {9,10,11,12},
                          {13,14,15,16}};
        staircase_search(matrix,16);
    }
}
