package top75Leetcode.TreeDFS;

import java.util.ArrayList;

public class LeafValuesSimiler {

    public static void traverseTrees(TreeNode root, ArrayList<Integer> list){
        if (root == null) return;
        if (root.right == null && root.left == null) {
            list.add(root.val);
            return;
        };
        System.out.println();
        traverseTrees(root.left, list);
        traverseTrees(root.right, list);
    }
    public static boolean leafSimilar(TreeNode root1, TreeNode root2) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();

        traverseTrees(root1, list1);
        traverseTrees(root2, list2);

        return list1.equals(list2);
    }
    static void main() {
//        TreeNode tree1 = new TreeNode(3,
//                new TreeNode(5,
//                        new TreeNode(6),
//                        new TreeNode(2,
//                                new TreeNode(7),
//                                new TreeNode(4)
//                        )
//                ),
//                new TreeNode(1,
//                        new TreeNode(9),
//                        new TreeNode(8)
//                )
//        );
//
//        TreeNode tree2 = new TreeNode(3,
//                new TreeNode(5,
//                        new TreeNode(6),
//                        new TreeNode(7)
//                ),
//                new TreeNode(1,
//                        new TreeNode(4),
//                        new TreeNode(2,
//                                new TreeNode(9),
//                                new TreeNode(8)
//                        )
//                )
//        );

            TreeNode tree1 = new TreeNode(1,
                new TreeNode(2),
                null
        );

        TreeNode tree2 = new TreeNode(2,
                new TreeNode(2),
                null
        );

        System.out.println(leafSimilar(tree1, tree2));
    }
}
