package top75Leetcode;
import java.util.Arrays;

public class DynamicProgrammingMultiD {
    /**
     From your drawing, you noticed something like:

     From (2,1) going Right → (2,2) → destination

     From (1,2) going Down → (2,2) → destination

     So you are thinking:

     maybe I should memorize these cases

     But the real insight is slightly different.

     You do not memorize moves.

     You memorize the number of paths from a position.

     1 1 1
     1 2 3
     1 3 6

     */
    public static int helper(int m, int n, int x, int y, int[][] dp) {

        // Out of bounds
        if (x >= m || y >= n) {
            return 0;
        }

        if(dp[x][y] != -1){
            return dp[x][y];
        }
        // Reached destination
        if (x == m - 1 && y == n - 1) {
            return 1;
        }


        // Move Right
        int right = helper(m, n, x, y + 1, dp);

        // Move Down
        int down = helper(m, n, x + 1, y, dp);

        dp[x][y] = right + down;

        return dp[x][y];
    }
    public static int uniquePaths(int m, int n) {
        int[][] arr = new int[m][n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(arr[i], -1);
        }
        return helper(m, n, 0, 0, arr);
    }
    static void main() {
        System.out.println(uniquePaths(3, 3) );
    }
}
