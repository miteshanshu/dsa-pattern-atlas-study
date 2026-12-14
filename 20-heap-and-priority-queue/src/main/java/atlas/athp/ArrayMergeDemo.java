package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the array merge readings and prints what each counted. */
public final class ArrayMergeDemo {

    private ArrayMergeDemo() {
    }

    public static void main(String[] args) {
        show("three arrays", new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}});
        show("one array", new int[][] {{1, 2, 3}});
        show("with empties", new int[][] {{}, {2, 3}, {}, {1, 4}});
        show("duplicates", new int[][] {{1, 1, 3}, {1, 2, 2}});
        show("nothing", new int[][] {{}, {}});
        thousand();
        System.out.println("4 first " + Q4.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}));
        System.out.println("4 second " + Q4.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}));
        System.out.println("4 third " + Q4.findMedianSortedArrays(new int[] {}, new int[] {1}));
        System.out.println("786 first " + Arrays.toString(Q786.kthSmallestPrimeFraction(new int[] {1, 2, 3, 5}, 3)));
        System.out.println("786 second " + Arrays.toString(Q786.kthSmallestPrimeFraction(new int[] {1, 7}, 1)));
        System.out.println("786 third " + Arrays.toString(Q786.kthSmallestPrimeFraction(new int[] {1, 2, 3, 5}, 6)));
    }

    private static void show(String name, int[][] arrays) {
        MergeArrays.Run heap = MergeArrays.byHeap(arrays);
        MergeArrays.Run tournament = MergeArrays.byTournament(arrays);
        System.out.println(name + " in " + arrays.length + " arrays"
                + " out " + Arrays.toString(heap.merged())
                + " heap comparisons " + heap.comparisons() + " heap steps " + heap.heapSteps()
                + " tournament comparisons " + tournament.comparisons()
                + " same " + Arrays.equals(heap.merged(), tournament.merged()));
    }

    private static void thousand() {
        int arrays = 8;
        int each = 125;
        int[][] data = new int[arrays][each];
        Random random = new Random(2012);
        for (int[] array : data) {
            for (int i = 0; i < each; i++) {
                array[i] = random.nextInt(10000);
            }
            Arrays.sort(array);
        }
        MergeArrays.Run heap = MergeArrays.byHeap(data);
        MergeArrays.Run tournament = MergeArrays.byTournament(data);
        System.out.println("thousand heap comparisons " + heap.comparisons() + " heap steps " + heap.heapSteps()
                + " tournament comparisons " + tournament.comparisons()
                + " sorted " + Arrays.equals(heap.merged(), tournament.merged()));
    }
}
