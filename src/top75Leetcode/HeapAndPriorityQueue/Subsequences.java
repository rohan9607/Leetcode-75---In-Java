package top75Leetcode.HeapAndPriorityQueue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Subsequences {
    private static void subSequences(int[] arr, int start, int k, List<Integer> current, List<List<Integer>> subseq){
        if (current.size() == k){
            subseq.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < arr.length; i++) {
            current.add(arr[i]);
            subSequences(arr, i + 1, k, current, subseq);
            current.removeLast();
        }
    }

    private static void subSequences2(int[] arr, int start, int sum, int count, int k, List<Integer> current){
        if (count == k){
            current.add(sum);
            return;
        }

        for (int i = start; i < arr.length; i++) {
            subSequences2(arr, i + 1, sum+=arr[i], count+= 1, k, current);
            sum-=arr[i];
            count-=1;
        }
    }
    private static void subSequences3(int[] arr, int start, int min, int count, int k, List<Integer> current){
        if (count == k){
            current.add(min);
            return;
        }

        for (int i = start; i < arr.length; i++) {
            subSequences3(arr, i + 1, Math.min(min, arr[i]), count+= 1, k, current);
            count-=1;
        }
    }


//    Best Approach

    /*
    * Brute Force vs. This Algorithm
Brute Force Approach
Generate ALL possible subsequences of length k
For each subsequence:
    - Calculate sum from nums1
    - Calculate min from nums2
    - Calculate score
Return max score
Number of subsequences: C(n, k) = n!/(k!(n-k)!)
Example: n=100, k=50 → ~10^29 subsequences 😱

Your Greedy Algorithm (Optimized)
Sort pairs by nums2 (descending)
For each position (potential minimum):
    - Maintain k largest nums1 values seen so far (using heap)
    - Calculate score with this minimum
Return max score
Number of iterations: n (just one pass through sorted array)
Example: n=100, k=50 → 100 iterations ✅

Key Insight: The Algorithm Doesn't Reduce Pairs
It doesn't evaluate fewer subsequences - it uses a smarter strategy to avoid checking all of them!
Why This Works
Instead of checking all C(n,k) combinations, the algorithm exploits this insight:
For any fixed minimum value in nums2, the optimal strategy is to greedily pick the k largest values from nums1.
So rather than:

❌ Try all combinations and check each one

It does:

✅ Try each possible minimum (n options)
✅ For each minimum, greedily pick best nums1 values (using heap)

Visual Comparison
Brute Force (n=5, k=3):
Check: {0,1,2}, {0,1,3}, {0,1,4}, {0,2,3}, {0,2,4},
       {0,3,4}, {1,2,3}, {1,2,4}, {1,3,4}, {2,3,4}
Total: 10 subsequences
Greedy Algorithm:
Sort by nums2, then 5 iterations:
- Position 0: min=nums2[0], keep best 3 from nums1
- Position 1: min=nums2[1], keep best 3 from nums1
- Position 2: min=nums2[2], keep best 3 from nums1
- Position 3: min=nums2[3], keep best 3 from nums1
- Position 4: min=nums2[4], keep best 3 from nums1
Total: 5 checks (not all possible subsequences!)

Complexity Comparison
ApproachTime ComplexityActual Operations (n=100, k=50)Brute ForceO(C(n,k) × k)~10^29Greedy + HeapO(n log n + n log k)~1000

The Magic 🎩
The algorithm proves mathematically that you don't need to check all subsequences. By sorting and using the greedy choice (always pick k largest nums1 values for each potential minimum), you're guaranteed to find the optimal answer while only doing O(n) score calculations instead of O(C(n,k)).
It's not about reducing pairs - it's about being smart enough to avoid checking most of them!
    * */
         public static long maxScore(int[] nums1, int[] nums2, int k){
            PriorityQueue<Integer> minHeap = new PriorityQueue<>();
            int[][] pairs = new int[nums1.length][2];
            int currentSum = 0;
            int maxScore = 0;
            for (int i = 0; i < nums1.length; i++){
                pairs[i][0] = nums1[i];
                pairs[i][1] = nums2[i];
            }

            Arrays.sort(pairs, (a, b) -> b[1] - a[1]);

            for(int[] arr : pairs){
                minHeap.add(arr[0]);
                currentSum += arr[0];

                if (minHeap.size() > k){
                    currentSum -= minHeap.remove();
                }
                if (minHeap.size() == k){
                    maxScore = Math.max(maxScore, currentSum * arr[1]);
                }
            }

            return maxScore;
         }
        static void main() {
        int[] arr = {93,463,179,2488,619,2006,1561,137,53,1765,2304,1459,1768,450,1938,2054,466,331,670,1830,1550,1534,2164,1280,2277,2312,1509,867,2223,1482,2379,1032,359,1746,966,232,67,1203,2474,944,1740,1775,1799,1156,1982,1416,511,1167,1334,2344};
        int[] arr1 = {345,229,976,2086,567,726,1640,2451,1829,77,1631,306,2032,2497,551,2005,2009,1855,1685,729,2498,2204,588,474,693,30,2051,1126,1293,1378,1693,1995,2188,1284,1414,1618,2005,1005,1890,30,895,155,526,682,2454,278,999,1417,1682,995};
        int k = 3;
        List<Integer> curr1 = new ArrayList<>();
        List<Integer> curr2 = new ArrayList<>();
        subSequences2(arr, 0, 0, 0, k, curr1);
        subSequences3(arr1, 0, Integer.MAX_VALUE,0, k, curr2);
        int maxScore = Integer.MIN_VALUE;
        for(int i = 0; i < curr1.size(); i++){
            maxScore = Math.max(maxScore, curr1.get(i) * curr2.get(i));
        }

        System.out.println(maxScore);

    }
}
