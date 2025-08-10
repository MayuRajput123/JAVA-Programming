import java.util.Scanner;

public class prime {
    public static boolean isprime(int n){
        for(int i = 2; i < n; i++){
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }

    public static void printprime(int num){
        int count = 0;
        for(int i = 2; count <= num ; i++){
            if(isprime(i)){6
                System.err.println(i);
                count++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int x = sc.nextInt();
        printprime(x);
    }
}