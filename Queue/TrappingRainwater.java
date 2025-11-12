public class TrappingRainwater {
    public static void main(String[] args) {
        int[] arr = {0,1,0,2,1,0,1,3,2,1,2,1};
        int result = trappingRainwater(arr);
        System.out.println(result);
    }
    public static int trappingRainwater(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        int total = 0;
        int lMax = 0;
        int rMax = 0;

        while(left < right) {
            if(arr[left] <= arr[right]) {
                if(arr[left] < lMax) total += lMax - arr[left];
                else lMax = arr[left];
                left++;
            }
            else {
                if(rMax > arr[right]) total += rMax - arr[right];
                else rMax = arr[right];
                right--;
            }
        }
        return total;
    }
}
