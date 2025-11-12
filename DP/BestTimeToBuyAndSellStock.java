public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7,6,4,3,1};
        int ans = maxProfit(prices);
        System.out.println(ans);
    }

    public static int maxProfit(int[] prices) {
        int n = prices.length;

        int max = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < prices.length; j++) {
                max = Math.max(max, prices[j]-prices[i]);
            }
        }
        return max;
    }

    public static int maxProfut2(int[] prices) {
        int mini = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            int cost = prices[i] - mini;
            maxProfit = Math.max(cost, maxProfit);
            mini = Math.min(mini, prices[i]);
        }

        return maxProfit;
    }
}