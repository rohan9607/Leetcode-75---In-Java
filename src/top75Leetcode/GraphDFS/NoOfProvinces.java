package top75Leetcode.GraphDFS;

public class NoOfProvinces {
    public static void dfs(int[][] isConnected, int i , int j, int rowLength, int colLength){
        if (i < 0 || j < 0 || i >= rowLength || j >= colLength || isConnected[i][j] == 0){
            return;
        }
        if (isConnected[i][j] == 1){
            isConnected[i][j] = 0;
        }
        dfs(isConnected, i + 1, j, rowLength, colLength);
        dfs(isConnected, i, j + 1, rowLength, colLength);
        dfs(isConnected, i - 1, j, rowLength, colLength);
        dfs(isConnected, i, j - 1, rowLength, colLength);
    }
    public static int findCircleNum(int[][] isConnected) {
        int row = isConnected.length;
        int columns = isConnected[0].length;
        int count = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < columns; j++) {
                if (isConnected[i][j] == 1){
                    dfs(isConnected, i, j, row, columns);
                    count++;
                }
            }
        }
        return count;
    }
    static void main() {
        int[][] matrix = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };

        System.out.println(findCircleNum(matrix));
    }
}
