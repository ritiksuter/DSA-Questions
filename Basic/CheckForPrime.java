public class CheckForPrime {
    public static void main(String[] args) {
        int n = 10;
        boolean ans = isPrime(n);
        System.out.println(ans);
    }
    public static boolean isPrime(int n) {
        if(n == 1 || n == 0) return false;

        int count = 2;
        for (int i = 2; i <= (n / 2); i++) {
            if(n % i == 0) {
                count++;
            }
        }
        if(count == 2) return true;

        return false;
    }
}