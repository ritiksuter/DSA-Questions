public class FindPeakElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,5,1};
        System.out.println(peakElement(arr));
    }

    public static int peakElement(int[] arr) {
        if(arr.length == 0) return 0;

        if(arr[0] > arr[1]) return 1;

        int low = 1;
        int high = arr.length - 2;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] > arr[mid+1] && arr[mid] > arr[mid-1]) return mid;

            else if(arr[mid] > arr[mid-1]) low = mid + 1;

            else if(arr[mid] > arr[mid+1]) high = mid - 1;
        }

        return -1;
    }
}