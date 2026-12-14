import java.util.Objects;

/** Standalone strict-boundary specialization of the Left-Right Pointers pattern. */
public final class SortedPairBoundary {
    private SortedPairBoundary() {}

    public static long countBelow(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1])
                throw new IllegalArgumentException("array is not sorted");
        int left = 0, right = values.length - 1;
        long answer = 0;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum < target) {
                answer += right - left;
                left++;
            } else right--;
        }
        return answer;
    }
}
