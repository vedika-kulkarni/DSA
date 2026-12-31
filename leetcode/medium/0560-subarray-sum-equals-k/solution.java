
import java.util.*;

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        // Prefix sum 0 occurs once initially
        map.put(0, 1);

        for (int i = 0; i < nums.length; i++) {

            // Calculate running sum
            sum += nums[i];

            // Check whether sum - k exists
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            // Store current prefix sum
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
