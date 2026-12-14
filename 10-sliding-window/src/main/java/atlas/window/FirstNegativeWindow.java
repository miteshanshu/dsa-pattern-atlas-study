package atlas.window;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Objects;

/** Earliest qualifying position, not the smallest qualifying value. */
public final class FirstNegativeWindow {
    private FirstNegativeWindow() { }

    private static boolean fits(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        return width <= values.length;
    }

    /** O(n) time, O(width) working space plus the returned indices. */
    public static int[] indices(int[] values, int width) {
        if (!fits(values, width)) return new int[0];
        int[] answer = new int[values.length - width + 1];
        Arrays.fill(answer, -1);
        ArrayDeque<Integer> candidates = new ArrayDeque<>();
        for (int right = 0; right < values.length; right++) {
            int left = right - width + 1;
            while (!candidates.isEmpty() && candidates.peekFirst() < left) {
                candidates.removeFirst();
            }
            if (values[right] < 0) candidates.addLast(right);
            if (left >= 0 && !candidates.isEmpty()) answer[left] = candidates.peekFirst();
        }
        return answer;
    }

    /** O((n-width+1)*width) worst-case time, O(1) working space. */
    public static int[] scannedIndices(int[] values, int width) {
        if (!fits(values, width)) return new int[0];
        int[] answer = new int[values.length - width + 1];
        Arrays.fill(answer, -1);
        for (int left = 0; left < answer.length; left++) {
            for (int at = left; at < left + width; at++) {
                if (values[at] < 0) { answer[left] = at; break; }
            }
        }
        return answer;
    }

    /** Random-access alternative: one forward cursor, O(n) time and O(1) working space. */
    public static int[] cursorIndices(int[] values, int width) {
        if (!fits(values, width)) return new int[0];
        int[] answer = new int[values.length - width + 1];
        Arrays.fill(answer, -1);
        int candidate = 0;
        for (int left = 0; left < answer.length; left++) {
            candidate = Math.max(candidate, left);
            int end = left + width;
            while (candidate < end && values[candidate] >= 0) candidate++;
            if (candidate < end) answer[left] = candidate;
        }
        return answer;
    }

    /** No match maps to zero. Zero itself never satisfies the strict negative predicate. */
    public static int[] values(int[] values, int width) {
        int[] answer = indices(values, width);
        for (int i = 0; i < answer.length; i++) {
            answer[i] = answer[i] < 0 ? 0 : values[answer[i]];
        }
        return answer;
    }
}
