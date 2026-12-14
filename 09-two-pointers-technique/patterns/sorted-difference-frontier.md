# Sorting + Two Pointers on a difference frontier

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: sorted-difference-frontier](../diagrams/sorted-difference-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["left less than right; compare upper-lower"] --> B{"Gap versus k"}
 B -->|too small| C["Retire upper column; right moves"]
 B -->|too large| D["Retire lower run; left moves"]
 B -->|equal| E["Record unique value pair; retire lower run"]
 C --> F["Enforce right greater than left"]
 D --> F
 E --> F
 F --> A
```

</details>

## Recognition and preconditions

The question chooses two different occurrences and compares their absolute value gap to a fixed target. Sorting is permitted because original order is irrelevant to that output. Duplicates may be present. I need to decide whether equality returns a witness, counts occurrences or records one value pair. A same-direction frontier is a candidate because increasing the upper value enlarges the gap while increasing the lower value shrinks it.

The [complete standalone template](../native/unique-template/DistinctDifferenceCount.java) is embedded and explained in the [main lesson](../notes/20-pair-difference-problems.md). It validates null and nonnegative distance, copies/sorts, maintains left<right, compares widened subtraction and skips lower duplicates after equality. The checked [core](../src/main/java/atlas/twopointers/PairDifferences.java) adds multiplicity, rank and trace operations. These are related choices, not one universal equality action.

## Template implementation, complete tested Java 17

```java
import java.util.Arrays;

public final class DistinctDifferenceCount {
    private DistinctDifferenceCount() { }

    public static int count(int[] values, long distance) {
        if (values == null) throw new NullPointerException("values");
        if (distance < 0) throw new IllegalArgumentException("negative distance");
        int[] a = values.clone();
        Arrays.sort(a);
        int left = 0, right = 1, count = 0;
        while (right < a.length) {
            if (right <= left) {
                right = left + 1;
                continue;
            }
            long gap = (long) a[right] - a[left];
            if (gap < distance) right++;
            else {
                if (gap == distance) count++;
                int old = a[left];
                while (left < a.length && a[left] == old) left++;
            }
        }
        return count;
    }
}
```

## What the frontier has already ruled out

Before a probe, lower values smaller than a[left] have either been counted once or ruled out. For the current and larger lower values, every upper position strictly before right has been shown too small a gap, except positions not legally above that lower position. This invariant refers to unresolved candidates, not the physical lifetime of an array element.

If gap<k, this upper value cannot pair at distance k with this or a larger lower value, because their difference is no larger. Retire that upper column by advancing right. If gap>k, this lower value cannot pair with this or any later upper value, because their difference is no smaller. Earlier upper columns were already rejected for unresolved lower rows. Retire the whole lower run. At equality, this lower value has exactly the required upper value a[left]+k. Record it once and retire its run. Earlier columns offer no other solution and later equal upper occurrences would repeat the same value pair.

If left catches or passes right while skipping equal lower values, raise right to left+1. A right position at or below left is not a legal partner. For skipped lower duplicates the output value pair was already settled, so this normalization discards no new value pair. For k 0, equality requires two distinct copies; a run of one never passes the left<right gate at that value.

Initially no legal candidates have been retired. At termination right==n, all current and later lower values have exhausted possible larger partners. All distinct answers have therefore been counted exactly once. Every loop either increases a pointer or finishes, and each pointer traverses at most n positions. Duplicate-skip iterations are included in that total, not multiplied by it.

## Worked move choices

For [1,1,2,2,3,3], k 1, the pair(1,1) is too close. Advancing lower would shrink rather than enlarge the gap, so advance upper. At(1,2) equality records one value pair, not four occurrence pairs. Retiring both lower ones leaves right normalization to protect distinct positions. The [ledger](../worked-examples/pair-difference-ledger.md) shows every actual probe.

For [1,4,6], k 2, the first probe gap 3 is too large. Retire lower 1 because every upper at least 4 remains too far from 1. Then compare 4 and 6, which match. Opposite-end sum logic would not give this same proof.

## Variants, costs and alternatives

After sorting, existence may stop at the first equality. Unique counting skips a settled value. Index multiplicity consumes different-value runs with their Cartesian-product count, and treats zero separately. At-most counting advances a valid suffix boundary and batches right-left. Rank search wraps that threshold count. Listing index pairs still requires one output per pair and can take quadratic time.

The standalone defensive-copy template takes O(n log n) total time and O(n) auxiliary storage; its scan alone is O(n) with O(1) numeric state. An already-sorted trusted array could avoid copying, but that is not this template's contract. Validation of sorted input would itself cost O(n). Hashing is an expected-linear alternative when maintaining original order matters. Repeated binary searches are simpler to parallelize but cost O(n log n) after sorting unless a moving boundary is reused.

Failure conditions include order-sensitive original-index rules, changing the pair predicate without checking monotonicity, self-pairs at zero, overflow and output-contract mismatch. Related [pair sums](sorted-pair-boundaries.md) retire different endpoints. Related [valid-subarray counts](../notes/19-count-subarrays-under-valid-constraints.md) count contiguous original ranges, not sorted pairs. Practice 2006/532/719 is linked in the [route](../problem-sets/pair-difference-practice.md).
