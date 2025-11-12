package Java.Recursion;

import java.util.Arrays;

public class SwapArray {
    public static void main(String[] args) {
        int[] arr = {4,3,2,1,0};
        swapArray2(arr, 0);
    }
    static int[] swapArrayUsingRecurrence(int[] arr, int start, int end) {
        if(end <= start) return arr;

        swap(arr, start, end);
        return swapArrayUsingRecurrence(arr, start + 1, end - 1);
    }

    static void swapArray2(int[] arr, int i) {
        if(i >= (arr.length)/2) {
            System.out.println(Arrays.toString(arr));
            return ;
        }
        swap(arr, i, arr.length-1-i);
        swapArray2(arr, i+1);
    }

    static int[] swapArray(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n/2; i++) {
            swap(arr, i, n-i-1);
        }
        return arr;
    }
    static void swap(int[] arr, int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}