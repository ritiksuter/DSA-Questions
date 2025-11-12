public class SqrtOfANumber {
    public static void main(String[] args) {
        int n = 51;
        System.out.println(findSqrt(n));
    }

    public static int findSqrt(int n) {
        int low = 0;
        int high = n;
        int ans = 1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if((mid * mid) <= n) {
                ans = mid;
                low = mid + 1;
            }

            else high = mid - 1;
        }

        return ans;
    }
}