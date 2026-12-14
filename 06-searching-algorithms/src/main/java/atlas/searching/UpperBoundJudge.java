package atlas.searching;

import java.util.Arrays;
import java.util.Objects;

/** Checked official-domain adapters; validation costs are separate from search costs. */
public final class UpperBoundJudge {
    private UpperBoundJudge() { }
    public static char nextGreatestLetter(char[] letters, char target) {
        Objects.requireNonNull(letters, "letters");
        if (letters.length < 2 || letters.length > 10000 || target < 'a' || target > 'z')
            throw new IllegalArgumentException("official 744 domain");
        for (int i = 0; i < letters.length; i++) {
            if (letters[i] < 'a' || letters[i] > 'z' || (i > 0 && letters[i - 1] > letters[i]))
                throw new IllegalArgumentException("official sorted lowercase letters");
        }
        if (letters[0] == letters[letters.length - 1])
            throw new IllegalArgumentException("at least two different letters");
        int low = 0, high = letters.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (letters[middle] > target) high = middle;
            else low = middle + 1;
        }
        return letters[low == letters.length ? 0 : low];
    }
    public static int[] searchRange(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length > 100000 || target < -1000000000 || target > 1000000000)
            throw new IllegalArgumentException("official 34 domain");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < -1000000000 || nums[i] > 1000000000 || (i > 0 && nums[i - 1] > nums[i]))
                throw new IllegalArgumentException("official sorted array");
        }
        int first = LowerBound.iterative(nums, 0, nums.length, target);
        if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
        return new int[]{first, UpperBound.iterative(nums, first, nums.length, target) - 1};
    }
    public static int distanceValue(int[] arr1, int[] arr2, int d) {
        officialArray(arr1); officialArray(arr2);
        if (d < 0 || d > 100) throw new IllegalArgumentException("official 1385 distance");
        int[] sorted = arr2.clone();
        Arrays.sort(sorted);
        int far = 0;
        for (int value : arr1) {
            // First possible member of [value-d,value+d], without changing equality semantics.
            int candidate = UpperBound.iterative(sorted, 0, sorted.length, (long) value - d - 1);
            if (candidate == sorted.length || sorted[candidate] > (long) value + d) far++;
        }
        return far;
    }
    private static void officialArray(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length < 1 || values.length > 500)
            throw new IllegalArgumentException("official 1385 length");
        for (int value : values) if (value < -1000 || value > 1000)
            throw new IllegalArgumentException("official 1385 values");
    }
}
