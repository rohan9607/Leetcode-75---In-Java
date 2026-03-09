package top75Leetcode.GraphBFS;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class NearestExitOfMaze {
    public static int nearestExit(char[][] maze, int[] entrance) {
        int rowLength = maze.length;
        int colLength = maze[0].length;
        Queue<ArrayList<Integer>> q = new LinkedList<>();
        boolean[][] visited = new boolean[maze.length][maze[0].length];

        visited[entrance[0]][entrance[1]] = true;
        ArrayList<Integer> start = new ArrayList<>();
        start.add(entrance[0]);
        start.add(entrance[1]);
        start.add(0); // ADD: step counter
        q.add(start);

        int[][] equations = new int[][]{
                {-1,0},
                {1,0},
                {0,1},
                {0,-1},
        };

        while(!q.isEmpty()){
            ArrayList<Integer> current = q.poll();
            int i = current.get(0);
            int j = current.get(1);
            int steps = current.get(2); // ADD: get current steps

            System.out.println("Index : " + i + " " + j + " Data: " + maze[i][j]);

            for (int[] eq : equations){
                int dx = i + eq[0];
                int dy = j + eq[1];

                if (dx >= 0 && dx < rowLength && dy >= 0 && dy < colLength
                        && !visited[dx][dy] && maze[dx][dy] == '.') {

                    // MOVED: Check if this is an exit BEFORE adding to queue
                    boolean isOnBorder = (dx == 0 || dx == rowLength - 1 ||
                            dy == 0 || dy == colLength - 1);
                    boolean isNotEntrance = !(dx == entrance[0] && dy == entrance[1]);

                    if (isOnBorder && isNotEntrance) {
                        return steps + 1; // CHANGED: Return immediately with actual steps
                    }

                    visited[dx][dy] = true; // MOVED: Mark visited when adding to queue
                    ArrayList<Integer> nextIndx = new ArrayList<>();
                    nextIndx.add(dx);
                    nextIndx.add(dy);
                    nextIndx.add(steps + 1); // ADD: increment step counter
                    q.add(nextIndx);
                }
            }
        }

        return -1; // CHANGED: Return -1 if no exit found
    }
    static void main() {
        char[][] maze = {
                {'+', '+', '.', '+'},
                {'.', '.', '.', '+'},
                {'+', '+', '+', '.'}
        };

        System.out.println(nearestExit(maze, new int[]{1,0}));
    }
}
