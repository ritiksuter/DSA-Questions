import java.util.Arrays;

public class LongestPalindromicSubsequence {
    public static void main(String[] args) {
        String s = "bbbab";
        int ans = longestPalindromeSubseq(s);
        System.out.println(ans);
    }

    public static int longestPalindromeSubseq(String s) {
        String sr = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int m = sr.length();
        int[][] dp = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }
        return lcs(s, sr, n-1, m-1, dp);
    }

    public static int lcs(String s1, String s2, int i, int j, int[][] dp) {
        if(i < 0 || j < 0) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        if(s1.charAt(i) == s2.charAt(j)) return 1 + lcs(s1, s2, i-1, j-1, dp);

        return dp[i][j] = Math.max(lcs(s1, s2, i-1, j, dp), lcs(s1, s2, i, j-1, dp));
    }
}
