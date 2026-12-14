package atlas.mergetwo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MergePracticeTest {
    @Test
    @DisplayName("1019 turns 2, 1, 5 into 5, 5, 0")
    void nextGreaterFirstExample() {
        assertArrayEquals(new int[]{5, 5, 0}, NextGreater1019.nextLarger(new int[]{2, 1, 5}));
    }

    @Test
    @DisplayName("1019 turns 2, 7, 4, 3, 5 into 7, 0, 5, 5, 0")
    void nextGreaterSecondExample() {
        assertArrayEquals(new int[]{7, 0, 5, 5, 0}, NextGreater1019.nextLarger(new int[]{2, 7, 4, 3, 5}));
    }

    @Test
    @DisplayName("1019 leaves a single node at zero and a descending chain all zero")
    void nextGreaterEdges() {
        assertArrayEquals(new int[]{0}, NextGreater1019.nextLarger(new int[]{4}));
        assertArrayEquals(new int[]{0, 0, 0}, NextGreater1019.nextLarger(new int[]{5, 4, 3}));
    }

    @Test
    @DisplayName("1019 answers a strictly increasing chain with the following value")
    void nextGreaterIncreasing() {
        assertArrayEquals(new int[]{2, 3, 4, 0}, NextGreater1019.nextLarger(new int[]{1, 2, 3, 4}));
    }

    @Test
    @DisplayName("1019 agrees with a scan of every later node on random chains")
    void nextGreaterAgreesWithScan() {
        Random random = new Random(1413);
        for (int round = 0; round < 200; round++) {
            int[] values = new int[random.nextInt(9)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(8);
            }
            int[] expected = new int[values.length];
            for (int i = 0; i < values.length; i++) {
                for (int j = i + 1; j < values.length; j++) {
                    if (values[j] > values[i]) {
                        expected[i] = values[j];
                        break;
                    }
                }
            }
            assertArrayEquals(expected, NextGreater1019.nextLarger(values));
        }
    }

    @Test
    @DisplayName("2326 fills three by five from the lesson chain and pads with minus one")
    void spiralFirstExample() {
        int[][] matrix = SpiralMatrix2326.spiral(3, 5, MgNodeArray.of(3, 0, 2, 6, 8, 1, 7, 9, 4, 2, 5, 5, 0));
        assertArrayEquals(new int[]{3, 0, 2, 6, 8}, matrix[0]);
        assertArrayEquals(new int[]{5, 0, -1, -1, 1}, matrix[1]);
        assertArrayEquals(new int[]{5, 2, 4, 9, 7}, matrix[2]);
    }

    @Test
    @DisplayName("2326 fills a single row and pads the last cell")
    void spiralSingleRow() {
        int[][] matrix = SpiralMatrix2326.spiral(1, 4, MgNodeArray.of(0, 1, 2));
        assertArrayEquals(new int[]{0, 1, 2, -1}, matrix[0]);
    }

    @Test
    @DisplayName("2326 fills a single column downwards")
    void spiralSingleColumn() {
        int[][] matrix = SpiralMatrix2326.spiral(3, 1, MgNodeArray.of(7, 8, 9));
        assertEquals(7, matrix[0][0]);
        assertEquals(8, matrix[1][0]);
        assertEquals(9, matrix[2][0]);
    }

    @Test
    @DisplayName("2326 fills a square exactly when the chain has every cell")
    void spiralSquare() {
        int[][] matrix = SpiralMatrix2326.spiral(2, 2, MgNodeArray.of(1, 2, 3, 4));
        assertArrayEquals(new int[]{1, 2}, matrix[0]);
        assertArrayEquals(new int[]{4, 3}, matrix[1]);
    }

    @Test
    @DisplayName("2326 agrees with a walk over shrinking boundaries on random shapes")
    void spiralAgreesWithWalk() {
        Random random = new Random(1413);
        for (int round = 0; round < 200; round++) {
            int rows = 1 + random.nextInt(4);
            int columns = 1 + random.nextInt(4);
            int cells = rows * columns;
            int[] values = new int[1 + random.nextInt(cells)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(1000);
            }
            assertArrayEquals(reference(rows, columns, values), flatten(SpiralMatrix2326.spiral(rows, columns, values)));
        }
    }

    private static int[] flatten(int[][] matrix) {
        int[] out = new int[matrix.length * matrix[0].length];
        int at = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                out[at++] = value;
            }
        }
        return out;
    }

    private static int[] reference(int rows, int columns, int[] values) {
        int[][] grid = new int[rows][columns];
        for (int[] row : grid) {
            Arrays.fill(row, -1);
        }
        int[][] steps = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        boolean[][] used = new boolean[rows][columns];
        int row = 0;
        int column = 0;
        int direction = 0;
        int at = 0;
        while (at < values.length) {
            grid[row][column] = values[at++];
            used[row][column] = true;
            int nextRow = row + steps[direction][0];
            int nextColumn = column + steps[direction][1];
            if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns || used[nextRow][nextColumn]) {
                direction = (direction + 1) % 4;
                nextRow = row + steps[direction][0];
                nextColumn = column + steps[direction][1];
            }
            row = nextRow;
            column = nextColumn;
        }
        return flatten(grid);
    }
}
