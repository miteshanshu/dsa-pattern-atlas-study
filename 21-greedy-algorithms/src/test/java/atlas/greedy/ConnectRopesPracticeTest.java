package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ConnectRopesPracticeTest {

    @Test
    void theFirstScoreExampleIsFifty() {
        assertEquals(50, Q2530.maxKelements(new int[] {10, 10, 10, 10, 10}, 5));
        assertEquals(50, Q2530.brute(new int[] {10, 10, 10, 10, 10}, 5));
    }

    @Test
    void theSecondScoreExampleIsSeventeen() {
        assertEquals(17, Q2530.maxKelements(new int[] {1, 10, 3, 3, 3}, 3));
        assertEquals(17, Q2530.brute(new int[] {1, 10, 3, 3, 3}, 3));
    }

    @Test
    void oneOperationTakesTheLargest() {
        assertEquals(10, Q2530.maxKelements(new int[] {1, 10, 3}, 1));
        assertEquals(10, Q2530.brute(new int[] {1, 10, 3}, 1));
    }

    @Test
    void aThirdIsRoundedUp() {
        assertEquals(4, Q2530.maxKelements(new int[] {3}, 2));
        assertEquals(4, Q2530.brute(new int[] {3}, 2));
    }

    @Test
    void theScoreAgreesWithTheSearchOnSmallRows() {
        Random random = new Random(2116);
        for (int trial = 0; trial < 120; trial++) {
            int size = random.nextInt(3) + 1;
            int[] nums = new int[size];
            for (int i = 0; i < size; i++) {
                nums[i] = random.nextInt(12) + 1;
            }
            int steps = random.nextInt(4);
            assertEquals(Q2530.brute(nums, steps), Q2530.maxKelements(nums, steps), "size " + size);
        }
    }

    @Test
    void theFirstCpuExampleOrder() {
        assertArrayEquals(new int[] {0, 2, 3, 1}, Q1834.getOrder(new int[][] {{1, 2}, {2, 4}, {3, 2}, {4, 1}}));
        assertArrayEquals(new int[] {0, 2, 3, 1}, Q1834.simulate(new int[][] {{1, 2}, {2, 4}, {3, 2}, {4, 1}}));
    }

    @Test
    void theSecondCpuExampleOrder() {
        int[][] tasks = {{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}};
        assertArrayEquals(new int[] {4, 3, 2, 0, 1}, Q1834.getOrder(tasks));
        assertArrayEquals(new int[] {4, 3, 2, 0, 1}, Q1834.simulate(tasks));
    }

    @Test
    void oneTaskRunsFirst() {
        assertArrayEquals(new int[] {0}, Q1834.getOrder(new int[][] {{5, 3}}));
        assertArrayEquals(new int[] {0}, Q1834.simulate(new int[][] {{5, 3}}));
    }

    @Test
    void theClockJumpsToTheNextArrival() {
        int[][] tasks = {{10, 2}, {12, 1}};
        assertArrayEquals(new int[] {0, 1}, Q1834.getOrder(tasks));
        assertArrayEquals(new int[] {0, 1}, Q1834.simulate(tasks));
    }

    @Test
    void equalProcessingTimesTakeTheSmallerIndex() {
        int[][] tasks = {{1, 5}, {1, 5}, {1, 5}};
        assertArrayEquals(new int[] {0, 1, 2}, Q1834.getOrder(tasks));
        assertArrayEquals(new int[] {0, 1, 2}, Q1834.simulate(tasks));
    }

    @Test
    void theCpuAgreesWithTheRescanOnRandomRows() {
        Random random = new Random(2117);
        for (int trial = 0; trial < 120; trial++) {
            int size = random.nextInt(6) + 1;
            int[][] tasks = new int[size][2];
            for (int i = 0; i < size; i++) {
                tasks[i][0] = random.nextInt(10);
                tasks[i][1] = random.nextInt(8) + 1;
            }
            assertArrayEquals(Q1834.simulate(tasks), Q1834.getOrder(tasks), "size " + size);
        }
    }
}
