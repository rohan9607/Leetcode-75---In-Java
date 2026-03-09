package top75Leetcode.HashMap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class NoOfUniqueOccurrences {
    public static boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        for (int j : arr) {
            if (!map.containsKey(j)) {
                map.put(j, 1);
            } else {
                map.put(j, map.get(j) + 1);
            }
        }


        for (int i : map.values()) {
            if(set.contains(i)){
                return false;
            }
            set.add(i);
        }
        return true;
    }

    static void main() {


    }
}
