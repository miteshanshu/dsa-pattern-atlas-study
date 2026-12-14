package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the two frequency readings on the arrays the lesson uses and prints what each counted. */
public final class FreqDemo {

    private FreqDemo() {
    }

    public static void main(String[] args) {
        show("lesson", 2, 1, 1, 1, 2, 2, 3);
        show("tie", 2, 4, 4, 6, 6, 8);
        show("all", 3, 1, 1, 2, 2, 3);
        show("single", 1, 7, 7);
        thousand();
        System.out.println("1481 first " + Q1481.findLeastNumOfUniqueInts(new int[] {5, 5, 4}, 1));
        System.out.println("1481 second " + Q1481.findLeastNumOfUniqueInts(new int[] {4, 3, 1, 1, 3, 3, 2}, 3));
        System.out.println("2190 first " + Q2190.mostFrequent(new int[] {1, 100, 200, 1, 100}, 1));
        System.out.println("2190 second " + Q2190.mostFrequent(new int[] {2, 2, 2, 2, 3}, 2));
    }

    private static void show(String name, int k, int... values) {
        TopFrequent.Run heap = TopFrequent.byHeap(values, k);
        TopFrequent.Run buckets = TopFrequent.byBuckets(values, k);
        System.out.println(name + " k " + k + " in " + Arrays.toString(values)
                + " heap " + Arrays.toString(heap.values()) + " " + heap.comparisons() + "/" + heap.moves()
                + " buckets " + Arrays.toString(buckets.values()) + " " + buckets.moves());
    }

    private static void thousand() {
        int[] values = new int[1000];
        Random random = new Random(2009);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(200);
        }
        TopFrequent.Run heap = TopFrequent.byHeap(values, 10);
        TopFrequent.Run buckets = TopFrequent.byBuckets(values, 10);
        System.out.println("thousand k10 heap " + Arrays.toString(heap.values()) + " " + heap.comparisons() + "/" + heap.moves()
                + " buckets " + Arrays.toString(buckets.values()) + " " + buckets.moves());
    }
}
