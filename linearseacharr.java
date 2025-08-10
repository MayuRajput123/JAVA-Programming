import java.util.*;

public class linearseacharr{
    public static int linearsearch(int numbers[],int key){

        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }

public static void linearsearchString( String menu[],String item){
    for( int i = 0 ; i < menu.length ; i++){
        if(menu[i] == item){
            System.out.println("Item is found at index "+i);
        }
    }
    System.out.println("Item is not present in menu");
} 
    public static void main(String args[]){
        int numbers[] = { 2,4,6,8,10,12,14,16};
        int key = 10;
         int index = linearsearch(numbers, key);
         if (index == -1){
            System.out.println("NOT FOUND");
         }
         else{
            System.out.println("Key is at index "+index);
         }
         String menu[] = {"tea","coffe","samosa"};
         String item = "samosa";
         linearsearchString(menu, item);
    }
}