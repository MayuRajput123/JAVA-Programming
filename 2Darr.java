import java.util.*;
public class 2Darr {

    public static void main(String args[]){
        int arr[][] = new int[3][3];
        int m = matrix.length, n = matrix[0].length;
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n ; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n ; j++){
                System.out.print( matrix[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}


