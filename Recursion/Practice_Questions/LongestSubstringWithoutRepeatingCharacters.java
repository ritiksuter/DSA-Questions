package Java.Recursion.Practice_Questions;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s = "bbbbb";
        System.out.println(lengthOfLongestSubstring(s));
    }
    static int lengthOfLongestSubstring(String s) {
        return longestSubstring(s, 0, new HashSet<>(), 0, 0);
    }
    static int longestSubstring(String s, int i, Set<Character> list, int currentLength, int maxLength) {
        if(i >= s.length()) {
            return Math.max(currentLength, maxLength);
        }
        if(!list.contains(s.charAt(i))) {
            list.add(s.charAt(i));
            return longestSubstring(s, i+1, list, currentLength+1, Math.max(currentLength+1, maxLength));
        }
        else {
            Set<Character> newSet = new HashSet<>(list);
            newSet.clear();
            return longestSubstring(s, i-currentLength+1, newSet, 0, maxLength);
        }
    }

    public int lengthOfLongestSubstring2(String s) {
        return maxLengthFromIndex(s, 0);
    }

    // Recursive function that finds the max substring length starting at index i
    private int maxLengthFromIndex(String s, int i) {
        if (i >= s.length()) return 0;

        Set<Character> seen = new HashSet<>();
        int length = 0;

        for (int j = i; j < s.length(); j++) {
            char c = s.charAt(j);
            if (seen.contains(c)) break;
            seen.add(c);
            length++;
        }

        // Recur from next starting index
        return Math.max(length, maxLengthFromIndex(s, i + 1));
    }
}