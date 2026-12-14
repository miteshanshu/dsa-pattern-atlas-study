package atlas.nextgreater;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class NextGreaterPracticeTest {
    @Test
    void stepsMatchTheOfficialExamples() {
        assertEquals(3, Q2289.totalSteps(new int[] {5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11}));
        assertEquals(0, Q2289.totalSteps(new int[] {4, 5, 7, 7, 13}));
    }

    @Test
    void aSingleValueIsAlreadyNonDecreasing() {
        assertEquals(0, Q2289.totalSteps(new int[] {7}));
        assertEquals(0, Q2289.totalSteps(new int[] {1, 1, 1}));
    }

    @Test
    void stepsOnRandomArraysMatchTheSimulation() {
        Random random = new Random(2289);
        for (int round = 0; round < 150; round++) {
            int[] nums = new int[1 + random.nextInt(7)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(6);
            }
            assertEquals(NgOracle.steps(nums), Q2289.totalSteps(nums), java.util.Arrays.toString(nums));
        }
    }

    @Test
    void visibilityMatchesTheOfficialExamples() {
        assertArrayEquals(new int[] {3, 1, 2, 1, 1, 0}, Q1944.canSeePersonsCount(new int[] {10, 6, 8, 5, 11, 9}));
        assertArrayEquals(new int[] {4, 1, 1, 1, 0}, Q1944.canSeePersonsCount(new int[] {5, 1, 2, 3, 10}));
    }

    @Test
    void theLastPersonSeesNobody() {
        assertArrayEquals(new int[] {1, 0}, Q1944.canSeePersonsCount(new int[] {2, 1}));
        assertArrayEquals(new int[] {0}, Q1944.canSeePersonsCount(new int[] {2}));
    }

    @Test
    void visibilityOnRandomHeightsMatchesTheSimulation() {
        Random random = new Random(1944);
        for (int round = 0; round < 150; round++) {
            int[] heights = distinctHeights(random, 1 + random.nextInt(9));
            assertArrayEquals(NgOracle.visible(heights), Q1944.canSeePersonsCount(heights), java.util.Arrays.toString(heights));
        }
    }

    private static int[] distinctHeights(Random random, int length) {
        java.util.List<Integer> pool = new java.util.ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            pool.add(i);
        }
        java.util.Collections.shuffle(pool, random);
        int[] heights = new int[length];
        for (int i = 0; i < length; i++) {
            heights[i] = pool.get(i);
        }
        return heights;
    }
}
