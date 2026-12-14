package atlas.twopointers;

import java.util.Objects;

/** Read-only unit-width terrain. Nonnegative int heights, long total. */
public final class RunningRainWater {
    private RunningRainWater() {}

    /** Algorithm height reads exclude the shared validation pass and output writes. */
    public record Result(long volume, long heightReads, long settledColumns) {}

    public static Result rescan(int[] height) {
        validate(height);
        long total = 0, reads = 0;
        for (int i = 0; i < height.length; i++) {
            int left = 0, right = 0;
            for (int j = 0; j <= i; j++) { left = Math.max(left, height[j]); reads++; }
            for (int j = i; j < height.length; j++) { right = Math.max(right, height[j]); reads++; }
            total += Math.min(left, right) - height[i];
            reads++;
        }
        return new Result(total, reads, height.length);
    }

    public static Result prefixSuffix(int[] height) {
        validate(height);
        int n = height.length;
        int[] prefix = new int[n], suffix = new int[n];
        int maximum = 0;
        for (int i = 0; i < n; i++) { maximum = Math.max(maximum, height[i]); prefix[i] = maximum; }
        maximum = 0;
        for (int i = n - 1; i >= 0; i--) { maximum = Math.max(maximum, height[i]); suffix[i] = maximum; }
        long total = 0;
        for (int i = 0; i < n; i++) total += Math.min(prefix[i], suffix[i]) - height[i];
        return new Result(total, 3L * n, n);
    }

    public static Result twoPointers(int[] height) {
        validate(height);
        return settle(height, null);
    }

    /** New depth slots. This output costs O(n) space; scalar twoPointers allocates no array. */
    public static int[] depths(int[] height) {
        validate(height);
        int[] output = new int[height.length];
        settle(height, output);
        return output;
    }

    private static Result settle(int[] height, int[] output) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        long total = 0, reads = 0, columns = 0;
        while (left <= right) {
            int leftHeight = height[left], rightHeight = height[right];
            reads += 2;
            // These inclusive summaries match the current endpoints before the branch.
            leftMax = Math.max(leftMax, leftHeight);
            rightMax = Math.max(rightMax, rightHeight);
            if (leftMax <= rightMax) {
                int depth = leftMax - leftHeight;
                total += depth;
                if (output != null) output[left] = depth;
                left++;
            } else {
                int depth = rightMax - rightHeight;
                total += depth;
                if (output != null) output[right] = depth;
                right--;
            }
            columns++;
        }
        return new Result(total, reads, columns);
    }

    /** A known global peak is a sufficient opposite wall on each outward side. */
    public static Result splitAtPeak(int[] height) {
        validate(height);
        int n = height.length;
        if (n == 0) return new Result(0, 0, 0);
        int peak = 0, highest = height[0];
        long reads = 1;
        for (int i = 1; i < n; i++) {
            int current = height[i]; reads++;
            if (current > highest) { highest = current; peak = i; }
        }
        long total = 0;
        int maximum = 0;
        for (int i = 0; i < peak; i++) {
            int current = height[i]; reads++;
            maximum = Math.max(maximum, current);
            total += maximum - current;
        }
        maximum = 0;
        for (int i = n - 1; i > peak; i--) {
            int current = height[i]; reads++;
            maximum = Math.max(maximum, current);
            total += maximum - current;
        }
        return new Result(total, reads, n);
    }

    private static void validate(int[] height) {
        Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
    }
}
