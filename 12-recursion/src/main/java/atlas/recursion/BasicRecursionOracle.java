package atlas.recursion;

import java.util.ArrayList;
import java.util.List;

/** Loop oracle for basic recursion: the same answers by plain loops and a direct formula. */
public final class BasicRecursionOracle {
    private BasicRecursionOracle() { }

    /** 1 + 2 + ... + n by a loop. */
    public static long sumToLoop(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        long total = 0;
        for (int i = 1; i <= n; i++) total += i;
        return total;
    }

    /** n (n + 1) / 2 by the closed form. */
    public static long sumToFormula(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        return (long) n * (n + 1) / 2;
    }

    /** The digit sum by a loop. */
    public static int digitSumLoop(long n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        int total = 0;
        for (long rest = n; rest > 0; rest /= 10) total += (int) (rest % 10);
        return total;
    }

    /** The trace of sumTo(n) written out by a loop: n + 1 calls down, then the base case, then n returns up. */
    public static List<String> sumToTraceLoop(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        List<String> events = new ArrayList<>();
        for (int i = n; i >= 0; i--) events.add("call sumTo(" + i + ")");
        events.add("base sumTo(0) = 0");
        for (int i = 1; i <= n; i++) events.add("return sumTo(" + i + ") = " + sumToFormula(i));
        return events;
    }
}
