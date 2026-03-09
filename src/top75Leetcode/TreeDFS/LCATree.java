package top75Leetcode.TreeDFS;

import java.util.ArrayList;
import java.util.Stack;

public class LCATree {
    static ArrayList<TreeNode> list1;
    static ArrayList<TreeNode> list2;
    static Stack<TreeNode> stack = new Stack<>();
    public static void dfs(TreeNode root, int a, int b){
        if (root == null) return;
        stack.push(root);
        if (root.val == a){
            list1 = new ArrayList<>(stack);
        }
        if (root.val == b){
            list2 = new ArrayList<>(stack);
        }
        dfs(root.left, a, b);
        dfs(root.right, a, b);
        if (!stack.isEmpty()){
        stack.pop();
        }
    }
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root, p.val, q.val);
        if (list1.size() < list2.size()) {
            int current = -1;
            for (int i = 0; i< list1.size(); i++) {
                if (list1.get(i).val != list2.get(i).val) {
                    return new TreeNode(current);
                }
                current = list1.get(i).val;
                System.out.println(list1.get(i).val + " " + list2.get(i).val);
            }
        }
        else{
            int current = -1;
            for (int i = 0; i< list2.size(); i++) {
                if (list1.get(i).val != list2.get(i).val) {
                    return new TreeNode(current);
                }
                current = list1.get(i).val;            }
        }

        return new TreeNode(-1);
    }
    static void main() {
        // Root
        TreeNode root = new TreeNode(3);

        // Level 2
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        // Level 3
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        // Level 4
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);


        System.out.println(lowestCommonAncestor(root, new  TreeNode(6), new TreeNode(1)).val);
    }
}
