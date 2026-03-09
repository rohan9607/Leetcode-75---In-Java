package top75Leetcode.HeapAndPriorityQueue;

import java.util.HashSet;
import java.util.PriorityQueue;


//This is a stupid question
/*
*
* This questions assumes we have a all the numbers already
* we use set to for better access and for duplicates
* current we use to track numbers if queue is empty
* add back means we have to check if set has this number and if not means this is irrelevent number
*
* */
public class SmallestNumberInfiniteSet {
    PriorityQueue<Integer> queue;
    int current;
    HashSet<Integer> set;
    public SmallestNumberInfiniteSet() {
        this.queue = new PriorityQueue<>();
        this.set = new HashSet<>();
        this.current = 1;
    }

    public int popSmallest() {
        if (!queue.isEmpty()){
            int smallest = queue.poll();
            set.add(smallest);
            return smallest;
        }

        set.add(current);
       return current++;
    }

    public void addBack(int num) {
        if (set.contains(num)){
            queue.add(num);
            set.remove(num);
        }
    }
    static void main() {

    }
}
