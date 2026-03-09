package top75Leetcode.GraphBFS;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class RotttedOranges {
    public static int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int row = grid.length;
        int col = grid[0].length;
        int freshOranges = 0;
        int minutes = 0;
        int[][] equations = new int[][]{{-1,0}, {1, 0}, {0, -1}, {0, 1}};
        int count = 0;

        for (int i = 0; i < row; i++){
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 2){
                    q.add(new int[]{i, j});
                }
                else if(grid[i][j] == 1){
                    freshOranges++;
                }
            }
        }

        if (freshOranges == 0) return 0;

        while (!q.isEmpty()){
            int[] position = q.poll();
            int i = position[0];
            int j = position[1];
            boolean rotted = false;

            for (int[] eq : equations){
                int dx = i + eq[0];
                int dy = j + eq[1];

                if (dx >= 0 && dx < row && dy >= 0 && dy < col && grid[dx][dy] == 1){
                    if (grid[i][j] == 2){
                        grid[dx][dy] = 2;
                        freshOranges--;
                        rotted = true;
                        q.add(new int[]{dx,dy});
                    }
                }
            }
            if (rotted) minutes++;
        }



        return freshOranges == 0 ? minutes : -1;
    }

    static void main() {
        int[][] grid = {{2,1,1},{1,1,0},{0,1,1}};
        System.out.println(orangesRotting(grid));
    }
}
