package atlas.recursion;

import java.util.ArrayList;
import java.util.List;

/** Basic recursion: a base case that stops the calls, and a recursive call on a smaller input whose answer is combined with one step of work. */
public final class BasicRecursion {
    /** The deepest call chain these methods accept, so an input cannot overflow the call stack. */
    public static final int MAX_DEPTH = 5000;

    private BasicRecursion() { }

    /** The sum 1 + 2 + ... + n, with 0 for n = 0. */
    public static long sumTo(int n) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        if (n == 0) return 0;
        return n + sumTo(n - 1);
    }

    /** The sum of the decimal digits of n, with 0 for n = 0. */
    public static int digitSum(long n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        if (n == 0) return 0;
        return (int) (n % 10) + digitSum(n / 10);
    }

    /** The calls, base case and returns of sumTo(n), in the order they happen. */
    public static List<String> sumToTrace(int n) {
        if (n < 0 || n > MAX_DEPTH) throw new IllegalArgumentException("n must be from 0 to " + MAX_DEPTH);
        List<String> events = new ArrayList<>();
        trace(n, events);
        return events;
    }

    private static long trace(int n, List<String> events) {
        events.add("call sumTo(" + n + ")");
        if (n == 0) {
            events.add("base sumTo(0) = 0");
            return 0;
        }
        long inner = trace(n - 1, events);
        long answer = n + inner;
        events.add("return sumTo(" + n + ") = " + answer);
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

    /** The exact lesson example, exposed for tests. */
    static long lessonSum() {
        return sumTo(4);
    }

    static {
        if (lessonSum() != 10 || digitSum(4072) != 13) throw new AssertionError("lesson drift");
    }
}
