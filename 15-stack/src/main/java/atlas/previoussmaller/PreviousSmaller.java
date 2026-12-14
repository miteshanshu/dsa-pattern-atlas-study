package atlas.previoussmaller;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * The previous smaller element of every position, two ways: the scan that looks left from each position, and the
 * monotonic stack that keeps the candidates in increasing order of value.
 */
public final class PreviousSmaller {
    private PreviousSmaller() {
    }

    /** The direct scan: from each position, read to the left until a smaller value appears. */
    public static PsResult brute(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        int reads = 0;
        for (int i = 0; i < n; i++) {
            answers[i] = -1;
            for (int j = i - 1; j >= 0; j--) {
                reads++;
                if (a[j] < a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return new PsResult(answers, reads, 0, 0);
    }

    /**
     * The monotonic stack: the waiting positions hold values that increase from the bottom to the top, so the top is
     * the nearest candidate, and a value that is not smaller than the arrival is popped before the arrival waits.
     */
    public static PsResult stack(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        Arrays.fill(answers, -1);
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && a[waiting.peek()] >= a[i]) {
                waiting.pop();
                pops++;
            }
            if (!waiting.isEmpty()) {
                answers[i] = waiting.peek();
            }
            waiting.push(i);
            pushes++;
        }
        return new PsResult(answers, reads, pushes, pops);
    }
}
