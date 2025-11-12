public class BoundedKnapsack {
    public static void main(String[] args) {
        BoundedKnapsack b = new BoundedKnapsack();
        int[] val = {5,11,13};
        int[] wt = {2,4,6};
        int w = 10;
        int n = val.length;
        int ans = b.boundedKnapsack(wt, val, n-1, w);
        System.out.println(ans);
    }
    public int boundedKnapsack(int[] wt, int[] val, int ind, int W) {
        if(ind == 0) {
            if(wt[0] <= W) return val[0];
            return 0;
        }
        int notTake = 0 + boundedKnapsack(wt, val, ind-1, W);
        int take = Integer.MIN_VALUE;
        if(wt[ind] <= W) {
            take = val[ind] + boundedKnapsack(wt, val, ind-1, W-wt[ind]);
        }
        return Math.max(take, notTake);
    }
}
