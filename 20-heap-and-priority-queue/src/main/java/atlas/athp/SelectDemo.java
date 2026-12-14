package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the two selections on the arrays the lesson uses and prints what each counted. */
public final class SelectDemo {

    private SelectDemo() {
    }

    public static void main(String[] args) {
        show("lesson", 2, 3, 2, 1, 5, 6, 4);
        show("largest", 1, 3, 2, 1, 5, 6, 4);
        show("smallest", 6, 3, 2, 1, 5, 6, 4);
        show("repeats", 2, 4, 4, 4, 2, 2, 4);
        show("single", 1, 7);
        thousand();
        System.out.println("1471 first " + Arrays.toString(Q1471.strongestKValues(new int[] {1, 2, 3, 4, 5}, 2)));
        System.out.println("1471 second " + Arrays.toString(Q1471.strongestKValues(new int[] {1, 1, 3, 5, 5}, 2)));
        System.out.println("1471 third " + Arrays.toString(Q1471.strongestKValues(new int[] {6, 7, 11, 7, 6, 8}, 5)));
        System.out.println("2099 first " + Arrays.toString(Q2099.maxSubsequence(new int[] {2, 1, 3, 3}, 2)));
        System.out.println("2099 second " + Arrays.toString(Q2099.maxSubsequence(new int[] {-1, -2, 3, 4}, 3)));
        System.out.println("2099 third " + Arrays.toString(Q2099.maxSubsequence(new int[] {3, 4, 3, 3}, 2)));
    }

    private static void show(String name, int k, int... values) {
        KthLargest.Run heap = KthLargest.byBoundedHeap(values, k);
        KthLargest.Run quick = KthLargest.byQuickselect(values, k);
        System.out.println(name + " k " + k + " in " + Arrays.toString(values)
                + " heap " + heap.value() + " " + heap.comparisons() + "/" + heap.swaps()
                + " quick " + quick.value() + " " + quick.comparisons() + "/" + quick.swaps());
    }

    private static void thousand() {
        int[] values = new int[1000];
        Random random = new Random(2007);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        KthLargest.Run heap = KthLargest.byBoundedHeap(values, 10);
        KthLargest.Run quick = KthLargest.byQuickselect(values, 10);
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        int expected = sorted[sorted.length - 10];
        System.out.println("thousand k10 expected " + expected
                + " heap " + heap.value() + " " + heap.comparisons() + "/" + heap.swaps()
                + " quick " + quick.value() + " " + quick.comparisons() + "/" + quick.swaps());
    }
}
