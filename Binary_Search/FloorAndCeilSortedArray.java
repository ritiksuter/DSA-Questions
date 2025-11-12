import java.util.Arrays;

public class FloorAndCeilSortedArray {
    public static void main(String[] args) {
        int[] arr = {10,20,30,30,30,40,50};
        int target = 25;
        System.out.println(Arrays.toString(floorAndCeilSortedArray(arr, target)));
    }

    public static int[] floorAndCeilSortedArray(int[] arr, int target) {
        return new int[] {floor(arr, target), ceil(arr, target)};
    }

    public static int ceil(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] >= target) {
                ans = arr[mid];
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static int floor(int[] arr, int target) {
        
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] <= target) {
                ans = arr[mid];
                low = mid + 1;
            }
            
            else {
                high = mid - 1;
            }
        }
        return ans;
    }
}