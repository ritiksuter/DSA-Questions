import java.util.Arrays;

public class BestTimeToBuyAndSellStock3 {
    public static void main(String[] args) {
        int[] prices = {1,2,3,4,5};
        int ans = maxProfit(prices);
        System.out.println(ans);
    }

    public static int maxProfit(int[] prices) {
        int[][][] dp = new int[prices.length][2][3];

        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return func(prices, 0, 1, prices.length, 2, dp);
    }

    public static int func(int[] prices, int ind, int buy, int n, int cap, int[][][] dp) {
        if(ind == n || cap == 0) return 0;

        if(dp[ind][buy][cap] != -1) return dp[ind][buy][cap];

        if(buy == 1) {
            return dp[ind][buy][cap] = Math.max(-prices[ind] + func(prices, ind+1, 0, n, cap, dp), 0 + func(prices, ind+1, 1, n, cap, dp));
        }
        return dp[ind][buy][cap] = Math.max(prices[ind] + func(prices, ind+1, 1, n, cap-1, dp), 0 + func(prices, ind+1, 0, n, cap, dp));
    }
}