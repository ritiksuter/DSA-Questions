import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithAtMostKDistinctCharacters {
    public static void main(String[] args) {
        String s = "abcddefg";
        int k = 3;
        int ans = longestSubstring(s, k);
        System.out.println(ans);
    }
    public static int longestSubstring(String s, int k) {
        int maxLen = 0, left = 0, right = 0;

        Map<Character, Integer> mpp = new HashMap<>();

        while(right < s.length()) {
            mpp.put(s.charAt(right), mpp.getOrDefault(s.charAt(right), 0) + 1);

            if(mpp.size() > k) {
                mpp.put(s.charAt(left), mpp.get(s.charAt(left)) - 1);
                if(mpp.get(s.charAt(left)) == 0) {
                    mpp.remove(s.charAt(left));
                }
                left = left + 1;
            }
            if(mpp.size() <= k) maxLen = Math.max(maxLen, (right - left + 1));
            right = right + 1;
        }
        return maxLen;
    }
}
