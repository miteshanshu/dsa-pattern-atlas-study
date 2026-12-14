package atlas.athp;

import java.util.Arrays;
import java.util.Random;

/** Runs the merge readings and prints what each counted. */
public final class MergeDemo {

    private MergeDemo() {
    }

    public static void main(String[] args) {
        show("three lists", new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}});
        show("one list", new int[][] {{1, 2, 3}});
        show("with empties", new int[][] {{}, {2, 3}, {}, {1, 4}});
        show("duplicates", new int[][] {{1, 1, 3}, {1, 2, 2}});
        show("nothing", new int[][] {{}, {}});
        thousand();
        System.out.println("21 first " + Arrays.toString(Q21.toArray(
                Q21.mergeTwoLists(Q21.of(1, 2, 4), Q21.of(1, 3, 4)))));
        System.out.println("21 second " + Arrays.toString(Q21.toArray(Q21.mergeTwoLists(Q21.of(), Q21.of()))));
        System.out.println("21 third " + Arrays.toString(Q21.toArray(Q21.mergeTwoLists(Q21.of(), Q21.of(0)))));
        System.out.println("313 first " + Q313.nthSuperUglyNumber(12, new int[] {2, 7, 13, 19}));
        System.out.println("313 second " + Q313.nthSuperUglyNumber(1, new int[] {2, 3, 5}));
    }

    private static void show(String name, int[][] lists) {
        MergeK.Run run = MergeK.merge(lists);
        System.out.println(name + " in " + lists.length + " lists"
                + " out " + Arrays.toString(run.merged())
                + " comparisons " + run.comparisons() + " heap steps " + run.heapSteps());
    }

    private static void thousand() {
        int lists = 8;
        int each = 125;
        int[][] data = new int[lists][each];
        Random random = new Random(2011);
        for (int[] list : data) {
            for (int i = 0; i < each; i++) {
                list[i] = random.nextInt(10000);
            }
            Arrays.sort(list);
        }
        MergeK.Run run = MergeK.merge(data);
        int[] byPairs = data[0];
        int comparisonsByPairs = 0;
        for (int i = 1; i < lists; i++) {
            comparisonsByPairs += byPairs.length + data[i].length;
            byPairs = MergeK.mergeTwo(byPairs, data[i]);
        }
        System.out.println("thousand comparisons " + run.comparisons() + " heap steps " + run.heapSteps()
                + " pairs " + comparisonsByPairs + " sorted " + Arrays.equals(byPairs, run.merged()));
    }
}
