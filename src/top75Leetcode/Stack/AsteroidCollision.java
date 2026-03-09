package top75Leetcode.Stack;

import java.util.Arrays;
import java.util.Collections;
import java.util.Stack;

public class AsteroidCollision {
    public static boolean isOppositeDirection(int a, int b){
        if (a > 0 && b < 0){
            return true;
        }

        return false;
    }
    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        int i = 1;
        stack.push(asteroids[0]);
        while(i < asteroids.length){
            if(!stack.isEmpty()){
                int top = stack.peek();
                if (asteroids[i] * top < 0 && isOppositeDirection(top, asteroids[i])){
                    if (Math.abs(asteroids[i]) > Math.abs(top)){
                        stack.pop();
                    }
                    else if(Math.abs(asteroids[i]) == Math.abs(top)){
                        stack.pop();
                        i++;
                    }
                    else{
                        i++;
                    }
                }
                else{
                    stack.push(asteroids[i]);
                    i++;
                }
            }
            else{
                stack.push(asteroids[i]);
                i++;
            }
        }
        return stack.stream()
                .mapToInt(j -> j) // Maps Integer objects to int primitives
                .toArray();
    }
    static void main() {
        int[] arr = {10,2,-5};
        System.out.println(Arrays.toString(asteroidCollision(arr)));
    }
}
