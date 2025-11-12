import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        System.out.println(Arrays.toString(arr));
        mergeSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length-1);
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if(left == right) return ;
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid+1, right);
        merge(arr, left, mid, right);
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        List<Integer> temp = new ArrayList<>();
        int low = left;
        int high = mid+1;

        while(low <= mid && high <= right) {
            if(arr[left] <= arr[right]) {
                temp.add(arr[low]);
                low++;
            }
            else {
                temp.add(arr[high]);
                high++;
            }
        }

        while(low <= mid) {
            temp.add(arr[low]);
            low++;
        }

        while(high <= right) {
            temp.add(arr[high]);
            high++;
        }

        for (int i = left; i <= right; i++) {
            arr[i] = temp.get(i-left);
        }
    }

    public void swap(int[] arr, int left, int right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }
}