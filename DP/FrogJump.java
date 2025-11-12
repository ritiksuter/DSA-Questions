public class FrogJump {
    public static void main(String[] args) {
        int[] heights = {7, 5, 1, 2, 6};
        int output = frogJumpUsingTabulation(heights);
        System.out.println(output);
    }

    public static int frogJump(int[] heights) {
        return func(heights, heights.length - 1);
    }

    public static int func(int[] heights, int n) {
        if(n == 0) return 0;

        int left = func(heights, n - 1) + Math.abs(heights[n] - heights[n - 1]);

        int right = Integer.MAX_VALUE;
        if(n > 1) {
            right = func(heights, n - 2) + Math.abs(heights[n] - heights[n - 2]);
        }
        return Math.min(left, right);
    }

    public static int frogJumpUsingTabulation(int[] heights) {
        int[] dp = new int[heights.length];
        dp[0] = 0;

        for (int i = 1; i < dp.length; i++) {
            int oneStep = Integer.MAX_VALUE;
            if((i - 1) >= 0) oneStep = dp[i - 1] + Math.abs(heights[i] - heights[i-1]);
            int twoSteps = Integer.MAX_VALUE;
            if((i - 2) >= 0) twoSteps = dp[i - 2] + Math.abs(heights[i] - heights[i - 2]);
            dp[i] = Math.min(oneStep, twoSteps);
        }
        return dp[heights.length - 1];
    }
}