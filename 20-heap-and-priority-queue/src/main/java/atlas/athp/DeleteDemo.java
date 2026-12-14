package atlas.athp;

import java.util.Arrays;

/** Prints the fourth row's lesson readings and both practice problems. */
public final class DeleteDemo {

    private DeleteDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        HeapDelete heap = HeapDelete.ofHeap(20, 30, 60, 50, 40, 70, 80);
        System.out.println("start " + Arrays.toString(heap.toArray()) + " holds " + heap.invariantHolds());
        while (heap.size() > 0) {
            heap.resetCounts();
            int taken = heap.poll();
            System.out.println("poll " + taken + " -> " + Arrays.toString(heap.toArray())
                    + " holds " + heap.invariantHolds() + " comparisons " + heap.comparisons()
                    + " swaps " + heap.swaps());
        }
        System.out.println("polls " + heap.polls() + " size " + heap.size());

        HeapDelete pair = HeapDelete.ofHeap(5, 9);
        pair.resetCounts();
        System.out.println("pair first " + pair.poll() + " comparisons " + pair.comparisons()
                + " swaps " + pair.swaps() + " left " + Arrays.toString(pair.toArray()));

        System.out.println("2542 first " + Q2542.maxScore(new int[] {1, 3, 3, 2}, new int[] {2, 1, 3, 4}, 3)
                + " second " + Q2542.maxScore(new int[] {4, 2, 3, 1, 1}, new int[] {7, 5, 10, 9, 6}, 1));
        System.out.println("857 first " + Q857.mincostToHireWorkers(new int[] {10, 20, 5}, new int[] {70, 50, 30}, 2)
                + " second " + Q857.mincostToHireWorkers(new int[] {3, 1, 10, 10, 1}, new int[] {4, 8, 2, 2, 7}, 3));
    }
}
