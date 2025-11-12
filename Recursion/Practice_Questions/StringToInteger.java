package Java.Recursion.Practice_Questions;

public class StringToInteger {
    public static void main(String[] args) {
        String s = "-042";
        System.out.println((myAtoi(s)));
    }

    static int stringToInteger(String s, int index, int ans, int sign) {
        if(index == s.length()) {
            return ans * sign;
        }
        if(!isDigit(s.charAt(index))) {
            return ans * sign;
        }
        int digit = s.charAt(index) - '0';

        if (ans > (Integer.MAX_VALUE - digit) / 10) {
            return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }

        ans = ans * 10 + digit;
        return stringToInteger(s, index+1, ans, sign);
    }

    static int myAtoi(String s) {
        s = s.trim();
        if(s.isEmpty()) return 0;

        int index = 0;
        int sign = 1;

        if(s.charAt(index) == '+') {
            index++;
        }
        else if(s.charAt(index) == '-') {
            sign = -1;
            index++;
        }

        return stringToInteger(s, index, 0, sign);
    }

    public static boolean isDigit(char ch) {
        return Character.isDigit(ch);
    }
}