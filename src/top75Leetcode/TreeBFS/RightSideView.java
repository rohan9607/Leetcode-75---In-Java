package top75Leetcode.TreeBFS;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;



public class RightSideView {
    static HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    static void levelOrder(TreeNode root, int level){
        if (root == null) return;

        if (map.containsKey(level)){
            map.get(level).add(root.val);
        }
        else{
            map.put(level, new ArrayList<>());
            map.get(level).add(root.val);
        }
        levelOrder(root.left, level+1);
        levelOrder(root.right, level+1);
    }

    public List<Integer> rightSideView(TreeNode root) {
          map.clear();
            levelOrder(root, 0);
            List<Integer> list = new ArrayList<>();
        for (ArrayList<Integer> arr : map.values()){
            list.add(arr.get(arr.size()-1));
        }

        return list;
    }
    static void main() {



    }
}
