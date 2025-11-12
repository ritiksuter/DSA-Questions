public class CheckPalindrome {
    public static void main(String[] args) {
        int x = 121;
        System.out.println(isPalindrome(x));
    }
    public static boolean isPalindrome(int x) {
        boolean isNegative = x < 0;

        if(isNegative) return false;

        int prev = x;
        int rev = 0;

        while(x != 0) {
            if(rev > Integer.MAX_VALUE / 10) return false;
            if(rev < Integer.MIN_VALUE / 10) return false;

            int rem = x % 10;
            rev = (rev * 10) + rem;
            x = x / 10;
        }

        if(rev == prev) {
            return true;
        }

        return false;
    }
}