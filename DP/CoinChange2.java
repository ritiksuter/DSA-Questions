import java.util.Arrays;

public class CoinChange2 {
    public static void main(String[] args) {
        int amount = 5;
        int[] coins = { 1,2,5 };
        int ans = change(amount, coins);
        System.out.println(ans);
    }

    public static int change(int amount, int[] coins) {
        // int sum = coins[0];
        // for (int i = 1; i < coins.length; i++) {
        //     sum += coins[i];
        // }
        int[][] dp = new int[coins.length][amount+1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return func(coins, coins.length - 1, amount, dp);
    }

    public static int func(int[] coins, int ind, int target, int[][] dp) {
        if(ind == 0) {
            if((target % coins[0] == 0)) return 1;
            return 0;
        }
        if(dp[ind][target] != -1) return dp[ind][target];

        int notTake = func(coins, ind-1, target, dp);
        int take = 0;
        if(coins[ind] <= target) {
            take = func(coins, ind, target-coins[ind], dp);
        }
        return dp[ind][target] = take + notTake;
    }
}