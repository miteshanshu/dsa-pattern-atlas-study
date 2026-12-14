# Move an endpoint only after proving what it can no longer do

[Two pointers chapter](../README.md) | [Repository](../../README.md)

I do not start this pattern by deciding which pointer to move. I first ask what becomes settled when an endpoint is removed. Sometimes I have finished a symmetric pair. Sometimes I have ruled out every answer that uses one index. The pointer movement is the result of that argument.

Read [array indexing](../../04-arrays/README.md), [complexity](../../02-time-and-space-complexity/README.md) and [loop basics](../../01-programming-fundamentals/README.md) first. The [convergence pattern](../patterns/left-right-convergence.md) gives a reusable proof checklist. The [ledger](../worked-examples/convergence-ledger.md) follows real values. The [comparison](../comparisons/convergence-or-window.md) separates this from a sliding window and read-write pointers.

## What the unresolved interval means

Start left at 0 and right at n-1. The unresolved region is inclusive [left, right]. Already processed positions, or candidates using retired positions, must be settled. Keep left < right when two distinct positions are required. With zero or one element there is no pair to process. The interval shrinks on every non-returning iteration, so right-left is a termination measure. This proves at most n-1 one-endpoint retirements, but only when the work per retirement is constant. It does not justify an expensive scan inside the loop.

There is no universal movement rule. Reversal swaps both endpoints and moves both. Palindrome testing can reject immediately on a mismatch. Sorted pair search moves left for a sum below target and right for a sum above it. Container area retires a shorter wall. These rules need different correctness arguments. In particular, opposite-direction pointers do not always require values to be sorted.

## Start with explicit work

For reversal, create an output array and assign output[i] from input[n-1-i]. This takes O(n) time and O(n) output space. Every output position has a direct source position. If changing the input is allowed, swapping endpoints avoids that extra array. After k swaps, the first k and last k positions are final; the middle is the only unresolved part. The middle element of an odd-length array stays in place. In-place reversal takes O(n) time and O(1) extra space. Reversing twice restores every value, including duplicates and negative integers.

To check an integer-array palindrome, comparing against a reversed copy is an O(n)-space baseline. Instead compare the endpoints. If they differ, no interior choice can repair that mismatch. If equal, both positions are settled. This uses O(1) extra space and O(n) worst-case time; a mismatch at the outer pair takes O(1). Empty and singleton arrays are palindromes under this API. This is an exact integer comparison, not text normalization.

## Retire a whole row of pair candidates

For a nondecreasing integer array and long target, enumerating all distinct-index pairs is O(n squared) time and O(1) auxiliary space. A sortedness check costs O(n) first. The optimized method also validates sortedness, then starts at the widest pair. Compute the sum after widening one operand to long.

If a[left]+a[right] is below target, every remaining partner k <= right gives a[left]+a[k] <= that sum. None can work with left, so left can leave. If the sum is above target, every remaining partner k >= left gives a[k]+a[right] >= that sum. None can work with right. On equality return the two indices. Duplicates do not break these inequalities, but left and right must remain distinct.

The invariant is that every not-yet-ruled-out solution lies inside the current interval. If the interval has fewer than two positions, none remains. Sorting arbitrary input would change its indices, so this API rejects unsorted input instead of quietly sorting it. The result is any valid witness, not necessarily the lexicographically first one. Do not demand identical witness indices from the baseline and optimized method when several pairs work. Validate each witness and compare existence.

The method takes O(n) time including validation and O(1) extra space. Even an immediate endpoint match still pays the O(n) validation pass. The returned immutable Pair has constant size; null means no pair, distinct from a pair whose payloads happen to be zero.

## Retire a family of containers

For nonnegative heights at fixed unit-spaced indices, a container at left, right holds min(height[left], height[right]) times (right-left). Enumerating all pairs takes O(n squared) time. The optimized method evaluates the current widest pair, then retires a shorter endpoint.

Suppose the left height is no larger. Any remaining partner k < right gives a smaller width and a limiting height no larger than height[left]. With nonnegative heights, its area cannot exceed the pair already evaluated. Every skipped container using left is dominated by a known candidate. Retire left. The right-shorter case is symmetric. On a tie either endpoint is safe; this implementation moves left. It is not claiming that the next area must improve, only that no better answer is lost.

The invariant is different from pair-sum feasibility: every discarded container is no better than the best area recorded so far. Each iteration records the current pair before retirement. At termination all pairs are evaluated or dominated. The validation and scan take O(n) time, with O(1) extra space. Empty and singleton arrays return zero. Negative heights are rejected before any calculation. Fixed original positions matter; sorting heights would change widths and solve a different problem.

## Contracts and arithmetic

