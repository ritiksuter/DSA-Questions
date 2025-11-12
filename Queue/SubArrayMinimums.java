import java.util.Stack;

public class SubArrayMinimums {
    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 4};
        System.out.println(sum(arr)); // Expected output: 17
    }

    public static int sum(int[] arr) {
        int[] nse = findNSE(arr);
        int[] pse = findPSE(arr);
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            int left = i - pse[i];
            int right = nse[i] - i;
            total += left * right * arr[i];
        }
        return total;
    }

    public static int[] findNSE(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] nse = new int[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }
            nse[i] = st.isEmpty() ? arr.length : st.peek();
            st.push(i);
        }
        return nse;
    }

    public static int[] findPSE(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] pse = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            pse[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return pse;
    }
}