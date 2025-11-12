public class Binary_Search {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 8, 9};
        int target = 9;
        System.out.println(binary_Search(arr, target, 0, arr.length-1));
    }
    public static int binary_Search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] == target) return mid;

            else if(arr[mid] > target) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return -1;
    }

    public static int binary_Search(int[] arr, int target, int low, int high) {
        if(low > high) return -1;

        int mid = (low + high) / 2;

        if(arr[mid] == target) return mid;

        if(arr[mid] > target) return binary_Search(arr, target, low, mid-1);

        return binary_Search(arr, target, mid+1, high);
    }
}