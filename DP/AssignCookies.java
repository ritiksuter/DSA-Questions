import java.util.Arrays;

public class AssignCookies {
    public static void main(String[] args) {
        int[] g = {1,2};
        int[] s = {1,2,3};
        int ans = findContentChildren(g, s);
        System.out.println(ans);
    }
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int leftArrPtr = 0;
        int rightArrPtr = 0;
        int count = 0;

        while(leftArrPtr < g.length && rightArrPtr < s.length) {
            if(g[leftArrPtr] <= s[rightArrPtr]) {
                leftArrPtr++;
                rightArrPtr++;
                count++;
            }
            else {
                rightArrPtr++;
            }
        }
        return count;
    }
}