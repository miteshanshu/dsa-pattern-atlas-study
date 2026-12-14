import java.util.Objects;

public final class WindowSums {
    private WindowSums() { }
    public static long[] sums(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        if (width > values.length) return new long[0];
        long[] answer = new long[values.length - width + 1];
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        answer[0] = sum;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            answer[right - width + 1] = sum;
        }
        return answer;
    }
}
