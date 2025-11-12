package Java.Recursion.Practice_Questions;

public class Pow {
    public static void main(String[] args) {
        double x = 2.00000;
        int n = -2;
        System.out.println(myPow2(x, n, x));
        // System.out.println(result);
        // myPow2(x, n, x);
    }
    public static double myPow(double x, int n) {
        if(x == 1) {
            return 1;
        }
        if(x == 0) {
            return 0;
        }
        if(n < 0) {
            return 1 / myPow(x, -n);
        }
        if(n == 0) {
            return 1;
        }
        double half = myPow(x, n/2);
        if(n % 2 == 0) return half*half;
        else return half*half*x;
    }
    public static double myPow2(double x, int n, double ans) {
        if(n < 0) {
            return (1 / myPow2(x, -n, ans));
        }
        if(n == 0) {
            return 1;
        }
        if(n == 1) {
            return ans;
        }
        return myPow2(x, n-1, ans*x);
    }
}
