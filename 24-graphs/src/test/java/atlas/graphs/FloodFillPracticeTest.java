package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FloodFillPracticeTest {
    @Test
    void surroundedRegionsCapturesTheOfficialFirstBoard() {
        char[][] board = new char[][] {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}};
        Q130.solve(board);
        assertArrayEquals(new char[][] {
            {'X', 'X', 'X', 'X'},
            {'X', 'X', 'X', 'X'},
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'X', 'X'}}, board);
    }

    @Test
    void surroundedRegionsLeavesTheOfficialSecondBoardAlone() {
        char[][] board = new char[][] {{'X'}};
        Q130.solve(board);
        assertArrayEquals(new char[][] {{'X'}}, board);
    }

    @Test
    void surroundedRegionsKeepsARegionThatTouchesTheEdge() {
        char[][] board = new char[][] {
            {'O', 'X', 'X'},
            {'X', 'O', 'X'},
            {'X', 'X', 'O'}};
        Q130.solve(board);
        assertArrayEquals(new char[][] {
            {'O', 'X', 'X'},
            {'X', 'X', 'X'},
            {'X', 'X', 'O'}}, board);
    }

    @Test
    void surroundedRegionsRefusesAMissingBoard() {
        assertThrows(IllegalArgumentException.class, () -> Q130.solve(null));
        assertThrows(IllegalArgumentException.class, () -> Q130.solve(new char[][] {}));
    }

    @Test
    void enclavesCountsThreeForTheOfficialFirstGrid() {
        assertEquals(3, Q1020.numEnclaves(new int[][] {
            {0, 0, 0, 0},
            {1, 0, 1, 0},
            {0, 1, 1, 0},
            {0, 0, 0, 0}}));
    }

    @Test
    void enclavesCountsNoneForTheOfficialSecondGrid() {
        assertEquals(0, Q1020.numEnclaves(new int[][] {
            {0, 1, 1, 0},
            {0, 0, 1, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 0}}));
    }

    @Test
    void enclavesCountsALoneCentreCellAndNoneForABorderCell() {
        assertEquals(1, Q1020.numEnclaves(new int[][] {
            {0, 0, 0},
            {0, 1, 0},
            {0, 0, 0}}));
        assertEquals(0, Q1020.numEnclaves(new int[][] {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 1}}));
    }

    @Test
    void enclavesRefusesAMissingOrRaggedGrid() {
        assertThrows(IllegalArgumentException.class, () -> Q1020.numEnclaves(null));
        assertThrows(IllegalArgumentException.class, () -> Q1020.numEnclaves(new int[][] {}));
        assertThrows(IllegalArgumentException.class,
                () -> Q1020.numEnclaves(new int[][] {{1, 0}, {1}}));
    }
}
