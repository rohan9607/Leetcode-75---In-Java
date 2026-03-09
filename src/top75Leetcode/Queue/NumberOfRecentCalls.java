package top75Leetcode.Queue;


import java.util.LinkedList;
import java.util.Queue;

class RecentCounter {
    int numberOfCalls = 0;
    Queue<Integer> queue;

    public RecentCounter() {
        this.numberOfCalls = 0;
        queue = new LinkedList<>();
    }

    public int ping(int t) {
        queue.add(t);

        int leftMost = t - 3000;
        while (!queue.isEmpty() && queue.peek() < leftMost) {
                queue.remove();
        }
        return queue.size();
    }
}
public class NumberOfRecentCalls {
    static void main() {
        RecentCounter rec = new RecentCounter();
        String[] arr1 = {"RecentCounter", "ping", "ping", "ping", "ping"};
        int[][] time = {{}, {1}, {100}, {3001}, {3002}};
    }
}
