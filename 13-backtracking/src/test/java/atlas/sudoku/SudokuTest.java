package atlas.sudoku;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SudokuTest {
    static int[][] puzzle() {
        return new int[][] {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
    }

    @Test
    void thePuzzleIsSolvedByBothForms() {
        int[][] expected = SudokuOracle.solve(puzzle());
        Sudoku.Result flags = Sudoku.byConstraints(puzzle());
        Sudoku.Result scan = Sudoku.byScan(puzzle());
        assertNotNull(expected);
        assertEquals(SudokuOracle.text(expected), SudokuOracle.text(flags.grid()));
        assertEquals(SudokuOracle.text(expected), SudokuOracle.text(scan.grid()));
        assertTrue(Sudoku.isSolution(flags.grid()));
        assertTrue(Sudoku.isSolution(scan.grid()));
    }

    @Test
    void bothFormsMakeTheSameCalls() {
        Sudoku.Result flags = Sudoku.byConstraints(puzzle());
        Sudoku.Result scan = Sudoku.byScan(puzzle());
        assertEquals(4209, flags.calls());
        assertEquals(4209, scan.calls());
        assertEquals(51, flags.depth());
        assertEquals(51, scan.depth());
    }

    @Test
    void theFlagFormSpendsFewerSteps() {
        Sudoku.Result flags = Sudoku.byConstraints(puzzle());
        Sudoku.Result scan = Sudoku.byScan(puzzle());
        assertEquals(112956L, flags.work());
        assertEquals(334653L, scan.work());
        assertTrue(flags.work() < scan.work());
    }

    @Test
    void anEmptyGridIsSolved() {
        int[][] empty = new int[9][9];
        Sudoku.Result flags = Sudoku.byConstraints(empty);
        Sudoku.Result scan = Sudoku.byScan(empty);
        assertEquals(81, Sudoku.emptyCells(empty));
        assertTrue(Sudoku.isSolution(flags.grid()));
        assertTrue(Sudoku.isSolution(scan.grid()));
        assertEquals(81, flags.depth());
        assertEquals(flags.calls(), scan.calls());
    }

    @Test
    void aPuzzleWithNoSolutionAnswersNull() {
        int[][] broken = {
            {1, 2, 3, 4, 5, 6, 7, 8, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 9},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0}
        };
        assertNull(Sudoku.byConstraints(broken).grid());
        assertNull(Sudoku.byScan(broken).grid());
    }

    @Test
    void theCheckAndTheDrawing() {
        int[][] full = Sudoku.byConstraints(puzzle()).grid();
        assertTrue(Sudoku.isSolution(full));
        full[0][0] = full[0][1];
        assertFalse(Sudoku.isSolution(full));
        assertEquals(".", Sudoku.draw(new int[9][9]).get(0).substring(0, 1));
        assertEquals("534678912", Sudoku.draw(Sudoku.byConstraints(puzzle()).grid()).get(0));
        assertEquals(51, Sudoku.emptyCells(puzzle()));
        assertEquals(0, Sudoku.emptyCells(Sudoku.byConstraints(puzzle()).grid()));
    }

    @Test
    void limitsAndBadInput() {
        assertThrows(IllegalArgumentException.class, () -> Sudoku.byConstraints(null));
        assertThrows(IllegalArgumentException.class, () -> Sudoku.byConstraints(new int[8][8]));
        assertThrows(IllegalArgumentException.class, () -> Sudoku.byScan(new int[9][8]));
        int[][] tooBig = puzzle();
        tooBig[0][0] = 10;
        assertThrows(IllegalArgumentException.class, () -> Sudoku.byConstraints(tooBig));
        int[][] repeated = puzzle();
        repeated[0][0] = 3;
        assertThrows(IllegalArgumentException.class, () -> Sudoku.byConstraints(repeated));
        assertThrows(IllegalArgumentException.class, () -> Sudoku.byScan(repeated));
        assertFalse(Sudoku.isSolution(null));
        assertFalse(Sudoku.isSolution(new int[8][8]));
    }
}
