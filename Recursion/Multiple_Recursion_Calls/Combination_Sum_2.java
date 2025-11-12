package Java.Recursion.Multiple_Recursion_Calls;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Combination_Sum_2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int target = 3;
        System.out.println(combinationSum2(arr, target));
    }
    public static void findCombinations(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
        if(target == 0) {
            ans.add(new ArrayList<>(ds));
            return ;
        }
        for (int i = index; i < arr.length; i++) {
            if(i > index && arr[i] == arr[i-1]) continue ;
            if(arr[i] > target) break ;
            ds.add(arr[i]);
            findCombinations(i+1, arr, target-arr[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
    
    public static void findCombinations2(int index, int[] arr, int target, List<List<Integer>> ans, List<Integer> ds) {
        if(index == arr.length-1) {
            if(target == 0) {
                ans.add(new ArrayList<>(ds));
            }
            return ;
        }
        if(target >= arr[index]) {
            ds.add(arr[index]);
            findCombinations2(index+1, arr, target-arr[index], ans, ds);
            ds.remove(ds.size()-1);
        }
    }

    static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        findCombinations2(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }
}
