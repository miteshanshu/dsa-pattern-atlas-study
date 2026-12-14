public final class FixedAverage {
    private FixedAverage() { }

    public static double maximumAverage(int[] values, int width) {
        java.util.Objects.requireNonNull(values, "values");
        if (width <= 0 || width > values.length) {
            throw new IllegalArgumentException("a positive fitting width is required");
        }
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        long best = sum;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            if (sum > best) best = sum;
        }
        return (double) best / width;
    }
}
