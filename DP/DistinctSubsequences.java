public class DistinctSubsequences {
    public static void main(String[] args) {
        String s = "rabbbit";
        String t = "bit";
        int ans = numDistinct(s, t);
        System.out.println(ans);
    }

    public static int numDistinct(String s, String t) {
        return f(s, t, s.length()-1, t.length()-1);
    }

    public static int f(String s, String t, int i, int j) {
        if(j < 0) return 1;
        if(i < 0) return 0;

        if(s.charAt(i) == t.charAt(j)) {
            return f(s, t, i-1, j-1) + f(s, t, i-1, j);
        }

        return f(s, t, i-1, j);
    }
}
