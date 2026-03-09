package top75Leetcode.SlidingWindows;

public class LongestSubarrayofOneAfterDeletingOneElement {
    public static int longestSubarray(int[] nums) {
        int left = 0;
        int right = 0;
        int i = 0;
        int max = 0;
        while(i < nums.length){
            if(nums[i] == 0){
                i++;
                while(i < nums.length && nums[i] == 1){
                    right++;
                    i++;
                }

                max = Math.max(max, right + left);
                left = right;
                right = 0;
            }
            else{
                left++;
                i++;
            }
        }

        if (left > nums.length - 1) return left;

        return max;
    }

    static void main() {
        int[] nums = new int[] {0,1,1,1,0,1,1,0,1};
        System.out.println(longestSubarray(nums));
    }
}
