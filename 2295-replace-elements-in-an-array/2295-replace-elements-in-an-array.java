
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store value -> index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Process operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            // Find the current index of oldValue
            int index = map.get(oldValue);

            // Replace the value in the array
            nums[index] = newValue;

            // Store the new value's index
            map.put(newValue, index);
        }

        return nums;
    }
}
