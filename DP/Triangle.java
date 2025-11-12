import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Triangle {
    public static void main(String[] args) {
        List<List<Integer>> triangle = Arrays.asList(Arrays.asList(2), Arrays.asList(3, 4), Arrays.asList(6, 5, 7), Arrays.asList(4, 1, 8, 3));
        // List<List<Integer>> triangle = Arrays.asList(Arrays.asList(-10));
        int ans = minimumTotalUsingTabulation(triangle);
        System.out.println(ans);
    }

    public static int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();

        List<List<Integer>> dp = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            dp.add(new ArrayList<>(Collections.nCopies(triangle.get(i).size(), -1)));
        }

        return func(triangle, 0, 0, dp);
    }

    public static int func(List<List<Integer>> triangle, int i, int j, List<List<Integer>> dp) {
        if(i == triangle.size() - 1) return triangle.get(triangle.size() - 1).get(j);

        if (dp.get(i).get(j) != -1) return dp.get(i).get(j);

        int a = triangle.get(i).get(j) + func(triangle, i + 1, j, dp);
        int b = triangle.get(i).get(j) + func(triangle, i + 1, j + 1, dp);

        int ans = Math.min(a, b);

        dp.get(i).set(j, ans);

        return ans;
    }

    public static int minimumTotalUsingTabulation(List<List<Integer>> triangle) {
        int n = triangle.size() - 1;
        List<List<Integer>> dp = new ArrayList<>();

        for (int i = 0; i <= n; i++) dp.add(new ArrayList<>(Collections.nCopies(triangle.get(i).size(), 0)));

        for (int j = 0; j < triangle.get(n-1).size(); j++) {
            dp.get(n).set(j, triangle.get(n).get(j));
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < triangle.get(i).size(); j++) {
                int d = triangle.get(i).get(j) + dp.get(i + 1).get(j);
                int dg = triangle.get(i).get(j) + dp.get(i + 1).get(j + 1);
                dp.get(i).set(j, Math.min(d, dg));
            }
        }
        return dp.get(0).get(0);
    }
}