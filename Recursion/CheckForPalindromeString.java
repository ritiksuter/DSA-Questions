package Java.Recursion;

public class CheckForPalindromeString {
    public static void main(String[] args) {
        System.out.println(isPalindrome("madam", 0));
    }

    static boolean isPalindrome(String str, int i) {
        if(i >= (str.length())/2) return true;
        if(str.charAt(i) != str.charAt(str.length()-1-i)) return false;
        return isPalindrome(str, i+1);
    }
}