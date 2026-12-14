# A fixed anchor gives each counted block an owner

[Two pointers](../README.md) | [Repository](../../README.md)

The pattern is not simply an outer loop around Two Sum. Fixing an anchor partitions the candidate triples into disjoint families. The pair scan then partitions each family into rows, impossible columns or equal-value run products. I need both layers of ownership before adding counts.

## Conditions and recognition

Use this when choosing three distinct positions under an additive relation. Reordering must preserve the quantity requested, and the partner relation must be monotone after sorting. A sum count allows reordering because sorting permutes occurrences bijectively. A contiguous segment or original-index witness needs different handling. The suffix condition anchor&lt;left&lt;right is part of the proof, not a convenient initialisation.

Read [sorted pair boundaries](sorted-pair-boundaries.md) first. Its row-retirement argument applies inside one suffix. This guide adds anchor ownership, reset boundaries and duplicate multiplicity. For unique value output use the unchanged [unique-value template](../../patterns/fixed-anchor-pair-search.md) instead of these count rules.

## Template to adapt

The [complete compiled class](../src/main/java/atlas/twopointers/FixedAnchorTriples.java) supplies null checks, sorted ownership, exact arithmetic and the interval API. This pseudocode is the strict-boundary version, not a replacement native judge class.

```text
copy and sort the occurrence values
count = exact zero
for each anchor from 0 through n-3:
    left = anchor+1; right = n-1
    while left < right:
        sum = widened anchor + left value + right value
        if sum < target:
            add right-left to count
            left++
        else:
            right--
return count
```

When sum&lt;target, all pairs (left,k) with left&lt;k&lt;=right qualify. There are right-left such k values. Retiring left makes these credited rows disjoint. When sum>=target, no remaining partner at this right can qualify, so right is retired without credit. The invariant is that every not-yet-counted valid pair remains inside the active suffix interval. Every step shrinks the interval.

Across anchors, each sorted position triple has one smallest position. That position is its owner. The scan never reuses the owner as a pair endpoint. Resetting endpoints restores the full unresolved family for the next owner. Equal anchors are different positions and own different families, so count mode retains them.

## Template implementation

This is the same complete compiled library class shown in the main note, not another implementation or another source row. Adapt the strict or inclusive public query to the requested count contract. The pseudocode above explains the retirement step; this class includes validation, sorting and exact counts.

```java
package atlas.twopointers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;

/** Counts occurrence triples, not distinct value triples. Input arrays stay unchanged. */
public final class FixedAnchorTriples {
    private FixedAnchorTriples() {}

    /** Independent cubic baseline over the original occurrence positions. */
    public static BigInteger equalByEnumeration(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        BigInteger count = BigInteger.ZERO;
        for (int i = 0; i < values.length; i++)
            for (int j = i + 1; j < values.length; j++)
                for (int k = j + 1; k < values.length; k++)
                    if ((long) values[i] + values[j] + values[k] == target)
                        count = count.add(BigInteger.ONE);
        return count;
    }

    /** All i < j < k whose mathematical sum equals target, including repeated values. */
    public static BigInteger equalByPointers(int[] values, long target) {
        int[] a = sortedCopy(values);
        BigInteger count = BigInteger.ZERO;
        if (a.length < 3) return count;
        if (target < (long) a[0] + a[1] + a[2]
                || target > (long) a[a.length-3] + a[a.length-2] + a[a.length-1]) return count;
        for (int anchor = 0; anchor < a.length - 2; anchor++) {
            // Equal anchors own different occurrence triples. Do not skip them.
            int left = anchor + 1, right = a.length - 1;
            while (left < right) {
                long sum = (long) a[anchor] + a[left] + a[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else if (a[left] == a[right]) {
                    long width = right - left + 1L;
                    count = count.add(BigInteger.valueOf(width * (width-1) / 2));
                    break;
                } else {
                    int low = a[left], high = a[right];
                    long lowCount = 0, highCount = 0;
                    while (left <= right && a[left] == low) { lowCount++; left++; }
                    while (left <= right && a[right] == high) { highCount++; right--; }
                    count = count.add(BigInteger.valueOf(lowCount * highCount));
                }
            }
        }
        return count;
    }

    /** All i < j < k with sum strictly below target. */
    public static BigInteger below(int[] values, long target) {
        return boundary(sortedCopy(values), target, false);
    }

    /** Inclusive sum interval. Does not compute lower-1, which could overflow. */
    public static BigInteger inRange(int[] values, long lower, long upper) {
        Objects.requireNonNull(values, "values");
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        int[] a = sortedCopy(values);
        return boundary(a, upper, true).subtract(boundary(a, lower, false));
    }

    private static BigInteger boundary(int[] a, long target, boolean inclusive) {
        int n = a.length;
        if (n < 3) return BigInteger.ZERO;
        long minimum = (long) a[0] + a[1] + a[2];
        long maximum = (long) a[n-3] + a[n-2] + a[n-1];
        if (minimum > target || (!inclusive && minimum == target)) return BigInteger.ZERO;
        if (maximum < target || (inclusive && maximum == target)) return chooseThree(n);
        BigInteger count = BigInteger.ZERO;
        for (int anchor = 0; anchor < n - 2; anchor++) {
            int left = anchor + 1, right = n - 1;
            while (left < right) {
                long sum = (long) a[anchor] + a[left] + a[right];
                if (sum < target || (inclusive && sum == target)) {
                    // Every partner left+1 through right belongs to this disjoint row.
                    count = count.add(BigInteger.valueOf(right-left));
                    left++;
                } else right--;
            }
        }
        return count;
    }

    private static BigInteger chooseThree(int n) {
        return BigInteger.valueOf(n).multiply(BigInteger.valueOf(n-1L))
                .multiply(BigInteger.valueOf(n-2L)).divide(BigInteger.valueOf(6));
    }

    private static int[] sortedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] copy = values.clone();
        Arrays.sort(copy);
        return copy;
    }
}
```

