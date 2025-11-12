package Java.Recursion.Practice_Questions;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum3 {
    public static void main(String[] args) {
        int k = 3;
        int n = 9;
        System.out.println(combinationSum3(k, n));
    }
    public static List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        func(1, k, n, ds, ans, 0);
        return ans;
    }
    public static void func(int start, int k, int n, List<Integer> ds, List<List<Integer>> ans, int sum) {
        if(ds.size() == k && sum == n) {
            ans.add(new ArrayList<>(ds));
            return ;
        }
        if(ds.size() > k || n < 0) return ;

        for (int i = start; i <= 9; i++) {
            ds.add(i);
            func(i+1, k, n, ds, ans, sum+i);
            ds.remove(ds.size() - 1);
        }
    }
}