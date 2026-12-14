package atlas.twopointers.adapters.magnitudes;

import java.util.ArrayList;
import java.util.List;

public class ClosestWindowSolution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0, right = arr.length - 1;
        while (right - left + 1 > k) {
            long a = Math.abs((long) arr[left] - x);
            long b = Math.abs((long) arr[right] - x);
            if (a > b) left++;
            else right--;
        }
        List<Integer> result = new ArrayList<>(k);
        for (int i = left; i <= right; i++) result.add(arr[i]);
        return result;
    }
}
