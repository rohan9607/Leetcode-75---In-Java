package top75Leetcode.DynamicProgrammingOneD;

public class MinDistance {
    static Integer memo[][];

    public static int minDistanceRecur(String word1, String word2, int w1, int w2) {
        if (w1 == 0) return w2;
        if (w2 == 0) return w1;
        if (memo[w1][w2] != null) {
            return memo[w1][w2];
        }
        // w1 and w2 are now lengths, so last char is at index w1-1
        if (word1.charAt(w1 - 1) == word2.charAt(w2 - 1)) {
            return memo[w1][w2] = minDistanceRecur(word1, word2, w1 - 1, w2 - 1);
        } else {
            int insert  = minDistanceRecur(word1, word2, w1,     w2 - 1);
            int replace = minDistanceRecur(word1, word2, w1 - 1, w2 - 1);
            int delete  = minDistanceRecur(word1, word2, w1 - 1, w2    );

            return memo[w1][w2] = Math.min(insert, Math.min(replace, delete)) + 1;
        }

    }
    public int minDistance(String word1, String word2) {
        memo = new Integer[word1.length() + 1][word2.length() + 1];
        return minDistanceRecur(word1, word2, word1.length(), word2.length());
    }

    static void main() {

    }
}
