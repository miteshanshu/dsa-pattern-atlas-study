package atlas.removen;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RemoveNPracticeTest {
    @Test
    @DisplayName("1052 example one answers sixteen and looks at six windows")
    void satisfiedExampleOne() {
        MaxSatisfied1052 solver = new MaxSatisfied1052();
        int answer = solver.maxSatisfied(new int[]{1, 0, 1, 2, 1, 1, 7, 5}, new int[]{0, 1, 0, 1, 0, 1, 0, 1}, 3);
        assertEquals(16, answer);
        assertEquals(6, solver.windows());
    }

    @Test
    @DisplayName("1052 example two answers one")
    void satisfiedExampleTwo() {
        assertEquals(1, new MaxSatisfied1052().maxSatisfied(new int[]{1}, new int[]{0}, 1));
    }

    @Test
    @DisplayName("1052 with a window as long as the day buys every customer")
    void satisfiedWholeDay() {
        assertEquals(7, new MaxSatisfied1052().maxSatisfied(new int[]{3, 4}, new int[]{1, 1}, 2));
    }

    @Test
    @DisplayName("1052 with nobody grumpy answers the calm total, because the window has nothing to add")
    void satisfiedNobodyGrumpy() {
        MaxSatisfied1052 solver = new MaxSatisfied1052();
        assertEquals(6, solver.maxSatisfied(new int[]{1, 2, 3}, new int[]{0, 0, 0}, 2));
    }

    @Test
    @DisplayName("1052 agrees with trying every window on one hundred random days")
    void satisfiedAgreement() {
        Random random = new Random(1512);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(9);
            int[] customers = new int[length];
            int[] grumpy = new int[length];
            for (int i = 0; i < length; i++) {
                customers[i] = random.nextInt(10);
                grumpy[i] = random.nextInt(2);
            }
            int minutes = 1 + random.nextInt(length);
            assertEquals(bruteSatisfied(customers, grumpy, minutes), new MaxSatisfied1052().maxSatisfied(customers, grumpy, minutes));
        }
    }

    @Test
    @DisplayName("2134 example one answers one")
    void swapsExampleOne() {
        assertEquals(1, new MinSwaps2134().minSwaps(new int[]{0, 1, 0, 1, 1, 0, 0}));
    }

    @Test
    @DisplayName("2134 example two answers two")
    void swapsExampleTwo() {
        assertEquals(2, new MinSwaps2134().minSwaps(new int[]{0, 1, 1, 1, 0, 0, 1, 1, 0}));
    }

    @Test
    @DisplayName("2134 example three answers zero because the ones already touch across the end")
    void swapsExampleThree() {
        assertEquals(0, new MinSwaps2134().minSwaps(new int[]{1, 1, 0, 0, 1}));
    }

    @Test
    @DisplayName("2134 with no ones or only ones answers zero")
    void swapsDegenerate() {
        assertEquals(0, new MinSwaps2134().minSwaps(new int[]{0, 0, 0}));
        assertEquals(0, new MinSwaps2134().minSwaps(new int[]{1, 1, 1, 1}));
    }

    @Test
    @DisplayName("2134 agrees with counting the zeros in every window on one hundred random arrays")
    void swapsAgreement() {
        Random random = new Random(2134);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(11);
            int[] nums = new int[length];
            for (int i = 0; i < length; i++) {
                nums[i] = random.nextInt(2);
            }
            assertEquals(bruteSwaps(nums), new MinSwaps2134().minSwaps(nums));
        }
    }

    private static int bruteSatisfied(int[] customers, int[] grumpy, int minutes) {
        int best = 0;
        for (int start = 0; start + minutes <= customers.length; start++) {
            int total = 0;
            for (int i = 0; i < customers.length; i++) {
                if (grumpy[i] == 0 || (i >= start && i < start + minutes)) {
                    total += customers[i];
                }
            }
            best = Math.max(best, total);
        }
        return best;
    }

    private static int bruteSwaps(int[] nums) {
        int ones = 0;
        for (int value : nums) {
            ones += value;
        }
        if (ones == 0 || ones == nums.length) {
            return 0;
        }
        int best = ones;
        for (int start = 0; start < nums.length; start++) {
            int zeros = 0;
            for (int step = 0; step < ones; step++) {
                if (nums[(start + step) % nums.length] == 0) {
                    zeros++;
                }
            }
            best = Math.min(best, zeros);
        }
        return best;
    }
}
