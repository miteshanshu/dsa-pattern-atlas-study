import java.util.Arrays;

class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int[] sorted = arr2.clone();
        Arrays.sort(sorted);
        int far = 0;
        for (int value : arr1) {
            long before = (long) value - d - 1;
            int low = 0, high = sorted.length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if (sorted[middle] > before) high = middle;
                else low = middle + 1;
            }
            if (low == sorted.length || sorted[low] > (long) value + d) far++;
        }
        return far;
    }
}
