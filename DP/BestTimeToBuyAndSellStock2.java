public class BestTimeToBuyAndSellStock2 {
    public static void main(String[] args) {
        int[] prices = {1,2,3,4,5};
        int ans = maxProfit(prices);
        System.out.println(ans);
    }

    public static int maxProfit(int[] prices) {
        return func(prices, 0, 1, prices.length);
    }

    public static int func(int[] prices, int ind, int buy, int n) {
        if(ind == n) return 0;

        int profit = 0;
        if(buy == 1) {
            profit = Math.max(-prices[ind] + func(prices, ind+1, 0, n), 0 + func(prices, ind+1, 1, n));
        }
        else {
            profit = Math.max(prices[ind] + func(prices, ind+1, 1, n), 0 + func(prices, ind+1, 0, n));
        }

        return profit;
    }
}