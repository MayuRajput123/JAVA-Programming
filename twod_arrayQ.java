import java.util.*;
public class twod_arrayQ {

    public static int count_7(int matrix[][],int key){
        int count  = 0;
        for(int i = 0 ; i < matrix.length; i++){
            for(int j =0 ; i < matrix[0].length; j++){
                if(key == matrix[i][j]);
                count++;
            }
        }
        return count;
    }
    public static void main(String args[]){
        //Scanner sc = new Scanner (System.in);

        // int matrix[][] = new int[2][3];
        // for(int i = 0 ; i < 2; i++){
        //     for(int j = 0 ; j < 3 ; j++){
        //         matrix[i][j] = sc.nextInt();
        //     }
        // }

        // for(int i = 0 ; i < 2; i++){
        //     for(int j = 0 ; j < 3 ; j++){
        //         System.out.print(matrix[i][j]+ " ");
        //     }
        //     System.out.println();
        // }

        int matrix[][] = {{4,7,8},
                          {8,8,7}};
        for(int i = 0 ; i < matrix.length; i++){
            for(int j = 0 ; j < matrix[0].length ; j++){
                System.out.print(matrix[i][j]+ " ");
             }                  
            System.out.println();
            
        }
        System.out.println(count_7(matrix, 7));
    }
}
