public class CountPartitionWithGivenDifference {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int diff = 1;
        int n = arr.length - 1;
        int ans = countPartitions(n, diff, arr);
        System.out.println(ans);
    }

    public static int countPartitions(int n, int diff, int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return func(arr, n, (sum - diff) / 2);
    }

    public static int func(int[] arr, int ind, int target) {
        if(ind == 0) {
            if(target == 0 && arr[0] == 0) return 2;
            if(target == 0 || target == arr[0]) return 1;
            return 0;
        }

        int notPick = func(arr, ind - 1, target);
        int pick = 0;
        if(arr[ind] <= target) {
            pick = func(arr, ind - 1, target - arr[ind]);
        }

        return pick + notPick;
    }
}