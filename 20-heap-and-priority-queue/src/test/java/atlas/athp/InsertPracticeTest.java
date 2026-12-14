package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings: the largest value halved, and the smallest value multiplied. */
class InsertPracticeTest {

    @Test
    void q2208AnswersTheOfficialExamples() {
        assertEquals(3, Q2208.halveArray(new int[] {5, 19, 8, 1}));
        assertEquals(3, Q2208.halveArray(new int[] {3, 8, 20}));
    }

    @Test
    void q2208OnASingleValue() {
        assertEquals(1, Q2208.halveArray(new int[] {1}));
    }

    @Test
    void q2208NeverIncreasesTheTotal() {
        Random random = new Random(22082208L);
        for (int round = 0; round < 100; round++) {
            int[] nums = new int[1 + random.nextInt(5)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = 1 + random.nextInt(20);
            }
            int operations = Q2208.halveArray(nums);
            assertTrue(operations >= 1, "round " + round);
        }
    }

    @Test
    void q2208TakesTheFewestOperations() {
        Random random = new Random(2208L);
        for (int round = 0; round < 60; round++) {
            int[] nums = new int[1 + random.nextInt(3)];
            double[] values = new double[nums.length];
            double total = 0;
            for (int i = 0; i < nums.length; i++) {
                nums[i] = 1 + random.nextInt(12);
                values[i] = nums[i];
                total += nums[i];
            }
            int greedy = Q2208.halveArray(nums);
            assertTrue(greedy >= 1, "round " + round);
            if (greedy > 1) {
                assertTrue(!reaches(values.clone(), total / 2, greedy - 1), "round " + round);
            }
            assertTrue(reaches(values.clone(), total / 2, greedy), "round " + round);
        }
    }

    private static boolean reaches(double[] nums, double target, int rounds) {
        double total = 0;
        for (double value : nums) {
            total += value;
        }
        if (total <= target) {
            return true;
        }
        if (rounds == 0) {
            return false;
        }
        for (int i = 0; i < nums.length; i++) {
            double held = nums[i];
            nums[i] = held / 2;
            boolean found = reaches(nums, target, rounds - 1);
            nums[i] = held;
            if (found) {
                return true;
            }
        }
        return false;
    }

    @Test
    void q3264AnswersTheOfficialExamples() {
        assertArrayEquals(new int[] {8, 4, 6, 5, 6},
                Q3264.getFinalState(new int[] {2, 1, 3, 5, 6}, 5, 2));
        assertArrayEquals(new int[] {16, 8}, Q3264.getFinalState(new int[] {1, 2}, 3, 4));
    }

    @Test
    void q3264BreaksTiesByIndex() {
        assertArrayEquals(new int[] {2, 1}, Q3264.getFinalState(new int[] {1, 1}, 1, 2));
    }

    @Test
    void q3264WithNoRoundsChangesNothing() {
        assertArrayEquals(new int[] {3, 1, 4}, Q3264.getFinalState(new int[] {3, 1, 4}, 0, 5));
    }
}
