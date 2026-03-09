package top75Leetcode.PrefixSum;

public class PivotPoint {

    public int pivotIndex(int[] nums) {
        int sum = 0;
        int temp = 0;

        for (int num : nums) {
            sum += num;
        }

        for (int i = 0; i < nums.length; i++) {
            sum -= nums[i];
            if (sum == temp) {return i;}
            temp += nums[i];
        }
        return -1;
    }
    static void main() {

    }
}
