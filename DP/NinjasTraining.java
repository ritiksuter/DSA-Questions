public class NinjasTraining {
    public static void main(String[] args) {
        int[][] matrix = {{10,40,70}, {20,50,80}, {30,60,90}};
        int ans = ninjaTraining(matrix);
        System.out.println(ans);
    }
    public static int ninjaTraining(int[][] matrix) {
        return func(matrix.length - 1, -1, matrix);
    }

    public static int func(int day, int last, int[][] matrix) {
        if(day == 0) {
            int maxi = 0;
            for (int task = 0; task < 3; task++) {
                if(task != last) {
                    maxi = Math.max(maxi, matrix[0][task]);
                }
            }
            return maxi;
        }
        int maxi = 0;
        for (int task = 0; task < 3; task++) {
            if(task != last) {
                int point = matrix[day][task] + func(day - 1, task, matrix);
                maxi = Math.max(maxi, point);
            }
        }
        return maxi;
    }
}