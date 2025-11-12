package Java.Recursion;

public class FactorialOfANumber {
    public static void main(String[] args) {
        System.out.println(returnFactorial(6, 1));
        factorial(6, 1);
    }
    static int factorialFunctionalWay(int n) {
        if(n == 1) return 1;
        return n * factorialFunctionalWay(n - 1);
    }
    static void factorial(int n, int prod) {
        if(n == 1) {
            System.out.println(prod);
            return ;
        }
        factorial(n - 1, prod * n);
    }
    static int returnFactorial(int n, int prod) {
        if(n == 1) return prod;
        return returnFactorial(n - 1, prod * n);
    }
}