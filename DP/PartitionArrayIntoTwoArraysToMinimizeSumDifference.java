import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PartitionArrayIntoTwoArraysToMinimizeSumDifference {
    public static void main(String[] args) {
        int[] nums = {3,9,7,3};
        int ans = minimizeSumDifference(nums);
        System.out.println(ans);
    }
    public static int minimumDifference(int[] nums) {
        int totSum = 0;
        for (int i = 0; i < nums.length; i++) {
            totSum += nums[i];
        }
        int k = totSum;
        boolean[][] dp = new boolean[nums.length][k+1];

        for (int i = 0; i < nums.length; i++) {
            dp[i][0] = true;
        }

        if(nums[0] <= k) dp[0][nums[0]] = true;

        for (int ind = 1; ind < nums.length; ind++) {
            for (int target = 1; target <= k; target++) {
                boolean notTake = dp[ind - 1][target];
                boolean take = false;
                if(nums[ind] <= target) {
                    take = dp[ind - 1][target - nums[ind]];
                }
                dp[ind][target] = take || notTake;
            }
        }
        int mini = (int) 1e8;
        for (int s1 = 0; s1 <= totSum / 2; s1++) {
            if(dp[nums.length-1][s1] == true) {
                mini = Math.min(mini, Math.abs(totSum - s1) - s1);
            }
        }
        return mini;
    }

    public static int minimizeSumDifference(int[] nums) {
        int total = Arrays.stream(nums).sum();
        int n = nums.length / 2;
        int targetCount = n;
        
        List<Set<Integer>> dp = new ArrayList<>();
        for (int i = 0; i <= targetCount; i++) {
            dp.add(new HashSet<>());
        }
        dp.get(0).add(0);

        return total;
    }
}
