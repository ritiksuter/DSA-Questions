public class SubsetSumEqualToTarget {
    public static void main(String[] args) {
        int[] nums = {4,3,9,2};
        int k = 10;
        boolean ans = checkSubsequenceSum(nums, k);
        System.out.println(ans);
    }

    public static boolean checkSubsequenceSum(int[] nums, int k) {
        return func(nums, k, nums.length - 1);
    }

    public static boolean func(int[] nums, int k, int ind) {
        if(k == 0) {
            return true;
        }
        if(ind == 0) {
            return nums[0] == k;
        }

        // if(ind == 0) {
        //     if(k == 0) return true;
        //     return nums[0] == k;
        // }
        
        boolean notPick = func(nums, k, ind - 1);
        boolean pick = false;
        if(nums[ind] <= k) {
            pick = func(nums, k - nums[ind], ind - 1);
        }
        return pick || notPick;
    }
}