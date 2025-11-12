public class KokoEatingBananas {
    public static void main(String[] args) {
        int[] arr = {3,6,7,11};
        int h = 8;
        System.out.println(kokoEatingBananas(arr, h));
    }

    public static int kokoEatingBananas(int[] arr, int h) {
        int low = 1;
        int high = maxElementInArray(arr);
        int ans = -1;

        while(low <= high) {
            int mid = (low + high) / 2;
            int midN = func(arr, mid);

            if(midN <= h) {
                ans = mid;
                high = mid - 1;
            }

            else low = mid + 1;
        }

        return ans;
    }

    public static int func(int[] arr, int mid) {
        int ans = 0;

        for (int i = 0; i < arr.length; i++) {
            ans += (Math.ceil(((double) arr[i] / mid)));
        }

        return ans;
    }

    public static int maxElementInArray(int[] arr) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
}