package atlas.real;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RealAnswerSearchTest {

    @Test
    void rowExampleNeedsNineStationsForHalfUnitGaps() {
        int[] stations = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        assertEquals(0.5, RealAnswerSearch.minMaxGap(stations, 9), 1e-9);
    }

    @Test
    void oneStationHalvesTheOnlyGap() {
        assertEquals(2.0, RealAnswerSearch.minMaxGap(new int[] {0, 4}, 1), 1e-9);
    }

    @Test
    void noBudgetLeavesTheLargestExistingGap() {
        assertEquals(7.0, RealAnswerSearch.minMaxGap(new int[] {0, 3, 10}, 0), 1e-9);
    }

    @Test
    void fiveStationsSplitAUnitGapIntoSixParts() {
        assertEquals(1.0 / 6.0, RealAnswerSearch.minMaxGap(new int[] {0, 1}, 5), 1e-9);
    }

    @Test
    void theAnswerIsAlwaysFeasibleAndNeverBelowTheTightestCase() {
        int[] stations = {0, 7, 19, 20, 31};
        double gap = RealAnswerSearch.minMaxGap(stations, 3);
        assertTrue(RealAnswerSearch.stationsNeeded(stations, gap) <= 3);
        assertTrue(gap > 0.0);
    }

    @Test
    void refusesInputsThatBreakThePremise() {
        assertThrows(IllegalArgumentException.class, () -> RealAnswerSearch.minMaxGap(null, 1));
        assertThrows(IllegalArgumentException.class, () -> RealAnswerSearch.minMaxGap(new int[] {5}, 1));
        assertThrows(IllegalArgumentException.class, () -> RealAnswerSearch.minMaxGap(new int[] {0, 1}, -1));
        assertThrows(IllegalArgumentException.class, () -> RealAnswerSearch.minMaxGap(new int[] {3, 1}, 1));
    }
}
