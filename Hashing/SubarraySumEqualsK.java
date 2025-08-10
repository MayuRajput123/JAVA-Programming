import java.util.*;

public class SubarraySumEqualsK {
    public static void main(String args[]) {
        int arr[] = {10, 2, -2, -20, 10};
        int k = -10;

        HashMap<Integer, Integer> map = new HashMap<>();

        // Initialize map with 0 sum having a count of 1
        map.put(0, 1);
        int sum = 0;
        int ans = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];

            // Check if (sum - k) exists in the map
            if (map.containsKey(sum - k)) {
                ans += map.get(sum - k);
            }

            // Update the map with the current sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Number of subarrays with sum " + k + ": " + ans);
    }
}
