package Java.Recursion;

public class SumOfFirstNNumbers {
    public static void main(String[] args) {
        System.out.println((sumUsingFunctionalWay(4)));
    }
    static void sum(int n, int sum) {
        if(n == 0) {
            System.out.println(sum);
            return ;
        }
        sum(n-1, sum+n);
    }
    static int sumUsingFunctionalWay(int n) {
        if(n == 1) return 1;
        return n + sumUsingFunctionalWay(n-1);
    }
}
