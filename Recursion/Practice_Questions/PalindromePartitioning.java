package Java.Recursion.Practice_Questions;

import java.util.ArrayList;
import java.util.List;

public class PalindromePartitioning {
    public static void main(String[] args) {
        String s = "a";
        System.out.println(partition(s));
    }
    public static List<List<String>> partition(String s) {
        List<List<String>> list = new ArrayList<>();
        List<String> str = new ArrayList<>();
        func(0, s, str, list);
        return list;
    }
    public static void func(int index, String s, List<String> path, List<List<String>> res) {
        if(index == s.length()) {
            res.add(new ArrayList<>(path));
            return ;
        }
        for (int i = index; i < s.length(); i++) {
            if(isPalindrome(s, index, i)) {
                path.add(s.substring(index, i+1));
                func(i+1, s, path, res);
                path.remove(path.size()-1);
            }
        }
    }
    public static boolean isPalindrome(String s, int left, int right) {
        if(left >= right) return true;
        if(s.charAt(left) != s.charAt(right)) return false;
        return isPalindrome(s, left+1, right-1);
    }
}