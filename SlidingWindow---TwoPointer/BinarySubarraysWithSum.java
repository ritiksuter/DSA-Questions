public class BinarySubarraysWithSum {
    public static void main(String[] args) {
        int[] arr = {2,2,2,1,2,2,1,2,2,2};
        int goal = 2;
        int ans = countSubArrays(arr, goal);
        System.out.println(ans);
    }
    public static int countSubArrays(int[] arr, int goal) {
        int l1 = func(arr, goal);
        int l2 = func(arr, goal-1);

        return l1 - l2;
    }

    private static int func(int[] arr, int goal) {
        if(goal < 0) return 0;
        int left = 0, right = 0, sum = 0, cnt = 0;

        while(right < arr.length) {
            sum = sum + (arr[right] % 2);

            while(sum > goal) {
                sum = sum - (arr[left] % 2);
                left = left + 1;
            }
            cnt = cnt + (right - left + 1);
            right = right + 1;
        }
        return cnt;
    }
}