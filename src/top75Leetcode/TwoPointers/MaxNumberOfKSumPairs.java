package top75Leetcode.TwoPointers;

import java.util.HashMap;

public class MaxNumberOfKSumPairs {

    public static int maxOperations(int[] nums, int k) {
        int n = nums.length;
        if(n <= 1) return 0;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            int sub = k - nums[i];
            if(!map.containsKey(sub)){
                if(map.containsKey(nums[i])){
                    map.put(nums[i], map.get(nums[i]) + 1);
                }
                else{
                map.put(nums[i], 1);
                }
            }
            else{
                if(map.get(sub) > 1){
                    map.put(sub, map.get(sub) - 1);
                }
                else{
                    map.remove(sub);
                }
                count++;
            }


        }

        return count;
    }
    static void main() {
        int[] arr = {2,2,2,3,1,1,4,1};
        int k = 5;
        System.out.println(maxOperations(arr, k));
    }
}
