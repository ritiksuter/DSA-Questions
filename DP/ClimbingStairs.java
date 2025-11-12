public class ClimbingStairs {
    public static void main(String[] args) {
        int n = 3;
        int totalWays = climbStairs(n);
        System.out.println(totalWays);
    }

    public static int climbStairs(int n) {
        if(n == 0) return 1;

        if(n < 0) return 0;
        
        int oneStep = climbStairs(n - 1);
        int twoSteps = climbStairs(n - 2);

        return oneStep + twoSteps;
    }
}