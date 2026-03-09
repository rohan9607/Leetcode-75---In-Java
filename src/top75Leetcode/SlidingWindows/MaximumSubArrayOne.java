package top75Leetcode.SlidingWindows;

public class MaximumSubArrayOne {
    public static double findMaxAverage(int[] nums, int k) {
        if(nums.length < k) return 0;
        double sum = 0;
        double maxAvg = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if(i > (k - 1) ){
                double avg = sum / k;
                maxAvg = Math.max(maxAvg, avg);
                sum -= nums[i - k];
                sum += nums[i];
            }
            else{
                sum += nums[i];
            }
        }

        maxAvg = Math.max(maxAvg, sum/k);
        return maxAvg;
    }

    static void main() {
        int[] nums = new int[] {1,12,-5,-6,50,3};
        System.out.println(findMaxAverage(nums, 4));
    }
}
