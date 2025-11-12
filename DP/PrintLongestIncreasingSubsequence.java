import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintLongestIncreasingSubsequence {
    public static void main(String[] args) {
        int[] arr = {10,9,2,5,3,7,101,18};
        List<Integer> ans = longestIncreasingSubsequence(arr);
        System.out.println(ans);
    }

    public static List<Integer> longestIncreasingSubsequence(int[] arr) {
        int n = arr.length;
        List<Integer> list = new ArrayList<>();
        int[][] dp = new int[n][n+1];

        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        f(arr, 0, -1, n, list, dp);

        return list;
    }

    public static int f(int[] arr, int ind, int prev_ind, int n, List<Integer> list, int[][] dp) {
        if(ind == n) return 0;

        int notTake = 0 + f(arr, ind+1, prev_ind, n, list, dp);
        int take = 0;
        if(prev_ind == -1 || arr[ind] > arr[prev_ind]) {
            take = 1 + f(arr, ind+1, ind, n, list, dp);
        }
        return Math.max(take, notTake);
    }
}