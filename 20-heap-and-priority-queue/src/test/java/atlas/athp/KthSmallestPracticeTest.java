package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the eighth row. */
class KthSmallestPracticeTest {

    @Test
    void theEighthSmallestOfTheMatrixIsThirteen() {
        assertEquals(13, Q378.kthSmallest(new int[][] {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8));
    }

    @Test
    void aSingleValueMatrixAnswersItself() {
        assertEquals(-5, Q378.kthSmallest(new int[][] {{-5}}, 1));
    }

    @Test
    void theFirstAndLastOfASortedMatrixAreItsCorners() {
        int[][] matrix = {{1, 2}, {3, 4}};
        assertEquals(1, Q378.kthSmallest(matrix, 1));
        assertEquals(4, Q378.kthSmallest(matrix, 4));
    }

    @Test
    void theMatrixAnswerIsTheKthOfTheSortedValuesOnRandomInput() {
        Random random = new Random(378);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(6);
            int[][] matrix = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = random.nextInt(50) - 25;
                }
            }
            for (int i = 0; i < n; i++) {
                Arrays.sort(matrix[i]);
            }
            int[] flat = new int[n * n];
            int at = 0;
            for (int[] row : matrix) {
                for (int value : row) {
                    flat[at++] = value;
                }
            }
            Arrays.sort(flat);
            int k = 1 + random.nextInt(flat.length);
            assertEquals(flat[k - 1], Q378.kthSmallest(matrix, k));
        }
    }

    @Test
    void threeValuesNeedTwoMoves() {
        assertEquals(2, Q462.minMoves2(new int[] {1, 2, 3}));
    }

    @Test
    void fourValuesCostTheDistancesToTheirMedian() {
        assertEquals(16, Q462.minMoves2(new int[] {1, 10, 2, 9}));
        assertEquals(0, Q462.minMoves2(new int[] {5, 5, 5}));
    }

    @Test
    void theMedianIsTheCheapestTargetOnRandomInput() {
        Random random = new Random(462);
        for (int trial = 0; trial < 100; trial++) {
            int[] nums = new int[1 + random.nextInt(20)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(41) - 20;
            }
            int[] sorted = nums.clone();
            Arrays.sort(sorted);
            long expected = 0;
            for (int value : sorted) {
                expected += Math.abs((long) value - sorted[sorted.length / 2]);
            }
            assertEquals((int) expected, Q462.minMoves2(nums));
        }
    }
}
