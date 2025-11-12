public class Armstrong {
    public static void main(String[] args) {
        
    }
    public static boolean isArmstrong(int n) {
        int res = n;
        int sum = 0;

        int count = countDigits(n);

        while(n != 0) {
            int rem = n % 10;
            sum += (int) Math.pow(rem, count);
            n = n / 10;
        }

        if(res == sum) {
            return true;
        }
        return false;
    }

    public static int countDigits(int x) {
        int count = 0;
        while(x != 0) {
            count++;
            x = x / 10;
        }
        return count;
    }
}
