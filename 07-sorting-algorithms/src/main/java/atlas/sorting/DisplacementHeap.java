package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;

/** Value sorting under a promised maximum displacement. Does not verify the promise. */
public final class DisplacementHeap {
    private DisplacementHeap() { }
    public record Step(int outputIndex, List<Integer> candidatesAscending, int emitted,
                       List<Integer> outputPrefix) {
        public Step {
            candidatesAscending = List.copyOf(candidatesAscending);
            outputPrefix = List.copyOf(outputPrefix);
        }
    }
    public record Trace(List<Integer> result, List<Step> steps) {
        public Trace { result = List.copyOf(result); steps = List.copyOf(steps); }
    }

    public static int[] sortedCopy(int[] input, int k) {
        check(input, k);
        int[] copy = input.clone();
        sortInPlace(copy, k);
        return copy;
    }

    public static void sortInPlace(int[] values, int k) {
        check(values, k);
        int width = width(values.length, k);
        if (width == 0) return;
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        for (int i = 0; i < width; i++) candidates.offer(values[i]);
        int read = width;
        for (int write = 0; write < values.length; write++) {
            int next = candidates.remove();
            // The read frontier is strictly beyond write, including when k is zero.
            values[write] = next;
            if (read < values.length) candidates.offer(values[read++]);
        }
    }

    /** General reference: no displacement promise required. */
    public static int[] generalSortReference(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] copy = input.clone(); Arrays.sort(copy); return copy;
    }

    /** Stable original-rank definition for equal values; sorting makes this O(n log n). */
    public static boolean hasStableDisplacementAtMost(int[] input, int k) {
        check(input, k);
        Integer[] originalIndices = new Integer[input.length];
        for (int i = 0; i < input.length; i++) originalIndices[i] = i;
        Arrays.sort(originalIndices, Comparator.comparingInt((Integer i) -> input[i])
                .thenComparingInt(Integer::intValue));
        for (int rank = 0; rank < originalIndices.length; rank++)
            if (Math.abs((long) originalIndices[rank] - rank) > k) return false;
        return true;
    }

    /** General insertion sort alternative, not an O(n log k) implementation. */
    public static int[] insertionReference(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] copy = input.clone();
        for (int i = 1; i < copy.length; i++) {
            int value = copy[i], j = i;
            while (j > 0 && copy[j - 1] > value) { copy[j] = copy[j - 1]; j--; }
            copy[j] = value;
        }
        return copy;
    }

    /** Snapshots sort candidate copies for teaching, not the heap's internal array. */
    public static Trace trace(int[] input, int k) {
        check(input, k);
        if (input.length > 48) throw new IllegalArgumentException("Trace accepts at most 48 values");
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        int read = width(input.length, k);
        for (int i = 0; i < read; i++) candidates.offer(input[i]);
        List<Integer> output = new ArrayList<>();
        List<Step> steps = new ArrayList<>();
        while (!candidates.isEmpty()) {
            List<Integer> view = new ArrayList<>(candidates); view.sort(Integer::compare);
            int emitted = candidates.remove(); output.add(emitted);
            steps.add(new Step(output.size() - 1, view, emitted, output));
            if (read < input.length) candidates.offer(input[read++]);
        }
        return new Trace(output, steps);
    }

    private static int width(int n, int k) { return k >= n ? n : k + 1; }
    private static void check(int[] input, int k) {
        Objects.requireNonNull(input, "input");
        if (k < 0) throw new IllegalArgumentException("Negative displacement");
    }
}
