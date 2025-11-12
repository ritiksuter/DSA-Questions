package Java.Recursion;

public class OneToN {
    public static void main(String[] args) {
        NToOne(4);
    }
    static void oneToN(int n) {
        if(n == 0) return ;
        oneToN(n-1);
        System.out.println(n);
    }
    static void NToOne(int n) {
        if(n == 0) return ;
        System.out.println(n);
        NToOne(n-1);
    }
}