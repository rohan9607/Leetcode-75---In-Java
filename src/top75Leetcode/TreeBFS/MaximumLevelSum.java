package top75Leetcode.TreeBFS;

import java.util.HashMap;
import java.util.Map;

public class MaximumLevelSum {
    static HashMap<Integer, Integer> map = new HashMap<>();
    public static void bfs(TreeNode root, int level){
        if(root == null) return;
        if (map.containsKey(level)){
            map.put(level, map.get(level) + root.val);
        }
        else{
            map.put(level, root.val);
        }
        bfs(root.left,level+1);
        bfs(root.right,level+1);
    }

    public int maxLevelSum(TreeNode root) {
        map.clear();
        bfs(root, 0);
        int l = 0;
        int max = Integer.MIN_VALUE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()){
            if (max < entry.getValue()){
                max = entry.getValue();
                l = entry.getKey();
            }
        }

        return l + 1;
    }
    static void main() {


    }
}
