package top75Leetcode.Stack;

import java.util.Stack;

public class RemovingStarsFromString {

    public static String removeStars(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '*') {
                stack.push('*');
                continue;
            }
            if(stack.isEmpty()){
                result.append(s.charAt(i));
            }
            else{
                stack.pop();
            }
        }

        return result.reverse().toString();
    }
    static void main() {

        String s = s = "leet**cod*e";
        System.out.println(removeStars(s));
    }

}
