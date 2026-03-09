package top75Leetcode.ArrayStrings;

public class MergeStringAlternately {

    public static String mergeAlternately(String word1, String word2) {
        int minLen = Math.min(word1.length(), word2.length());
        StringBuilder newStr = new StringBuilder();
        for (int i = 0; i < minLen; i++) {
            newStr.append(word1.charAt(i)).append(word2.charAt(i));
        }
        if (word1.length() == minLen){
            newStr.append(word2.substring(minLen));
        }
        else{
            newStr.append(word1.substring(minLen));
        }

        return newStr.toString();
    }

    public static void main() {
        String word1 = "abcd", word2 = "pq";
        System.out.println(mergeAlternately(word1, word2));
    }
}
