package atlas.arrays;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 315 output shape, backed by the strict suffix-count routine. */
public final class CountSmallerFenwick {
    public List<Integer> countSmaller(int[] nums) {
        int[] counts = InversionCounts.smallerToRight(nums);
        List<Integer> result = new ArrayList<>(counts.length);
        for (int count : counts) result.add(count);
        return result;
    }
}
