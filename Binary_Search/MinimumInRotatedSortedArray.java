public class MinimumInRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5 , 1 };
        System.out.println(searchMinimumIndex(arr, arr.length));
    }

    public static int searchMinimumIndex(int[] arr, int n) {
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[low] <= arr[mid]) {
                ans = Math.min(ans, arr[mid]);
                low = mid + 1;
            } else {
                ans = Math.min(ans, arr[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }
}