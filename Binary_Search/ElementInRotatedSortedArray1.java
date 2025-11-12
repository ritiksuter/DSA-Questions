public class ElementInRotatedSortedArray1 {
    public static void main(String[] args) {
        int[] arr = {7,8,1,1,2,3,3,4,5,6};
        int target = 3;
        System.out.println(findIndex(arr, target));
    }

    public static int findIndex(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] == target) return mid;

            // Left Sorted
            if(arr[low] <= arr[mid]) {
                if(arr[low] <= target && target <= arr[mid]) {
                    high = mid - 1;
                }
                else {
                    low = mid + 1;
                }
            }

            // Right Sorted
            else {
                if(arr[mid] <= target && target <= arr[high]) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
}