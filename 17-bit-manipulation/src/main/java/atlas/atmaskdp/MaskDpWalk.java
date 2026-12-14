package atlas.atmaskdp;

/** One table indexed by the set of items already used, filled by adding one item at a time. */
public final class MaskDpWalk {

    private static final long UNREACHED = Long.MAX_VALUE / 4;

    private MaskDpWalk() {
    }

    /** The cheapest way to give every row its own column: the mask says which columns are taken. */
    public static MaskDpStats assign(int[][] cost) {
        int size = requireSquare(cost);
        long[] best = new long[1 << size];
        java.util.Arrays.fill(best, UNREACHED);
        best[0] = 0;
        int transitions = 0;
        for (int mask = 0; mask < best.length; mask++) {
            if (best[mask] == UNREACHED) {
                continue;
            }
            int row = Integer.bitCount(mask);
            if (row == size) {
                continue;
            }
            for (int column = 0; column < size; column++) {
                if ((mask & (1 << column)) != 0) {
                    continue;
                }
                transitions++;
                long candidate = best[mask] + cost[row][column];
                int next = mask | (1 << column);
                if (candidate < best[next]) {
                    best[next] = candidate;
                }
            }
        }
        int filled = 0;
        for (long value : best) {
            if (value != UNREACHED) {
                filled++;
            }
        }
        return new MaskDpStats(filled, transitions, best[best.length - 1]);
    }

    /** Whether the values split into the requested number of equal groups: the mask says which are placed. */
    public static boolean canPartition(int[] values, int groups) {
        require(values, groups);
        int total = 0;
        for (int value : values) {
            total += value;
        }
        if (total % groups != 0) {
            return false;
        }
        int target = total / groups;
        int size = values.length;
        int[] reachable = new int[1 << size];
        java.util.Arrays.fill(reachable, -1);
        reachable[0] = 0;
        for (int mask = 0; mask < reachable.length; mask++) {
            if (reachable[mask] < 0) {
                continue;
            }
            for (int item = 0; item < size; item++) {
                if ((mask & (1 << item)) != 0) {
                    continue;
                }
                int running = reachable[mask] + values[item];
                if (running > target) {
                    continue;
                }
                int next = mask | (1 << item);
                if (running == target) {
                    running = 0;
                }
                if (reachable[next] < running) {
                    reachable[next] = running;
                }
            }
        }
        return reachable[reachable.length - 1] == 0;
    }

    private static int requireSquare(int[][] cost) {
        int size = cost.length;
        if (size == 0) {
            throw new IllegalArgumentException("no rows");
        }
        for (int[] row : cost) {
            if (row == null || row.length != size) {
                throw new IllegalArgumentException("not square");
            }
        }
        if (size > 20) {
            throw new IllegalArgumentException("too many rows " + size);
        }
        return size;
    }

    private static void require(int[] values, int groups) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("no values");
        }
        if (groups < 1 || groups > values.length) {
            throw new IllegalArgumentException("bad group count " + groups);
        }
        if (values.length > 20) {
            throw new IllegalArgumentException("too many values " + values.length);
        }
    }
}
