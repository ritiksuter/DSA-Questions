package Java.Recursion.Multiple_Recursion_Calls;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Subset_Sum {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3,1,2));
        System.out.println(giveSubsetSum(arr, arr.size()));
    }
    static void subsetSum(int index, int sum, ArrayList<Integer> arr, int N, ArrayList<Integer> sumSubset) {
        if(index == N) {
            sumSubset.add(sum);
            return ;
        }
        subsetSum(index+1, sum+arr.get(index), arr, N, sumSubset);
        subsetSum(index+1, sum, arr, N, sumSubset);
    }
    static ArrayList<Integer> giveSubsetSum(ArrayList<Integer> arr, int N) {
        ArrayList<Integer> sumSubset = new ArrayList<>();
        subsetSum(0, 0, arr, N, sumSubset);
        Collections.sort(sumSubset);
        return sumSubset;
    }
}