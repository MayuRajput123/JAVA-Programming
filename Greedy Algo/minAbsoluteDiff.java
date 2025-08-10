import java.util.*;
public class minAbsoluteDiff {
    public static void main(String args[]){
        int a[]={4,2,3};
        int b[] = {2,3,1};

        Arrays.sort(a);
        Arrays.sort(b);

        int minDiff = 0;

        for(int i = 0; i < a.length;i++){
            minDiff += Math.abs(a[i] - b[i]);
        }
        System.out.println("Absolute diff. is :"+minDiff);
    }
}