## Worked strict-boundary pass

Take sorted [-2,0,1,3], target 3. Anchor 0/value-2 starts with left 1/value 0,right 3/value 3. Sum 1 qualifies. Both partner positions 2 and 3 work with anchor 0,left 1, so add 2. Move left to 2/value 1. Sum 2 qualifies and adds 1. This anchor contributes 3. Anchor 1/value 0 has only 1 and 3; sum 4 fails, so adds 0. Total 3.

For target 2, the second boundary sum 2 fails under strict comparison, so the total is 2. Inclusive target 2 would count 3. This one-equality difference is why an inclusive interval must subtract a strict lower boundary, not two identical boundary definitions.

## Exact equality is a different match action

For unequal endpoint values, consume their runs and add the product of run lengths. For equal endpoints, all values between them are equal; add choose(width,2) and finish this anchor. Do not add right-left on a single exact match, because most partners in that row may have the wrong value. Do not skip an equal anchor as if returning unique values.

With [0,0,0,0], target 0, anchor 0 has 3 suffix positions and owns 3 pairs. Anchor 1 has 2 suffix positions and owns 1 pair. The exact answer is 4. The unique-value answer remains one triple. This is an output contract difference, not two algorithms disagreeing.

## Costs, variants and alternatives

A copy and sort cost Theta(n) and O(n log n). Each suffix has O(n) endpoint steps, for O(n squared) overall. BigInteger accumulation adds O(B) bit work per credited block, B=O(log(n+1)); the result fits choose(n,3). Live non-output storage is O(n+S_sort(n)+B). This implementation is not in-place.

Use &lt;= instead of &lt; only for an inclusive boundary. Compute inclusive ranges as atMost(upper)-below(lower), avoiding lower-1. To enumerate unique values, replace match handling and anchor duplication rules. To retain original index witnesses, decorate occurrences or use an index-aware algorithm. To use a small value domain, frequency combinations may be faster than scanning all occurrence anchors. To seek a closest sum, record each boundary sum before discarding and apply its own tie rule.

## Failures and mistakes

Sorting does not prove monotonicity for arbitrary predicates. A positive-anchor shortcut applies directly to zero-sum with sorted values, not every target. Counts cannot be reduced modulo a constant unless that is the requested contract. Long sums do not imply long counts fit. A count-specific equality branch cannot be pasted into unique enumeration without duplicate output.

For practice, derive the Medium 923 run formulas, then compare the Easy 2367 linear target cursors and Hard 2035 selected-count buckets in the [practice route](../problem-sets/fixed-anchor-triples-practice.md). The [worked ledger](../worked-examples/fixed-anchor-count-ledger.md) records both run and boundary cases. Related [output contracts](../comparisons/triple-output-and-duplicate-rules.md) and [state reduction](../comparisons/fixed-anchor-versus-cardinality-state.md) explain when to choose another branch.

![Diagram: fixed-anchor-counting](../diagrams/fixed-anchor-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Owner = earliest sorted position"] --> B["One suffix family"]
 B --> C["L fixed, R largest"]
 C --> D{"Sum below target?"}
 D -->|Yes| E["Credit R-L partners"]
 E --> F["Retire this L row"]
 D -->|No| G["Retire impossible R column"]
 F --> H["No block counted twice"]
 G --> H
```

</details>

[Editable diagram](../diagrams/fixed-anchor-counting.mmd).
