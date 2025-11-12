package Java.Recursion.Multiple_Recursion_Calls;

import java.util.Stack;

public class Print_All_Subsequences {
    public static void main(String[] args) {
        int[] arr = { 3, 2, 1 };
        Stack<Integer> ds = new Stack<>();
        // subsequences(0, ds, arr, arr.length);
        subsequencesSum(0, ds, arr, arr.length, 2);
    }

    static void subsequences(int index, Stack<Integer> ds, int[] arr, int n) {
        if (index == n) {
            System.out.println(ds);
            return;
        }
        ds.push(arr[index]);
        subsequences(index + 1, ds, arr, n);
        ds.pop();
        subsequences(index + 1, ds, arr, n);
    }

    static void subsequencesSum(int index, Stack<Integer> ds, int[] arr, int n, int s) {
        if (index == n) {
            // System.out.println(sumDs(ds));
            if(sumDs(ds) == s) System.out.println(ds);
            return;
        }
        ds.push(arr[index]);
        subsequencesSum(index + 1, ds, arr, n, s);
        ds.pop();
        subsequencesSum(index + 1, ds, arr, n, s);
    }
    static int sumDs(Stack<Integer> ds) {
        int sum = 0;
        for (int nums : ds) {
            sum += nums;
        }
        return sum;
    }
}