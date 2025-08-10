
// import java.util.*; 

// public class containerwithmaxwater {
//     public static int storewater(ArrayList<Integer> height ){
//         int maxwater = 0;
//         int lp = 0;
//         int rp = height.size()-1;
//         while(lp < rp){
//             //cal water area
//             int ht = Math.min(height.get(lp),height.get(rp));
//             int width = rp - lp;
//             int currwater = ht * width;
//             maxwater = Math.max(maxwater,currwater);

//             //update pointer
//             if(height.get(lp)<height.get(rp)){
//                 rp--;
//             }
//             else{
//                 lp++;
//             }
//         }
//         return maxwater;
//     }
//     public static void main(String args[]){
//         ArrayList<Integer> height = new ArrayList<>();
//         height.add(1);
//         height.add(8);
//         height.add(6);
//         height.add(2);
//         height.add(5);
//         height.add(4);
//         height.add(8);
//         height.add(3);
//         height.add(7);
//         System.out.print(storewater(height));

//     }
// }

import java.util.*;

public class containerwithmaxwater {
    public static int storeWater(ArrayList<Integer> height) {
        int maxWater = 0; // Initialize maxWater to 0
        int lp = 0;       // Left pointer starts at the beginning
        int rp = height.size() - 1; // Right pointer starts at the end

        while (lp < rp) {
            // Calculate the current height and width
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp - lp;

            // Calculate the current water area
            int currWater = ht * width;

            // Update maxWater if the current area is larger
            maxWater = Math.max(maxWater, currWater);

            // Move the pointer corresponding to the smaller height
            if (height.get(lp) < height.get(rp)) {
                lp++; // Move the left pointer forward
            } else {
                rp--; // Move the right pointer backward
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(storeWater(height)); // Output the result
    }
}

