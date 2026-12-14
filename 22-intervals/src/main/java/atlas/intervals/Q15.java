package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 15 3Sum: fix one value, then narrow the other two with a pointer at each end. */
public final class Q15 {

    private Q15() {
    }

    /** Every triple of distinct positions that sums to zero, without repeats. */
    public static List<List<Integer>> threeSum(int[] nums) {
        int[] values = nums.clone();
        Arrays.sort(values);
        List<List<Integer>> triples = new ArrayList<>();
        for (int fixed = 0; fixed + 2 < values.length; fixed++) {
            if (fixed > 0 && values[fixed] == values[fixed - 1]) {
                continue;
            }
            int left = fixed + 1;
            int right = values.length - 1;
            while (left < right) {
                int sum = values[fixed] + values[left] + values[right];
                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    triples.add(List.of(values[fixed], values[left], values[right]));
                    left++;
                    right--;
                    while (left < right && values[left] == values[left - 1]) {
                        left++;
                    }
                    while (left < right && values[right] == values[right + 1]) {
                        right--;
                    }
                }
            }
        }
        return triples;
    }
}
