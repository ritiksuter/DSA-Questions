public class EditDistance {
    public static void main(String[] args) {
        String word1 = "horse";
        String word2 = "ros";
        int ans = minDistance(word1, word2);
        System.out.println(ans);
    }

    public static int minDistance(String word1, String word2) {
        return func(word1, word2, word1.length()-1, word2.length()-1);
    }

    public static int func(String s1, String s2, int i, int j) {
        if(i < 0) return j + 1;

        if(j < 0) return i + 1;
        
        if(s1.charAt(i) == s2.charAt(j)) {
            return func(s1, s2, i-1, j-1);
        }

        return 1 + Math.min(func(s1, s2, i-1, j), Math.min(func(s1, s2, i, j-1), func(s1, s2, i-1, j-1)));
    }
}
