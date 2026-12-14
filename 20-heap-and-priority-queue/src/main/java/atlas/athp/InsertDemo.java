package atlas.athp;

import java.util.Arrays;

/** Prints the third row's lesson readings and both practice problems. */
public final class InsertDemo {

    private InsertDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        HeapInsert heap = HeapInsert.empty();
        int[] stream = {50, 30, 70, 20, 40, 60, 80};
        for (int value : stream) {
            heap.resetCounts();
            heap.push(value);
            System.out.println("push " + value + " -> " + Arrays.toString(heap.toArray())
                    + " comparisons " + heap.comparisons() + " swaps " + heap.swaps());
        }
        System.out.println("holds " + heap.invariantHolds() + " smallest " + heap.peek()
                + " size " + heap.size());

        heap.resetCounts();
        heap.push(5);
        System.out.println("push 5 -> " + Arrays.toString(heap.toArray()) + " comparisons "
                + heap.comparisons() + " swaps " + heap.swaps());

        heap.resetCounts();
        heap.push(5);
        System.out.println("push 5 again -> " + Arrays.toString(heap.toArray()) + " comparisons "
                + heap.comparisons() + " swaps " + heap.swaps());

        System.out.println("2208 first " + Q2208.halveArray(new int[] {5, 19, 8, 1})
                + " second " + Q2208.halveArray(new int[] {3, 8, 20}));
        System.out.println("3264 first " + Arrays.toString(Q3264.getFinalState(new int[] {2, 1, 3, 5, 6}, 5, 2))
                + " second " + Arrays.toString(Q3264.getFinalState(new int[] {1, 2}, 3, 4)));
    }
}
