import java.util.Arrays;

public class FindThePeakElement2 {
    public static void main(String[] args) {
        int[][] matrix = {{4,2,5,1,4,5}, {2,9,3,2,3,2}, {1,7,6,0,1,3}, {3,6,2,3,7,2}};
        System.out.println(Arrays.toString(matrix));
    }
    public static int[] findPeakGrid(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int low = 0, high = m - 1;

        while(low <= high) {
            int mid = (low + high) / 2;

            // int maxRowIndex = findMaxIndex();
        }

        return new int[] {-1, -1};
    }
}