package atlas.assign;

/**
 * 2861. Maximum Number of Alloys: the candidate is a number of alloys, and the
 * test costs every machine and takes the cheapest.
 */
public final class Q2861 {

    private Q2861() {
    }

    public static int maxNumberOfAlloys(int[][] comp, int[] held,
            int[] price, int budget) {
        long low = 0;
        long high = upperBound(comp, held, price, budget);
        while (low < high) {
            long middle = (low + high + 1) / 2;
            long bill = cheapest(comp, held, price, budget,
                    middle);
            if (bill <= budget) {
                low = middle;
            } else {
                high = middle - 1;
            }
        }
        return (int) low;
    }

    /** The cost of the cheapest machine for that many alloys, capped above. */
    private static long cheapest(int[][] comp, int[] held, int[] price,
            long budget, long alloys) {
        long best = Long.MAX_VALUE;
        for (int i = 0; i < comp.length; i++) {
            long total = 0;
            for (int j = 0; j < held.length; j++) {
                long need = alloys * comp[i][j] - held[j];
                if (need > 0) {
                    total += need * price[j];
                    if (total > budget) {
                        break;
                    }
                }
            }
            if (total < best) {
                best = total;
            }
        }
        return best;
    }

    /** No machine can beat its scarcest metal, so this bounds the answer. */
    private static long upperBound(int[][] comp, int[] held, int[] price,
            long budget) {
        long best = 0;
        for (int i = 0; i < comp.length; i++) {
            long room = Long.MAX_VALUE;
            for (int j = 0; j < held.length; j++) {
                long affordable = held[j] + budget / price[j];
                long alloys = affordable / comp[i][j];
                if (alloys < room) {
                    room = alloys;
                }
            }
            if (room > best) {
                best = room;
            }
        }
        return best;
    }
}
