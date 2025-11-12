public class ShortestCommonSubsequence {
    public static void main(String[] args) {
        String str1 = "abac";
        String str2 = "cab";
        String ans = shortestCommonSupersequence(str1, str2);
        System.out.println(ans);
    }

    public static String shortestCommonSupersequence(String str1, String str2) {
        // return f(str1, str2, str1.length(), str2.length());
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n+1][m+1];

        for (int j = 0; j <= m; j++) {
            dp[0][j] = 0;
        }

        for (int i = 0; i <= n; i++) {
            dp[i][0] = 0;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if(str1.charAt(i-1) == str2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                }
                else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }

        String ans = "";
        int i = n; int j = m;

        while(i > 0 && j > 0) {
            if(str1.charAt(i-1) == str2.charAt(j-1)) {
                ans += str1.charAt(i-1);
                i--; j--;
            }
            else if(dp[i-1][j] > dp[i][j-1]) {
                ans += str1.charAt(i-1);
                i--;
            }
            else {
                ans += str2.charAt(j-1);
                j--;
            }
        }

        while(i > 0) {
            ans += str1.charAt(i-1);
            i--;
        }
        while(j > 0) {
            ans += str2.charAt(j-1);
            j--;
        }

        String rev = new StringBuilder(ans).reverse().toString();

        return rev;
    }

    // public static String f(String str1, String str2, int i, int j) {}

    public static int func(String text1, String text2, int i, int j) {
        if(i < 0 || j < 0) return 0;

        if(text1.charAt(i) == text2.charAt(j)) return 1 + func(text1, text2, i-1, j-1);

        return Math.max(func(text1, text2, i-1, j), func(text1, text2, i, j-1));
    }
}
