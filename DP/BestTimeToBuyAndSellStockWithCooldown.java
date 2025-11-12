import java.util.Arrays;

public class BestTimeToBuyAndSellStockWithCooldown {
    public static void main(String[] args) {
        int[] prices = {1,2,3,0,2};
        int ans = maxProfit(prices);
        System.out.println(ans);
    }

    public static int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return func(prices, 0, 1, prices.length, dp);
    }

    public static int func(int[] prices, int ind, int buy, int n, int[][] dp) {
        if(ind >= n) return 0;

        if(dp[ind][buy] != -1) return dp[ind][buy];

        if(buy == 1) {
            return dp[ind][buy] = Math.max(-prices[ind] + func(prices, ind+1, 0, n, dp), 0 + func(prices, ind+1, 1, n, dp));
        }
        return dp[ind][buy] = Math.max(prices[ind] + func(prices, ind+2, 1, n, dp), 0 + func(prices, ind+1, 0, n, dp));
    }
}