public class MaxConsecutiveOnes {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0 };
        int k = 2;
        int ans = maxConsecutiveOnesPractice(arr, k);
        System.out.println(ans);
    }

    public static int maxConsecutiveOnes(int[] nums, int k) {
        int maxLength = 0;
        int left = 0;
        int right = 0;
        int zeroes = 0;

        while (right < nums.length) {
            if (nums[right] == 0)
                zeroes++;

            if (zeroes > k) {
                if (nums[left] == 0)
                    zeroes--;
                left = left + 1;
            }
            if (zeroes <= k) {
                maxLength = Math.max(maxLength, (right - left + 1));
            }
            right = right + 1;
        }
        return maxLength;
    }

    public static int maxConsecutiveOnesPractice(int[] nums, int k) {
        int left = 0, right = 0, maxLength = 0, zeroes = 0;

        while(right < nums.length) {
            if(nums[right] == 0) zeroes++;

            if(k >= zeroes) {
                maxLength = Math.max(maxLength, right - left + 1);
            }

            if(zeroes > k) {
                if(nums[left] == 0) zeroes--;
                left = left + 1;
                right = right + 1;
                continue;
            }
            right = right + 1;
        }

        return maxLength;
    }
}