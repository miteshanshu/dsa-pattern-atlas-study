# The running sum has two jobs, representation and search

[Chapter](../README.md) | [Repository](../../README.md)

## Derive the update from the set of indices

For width k, suppose the previous window is [right - k, right). Its sum includes the outgoing index right - k and excludes the incoming index right. Remove that one old item and add the new one. The result is exactly the sum on [right - k + 1, right + 1). No other membership changes.

The core initializes the sum over [0, k), so the representation claim is true before the first slide. Each slide preserves it by the identity above. The first candidate is considered during initialization, and each later right index corresponds to the next start. The starts are exactly 0 through n - k, with no gap or duplicate. This proves complete candidate enumeration, not only a plausible local update.

## Prove what best means separately

After examining a candidate, best is the greatest sum among all examined windows. Initially there is one candidate and best equals it. When the current sum is larger, replace best and its start. Otherwise the previous best remains greatest. At termination, complete enumeration turns this into a global maximum over legal windows.

A strict greater-than comparison retains an earlier winner on equality because starts are visited in increasing order. A greater-than-or-equal comparison would instead prefer the latest tie. Both can return the same numerical average, but they do not satisfy the same witness contract.

The [main lesson](../notes/03-maximum-average-subarray.md) supplies the last mathematical step: every candidate divides by the same positive k. That step transfers the order of sums to the order of means. It is independent of the rolling representation proof.

## What is not an invariant

The sum need not grow. With [8, -4, 9, 3, -2, 7] and width 3 it goes 13, 8, 10, 8. It can cross zero. Best need not be the current sum. The left boundary is determined by width, not by whether the sum looks too large or too small. A negative outgoing item increases the sum when removed; that is arithmetic, not a special-case pointer rule.

Do not claim that local average improvement identifies the next useful start. Every next start is examined because the candidate set requires it. Stopping at the first decrease loses later winners. The same reasoning explains why sorting and arbitrary shrinking are not optimizations of this fixed-contiguous model.

## Implementation boundary

The original input is not changed and no input array is retained by the returned record. The core reads the array during the pass, so the caller must not change it concurrently. Constant scalar state assumes the old array entries are still available. A streaming implementation needs an outgoing-item buffer. See the [exact selection guide](average-exact-selection.md) for why long state and one final conversion keep arithmetic separate from this proof.

## Template implementation, core method excerpt

This is the complete maximum method from [MaximumAverageWindow](../src/main/java/atlas/window/MaximumAverageWindow.java), not a standalone class. The linked class supplies Optional, MeanRange and fits. The [main lesson](../notes/03-maximum-average-subarray.md) has the complete ordinary Java template. State and search stay visible here.

```java
    public static Optional<MeanRange> maximum(int[] values, int width) {
        if (!fits(values, width)) return Optional.empty();
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        long best = sum;
        int start = 0;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            if (sum > best) {
                best = sum;
                start = right - width + 1;
            }
        }
        return Optional.of(new MeanRange(start, start + width, best));
    }
```

## Visual explanation

![Diagram: The running sum has two jobs, representation and search](../diagrams/average-running-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Previous legal indices
right minus k through right minus one] --> B[Subtract old left item]
 B --> C[Add item at right]
 C --> D[Current legal sum
exactly k entries]
 D --> E[Compare to best of
all earlier candidates]
 E --> F[Advance to next start
until every start examined]
```

</details>
