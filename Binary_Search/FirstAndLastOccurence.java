import java.util.Arrays;

public class FirstAndLastOccurence {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };
        int target = 30;
        System.out.println(Arrays.toString(firstAndLastOccurence(arr, target)));
    }

    public static int[] firstAndLastOccurence(int[] arr, int target) {
        int lb = firstOccurence(arr, target);

        if(lb == arr.length || arr[lb] != target) return new int[] {-1, -1};

        int ub = lastOccurence(arr, target) - 1;

        return new int[] {lb, ub};
    }

    public static int firstOccurence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static int lastOccurence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(arr[mid] > target) {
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