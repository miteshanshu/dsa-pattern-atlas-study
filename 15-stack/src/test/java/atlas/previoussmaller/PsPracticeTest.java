package atlas.previoussmaller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PsPracticeTest {
    @Test
    void countSubmatricesOfficialExamples() {
        assertEquals(13, Q1504.numSubmat(new int[][] {{1, 0, 1}, {1, 1, 0}, {1, 1, 0}}));
        assertEquals(24, Q1504.numSubmat(new int[][] {{0, 1, 1, 0}, {0, 1, 1, 1}, {1, 1, 1, 0}}));
    }

    @Test
    void countSubmatricesMatchesTheDefinition() {
        Random random = new Random(1504);
        for (int t = 0; t < 150; t++) {
            int rows = 1 + random.nextInt(4);
            int cols = 1 + random.nextInt(4);
            int[][] mat = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    mat[i][j] = random.nextInt(2);
                }
            }
            assertEquals(PsOracle.numSubmat(mat), Q1504.numSubmat(mat));
        }
    }

    @Test
    void countSubmatricesOnASingleRowAndColumn() {
        assertEquals(6, Q1504.numSubmat(new int[][] {{1, 1, 1}}));
        assertEquals(0, Q1504.numSubmat(new int[][] {{0}}));
        assertEquals(6, Q1504.numSubmat(new int[][] {{1}, {1}, {1}}));
    }

    @Test
    void largestSubmatrixOfficialExamples() {
        assertEquals(4, Q1727.largestSubmatrix(new int[][] {{0, 0, 1}, {1, 1, 1}, {1, 0, 1}}));
        assertEquals(3, Q1727.largestSubmatrix(new int[][] {{1, 0, 1, 0, 1}}));
        assertEquals(2, Q1727.largestSubmatrix(new int[][] {{1, 1, 0}, {1, 0, 1}}));
    }

    @Test
    void largestSubmatrixMatchesTheDefinition() {
        Random random = new Random(1727);
        for (int t = 0; t < 150; t++) {
            int rows = 1 + random.nextInt(4);
            int cols = 1 + random.nextInt(4);
            int[][] matrix = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = random.nextInt(2);
                }
            }
            assertEquals(PsOracle.largestSubmatrix(matrix), Q1727.largestSubmatrix(matrix));
        }
    }

    @Test
    void largestSubmatrixOnAFullAndAnEmptyMatrix() {
        assertEquals(6, Q1727.largestSubmatrix(new int[][] {{1, 1, 1}, {1, 1, 1}}));
        assertEquals(0, Q1727.largestSubmatrix(new int[][] {{0, 0}, {0, 0}}));
        assertTrue(Q1727.largestSubmatrix(new int[][] {{1, 0}, {0, 1}}) >= 1);
    }
}
