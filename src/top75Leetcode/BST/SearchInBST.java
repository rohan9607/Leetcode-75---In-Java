package top75Leetcode.BST;

public class SearchInBST {

    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null){
            return null;
        }

        if(root.val == val){
            return root;
        }

        if(val < root.val){
            return searchBST(root.left, val);
        }

        return searchBST(root.right, val);

    }

    static void main() {

    }
}
