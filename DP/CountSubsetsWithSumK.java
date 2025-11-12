public class CountSubsetsWithSumK {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 5;
        int ans = perfectSum(arr, k);
        System.out.println(ans);
    }

    public static int perfectSum(int[] arr, int k) {
        return func(arr, arr.length - 1, k);
    }

    public static int func(int[] arr, int ind, int k) {
        if(ind == 0) {
            if(k == 0 && arr[0] == 0) return 2;
            if(k == 0 || arr[0] == k) return 1;
            return 0;
        }

        int notPick = func(arr, ind - 1, k);
        int pick = 0;
        if(arr[ind] <= k) {
            pick = func(arr, ind - 1, k - arr[ind]);
        }
        return pick + notPick;
    }
}