package top75Leetcode.TwoPointers;

public class ContainerWithMostWater {
    public static int maxArea(int[] height) {
        if (height.length == 0 || height.length == 1) return 0;
        int i = 0, j = height.length - 1;
        int width = height.length - 1;
        int maxArea = 0;
        while(i != j){
           int area = width * Math.min(height[i], height[j]);
           maxArea = Math.max(maxArea, area);
           if(height[i] < height[j]){
               i++;
               width--;
           } else if (height[i] == height[j]) {
               i++;
               j--;
               width -= 2;
           } else{
               j--;
               width--;
           }
        }

        return maxArea;

    }
    static void main() {
            int[] arr = {1,8,6,2,5,4,8,3,7};
            int maxArea = maxArea(arr);
            System.out.println(maxArea);

    }
}
