package Java.Recursion.Practice_Questions;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {3,3};
        int target = 6;
        System.out.println(Arrays.toString(twoSum2(nums, target)));
    }
    static int[] twoSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    return new int[] {i, j};
                }
            }
        }

        return new int[] {-1, -1};
    }
    static int[] twoSum2(int[] arr, int target) {
        return findTwoSum(arr, target, 0, 1);
    }

    static int[] findTwoSum(int[] nums, int target, int i, int j) {
        if(i >= nums.length-1) {
            return new int[] {-1, -1};
        }
        if(j >= nums.length) {
            return findTwoSum(nums, target, i+1, i+2);
        }
        if(nums[i] + nums[j] == target) {
            return new int[] {i, j};
        }
        return findTwoSum(nums, target, i, j+1);
    }
}
