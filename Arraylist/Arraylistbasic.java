import java.util.ArrayList;

public class Arraylistbasic {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(4);
       
        //list.add(1,9);
        //Q reverse the list
        // System.out.println(list);
        // System.out.println(list.size());
        // for(int i = list.size() - 1; i >= 0; i--){
        //     System.out.print(list.get(i)+" ");
        // }

        int max = Integer.MIN_VALUE;
        for(int i = 0; i < list.size(); i++){
            if(max < list.get(i)){
                max = list.get(i);
            }
            
        }
        System.out.println(max);

        // //get function
        // int el = list.get(2);
        // System.out.println(el);

        // //remove el
        // list.remove(2);
        // System.out.println(list);

        // //set element at intex
        // list.set(2,10);
        // System.out.println(list);

        // //contain element
        // System.out.println(list.contains(10));
        // System.out.println(list.contains(13));


    }
}
