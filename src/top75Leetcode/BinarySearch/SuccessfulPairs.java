package top75Leetcode.BinarySearch;

import java.util.ArrayList;
import java.util.Arrays;

public class SuccessfulPairs {
    public static int[] successfulPairs(int[] spells, int[] potions, long success) {
        int size = spells.length;
        int potionsLength = potions.length;
        ArrayList<Integer> result = new ArrayList<>();
        Arrays.sort(potions);
        for (int i = 0; i < size; i++) {
            int no = spells[i];
            int low = 0, high = potions.length - 1;
            int prev = 0;
            int mid = 0;
            while (low <= high){
                mid = low + (high - low) / 2;
                if ((potions[mid] * no) < success){
                    low = mid + 1;
                }
                else{
                    high = mid - 1;
                }
            }
            result.add(potionsLength - low);
        }

        return result.stream()
                .mapToInt(i -> i)
                .toArray();
    }
    static void main() {
        int[] spells = {3,1,2};
        int[] potions = {8,5,8};
        long success = 16;
        System.out.println(Arrays.toString(successfulPairs(spells, potions, success)));
    }
}
