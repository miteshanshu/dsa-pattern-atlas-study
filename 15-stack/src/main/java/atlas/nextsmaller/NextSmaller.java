package atlas.nextsmaller;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * The next smaller element of every position, two ways: the scan that looks right from each position, and the
 * monotonic increasing stack that keeps the positions still waiting for a smaller value.
 */
public final class NextSmaller {
    private NextSmaller() {
    }

    /** The direct scan: from each position, read to the right until a smaller value appears. */
    public static NsResult brute(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        int reads = 0;
        for (int i = 0; i < n; i++) {
            answers[i] = -1;
            for (int j = i + 1; j < n; j++) {
                reads++;
                if (a[j] < a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return new NsResult(answers, reads, 0, 0);
    }

    /** The monotonic stack: positions wait in increasing order of value until a smaller one arrives. */
    public static NsResult stack(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        Arrays.fill(answers, -1);
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && a[waiting.peek()] > a[i]) {
                answers[waiting.pop()] = i;
                pops++;
            }
            waiting.push(i);
            pushes++;
        }
        return new NsResult(answers, reads, pushes, pops);
    }
}
