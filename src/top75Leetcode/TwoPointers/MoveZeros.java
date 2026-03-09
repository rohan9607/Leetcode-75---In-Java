package top75Leetcode.TwoPointers;

import java.util.Arrays;

public class MoveZeros {

    public static void moveZeroes(int[] nums) {
        int i  = 0;
        int ptr = 0;
        int width = 0;
        while(i < nums.length){
            if(nums[i] == 0){
                width++;
            }
            else{
                int temp = nums[i];
                nums[i] = nums[ptr];
                nums[ptr] = temp;

                ptr = i - width + 1;
            }
            i++;
        }

        System.out.println(Arrays.toString(nums));
    }
    static void main() {
        int[] arr = {1,0,0,3,12};
        moveZeroes(arr);
    }
}
