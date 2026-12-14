# Pair Difference Problems

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: 20-pair-difference-problems](../diagrams/20-pair-difference-problems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unsorted occurrences 3,1,1,2,2,3"] --> B["Copy and sort 1,1,2,2,3,3"]
 B --> C["Distance 1: distinct pairs 2"]
 B --> D["Distance 1: index pairs 8"]
 B --> E["Distance 0: index pairs 3"]
 C --> F["Decide output before equality action"]
 D --> F
 E --> F
```

</details>

## Decide what one pair means

I start with [1,1,2,2,3,3] and distance 1. There are two value pairs, (1,2) and (2,3), but eight index pairs. At distance 0 there are three index pairs and three value pairs. The same two pointers can answer different questions only after equality and duplicates have a precise meaning.

This is source row 09.20, mapped to Sorting + Two Pointers. Read [same-direction pointers](02-same-direction-two-pointers.md), [sorted pair sums](03-pair-sum-in-sorted-array.md), [hashing pair counts](../../08-hashing/notes/06-count-pairs-with-given-sum.md) and [binary search](../../06-searching-algorithms/README.md). The new [pattern](../patterns/sorted-difference-frontier.md) explains the exact mapped technique. No earlier lesson or implementation is replaced.

## Why search all pairs first

For each original index i, try j from i+1 to the end. Compute abs((long)values[i]-values[j]). Every unordered pair of positions has exactly one such representation, including equal values at different positions. Counting equality takes O(n^2) time and constant state. Unique-value counting also stores canonical (minimum,maximum) records in a set, with expected O(n^2) work and O(u) space for u reported value pairs. A count is not an instruction to list every matching occurrence.

The [checked core](../src/main/java/atlas/twopointers/PairDifferences.java) includes both quadratic alternatives. They are useful on small inputs and as independent tests. Hashing can avoid sorting and process original order, but its prefix invariant and expected-time contract differ from the sorted proof. See the [comparison](../comparisons/difference-output-and-search-contracts.md).

## Sorting changes which pairs are adjacent, not their distances

Sorting a defensive copy keeps the multiset of values. It gives a bijection between original occurrences and sorted occurrences, so counts over unordered index pairs remain the same even when duplicates are permuted. It does not preserve original index order or identify which original position matched. The API returns counts and value pairs, never original indices. A condition such as original i<j and values[j]-values[i]=k is directional and does not follow from this argument.

For a fixed lower position, moving the upper position right cannot decrease the gap. For a fixed upper position, moving the lower position right cannot increase it. Those are two different inequalities. Pair sums use different endpoint moves. Starting with the extreme values gives no useful inward choice when their gap is too large: either endpoint might belong to a solution.

## A forward frontier with distinct positions

Start left=0,right=1. Before inspecting, make right=left+1 whenever right<=left. If right reaches n, finish. Every inspected pair therefore has left<right, including at distance 0.

When gap<distance, advance right. The current lower value paired with this right value is too close, and increasing the lower value would only shrink that gap. When gap>distance, retire the current lower value: with this or any later upper value its gap remains too large. At equality record one canonical value pair and retire all copies of that lower value. A fixed lower value has only one possible upper value at a fixed distance, so its value pair is settled. Do not retire just one duplicate and count the same value pair again.

The [frontier proof](../patterns/sorted-difference-frontier.md) states which candidate rows and columns have already been eliminated. Safety is not proved merely by saying both pointers move. Each move preserves every unresolved distinct-value answer, and at most two forward traversals plus duplicate skips are made. The scan is O(n), after sorting.

## Multiplicity is a separate equality action

For positive distance, consume the entire lower run of length p and upper run of length q. They have different values and contribute p&#42;q index pairs. After recording, advance both runs. For distance 0, one run of length m contributes m(m-1)/2, not m&#42;m and not m(m+1)/2. The [multiplicity explanation](../explanations/difference-multiplicity-and-overflow.md) derives both formulas and their bounds.

## Checked APIs and one complete template

All public core methods reject null. Distance methods reject any negative long, even for empty input. Nonnegative distances above 4,294,967,295 have no exact match in an int array. They still have a valid meaning for an at-most query. Input values may use the whole int range and may be empty or repeated. No caller array is modified. A stable array for the duration of the call is the caller's responsibility, not a concurrency guarantee.

[distinctCount](../src/main/java/atlas/twopointers/PairDifferences.java) returns a count without building output records. distinctPairs returns an unmodifiable detached list of primitive ValuePair records, in increasing lower-value order. indexPairCount returns long. atMostCount counts index pairs with gap<=distance. kthDistance takes a one-based long rank over all index pairs, including repeated distances, and rejects ranks outside 1..n(n-1)/2. The trace accepts at most 64 input elements and returns an immutable numeric row per inspected pair, not per duplicate skipped. Rows contain the answer after that probe's equality decision and before its pointer move. There is no initial or trailing row.

The standalone template below is the complete compiled [source](../native/unique-template/DistinctDifferenceCount.java), independent of repository packages.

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

## A concrete dry run

On the unsorted input [3,1,1,2,2,3], distance 1, sorting gives [1,1,2,2,3,3]. Probe positions(0,1): gap 0, advance right. Probe(0,2): gap 1, record(1,2), skip the two lower ones. Enforce distinct positions, reaching(2,3): gap 0. Advance to(2,4): gap 1, record(2,3), skip the two lower twos. Probe(4,5): gap 0, then right reaches n. Two distinct pairs, not eight. The [worked ledger](../worked-examples/pair-difference-ledger.md) includes exact compiled output and multiplicity counts.

## At-most counts and distance rank

Fix a sorted right endpoint. All earlier partners whose gap is at most D form a suffix [left,right). Move left until a[right]-a[left]<=D, then add right-left. A rejected start cannot become valid when right grows, because its gap cannot shrink. Each pair has one right endpoint, so the count is exact. This is a range of positions in sorted value order, not a contiguous original subarray.

The count is nondecreasing in D. Binary search the smallest D whose count is at least rank. Search starts at zero and the widened full spread. At each midpoint, enough pairs means the answer is no larger; too few means it is strictly larger. A gap with no pairs may be tested, and duplicate distances may jump the count over rank. The first true threshold is still the requested distance. See the [rank proof](../explanations/ranked-pair-distance-boundary.md) and [719 solution](../solutions/sorted-rank-distance-719.md).

## Costs and failure conditions

Defensive copying uses O(n) space. Sorting costs O(n log n); each exact/count/list scan costs O(n). Returned unique pairs add O(u) output. No constant-total-space claim is made. Rank search sorts once, then costs O(n log(R+1)) scanning work for value spread R, at most 32 integer bisections over the full int span. This is not log n. A zero spread takes no bisection. The quadratic baseline is preferable only for small data or checking.

Do not compute int subtraction and cast afterward. Do not normalize Long.MIN_VALUE by negation. Do not count a singleton as a zero-gap pair. Do not replace multiplicity by set size. Do not infer a directed original-order answer from sorted values. Do not list all index pairs when the output asks only a count; their output alone can be quadratic.

## Practice and revision

Use the [practice route and hints](../problem-sets/pair-difference-practice.md). Easy 2006 counts index pairs, Medium 532 counts unique value pairs, and Hard 719 ranks the index-pair distance multiset. Existing hashing 2006 is a deliberate alternative, not a new solved claim. The native classes use those narrower official contracts; the checked core is broader.

Can I explain which candidate row or column is discarded? Why right must stay ahead? Why one lower value has at most one matching upper value? Why a duplicate run contributes a product or choose-two? Why an at-most count is monotone even when exact counts are not? Those are the interview questions I would answer before memorizing the loop.
