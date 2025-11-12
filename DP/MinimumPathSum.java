public class MinimumPathSum {
    public static void main(String[] args) {
        int[][] grid = {{1,3,1}, {1,5,1}, {4,2,1}};
        int ans = minPathSum(grid);
        System.out.println(ans);
    }

    public static int minPathSum(int[][] grid) {
        return func(grid, grid.length - 1, grid[0].length - 1);
    }

    public static int func(int[][] grid, int i, int j) {
        if(i == 0 && j == 0) return grid[0][0];

        if(i < 0 || j < 0) return (int) 1e8;

        int up = grid[i][j] + func(grid, i - 1, j);
        int left = grid[i][j] + func(grid, i, j - 1);

        return Math.min(up, left);
    }
}