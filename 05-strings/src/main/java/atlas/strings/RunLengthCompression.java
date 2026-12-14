package atlas.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Consecutive runs of Java UTF-16 code units, not Unicode code points. */
public final class RunLengthCompression {
    private RunLengthCompression() { }

    public record Run(char value, int count) {
        public Run {
            if (count <= 0) throw new IllegalArgumentException("count must be positive");
        }
    }

    /** Allocated baseline using the same singleton/count convention as the judge. */
    public static char[] allocated(char[] values) {
        Objects.requireNonNull(values, "values");
        StringBuilder output = new StringBuilder();
        int read = 0;
        while (read < values.length) {
            int end = read + 1;
            while (end < values.length && values[end] == values[read]) end++;
            output.append(values[read]);
            int count = end - read;
            if (count > 1) output.append(count);
            read = end;
        }
        char[] result = new char[output.length()];
        output.getChars(0, output.length(), result, 0);
        return result;
    }

    /** Writes the encoded prefix in-place. Only the returned prefix is meaningful. */
    public static int inPlace(char[] values) {
        Objects.requireNonNull(values, "values");
        int read = 0;
        int write = 0;
        while (read < values.length) {
            char value = values[read];
            int end = read + 1;
            while (end < values.length && values[end] == value) end++;
            int count = end - read;
            // Discover the entire run before any write can change it.
            read = end;
            values[write++] = value;
            if (count > 1) {
                int divisor = 1;
                while (count / divisor >= 10) divisor *= 10;
                for (; divisor > 0; divisor /= 10)
                    values[write++] = (char) ('0' + count / divisor % 10);
            }
        }
        return write;
    }

    /** Structured runs retain the boundary between a literal digit and a count. */
    public static List<Run> runs(char[] values) {
        Objects.requireNonNull(values, "values");
        List<Run> result = new ArrayList<>();
        int read = 0;
        while (read < values.length) {
            int end = read + 1;
            while (end < values.length && values[end] == values[read]) end++;
            result.add(new Run(values[read], end - read));
            read = end;
        }
        return List.copyOf(result);
    }

    /** Expands structured runs; accepts adjacent equal runs as ordinary input. */
    public static char[] expand(List<Run> runs) {
        Objects.requireNonNull(runs, "runs");
        int length = 0;
        for (Run run : runs)
            length = Math.addExact(length, Objects.requireNonNull(run, "run").count());
        char[] values = new char[length];
        int next = 0;
        for (Run run : runs) {
            int end = next + run.count();
            Arrays.fill(values, next, end, run.value());
            next = end;
        }
        return values;
    }

    /** Length of the longest consecutive equal-unit run; empty input has power zero. */
    public static int longestRun(String value) {
        Objects.requireNonNull(value, "value");
        int longest = 0;
        int read = 0;
        while (read < value.length()) {
            int end = read + 1;
            while (end < value.length() && value.charAt(end) == value.charAt(read)) end++;
            longest = Math.max(longest, end - read);
            read = end;
        }
        return longest;
    }
}
