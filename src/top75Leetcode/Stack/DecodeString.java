package top75Leetcode.Stack;

import java.util.ArrayList;
import java.util.Stack;

class Pair {
    int num;
    String ch;

    Pair(int num, String ch) {
        this.num = num;
        this.ch = ch;
    }
}

public class DecodeString {
    public static String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();
        String currentString = "";
        int i = 0;

        while (i < s.length()) {
            if (Character.isDigit(s.charAt(i))) {
                // Extract the full number
                int num = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                countStack.push(num);
            }
            else if (s.charAt(i) == '[') {
                // Save current string and start fresh for the new level
                stringStack.push(currentString);
                currentString = "";
                i++;
            }
            else if (s.charAt(i) == ']') {
                // Pop the count, repeat current string, and add to previous level
                int repeatCount = countStack.pop();
                String repeated = currentString.repeat(repeatCount);
                currentString = stringStack.pop() + repeated;
                i++;
            }
            else if (Character.isLetter(s.charAt(i))) {
                // Add letter to current string
                currentString += s.charAt(i);
                i++;
            }
        }

        return currentString;
    }

//    public static String decodeStringTwo(String s) {
//        ArrayList<Stack<Pair>> stacks = new ArrayList<>();
//        int i = 0;
//        while (i < s.length()) {
//            while(s.charAt(i) != ']'){
//
//            }
//        }
//
//    }
    static void main() {
        String s = "3[z]2[2[y]pq4[2[jk]e1[f]]]ef";
        System.out.println(decodeString(s));
    }
}
