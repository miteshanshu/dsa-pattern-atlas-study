package atlas.intervals;

/**
 * The year with the largest population, from birth and death years.
 *
 * <p>A person is alive from their birth year to the year before their death, so each person is a half-open interval
 * and the answer is the slot covered by the most intervals. The row's slot totals read that off in one pass over
 * closed slots, so the death year is dropped before the count, and the earliest year wins a tie, which is why the
 * scan takes the first maximum rather than the last.</p>
 */
public final class Q1854 {

    /** The earliest year with the largest population, given birth and death years. */
    public static int maximumPopulationYear(int[][] logs) {
        int[][] alive = new int[logs.length][];
        for (int i = 0; i < logs.length; i++) {
            alive[i] = new int[] {logs[i][0], logs[i][1] - 1};
        }
        int[] totals = OverlapDetection.slotTotals(alive, 1950, 2049);
        int bestYear = 1950;
        for (int i = 1; i < totals.length; i++) {
            if (totals[i] > totals[bestYear - 1950]) {
                bestYear = 1950 + i;
            }
        }
        return bestYear;
    }
}
