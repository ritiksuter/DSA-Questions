import java.util.Arrays;

public class WildcardMatching {
    public static void main(String[] args) {
        String s = "cb";
        String p = "?b";
        boolean ans = isMatch(s, p);
        System.out.println(ans);
    }

    public static boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();
        int[][] dp = new int[n][m];

        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        return func(s, p, n - 1, m - 1, dp);
    }

    public static boolean func(String s, String p, int i, int j, int[][] dp) {
        if(i < 0 && j < 0) return true;
        if(j < 0 && i >= 0) return false;

        if(i < 0 && j >= 0) {
            for (int ii = 0; ii <= j; ii++) {
                if(p.charAt(ii) != '*') return false;
            }
            return true;
        }

        if(dp[i][j] != -1) return dp[i][j] == 1;

        boolean res;

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
            res = func(s, p, i-1, j-1, dp);
        }
        else if(p.charAt(j) == '*') {
            res = func(s, p, i-1, j, dp) || func(s, p, i, j-1, dp);
        }
        else res = false;

        dp[i][j] = res ? 1 : 0;

        return res;
    }
}