package atlas.atstate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class StatePracticeTest {

    @Test
    void official1799Examples() {
        assertEquals(1, Q1799.maxScore(new int[] {1, 2}));
        assertEquals(11, Q1799.maxScore(new int[] {3, 4, 6, 8}));
        assertEquals(14, Q1799.maxScore(new int[] {1, 2, 3, 4, 5, 6}));
    }

    @Test
    void official1799Edges() {
        assertEquals(1, Q1799.maxScore(new int[] {1, 1}));
        assertThrows(IllegalArgumentException.class, () -> Q1799.maxScore(null));
        assertThrows(IllegalArgumentException.class, () -> Q1799.maxScore(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> Q1799.maxScore(new int[] {1, 2, 3}));
    }

    @Test
    void official2172Examples() {
        assertEquals(9, Q2172.maximumANDSum(new int[] {1, 2, 3, 4, 5, 6}, 3));
        assertEquals(24, Q2172.maximumANDSum(new int[] {1, 3, 10, 4, 7, 1}, 9));
    }

    @Test
    void official2172Edges() {
        assertEquals(1, Q2172.maximumANDSum(new int[] {1}, 1));
        assertEquals(1, Q2172.maximumANDSum(new int[] {1, 2}, 1));
        assertThrows(IllegalArgumentException.class, () -> Q2172.maximumANDSum(null, 1));
        assertThrows(IllegalArgumentException.class, () -> Q2172.maximumANDSum(new int[] {1, 2, 3}, 1));
        assertThrows(IllegalArgumentException.class, () -> Q2172.maximumANDSum(new int[] {1}, 0));
    }

    @Test
    void q1799AgreesWithEveryPairingOnFiveHundredRandomArrays() {
        Random random = new Random(1799);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(3) + 1;
            int[] nums = new int[pairs * 2];
            for (int j = 0; j < nums.length; j++) {
                nums[j] = random.nextInt(20) + 1;
            }
            assertEquals(bruteScore(nums), Q1799.maxScore(nums.clone()), "case " + i);
        }
    }

    @Test
    void q2172AgreesWithEveryPlacementOnFiveHundredRandomArrays() {
        Random random = new Random(2172);
        for (int i = 0; i < 500; i++) {
            int slots = random.nextInt(3) + 1;
            int count = random.nextInt(2 * slots) + 1;
            int[] nums = new int[count];
            for (int j = 0; j < count; j++) {
                nums[j] = random.nextInt(15) + 1;
            }
            assertEquals(bruteANDSum(nums, slots), Q2172.maximumANDSum(nums.clone(), slots), "case " + i);
        }
    }

    @Test
    void aMissingArrayIsRefusedByBothProblems() {
        assertThrows(IllegalArgumentException.class, () -> Q1799.maxScore(null));
        assertThrows(IllegalArgumentException.class, () -> Q2172.maximumANDSum(null, 1));
    }

    private static int bruteScore(int[] nums) {
        return bestScore(nums, new boolean[nums.length], 1);
    }

    private static int bestScore(int[] nums, boolean[] used, int step) {
        int best = -1;
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            for (int j = i + 1; j < nums.length; j++) {
                if (used[j]) {
                    continue;
                }
                used[i] = true;
                used[j] = true;
                best = Math.max(best, step * gcd(nums[i], nums[j]) + bestScore(nums, used, step + 1));
                used[i] = false;
                used[j] = false;
            }
        }
        return best < 0 ? 0 : best;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    private static int bruteANDSum(int[] nums, int slots) {
        return place(nums, 0, new int[slots + 1], slots);
    }

    private static int place(int[] nums, int index, int[] filled, int slots) {
        if (index == nums.length) {
            return 0;
        }
        int best = 0;
        for (int slot = 1; slot <= slots; slot++) {
            if (filled[slot] == 2) {
                continue;
            }
            filled[slot]++;
            best = Math.max(best, (nums[index] & slot) + place(nums, index + 1, filled, slots));
            filled[slot]--;
        }
        return best;
    }
}
