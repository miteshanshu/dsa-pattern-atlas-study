package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** The seventeenth row's practice: 3066 and 2233, both smallest first. */
class RopeMergePracticeTest {

    @Test
    void thresholdExamplesNeedTwoAndFourOperations() {
        assertEquals(2, Q3066.minOperations(new int[] {2, 11, 10, 1, 3}, 10));
        assertEquals(4, Q3066.minOperations(new int[] {1, 1, 2, 4, 9}, 20));
    }

    @Test
    void anArrayAlreadyAboveTheThresholdNeedsNoOperation() {
        assertEquals(0, Q3066.minOperations(new int[] {5, 6, 7}, 5));
        assertEquals(0, Q3066.minOperations(new int[] {1}, 1));
    }

    @Test
    void thresholdMatchesTheFewestOperationsOnEverySmallInput() {
        for (int size = 2; size <= 3; size++) {
            int[] nums = new int[size];
            walk(nums, 0, 4);
        }
    }

    @Test
    void productExamplesGiveTwentyAndTwoHundredSixteen() {
        assertEquals(20, Q2233.maximumProduct(new int[] {0, 4}, 5));
        assertEquals(216, Q2233.maximumProduct(new int[] {6, 3, 3, 2}, 2));
        assertEquals(8, Q2233.maximumProduct(new int[] {1}, 7));
    }

    @Test
    void productMatchesTheBestDistributionOnEverySmallInput() {
        for (int size = 1; size <= 3; size++) {
            int[] nums = new int[size];
            walkProduct(nums, 0, 3);
        }
    }

    @Test
    void noIncrementLeavesTheProductAlone() {
        assertEquals(6, Q2233.maximumProduct(new int[] {1, 2, 3}, 0));
        assertEquals(0, Q2233.maximumProduct(new int[] {0, 5}, 0));
    }

    @Test
    void aLargeBudgetLevelsTheSmallestValues() {
        int[] nums = {1, 1, 1, 1};
        assertEquals(stepByStep(nums, 1000), Q2233.maximumProduct(nums, 1000));
    }

    private static void walk(int[] nums, int at, int max) {
        if (at == nums.length) {
            for (int k = 1; k <= 12; k++) {
                int best = fewest(nums, k);
                if (best >= Integer.MAX_VALUE / 8) {
                    continue;
                }
                assertEquals(best, Q3066.minOperations(nums.clone(), k), Arrays.toString(nums) + " k=" + k);
            }
            return;
        }
        for (int value = 1; value <= max; value++) {
            nums[at] = value;
            walk(nums, at + 1, max);
        }
    }

    private static void walkProduct(int[] nums, int at, int max) {
        if (at == nums.length) {
            for (int k = 0; k <= 6; k++) {
                assertEquals(bestProduct(nums, k), Q2233.maximumProduct(nums.clone(), k), Arrays.toString(nums) + " k=" + k);
            }
            return;
        }
        for (int value = 0; value <= max; value++) {
            nums[at] = value;
            walkProduct(nums, at + 1, max);
        }
    }

    private static int fewest(int[] nums, int k) {
        List<Long> live = new ArrayList<>();
        for (int value : nums) {
            live.add((long) value);
        }
        return fewest(live, k, new HashMap<>());
    }

    private static int fewest(List<Long> values, int k, Map<String, Integer> memo) {
        boolean done = true;
        for (long value : values) {
            if (value < k) {
                done = false;
                break;
            }
        }
        if (done) {
            return 0;
        }
        if (values.size() < 2) {
            return Integer.MAX_VALUE / 4;
        }
        List<Long> sorted = new ArrayList<>(values);
        sorted.sort(null);
        String key = sorted.toString();
        Integer seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        int best = Integer.MAX_VALUE / 4;
        for (int i = 0; i < sorted.size(); i++) {
            for (int j = i + 1; j < sorted.size(); j++) {
                long first = sorted.get(i);
                long second = sorted.get(j);
                List<Long> next = new ArrayList<>(sorted);
                next.remove(j);
                next.remove(i);
                next.add(first * 2 + second);
                best = Math.min(best, 1 + fewest(next, k, memo));
            }
        }
        memo.put(key, best);
        return best;
    }

    private static int bestProduct(int[] nums, int k) {
        long best = -1;
        int[] current = nums.clone();
        best = distribute(current, 0, k, best);
        return (int) (best % 1_000_000_007L);
    }

    private static long distribute(int[] values, int at, int left, long best) {
        if (at == values.length - 1) {
            long product = 1;
            for (int i = 0; i < values.length - 1; i++) {
                product *= values[i];
            }
            product *= values[at] + left;
            return Math.max(best, product);
        }
        long result = best;
        for (int used = 0; used <= left; used++) {
            values[at] += used;
            result = distribute(values, at + 1, left - used, result);
            values[at] -= used;
        }
        return result;
    }

    private static int stepByStep(int[] nums, int k) {
        long[] values = new long[nums.length];
        for (int i = 0; i < nums.length; i++) {
            values[i] = nums[i];
        }
        for (int step = 0; step < k; step++) {
            int smallest = 0;
            for (int i = 1; i < values.length; i++) {
                if (values[i] < values[smallest]) {
                    smallest = i;
                }
            }
            values[smallest]++;
        }
        long product = 1;
        for (long value : values) {
            product = product * (value % 1_000_000_007L) % 1_000_000_007L;
        }
        return (int) product;
    }
}
