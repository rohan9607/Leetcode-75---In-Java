package top75Leetcode.HashMap;

import java.util.HashMap;

public class EqualRowColumnPairs {
    public static int equalPairs(int[][] grid) {
        int count = 0;
        HashMap<String, Integer> map = new HashMap<>();
//        Go row wise
        for (int i = 0; i < grid.length; i++) {
            StringBuilder rowStr = new StringBuilder();
            for (int j = 0; j < grid[0].length; j++) {
                rowStr.append(grid[i][j]).append("#");
            }
            map.put(rowStr.toString(), map.getOrDefault(rowStr.toString(), 0) + 1);
        }

        for (int i = 0; i < grid.length; i++) {
            StringBuilder rowStr = new StringBuilder();
            for (int j = 0; j < grid[0].length; j++) {
                rowStr.append(grid[j][i]).append("#");
            }
            if (map.containsKey(rowStr.toString())) {
                count += map.get(rowStr.toString());
            }
        }

        return count;
    }

    public int equalPairsOptimized(int[][] grid) {
        int count = 0;
        int n = grid.length;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (isEqual(grid, row, col)) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isEqual(int[][] grid, int row, int col) {
        for (int i = 0; i < grid.length; i++) {
            if (grid[row][i] != grid[i][col]) {
                return false;
            }
        }
        return true;
    }

    static void main() {
        int[][] myArray = {
                {3, 1, 2, 2},
                {1, 4, 4, 5},
                {2, 4, 2, 2},
                {2, 4, 2, 2}
        };

        System.out.println(equalPairs(myArray));
    }
}
