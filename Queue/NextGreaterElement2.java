import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement2 {
    public static void main(String[] args) {
        int[] arr = {2,10,12,1,11};
        int[] result = nextGreaterElement2(arr);
        System.out.println(Arrays.toString(result));
    }
    public static int[] nextGreaterElement2(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] nge = new int[arr.length];

        for (int i = (arr.length * 2) - 1; i >= 0; i--) {
            while(!stack.empty() && stack.peek() <= arr[i % arr.length]) {
                stack.pop();
            }
            if(i < arr.length) {
                if(stack.empty()) nge[i] = -1;
                else nge[i] = stack.peek();
            }
            stack.push(arr[i % arr.length]);
        }
        return nge;
    }
}