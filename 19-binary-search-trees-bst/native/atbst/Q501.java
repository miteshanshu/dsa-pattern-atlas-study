package atlas.atbst;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 501. Find Mode in Binary Search Tree, read as runs in the order. */
public final class Q501 {

    private static int best;
    private static int run;
    private static long previous;
    private static boolean seen;
    private static final List<Integer> MODES = new ArrayList<>();

    private Q501() {
    }

    /**
     * The values that appear most often.
     *
     * <p>Equal values sit next to each other in the order, so one remembered value is enough to
     * count a run and to keep the longest runs seen so far. The count is finished when the value
     * changes or the walk ends, which is why the last run is closed after the walk rather than
     * inside it.</p>
     */
    public static int[] findMode(BstNode root) {
        best = 0;
        run = 0;
        seen = false;
        previous = 0L;
        MODES.clear();
        walk(root);
        closeRun();
        int[] answer = new int[MODES.size()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = MODES.get(i);
        }
        return answer;
    }

    private static void walk(BstNode node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        if (seen && node.value == previous) {
            run++;
        } else {
            closeRun();
            run = 1;
        }
        previous = node.value;
        seen = true;
        walk(node.right);
    }

    private static void closeRun() {
        if (!seen) {
            return;
        }
        if (run > best) {
            best = run;
            MODES.clear();
            MODES.add((int) previous);
        } else if (run == best) {
            MODES.add((int) previous);
        }
    }
}
