package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the k-sorted readings and prints what each counted. */
public final class KSortedSortDemo {

    private KSortedSortDemo() {
    }

    public static void main(String[] args) {
        show("six values k2", new int[] {3, 4, 2, 6, 5, 8}, 2);
        show("seven values k3", new int[] {6, 5, 3, 2, 8, 10, 9}, 3);
        show("four values k1", new int[] {2, 1, 4, 3}, 1);
        show("already sorted k2", new int[] {1, 2, 3, 4, 5}, 2);
        show("single k0", new int[] {7}, 0);
        show("two swapped k1", new int[] {2, 1}, 1);
        thousand();
        System.out.println("264 first " + Q264.nthUglyNumber(10));
        System.out.println("264 second " + Q264.nthUglyNumber(1));
        System.out.println("1353 first " + Q1353.maxEvents(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
        System.out.println("1353 second " + Q1353.maxEvents(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 2}}));
    }

    private static void show(String name, int[] values, int k) {
        KSortedSort.Run heap = KSortedSort.byHeap(values, k);
        KSortedSort.Run insertion = KSortedSort.byInsertion(values, k);
        int[] expected = values.clone();
        Arrays.sort(expected);
        System.out.println(name + " heap " + Arrays.toString(heap.sorted())
                + " window " + heap.window() + " pops " + heap.pops() + " pushes " + heap.pushes()
                + " insertion " + Arrays.toString(insertion.sorted())
                + " comparisons " + insertion.comparisons() + " swaps " + insertion.swaps()
                + " both sorted " + (Arrays.equals(heap.sorted(), expected) && Arrays.equals(insertion.sorted(), expected))
                + " input k-sorted " + KSortedSort.isKSorted(values, k));
    }

    private static void thousand() {
        Random random = new Random(2018);
        int k = 50;
        int[] values = new int[1000];
        int[] sorted = new int[1000];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i * 2;
        }
        System.arraycopy(sorted, 0, values, 0, sorted.length);
        for (int start = 0; start + k < values.length; start += k + 1) {
            int end = Math.min(values.length - 1, start + k);
            int width = end - start + 1;
            int shift = random.nextInt(width);
            int[] block = new int[width];
            for (int i = 0; i < width; i++) {
                block[i] = values[start + (i + shift) % width];
            }
            System.arraycopy(block, 0, values, start, width);
        }
        KSortedSort.Run heap = KSortedSort.byHeap(values, k);
        KSortedSort.Run insertion = KSortedSort.byInsertion(values, k);
        int[] expected = values.clone();
        Arrays.sort(expected);
        System.out.println("thousand window " + heap.window() + " pops " + heap.pops() + " pushes " + heap.pushes()
                + " comparisons " + insertion.comparisons() + " swaps " + insertion.swaps()
                + " heap sorted " + Arrays.equals(heap.sorted(), expected)
                + " insertion sorted " + Arrays.equals(insertion.sorted(), expected)
                + " input k-sorted " + KSortedSort.isKSorted(values, k));
    }
}
