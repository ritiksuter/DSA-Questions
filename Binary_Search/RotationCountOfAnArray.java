public class RotationCountOfAnArray {
    public static void main(String[] args) {
        int[] arr = { 0,1,-5,-3,-2,-1 };
        // System.out.println(findIndex(arr, countRotation(arr, arr.length)));
        System.out.println(countRotation(arr, arr.length));
    }

    public static int countRotation(int[] arr, int n) {
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[low] <= arr[high]) {
                ans = Math.min(ans, arr[low]);
                break;
            }

            if (arr[low] <= arr[mid]) {
                ans = Math.min(ans, arr[mid]);
                low = mid + 1;
            }

            else {
                ans = Math.min(ans, arr[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }

    public static int findIndex(int[] arr, int ans) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == ans) {
                return i;
            }
        }
        return -1;
    }

    public static int countRotation2(int[] arr, int n) {
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;
        int index = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[low] <= arr[high]) {
                if (arr[low] < ans) {
                    index = low;
                    ans = arr[low];
                }
                break;
            }

            if (arr[low] <= arr[mid]) {
                if (arr[low] < ans) {
                    index = low;
                    ans = arr[low];
                }
                low = mid + 1;
            }

            else {
                if (arr[mid] < ans) {
                    index = mid;
                    ans = arr[mid];
                }
                high = mid - 1;
            }
        }

        return index;
    }
}