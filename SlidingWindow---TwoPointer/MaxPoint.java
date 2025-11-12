public class MaxPoint {
    public static void main(String[] args) {
        int[] nums = {6,2,3,4,7,2,1,7,1};
        int k = 4;
        int ans = maxPointInTheCards(nums, k);
        System.out.println(ans);
    }

    public static int maxPointInTheCards(int[] nums, int k) {
        int sum = 0;
        int maxPoint = 0;
        for (int i = 0; i < k; i++) {
            sum = 0;
            for (int j = i; j < i+k; j++) {
                sum += nums[j];
            }
            maxPoint = Math.max(sum, maxPoint);
        }
        return maxPoint;
    }

    public static int maxPoint(int[] nums, int k) {
        int leftSum = 0;
        int rightSum = 0;
        int maxSum = 0;
        int rIndex = nums.length - 1;

        for (int i = 0; i < k; i++) {
            leftSum += nums[i];
            maxSum = leftSum;
        }

        for (int i = k-1; i >= 0; i--) {
            leftSum = leftSum - nums[i];
            rightSum += nums[rIndex];
            rIndex--;
            maxSum = Math.max(maxSum, leftSum + rightSum);
        }
        return maxSum;
    }
}