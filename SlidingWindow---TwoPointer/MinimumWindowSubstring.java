import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {
    public static void main(String[] args) {
        String s = "abcdebdde";
        String t = "bde";
        String ans = minWindow(s, t);
        System.out.println(ans);
    }
    public static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> mpp = new HashMap<>();
        int left = 0, right = 0, count = 0;
        int n = t.length();
        int sIndex = -1;
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            mpp.put(t.charAt(i), mpp.getOrDefault(t.charAt(i), 0) + 1);
        }

        while(right < s.length()) {
            if(mpp.getOrDefault(s.charAt(right), 0) > 0) count++;
            mpp.put(s.charAt(right), mpp.getOrDefault(s.charAt(right), 0) - 1);
            while (count == n) {
                if((right - left + 1) < minLen) {
                    minLen = right - left + 1;
                    sIndex = left;
                }
                mpp.put(s.charAt(left), mpp.getOrDefault(s.charAt(left), 0) + 1);
                if(mpp.getOrDefault(s.charAt(left), 0) > 0) count--;
                left++;
            }
            right++;
        }

        return sIndex == -1 ? "" : s.substring(sIndex, sIndex + minLen);
    }
}
