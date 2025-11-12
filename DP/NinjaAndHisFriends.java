public class NinjaAndHisFriends {
    public static void main(String[] args) {
        int[][] arr = {{2,3,1,2}, {3,4,2,2}, {5,6,3,5}};
        int ans = maxChocolates(arr);
        System.out.println(ans);
    }
    public static int maxChocolates(int[][] g) {
        return func(g, 0, 0, g[0].length - 1);
    }

    public static int func(int[][] g, int i, int j1, int j2) {
        if(j1 < 0 || j2 < 0 || j1 >= g[0].length || j2 >= g[0].length) return (int) -1e8;
        if(i == g.length - 1) {
            if(j1 == j2) return g[i][j1];
            else return g[i][j1] + g[i][j2]; 
        }
        int maxi = (int) -1e8;
        for (int dj1 = -1; dj1 <= +1; dj1++) {
            for (int dj2 = -1; dj2 <= +1; dj2++) {
                int value = 0;
                if(j1 == j2) value = g[i][j1];
                else value = g[i][j1] + g[i][j2];
                value += func(g, i + 1, j1 + dj1, j2 + dj2);
                maxi = Math.max(maxi, value);
            }
        }
        return maxi;
    }
}