public class CoinChange {
    public static void main(String[] args) {
        int[] coins = {1,2,5};
        int amount = 11;
        int ans = coinChange(coins, amount);
        System.out.println(ans);
    }

    public static int coinChange(int[] coins, int amount) {
        int ans = func(coins, coins.length - 1, amount);
        if(ans == (int) 1e8) return -1;
        return ans;
    }

    public static int func(int[] coins, int ind, int amount) {
        if(ind == 0) {
            if(amount % coins[0] == 0) return amount / coins[0];
            return (int) 1e8;
        }
        int notPick = func(coins, ind - 1, amount);
        int pick = (int) 1e8;
        if(coins[ind] <= amount) {
            pick = 1 + func(coins, ind, amount - coins[ind]);
        }
        return Math.min(notPick, pick);
    }
}