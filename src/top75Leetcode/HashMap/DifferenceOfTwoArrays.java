package top75Leetcode.HashMap;

import java.util.*;

public class DifferenceOfTwoArrays {

    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        List<List<Integer>> list = new ArrayList<>();
        list.add(new ArrayList<>());
        list.add(new ArrayList<>());

        for(int num : nums1) set.add(num);
        for(int num : nums2) set2.add(num);
        for (int num : set2) {
            if (set.contains(num)) {
                set.remove(num);
            }
            else{
                list.get(1).add(num);
            }
        }

        list.get(0).addAll(set);

        return list;
    }
    static void main() {
        int[] nums1 = {1,2,3};
        int[] nums2 = {2,4,6};
        List<List<Integer>> arr = findDifference(nums1, nums2);
        arr.forEach(System.out::println);
    }
}
