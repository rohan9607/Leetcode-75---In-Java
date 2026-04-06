package top75Leetcode.Intervals;

import java.util.Arrays;

public class NonOverlappingIntervals {
    public static int eraseOverlapIntervals(int[][] data) {
        if (data.length <= 1) return 0;
        Arrays.sort(data, (a, b) -> {
            int compareLast = Integer.compare(a[a.length - 1], b[b.length - 1]);

            if (compareLast == 0) {
                return Integer.compare(a[0], b[0]);
            }

            return compareLast;
        });

        int currentEnd = data[0][1];
        int count = 0;
        for (int i = 1; i < data.length; i++){
            int start = data[i][0];
            int end = data[i][1];

            if (start < currentEnd){
                count++;
            }
            else{
                currentEnd = end;
            }
        }

        return count;
    }
    static void main() {
        // 1. Define the array
        int[][] data = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};

        // 2. Sort by the last index (index 1 in this case) ascending
        eraseOverlapIntervals(data);
        // 3. Print the result
        System.out.println(Arrays.deepToString(data));
    }
}
