public class CountDigits {
    public static void main(String[] args) {
        int n = 14;
        int count = 1;
        
        while(n != 0) {
            n = n % 10;
            count++;
            n = n / 10;
        }
        System.out.println(count);
    }
}