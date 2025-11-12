public class HouseRobber2 {
    public static void main(String[] args) {
        int[] nums = {2,3,2};
        int robHouse = rob(nums);
        System.out.println(robHouse);
    }

    public static int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int case1 = robHelper(nums, 0, n - 2);
        int case2 = robHelper(nums, 1, n - 1);

        return Math.max(case1, case2);
    }

    private static int robHelper(int[] nums, int start, int end) {
        return robRec(nums, start, end);
    }

    public static int robRec(int[] nums, int i, int end) {
        if(i > end) return 0;

        int rob = nums[i] + robRec(nums, i + 2, end);
        int skip = 0 + robRec(nums, i + 1, end);

        return Math.max(skip, rob);
    }
}
