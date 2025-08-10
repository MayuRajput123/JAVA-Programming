import java.util.*;
public class largestSub {
    public static void main(String aargs[]){
        int arr[] = {15,-2,2,-8,1,7,10,23};
        HashMap<Integer,Integer> map = new HashMap<>();
        //sum idx

        int sum = 0;
        int len = 0;

        for(int j = 0 ; j <arr.length; j++){
            sum += arr[j];
            if(map.containsKey(sum)){
                len = Math.max(len,j-map.get(sum));
            }else{
                map.put(sum,j);
            }

        }
        System.out.println(len);
    }
}
