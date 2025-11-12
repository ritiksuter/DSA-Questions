package Java.Recursion.Multiple_Recursion_Calls;

import java.util.ArrayList;
import java.util.List;

public class Permutation_Of_String {
    public static void main(String[] args) {
        
    }
    static void recurPermute(int[] nums, List<Integer> ds, List<List<Integer>> ans, boolean[] freq) {
        if(ds.size() == nums.length) {
            ans.add(new ArrayList<>(ds));
            return ;
        }
        for (int i = 0; i < freq.length; i++) {
            if(!freq[i]) {
                freq[i] = true;
                ds.add(nums[i]);
                recurPermute(nums, ds, ans, freq);
                ds.remove(ds.size()-1);
                freq[i] = false;
            }
        }
    }
}