package atlas.window;

import java.util.Arrays;
import java.util.Objects;

/** Reference oracle: sort every window and read the middle. O(n k log k). */
public final class SlidingMedianOracle {
    private SlidingMedianOracle() { }

    public static double[] medians(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("k must be between 1 and nums.length");
        double[] out = new double[nums.length - k + 1];
        for (int i = 0; i < out.length; i++) {
            int[] w = Arrays.copyOfRange(nums, i, i + k);
            Arrays.sort(w);
            out[i] = (k & 1) == 1 ? w[k / 2] : ((long) w[k / 2 - 1] + w[k / 2]) / 2.0;
        }
        return out;
    }
}
