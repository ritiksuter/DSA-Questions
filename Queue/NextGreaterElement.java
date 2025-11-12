import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        int[] arr = {6,0,8,1,3};
        int[] res = findNGE(arr);
        System.out.println(Arrays.toString(res));
    }
    public static int[] findNGE(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[arr.length];

        for (int i = arr.length-1; i >= 0; i--) {
            while(!st.empty() && st.peek() <= arr[i]) st.pop();
            if(st.empty()) nge[i] = -1;
            else nge[i] = st.peek();
            st.push(arr[i]); 
        }
        return nge;
    }
}
