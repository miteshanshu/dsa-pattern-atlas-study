package atlas.greedy;

/**
 * Answers whether the end of an array of jump lengths can be reached, by tracking the furthest reachable index.
 *
 * <p>From an index the reading may move to any index up to that index plus its jump length, so the set
 * of reachable indexes is always a stretch that begins at the first index. That is the whole reason one
 * number is enough: keep the furthest index reachable so far, walk the array from the front, and stop as
 * soon as the walk passes it.</p>
 *
 * <p>The same walk answers a second question, how far the reading can get, and the window reading in the
 * practice shows what happens when the reachable set is no longer a stretch: a smallest jump length makes
 * some indexes unreachable even though the ones beyond them are not.</p>
 */
public final class JumpGame {

    private JumpGame() {
    }

    /** Whether the end was reached, the furthest index reached, and how many indexes the walk looked at. */
    public static final class Run {

        private final boolean reached;
        private final int reach;
        private final int steps;

        Run(boolean reached, int reach, int steps) {
            this.reached = reached;
            this.reach = reach;
            this.steps = steps;
        }

        /** Whether the last index can be reached. */
        public boolean reached() {
            return reached;
        }

        /** The furthest index reachable when the walk stopped. */
        public int reach() {
            return reach;
        }

        /** How many indexes the walk looked at, counting the one it was stuck on. */
        public int steps() {
            return steps;
        }
    }

    /** Walks the array once, keeping the furthest index reachable and stopping when the walk passes it. */
    public static Run canReach(int[] jumps) {
        if (jumps.length <= 1) {
            return new Run(true, 0, 0);
        }
        int last = jumps.length - 1;
        int reach = 0;
        int steps = 0;
        for (int at = 0; at < jumps.length; at++) {
            if (at > reach) {
                return new Run(false, reach, steps);
            }
            steps++;
            int landing = at + jumps[at];
            if (landing > reach) {
                reach = landing;
            }
            if (reach >= last) {
                return new Run(true, reach, steps);
            }
        }
        return new Run(reach >= last, reach, steps);
    }

    /** The furthest index reachable from the first, which may be past the end of the array. */
    public static int furthestReach(int[] jumps) {
        int reach = 0;
        for (int at = 0; at <= reach && at < jumps.length; at++) {
            int landing = at + jumps[at];
            if (landing > reach) {
                reach = landing;
            }
        }
        return reach;
    }

    /** Marks every index reachable from the first by any sequence of jumps, for small inputs. */
    public static boolean brute(int[] jumps) {
        int size = jumps.length;
        if (size <= 1) {
            return true;
        }
        boolean[] seen = new boolean[size];
        seen[0] = true;
        for (int at = 0; at < size; at++) {
            if (!seen[at]) {
                continue;
            }
            int limit = Math.min(size - 1, at + jumps[at]);
            for (int to = at; to <= limit; to++) {
                seen[to] = true;
            }
        }
        return seen[size - 1];
    }
}
