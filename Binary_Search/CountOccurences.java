public class CountOccurences {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,8,8,8,11,13};
        int target = 8;
        System.out.println(countOccurences(arr, target, arr.length));
    }

    public static int countOccurences(int[] arr, int target, int n) {
        int firstOccurence = lowerBound(arr, target, n);
        int lastOccurence = upperBound(arr, target, n) - 1;

        if(firstOccurence == -1 && arr[firstOccurence] != target) return 0;

        return lastOccurence - firstOccurence + 1;
    }

    public static int lowerBound(int[] arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = -1;

        while(low <= high) {
            int mid = (low + high) / 2;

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

    public static int upperBound(int[] arr, int target, int n) {
        int low = 0;
        int high = n - 1;
        int ans = -1;

        while(low <= high) {
            int mid = (low + high) / 2;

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