package Java.Recursion.Multiple_Recursion_Calls;

import java.util.ArrayList;
import java.util.List;

public class Combination_Sum {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int target = 3;
        System.out.println(combinationSum(arr, target));
    }
    static void findCombination(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
        if(index == arr.length) {
            if(target == 0) {
                ans.add(new ArrayList<>(ds));
            }
            return ;
        }
        if(arr[index] <= target) {
            ds.add(arr[index]);
            findCombination(index, arr, target-arr[index], ans, ds);
            ds.remove(ds.size() - 1);
        }
        findCombination(index + 1, arr, target, ans, ds);
    }
    public static List<List<Integer>> combinationSum(int[] candidate, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombination(0, candidate, target, ans, new ArrayList<>());
        return ans;
    }
}