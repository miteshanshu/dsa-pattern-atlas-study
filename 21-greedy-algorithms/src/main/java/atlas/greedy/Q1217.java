package atlas.greedy;

/**
 * Moves every chip to one position at the least cost, where a move of two costs nothing and a move of one
 * costs one.
 *
 * <p>Moving a chip by two is free, so a chip only ever pays for the parity of the distance it travels: chips
 * on one parity gather for nothing among themselves, and gathering both parities on one position costs the
 * count of the smaller parity. The reading is therefore two counts and a minimum.</p>
 */
public final class Q1217 {

    private Q1217() {
    }

    /** The least cost to gather every chip on one position. */
    public static int minCostToMoveChips(int[] position) {
        int odd = 0;
        int even = 0;
        for (int at : position) {
            if (at % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        return Math.min(odd, even);
    }

    /** The least cost by trying every position as the meeting point, for small rows only. */
    public static int brute(int[] position) {
        int best = Integer.MAX_VALUE;
        for (int target : position) {
            int cost = 0;
            for (int at : position) {
                if ((at - target) % 2 != 0) {
                    cost++;
                }
            }
            if (cost < best) {
                best = cost;
            }
        }
        return best;
    }
}
