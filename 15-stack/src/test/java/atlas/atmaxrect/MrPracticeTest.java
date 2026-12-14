package atlas.atmaxrect;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MrPracticeTest {
    @Test
    void borderedSquareOfficialExamples() {
        assertEquals(9, Q1139.largest1BorderedSquare(new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}}));
        assertEquals(1, Q1139.largest1BorderedSquare(new int[][] {{1, 1, 0, 0}}));
    }

    @Test
    void borderedSquareMatchesEverySquare() {
        Random random = new Random(1139);
        for (int t = 0; t < 150; t++) {
            int rows = 1 + random.nextInt(4);
            int cols = 1 + random.nextInt(4);
            int[][] grid = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    grid[i][j] = random.nextInt(2);
                }
            }
            assertEquals(MaxRectOracle.largestBorderedSquare(grid), Q1139.largest1BorderedSquare(grid));
        }
    }

    @Test
    void borderedSquareOnAnEmptyBorder() {
        assertEquals(0, Q1139.largest1BorderedSquare(new int[][] {{0, 0}, {0, 0}}));
        assertEquals(4, Q1139.largest1BorderedSquare(new int[][] {{1, 1}, {1, 1}}));
    }

    @Test
    void magicSquareOfficialExamples() {
        assertEquals(3, Q1895.largestMagicSquare(new int[][] {{7, 1, 4, 5, 6}, {2, 5, 1, 6, 4}, {1, 5, 4, 3, 2}, {1, 2, 7, 3, 4}}));
        assertEquals(2, Q1895.largestMagicSquare(new int[][] {{5, 1, 3, 1}, {9, 3, 3, 1}, {1, 3, 3, 8}}));
    }

    @Test
    void magicSquareMatchesEverySquare() {
        Random random = new Random(1895);
        for (int t = 0; t < 120; t++) {
            int rows = 1 + random.nextInt(4);
            int cols = 1 + random.nextInt(4);
            int[][] grid = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    grid[i][j] = random.nextInt(5);
                }
            }
            assertEquals(MaxRectOracle.largestMagicSquare(grid), Q1895.largestMagicSquare(grid));
        }
    }

    @Test
    void magicSquareOnOneCell() {
        assertEquals(1, Q1895.largestMagicSquare(new int[][] {{5}}));
        assertEquals(1, Q1895.largestMagicSquare(new int[][] {{1, 2}, {3, 4}}));
    }

    @Test
    void magicSquareFindsTwoByTwo() {
        assertEquals(2, Q1895.largestMagicSquare(new int[][] {{2, 2}, {2, 2}}));
        assertEquals(3, Q1895.largestMagicSquare(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}));
    }
}
