package top75Leetcode.PrefixSum;

public class PrefixSum {


    public static int largestAltitude(int[] gain) {
        int maxAltitude = 0;
        int current = 0;
        for(int i = 0; i < gain.length; i++){
            int currentAltitude = current + gain[i];
            maxAltitude = Math.max(maxAltitude, currentAltitude);
            current = currentAltitude;
        }

        return maxAltitude;
    }

    static void main() {
        int[] arr = {-5,1,5,0,-7};
        System.out.println(largestAltitude(arr));
    }
}
