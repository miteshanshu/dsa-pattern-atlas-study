package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the two selections on the arrays the lesson uses and prints what each counted. */
public final class SmallDemo {

    private SmallDemo() {
    }

    public static void main(String[] args) {
        show("lesson", 2, 3, 2, 1, 5, 6, 4);
        show("smallest", 1, 3, 2, 1, 5, 6, 4);
        show("largest", 6, 3, 2, 1, 5, 6, 4);
        show("repeats", 2, 4, 4, 4, 2, 2, 4);
        show("single", 1, 7);
        thousand();
        System.out.println("378 first " + Q378.kthSmallest(new int[][] {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8));
        System.out.println("378 second " + Q378.kthSmallest(new int[][] {{-5}}, 1));
        System.out.println("462 first " + Q462.minMoves2(new int[] {1, 2, 3}));
        System.out.println("462 second " + Q462.minMoves2(new int[] {1, 10, 2, 9}));
    }

    private static void show(String name, int k, int... values) {
        KthSmallest.Run heap = KthSmallest.byBoundedHeap(values, k);
        KthSmallest.Run quick = KthSmallest.byQuickselect(values, k);
        System.out.println(name + " k " + k + " in " + Arrays.toString(values)
                + " heap " + heap.value() + " " + heap.comparisons() + "/" + heap.swaps()
                + " quick " + quick.value() + " " + quick.comparisons() + "/" + quick.swaps());
    }

    private static void thousand() {
        int[] values = new int[1000];
        Random random = new Random(2008);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        KthSmallest.Run heap = KthSmallest.byBoundedHeap(values, 10);
        KthSmallest.Run quick = KthSmallest.byQuickselect(values, 10);
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        System.out.println("thousand k10 expected " + sorted[9]
                + " heap " + heap.value() + " " + heap.comparisons() + "/" + heap.swaps()
                + " quick " + quick.value() + " " + quick.comparisons() + "/" + quick.swaps());
    }
}
