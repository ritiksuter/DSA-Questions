import java.util.HashMap;
import java.util.Map;

public class SubArraysWithKDifferentIntegers {
    public static void main(String[] args) {
        int[] nums = {1,2,1,2,3};
        int k = 2;
        int ans = subarrayWithKdiffrentIntegers(nums, k);
        System.out.println(ans);
    }
    public static int subarrayWithKdiffrentIntegers(int[] nums, int k) {
        int l1 = func(nums, k);
        int l2 = func(nums, k - 1);

        return l1 - l2;
    }

    public static int func(int[] nums, int k) {
        int left = 0, right = 0, count = 0;
        Map<Integer, Integer> mpp = new HashMap<>();

        while(right < nums.length) {
            mpp.put(nums[right], mpp.getOrDefault(nums[right], 0) + 1);
            
            while (mpp.size() > k) {
                mpp.put(nums[left], mpp.get(nums[left]) - 1);
                if(mpp.get(nums[left]) == 0) {
                    mpp.remove(nums[left]);
                }
                left++;
            }
            count = count + (right - left + 1);
            right = right + 1;
        }
        return count;
    }
}