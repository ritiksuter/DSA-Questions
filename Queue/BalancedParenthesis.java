import java.util.Stack;

public class BalancedParenthesis {
    public static void main(String[] args) {
        System.out.println(isBalanced("()[{} [])"));
    }
    public static boolean isBalanced(String exp) {
        Stack<Character> stack = new Stack<>();
        for(char ch : exp.toCharArray()) {
            if(ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else if(ch == ')' || ch == '}' || ch == ']') {
                if(stack.isEmpty()) return false;
                char top = stack.pop();
                if(!isMatchingPair(top, ch)) return false;
            }
        }
        return stack.isEmpty();
    }
    public static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
