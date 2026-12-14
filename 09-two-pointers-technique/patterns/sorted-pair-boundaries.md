# Left-Right Pointers on a monotone pair boundary

![Diagram: sorted-pair-boundaries](../diagrams/sorted-pair-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[One equality: return a witness at equality]
 B[Strict count: batch a row only below threshold]
 C[Inclusive interval: upper inclusive minus lower strict]
 A ~~~ B
 B ~~~ C
```

</details>

[Editable source](../diagrams/sorted-pair-boundaries.mmd).

[Chapter](../README.md) | [Source note](../notes/03-pair-sum-in-sorted-array.md) | [Repository](../../README.md)

The clue is a predicate over two independent sorted positions. For a sum below a threshold, fixing one endpoint makes the accepted partners a contiguous prefix of its available partners. One comparison at the far end can certify the whole prefix. This is the exact Left-Right Pointers mapping for source 09.03, not a generic instruction to move whichever value looks small.

## Recognition and preconditions

I look for two distinct positions, ordered values, a monotone sum comparison and an output contract that does not need visiting every accepted pair. Negative numbers are allowed because adding a fixed value preserves sorted order. Duplicates are allowed because indices identify occurrences. The strict inequality and distinct-position rule must be explicit. For an exact witness, a failed endpoint comparison certifies no solution for one endpoint; for a strict count, a successful comparison certifies a whole row.

This differs from [read-write pointers](read-write-commit.md), which finalize an output prefix, and from a sliding window, which maintains a contiguous range aggregate. It also differs from [general convergence](left-right-convergence.md): a palindrome comparison settles two fixed partners, while this threshold query accounts for many partners at once. The output determines what equality means.

## Template implementation

```java
import java.util.Objects;

/** Standalone strict-boundary specialization of the Left-Right Pointers pattern. */
public final class SortedPairBoundary {
    private SortedPairBoundary() {}

    public static long countBelow(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1])
                throw new IllegalArgumentException("array is not sorted");
        int left = 0, right = values.length - 1;
        long answer = 0;
        while (left < right) {
            long sum = (long) values[left] + values[right];
            if (sum < target) {
                answer += right - left;
                left++;
            } else right--;
        }
        return answer;
    }
}
```

[Standalone source](../templates/SortedPairBoundary.java) compiles without repository packages. It validates order before scanning, does not mutate the input and returns zero for fewer than two positions. It compares widened sums and accumulates long. The independent template test uses nested pairs, not a second pointer implementation.

## Why retirement is safe

If a[left]+a[right]<target, then a[left]+a[k]<=a[left]+a[right]<target for every k in (left,right]. Add exactly right-left and retire this first position. Every one of these pairs has the same first index, so a future row cannot count it again. If the sum is at least target, then a[k]+a[right]>=a[left]+a[right]>=target for every k in [left,right). None qualifies, so retire right. An equality belongs to the rejecting branch for this strict contract.

The initial interval contains all legal pairs and the answer is zero. Each step accounts for or rejects one full remaining row or column. The remaining interval shrinks by one position. When it has fewer than two positions, every legal pair is accounted for exactly once. Initialization, safety and termination are separate obligations.

## Example and variants

On [-3,-1,2,4], target 3, the endpoint sum is 1. All three partners of -3 qualify, so add three and move left. Now -1+4=3 fails the strict test, so move right. Then -1+2=1 adds one. Total four. The trace used three probes for six possible pairs.

For an inclusive count, accept equality too. For an interval, subtract strict lower count from inclusive upper count. For an exact witness, return at equality instead of adding a row. For exact multiplicity, either use the two boundary counts or consume equal endpoint runs, with a separate choose-two case when the endpoint values are equal. These are alternatives with different equality actions, not successive stages of one algorithm.

The scan has O(n) time and O(1) state, including validation. Listing every pair adds output cost that can be quadratic. Sorting unsorted input adds preprocessing cost and may invalidate original index meanings. A two-array version has a rectangular domain and independent index spaces, so its guard and termination differ from i<j. See the [domain comparison](../comparisons/one-array-versus-cross-list-pairs.md) and [Hard transfer](../solutions/closest-subsequence-1755.md).

## Mistakes and choices

Do not use left<=right on one array. Do not skip equal values when counting occurrences. Do not subtract one from a long minimum bound. Do not cast after an int sum has already wrapped. Do not assume a shrinking gap proves correctness. Without sorted order, use a proven complement-frequency approach or sort with its real costs. If the result needs the lexicographically first index pair, lower-bound searches give a direct contract; the first endpoint hit is not that promise.

Use the [practice route](../problem-sets/sorted-pair-practice.md) to explain equality, batching and nearest-error retirement without looking at code. Related later Three Sum and Four Sum add fixed choices and deduplication. They are not completed by this template.
