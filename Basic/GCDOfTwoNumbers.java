import java.util.ArrayList;

public class GCDOfTwoNumbers {
    public static void main(String[] args) {
        int n1 = 403;
        int n2 = 434;
        int ans = GCD(n1, n2);
        System.out.println(ans);
    }

    public static int GCD(int n1, int n2) {
        ArrayList<Integer> d1 = findDivisors(n1);
        ArrayList<Integer> d2 = findDivisors(n2);

        int gcd = 1;

        for (int i : d1) {
            if (d2.contains(i)) gcd = i;
        }
        return gcd;
    }

    public static ArrayList<Integer> findDivisors(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (n % i == 0)
                list.add(i);
        }
        return list;
    }
}