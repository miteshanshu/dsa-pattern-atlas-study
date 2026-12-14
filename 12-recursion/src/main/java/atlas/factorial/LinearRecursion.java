package atlas.factorial;

import java.util.ArrayList;
import java.util.List;

/** Linear recursion: each call makes exactly one smaller call, so the calls form a single chain and the answer is built on the way back up. */
public final class LinearRecursion {
    /** The largest n whose factorial fits in a long. */
    public static final int MAX_FACTORIAL = 20;
    /** The deepest call chain these methods accept, so an input cannot overflow the call stack. */
    public static final int MAX_DEPTH = 5000;

    private LinearRecursion() { }

    /** n! as a long, with 1 for n = 0. */
    public static long factorial(int n) {
        if (n < 0 || n > MAX_FACTORIAL) throw new IllegalArgumentException("n must be from 0 to " + MAX_FACTORIAL);
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    /** n! modulo m, reducing after every product so no value passes m. */
    public static int factorialMod(int n, int m) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        if (m < 1) throw new IllegalArgumentException("m must be at least 1");
        if (n == 0) return 1 % m;
        return (int) ((long) n * factorialMod(n - 1, m) % m);
    }

    /** The calls, base case and returns of factorial(n), in the order they happen. */
    public static List<String> factorialTrace(int n) {
        if (n < 0 || n > MAX_FACTORIAL) throw new IllegalArgumentException("n must be from 0 to " + MAX_FACTORIAL);
        List<String> events = new ArrayList<>();
        trace(n, events);
        return events;
    }

    private static long trace(int n, List<String> events) {
        events.add("call factorial(" + n + ")");
        if (n == 0) {
            events.add("base factorial(0) = 1");
            return 1;
        }
        long inner = trace(n - 1, events);
        long answer = n * inner;
        events.add("return factorial(" + n + ") = " + answer);
        return answer;
    }

    /** The most calls waiting at once in a trace: a call adds one, a base case or a return removes one. */
    public static int maxStackDepth(List<String> trace) {
        int depth = 0, best = 0;
        for (String event : trace) {
            if (event.startsWith("call ")) {
                depth++;
                best = Math.max(best, depth);
            } else {
                depth--;
            }
        }
        return best;
    }

    /** The number of trailing zeros of n!, by one call on n / 5. */
    public static int trailingZeros(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        if (n < 5) return 0;
        return n / 5 + trailingZeros(n / 5);
    }

    static {
        if (factorial(5) != 120 || trailingZeros(25) != 6) throw new AssertionError("lesson drift");
    }
}
