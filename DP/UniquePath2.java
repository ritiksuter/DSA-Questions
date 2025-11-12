public class UniquePath2 {
    public static void main(String[] args) {
        int[][] obstacleGrid = {{0,1},{0,0}};
        int ans = uniquePathsWithObstacles(obstacleGrid);
        System.out.println(ans);
    }

    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        return func(obstacleGrid, obstacleGrid.length-1, obstacleGrid[0].length-1);
    }

    public static int func(int[][] obstacleGrid, int i, int j) {
        if((i == 0) && (j == 0)) return 1;
        
        if((i < 0) || (j < 0)) return 0;

        if(obstacleGrid[i][j] == 1) return 0;


        int up = func(obstacleGrid, i-1, j);
        int left = func(obstacleGrid, i, j-1);

        return up + left;
    }
}