public class recursion{
    public static void increasing(int n){
        if(n == 1){
            System.out.println(n+" ");
            return;
        }
        increasing(n -1);
        System.out.println(n+" ");
    }

    public static int factorial(int n){
        if(n == 0){
            return 1;
        }
        // int fnm1 = factorial(n - 1);
        int fn = n * factorial(n - 1);
        return fn;
    }

    public static int sum(int n){
        if(n == 1){
            return 1;
        }
        int sum = n + sum(n - 1);
        return sum;
    }

    public static int fibo(int n){
          if(n == 0){
            return n;
          }
          if(n == 1){
            return n;   
            }
          int fibnm1 = fibo(n - 1);
          int fibnm2 = fibo(n - 2);
          int fib = fibnm1 + fibnm2;
          return fib;
    }

    public static boolean issorted(int arr[],int i){
        
        if (i == arr.length - 1) {
            return true;
        }if(arr[i] > arr[i + 1]){
            return false;
        }
        return issorted(arr, i + 1);
    }

    public static int firstoccc(int arr[], int idx, int key){
        if(idx == arr.length - 1){
            return -1;
        }
        if(arr[idx] == key){
            return idx; 
        }
        return firstoccc(arr, idx + 1, key);
    }

    public static int lastoccc(int arr[], int idx, int key){
        if(idx == arr.length - 1){
            return -1;
        }
        int isfound = lastoccc(arr, idx + 1, key);
        if(arr[idx] == key && isfound == -1){
            return idx; 
        }
        return isfound;
    }

    public static int optimisepower(int a , int p){
        if(p == 0){
            return 1;
        }
        int halfpower = optimisepower(a, p/2);
        int halfpowersq = halfpower * halfpower;
        if(p % 2 != 0){
            halfpowersq = a * halfpowersq;
        }
        return halfpowersq;
    }
    public static void main(String[] args) {
        int n = 10;
        //increasing(n);
        //System.out.println(factorial(5));
        // 
        // System.out.println(fibo(20));
        // System.out.println(fibo(21));
        // System.out.println(fibo(22));
        // System.out.println(fibo(23));
        int arr[] = {1,5,7,9,46,45,12,5,6,46,78};
        //System.out.println(issorted(arr, 0));
        //System.out.println(lastoccc(arr, 0, 46));
        System.out.println(optimisepower(2, 5));
    }
}
