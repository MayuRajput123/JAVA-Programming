public class gridway {

    public static int gridWay(int a, int b, int m, int n){
        //bc
        if(a == m- 1 && b == n - 1){
            return 1;
        }
        else if(a == m || b == n){
            return 0;
        }

        //kam
        return gridWay(a+1, b, m, n) + gridWay(a, b+1, m, n);
        

    }
    public static void main(String args[]){
        int m = 3; 
        int n = 3;
        System.out.println(gridWay(0, 0, m, n));

    }
}
