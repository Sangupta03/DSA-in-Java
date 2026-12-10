import java.util.*;

class replaceElementsArray {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> hp = new HashMap<>();

        
        for (int i = 0; i < nums.length; i++) {
            hp.put(nums[i], i);
        }

        // Apply each operation sequentially in O(1)
        for (int[] o : operations) {
            int oldVal = o[0];
            int newVal = o[1];

            int idx = hp.remove(oldVal);
            nums[idx] = newVal;
            hp.put(newVal, idx);
        }

        return nums;
    }
}