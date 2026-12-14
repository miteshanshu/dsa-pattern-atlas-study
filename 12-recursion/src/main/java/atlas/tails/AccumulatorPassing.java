package atlas.tails;

/** Accumulator passing: a call carries the partial answer in an extra argument, so the last thing a call does is to call itself. Java does not remove the waiting frames, so every depth below is real. */
public final class AccumulatorPassing {
    private AccumulatorPassing() { }

    /** Number of calls made and the most calls waiting at one time, counting the first call. */
    public record Trace(long calls, int depth) { }

    private static void checkN(int n) {
        if (n < 0) throw new IllegalArgumentException("negative n");
    }

    /** 1 + 2 + ... + n by plain recursion: the addition waits until the smaller call returns. */
    public static long sumPlain(int n) {
        checkN(n);
        return n == 0 ? 0 : n + sumPlain(n - 1);
    }

    /** 1 + 2 + ... + n with the sum so far passed down: the answer is ready when n reaches 0. */
    public static long sumTail(int n) {
        checkN(n);
        return sumGo(n, 0);
    }

    private static long sumGo(int n, long acc) {
        return n == 0 ? acc : sumGo(n - 1, acc + n);
    }

    /** The same function as a loop: the arguments of the call become assignments. */
    public static long sumLoop(int n) {
        checkN(n);
        long acc = 0;
        while (true) {
            if (n == 0) return acc;
            acc = acc + n;
            n = n - 1;
        }
    }

    /** n factorial for n from 0 to 20, with the product so far passed down. */
    public static long factorialTail(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("n must be from 0 to 20");
        return factorialGo(n, 1);
    }

    private static long factorialGo(int n, long acc) {
        return n == 0 ? acc : factorialGo(n - 1, acc * n);
    }

    /** The digits of n in reverse order, for n from 0 to 999999999999999999, so 1200 gives 21. */
    public static long reverseDigitsTail(long n) {
        if (n < 0 || n > 999_999_999_999_999_999L) throw new IllegalArgumentException("n out of range");
        return reverseGo(n, 0);
    }

    private static long reverseGo(long n, long acc) {
        return n == 0 ? acc : reverseGo(n / 10, acc * 10 + n % 10);
    }

    /** Runs the sum by recursion and counts its calls and its waiting depth, for the plain form or the accumulator form. */
    public static Trace trace(int n, boolean tail) {
        checkN(n);
        long[] calls = new long[1];
        int[] depth = new int[1];
        if (tail) traceTail(n, 0, 1, calls, depth);
        else tracePlain(n, 1, calls, depth);
        return new Trace(calls[0], depth[0]);
    }

    private static long tracePlain(int n, int waiting, long[] calls, int[] depth) {
        calls[0]++;
        depth[0] = Math.max(depth[0], waiting);
        return n == 0 ? 0 : n + tracePlain(n - 1, waiting + 1, calls, depth);
    }

    private static long traceTail(int n, long acc, int waiting, long[] calls, int[] depth) {
        calls[0]++;
        depth[0] = Math.max(depth[0], waiting);
        return n == 0 ? acc : traceTail(n - 1, acc + n, waiting + 1, calls, depth);
    }
}
