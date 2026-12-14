package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Counts subarrays holding at most k odd numbers: every right end adds its window length. */
public final class AtMostOddWindow {
    private AtMostOddWindow() { }

    /** One right end: the smallest valid left, the odd count inside the window and the length added. */
    public record Step(int right, int left, int odds, int added, long runningTotal) {
        public Step {
            if (right < 0 || left < 0 || left > right + 1 || odds < 0 || added != right - left + 1 || runningTotal < added) {
                throw new IllegalArgumentException("step");
            }
        }
    }

    /** Total count and a retained prefix of the right ends. A cap never limits the scan. */
    public record Trace(long total, int shrinks, List<Step> steps) {
        public Trace {
            steps = List.copyOf(steps);
            if (total < 0 || shrinks < 0) throw new IllegalArgumentException("trace shape");
        }
    }

    private static void validate(int[] nums, int k) {
        Objects.requireNonNull(nums, "nums");
        if (k < 0) throw new IllegalArgumentException("k must not be negative");
    }

    /** Number of subarrays with at most k odd values. */
    public static long countAtMost(int[] nums, int k) {
        return trace(nums, k, 0).total();
    }

    /** Number of subarrays with exactly k odd values, as atMost(k) minus atMost(k - 1). */
    public static long countExactly(int[] nums, int k) {
        validate(nums, k);
        return countAtMost(nums, k) - (k == 0 ? 0 : countAtMost(nums, k - 1));
    }

    /** Scan the whole array, retaining at most cap steps. */
    public static Trace trace(int[] nums, int k, int cap) {
        validate(nums, k);
        if (cap < 0) throw new IllegalArgumentException("cap must not be negative");
        List<Step> steps = new ArrayList<>();
        int left = 0, odds = 0, shrinks = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            if ((nums[right] & 1) != 0) odds++;
            while (odds > k) {
                if ((nums[left] & 1) != 0) odds--;
                left++;
                shrinks++;
            }
            int added = right - left + 1;
            total += added;
            if (steps.size() < cap) steps.add(new Step(right, left, odds, added, total));
        }
        return new Trace(total, shrinks, steps);
    }

    /** Quadratic oracle that checks every subarray. */
    public static long bruteAtMost(int[] nums, int k) {
        validate(nums, k);
        long count = 0;
        for (int i = 0; i < nums.length; i++) {
            int odds = 0;
            for (int j = i; j < nums.length; j++) {
                if ((nums[j] & 1) != 0) odds++;
                if (odds <= k) count++;
            }
        }
        return count;
    }
}
