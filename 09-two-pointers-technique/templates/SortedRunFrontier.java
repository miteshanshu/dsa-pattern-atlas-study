import java.util.Objects;

/** Standalone Java17 template. Only original frequency-one runs survive. */
public final class SortedRunFrontier {
    private SortedRunFrontier() {}
    public static int retainSingletons(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i - 1] > values[i]) throw new IllegalArgumentException("not sorted");
        int read = 0, write = 0;
        while (read < values.length) {
            int start = read, item = values[read];
            while (read < values.length && values[read] == item) read++;
            if (read == start + 1) values[write++] = item;
        }
        return write;
    }
}
