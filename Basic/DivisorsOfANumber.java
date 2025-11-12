import java.util.ArrayList;
import java.util.Arrays;

public class DivisorsOfANumber {
    public static void main(String[] args) {
        int n = 8;
        int[] ans = divisors(n);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] divisors(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if(n % i == 0) list.add(i);
        }

        int[] ans = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}