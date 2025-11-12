import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElementPractice {
    public static void main(String[] args) {
        int[] arr = {6,0,8,1,3};
        int[] result = nextGreaterElement(arr);
        System.out.println(Arrays.toString(result));
    }
    public static int[] nextGreaterElement(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] nge = new int[arr.length];

        for (int i = arr.length-1; i >= 0; i--) {
            while(!stack.empty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            if(stack.empty()) nge[i] = -1;
            else nge[i] = stack.peek();
            stack.push(arr[i]);
        }
        return nge;
    }
}
