package top75Leetcode.TwoPointers;

public class IsSubsequence {

    public boolean isSubsequence(String s, String t) {
        if(s.length() > t.length()){return false;}
        if (s.length() == 0){return true;}
        int i = 0, j = 0;

        while (i < s.length() && j < t.length()){
            if (s.charAt(i) == t.charAt(j)){
                i++;
                j++;
            }
            j++;
        }


        return false;
    }
    static void main() {
        String s = "abc", t = "ahbgdc";
        System.out.println(isSubsequence(s, t));
    }
}
