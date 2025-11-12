public class UniquePaths {
    public static void main(String[] args) {
        int m = 3;
        int n = 3;
        int ans = uniquePathsUsingTabulation(m - 1, n - 1);
        System.out.println(ans);
    }

    public static int uniquePaths(int m, int n) {
        if (m == 0 && n == 0)
            return 1;

        if ((m < 0) || (n < 0))
            return 0;

        int c1 = uniquePaths(m, n - 1);
        int c2 = uniquePaths(m - 1, n);

        return c1 + c2;
    }

    public static int uniquePathsUsingTabulation(int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 && j == 0)
                    dp[0][0] = 1;
                else {
                    int c1 = 0;
                    if (j > 0) c1 = dp[i][j - 1];
                    int c2 = 0;
                    if (i > 0) c2 = dp[i - 1][j];
                    dp[i][j] = c1 + c2;
                }
            }
        }
        return dp[m][n];
    }
}