package atlas.fibonacci;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Memoization stores each answer the first time it is computed, so every state is solved once and a repeat call returns the stored value. */
public final class Memoization {
    /** The largest n this class accepts. Fibonacci 92 is the last that fits in a long, and 90 stops short of it. */
    public static final int MAX_MEMO = 90;
    /** The deepest call chain the modular method accepts, so an input cannot overflow the call stack. */
    public static final int MAX_DEPTH = 5000;

    private Memoization() { }

    /** Fibonacci number n with a table of stored answers. */
    public static long memoFibonacci(int n) {
        if (n < 0 || n > MAX_MEMO) throw new IllegalArgumentException("n must be from 0 to " + MAX_MEMO);
        long[] cache = new long[n + 1];
        Arrays.fill(cache, -1);
        return memo(n, cache);
    }

    private static long memo(int n, long[] cache) {
        if (n < 2) return n;
        if (cache[n] >= 0) return cache[n];
        cache[n] = memo(n - 1, cache) + memo(n - 2, cache);
        return cache[n];
    }

    /** Fibonacci number n modulo m with a table, reducing after every sum. */
    public static int memoFibonacciMod(int n, int m) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        if (m < 1) throw new IllegalArgumentException("m must be at least 1");
        int[] cache = new int[n + 1];
        Arrays.fill(cache, -1);
        return memoMod(n, m, cache);
    }

    private static int memoMod(int n, int m, int[] cache) {
        if (n < 2) return n % m;
        if (cache[n] >= 0) return cache[n];
        cache[n] = (int) (((long) memoMod(n - 1, m, cache) + memoMod(n - 2, m, cache)) % m);
        return cache[n];
    }

    /** The calls the memoized version makes for n, counting a call that finds a stored answer. */
    public static int memoCallCount(int n) {
        return (int) memoTrace(n).stream().filter(event -> event.startsWith("call ")).count();
    }

    /** The calls, base cases, stored answers and reuses of the memoized version, in the order they happen. */
    public static List<String> memoTrace(int n) {
        if (n < 0 || n > MAX_MEMO) throw new IllegalArgumentException("n must be from 0 to " + MAX_MEMO);
        long[] cache = new long[n + 1];
        Arrays.fill(cache, -1);
        List<String> events = new ArrayList<>();
        trace(n, cache, events);
        return events;
    }

    private static long trace(int n, long[] cache, List<String> events) {
        events.add("call fib(" + n + ")");
        if (n < 2) {
            events.add("base fib(" + n + ") = " + n);
            return n;
        }
        if (cache[n] >= 0) {
            events.add("hit fib(" + n + ") = " + cache[n]);
            return cache[n];
        }
        long value = trace(n - 1, cache, events) + trace(n - 2, cache, events);
        cache[n] = value;
        events.add("store fib(" + n + ") = " + value);
        return value;
    }

    /** The most calls waiting at once in a trace: a call adds one, and a base case, a reuse or a store removes one. */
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

    static {
        if (memoFibonacci(10) != 55 || memoCallCount(10) != 19) throw new AssertionError("lesson drift");
    }
}
