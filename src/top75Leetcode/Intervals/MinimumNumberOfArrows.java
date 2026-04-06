package top75Leetcode.Intervals;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MinimumNumberOfArrows {


    // why Arraows = 1, because you are always gonna burst one ballon
    // ex. i = 1 means u already burst 0th one, you just check if current index
    // balloon can be burst, if current index is overlapping means it has burst
    // otherwise its a new ballon and burst it means arrows++ and check if next to it
    // is burst or not
    public static int findMinArrowShots(int[][] points) {
        if (points.length <= 1) return points.length;  // Edge case: 0 or 1 balloon

        Arrays.sort(points, (a, b) -> {
            int compareLast = Integer.compare(a[1], b[1]);
            if (compareLast == 0) {
                return Integer.compare(a[0], b[0]);
            }
            return compareLast;
        });

        int currentEnd = points[0][1];
        int arrows = 1;  // Changed from count = 0

        for (int i = 1; i < points.length; i++){
            int start = points[i][0];
            int end = points[i][1];

            if (start > currentEnd){  // Changed from
                arrows++;  // Changed from count++
                currentEnd = end;  // Moved update here
            }
            // else: current arrow still works
        }

        return arrows;  // Changed from count
    }
    static void main() {
        int[][] arr = { {1, 2}, {4, 5}, {1, 5} };
        int[] dp = new int[10];
        System.out.println(Arrays.toString(dp));
    }

}
