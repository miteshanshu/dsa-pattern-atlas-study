package atlas.athp;

import java.util.Arrays;

/** Prints the second row's lesson readings and both practice problems. */
public final class MaxHeapDemo {

    private MaxHeapDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        MaxHeap lesson = MaxHeap.of(50, 30, 70, 20, 40, 60, 80);
        System.out.println("lesson " + Arrays.toString(lesson.toArray()) + " holds "
                + lesson.invariantHolds() + " first break " + lesson.firstBreak());
        lesson.resetCounts();
        lesson.siftDown(0);
        System.out.println("root sift " + Arrays.toString(lesson.toArray()) + " holds "
                + lesson.invariantHolds() + " first break " + lesson.firstBreak()
                + " comparisons " + lesson.comparisons() + " swaps " + lesson.swaps());

        MaxHeap ready = MaxHeap.of(50, 40, 30, 20, 10);
        ready.resetCounts();
        ready.siftDown(0);
        System.out.println("ready " + Arrays.toString(ready.toArray()) + " comparisons "
                + ready.comparisons() + " swaps " + ready.swaps());

        MaxHeap oneBreak = MaxHeap.of(50, 70, 30, 20, 10);
        oneBreak.resetCounts();
        oneBreak.siftDown(0);
        System.out.println("one break " + Arrays.toString(oneBreak.toArray()) + " holds "
                + oneBreak.invariantHolds() + " comparisons " + oneBreak.comparisons()
                + " swaps " + oneBreak.swaps());

        MaxHeap twoLevels = MaxHeap.of(10, 70, 60, 50, 40, 30, 20);
        twoLevels.resetCounts();
        twoLevels.siftDown(0);
        System.out.println("two levels " + Arrays.toString(twoLevels.toArray()) + " holds "
                + twoLevels.invariantHolds() + " comparisons " + twoLevels.comparisons()
                + " swaps " + twoLevels.swaps());

        System.out.println("1338 first " + Q1338.minSetSize(new int[] {3, 3, 3, 3, 5, 5, 5, 2, 2, 7})
                + " second " + Q1338.minSetSize(new int[] {7, 7, 7, 7, 7, 7}));
        System.out.println("1405 first " + Q1405.longestDiverseString(1, 1, 7)
                + " second " + Q1405.longestDiverseString(7, 1, 0)
                + " third " + Q1405.longestDiverseString(0, 0, 0));
    }
}
