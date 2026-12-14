package atlas.cyc;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CyclePracticeTest {
    @Test
    void happyOfficialExamples() {
        assertTrue(HappyNumber202.isHappy(19));
        assertFalse(HappyNumber202.isHappy(2));
    }

    @Test
    void oneIsHappyAndZeroIsNot() {
        assertTrue(HappyNumber202.isHappy(1));
        assertFalse(HappyNumber202.isHappy(0));
    }

    @Test
    void happyAgreesWithTheSetMethod() {
        for (int n = 1; n <= 400; n++) {
            assertEquals(isHappyBySet(n), HappyNumber202.isHappy(n), "n=" + n);
        }
    }

    @Test
    void squareSumAddsTheSquaresOfTheDigits() {
        assertEquals(82, HappyNumber202.squareSum(19));
        assertEquals(1, HappyNumber202.squareSum(10));
        assertEquals(0, HappyNumber202.squareSum(0));
    }

    @Test
    void happyReachesTheCycleInASmallNumberOfSteps() {
        assertTrue(HappyNumber202.stepsToCycle(19) > 0);
        assertTrue(HappyNumber202.stepsToCycle(19) < 20);
    }

    @Test
    void arrayNestingOfficialExample() {
        int[] nums = {5, 4, 0, 3, 1, 6, 2};
        assertEquals(4, ArrayNesting565.maxLength(nums));
        assertEquals(4, ArrayNesting565.cycleLengthFrom(nums, 0));
        assertEquals(2, ArrayNesting565.cycleLengthFrom(nums, 1));
        assertEquals(1, ArrayNesting565.cycleLengthFrom(nums, 3));
    }

    @Test
    void arrayNestingSingleElement() {
        assertEquals(1, ArrayNesting565.maxLength(new int[] {0}));
    }

    @Test
    void arrayNestingAgreesWithWalkingEveryStart() {
        Random random = new Random(1410L);
        for (int r = 0; r < 200; r++) {
            int n = 1 + random.nextInt(9);
            int[] nums = permutation(n, random);
            int best = 0;
            for (int i = 0; i < n; i++) best = Math.max(best, ArrayNesting565.cycleLengthFrom(nums, i));
            assertEquals(best, ArrayNesting565.maxLength(nums));
        }
    }

    @Test
    void setMismatchOfficialExample() {
        assertArrayEquals(new int[] {2, 3}, SetMismatch645.findErrorNums(new int[] {1, 2, 2, 4}));
        assertArrayEquals(new int[] {2, 1}, SetMismatch645.findErrorNums(new int[] {2, 2}));
    }

    @Test
    void setMismatchAgreesWithTheCounts() {
        Random random = new Random(1410L);
        for (int r = 0; r < 200; r++) {
            int n = 2 + random.nextInt(8);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = i + 1;
            int duplicate = 1 + random.nextInt(n);
            int missing = 1 + random.nextInt(n);
            if (missing == duplicate) continue;
            for (int i = 0; i < n; i++) if (nums[i] == missing) nums[i] = duplicate;
            int[] got = SetMismatch645.findErrorNums(nums);
            assertEquals(duplicate, got[0]);
            assertEquals(missing, got[1]);
        }
    }

    @Test
    void everyPracticeAnswerKeepsTheInput() {
        int[] nums = {1, 2, 2, 4};
        SetMismatch645.findErrorNums(nums);
        assertArrayEquals(new int[] {1, 2, 2, 4}, nums);
        int[] nest = {5, 4, 0, 3, 1, 2};
        ArrayNesting565.maxLength(nest);
        assertArrayEquals(new int[] {5, 4, 0, 3, 1, 2}, nest);
    }

    private static boolean isHappyBySet(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && seen.add(n)) n = HappyNumber202.squareSum(n);
        return n == 1;
    }

    private static int[] permutation(int n, Random random) {
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = i;
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
        }
        return nums;
    }
}
