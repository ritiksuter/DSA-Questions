import java.util.Arrays;

public class MaxSumOfNonAdjacentElements {
    public static void main(String[] args) {
        int[] arr = {2,7,9,3,1};
        int ans = rob(arr);
        System.out.println(ans);
    }

    public static int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return func(nums, nums.length - 1, dp);
    }

    public static int func(int[] nums, int n, int[] dp) {
        if(n == 0) return nums[n];

        if(n < 0) return 0;

        if(dp[n] != -1) return dp[n];

        int pick = nums[n] + func(nums, n - 2, dp);
        int notPick = 0 + func(nums, n - 1, dp);

        return dp[n] = Math.max(pick ,notPick);
    }

    public static int robUsingTabulation(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int take = nums[i];
            if(i > 1) take = take + dp[i - 2];
            int nonTake = 0 + dp[i - 1];
            dp[i] = Math.max(take, nonTake);
        }
        return dp[nums.length - 1];
    }
}