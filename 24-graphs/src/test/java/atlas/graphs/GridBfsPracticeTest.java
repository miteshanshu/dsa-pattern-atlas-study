package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GridBfsPracticeTest {

    @Test
    void q1091FirstOfficialExampleAnswersTwo() {
        assertEquals(2, Q1091.shortestPathBinaryMatrix(new int[][] {{0, 1}, {1, 0}}));
    }

    @Test
    void q1091SecondOfficialExampleAnswersFour() {
        assertEquals(4, Q1091.shortestPathBinaryMatrix(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
    }

    @Test
    void q1091ThirdOfficialExampleAnswersMinusOne() {
        assertEquals(-1, Q1091.shortestPathBinaryMatrix(new int[][] {{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}));
    }

    @Test
    void q1091SingleCell() {
        assertEquals(1, Q1091.shortestPathBinaryMatrix(new int[][] {{0}}));
        assertEquals(-1, Q1091.shortestPathBinaryMatrix(new int[][] {{1}}));
    }

    @Test
    void q909FirstOfficialExampleAnswersFour() {
        int[][] board = {
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 35, -1, -1, 13, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 15, -1, -1, -1, -1}};
        assertEquals(4, Q909.snakesAndLadders(board));
    }

    @Test
    void q909SecondOfficialExampleAnswersOne() {
        assertEquals(1, Q909.snakesAndLadders(new int[][] {{-1, -1}, {-1, 3}}));
    }

    @Test
    void q909BoardWithoutJumpsNeedsTheDiceOnly() {
        assertEquals(1, Q909.snakesAndLadders(new int[][] {{-1, -1}, {-1, -1}}));
        assertEquals(2, Q909.snakesAndLadders(new int[][] {{-1, -1, -1}, {-1, -1, -1}, {-1, -1, -1}}));
    }

    @Test
    void q909RefusesAnEmptyOrRectangularBoard() {
        assertThrows(IllegalArgumentException.class, () -> Q909.snakesAndLadders(null));
        assertThrows(IllegalArgumentException.class, () -> Q909.snakesAndLadders(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> Q909.snakesAndLadders(new int[][] {{-1, -1}, {-1}}));
    }
}
