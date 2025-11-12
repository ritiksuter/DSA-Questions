public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] matrix = {{1,3,5,7}, {10,11,16,20}, {23,30,34,60}};
        int target = 7;
        System.out.println(isElementPresent(matrix, target));
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if(matrix[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isElementPresent(int[][] matrix, int target) {
        int n = matrix.length, m = matrix[0].length;
        int low = 0, high = (n * m) - 1;

        while(low <= high) {
            int mid = (low + high) / 2;
            int row = mid / m;
            int col = mid % m;

            if(matrix[row][col] == target) return true;
            else if(matrix[row][col] < target) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }
}