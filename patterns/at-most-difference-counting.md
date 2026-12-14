# At Most Difference Counting

[Repository root](../README.md) | [Sliding Window](../10-sliding-window/README.md)

![Diagram: At most difference counting pattern](../10-sliding-window/diagrams/at-most-difference-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count subarrays with an exact value S"] --> B
 B["Window count: rule value at most S"] --> C
 C["Window count: rule value at most S minus 1"] --> D
 D["Subtract: exactly S remains"] --> E
 E["Needs a rule that only grows with elements"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/at-most-difference-pattern.mmd).

## When this pattern fits

Use it when the question asks how many subarrays or substrings have exactly some amount of a thing, and the amount never falls when an element is added. A sum of non-negative values, a count of ones, odd values or distinct values has this shape. The lesson that applies is [Binary Subarrays With Sum](../10-sliding-window/notes/18-binary-subarrays-with-sum.md). It builds on [Sliding Window Counting](sliding-window-counting.md), which counts with one budget.

## The rule in four lines

Count the subarrays whose value is at most `S` with a window: add `right`, move `left` while the value is above `S`, add `right - left + 1`. Count again with `S - 1`. Subtract. When the rule is the other way round, a bound that must be reached, count "at least" and "at least one more" and subtract in the same way.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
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
```

## Limits

It counts subarrays with a sum of at most the budget, and the same loop fits any count that only grows when elements are added. It rejects negative values, because removing a negative value from the left can raise the sum and the valid starts stop forming one run. For negative values use the prefix-sum map in the same class, or the [prefix sum pattern](prefix-sum.md). The proof is in [At Most Difference Proof](../10-sliding-window/explanations/at-most-difference-proof.md).
