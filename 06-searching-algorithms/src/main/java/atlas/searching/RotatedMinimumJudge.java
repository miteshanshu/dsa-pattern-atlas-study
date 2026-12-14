package atlas.searching;

import java.util.Objects;

/** Official153/154 domains are narrower than the general full-int library. */
public final class RotatedMinimumJudge {
    private RotatedMinimumJudge() { }
    public static int findMin153(int[] values) {
        requireOfficial(values);
        return values[RotatedMinimum.checkedDistinctIndex(values)];
    }
    public static int findMin154(int[] values) {
        requireOfficial(values);
        return values[RotatedMinimum.checkedDuplicateIndex(values)];
    }
    private static void requireOfficial(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length < 1 || values.length > 5000)
            throw new IllegalArgumentException("official length");
        for (int value : values) if (value < -5000 || value > 5000)
            throw new IllegalArgumentException("official value");
    }
}
