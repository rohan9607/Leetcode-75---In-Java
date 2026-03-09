package top75Leetcode.ArrayStrings;

import java.util.ArrayList;
import java.util.List;

public class KidsWithHighestCandies {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies =  candies[0];
        for (int i = 1; i < candies.length; i++) {
            if (candies[i] > maxCandies) {
                maxCandies = candies[i];
            }
        }

        List<Boolean> res = new ArrayList<>();
        for (int i = 0; i < candies.length; i++) {res.add(false);}
        for (int i = 0; i < candies.length; i++) {
            if (candies[i] + extraCandies >= maxCandies) {
                res.set(i, true);
            }
        }

        return res;
    }
    public static void main() {


    }
}
