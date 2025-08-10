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
// //pair sum2 for sorted rotated arra
//     public static boolean pairsum2(ArrayList<Integer> list,int target){
//         int pivotpoint = -1;
//         for(int i = 0; i < list2.size(); i++){
//             if(list2.get(i) > list2.get(i+1)){
//                 pivotpoint = i;
//                 break; 
//             }
//         }
//         int lp = pivotpoint+1;
//         int n = list.size();
//         int rp = pivotpoint;
//         while(lp != rp){
//             //case 1
//             if(list.get(lp) + list.get(rp) == target){
//                 return true;
//             }
//             //case 2
//             else if(list.get(lp) + list.get(rp) < target){
//                 lp = (lp + 1) % n;
//             }
//             else{
//                 //case 3
//                 rp = (n + rp - 1) % n;
//             }
//         }
//         return false;
//     }
