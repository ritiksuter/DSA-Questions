import java.util.Arrays;

public class FibonacciNumber {
    public static void main(String[] args) {
        int n = 7;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(fibonacciSeriesUsingTabulation(n));
    }
    public static int fibonacciSeries(int n, int[] dp) {
        if(n <= 1) return n;

        if(dp[n] != -1) return dp[n];

        return dp[n] = fibonacciSeries(n - 1, dp) + fibonacciSeries(n - 2, dp);
    }
    
    public static int fibonacciSeriesUsingTabulation(int n) {
        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i < dp.length; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    public static int fibonacciSeriesUsingTabulationSpaceOptimization(int n) {
        int prev2 = 0;
        int prev = 1;

        for (int i = 2; i <= n; i++) {
            int curr = prev + prev2;
            prev2 = prev;
            prev = curr;
        }
        return prev;
    }
}