public class PintersPartition {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int k = 2;
        System.out.println(paintersPartition(arr, k));
    }

    public static int paintersPartition(int[] arr, int k) {
        return findPages(arr, k);
    }

    public static int findPages(int[] arr, int students) {
        int low = findMax(arr);
        int high = sum(arr);
        int ans = -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            if(countStudents(arr, mid) <= students) {
                ans = mid;
                high = mid - 1;
            }
            
            else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static int countStudents(int[] arr, int mid) {
        int count = 1;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            if((arr[i] + sum) > mid) {
                count += 1;
                sum = arr[i];
            }

            else sum += arr[i];
        }
        return count;
    }

    public static int sum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    public static int findMax(int[] arr) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
}