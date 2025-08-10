
public class nqueens {

    public static boolean issafe(char board[][],int row,int col){
        //vertical up
        for(int i = row - 1; i >= 0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }
        //diagonal up left
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {  // Corrected from `for(int i = row - 1,int j = col - 1 ; i >= 0 , j >= 0; i--,j--)`
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        //diagonal up right
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {  // Corrected from `for(int i = row - 1,int j = col + 1 ; i >= 0 , j < board.length; i--,j++)`
            if(board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }

    // public static void nqueens(char board[][], int row){
    //     //BC
    //     if(row == board.length){
    //         //printboard(board);
    //         count++;
    //         return;
    //     }

    //     //collom loop
    //     for(int j = 0; j < board.length; j++){
    //         if(issafe(board,row,j)){
    //             board[row][j] = 'Q';
    //             nqueens(board, row+1);
    //             board[row][j] = 'X';
    //         }
    //     }
    // }

    public static boolean nqueens(char board[][], int row){
        //BC
        if(row == board.length){
            //printboard(board);
            count++;
            return true;
        }

        //collom loop
        for(int j = 0; j < board.length; j++){
            if(issafe(board,row,j)){
                board[row][j] = 'Q';
                if(nqueens(board, row+1)){
                    return true;
                }
                board[row][j] = 'X';
            }
        }
        return false;
    }

    public static void printboard(char board[][]){
        System.out.println("-----------chess-board----------");
        for(int i= 0; i<board.length;i++){

            for(int j= 0; j<board.length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();

        }
    }

    static int count = 0;

    public static void main(String args[]){
        int n= 4;
        char board[][] = new char[n][n];

        //initialize
        for(int i =0; i < n; i++){
            for(int j = 0; j < n; j++){
                board[i][j] = 'X';
            }
        }
        // nqueens(board,0);
        // System.out.println("total ways to count :"+count);
        if(nqueens(board, 0)){
            System.out.println("Solution is Possible");
            printboard(board);
        }
        else{
            System.out.println("Solution is not possible");
        }
    }
}
