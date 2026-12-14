final class MaximumSum {
    private MaximumSum() { }
    public static long maximumSum(int[] values, int k) {
        java.util.Objects.requireNonNull(values, "values");
        if (k <= 0 || k > values.length) throw new IllegalArgumentException("fitting positive width required");
        long sum = 0;
        for (int i = 0; i < k; i++) sum += values[i];
        long best = sum;
        for (int right = k; right < values.length; right++) {
            sum -= values[right - k];
            sum += values[right];
            if (sum > best) best = sum;
        }
        return best;
    }
}
