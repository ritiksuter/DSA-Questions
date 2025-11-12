public class SearchInfinteSortedArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,0};
        int target = 8;
        System.out.println(searchInfiteArrayElement(arr, target));
    }

    public static int searchInfiteArrayElement(int[] arr, int target) {
        int low = 0;
        int high = 1;

        while(arr[high] < target) {
            low = high;
            high = 2 * high;
        }
        return binary_Search(arr, target, low, high);
    }

    public static int binary_Search(int[] arr, int target, int low, int high) {
        if(low > high) return -1;

        int mid = (low + high) / 2;

        if(arr[mid] == target) return mid;

        if(arr[mid] > target) return binary_Search(arr, target, low, mid-1);

        return binary_Search(arr, target, mid+1, high);
    }
}