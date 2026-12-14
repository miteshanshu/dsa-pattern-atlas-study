package atlas.twopointers;

import java.util.Arrays;
import java.util.Objects;

/** Forward travel does not imply one invariant: output prefixes differ from orbits. */
public final class ForwardPointers {
    private ForwardPointers() {}

    public static int[] withoutValueCopy(int[] values, int removed) {
        Objects.requireNonNull(values, "values");
        int[] result = new int[values.length];
        int size = 0;
        for (int value : values) if (value != removed) result[size++] = value;
        return Arrays.copyOf(result, size);
    }

    public static int removeByShifting(int[] values, int removed) {
        Objects.requireNonNull(values, "values");
        int size = values.length, read = 0;
        while (read < size) {
            if (values[read] != removed) read++;
            else {
                for (int i = read + 1; i < size; i++) values[i - 1] = values[i];
                size--; // Inspect this position again: the next item moved into it.
            }
        }
        return size;
    }

    public static int removeStable(int[] values, int removed) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        for (int read = 0; read < values.length; read++)
            if (values[read] != removed) values[write++] = values[read];
        return write;
    }

    public static int capSortedRuns(int[] values, int allowed) {
        Objects.requireNonNull(values, "values");
        if (allowed < 0) throw new IllegalArgumentException("negative allowance");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1]) throw new IllegalArgumentException("input not sorted");
        if (allowed == 0) return 0;
        int write = 0;
        for (int read = 0; read < values.length; read++)
            if (write < allowed || values[read] != values[write - allowed])
                values[write++] = values[read];
        return write;
    }

    /** Counts are decimal char digits, not numeric char values. Tail is unspecified. */
    public static int compressRuns(char[] chars) {
        Objects.requireNonNull(chars, "chars");
        int read = 0, write = 0;
        while (read < chars.length) {
            int start = read;
            char value = chars[read];
            while (read < chars.length && chars[read] == value) read++;
            chars[write++] = value;
            int count = read - start;
            if (count > 1) {
                int digits = write;
                while (count > 0) {
                    chars[write++] = (char) ('0' + count % 10);
                    count /= 10;
                }
                for (int left = digits, right = write - 1; left < right; left++, right--) {
                    char old = chars[left]; chars[left] = chars[right]; chars[right] = old;
                }
            }
        }
        return write;
    }

    private static void requireOrbit(int[] next, int head) {
        Objects.requireNonNull(next, "next");
        if (head < -1 || head >= next.length) throw new IllegalArgumentException("invalid head");
        for (int node : next)
            if (node < -1 || node >= next.length) throw new IllegalArgumentException("invalid successor");
    }

    public static int cycleEntryVisited(int[] next, int head) {
        requireOrbit(next, head);
        boolean[] seen = new boolean[next.length];
        for (int node = head; node != -1; node = next[node]) {
            if (seen[node]) return node;
            seen[node] = true;
        }
        return -1;
    }

    /** Validates all successor IDs first, including those outside the head's orbit. */
    public static int cycleEntryFloyd(int[] next, int head) {
        requireOrbit(next, head);
        int slow = head, fast = head;
        while (fast != -1 && next[fast] != -1) {
            slow = next[slow]; fast = next[next[fast]];
            if (slow == fast) {
                slow = head;
                while (slow != fast) { slow = next[slow]; fast = next[fast]; }
                return slow;
            }
        }
        return -1;
    }
}
