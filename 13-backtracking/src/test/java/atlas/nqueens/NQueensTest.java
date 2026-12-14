package atlas.nqueens;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

/** Checks the ninth lesson of chapter 13: n queens, by scanning the placed queens and by tracking. */
class NQueensTest {
    @Test
    void theCountsOfTheSmallBoards() {
        int[] expected = {0, 1, 0, 0, 2, 10, 4, 40, 92};
        for (int n = 1; n <= 8; n++) {
            assertEquals(expected[n], NQueens.count(n), "n " + n);
            assertEquals(expected[n], NQueens.byChecks(n).solutions().size(), "checks n " + n);
            assertEquals(expected[n], NQueens.byTracking(n).solutions().size(), "tracking n " + n);
            assertEquals(expected[n], NQueensOracle.solutions(n).size(), "oracle n " + n);
        }
        assertEquals(352, NQueens.count(9));
        assertEquals(724, NQueens.count(10));
    }

    @Test
    void bothFormsWriteTheSameBoards() {
        for (int n = 1; n <= 8; n++) {
            List<String> checks = NQueensOracle.sortedText(NQueens.byChecks(n).solutions());
            List<String> tracking = NQueensOracle.sortedText(NQueens.byTracking(n).solutions());
            List<String> oracle = NQueensOracle.sortedText(NQueensOracle.solutions(n));
            assertEquals(oracle, checks, "n " + n);
            assertEquals(oracle, tracking, "n " + n);
        }
    }

    @Test
    void theSearchShapeIsTheSameInBothForms() {
        for (int n = 1; n <= 8; n++) {
            NQueens.Result checks = NQueens.byChecks(n);
            NQueens.Result tracking = NQueens.byTracking(n);
            if (n == 1 || n >= 4) {
                assertEquals(n, checks.depth(), "depth n " + n);
                assertEquals(n, tracking.depth(), "depth n " + n);
            } else {
                assertTrue(checks.depth() < n, "depth n " + n);
            }
            assertEquals(checks.calls(), tracking.calls(), "calls n " + n);
            assertTrue(tracking.work() > 0, "tracking work n " + n);
        }
        assertEquals(0, NQueens.byChecks(1).work());
        assertEquals(3, NQueens.byTracking(1).work());
        assertEquals(2, NQueens.byTracking(1).calls());
    }

    @Test
    void theFirstBoardAndTheEmptyOnes() {
        int[] first = NQueens.first(8);
        assertArrayEquals(new int[] {0, 4, 7, 5, 2, 6, 1, 3}, first);
        assertTrue(NQueens.isSolution(first));
        assertNull(NQueens.first(2));
        assertNull(NQueens.first(3));
        assertArrayEquals(new int[] {0}, NQueens.first(1));
    }

    @Test
    void aPlacementIsCheckedOnItsOwn() {
        assertTrue(NQueens.isSolution(new int[] {1, 3, 0, 2}));
        assertTrue(NQueens.isSolution(new int[] {2, 0, 3, 1}));
        assertFalse(NQueens.isSolution(new int[] {0, 1, 2, 3}));
        assertFalse(NQueens.isSolution(new int[] {0, 2, 1, 3}));
        assertFalse(NQueens.isSolution(new int[] {0, 0, 2, 3}));
        assertFalse(NQueens.isSolution(new int[] {0, 4, 1, 2}));
        assertFalse(NQueens.isSolution(new int[] {-1, 1, 2, 3}));
    }

    @Test
    void theBoardIsDrawnWithOneQueenPerRow() {
        List<String> board = NQueens.board(new int[] {1, 3, 0, 2});
        assertEquals(List.of(".Q..", "...Q", "Q...", "..Q."), board);
        assertEquals(4, NQueens.board(new int[] {0, 0, 0, 0}).size());
    }

    @Test
    void limitsAndBadInput() {
        assertThrows(IllegalArgumentException.class, () -> NQueens.byChecks(0));
        assertThrows(IllegalArgumentException.class, () -> NQueens.byTracking(13));
        assertThrows(IllegalArgumentException.class, () -> NQueens.count(-1));
        assertThrows(IllegalArgumentException.class, () -> NQueens.first(0));
        assertEquals(14200, NQueens.count(12));
    }
}
