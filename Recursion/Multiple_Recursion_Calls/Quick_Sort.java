package Java.Recursion.Multiple_Recursion_Calls;

public class Quick_Sort {
    public static void main(String[] args) {
        int[] arr = {4,6,2,5,7,9,1,3};
        quickSort(arr, 0, arr.length-1);
    }
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low;
        int j = high;
        while(i < j) {
            while(arr[i] <= pivot && i <= high-1) {
                i++;
            }
            while(arr[j] > pivot && j >= low+1) {
                j--;
            }
            if(i < j) swap(arr[i], arr[j]);
        }
        swap(arr[low], arr[j]);
        return j;
    }
    static void quickSort(int[] arr, int low, int high) {
        if(low < high) {
            int pIndex = partition(arr, low, high);
            quickSort(arr, low, pIndex-1);
            quickSort(arr, pIndex+1, high);
        }
    }
    static void swap(int x, int y) {
        int temp = x;
        x = y;
        y = temp;
    }
}