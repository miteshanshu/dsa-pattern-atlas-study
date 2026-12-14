package atlas.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Reversal with explicit units, mutation and workspace contracts. */
public final class StringReversal {
    private StringReversal() { }

    /** Reverses all UTF-16 units in the same array. May split surrogate pairs. */
    public static void reverseUnitsInPlace(char[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            char saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }

    /** Same output/mutation as the pointer method, but with linear stack space. */
    public static void reverseUnitsWithStack(char[] values) {
        Objects.requireNonNull(values, "values");
        Deque<Character> stack = new ArrayDeque<>();
        for (char value : values) stack.push(value);
        for (int i = 0; i < values.length; i++) values[i] = stack.pop();
    }

    /** Reverses Java-decoded code points, not grapheme clusters. */
    public static String reverseCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        int[] points = text.codePoints().toArray();
        for (int left = 0, right = points.length - 1; left < right; left++, right--) {
            int saved = points[left];
            points[left] = points[right];
            points[right] = saved;
        }
        return new String(points, 0, points.length);
    }

    /** Unpaired surrogates are individual numeric values and may re-pair in output. */
    public static String reverseCodePointsWithStack(String text) {
        Objects.requireNonNull(text, "text");
        Deque<Integer> stack = new ArrayDeque<>();
        for (int offset = 0; offset < text.length(); ) {
            int value = text.codePointAt(offset);
            stack.push(value);
            offset += Character.charCount(value);
        }
        StringBuilder output = new StringBuilder(text.length());
        while (!stack.isEmpty()) output.appendCodePoint(stack.pop());
        return output.toString();
    }
}
