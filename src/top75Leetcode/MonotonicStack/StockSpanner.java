package top75Leetcode.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class StockSpanner {
    Deque<Integer> stack;

    public StockSpanner() {
        stack = new ArrayDeque<>();
    }

    public int next(int price) {
        int span = 1;
        if (this.stack.isEmpty()) {
            this.stack.push(price);
            return span;
        };
        Deque<Integer> tmp = new ArrayDeque<>();
        while (!this.stack.isEmpty() && stack.peek() <= price){
            tmp.push(this.stack.pop());
            span++;
        }

        while (!tmp.isEmpty()){
            this.stack.push(tmp.pop());
        }
        stack.push(price);
        return span;
    }

    public void printStack (){
        System.out.println(java.util.Arrays.toString(this.stack.toArray()));
    }

    static void main() {
        StockSpanner stk = new StockSpanner();
        stk.next(100);
        stk.next(80);
        stk.next(60);
        stk.next(75);
        System.out.println();stk.next(85);

        stk.printStack();
    }
}
