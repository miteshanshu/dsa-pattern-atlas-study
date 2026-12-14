package atlas.previousgreater;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 2281, Sum of Total Strength of Wizards.
 * Two monotonic stack passes give every wizard the nearest strictly smaller value on its left and the nearest smaller
 * or equal value on its right, so that wizard is the leftmost smallest value of exactly the subarrays between those
 * bounds. Prefix sums and a prefix of the prefix sums then add every such subarray in one step per wizard.
 */
public final class Q2281 {
    private static final long MOD = 1_000_000_007L;

    private Q2281() {
    }

    public static int totalStrength(int[] strength) {
        int n = strength.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!waiting.isEmpty() && strength[waiting.peek()] >= strength[i]) {
                waiting.pop();
            }
            left[i] = waiting.isEmpty() ? -1 : waiting.peek();
            waiting.push(i);
        }
        waiting.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!waiting.isEmpty() && strength[waiting.peek()] > strength[i]) {
                waiting.pop();
            }
            right[i] = waiting.isEmpty() ? n : waiting.peek();
            waiting.push(i);
        }
        long[] sums = new long[n + 1];
        for (int i = 0; i < n; i++) {
            sums[i + 1] = (sums[i] + strength[i] % MOD) % MOD;
        }
        long[] doubled = new long[n + 2];
        for (int i = 1; i <= n + 1; i++) {
            doubled[i] = (doubled[i - 1] + sums[i - 1]) % MOD;
        }
        long total = 0;
        for (int i = 0; i < n; i++) {
            long endsRight = (right[i] - i) % MOD;
            long endsLeft = (i - left[i]) % MOD;
            long sumRight = (doubled[right[i] + 1] - doubled[i + 1] + MOD) % MOD;
            long sumLeft = (doubled[i + 1] - doubled[left[i] + 1] + MOD) % MOD;
            long inner = (endsLeft * sumRight % MOD - endsRight * sumLeft % MOD + MOD) % MOD;
            total = (total + strength[i] % MOD * inner) % MOD;
        }
        return (int) total;
    }
}
