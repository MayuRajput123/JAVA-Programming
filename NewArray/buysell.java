import java.util.*;
public class buysell {

    public static int buysell(int price[]){
        int BP = Integer.MAX_VALUE;
        //int SP = Integer.MIN_VALUE;
        int MaxP = 0;
        for(int i = 0 ; i < price.length ; i++){
            if(BP < price[i]){ //profit
               int P = price[i] - BP;
               MaxP = Math.max(MaxP,P);//todays profit
            }
            else{
               BP = price[i];
            }
           
            
        }
        return MaxP;
    }
    public static void main(String[] args){
        int price[] = {7,1,5,3,6,4};
        System.out.println("Profit is :"+buysell(price));
    }
}
