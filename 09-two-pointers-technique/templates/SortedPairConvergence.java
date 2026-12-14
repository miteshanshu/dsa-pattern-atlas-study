import java.util.Objects;

public final class SortedPairConvergence {
    private SortedPairConvergence() {}
    public record Pair(int left, int right) {}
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

    private static void requireSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1]) throw new IllegalArgumentException("array is not sorted");
    }
}
