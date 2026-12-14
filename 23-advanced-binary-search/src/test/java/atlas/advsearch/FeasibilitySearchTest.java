package atlas.advsearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.function.IntPredicate;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against the boundaries it promises. */
class FeasibilitySearchTest {

    private static final IntPredicate SQUARE_AT_LEAST_TWENTY = x -> (long) x * x >= 20L;

    @Test
    void firstTrueFindsTheSmallestFeasibleValue() {
        assertEquals(5, FeasibilitySearch.firstTrue(0, 10, SQUARE_AT_LEAST_TWENTY));
        assertEquals(0, FeasibilitySearch.firstTrue(0, 10, x -> true));
        assertEquals(11, FeasibilitySearch.firstTrue(0, 10, x -> false));
        assertEquals(7, FeasibilitySearch.firstTrue(7, 7, x -> true));
        assertEquals(8, FeasibilitySearch.firstTrue(7, 7, x -> false));
    }

    @Test
    void lastTrueFindsTheLargestFeasibleValue() {
        assertEquals(4, FeasibilitySearch.lastTrue(0, 10, x -> (long) x * x <= 20L));
        assertEquals(10, FeasibilitySearch.lastTrue(0, 10, x -> true));
        assertEquals(-1, FeasibilitySearch.lastTrue(0, 10, x -> false));
        assertEquals(7, FeasibilitySearch.lastTrue(7, 7, x -> true));
        assertEquals(6, FeasibilitySearch.lastTrue(7, 7, x -> false));
    }

    @Test
    void theTwoDirectionsMeetAtOneBoundary() {
        for (int limit = 0; limit <= 11; limit++) {
            final int at = limit;
            IntPredicate below = x -> x < at;
            int last = FeasibilitySearch.lastTrue(0, 10, below);
            int first = FeasibilitySearch.firstTrue(0, 10, x -> x >= at);
            assertEquals(limit - 1, last);
            assertEquals(limit, first);
        }
    }

    @Test
    void theProbesStayWithinTheBoundAndTheBoundIsTight() {
        for (int width = 1; width <= 200; width++) {
            int low = -7;
            int high = low + width - 1;
            int bound = FeasibilitySearch.probesNeeded(low, high);
            for (int at = low; at <= high + 1; at++) {
                final int target = at;
                int[] probes = {0};
                FeasibilitySearch.firstTrue(low, high, x -> {
                    probes[0]++;
                    return x >= target;
                });
                org.junit.jupiter.api.Assertions.assertTrue(probes[0] <= bound, width + " at " + target);
            }
            int worst = 0;
            for (int at = low; at <= high + 1; at++) {
                final int target = at;
                int[] probes = {0};
                FeasibilitySearch.lastTrue(low, high, x -> {
                    probes[0]++;
                    return x < target;
                });
                worst = Math.max(worst, probes[0]);
            }
            org.junit.jupiter.api.Assertions.assertTrue(worst <= bound, "last " + width);
        }
        assertEquals(1, FeasibilitySearch.probesNeeded(1, 1));
        assertEquals(2, FeasibilitySearch.probesNeeded(1, 2));
        assertEquals(3, FeasibilitySearch.probesNeeded(1, 5));
        assertEquals(4, FeasibilitySearch.probesNeeded(1, 8));
        assertEquals(4, FeasibilitySearch.probesNeeded(0, 10));
        assertEquals(30, FeasibilitySearch.probesNeeded(1, 1_000_000_000));
    }
}
