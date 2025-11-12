public class MinimumInsertionStepsToMakeAStringPalindrome {
    public static void main(String[] args) {
        String s = "zzazz";
        int ans = minInsertions(s);
        System.out.println(ans);
    }
    public static int minInsertions(String s) {
        String sr = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int m = sr.length();
        int lcsLen = lcs(s, sr, n-1, m-1);
        return n - lcsLen;
    }

    public static int lcs(String s1, String s2, int i, int j) {
        if(i < 0 || j < 0) return 0;

        if(s1.charAt(i) == s1.charAt(j)) return 1 + lcs(s1, s2, i-1, j-1);

        return Math.max(lcs(s1, s2, i-1, j), lcs(s1, s2, i, j-1));
    }
}