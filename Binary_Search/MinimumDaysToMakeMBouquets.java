public class MinimumDaysToMakeMBouquets {
    public static void main(String[] args) {
        int[] bloomDay = {7,7,7,7,13,11,12,7};
        int m = 2;
        int k = 3;
        System.out.println(minDaysOfMBouquets(bloomDay, m, k));
    }

    public static int roseGarden(int[] arr, int m, int k) {
        long val = m * k;

        if(val > arr.length) return -1;

        int mini = Integer.MAX_VALUE, maxi = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            mini = Math.min(mini, arr[i]);
            mini = Math.max(maxi, arr[i]);
        }
        int low = mini, high = maxi;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(possible(arr, mid, m, k)) {
                high = mid - 1;
            }

            else low = mid + 1;
        }

        return low;
    }

    public static boolean possible(int[] arr, int day, int m, int k) {
        int cnt = 0;
        int noOfB = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] <= day) cnt++;

            else {
                noOfB += (cnt / k);
                cnt = 0;
            }
        }
        noOfB += (cnt / k);
        return noOfB >= m;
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

    public static int findMin(int[] arr) {
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < min) {
                min = arr[i];
            }
        }
        
        return min;
    }

    public static boolean isMBouquetsPossible(int[] arr, int day, int m, int k) {
        int count = 0;
        int noOfBouquets = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] <= day) count++;

            else {
                noOfBouquets += (count / k);
                count = 0;
            }
        }
        noOfBouquets += (count / k);

        return noOfBouquets >= m;
    }

    public static int minDaysOfMBouquets(int[] arr, int m, int k) {
        int low = findMin(arr);
        int high = findMax(arr);
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(isMBouquetsPossible(arr, mid, m, k)) {
                ans = Math.min(ans, mid);
                high = mid - 1;
            }

            else low = mid + 1;
        }

        return ans;
    }
}