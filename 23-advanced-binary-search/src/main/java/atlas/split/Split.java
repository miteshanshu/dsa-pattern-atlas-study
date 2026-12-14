package atlas.split;

/**
 * Smallest largest sum: the array is cut into contiguous pieces in its given order, and a candidate
 * limit is tested by filling each piece as far as that limit allows.
 */
public final class Split {

    private Split() {
    }

    /** Pieces needed so that no piece sums past this limit, or -1 when an element cannot fit. */
    public static int piecesNeeded(int[] nums, long limit) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (limit < 0) {
            return -1;
        }
        int pieces = 1;
        long load = 0;
        for (int value : nums) {
            if (value > limit) {
                return -1;
            }
            if (load + value > limit) {
                pieces++;
                load = value;
            } else {
                load += value;
            }
        }
        return pieces;
    }

    /** The sum each piece carries at this limit, in order, or null when an element cannot fit. */
    public static long[] loadsEach(int[] nums, long limit) {
        if (nums == null || nums.length == 0 || limit < 0) {
            return null;
        }
        int pieces = piecesNeeded(nums, limit);
        if (pieces == -1) {
            return null;
        }
        long[] loads = new long[pieces];
        int piece = 0;
        for (int value : nums) {
            if (loads[piece] + value > limit) {
                piece++;
            }
            loads[piece] += value;
        }
        return loads;
    }

    /** True when the array can be cut into at most this many pieces without passing the limit. */
    public static boolean feasible(int[] nums, int pieces, long limit) {
        int needed = piecesNeeded(nums, limit);
        return needed != -1 && needed <= pieces;
    }

    /** The smallest largest sum any cut into this many pieces can have, or -1 when no cut can. */
    public static long minimiseLargestSum(int[] nums, int pieces) {
        if (nums == null || nums.length == 0 || pieces < 1 || pieces > nums.length) {
            return -1;
        }
        long low = 0;
        long high = 0;
        for (int value : nums) {
            if (value > low) {
                low = value;
            }
            high += value;
        }
        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(nums, pieces, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
