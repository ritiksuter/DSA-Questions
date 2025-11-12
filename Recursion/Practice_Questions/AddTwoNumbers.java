package Java.Recursion.Practice_Questions;

import java.util.ArrayList;
import java.util.List;

public class AddTwoNumbers {
    public static void main(String[] args) {
        int[] l1 = {9,9,9,9,9,9,9};
        int[] l2 = {9,9,9,9,9,9,9};
        List<Integer> result = listNode(l1, l2);
        System.out.println(result);
    }
    static List<Integer> listNode(int[] l1, int[] l2) {
        List<Integer> result = new ArrayList<Integer>();
        int i = l1.length-1;
        int j = l2.length-1;
        int carry = 0;

        while(i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;

            if(i >= 0) {
                sum += l1[i--];
            }

            if(j >= 0) {
                sum += l2[j--];
            }

            result.add(sum % 10);
            carry = sum / 10;
        }

        return result;
    }
}