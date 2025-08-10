import java.util.*;
public class Itineary {

    public static char getStart(HashMap<Character,Character> tic){
        HashMap<Character,Character> revMap = new HashMap<>();

        for(Character key : tic.keySet()){
            revMap.put(tic.get(key),key);
        }
        for(Character key : tic.keySet()){
            if(!revMap.containsKey(key)){
                return key;
            }
        }
        return ' ';
    }
    public static void main(String args[]){
         HashMap<Character,Character> tic = new HashMap<>();
         tic.put('c','b');
         tic.put('m','d');
         tic.put('g','c');
         tic.put('d','g');
         Character start = getStart(tic);
         System.out.print(start);
         for(Character key : tic.keySet()){
            System.out.print("->" + tic.get(start));
            start = tic.get(start);

         }
         System.out.println();
    }
}
