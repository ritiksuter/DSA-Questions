public class SmallestDivisorGivenAThreshold {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 5, 9 };
        int threshold = 6;
        System.out.println(sumByD(arr, threshold));
    }

    public static int sumByD(int[] arr, int threshold) {
        int low = 1;
        int high = findMax(arr);
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(thresholdSum(arr, mid) <= threshold) {
                ans = Math.min(ans, mid);
                high = mid - 1;
            }

            else low = mid + 1;
        }

        return ans;
    }

    public static int thresholdSum(int[] arr, int mid) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += Math.ceil((double) ((arr[i]) / (double) (mid)));
        }

        return sum;
    }

    public static int findMax(int[] arr) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(max < arr[i]) {
                max = arr[i];
            }
        }

        return max;
    }

}