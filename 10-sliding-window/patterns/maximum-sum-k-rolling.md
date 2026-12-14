# Fixed Window + Rolling Sum: retain the overlap

[Chapter](../README.md) | [Repository](../../README.md)

## Recognition and preconditions

The candidates are consecutive positions of one fixed positive length. Their score is the sum of per-position contributions, so an expired contribution can be removed exactly. Values do not need to be nonnegative. The input array provides the outgoing position by index. This is not a generic recipe for medians, maxima or nonlinear rewards.

For a binary indicator such as isVowel, removal means subtracting zero or one. For a weighted sum, it means subtracting the old value with sufficient arithmetic range. For a median, subtracting its numeric value from one scalar does not recover the next median. The data structure must match the maintained score.

## Derive the transition

Suppose the current range is [left,right), with length k and sum S. Shift it to [left+1,right+1). All shared positions cancel when the two sums are subtracted. Only the expired values[left] and incoming values[right] differ. Therefore next=S-values[left]+values[right]. In an incoming-index loop left=right-k.

The first full range is special only because there is no previous sum to update. Build it with k additions. After that, right begins at k. The new candidate starts at right-k+1. There are n-k transitions plus the initial candidate, matching n-k+1 possible starts.

## Two obligations, not one

The state invariant says the current scalar equals the sum of the exact range being observed. Initialization establishes it. Removing and adding the two changed positions preserves it. The enumeration argument says the scan observes every legal start exactly once. Proving one without the other leaves room for a correct sum attached to the wrong range or a missing final candidate.

For [-5,4,-1,7,-8,7], k=3, removing -5 from -2 temporarily gives 3. This is a two-position range, not a width-three candidate. Adding 7 produces 10 and restores the invariant at the observation point. Compare only then.

## Template implementation

Use the full [MaximumSum standalone template](../native/maximum-sum-k-template/MaximumSum.java) and [core implementation](../src/main/java/atlas/window/MaximumSumK.java). The former rejects widths with no candidate; the latter returns Optional.empty(). Both use long state and separate outgoing/incoming arithmetic. The [main note](../notes/02-maximum-sum-of-size-k.md) includes the complete runnable template rather than another incomplete loop fragment.

```java
final class MaximumSum {
    private MaximumSum() { }
    public static long maximumSum(int[] values, int k) {
        java.util.Objects.requireNonNull(values, "values");
        if (k <= 0 || k > values.length) throw new IllegalArgumentException("fitting positive width required");
        long sum = 0;
        for (int i = 0; i < k; i++) sum += values[i];
        long best = sum;
        for (int right = k; right < values.length; right++) {
            sum -= values[right - k];
            sum += values[right];
            if (sum > best) best = sum;
        }
        return best;
    }
}
```

## Time and storage

A fitting array scan takes O(n) time, including initialization, and O(1) extra state. The answer is one range, not all n-k+1 ranges. A stream changes the storage contract: without random access or externally supplied expiry events, retain the last k contributions to know what leaves, using O(k) storage.

## Failure conditions and alternatives

Do not use an expanding sum comparison to decide fixed-width boundaries. Negative values break some variable-width threshold rules but not this length-driven recurrence. Floating-point sums can accumulate rounding error, so the exact int-to-long reasoning here does not automatically transfer to doubles.

If the score cannot be removed, retain richer state or choose a different technique. If many static widths or arbitrary ranges are queried, [prefix sums](../../patterns/prefix-sum.md) may amortize preprocessing differently. If the chosen positions are not contiguous, first prove a reduction such as the [card complement](../solutions/card-points-1423.md).

## Practice and revision

The [vowel solution](../solutions/maximum-vowels-1456.md) changes only the contribution function. The [direct sum task](../solutions/maximum-sum-gfg.md) exposes a return-type contradiction. The [ledger](../worked-examples/maximum-sum-k-ledger.md) labels each intermediate state. Before copying the loop, name the feasible range, contribution, expiry rule and exact observation point.

## Visual explanation

![Diagram: Fixed Window + Rolling Sum: retain the overlap](../diagrams/maximum-sum-k-maximum-sum-k-rolling.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Old sum covers left through right minus 1] --> B[Subtract outgoing value at left]
 B --> C[Shared k minus 1 positions remain]
 C --> D[Add incoming value at right]
 D --> E[New sum covers left plus 1 through right]
 E --> F[Observe only now: full width restored]
```

</details>
