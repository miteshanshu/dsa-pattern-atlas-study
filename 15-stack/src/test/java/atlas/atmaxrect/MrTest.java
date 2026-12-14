package atlas.atmaxrect;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MrTest {
    private static final int[][] LESSON = {{1, 0, 1, 1}, {1, 1, 1, 1}, {0, 1, 1, 1}};

    @Test
    void bruteAndStackAgreeOnLesson() {
        assertEquals(6, MaximalRectangle.stack(LESSON).largest());
        assertEquals(MaximalRectangle.brute(LESSON).largest(), MaximalRectangle.stack(LESSON).largest());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(37, MaximalRectangle.brute(LESSON).reads());
        MaxRectResult stack = MaximalRectangle.stack(LESSON);
        assertEquals(15, stack.reads());
        assertEquals(12, stack.pushes());
        assertEquals(12, stack.pops());
        assertEquals(0, stack.waiting());
        assertEquals(3, stack.rows());
    }

    @Test
    void rowHeightsGiveTheAreas() {
        assertEquals(2, MaximalRectangle.histogram(new int[] {1, 0, 1, 1}).largest());
        assertEquals(4, MaximalRectangle.histogram(new int[] {2, 1, 2, 2}).largest());
        assertEquals(6, MaximalRectangle.histogram(new int[] {0, 2, 3, 3}).largest());
    }

    @Test
    void allOnesGrowsEveryRow() {
        MaxRectResult stack = MaximalRectangle.stack(new int[][] {{1, 1, 1}, {1, 1, 1}});
        assertEquals(6, stack.largest());
        assertEquals(6, stack.pushes());
        assertEquals(6, stack.pops());
    }

    @Test
    void oneZeroSplitsTheRun() {
        assertEquals(3, MaximalRectangle.stack(new int[][] {{1, 1, 1}, {1, 0, 1}}).largest());
        assertEquals(2, MaximalRectangle.stack(new int[][] {{1, 0, 1}, {1, 0, 1}}).largest());
    }

    @Test
    void largestMatchesEveryRectangle() {
        Random random = new Random(1512);
        for (int t = 0; t < 200; t++) {
            int rows = 1 + random.nextInt(4);
            int cols = 1 + random.nextInt(4);
            int[][] matrix = new int[rows][cols];
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = random.nextInt(2);
                }
            }
            long expected = MaxRectOracle.largest(matrix);
            assertEquals(expected, MaximalRectangle.stack(matrix).largest());
            assertEquals(expected, MaximalRectangle.brute(matrix).largest());
        }
    }

    @Test
    void singleRowAndSingleColumn() {
        assertEquals(2, MaximalRectangle.stack(new int[][] {{1, 1, 0, 1}}).largest());
        assertEquals(3, MaximalRectangle.stack(new int[][] {{1}, {1}, {1}}).largest());
        assertEquals(0, MaximalRectangle.stack(new int[][] {{0, 0}, {0, 0}}).largest());
    }
}
