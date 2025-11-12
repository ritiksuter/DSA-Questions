import java.util.Arrays;

public class FactorialNumber {
    public static void main(String[] args) {
        int n = 5;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        int ans = factorialUsingTabulationSpaceOptimization(n);
        System.out.println(ans);
    }

    public static int factorialNumber(int n) {
        if(n <= 1) return 1;

        return n * factorialNumber(n - 1);
    }

    public static int factorialNumberUsingMemoization(int n, int[] dp) {
        if(n <= 1) return 1;

        if(dp[n] != -1) return dp[n];

        return dp[n] = n * factorialNumberUsingMemoization(n - 1, dp);
    }

    public static int factorialUsingTabulation(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i < dp.length; i++) {
            dp[i] = i * dp[i - 1];
        }
        return dp[n];
    }

    public static int factorialUsingTabulationSpaceOptimization(int n) {
        int prev = 1;
        for (int i = 2; i <= n; i++) {
            int curr = i * prev;
            prev = curr;
        }
        return prev;
    }
}
