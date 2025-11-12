import java.util.HashMap;
import java.util.Map;

public class FruitIntoBasket {
    public static void main(String[] args) {
        int[] arr = {3,3,3,1,2,1,1,2,3,3,4};
        int ans = maxFruitInBasket(arr);
        System.out.println(ans);
    }

    public static int maxFruitInBasket(int[] arr) {
        Map<Integer, Integer> mpp = new HashMap<>();
        int maxLen = 0;
        int left = 0, right = 0;

        while(right < arr.length) {
            mpp.put(arr[right], mpp.getOrDefault(arr[right], 0) + 1);

            if(mpp.size() > 2) {
                mpp.put(arr[left], mpp.get(arr[left]) - 1);
                if(mpp.get(arr[left]) == 0) {
                    mpp.remove(arr[left]);
                }
                left = left + 1;
            }
            if(mpp.size() <= 2) maxLen = Math.max(maxLen, (right - left + 1));
            right = right + 1;
        }
        return maxLen;
    }
}