package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1665. Minimum Initial Energy to Finish Tasks. */
public final class Q1665 {

    private Q1665() {
    }

    /**
     * Returns the least energy needed before the first task.
     *
     * @param tasks pairs of the energy a task spends and the energy needed to start it
     * @return the least starting energy that finishes every task
     */
    public static int minimumEffort(int[][] tasks) {
        int[][] byGap = tasks.clone();
        Arrays.sort(byGap, (one, other) -> Integer.compare(
                other[1] - other[0], one[1] - one[0]));
        long spent = 0;
        long needed = 0;
        for (int[] task : byGap) {
            needed = Math.max(needed, spent + task[1]);
            spent += task[0];
        }
        return (int) needed;
    }
}
