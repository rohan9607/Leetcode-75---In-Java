package top75Leetcode.Hard;

import java.util.Arrays;

public class CheckZigZag {
    public static int checkZigZag(int a, int b, int c){
        if (a < b && b > c){
            return 1;
        }
        else if(a > b && b < c){
            return 1;
        }

        return 0;
    }
    public static int[] solution(int[] numbers) {
        if (numbers.length <= 2) return new int[0];
        int[] result = new int [numbers.length - 2];
        int tracker = 0;
        for (int i = 0; i < numbers.length - 2; i++) {
            result[tracker] = checkZigZag(numbers[i], numbers[i + 1], numbers[i + 2]);
            tracker++;
        }

        return result;

    }
    static void main() {
        int[] numbers = {1, 2, 4, 3, 1};
        System.out.println(Arrays.toString(solution(numbers)));
    }
}
