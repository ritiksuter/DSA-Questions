import java.util.Arrays;
import java.util.Stack;

public class PreviousSmallestElement {
    public static void main(String[] args) {
        int[] arr = {5,7,9,6,7,4,5,1,3,7};
        int[] result = previousSmallestElement(arr);
        System.out.println(Arrays.toString(result));
    }
    public static int[] previousSmallestElement(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] pse = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            while(!stack.isEmpty() && stack.peek() >= arr[i]) {
                stack.pop();
            }
            if(stack.empty()) pse[i] = -1;
            else pse[i] = stack.peek();
            stack.push(arr[i]);
        }
        return pse;
    }
}
