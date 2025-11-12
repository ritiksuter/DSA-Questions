public class CapacityOfShipPackagesWithinDDays {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;
        System.out.println(leastWeightCapacity(arr, days));
    }

    public static int leastWeightCapacity(int[] arr, int days) {
        int low = findMax(arr);
        int high = sum(arr);

        while(low <= high) {
            int mid = (low + high) / 2;
            int noOfDays = findDays(arr, mid);

            if(noOfDays <= days) high = mid - 1;

            else low = mid + 1;
        }

        return low;
    }

    public static int findDays(int[] arr, int mid) {
        int days = 1;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            if(sum + arr[i] > mid) {  // written arr[i] because checking before adding the array that can become greater then mid.
                days += 1;
                sum = arr[i];
            }

            else {
                sum += arr[i];
            }
        }

        return days;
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