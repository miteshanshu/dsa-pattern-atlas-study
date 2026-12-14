package atlas.searching;

import java.util.Objects;

/** Checked local adapters. Submission files rely on each official input guarantee. */
public final class PeakElementJudge {
    private PeakElementJudge() { }

    /** Official162 length and adjacency checks take O(n); values may be any int. */
    public static int findPeakElement(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 1000) throw new IllegalArgumentException("length");
        return PeakElement.checkedIndex(nums);
    }

    /** Official852 checks length, range and a strict interior mountain in O(n). */
    public static int peakIndexInMountainArray(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        if (arr.length < 3 || arr.length > 100000) throw new IllegalArgumentException("length");
        for (int value : arr) if (value < 0 || value > 1000000)
            throw new IllegalArgumentException("value");
        int i = 1;
        while (i < arr.length && arr[i - 1] < arr[i]) i++;
        if (i == 1 || i == arr.length) throw new IllegalArgumentException("interior peak");
        while (i < arr.length && arr[i - 1] > arr[i]) i++;
        if (i != arr.length) throw new IllegalArgumentException("not a strict mountain");
        return PeakElement.index(arr);
    }
}
