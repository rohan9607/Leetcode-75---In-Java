package top75Leetcode.DynamicProgrammingOneD;

import java.util.Arrays;

public class DominoTrimino {
    int[][] dp;
    double MOD = 1e9+7;

    int helper(int r1, int r2){
        if (r1 == 0 && r2 == 0) return 1;
        if(r1 <= 0 || r2 <= 0) return 0;
        if(dp[r1][r2] != -1) return dp[r1][r2];

        long count = 0;
        if(r1 == r2){
            count += helper(r1 - 2, r2 - 2);
            count += helper(r1 - 1, r2 - 1);
            count += helper(r1 - 1, r2 - 2);
            count += helper(r1 - 2, r2 - 1);
        }
        else if(r1 > r2){
            count += helper(r1 - 2, r2);
            count += helper(r1 - 2, r2 - 1);
        }
        else{
            count += helper(r1, r2 - 2);
            count += helper(r1 - 1, r2 - 2);
        }

        return dp[r1][r2] = (int)(count%MOD);
    }
    public int numTilings(int n) {

        dp = new int[n + 1][n + 1];   // initialize the 2D array

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return helper(n, n);
    }

    static void main() {

    }
}
