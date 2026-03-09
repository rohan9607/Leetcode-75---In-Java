package top75Leetcode.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class DotaTwoSenate {

    public static String predictPartyVictory(String senate) {
        int n = senate.length();

        Queue<Integer> rQueue = new LinkedList<>();
        Queue<Integer> dQueue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                rQueue.offer(i);
            }
            else{
                dQueue.offer(i);
            }
        }

        while (!rQueue.isEmpty() && !dQueue.isEmpty()) {
            int r = rQueue.poll(), d = dQueue.poll();
            if (r < d){
                rQueue.add(r + n);
            }
            else{
                dQueue.add(d + n);
            }
        }

        return rQueue.isEmpty() ? "Dire" : "Radiant";
    }
    static void main() {
        String senate = "RDD";
        System.out.println(predictPartyVictory(senate));
    }
}
