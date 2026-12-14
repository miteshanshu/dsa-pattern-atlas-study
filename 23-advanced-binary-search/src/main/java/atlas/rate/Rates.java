package atlas.rate;

/**
 * Minimum feasible rate: a pile is eaten at a fixed number of units per hour, one pile at a time,
 * and the hours a rate needs are the ceilings of each pile over that rate.
 */
public final class Rates {

    private Rates() {
    }

    /** Hours needed to clear every pile at this rate, or -1 when the rate is not positive. */
    public static long hoursNeeded(int[] piles, long rate) {
        if (piles == null || piles.length == 0) {
            return 0;
        }
        if (rate < 1) {
            return -1;
        }
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + rate - 1) / rate;
        }
        return hours;
    }

    /** The hours each pile takes at this rate, in order, or null when the rate is not positive. */
    public static long[] hoursEach(int[] piles, long rate) {
        if (piles == null || rate < 1) {
            return null;
        }
        long[] hours = new long[piles.length];
        for (int i = 0; i < piles.length; i++) {
            hours[i] = (piles[i] + rate - 1) / rate;
        }
        return hours;
    }

    /** True when the piles can be cleared within the hours allowed at this rate. */
    public static boolean feasible(int[] piles, long hours, long rate) {
        long needed = hoursNeeded(piles, rate);
        return needed != -1 && needed <= hours;
    }

    /** The smallest rate that clears every pile in time, or -1 when no rate can. */
    public static long minimiseRate(int[] piles, long hours) {
        if (piles == null || piles.length == 0 || hours < piles.length) {
            return -1;
        }
        long low = 1;
        long high = 0;
        for (int pile : piles) {
            if (pile > high) {
                high = pile;
            }
        }
        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(piles, hours, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
