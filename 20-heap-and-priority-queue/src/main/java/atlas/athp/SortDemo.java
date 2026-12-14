package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the sort on the arrays the lesson uses and prints what it counted. */
public final class SortDemo {

    private SortDemo() {
    }

    public static void main(String[] args) {
        show("descending", 80, 70, 60, 50, 40, 30, 20);
        show("mixed", 50, 30, 70, 20, 40, 60, 80);
        show("ascending", 20, 30, 40, 50, 60, 70, 80);
        show("duplicates", 4, 4, 2, 2, 2, 9);
        show("single", 7);
        show("empty");
        thousand();
        System.out.println("1636 first " + Arrays.toString(Q1636.frequencySort(new int[] {1, 1, 2, 2, 2, 3})));
        System.out.println("1636 second " + Arrays.toString(Q1636.frequencySort(new int[] {2, 3, 1, 3, 2})));
        System.out.println("1636 third " + Arrays.toString(
                Q1636.frequencySort(new int[] {-1, 1, -6, 4, 5, -6, 1, 4, 1})));
        System.out.println("692 first " + Q692.topKFrequent(new String[] {"i", "love", "leetcode", "i", "love", "coding"}, 2));
        System.out.println("692 second " + Q692.topKFrequent(
                new String[] {"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4));
    }

    private static void show(String name, int... values) {
        HeapSort sort = HeapSort.of(values).sort();
        System.out.println(name + " in " + Arrays.toString(values)
                + " out " + Arrays.toString(sort.toArray())
                + " build " + sort.buildComparisons() + "/" + sort.buildSwaps()
                + " take " + sort.extractionComparisons() + "/" + sort.extractionSwaps()
                + " total " + sort.comparisons() + "/" + sort.swaps()
                + " sorted " + sort.isSorted());
    }

    private static void thousand() {
        int[] values = new int[1000];
        Random random = new Random(2006);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        HeapSort sort = HeapSort.of(values).sort();
        double bound = 2.0 * values.length * (Math.log(values.length) / Math.log(2));
        System.out.println("thousand build " + sort.buildComparisons() + "/" + sort.buildSwaps()
                + " take " + sort.extractionComparisons() + "/" + sort.extractionSwaps()
                + " total " + sort.comparisons() + "/" + sort.swaps()
                + " sorted " + sort.isSorted()
                + " twiceNlogN " + (int) bound);
    }
}
