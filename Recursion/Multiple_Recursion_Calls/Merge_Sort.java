package Java.Recursion.Multiple_Recursion_Calls;

import java.util.Arrays;
import java.util.Stack;

public class Merge_Sort {
    public static void main(String[] args) {
        int[] arr = {3,1,2,4,1,5,2,6,4};
        System.out.println(Arrays.toString(arr));
        mergeSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void mergeSort(int[] arr, int low, int high) {
        if(low == high) return ;
        int mid = (low + high) / 2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr, low, mid, high);
    }
    static void merge(int[] arr, int low, int mid, int high) {
        Stack<Integer> temp = new Stack<>();
        int left = low;
        int right = mid+1;
        while(left <= mid && right <= high) {
            if(arr[left] <= arr[right]) {
                temp.push(arr[left]);
                left++;
            }
            else {
                temp.push(arr[right]);
                right++;
            }
        }
        while(left <= mid) {
            temp.push(arr[left]);
            left++;
        }
        while(right <= high) {
            temp.push(arr[right]);
            right++;
        }
    }
}