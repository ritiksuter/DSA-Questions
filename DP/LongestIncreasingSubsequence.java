import java.util.Arrays;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        int[] nums = {10,9,2,5,3,7,101,18};
        int ans = lisUsingTabulation(nums);
        System.out.println(ans);
    }

    public static int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return f(nums, 0, -1, nums.length, dp);
    }

    public static int f(int[] nums, int ind, int prev_ind, int n, int[][] dp) {
        if(ind == n) return 0;

        if(dp[ind][prev_ind+1] != -1) return dp[ind][prev_ind+1];

        int notTake = 0 + f(nums, ind + 1, prev_ind, n, dp);
        int take = 0;
        if(prev_ind == -1 || nums[ind] > nums[prev_ind]) {
            take = 1 + f(nums, ind+1, ind, n, dp);
        }
        return dp[ind][prev_ind+1] = Math.max(notTake, take);
    }

    public static int lisUsingTabulation(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[n+1][n+1];
        for (int ind = n-1; ind >= 0; ind--) {
            for (int prev_ind = ind-1; prev_ind >= -1; prev_ind--) {
                int len = 0 + dp[ind+1][prev_ind+1];
                if(prev_ind == -1 || arr[ind] > arr[prev_ind]) {
                    len = Math.max(len, 1 + dp[ind+1][ind+1]);
                }
                dp[ind][prev_ind+1] = len;
            }
        }
        return dp[0][0];
    }

    public static int listUsingHash(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        int[] hash = new int[n];
        int maxi = 1, lastIndex = 0;
        for (int i = 0; i < n; i++) {
            hash[i] = i;
            for (int prev = 0; prev < i; prev++) {
                if(arr[prev] < arr[i] && 1 + dp[prev] > dp[i]) {
                    dp[i] = 1 + dp[prev];
                    hash[i] = prev;
                }
            }
            if(dp[i] > maxi) {
                maxi = dp[i];
                lastIndex = i;
            }
        }
        int[] lis = new int[maxi];
        lis[0] = arr[lastIndex];
        int ind = 1;

        while (hash[lastIndex] != lastIndex) {
            lastIndex = hash[lastIndex];
            lis[ind++] = arr[lastIndex];
        }
        return maxi;
    }
}