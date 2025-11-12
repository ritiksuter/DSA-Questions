public class LongestCommonSubsequence {
    public static void main(String[] args) {
        String text1 = "abc";
        String text2 = "abc";
        int ans = longestCommonSubsequence(text1, text2);
        System.out.println(ans);
    }
    public static int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        // int[][] dp = new int[n][m];
        return func(text1, text2, n - 1, m - 1);
    }
    public static int func(String text1,String text2, int i, int j) {
        if(i < 0 || j < 0) return 0;

        if(text1.charAt(i) == text2.charAt(j)) return 1 + func(text1, text2, i-1, j-1);

        return Math.max(func(text1, text2, i-1, j), func(text1, text2, i, j-1));
    }
}