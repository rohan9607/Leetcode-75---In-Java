package google.easy;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class TwoSum {
    public static int[] twoSumOnePass(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }
        return new int[] {};
    }

    public static int[] twoSum2(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {

            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int compliment =  target - nums[i];
            if (map.containsKey(compliment) && (map.get(compliment) != i)) {
                return new int[]{map.get(target - nums[i]), i};
            }
        }
        return null;
    }

    public static void main() {
        int [] arr = {2,7,11,15};
        System.out.println(Arrays.toString(twoSum2(arr, 26)));

    }
}
