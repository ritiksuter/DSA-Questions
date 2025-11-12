public class SearchInsertPosition {
    public static void main(String[] args) {
        int[] arr = {1,2,4,7};
        int target = 6;
        System.out.println(insertPosition(arr, target));
    }

    public static int insertPosition(int[] arr, int target) {
        int len = arr.length;
        int low = 0;
        int high = len - 1;
        int ans = len;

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
}