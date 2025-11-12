public class SubstringContainingAllCharacters {
    public static void main(String[] args) {
        String s = "bbacba";
        int ans = substringWithAllCharacters2(s);
        System.out.println(ans);
    }
    public static int substringWithAllCharacters(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            int[] hash = new int[3];
            for (int j = i; j < s.length(); j++) {
                hash[s.charAt(j) - 'a'] = 1;
                if(hash[0] + hash[1] + hash[2] == 3) {
                    count = count + 1;
                }
            }
        }
        return count;
    }

    public static int substringWithAllCharacters2(String s) {
        int[] lastseen = {-1,-1,-1};
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            lastseen[s.charAt(i) - 'a'] = i;
            if(lastseen[0] != -1 && lastseen[1] != -1 && lastseen[2] != -1) {
                count = count + (1 + Math.min(lastseen[0], Math.min(lastseen[1], lastseen[2])));
            }
        }
        return count;
    }
}