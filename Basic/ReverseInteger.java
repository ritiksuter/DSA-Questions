public class ReverseInteger {
    public static void main(String[] args) {
        int x = -(123);
        System.out.println(reverse(x));
    }
    public static int reverse(int x) {
        int ans = 0;

        while(x != 0) {
            if (ans > Integer.MAX_VALUE / 10) return 0;
            if (ans < Integer.MIN_VALUE / 10) return 0;
            
            int rem = x % 10;
            ans = (ans * 10) + rem;
            x = x / 10;
        }
        return ans;
    }
}