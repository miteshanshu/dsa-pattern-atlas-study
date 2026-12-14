package atlas.twopointers;

import java.util.Objects;

/** Convergence needs an application-specific reason for retiring each endpoint. */
public final class OppositeEnds {
    private OppositeEnds() {}
    public record Pair(int left, int right) {}

    public static int[] reversedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] result = new int[values.length];
        for (int i = 0; i < values.length; i++) result[i] = values[values.length - 1 - i];
        return result;
    }

    public static void reverseInPlace(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int old = values[left]; values[left] = values[right]; values[right] = old;
        }
    }

    public static boolean isPalindrome(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--)
            if (values[left] != values[right]) return false;
        return true;
    }

    public static Pair sortedPairByEnumeration(int[] values, long target) {
        requireSorted(values);
        for (int left = 0; left < values.length; left++)
            for (int right = left + 1; right < values.length; right++)
                if ((long) values[left] + values[right] == target) return new Pair(left, right);
        return null;
    }

    /** Returns any distinct-index witness, not necessarily the lexicographically first one. */
    public static Pair sortedPair(int[] values, long target) {
        requireSorted(values);
        int left = 0, right = values.length - 1;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum == target) return new Pair(left, right);
            if (sum < target) left++;
            else right--;
        }
        return null;
    }

    public static long containerByEnumeration(int[] height) {
        requireHeights(height);
        long best = 0;
        for (int left = 0; left < height.length; left++)
            for (int right = left + 1; right < height.length; right++)
                best = Math.max(best, (long) Math.min(height[left], height[right]) * (right - left));
        return best;
    }

    public static long container(int[] height) {
        requireHeights(height);
        int left = 0, right = height.length - 1;
        long best = 0;
        while (left < right) {
            best = Math.max(best, (long) Math.min(height[left], height[right]) * (right - left));
            if (height[left] <= height[right]) left++;
            else right--;
        }
        return best;
    }

    private static void requireSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1]) throw new IllegalArgumentException("array is not sorted");
    }
    private static void requireHeights(int[] height) {
        Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
    }
}
