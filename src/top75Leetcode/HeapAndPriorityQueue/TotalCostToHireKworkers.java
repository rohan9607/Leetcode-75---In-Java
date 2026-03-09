package top75Leetcode.HeapAndPriorityQueue;

import java.util.Arrays;
import java.util.Objects;
import java.util.PriorityQueue;

public class TotalCostToHireKworkers {

/*
*
* Two heaps maintain candidates from both ends
Pointers move inward as heaps are filled/refilled
Once pointers cross (i > j), no more refills - just drain heaps
Tie-breaking: Left heap wins when costs are equal (smaller index)
Greedy choice: Always pick the minimum available cost
*
* Phase 1: Fill Left Heap (first candidates workers)

* Array:  [17, 12, 10, 2, 7, 2, 11, 20, 8]
         ^   ^   ^   ^
         Add to minHeapStart

minHeapStart = [2, 10, 12, 17]  (min heap structure)
i = 4 (now pointing at index 4, value 7)
j = 8 (still at end)
*
* Phase 2: Fill Right Heap (last candidates workers)

* Array:  [17, 12, 10, 2, 7, 2, 11, 20, 8]
                        ^  ^   ^   ^   ^
                        Add to minHeapEnd (right to left)

minHeapStart = [2, 10, 12, 17]
minHeapEnd = [2, 8, 11, 20]
i = 4 (value 7)
j = 4 (moved left, also pointing at value 7)
*
* Phase 3: Hire K=3 Workers

* Session 1:
Compare:
  minHeapStart.peek() = 2
  minHeapEnd.peek() = 2

2 <= 2 → Choose LEFT (tie-breaker: left heap wins)

Action: Remove 2 from left, refill with costs[4]=7

Before:
  LEFT:  [2, 10, 12, 17]  RIGHT: [2, 8, 11, 20]
  i=4, j=4

After:
  LEFT:  [7, 10, 12, 17]  RIGHT: [2, 8, 11, 20]
  i=5, j=4

totalCost = 2
sessions = 1
*
Session 2
Compare:
  minHeapStart.peek() = 7
  minHeapEnd.peek() = 2

2 < 7 → Choose RIGHT

Action: Remove 2 from right, try to refill with costs[j]
  But i > j (5 > 4), so NO refill!

Before:
  LEFT:  [7, 10, 12, 17]  RIGHT: [2, 8, 11, 20]
  i=5, j=4

After:
  LEFT:  [7, 10, 12, 17]  RIGHT: [8, 11, 20]
  i=5, j=4 (unchanged)

totalCost = 2 + 2 = 4
sessions = 2
*
Session 3
Compare:
  minHeapStart.peek() = 7
  minHeapEnd.peek() = 8

7 < 8 → Choose LEFT

Action: Remove 7 from left, no refill (i > j)

Before:
  LEFT:  [7, 10, 12, 17]  RIGHT: [8, 11, 20]

After:
  LEFT:  [10, 12, 17]  RIGHT: [8, 11, 20]

totalCost = 4 + 7 = 11 ✓
sessions = 3
*
* */
    public static long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<Integer> minHeapStart = new PriorityQueue<>();
        PriorityQueue<Integer> minHeapEnd = new PriorityQueue<>();
        long totalCost = 0;
        int sessions = 0;
        int i = 0, j = costs.length - 1;

        // CHANGE 1: Fill both heaps first, don't hire yet
        while (minHeapStart.size() < candidates && i <= j) {
            minHeapStart.add(costs[i]);
            i++;
        }
        while (minHeapEnd.size() < candidates && i <= j) {
            minHeapEnd.add(costs[j]);
            j--;
        }

        // CHANGE 2: Now hire k workers
        while (sessions < k) {
            if (minHeapEnd.isEmpty() || (!minHeapStart.isEmpty() && minHeapStart.peek() <= minHeapEnd.peek())) {
                totalCost += minHeapStart.remove();
                sessions++;
                if (i <= j) {
                    minHeapStart.add(costs[i]);
                    i++;
                }
            } else {
                totalCost += minHeapEnd.remove();
                sessions++;
                if (i <= j) {
                    minHeapEnd.add(costs[j]);
                    j--;
                }
            }
        }

        return totalCost;
    }
    static void main() {
        int[] costs = {17,12,10,2,7,2,11,20,8};
        int k = 3;
        int candidates = 4;
        System.out.println(totalCost(costs, k, candidates));
    }
}
