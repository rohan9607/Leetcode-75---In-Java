package top75Leetcode.SlidingWindows;

public class MaximumNoOfVowelsSubstring {
    public static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o'  || c == 'u';
    }
    public static int maxVowels(String s, int k) {
        int count = 0;
        if(s.length() < k) return 0;
        int maxCount = Integer.MIN_VALUE;
        for (int i = 0; i < s.length(); i++) {
            if(i > (k - 1)){
                maxCount = Math.max(maxCount, count);
                if (isVowel(Character.toLowerCase(s.charAt(i - k)))){
                    if (count >= 1){
                        count--;
                    }
                }

            }
            if (isVowel(Character.toLowerCase(s.charAt(i)))){
                count++;
            }
        }

        return Math.max(maxCount, count);
    }
    static void main() {
        String s = "weallloveyou";
        System.out.println(maxVowels(s, 7));
    }
}
