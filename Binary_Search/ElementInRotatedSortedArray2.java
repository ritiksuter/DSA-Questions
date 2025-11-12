public class ElementInRotatedSortedArray2 {
    public static void main(String[] args) {
        int[] arr = {7,8,1,2,3,3,3,4,5,6};
        int target = 0;
        System.out.println(isElementPresent(arr, target, arr.length));
    }

    public static boolean isElementPresent(int[] arr, int target, int n) {
        int low = 0;
        int high = n - 1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] == target) return true;

            // Left Sorted
            if(arr[low] <= arr[mid]) {
                if(arr[low] <= target && arr[mid] >= target) {
                    high = mid - 1;
                }
                else {
                    low = mid + 1;
                }
            }

            // Right Sorted
            else {
                if(arr[mid] <= target && arr[high] >= target) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }

        return false;
    }
}