# Sliding Window Counting

[Repository root](../README.md) | [Sliding Window](../10-sliding-window/README.md)

![Diagram: Sliding window counting pattern](../10-sliding-window/diagrams/sliding-window-counting-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count subarrays with a monotone rule"] --> B
 B["Add right, update the count"] --> C
 C["Rule broken? Move left"] --> D
 D["Add right minus left plus one"] --> E
 E["Exactly k is atMost k minus atMost k minus one"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/sliding-window-counting-pattern.mmd).

## When this pattern fits

Use it when the question asks how many subarrays or substrings satisfy a rule, and the rule is monotone: if a window passes, every shorter window that ends at the same place also passes. A count of odd values, zeros, positive costs or distinct values has this shape. The lesson that applies is [Subarrays With At Most K Odd Numbers](../10-sliding-window/notes/17-subarrays-with-at-most-k-odd-numbers.md), and the practice problems after it use the same loop in two forms.

## The rule in four lines

Add the new right element and update the count. While the rule is broken, remove the left element and move `left` forward. Add `right - left + 1` to a `long` total. For an exact count, subtract the at-most count for one less from the at-most count.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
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
```

## Limits

It counts subarrays with at most `k` odd values, and the same loop fits any count that only grows when elements are added. It does not fit a rule that can recover after being broken, such as a sum over values that can be negative. For a rule that is true once a window is large enough, the loop shrinks while the window is valid and adds the number of right ends still available, which the lesson's practice problems show. The proof is in [At Most K Odd Proof](../10-sliding-window/explanations/at-most-odd-proof.md).
