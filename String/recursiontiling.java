public class recursiontiling {
    public static int tiling(int n){
        //BC
        if(n == 0 || n == 1){
            return 1;
        }
        //vert c
        int vertc = tiling(n - 1);

        //hori c
        int horic = tiling(n - 2);

        return vertc + horic;
    }

    //friends pairing problem
    public static int friendspairing(int n){
        //base case
        if(n == 1 || n == 2){
            return n;
        }
        //choice
        int fnm1 = friendspairing(n- 1);
        //pair
        int fnm2 = friendspairing(n-2);
        int pairways = (n - 1) *fnm2;

        //total ways
        int totalways = fnm1 + pairways;
        return totalways;
    }

    //print binary string without 1 consequative

    public static void printbinstr(int n,int lastpalce, String str){
        //  
        // if(lastpalce == 0){
        //     printbinstr(n-1, 0, str.append("0"));
        //     printbinstr(n-1, 1, str.append("1"));
        // }
        // else{
        //     printbinstr(n-1, 0, str.append("0"));
        // }

        if(n == 0){
            System.out.println("");
            return;
        }
        printbinstr(n-1, 0, str+"0");
        if(lastpalce == 0){
            printbinstr(n-1, 1, str+"1");
        }
    }
    public static void main(String args[]){
        //System.out.println(tiling(4 ));
        //System.out.println(friendspairing(3 ));
        printbinstr(5, 0, "");
    }
}
