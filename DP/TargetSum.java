public class TargetSum {
    public static void main(String[] args) {
        int[] nums = { 0 };
        int target = 0;
        int ans = findTargetSumWays(nums, target);
        System.out.println(ans);
    }

    public static int findTargetSumWays(int[] nums, int target) {
        int sum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sum += nums[i];
        }
        if((sum - target) < 0 && (sum - target) % 2 != 0) return 0;

        return func(nums, nums.length - 1, (sum - target) / 2);
    }

    public static int func(int[] nums, int ind, int target) {
         if (ind == 0) {
            if (target == 0 && nums[0] == 0) return 2; // +0 or -0
            if (target == 0 || nums[0] == target) return 1;
            return 0;
        }
        
        int notPick = func(nums, ind-1, target);
        int pick = 0;
        if(nums[ind] <= target) {
            pick = func(nums, ind-1, target-nums[ind]);
        }
        return pick + notPick;
    }
}