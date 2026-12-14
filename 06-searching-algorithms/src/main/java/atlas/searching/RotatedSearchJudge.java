package atlas.searching;

import java.util.Objects;

/** Official problem domains checked separately from search. */
public final class RotatedSearchJudge {
    private RotatedSearchJudge() { }
    private static void domain(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        if (values.length < 1 || values.length > 5000 || target < -10000 || target > 10000)
            throw new IllegalArgumentException("official length or target domain");
        for (int value : values) if (value < -10000 || value > 10000)
            throw new IllegalArgumentException("official value domain");
    }
    public static int search33(int[] values, int target) {
        domain(values, target);
        return RotatedSearch.checkedDistinct(values, target);
    }
    public static boolean search81(int[] values, int target) {
        domain(values, target);
        return RotatedSearch.checkedDuplicates(values, target) >= 0;
    }
}
