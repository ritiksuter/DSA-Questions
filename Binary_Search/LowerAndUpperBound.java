public class LowerAndUpperBound {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 30, 40, 50 };
        int target = 30;
        System.out.println(lowerBound(arr, target, arr.length));
        System.out.println(upperBound(arr, target, arr.length));
    }

    public static int lowerBound(int[] arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static int upperBound(int[] arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = n;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] > target) {
                ans = mid;
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}