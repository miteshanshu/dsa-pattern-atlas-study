package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Counts subarrays by sum in a non-negative array: exact count is atMost(target) minus atMost(target - 1). */
public final class AtMostDifferenceWindow {
    private AtMostDifferenceWindow() { }

    /** One right end: the smallest valid left, the window sum, the amount added and the running total. */
    public record Step(int right, int left, long windowSum, int added, long runningTotal) {
        public Step {
            if (right < 0 || left < 0 || left > right + 1 || windowSum < 0
                    || added != right - left + 1 || runningTotal < added) {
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

    private static void validate(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        for (int x : nums) if (x < 0) throw new IllegalArgumentException("values must not be negative");
    }

    /** Number of subarrays whose sum is at most budget. A negative budget counts nothing. */
    public static long countAtMost(int[] nums, long budget) {
        return trace(nums, budget, 0).total();
    }

    /** Number of subarrays whose sum is exactly target, as atMost(target) minus atMost(target - 1). */
    public static long countExactly(int[] nums, long target) {
        validate(nums);
        if (target < 0) return 0;
        return countAtMost(nums, target) - countAtMost(nums, target - 1);
    }

    /** Scan the whole array, retaining at most cap steps. */
    public static Trace trace(int[] nums, long budget, int cap) {
        validate(nums);
        if (cap < 0) throw new IllegalArgumentException("cap must not be negative");
        List<Step> steps = new ArrayList<>();
        if (budget < 0) return new Trace(0, 0, steps);
        int left = 0, shrinks = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > budget) {
                sum -= nums[left];
                left++;
                shrinks++;
            }
            int added = right - left + 1;
            total += added;
            if (steps.size() < cap) steps.add(new Step(right, left, sum, added, total));
        }
        return new Trace(total, shrinks, steps);
    }

    /** Prefix-sum count of subarrays with the exact sum. It also accepts negative values. */
    public static long countExactlyByPrefix(int[] nums, long target) {
        Objects.requireNonNull(nums, "nums");
        Map<Long, Integer> seen = new HashMap<>();
        seen.put(0L, 1);
        long prefix = 0, count = 0;
        for (int x : nums) {
            prefix += x;
            count += seen.getOrDefault(prefix - target, 0);
            seen.merge(prefix, 1, Integer::sum);
        }
        return count;
    }

    /** Quadratic oracle that checks every subarray against the exact sum. */
    public static long bruteExactly(int[] nums, long target) {
        Objects.requireNonNull(nums, "nums");
        long count = 0;
        for (int i = 0; i < nums.length; i++) {
            long sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == target) count++;
            }
        }
        return count;
    }

    /** Quadratic oracle that checks every subarray against the budget. */
    public static long bruteAtMost(int[] nums, long budget) {
        validate(nums);
        long count = 0;
        for (int i = 0; i < nums.length; i++) {
            long sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum <= budget) count++;
            }
        }
        return count;
    }
}
