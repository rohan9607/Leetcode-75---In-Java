package top75Leetcode.SlidingWindows;

public class MaxConsecutiveZerosTwo {

    public static int longestOnes(int[] nums, int k) {
        int tempK = 0;
        int max = 0;
        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                tempK++;
            }
            while (tempK > k) {
                if (nums[left] == 0) {
                    tempK--;
                }
                left++;
            }
            max = Math.max(max, i - left + 1);
        }

        return max;
    }

    static void main() {

        int[] arr = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
        int k = 3;
        System.out.println(longestOnes(arr, k));
    }
}
