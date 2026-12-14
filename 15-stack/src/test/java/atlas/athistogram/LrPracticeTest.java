package atlas.athistogram;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LrPracticeTest {
    @Test
    void countSquaresOfficialExamples() {
        assertEquals(15, Q1277.countSquares(new int[][] {{0, 1, 1, 1}, {1, 1, 1, 1}, {0, 1, 1, 1}}));
        assertEquals(7, Q1277.countSquares(new int[][] {{1, 0, 1}, {1, 1, 0}, {1, 1, 0}}));
    }

    @Test
    void countSquaresMatchesEverySquare() {
        Random random = new Random(1277);
        for (int t = 0; t < 150; t++) {
            int rows = 1 + random.nextInt(4);
            int cols = 1 + random.nextInt(4);
            int[][] matrix = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = random.nextInt(2);
                }
            }
            assertEquals(RectOracle.countSquares(matrix), Q1277.countSquares(matrix));
        }
    }

    @Test
    void countSquaresOnOneRowAndColumn() {
        assertEquals(3, Q1277.countSquares(new int[][] {{1, 1, 1}}));
        assertEquals(0, Q1277.countSquares(new int[][] {{0}}));
        assertEquals(3, Q1277.countSquares(new int[][] {{1}, {1}, {1}}));
    }

    @Test
    void largestPlusSignOfficialExamples() {
        assertEquals(2, Q764.orderOfLargestPlusSign(5, new int[][] {{4, 2}}));
        assertEquals(0, Q764.orderOfLargestPlusSign(1, new int[][] {{0, 0}}));
    }

    @Test
    void largestPlusSignMatchesEveryCentre() {
        Random random = new Random(764);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(5);
            int mineCount = Math.min(1 + random.nextInt(3), n * n);
            java.util.Set<Integer> used = new java.util.HashSet<>();
            int[][] mines = new int[mineCount][2];
            for (int i = 0; i < mineCount; i++) {
                int cell;
                do {
                    cell = random.nextInt(n * n);
                } while (!used.add(cell));
                mines[i][0] = cell / n;
                mines[i][1] = cell % n;
            }
            assertEquals(RectOracle.orderOfLargestPlusSign(n, mines), Q764.orderOfLargestPlusSign(n, mines));
        }
    }

    @Test
    void largestPlusSignOnAnEmptyGrid() {
        assertEquals(2, Q764.orderOfLargestPlusSign(3, new int[][] {{0, 0}}));
    }
}
