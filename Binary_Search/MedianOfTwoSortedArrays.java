import java.util.ArrayList;
import java.util.List;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2 };
        int[] arr2 = { 3, 4 };
        System.out.println(medianOfSortedArrays(arr1, arr2));
    }

    public static int median(int[] arr1, int[] arr2) {
        int n = arr1.length + arr2.length;
        List<Integer> merge = merge(arr1, arr2);

        if (n % 2 != 0)
            return merge.get(n / 2);

        return (merge.get((n - 1) / 2) + merge.get(n / 2)) / 2;
    }

    public static List<Integer> merge(int[] arr1, int[] arr2) {
        List<Integer> list = new ArrayList<>();
        int i = 0, j = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                list.add(arr1[i]);
                i++;
            } else {
                list.add(arr2[j]);
                j++;
            }
        }

        while (i < arr1.length) {
            list.add(arr1[i++]);
        }

        while (j < arr2.length) {
            list.add(arr2[j++]);
        }

        return list;
    }

    public static double medianOfSortedArrays(int[] arr1, int[] arr2) {
        int i = 0;
        int j = 0;
        int n1 = arr1.length;
        int n2 = arr2.length;
        int n = n1 + n2;
        int index2 = n / 2;
        int index1 = index2 - 1;
        int count = 0;
        int ans1 = -1;
        int ans2 = -1;

        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                if (index1 == count)
                    ans1 = arr1[i];
                if (index2 == count)
                    ans2 = arr1[i];
                count++;
                i++;
            }

            else {
                if (index1 == count)
                    ans1 = arr2[j];
                if (index2 == count)
                    ans2 = arr2[j];
                count++;
                j++;
            }
        }

        while (i < n1) {
            if (index1 == count)
                ans1 = arr1[i];
            if (index2 == count)
                ans2 = arr1[i];
            count++;
            i++;
        }

        while (j < n2) {
            if (index1 == count)
                ans1 = arr2[j];
            if (index2 == count)
                ans2 = arr2[j];
            count++;
            j++;
        }

        if(n % 2 == 1) return ans2;
        return (double) ((double) (ans1 + ans2) / 2.0);
    }
}