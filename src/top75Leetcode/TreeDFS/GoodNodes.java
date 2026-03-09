package top75Leetcode.TreeDFS;

import java.util.Stack;

public class GoodNodes {
    static int count = 0;

    public static void dfs(TreeNode root, Stack<Integer> path, int max) {
        if (root == null) return;
        path.push(root.val);
        max = Math.max(max, root.val);
        if (root.val >= max) {
            count++;
        }
        dfs(root.left, path, max);
        dfs(root.right, path, max);
        if (!path.isEmpty()) {
            path.pop();
        }
    }

    public static int goodNodes(TreeNode root) {
        int max = Integer.MIN_VALUE;
        Stack<Integer> path = new Stack<>();
        dfs(root, path, max);

        return count;
    }
    static void main() {
        TreeNode root = new TreeNode(3,
                new TreeNode(3,
                        new TreeNode(4),
                        new TreeNode(2)
                ),
                null              // null for right child of root
        );

        System.out.println(goodNodes(root));
    }
}
