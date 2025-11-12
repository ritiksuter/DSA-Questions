import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Print1ToNUsingRecursion {
    public static void main(String[] args) {
        // int n = 8;
        // int[] arr = {1,2,3,4,5,6,7,8};
        // System.out.println(Arrays.toString(arr));
        // reverse(arr, n);
        // System.out.println(Arrays.toString(arr));

        // String s = "race a car";
        // boolean ans = isPalindrome(s);
        // System.out.println(ans);

        int[] arr = {1,2,1,3,3};
        System.out.println(countFrequencies(arr));
    }

    public static void func(int n) {
        if (n == 0)
            return;
        func(n - 1);
        System.out.println(n);
    }

    public static void printNumbers(int n) {
        if (n == 0)
            return;
        System.out.println(n);
        printNumbers(n - 1);
    }

    public static int NnumbersSum(int N) {
        if (N == 0)
            return 0;
        return N + NnumbersSum(N - 1);
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * factorial(n - 1);
    }

    public static void reverse(int[] arr, int n) {
        if (n <= (arr.length / 2))
            return;
        int temp = arr[arr.length - n];
        arr[arr.length - n] = arr[n - 1];
        arr[n - 1] = temp;
        reverse(arr, n - 1);
    }

    public static boolean isPalindrome(String s) {
        String replaceAll = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        for (int i = 0; i < replaceAll.length(); i++) {
            if(replaceAll.charAt(i) != replaceAll.charAt(replaceAll.length() - 1 - i)) return false;
        }
        return true;
    }

     public static List<List<Integer>> countFrequencies(int[] nums) {
        Map<Integer, Integer> mpp = new HashMap<>();

        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0; i < nums.length; i++) {
            mpp.put(nums[i], mpp.getOrDefault(nums[i], 0) + 1);
        }

        for(Map.Entry<Integer, Integer> m : mpp.entrySet()) {
            list.add(Arrays.asList(m.getKey(), m.getValue()));
        }
        return list;
    }
}

// amanaplanacanalpanama