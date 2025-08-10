import java.util.*;

public class pairsum {
//     public static boolean pairsum(ArrayList<Integer> list2,int target2){
//         int lp = 0;
//         int rp = list.size() - 1;
//         while(lp != rp){
//             //case 1
//             if(list.get(lp) + list.get(rp) == target){
//                 return true;
//             }
//             //case 2
//             else if(list.get(lp) + list.get(rp) < target){
//                 lp++;
//             }
//             else{
//                 //case 3
//                 rp--;
//             }
//         }
//         return false;
//     }
//pair sum2 for sorted rotated arra
    public static boolean pairsum2(ArrayList<Integer> list2,int target2){
        int pivotpoint = -1;
        for(int i = 0; i < list2.size() -1; i++){
            if(list2.get(i) > list2.get(i+1)){
                pivotpoint = i;
                break; 
            }
        }
        int lp = pivotpoint+1;
        int n = list2.size();
        int rp = pivotpoint;
        while(lp != rp){
            //case 1
            if(list2.get(lp) + list2.get(rp) == target2){
                return true;
            }
            //case 2
            else if(list2.get(lp) + list2.get(rp) < target2){
                lp = (lp + 1) % n;
            }
            else{
                //case 3
                rp = (n + rp - 1) % n;
            }
        }
        return false;
    }


    public static void main(String args[]){
        // ArrayList<Integer> list = new ArrayList<>();
        // list.add(1);
        // list.add(2);
        // list.add(3);
        // list.add(4);
        // list.add(5);
        // list.add(6);
        // int target = 50 ;
        // System.out.println(pairsum(list, target));

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(11);
        list2.add(15);
        list2.add(6);
        list2.add(8);
        list2.add(3);
        list2.add(10);
        int target2 = 16;
        System.out.println(pairsum2(list2,target2));
    }
    
}
