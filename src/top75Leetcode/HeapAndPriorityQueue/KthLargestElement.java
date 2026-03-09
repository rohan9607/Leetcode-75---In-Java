package top75Leetcode.HeapAndPriorityQueue;

import java.util.Comparator;
import java.util.PriorityQueue;

public class KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int num: nums) {
            heap.add(num);
            if (heap.size() > k) {
                heap.remove();
            }
        }

        return heap.peek();
    }
    static void main() {
        int[] arr = {2,1};
        int k = 2;
        System.out.println(findKthLargest(arr, k));
    }
}
