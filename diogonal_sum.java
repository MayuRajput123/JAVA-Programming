import java.util.*;
public class diogonal_sum {
    public static int diogonal_sum(int matrix[][]){      //O(n^2)
        int sum = 0;
        // for(int i = 0; i < matrix.length; i++){
        //     for(int j = 0; j < matrix.length; j++){
        //         if(i == j){
        //             sum += matrix[i][j];   //primary digonal
        //         }

        //         else if( i + j == matrix.length -1){
        //             sum += matrix[i][j];
        //         }
        //     }
        // }
        for(int i = 0; i < matrix.length; i++){  //O(nn)
            //p.d
            sum += matrix[i][i];
            //s.d
            if(i != matrix.length-1-i){
                sum += matrix[i][matrix.length-1-i];  ///i + j = n -1
            }
        }
        return sum;
    }

    public static void main(String args[]){
        int matrix[][] = {{1,2,3,4},
                          {5,6,7,8}, 
                          {9,10,11,12},
                          {13,14,15,16}};
        System.out.println(diogonal_sum(matrix));
    }
}
