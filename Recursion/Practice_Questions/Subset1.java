package Java.Recursion.Practice_Questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Subset1 {
    public static void main(String[] args) {
        int[] nums = {2, 3};
        System.out.println(subsetSums(nums));
    }
    public static List<Integer> subsetSums(int[] nums) {
        List<Integer> ds = new ArrayList<>();
        func(nums, 0, 0, ds);
        Collections.sort(ds);
        return ds;
    }
    public static void func(int[] nums, int index, int sum, List<Integer> ds) {
        if(nums.length == index) {
            ds.add(sum);
            return ;
        }
        func(nums, index+1, sum+nums[index], ds);
        func(nums, index+1, sum, ds);
    }
}