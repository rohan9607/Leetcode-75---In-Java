package top75Leetcode.ArrayStrings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class GCDOfStrings {
    public static int gcd(int x, int y) {
        System.out.println(x + " " + y );
        if (y == 0) {
            return x;
        } else {
            return gcd(y, x % y);
        }
    }
    public static String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }
        System.out.println(str1.length() + " " + str2.length());
        int gcdLength = gcd(str1.length(), str2.length());
        return str1.substring(0, gcdLength);
    }
    public static void main() {
    String  str1 = "TAUXXTAUXXTAUXXTAUXXTAUXX", str2 = "TAUXXTAUXXTAUXXTAUXXTAUXXTAUXXTAUXXTAUXXTAUXX";
        System.out.println(gcdOfStrings(str1, str2));
    }
}
