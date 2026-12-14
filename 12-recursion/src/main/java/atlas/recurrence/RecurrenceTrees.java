package atlas.recurrence;

import java.util.ArrayList;
import java.util.List;

/** Recursion tree analysis. Each shape is a recurrence: the sizes of the calls a call makes and the work it does itself. The profile counts the calls, the height and the work on each level of the recursion tree by running the recursion. */
public final class RecurrenceTrees {
    private RecurrenceTrees() { }

    /** The recurrences of the lesson. */
    public enum Shape {
        /** T(n) = T(n - 1) + 1. */
        LINEAR,
        /** T(n) = T(n / 2) + 1. */
        HALVING,
        /** T(n) = T(n / 2) + T(n - n / 2) + n. */
        SPLIT,
        /** T(n) = T(n - 1) + T(n - 2) + 1. */
        FIBONACCI,
        /** T(n) = T(n - 1) + n. */
        NESTED
    }

    /** Calls, height in levels below the root, total work and the work of each level from the root down. */
    public record Profile(long calls, int height, long work, List<Long> workPerLevel) { }

    /** The largest n accepted for each shape, so the calls and the depth stay safe. */
    public static int limit(Shape shape) {
        return switch (shape) {
            case LINEAR, NESTED -> 2000;
            case HALVING, SPLIT -> 100_000;
            case FIBONACCI -> 30;
        };
    }

    private static int[] children(Shape shape, int n) {
        return switch (shape) {
            case LINEAR, NESTED -> n == 0 ? new int[0] : new int[] {n - 1};
            case HALVING -> n <= 1 ? new int[0] : new int[] {n / 2};
            case SPLIT -> n <= 1 ? new int[0] : new int[] {n / 2, n - n / 2};
            case FIBONACCI -> n < 2 ? new int[0] : new int[] {n - 1, n - 2};
        };
    }

    private static long work(Shape shape, int n) {
        return switch (shape) {
            case LINEAR, HALVING, FIBONACCI -> 1;
            case SPLIT -> n <= 1 ? 0 : n;
            case NESTED -> n;
        };
    }

    /** Runs the recursion of the shape for size n. LINEAR, NESTED and FIBONACCI accept 0 and more, HALVING and SPLIT accept 1 and more. */
    public static Profile profile(Shape shape, int n) {
        int min = shape == Shape.HALVING || shape == Shape.SPLIT ? 1 : 0;
        if (shape == null || n < min || n > limit(shape)) throw new IllegalArgumentException("n out of range for the shape");
        List<Long> levels = new ArrayList<>();
        long[] calls = new long[1];
        int height = walk(shape, n, 0, levels, calls);
        long total = 0;
        for (long w : levels) total += w;
        return new Profile(calls[0], height, total, levels);
    }

    private static int walk(Shape shape, int n, int level, List<Long> levels, long[] calls) {
        calls[0]++;
        if (levels.size() == level) levels.add(0L);
        levels.set(level, levels.get(level) + work(shape, n));
        int height = level;
        for (int c : children(shape, n)) height = Math.max(height, walk(shape, c, level + 1, levels, calls));
        return height;
    }
}
