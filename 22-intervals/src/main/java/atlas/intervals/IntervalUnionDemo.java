package atlas.intervals;

import java.util.List;
import java.util.Random;

/** Prints the cases the interval-union-length row's ledger records. */
public final class IntervalUnionDemo {

    private IntervalUnionDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        show("lesson", lesson);

        show("nested", new int[][] {{1, 10}, {2, 3}, {4, 5}});
        show("touching", new int[][] {{1, 3}, {3, 5}});
        show("apart", new int[][] {{1, 2}, {4, 5}});
        show("copies", new int[][] {{2, 4}, {2, 4}, {2, 4}});
        show("empty", new int[0][]);

        System.out.println("q2570 first " + render(Q2570.mergeArrays(new int[][] {{1, 2}, {2, 3}, {4, 5}},
                new int[][] {{1, 3}, {3, 4}, {4, 1}})));
        System.out.println("q2570 second " + render(Q2570.mergeArrays(new int[][] {{2, 4}, {3, 6}, {5, 5}},
                new int[][] {{1, 3}, {4, 3}})));
        System.out.println("q26 first " + removed(new int[] {1, 1, 2}));
        System.out.println("q26 second " + removed(new int[] {0, 0, 1, 1, 1, 2, 2, 3, 3, 4}));

        Random random = new Random(2210);
        int agree = 0;
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomIntervals(random);
            if (IntervalUnion.unionLength(cases) == IntervalUnion.unionLengthByPairing(cases)) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static String removed(int[] nums) {
        int kept = Q26.removeDuplicates(nums);
        StringBuilder out = new StringBuilder(kept + " [");
        for (int i = 0; i < kept; i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append(nums[i]);
        }
        return out.append(']').toString();
    }

    private static String render(int[][] pairs) {
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < pairs.length; i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append('[').append(pairs[i][0]).append(',').append(pairs[i][1]).append(']');
        }
        return out.append(']').toString();
    }

    private static void show(String name, int[][] intervals) {
        List<int[]> pieces = IntervalUnion.mergeUnion(intervals);
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < pieces.size(); i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append('[').append(pieces.get(i)[0]).append(',').append(pieces.get(i)[1]).append(']');
        }
        System.out.println(name + " pieces " + out.append(']')
                + " length " + IntervalUnion.unionLength(intervals)
                + " paired " + IntervalUnion.unionLengthByPairing(intervals)
                + " count " + IntervalUnion.pieceCount(intervals));
    }

    private static int[][] randomIntervals(Random random) {
        int count = random.nextInt(5);
        int[][] intervals = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            intervals[i] = new int[] {start, start + random.nextInt(4)};
        }
        return intervals;
    }
}
