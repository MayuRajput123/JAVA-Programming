import java.util.*;
public class twod_array {
    
    public static void search(int matrix[][],int key){
        for(int i = 0 ; i < matrix.length; i++){
            for(int j = 0 ; j < matrix[0].length ; j++){
                if(matrix[i][j] == key){
                    System.out.println("Element is found at (" +i+" "+j+")");
                }
            }
        }
        System.out.println("Element is not present in matrix");
    }

    public static void largest(int matrix[][]){
        int largestele = Integer.MIN_VALUE;
        for(int i = 0 ; i < matrix.length; i++){
            for(int j = 0 ; j < matrix[0].length ; j++){
                if(largestele < matrix[i][j]){
                   largestele = matrix[i][j]; 
                }
            }
        }
        System.out.println("The Largest element is "+largestele);
    }

    public static void smallest(int matrix[][]){
        int smallestele = Integer.MAX_VALUE;
        for(int i = 0 ; i < matrix.length; i++){
            for(int j = 0 ; j < matrix[0].length ; j++){
                if(smallestele > matrix[i][j]){
                   smallestele= matrix[i][j]; 
                }
            }
        }
        System.out.println("The Smallest element is "+smallestele);
    }
    public static void main(String args[]){
        int matrix[][] = new int [3][3];
        int n = matrix.length, m = matrix[0].length;

        Scanner sc = new Scanner(System.in);
    
        for(int i = 0 ; i < n; i++){
            for(int j = 0 ; j < m ; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        //display the array
        for(int i = 0 ; i < n; i++){
            for(int j = 0 ; j < m ; j++){
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
        search(matrix, 5);
        largest(matrix);
        smallest(matrix);
    }
}
