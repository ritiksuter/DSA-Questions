public class KthElementOf2SortedArrays {
    public static void main(String[] args) {
        int[] a = { 100, 112, 256, 349, 770 };
        int[] b = { 72, 86, 113, 119, 265, 445, 892 };
        int k = 7;
        System.out.println(kthElement2(a, b, k));
    }

    public static int kthElement2(int[] a, int[] b, int k) {
        int i = 0, j = 0, count = 0;
        int n1 = a.length, n2 = b.length;

        while (i < n1 && j < n2) {
            int val;
            if (a[i] < b[j]) {
                val = a[i];
                i++;
            } else {
                val = b[j];
                j++;
            }
            count++;
            if (count == k)
                return val;
        }

        while (i < n1) {
            count++;
            if (count == k)
                return a[i];
            i++;
        }

        while (j < n2) {
            count++;
            if (count == k)
                return b[j];
            j++;
        }

        return -1;
    }

    public static int kthElement(int[] a, int[] b, int k) {
        if (k == 0)
            return -1;
        int[] arr = mergeArrays(a, b);
        return arr[k - 1];
    }

    public static int[] mergeArrays(int[] a, int[] b) {
        int[] arr = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                arr[k++] = a[i++];
            }

            else {
                arr[k++] = b[j++];
            }
        }

        while (i < a.length) {
            arr[k++] = a[i++];
        }

        while (j < b.length) {
            arr[k++] = b[j++];
        }

        return arr;
    }
}