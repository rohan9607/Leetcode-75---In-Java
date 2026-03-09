package top75Leetcode.ArrayStrings;

public class CanPlaceFlowers {

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        int flowersCanBePlaced = 0;
        for (int i = 1; i < flowerbed.length - 1; i++) {
            if (flowerbed[i - 1] == 0 && flowerbed[i + 1] == 0) {
                flowerbed[i] = 1;
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(flowerbed[i] + " ");
        }

        return flowersCanBePlaced == n;
    }

    public static void main() {
        int[] arr = {1,0,0,0,0,1};
//        System.out.println(canPlaceFlowers(arr ));
    }
}
