package atlas.greedy;

import java.util.Arrays;

/**
 * Chooses the most activities that do not overlap, and the most profit when every activity carries a
 * weight.
 *
 * <p>Two readings answer it. The first sorts the activities by the time they end and takes each one
 * whose start is at or after the end of the last taken, which is one pass and is the greedy reading.
 * The second sorts by the same key but keeps a table of the best total up to every end, which is
 * what the weighted version needs: the greedy count is still right for the count, but with weights
 * the activity that ends first is not always the one worth taking.</p>
 */
public final class ActivityPick {

    private ActivityPick() {
    }

    /** The chosen count or total together with what the reading counted. */
    public static final class Run {

        private final int value;
        private final int steps;
        private final int taken;

        Run(int value, int steps, int taken) {
            this.value = value;
            this.steps = steps;
            this.taken = taken;
        }

        /** How many activities were taken, or the best total when the reading is weighted. */
        public int value() {
            return value;
        }

        /** How many activities the reading looked at. */
        public int steps() {
            return steps;
        }

        /** How many activities were taken. */
        public int taken() {
            return taken;
        }
    }

    /** Sorts by the end and takes every activity that starts after the last one ended. */
    public static Run byEnd(int[][] activities) {
        int[][] byFinish = activities.clone();
        Arrays.sort(byFinish, (one, other) -> Integer.compare(one[1], other[1]));
        int lastEnd = Integer.MIN_VALUE;
        int taken = 0;
        int steps = 0;
        for (int[] activity : byFinish) {
            steps++;
            if (activity[0] >= lastEnd) {
                taken++;
                lastEnd = activity[1];
            }
        }
        return new Run(taken, steps, taken);
    }

    /** Sorts by the end and keeps the best total up to every end. */
    public static Run byTable(int[][] activities, int[] weights) {
        int n = activities.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(activities[one][1], activities[other][1]));
        int[] best = new int[n];
        int steps = 0;
        for (int place = 0; place < n; place++) {
            int index = order[place];
            int previous = -1;
            for (int back = place - 1; back >= 0; back--) {
                steps++;
                if (activities[order[back]][1] <= activities[index][0]) {
                    previous = back;
                    break;
                }
            }
            int withIt = weights[index] + (previous < 0 ? 0 : best[previous]);
            best[place] = place == 0 ? withIt : Math.max(best[place - 1], withIt);
        }
        int total = n == 0 ? 0 : best[n - 1];
        int count = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int place = 0; place < n; place++) {
            if (activities[order[place]][0] >= lastEnd) {
                count++;
                lastEnd = activities[order[place]][1];
            }
        }
        return new Run(total, steps, count);
    }
}
