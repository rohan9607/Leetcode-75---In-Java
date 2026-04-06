package top75Leetcode.GraphBFS;

import java.util.*;

public class BFS {

        public static void breadthFirstSearch (List<List<Integer>> graph){
            int size = graph.size();
            boolean[] visited = new boolean[size];
            Deque<Integer> queue = new ArrayDeque<>();

            visited[0] = true;
            queue.add(0);

            while (!queue.isEmpty()){
                int current = queue.poll();
                System.out.print(current + " ");
                for (int i = 0; i < graph.get(current).size(); i++){
                    int key = graph.get(current).get(i);
                    if (!visited[key]){
                        visited[key] = true;
                        queue.add(key);
                    }
                }
            }
        }
        public static void main(String[] args){
            // List of List representation (Adjacency List)
            List<List<Integer>> rooms = new ArrayList<>();

            // Vertex 0: Connected to 2, 3, 4 (Degree 3)
            rooms.add(Arrays.asList(2, 3, 4));

            // Vertex 1: Connected to 2, 4 (Degree 2)
            rooms.add(Arrays.asList(2, 4));

            // Vertex 2: Connected to 0, 1, 3 (Degree 3)
            rooms.add(Arrays.asList(0, 1, 3));

            // Vertex 3: Connected to 0, 2 (Degree 2)
            rooms.add(Arrays.asList(0, 2));

            // Vertex 4: Connected to 0, 1 (Degree 2)
            rooms.add(Arrays.asList(0, 1));

            breadthFirstSearch(rooms);
            // Print the graph structure
//            for (int i = 0; i < rooms.size(); i++) {
//                System.out.println("Vertex " + i + " is connected to: " + rooms.get(i));
//            }

        }
}

