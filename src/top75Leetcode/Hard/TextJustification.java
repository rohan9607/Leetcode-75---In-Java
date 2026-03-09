package top75Leetcode.Hard;

import java.util.ArrayList;
import java.util.List;

public class TextJustification {
//    public static String evenlyDistributeSpaces(ArrayList<String> arr, int maxWidth, int wordCharCount) {
//        StringBuilder sb = new StringBuilder();
//        int spacedRequired = maxWidth - wordCharCount;
//        int distributeSpaces = (arr.size() > 1) ? (spacedRequired / (arr.size() - 1)) : spacedRequired;
//        int extraSpaces = (arr.size() > 1) ? (spacedRequired % (arr.size() - 1)) : 0;
//        String initialSpaces = " ".repeat(extraSpaces +  distributeSpaces);
//        sb.append(arr.getFirst()).append(initialSpaces);
//        for (int i = 1; i < arr.size() - 1; i++) {
//            sb.append(arr.get(i)).append(" ".repeat(distributeSpaces));
//        }
//        if (arr.size() > 1) {
//        sb.append(arr.getLast());
//        }
//        return sb.toString();
//    }

//    public static List<String> fullJustify(String[] words, int maxWidth) {
//        int spaceCounter = 0;
//        int wordCharacterCounter = 0;
//        ArrayList<String> temp = new ArrayList<>();
//        List<String> result = new ArrayList<>();
//        StringBuilder sb = new StringBuilder();
//        for(String word: words) {
//            if((word.length() + sb.length() + 1)<= maxWidth) {
//                if(sb.isEmpty()){
//                    wordCharacterCounter += word.length();
//                    temp.add(word);
//                    sb.append(word);
//                }
//                else{
//                    wordCharacterCounter += word.length();
//                    temp.add(word);
//                    sb.append(" ").append(word);
//                }
//            }
//            else{
//                if(sb.length() < maxWidth) {
//                    result.add(evenlyDistributeSpaces(temp, maxWidth, wordCharacterCounter));
//                }
//                else{
//                    result.add(sb.toString());
//                }
//                sb.setLength(0);
//                temp.clear();
//                sb.append(word);
//                wordCharacterCounter = 0;
//                temp.add(word);
//                wordCharacterCounter += word.length();
//            }
//        }
//
//        if(sb.length() < maxWidth) {
//            result.add(evenlyDistributeSpaces(temp, maxWidth, wordCharacterCounter));
//        }
//        else{
//            result.add(sb.toString());
//        }
//        return result;
//    }

    public static String leftJustify(ArrayList<String> arr, int maxWidth) {
        StringBuilder sb = new StringBuilder();
        sb.append(arr.get(0));
        for (int i = 1; i < arr.size(); i++) {
            sb.append(" ").append(arr.get(i));
        }
        // Add trailing spaces
        while (sb.length() < maxWidth) {
            sb.append(" ");
        }
        return sb.toString();
    }

    public static String evenlyDistributeSpaces(ArrayList<String> arr, int maxWidth, int wordCharCount) {
        // Single word - left justify
        if (arr.size() == 1) {
            return arr.get(0) + " ".repeat(maxWidth - wordCharCount);
        }

        StringBuilder sb = new StringBuilder();
        int spacesRequired = maxWidth - wordCharCount;
        int gaps = arr.size() - 1;
        int spacesPerGap = spacesRequired / gaps;
        int extraSpaces = spacesRequired % gaps;

        for (int i = 0; i < arr.size() - 1; i++) {
            sb.append(arr.get(i));
            sb.append(" ".repeat(spacesPerGap));
            // Add extra space to leftmost gaps
            if (i < extraSpaces) {
                sb.append(" ");
            }
        }
        sb.append(arr.getLast());

        return sb.toString();
    }

    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        ArrayList<String> currentLine = new ArrayList<>();
        int currentLength = 0;

        for (String word : words) {
            // Check if adding this word exceeds maxWidth
            // currentLength + word.length() + currentLine.size() (spaces between words)
            if (currentLength + word.length() + currentLine.size() > maxWidth) {
                // Process current line (fully justified)
                result.add(evenlyDistributeSpaces(currentLine, maxWidth, currentLength));
                currentLine.clear();
                currentLength = 0;
            }

            currentLine.add(word);
            currentLength += word.length();
        }

        // Last line - left justified
        result.add(leftJustify(currentLine, maxWidth));

        return result;
    }
    static void main() {
        String[] arr = {
                "What","must","be","acknowledgment","shall","be"
        };
        List<String> result = fullJustify(arr, 16);

        for (String strr : result) {
            int x = strr.length();
            System.out.println("String: [" + strr + "] Length: " + x);
        }

//        ArrayList<String> result2 = new ArrayList<>();
//        result2.add("a");
//        result2.add("a");
//        result2.add("a");
//        result2.add("a");
//        System.out.println(evenlyDistributeSpaces(result2, 17, 4));
    }
}
