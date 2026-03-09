package top75Leetcode.ArrayStrings;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class CompressString {

    public static int compress(char[] chars) {
        if (chars == null || chars.length == 0) return 0;
        if (chars.length == 1) return 1;
        ArrayList<String> arr = new ArrayList<>();
        char current  = chars[0];
        int count = 1;
        for (int i = 1; i < chars.length; i++) {
            if (current == chars[i]) {
                count++;
            }
            else if(current != chars[i]){
                if (count > 9){
                    arr.add(String.valueOf(current));
                    String[] digits = String.valueOf(count).split("");
                    arr.addAll(Arrays.asList(digits));
                    current = chars[i];
                    count = 1;
                }
                else if (count > 1 && count <= 9){
                    arr.add(String.valueOf(current));
                    arr.add(String.valueOf(count));
                    current = chars[i];
                    count = 1;
                }
                else{
                    arr.add(String.valueOf(current));
                    current = chars[i];
                    count = 1;
                }
            }
        }


        if (count > 9){
            arr.add(String.valueOf(current));
            String[] digits = String.valueOf(count).split("");
            arr.addAll(Arrays.asList(digits));
        }
        else if (count > 1 && count <= 9){
            arr.add(String.valueOf(current));
            arr.add(String.valueOf(count));
        }
        else{
            arr.add(String.valueOf(current));
        }

        for (int i = 0; i < arr.size(); i++) {
            chars[i] = arr.get(i).charAt(0);
        }

        System.out.println(arr.toString());
        return arr.size();
    }
    static void main() {
        char[] chars = {
                'a','a','a','a','a','a',
                'b','b','b','b','b','b','b','b','b','b','b','b','b','b','b','b','b','b','b','b','b',
                'c','c','c','c','c','c','c','c','c','c','c','c','c','c'
        };
        System.out.println(compress(chars));
    }
}
