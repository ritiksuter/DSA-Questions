public class MinimumFallingPathSum {
    public static void main(String[] args) {
        int[][] matrix = { { 2, 1, 3 }, { 6, 5, 4 }, { 7, 8, 9 } };
        int ans = minFallingPathSumUsingTabulation(matrix);
        System.out.println(ans);
    }

    public static int minFallingPathSum(int[][] matrix) {
        int mini = (int) 1e8;
        for (int i = 0; i < matrix[0].length; i++) {
            mini = Math.min(mini, func(matrix, matrix.length - 1, i));
        }
        return mini;
    }

    public static int func(int[][] matrix, int i, int j) {
        if (j < 0 || j >= matrix[0].length)
            return (int) 1e8;

        if (i == 0)
            return matrix[0][j];

        int u = matrix[i][j] + func(matrix, i - 1, j);
        int ld = matrix[i][j] + func(matrix, i - 1, j - 1);
        int rd = matrix[i][j] + func(matrix, i - 1, j + 1);

        return Math.min(u, Math.min(ld, rd));
    }

    public static int minFallingPathSumUsingTabulation(int[][] matrix) {
        int[][] dp = new int[matrix.length][matrix[0].length];
        int mini = Integer.MAX_VALUE;

        for (int i = 0; i < matrix[0].length; i++) {
            dp[0][i] = matrix[0][i];
        }

        for (int i = 1; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                int u = matrix[i][j] + dp[i - 1][j];
                int ld = Integer.MAX_VALUE;
                if (j > 0) ld = matrix[i][j] + dp[i - 1][j - 1];
                int rd = Integer.MAX_VALUE;
                if (j < matrix[0].length - 1) rd = matrix[i][j] + dp[i - 1][j + 1];

                dp[i][j] = Math.min(u, Math.min(ld, rd));
            }
        }
        for (int j = 0; j < matrix.length; j++) {
            mini = Math.min(mini, dp[matrix.length - 1][j]);
        }
        return mini;
    }
}