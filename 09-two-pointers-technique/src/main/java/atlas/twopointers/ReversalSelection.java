package atlas.twopointers;

import java.util.Objects;

/** Mirror placement, with the unit and owner kept explicit. */
public final class ReversalSelection {
    private ReversalSelection() {}

    /** Fresh int result, selected blocks reversed and alternate blocks unchanged. */
    public static int[] copiedBlocks(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        checkBlock(k);
        int[] result = new int[values.length];
        for (int from = 0; from < values.length; ) {
            int reversed = Math.min(k, values.length - from);
            for (int i = 0; i < reversed; i++) {
                result[from + i] = values[from + reversed - 1 - i];
            }
            int rest = values.length - from - reversed;
            int skipped = Math.min(k, rest);
            for (int i = 0; i < skipped; i++) {
                result[from + reversed + i] = values[from + reversed + i];
            }
            from += reversed + skipped;
        }
        return result;
    }

    /** Same block permutation in caller storage; never computes 2*k. */
    public static void reverseBlocks(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        checkBlock(k);
        int from = 0;
        while (from < values.length) {
            int reversed = Math.min(k, values.length - from);
            for (int left = from, right = from + reversed - 1; left < right; left++, right--) {
                int saved = values[left];
                values[left] = values[right];
                values[right] = saved;
            }
            from += reversed;
            from += Math.min(k, values.length - from);
        }
    }

    /** UTF-16 unit blocks. ASCII judge 541 is a narrower input contract. */
    public static String reverseUnitBlocks(String text, int k) {
        Objects.requireNonNull(text, "text");
        checkBlock(k);
        char[] buffer = text.toCharArray();
        int from = 0;
        while (from < buffer.length) {
            int count = Math.min(k, buffer.length - from);
            reverseUnits(buffer, from, from + count);
            from += count;
            from += Math.min(k, buffer.length - from);
        }
        return new String(buffer);
    }

    /** Half-open raw UTF-16 range, validated completely before any write. */
    public static void reverseUnits(char[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
        for (int left = from, right = to - 1; left < right; left++, right--) {
            char saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }

    /** Backward word scan. Only literal U+0020 separates words. */
    public static String wordsByBackwardScan(String text) {
        Objects.requireNonNull(text, "text");
        StringBuilder result = new StringBuilder();
        int end = text.length();
        while (end > 0) {
            while (end > 0 && text.charAt(end - 1) == ' ') end--;
            if (end == 0) break;
            int start = end;
            while (start > 0 && text.charAt(start - 1) != ' ') start--;
            if (result.length() != 0) result.append(' ');
            result.append(text, start, end);
            end = start;
        }
        return result.toString();
    }

    /** Returns the meaningful prefix length; suffix values are deliberately unspecified. */
    public static int wordsInPlace(char[] buffer) {
        Objects.requireNonNull(buffer, "buffer");
        reverseUnits(buffer, 0, buffer.length);
        int read = 0;
        int write = 0;
        while (read < buffer.length) {
            while (read < buffer.length && buffer[read] == ' ') read++;
            if (read == buffer.length) break;
            int start = read;
            while (read < buffer.length && buffer[read] != ' ') read++;
            // Restore each word before its original source slots can be compacted.
            reverseUnits(buffer, start, read);
            if (write != 0) buffer[write++] = ' ';
            for (int at = start; at < read; at++) buffer[write++] = buffer[at];
        }
        return write;
    }

    /** Immutable String wrapper allocates a working array and returned String. */
    public static String wordsByReversals(String text) {
        Objects.requireNonNull(text, "text");
        char[] buffer = text.toCharArray();
        int length = wordsInPlace(buffer);
        return new String(buffer, 0, length);
    }

    private static void checkBlock(int k) {
        if (k <= 0) throw new IllegalArgumentException("k must be positive");
    }
}
