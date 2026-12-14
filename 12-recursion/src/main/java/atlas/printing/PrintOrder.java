package atlas.printing;

import java.util.ArrayList;
import java.util.List;

/** Pre-order work happens before the recursive call and post-order work happens after it, so the same recursion prints in opposite orders. */
public final class PrintOrder {
    /** The largest n accepted, so the call chain stays shallow. */
    public static final int MAX_N = 5000;

    private PrintOrder() { }

    /** The numbers n down to 1: each call prints its number first (pre-order) and then calls on n - 1. */
    public static List<Integer> countDown(int n) {
        check(n);
        List<Integer> out = new ArrayList<>();
        down(n, out);
        return out;
    }

    private static void down(int n, List<Integer> out) {
        if (n == 0) return;
        out.add(n);
        down(n - 1, out);
    }

    /** The numbers 1 up to n: each call calls on n - 1 first and prints its number after it returns (post-order). */
    public static List<Integer> countUp(int n) {
        check(n);
        List<Integer> out = new ArrayList<>();
        up(n, out);
        return out;
    }

    private static void up(int n, List<Integer> out) {
        if (n == 0) return;
        up(n - 1, out);
        out.add(n);
    }

    /** Both prints in one recursion: "pre k" before the call on k - 1 and "post k" after it. */
    public static List<String> bothOrders(int n) {
        check(n);
        List<String> events = new ArrayList<>();
        both(n, events);
        return events;
    }

    private static void both(int k, List<String> events) {
        if (k == 0) return;
        events.add("pre " + k);
        both(k - 1, events);
        events.add("post " + k);
    }

    /** The digits of n from left to right: the call on n / 10 runs first, then the last digit is printed (post-order). */
    public static List<Integer> digitsLeftToRight(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        List<Integer> out = new ArrayList<>();
        leftToRight(n, out);
        return out;
    }

    private static void leftToRight(int n, List<Integer> out) {
        if (n >= 10) leftToRight(n / 10, out);
        out.add(n % 10);
    }

    /** The digits of n from right to left: the last digit is printed first, then the call on n / 10 (pre-order). */
    public static List<Integer> digitsRightToLeft(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        List<Integer> out = new ArrayList<>();
        rightToLeft(n, out);
        return out;
    }

    private static void rightToLeft(int n, List<Integer> out) {
        out.add(n % 10);
        if (n >= 10) rightToLeft(n / 10, out);
    }

    /** The most calls waiting at once in a both-orders trace: a pre event adds one waiting call and a post event removes one. */
    public static int maxWaiting(List<String> events) {
        int open = 0, best = 0;
        for (String event : events) {
            if (event.startsWith("pre ")) {
                open++;
                best = Math.max(best, open);
            } else {
                open--;
            }
        }
        return best;
    }

    private static void check(int n) {
        if (n < 0 || n > MAX_N) throw new IllegalArgumentException("n must be from 0 to " + MAX_N);
    }

    static {
        if (!countDown(3).equals(List.of(3, 2, 1)) || !countUp(3).equals(List.of(1, 2, 3)) || bothOrders(2).size() != 4) throw new AssertionError("lesson drift");
    }
}
