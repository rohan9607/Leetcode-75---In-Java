package top75Leetcode.TreeDFS;

import java.util.Stack;

public class TreeZigZag {
    static int pathLength = 0;
    public static void dfs(TreeNode node, int count, String parent) {
        if (node == null) {
            return;
        }

        pathLength = Math.max(pathLength, count);

        if (parent.equals("left")){
            dfs(node.left, 1, "left");
            dfs(node.right, count + 1, "right");
        }
        else{
            dfs(node.left, count + 1, "left");
            dfs(node.right, 1, "right");
        }

    }


    public static int longestZigZag(TreeNode root) {
        pathLength = 0;
        dfs(root.left, 1, "left");
        dfs(root.right, 1, "right");
        return pathLength;
    }
    static void main() {
        GenerateTree gt = new GenerateTree();
        Integer[] arr = {1, 1, 1, null, 1, null, null, 1, 1, null, 1};
        TreeNode root = gt.buildTreeFromArray(arr);
//        gt.printTree(root.left, "", true);
//        gt.printTree(root.right, "", false);
        System.out.println(longestZigZag(root));
    }
}
