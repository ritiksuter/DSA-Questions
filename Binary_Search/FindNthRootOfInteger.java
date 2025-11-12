public class FindNthRootOfInteger {
    public static void main(String[] args) {
        int m = 64;
        int n = 3;
        System.out.println(nthRoot(m, n));
    }

    public static int func(int mid, int n) {
        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = ans * mid;
        }

        return ans;
    }

    public static int nthRoot(int m, int n) {
        int low = 1;
        int high = m;

        while(low <= high) {
            int mid = (low + high) / 2;
            int midN = func(mid, n);

            if(midN == m) return mid;

            else if(midN >= m) high = mid - 1;

            else low  = mid + 1;
        }

        return -1;
    }
}