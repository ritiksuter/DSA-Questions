public class SingleElementInSortedArray {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,3,3,4,5,5,6,6};
        System.out.println(searchSingleElementInArray(arr));
    }

    public static int searchSingleElementInArray(int[] arr) {
        int low = 1;
        int high = arr.length-2;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(arr[mid] != arr[mid - 1] && arr[mid] != arr[mid+1]) return arr[mid];

            // We are in left
            if((mid % 2 == 1 && arr[mid] == arr[mid-1]) || (mid % 2 == 0 && arr[mid] == arr[mid+1])) {
                low = mid + 1;
            }

            // We are on right
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}