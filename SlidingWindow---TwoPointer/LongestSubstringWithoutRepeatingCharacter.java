import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String s = "pwwkew";
        int ans = longestSubstringUsingSet(s);
        System.out.println(ans);
    }

    public static int longestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if(map.containsKey(ch) && map.get(ch) >= left) {
                left = map.get(ch) + 1;
            }
            map.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static int longestSubstringRepeat(String s) {
        int left = 0;
        int right = 0;
        int maxLength = 0;

        Map<Character, Integer> mpp = new HashMap<>();

        while(right < s.length()) {
            if(mpp.containsKey(s.charAt(right))) {
                mpp.remove(s.charAt(left));
                left = left + 1;
                continue;
            }
            mpp.put(s.charAt(right), right);
            maxLength = Math.max(maxLength, (right - left + 1));
            right = right + 1;
        }
        return maxLength;
    }

    public static int longestSubstringUsingSet(String s) {
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;
        int right = 0;

        while (right < s.length()) {
            if(set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left = left + 1;
                continue;
            }
            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, (right - left + 1));
            right = right + 1;
        }
        return maxLength;
    }
}
