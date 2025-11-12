package Java.Recursion.Practice_Questions;

import java.util.Arrays;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] nums1 = {1, 2};
        int[] nums2 = {3, 4};
        System.out.println(findMedianSortedArrays(nums1, nums2));
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int arr1 = nums1.length;
        int arr2 = nums2.length;
        int k = 0;
        int[] arr = new int[arr1 + arr2];

        for (int i = 0; i < arr1; i++) {
            arr[k++] = nums1[i];
        }
        for (int i = 0; i < arr2; i++) {
            arr[k++] = nums2[i];
        }

        Arrays.sort(arr);
        int total = arr.length;

        if(total % 2 == 0){
            int middle1 = arr[total / 2 - 1];
            int middle2 = arr[total / 2];
            return ((double)middle1 + (double)middle2) / 2.0;
        }
        return (double) arr[total / 2];
    }
}



// https://www.trainwithshubham.com/s/courses/659ea677e4b04cc7133a2526/take?freecourseenrol=success