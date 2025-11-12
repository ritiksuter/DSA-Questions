public class PartitionEqualSubsetSum {
    public static void main(String[] args) {
        int[] nums = {1,2,3,5};
        boolean ans = canPartition(nums);
        System.out.println(ans);
    }
    public static boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        if(sum % 2 != 0) return false;
        int target = sum  / 2;
        return func(nums, nums.length - 1, target);
    }

    public static boolean func(int[] nums, int ind, int target) {
        if(target == 0) return true;

        if(ind == 0) {
            return nums[0] == target;
        }

        boolean notPick = func(nums, ind - 1, target);
        boolean pick = false;
        if(nums[ind] <= target) {
            pick = func(nums, ind - 1, target - nums[ind]);
        }

        return pick || notPick;
    }
}