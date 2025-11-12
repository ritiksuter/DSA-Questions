import java.util.Stack;

class MinStack {
    Stack<Integer> st = new Stack<>();
    int min = Integer.MAX_VALUE;

    public void push(int val) {
        if(st.empty()) {
            min = val;
            st.push(val);
        }
        else {
            if(val > min) {
                st.push(val);
            }
            else {
                st.push(2 * val - min);
                min = val;
            }
        }
    }
    
    public int getMin() {
        return min;
    }
    
    public void pop() {
        if(st.empty()) {
            return ;
        }
        int n = st.peek();
        st.pop();
        if(n < min) {
            min = 2 * min - n;
        }
    }

    public int top() {
        if(st.empty()) return -1;
        int n = st.peek();
        if(min < n) return n;
        return min;
    }
}

public class ImplementMinStack {
    public static void main(String[] args) {
        MinStack mn = new MinStack();
        mn.push(12);
        mn.push(15);
        mn.push(10);
        System.out.println(mn.getMin());
        mn.pop();
        System.out.println(mn.top());
        System.out.println(mn.getMin());
    }
}
