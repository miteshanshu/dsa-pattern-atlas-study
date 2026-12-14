package atlas.load;

/**
 * Book allocation: spread a list of books over a fixed number of readers, each reader taking a
 * contiguous run, so that the heaviest reader carries as little as possible.
 */
public final class Loads {

    private Loads() {
    }

    /**
     * Groups needed when every group's total must stay at or below the limit, or -1 when a single
     * item is heavier than the limit and no grouping can help.
     */
    public static int containersNeeded(int[] items, long limit) {
        if (items == null || items.length == 0) {
            return 0;
        }
        if (limit < 0) {
            return -1;
        }
        int groups = 1;
        long current = 0;
        for (int weight : items) {
            if (weight > limit) {
                return -1;
            }
            if (current + weight > limit) {
                groups++;
                current = weight;
            } else {
                current += weight;
            }
        }
        return groups;
    }

    /** True when the items fit into no more than the groups allowed at this limit. */
    public static boolean feasible(int[] items, int containers, long limit) {
        int needed = containersNeeded(items, limit);
        return needed != -1 && needed <= containers;
    }

    /** The smallest feasible maximum load, or -1 when no allocation exists. */
    public static long minimiseMaximumLoad(int[] items, int containers) {
        if (items == null || items.length == 0 || containers < 1 || containers > items.length) {
            return -1;
        }
        long low = 0;
        long high = 0;
        for (int weight : items) {
            high += weight;
            if (weight > low) {
                low = weight;
            }
        }
        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(items, containers, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
