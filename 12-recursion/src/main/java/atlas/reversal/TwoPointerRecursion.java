package atlas.reversal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Two-pointer recursion keeps a left index and a right index as parameters, handles both ends in one step, and calls itself on the range between them. */
public final class TwoPointerRecursion {
    /** The largest length accepted, so the call chain of about half that length stays shallow. */
    public static final int MAX_LENGTH = 2000;

    private TwoPointerRecursion() { }

    /** A reversed copy of the array: the two end cells are swapped, then the call moves both indices inward. */
    public static int[] reversed(int[] values) {
        checkLength(values.length);
        int[] copy = Arrays.copyOf(values, values.length);
        swapInward(copy, 0, copy.length - 1);
        return copy;
    }

    private static void swapInward(int[] a, int left, int right) {
        if (left >= right) return;
        int held = a[left];
        a[left] = a[right];
        a[right] = held;
        swapInward(a, left + 1, right - 1);
    }

    /** A copy with only positions from to to (both included) reversed. */
    public static int[] reversedRange(int[] values, int from, int to) {
        checkLength(values.length);
        if (from < 0 || to >= values.length || from > to + 1) throw new IllegalArgumentException("range must lie inside the array");
        int[] copy = Arrays.copyOf(values, values.length);
        swapInward(copy, from, to);
        return copy;
    }

    /** A reversed copy of the text. */
    public static String reversedText(String text) {
        checkLength(text.length());
        char[] chars = text.toCharArray();
        swapChars(chars, 0, chars.length - 1);
        return new String(chars);
    }

    private static void swapChars(char[] a, int left, int right) {
        if (left >= right) return;
        char held = a[left];
        a[left] = a[right];
        a[right] = held;
        swapChars(a, left + 1, right - 1);
    }

    /** The swaps the recursion makes for a length, as "swap i j" in the order they happen. */
    public static List<String> swapTrace(int length) {
        checkLength(length);
        List<String> events = new ArrayList<>();
        trace(0, length - 1, events);
        return events;
    }

    private static void trace(int left, int right, List<String> events) {
        if (left >= right) return;
        events.add("swap " + left + " " + right);
        trace(left + 1, right - 1, events);
    }

    /** The calls the recursion makes for a length: one for each swap and one that stops. */
    public static int callCount(int length) {
        checkLength(length);
        return length / 2 + 1;
    }

    private static void checkLength(int length) {
        if (length < 0 || length > MAX_LENGTH) throw new IllegalArgumentException("length must be from 0 to " + MAX_LENGTH);
    }

    static {
        if (!Arrays.equals(reversed(new int[] {1, 2, 3, 4, 5}), new int[] {5, 4, 3, 2, 1}) || swapTrace(5).size() != 2 || callCount(5) != 3) throw new AssertionError("lesson drift");
    }
}
