package top75Leetcode.LinkedList;

import java.util.ArrayList;
import java.util.HashMap;

public class MaxTwinSum {
    public int pairSum(ListNode head) {
        if (head == null) return 0;
        int max = 0;
        ArrayList<Integer> list = new ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }

        int i = 0;
        int j = list.size() - 1;

        while (i < j) {
            max = Math.max(max, list.get(i) + list.get(j));
            i++;
            j--;
        }

        return max;
    }
    static void main() {


    }
}
