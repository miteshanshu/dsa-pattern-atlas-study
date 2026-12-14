package atlas.searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class FirstLastOccurrenceJudge {
    private FirstLastOccurrenceJudge() { }
    /** Checked adapter: its validation makes total time linear, unlike the judge search. */
    public static int[] searchRange(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length > 100000 || target < -1000000000 || target > 1000000000)
            throw new IllegalArgumentException("official 34 domain");
        for (int i = 0; i < nums.length; i++)
            if (nums[i] < -1000000000 || nums[i] > 1000000000
                    || (i > 0 && nums[i - 1] > nums[i]))
                throw new IllegalArgumentException("official sorted array");
        var result = FirstLastOccurrence.direct(nums, 0, nums.length, target);
        return new int[]{result.first(), result.last()};
    }
    public static List<Integer> targetIndices(int[] nums, int target) {
        domain2089(nums, target);
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        var result = FirstLastOccurrence.direct(sorted, 0, sorted.length, target);
        List<Integer> out = new ArrayList<>();
        if (result.found()) for (int i = result.first(); i <= result.last(); i++) out.add(i);
        return List.copyOf(out);
    }
    /** Independent linear counting alternative, no sorting or binary search. */
    public static List<Integer> targetIndicesByCount(int[] nums, int target) {
        domain2089(nums, target);
        int smaller = 0, equal = 0;
        for (int value : nums) {
            if (value < target) smaller++;
            if (value == target) equal++;
        }
        List<Integer> out = new ArrayList<>();
        for (int i = smaller; i < smaller + equal; i++) out.add(i);
        return List.copyOf(out);
    }
    private static void domain2089(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 100 || target < 1 || target > 100)
            throw new IllegalArgumentException("official 2089 domain");
        for (int value : nums) if (value < 1 || value > 100)
            throw new IllegalArgumentException("official 2089 values");
    }
}
