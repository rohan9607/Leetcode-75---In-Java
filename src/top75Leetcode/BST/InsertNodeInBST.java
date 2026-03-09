package top75Leetcode.BST;

public class InsertNodeInBST {
    public static TreeNode successor = null;
    public static int treeBST(TreeNode root, int val) {
        if (root == null) return -1;

        if (root.val == val) {
            System.out.println(root.val);
            return root.val;
        }
        if (val < root.val) {
            return treeBST(root.left, val);

        }
        return treeBST(root.right, val);
    }

    public static TreeNode insertIntoBST(TreeNode root, int val){
        if (root == null) return new TreeNode(val);

        if (val < root.val){
            root.left = insertIntoBST(root.left, val);
        }
        else if (val > root.val){
            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;

        // Search for the node to delete
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }
        else {
            // Found the node to delete

            // Case 1: Leaf node or only one child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // Case 2: Two children
            // Find inorder successor (leftmost in right subtree)
            TreeNode successor = findMin(root.right);

            // Copy successor's value to current node
            root.val = successor.val;

            // Delete the successor
            root.right = deleteNode(root.right, successor.val);
        }

        return root;
    }

    private TreeNode findMin(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    static void main() {
        TreeNode root = new TreeNode(50);

        // Level 1
        root.left = new TreeNode(30);
        root.right = new TreeNode(70);

        // Level 2
        root.left.left = new TreeNode(20);
        root.left.right = new TreeNode(40);
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(80);

        // Level 3
        root.left.left.left = new TreeNode(10);
        treeBST(root, -10);
    }
}
