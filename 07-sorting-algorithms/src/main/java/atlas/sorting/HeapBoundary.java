package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** An active max-heap prefix shrinks while a sorted suffix grows. */
public final class HeapBoundary {
    private HeapBoundary() { }
    public record Work(long buildComparisons, long buildSwaps,
                       long drainComparisons, long drainSwaps) { }
    public record Frame(String phase, int active, List<Integer> values) {
        public Frame { values = List.copyOf(values); }
    }
    public record Trace(Work work, List<Frame> frames) {
        public Trace { frames = List.copyOf(frames); }
    }
    private static final class Counter {
        long comparisons, swaps;
        int compare(int a, int b) { comparisons++; return Integer.compare(a, b); }
        void swap(int[] a, int i, int j) {
            if (i != j) { int t = a[i]; a[i] = a[j]; a[j] = t; swaps++; }
        }
    }
    public static Work sort(int[] a) {
        Objects.requireNonNull(a); return sortRange(a, 0, a.length);
    }
    public static Work sortRange(int[] a, int lo, int hi) {
        check(a, lo, hi); return drive(a, lo, hi, null);
    }
    public static Trace trace(int[] a) {
        Objects.requireNonNull(a);
        if (a.length > 64) throw new IllegalArgumentException("trace limit is 64");
        List<Frame> frames = new ArrayList<>();
        Work w = drive(a, 0, a.length, frames);
        return new Trace(w, frames);
    }
    /** Both children must already root heaps. Indices are relative to lo. */
    private static void sink(int[] a, int lo, int root, int size, Counter c) {
        // A node has a child exactly when root < size/2. This also guards 2*root+1.
        while (root < size / 2) {
            int child = 2 * root + 1;
            if (child + 1 < size && c.compare(a[lo + child], a[lo + child + 1]) < 0)
                child++;
            if (c.compare(a[lo + root], a[lo + child]) >= 0) return;
            c.swap(a, lo + root, lo + child); root = child;
        }
    }
    private static Work drive(int[] a, int lo, int hi, List<Frame> frames) {
        int n = hi - lo; Counter build = new Counter(), drain = new Counter();
        for (int root = n / 2 - 1; root >= 0; root--) sink(a, lo, root, n, build);
        frame(a, n, "built", frames);
        for (int active = n; active > 1;) {
            drain.swap(a, lo, lo + --active);
            sink(a, lo, 0, active, drain);
            frame(a, active, "extracted", frames);
        }
        return new Work(build.comparisons, build.swaps, drain.comparisons, drain.swaps);
    }
    private static void frame(int[] a, int active, String phase, List<Frame> frames) {
        if (frames != null) frames.add(new Frame(phase, active, Arrays.stream(a).boxed().toList()));
    }
    private static void check(int[] a, int lo, int hi) {
        Objects.requireNonNull(a);
        if (lo < 0 || hi < lo || hi > a.length) throw new IllegalArgumentException("invalid range");
    }
}
