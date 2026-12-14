package atlas.nextgreater;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The next greater element of every position, two ways: the scan that looks right from each position, and the
 * monotonic stack that keeps the positions still waiting for a greater value.
 */
public final class NextGreater {
    private NextGreater() {
    }

    /** The direct scan: from each position, read to the right until a greater value appears. */
    public static NgResult brute(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        int reads = 0;
        for (int i = 0; i < n; i++) {
            answers[i] = -1;
            for (int j = i + 1; j < n; j++) {
                reads++;
                if (a[j] > a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return new NgResult(answers, reads, 0, 0);
    }

    /** The monotonic stack: positions wait in decreasing order of value until a greater one arrives. */
    public static NgResult stack(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        java.util.Arrays.fill(answers, -1);
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && a[waiting.peek()] < a[i]) {
                answers[waiting.pop()] = i;
                pops++;
            }
            waiting.push(i);
            pushes++;
        }
        return new NgResult(answers, reads, pushes, pops);
    }
}
