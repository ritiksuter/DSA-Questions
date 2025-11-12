package Java.Recursion.Practice_Questions;

import java.util.ArrayList;
import java.util.List;

public class Subset2 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 2};
        System.out.println(subsetsWithDup(nums));
    }
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        func(nums, 0, ans, new ArrayList<>());
        return ans;
    }

    public static void func(int[] nums, int index, List<List<Integer>> ans, List<Integer> ds) {
        ans.add(new ArrayList<>(ds));

        for (int i = index; i < nums.length; i++) {
            if(i != index && nums[i] == nums[i-1]) continue ;
            ds.add(nums[i]);
            func(nums, i+1, ans, ds);
            ds.remove(ds.size()-1);
            // func(nums, index+1, ans, ds);
        }
    }
}