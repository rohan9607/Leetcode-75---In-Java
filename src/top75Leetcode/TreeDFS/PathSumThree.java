package top75Leetcode.TreeDFS;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

// This is more about prefix sum

//public class Solution {
//    public int subarraySum(int[] nums, int k) {
//        int count = 0, currSum = 0;
//        HashMap<Integer, Integer> h = new HashMap();
//
//        for (int num : nums) {
//            // The current prefix sum
//            currSum += num;
//
//            // Situation 1:
//            // Continuous subarray starts
//            // from the beginning of the array
//            if (currSum == k)
//                count++;
//
//            // Situation 2:
//            // The number of times the curr_sum − k has occurred already,
//            // determines the number of times a subarray with sum k
//            // has occurred up to the current index
//            count += h.getOrDefault(currSum - k, 0);
//
//            //Add the current sum
//            h.put(currSum, h.getOrDefault(currSum, 0) + 1);
//        }
//
//        return count;
//    }
//}
public class PathSumThree {
    static int count = 0;
    static int k;
    static HashMap<Integer, Integer> h = new HashMap();

//    This solution will work only with Long Datatype in hashmap
    public static void dfs(TreeNode root, int sum){
        if (root == null) return;

        sum += root.val;

        if (sum == k) {
            count++;
        }

        count += h.getOrDefault(sum-k, 0);
        h.put(sum, h.getOrDefault(sum, 0) + 1);

        dfs(root.left, sum);
        dfs(root.right, sum);

        h.put(sum, h.get(sum) - 1);
    }

    public static int pathSum(TreeNode root, int targetSum) {
       k = targetSum;
       count = 0;
       h.clear();
       dfs(root, 0);

        return count;
    }
    static void main() {
        TreeNode root = new TreeNode(10,
                new TreeNode(5,
                        new TreeNode(3,
                                new TreeNode(3),
                                new TreeNode(-2)
                        ),
                        new TreeNode(2,
                                null,
                                new TreeNode(1)
                        )
                ),
                new TreeNode(-3,
                        null,
                        new TreeNode(11)
                )
        );

        System.out.println(pathSum(root, 8));
    }
}

