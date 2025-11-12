package Java.Recursion.Practice_Questions;

public class SubsequenceSum {
    public static void main(String[] args) {
        int[] nums = {4, 9, 2, 5, 1};
        System.out.println(isCountSubsequenceWithTargetSum(nums, 14));
    }
    public static int countSubsequenceWithTargetSum(int[] nums, int k) {
        return count(nums, k, 0, 0);
    }
    static int count(int[] arr, int k, int index, int sum) {
        if(index == arr.length) {
            return k == sum ? 1 : 0;
        }

        int pick = count(arr, k, index+1, sum+arr[index]);
        int notPick = count(arr, k, index+1, sum);


        return pick + notPick;
    }
    public static boolean isCountSubsequenceWithTargetSum(int[] nums, int k) {
        return isSum(nums, k, 0, 0);
    }
    static boolean isSum(int[] arr, int k, int index, int sum) {
        if(index == arr.length) {
            return k == sum ? true : false;
        }

        boolean pick = isSum(arr, k, index+1, sum+arr[index]);
        boolean notPick = isSum(arr, k, index+1, sum);

        return pick || notPick;
    }
}
