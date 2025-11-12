package Java.Recursion.Practice_Questions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {
    public static void main(String[] args) {
        int[] nums = { 2, 1, 2, 7, 6, 1, 5 };
        System.out.println(combinationSum2(nums, 8));
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        Arrays.sort(candidates);
        func(candidates, target, ds, ans, 0, 0);
        return ans;
    }

    public static void func(int[] arr, int target, List<Integer> ds, List<List<Integer>> ans, int sum, int index) {
        if (arr.length == index) {
            if (sum == target) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if (sum <= target) {
            ds.add(arr[index]);
            func(arr, target, ds, ans, sum + arr[index], index);
            ds.remove(ds.size() - 1);
        }
        func(arr, target, ds, ans, sum, index + 1);
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        Arrays.sort(candidates);
        func2(candidates, target, ds, ans, 0, 0);
        return ans;
    }

    public static void func2(int[] arr, int target, List<Integer> ds, List<List<Integer>> ans, int sum, int index) {
        // if (sum == target) {
        // ans.add(new ArrayList<>(ds));
        // return;
        // }
        // for (int i = index; i < arr.length; i++) {
        // if (i > index && arr[i] == arr[i - 1])
        // continue;
        // if (arr[i] > target)
        // break;
        // ds.add(arr[i]);
        // func2(arr, target, ds, ans, sum + arr[i], i + 1);
        // ds.remove(ds.size() - 1);
        // }

        if (arr.length == index) {
            if (sum == target) {
                if(!ans.contains(ds)) {
                    ans.add(new ArrayList<>(ds));
                }
            }
            return;
        }
        ds.add(arr[index]);
        func2(arr, target, ds, ans, sum + arr[index], index + 1);
        ds.remove(ds.size() - 1);
        func(arr, target, ds, ans, sum, index + 1);
    }
}
