public class FrogJumpWithKDistances {
    public static void main(String[] args) {
        int[] heights = { 10, 5, 20, 0, 15 };
        int k = 2;
        // System.out.println(frogJump(heights, k));

        for (int i = 0; i < heights.length; i++) {
            int x = heights[i];
            System.out.println(x + k);
        }
    }

    public static int frogJump(int[] heights, int k) {
        return frogJumpUsingTabulation(heights, k);
    }

    public static int func(int[] heights, int k, int index) {
        if(index == 0) return 0;

        int step = Integer.MAX_VALUE;
        for (int i = 1; i <= k; i++) {
            if(index - i >= 0) step = Math.min(step, func(heights, k, index - i) + Math.abs(heights[index] - heights[index - i]));
        }
        return step;
    }

    public static int frogJumpUsingTabulation(int[] heights, int k) {
        int[] dp = new int[heights.length];
        dp[0] = 0;

        for (int i = 1; i < dp.length; i++) {
            int minIndex = Integer.MAX_VALUE;
            for (int j = 1; j <= k; j++) {
                if(i - j >= 0) {
                    int jump = dp[i - j] + Math.abs(heights[i] - heights[i - j]);
                    minIndex = Math.min(minIndex, jump);
                }
                dp[i] = minIndex;
            }
        }
        return dp[heights.length - 1];
    }
}