[OppositeEnds](../src/main/java/atlas/twopointers/OppositeEnds.java) rejects null references. reversedCopy returns a detached array and leaves input unchanged. reverseInPlace deliberately changes its array. Pair search, palindrome testing and container evaluation never change input. Pair search validates nondecreasing order. Both container methods validate nonnegative heights.

Long sums support Integer.MIN_VALUE and Integer.MAX_VALUE without int wraparound. Long area multiplication widens before multiplying. A Java array has int-sized indices, so its maximum width times a nonnegative int height fits long. Reversal swaps values without addition. The separate [344 solution](../solutions/reverse-344.md) swaps char code units under its ASCII statement; it is not a Unicode grapheme reversal routine.

## When this shape fails

On unsorted [3, 2, 4] with target 6, sorted-pair pointer movement starts with 7, drops the 4, then sees 5 and exits, missing indices 1, 2. A hash lookup or an explicitly index-preserving sort is a different approach. Never copy the shorter-wall rule into pair-sum search. Never copy the pair-sum rule into container area. Moving both pointers after an unsuccessful sum can throw away a needed partner. Counting every valid pair with duplicates also needs a multiplicity argument, not this existence-only method.

A sliding window represents a contiguous range whose aggregate changes as boundaries move, usually in the same direction. Here the interval is a remaining search region or symmetric work region. A final rainwater contribution needs a certified limiting maximum, not just the current container area. Those distinctions are developed in the [comparison](../comparisons/convergence-or-window.md).

## Practice and revision

Follow the [practice route](../problem-sets/convergence-practice.md) for Easy 344 reversal, Medium 11 container and Hard 42 trapped water, with increasing hints and separate original Java solutions. They are transfer exercises, not completion of their later source rows. No online verdict or personal solved claim is made.

For an interview, explain what has become final after one movement. Why can unsorted pair search fail? Why is moving either equal-height wall safe? Why does the container proof need nonnegative heights? Which methods mutate input? Why can two valid pair witnesses differ? Give an example where a scan is O(n) but not constant space. Use the compiled ledger to check actual outputs before tracing a new example.

## Visual contract

![Diagram: 01-opposite-direction-two-pointers](../diagrams/01-opposite-direction-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph S[Symmetric work]
 direction TB
 A[Compare or swap endpoints] --> B[Both positions final]
 B --> C[Move both inward]
 end
 subgraph P[Sorted pair search]
 direction TB
 D[Compare long sum] --> E[Prove one row or column impossible]
 E --> F[Retire that endpoint]
 end
 subgraph H[Container search]
 direction TB
 G[Record current area] --> I[Shorter wall is dominated with nearer partners]
 I --> J[Retire that wall]
 end
 C ~~~ D
 F ~~~ G
```

</details>

[Editable diagram](../diagrams/01-opposite-direction-two-pointers.mmd)

## Exact Java 17 implementation

```java
package atlas.twopointers;

import java.util.Objects;

/** Convergence needs an application-specific reason for retiring each endpoint. */
public final class OppositeEnds {
    private OppositeEnds() {}
    public record Pair(int left, int right) {}

    public static int[] reversedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] result = new int[values.length];
        for (int i = 0; i < values.length; i++) result[i] = values[values.length - 1 - i];
        return result;
    }

    public static void reverseInPlace(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--) {
            int old = values[left]; values[left] = values[right]; values[right] = old;
        }
    }

    public static boolean isPalindrome(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int left = 0, right = values.length - 1; left < right; left++, right--)
            if (values[left] != values[right]) return false;
        return true;
    }

    public static Pair sortedPairByEnumeration(int[] values, long target) {
        requireSorted(values);
        for (int left = 0; left < values.length; left++)
            for (int right = left + 1; right < values.length; right++)
                if ((long) values[left] + values[right] == target) return new Pair(left, right);
        return null;
    }

    /** Returns any distinct-index witness, not necessarily the lexicographically first one. */
    public static Pair sortedPair(int[] values, long target) {
        requireSorted(values);
        int left = 0, right = values.length - 1;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum == target) return new Pair(left, right);
            if (sum < target) left++;
            else right--;
        }
        return null;
    }

    public static long containerByEnumeration(int[] height) {
        requireHeights(height);
        long best = 0;
        for (int left = 0; left < height.length; left++)
            for (int right = left + 1; right < height.length; right++)
                best = Math.max(best, (long) Math.min(height[left], height[right]) * (right - left));
        return best;
    }

    public static long container(int[] height) {
        requireHeights(height);
        int left = 0, right = height.length - 1;
        long best = 0;
        while (left < right) {
            best = Math.max(best, (long) Math.min(height[left], height[right]) * (right - left));
            if (height[left] <= height[right]) left++;
            else right--;
        }
        return best;
    }

    private static void requireSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1]) throw new IllegalArgumentException("array is not sorted");
    }
    private static void requireHeights(int[] height) {
        Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
    }
}
```
