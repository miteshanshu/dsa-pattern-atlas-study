package atlas.fibonacci;

/** Multiple recursion makes two or more calls per step, so the calls form a tree whose size can grow as fast as the answer. */
public final class MultipleRecursion {
    /** The largest n the plain two-call version accepts, because its call count grows as fast as the answer. */
    public static final int MAX_NAIVE = 30;

    private MultipleRecursion() { }

    /** Fibonacci number n with two calls per step and no stored answers. */
    public static long fibonacci(int n) {
        if (n < 0 || n > MAX_NAIVE) throw new IllegalArgumentException("n must be from 0 to " + MAX_NAIVE);
        return plain(n);
    }

    private static long plain(int n) {
        if (n < 2) return n;
        return plain(n - 1) + plain(n - 2);
    }

    /** The number of calls the plain version makes for n, counted by the same recursion shape. */
    public static long callCount(int n) {
        if (n < 0 || n > MAX_NAIVE) throw new IllegalArgumentException("n must be from 0 to " + MAX_NAIVE);
        return countCalls(n);
    }

    private static long countCalls(int n) {
        if (n < 2) return 1;
        return 1 + countCalls(n - 1) + countCalls(n - 2);
    }

    static {
        if (fibonacci(10) != 55 || callCount(10) != 177) throw new AssertionError("lesson drift");
    }
}
