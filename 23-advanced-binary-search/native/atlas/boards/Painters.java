package atlas.boards;

/**
 * Painter's partition: boards in a fixed order, each painter taking a contiguous run, so that the
 * busiest painter finishes as early as possible when one unit of board takes one unit of time.
 */
public final class Painters {

    private Painters() {
    }

    /**
     * Painters needed when every painter's run must stay at or below the limit, or -1 when a single
     * board is longer than the limit and no split can help.
     */
    public static int paintersNeeded(int[] boards, long limit) {
        if (boards == null || boards.length == 0) {
            return 0;
        }
        if (limit < 0) {
            return -1;
        }
        int painters = 1;
        long current = 0;
        for (int board : boards) {
            if (board > limit) {
                return -1;
            }
            if (current + board > limit) {
                painters++;
                current = board;
            } else {
                current += board;
            }
        }
        return painters;
    }

    /** True when the boards can be painted by no more than the painters allowed at this limit. */
    public static boolean feasible(int[] boards, int painters, long limit) {
        int needed = paintersNeeded(boards, limit);
        return needed != -1 && needed <= painters;
    }

    /** The smallest feasible finishing time, or -1 when no split exists. */
    public static long minimiseMaximumTime(int[] boards, int painters) {
        if (boards == null || boards.length == 0 || painters < 1 || painters > boards.length) {
            return -1;
        }
        long low = 0;
        long high = 0;
        for (int board : boards) {
            high += board;
            if (board > low) {
                low = board;
            }
        }
        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(boards, painters, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    /**
     * One split that reaches the limit, as the load of each painter in order, or null when the
     * limit cannot be reached at all.
     */
    public static long[] loadsAt(int[] boards, int painters, long limit) {
        int needed = paintersNeeded(boards, limit);
        if (needed == -1 || needed > painters) {
            return null;
        }
        long[] loads = new long[needed];
        int at = 0;
        long current = 0;
        for (int board : boards) {
            if (current + board > limit) {
                loads[at++] = current;
                current = board;
            } else {
                current += board;
            }
        }
        loads[at] = current;
        return loads;
    }
}
