import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int first = boundary(sorted, target, false);
        int after = boundary(sorted, target, true);
        List<Integer> out = new ArrayList<>();
        for (int i = first; i < after; i++) out.add(i);
        return out;
    }
    private static int boundary(int[] values, int target, boolean strict) {
        int low = 0, high = values.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] > target || (!strict && values[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
