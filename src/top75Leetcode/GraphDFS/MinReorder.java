package top75Leetcode.GraphDFS;

import java.util.ArrayList;
import java.util.List;

public class MinReorder {

//    If we draw right graph and given graph representation besides
//    We get that, ex.
//    [[0,1],[1,3],[2,3],[4,0],[4,5]]
    /*
    *       0 → 1 should be 1 → 0 ❌
            1 → 3 should be 3 → 1 ❌
            2 → 3 already correct ✓
            4 → 0 already correct ✓
            4 → 5 should be 5 → 4 ❌
            *
            because we already visit the node 1 and node 3 and node 5 before we start visit at last
            means
            original graph should be
            1 → 0
            3 → 1
            2 → 3
            4 → 0
            5 → 4
            Hence we should start visiting from 1 but start vising from 0 hence we already visit the nodes
            that should be supposed to be visted later and visited becomes true
            we visit the node 5 while visiting the 4 and we do changes++
            hence later we visit node 5 we have node 4 that is supposed to be visit but it is already visited
    * */
    public static int dfs(int city, List<List<int[]>> graph, boolean[] visited){
        visited[city] = true;
        int changes = 0;

        for(int[] edge : graph.get(city)){
            int neighbour = edge[0];
            int needsReverse = edge[1];

            if (!visited[city]){
                changes += needsReverse;
                changes += dfs(neighbour, graph, visited);
            }
        }

        return changes;
    }
        public static int minReorder(int n, int[][] connections) {
            int fix = 0;
            List<List<int[]>> list = new ArrayList<>();
//        Generate the Graph representation using this matrix
            for (int i = 0; i< connections.length; i++){
                int[] arr = connections[i];
                int from = arr[0];
                int to = arr[1];
                list.get(from).add(new int[]{to, 1});
                list.get(to).add(new int[]{from, 0});
            }
            boolean[] visited = new boolean[n];
            return dfs(0, list, visited);


    }
    static void main() {
        int[][] matrix = {
                {1, 0},
                {1, 2},
                {3, 2},
                {3, 4}
        };

        System.out.println(minReorder(5,matrix));
    }
}
