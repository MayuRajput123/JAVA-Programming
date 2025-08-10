public class bitmanuplation {

    public static void oddoreven(int n){
        int bitmask = 1;   
       if((n & bitmask )== 0){
        System.out.println("Even Number");
       } 
       else{
        System.out.println("Odd Number");
       }
    }

        public static int getIthbit(int n, int i ){
            int bitmask = 1<<i;
            if((n & bitmask) == 0){
                return 0;
            }
            else{
                return 1;
            }
        }
        public static int setIthbit(int n, int i ){
            int bitmask = 1<<i;
           return bitmask | n;
        }
        public static int clearIthbit(int n, int i ){
            int bitmask = ~(1<<i);
           return bitmask & n;
        }
        public static int updateIthbit(int n, int i ,int newbit){
        //    if(newbit == 0){
        //     return clearIthbit(n, i);
        //    }
        //    else{
        //     return setIthbit(n, i);
        //    }

        n = clearIthbit(n, i);
        int bitmask = newbit<<i;
        return n | bitmask;
    }
    public static int clearlastIthbit(int n, int i ){
        int bitmask = ((~0)<<i); // -1<<i;
       return n & bitmask;
    }

    public static int clearrangeofbithbit(int n, int i,int j ){
        int bitmaskofJ = ((~0)<<(j+1)); // -1<<i;
        int bitmaskofI =  (1<<i)-1;
        int bitmask = bitmaskofI | bitmaskofJ;
        return bitmask & n;
    }

    public static boolean ispowerof2(int n ){
        return(n&(n-1))==0;
    }


    public static int countsetbit(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){//check for LSB
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    public static int fastexpontion(int a,int n){// for a^n
        int ans = 1;
        while(n > 0){
            if((n & 1) != 0){//check for LSB
                ans = ans * a;
            }
            a = a*a;
            n = n>>1;
        }
        return ans;
    }
    public static void main(String args[]){
        // oddoreven(12);
        // oddoreven(13);
        //System.out.println(getIthbit(10, 2 ));
        //System.out.println(clearIthbit(10, 1   ));
        //System.out.println(clearlastIthbit(15, 2));
        //System.out.println(clearrangeofbithbit(10, 2,4));
        //System.out.println(ispowerof2(8));
        System.out.println(fastexpontion(3,5));
    }
}
