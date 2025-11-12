import java.util.Arrays;

public class UnboundedKnapsack {
    public static void main(String[] args) {
        int[] val = { 5, 11, 13 };
        int[] wt = { 2, 4, 6 };
        int w = 10;
        int n = val.length;
        int[][] dp = new int[n][w+1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        int ans = unboundedKnapsack(wt, val, n-1, w, dp);
        System.out.println(ans);
    }

    public static int unboundedKnapsack(int[] wt, int[] val, int ind, int W, int[][] dp) {
        if(ind == 0) {
            if(wt[0] <= W) return val[0];
            return 0;
        }

        if(dp[ind][W] != -1) return dp[ind][W];

        int notTake = 0 + unboundedKnapsack(wt, val, ind-1, W, dp);
        int take = Integer.MIN_VALUE;

        if(wt[ind] <= W) {
            take = val[ind] + unboundedKnapsack(wt, val, ind, W-wt[ind], dp);
        }
        return dp[ind][W] = Math.max(take, notTake);
    }
}
