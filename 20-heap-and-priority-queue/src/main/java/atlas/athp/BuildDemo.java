package atlas.athp;

import java.util.Arrays;

/** Prints the fifth row's lesson readings and both practice problems. */
public final class BuildDemo {

    private BuildDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        HeapBuild descending = HeapBuild.of(80, 70, 60, 50, 40, 30, 20);
        System.out.println("descending start " + Arrays.toString(descending.toArray())
                + " first repair index " + descending.firstRepairIndex());
        descending.buildBottomUp();
        System.out.println("descending built " + Arrays.toString(descending.toArray())
                + " repairs " + descending.repairs() + " comparisons " + descending.comparisons()
                + " swaps " + descending.swaps() + " holds " + descending.invariantHolds());

        HeapBuild mixed = HeapBuild.of(50, 30, 70, 20, 40, 60, 80);
        mixed.buildBottomUp();
        System.out.println("mixed built " + Arrays.toString(mixed.toArray()) + " repairs "
                + mixed.repairs() + " comparisons " + mixed.comparisons() + " swaps " + mixed.swaps());

        HeapBuild single = HeapBuild.of(7);
        single.buildBottomUp();
        System.out.println("single repairs " + single.repairs() + " comparisons "
                + single.comparisons() + " swaps " + single.swaps());
        HeapBuild empty = HeapBuild.of();
        empty.buildBottomUp();
        System.out.println("empty repairs " + empty.repairs() + " comparisons " + empty.comparisons());

        System.out.println("1054 first " + Arrays.toString(Q1054.rearrangeBarcodes(new int[] {1, 1, 1, 2, 2, 2}))
                + " second " + Arrays.toString(Q1054.rearrangeBarcodes(new int[] {1, 1, 1, 1, 2, 2, 3, 3})));
        System.out.println("2406 first " + Q2406.minGroups(new int[][] {{5, 10}, {6, 8}, {1, 5}, {2, 3}, {1, 10}})
                + " second " + Q2406.minGroups(new int[][] {{1, 3}, {5, 6}, {8, 10}, {11, 13}}));
    }
}
