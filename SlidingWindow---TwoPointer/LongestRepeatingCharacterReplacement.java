import java.util.HashMap;
import java.util.Map;

public class LongestRepeatingCharacterReplacement {
    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;
        int ans = longestSubstring(s, k);
        System.out.println(ans);
    }

    public static int longestSubstring(String s, int k) {
        int left = 0, right = 0, maxLen = 0, maxFreq = 0;
        Map<Character, Integer> mpp = new HashMap<>();

        while (right < s.length()) {
            mpp.put(s.charAt(right), mpp.getOrDefault(s.charAt(right), 0) + 1);

            maxFreq = Math.max(maxFreq, mpp.get(s.charAt(right)));

            if ((right - left + 1) - maxFreq > k) {
                mpp.put(s.charAt(left), mpp.get(s.charAt(left)) - 1);
                if (mpp.get(s.charAt(left)) == 0) {
                    mpp.remove(s.charAt(left));
                }
                left++;
            }
            maxLen = Math.max(maxLen, (right - left + 1));
            right++;
        }
        return maxLen;
    }
}

