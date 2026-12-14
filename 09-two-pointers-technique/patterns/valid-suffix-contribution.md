# Count valid suffixes at each endpoint

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Recognition clues

The request asks how many contiguous ranges satisfy an upper constraint. A valid range remains valid when its leftmost value is removed. An invalid range cannot become valid by appending more values. The state can be updated when either boundary advances. This suggests a monotone left boundary and an endpoint contribution, not enumeration.

Nonnegative sums under a budget, positive integer products under a threshold and at most k distinct values are examples. The last example accepts negative payloads because distinctness does not depend on their sign. The unchanged [hashing implementation](../../08-hashing/src/main/java/atlas/hashing/DistinctWindowPractice.java) maintains a frequency map for that different state. Its existing implementation is related material, not another new implementation claimed here.

Do not infer suitability from the words less than alone. An average under a threshold can improve or worsen when a value is removed. A product with negative factors can flip sign. An exact integer statistic usually has valid starts in a band rather than all starts from one boundary to right. The [comparison guide](../comparisons/suffix-band-and-holes.md) shows those shapes separately.

## Two invariants, one count

Fix right=r. If [L,r] is valid and validity survives removing the leftmost value, then [L+1,r], [L+2,r] and every later nonempty suffix are valid. Therefore all starts L through r are answers. There are r-L+1 of them.

Why is L the first valid start rather than merely some valid start? At the previous endpoint, starts below the old L were already invalid. Invalid-extension closure keeps them invalid now. The shrink loop tests the remaining starts in order and discards each one only while its current range is invalid. It stops at the earliest remaining valid start, or after the current endpoint if none exists. Thus no earlier start is missed, and no accepted start is false.

Finally, every nonempty interval has a unique right endpoint. The families counted at different endpoints are disjoint. Summing their sizes counts every qualifying interval exactly once. This is a partition of answers, not an estimate derived from maximum window length.

## Template implementation, complete standalone Java 17

```java
class NonnegativeCount {
    // Preconditions: nonnull nonnegative values. Counts nonempty ranges.
    static long atMost(int[] values, long budget) {
        if (budget < 0) return 0;
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (sum > budget) sum -= values[left++];
            total += (long) right - left + 1;
        }
        return total;
    }
}
```

This template trusts nonnull nonnegative input. Its negative-budget guard is justified by that domain. It does not check the input itself. Use the checked [core](../explanations/valid-suffix-contract.md) when callers need validation, bounded traces or broader numeric contracts. There is no hidden list of subarrays and no dependency on another module.

## A proof tied to these operations

At the start of a right iteration, sum represents [left,right-1], or zero for an empty range. Adding values[right] makes it represent [left,right]. Removing values[left] and then increasing left preserves the exact sum of the remaining range. Because all values are nonnegative, removal cannot increase the sum, and extension cannot decrease it. For budget>=0, the empty sum zero satisfies the bound, so shrinking cannot read past the current endpoint. Those are the facts behind the short trusted while loop.

For [0,2,0] and budget 2, no left movement is needed. Contributions are 1,2,3. All six index intervals qualify even though several have the same values or sum. The all-zero case with budget zero works for the same reason. It is not six copies of one answer; each interval has different indices.

## Complexity is about movement and state

The right pointer makes n insertions. The left pointer makes at most n removals over the whole scan. Sum and answer updates are constant-time fixed-width operations, so the trusted template takes O(n) time and O(1) auxiliary space. Empty input takes O(1). The checked core adds a full O(n) domain scan even for an answer-zero threshold. A copied trace retains O(n) numeric records and has a 256-value limit here.

A frequency map changes the state cost. Expected constant-time updates give expected O(n) time for the at-most-distinct version, with storage for the live distinct values and map overhead. Counting pointer moves alone does not prove constant memory or worst-case constant map operations. A monotonic deque would have its own amortized state proof. The contribution formula and the state maintenance proof are related but not interchangeable.

## Variants and boundaries

To count exact nonnegative integer sums, subtract the counts for target and target-1. Both are nested answer families, so the difference contains exactly the desired ranges. For target zero, atMost(-1) is zero, while atMost(0) can be large. Guard a negative target before computing target-1 so Long.MIN_VALUE cannot underflow.

The two at-most scans can also run together, with independent left pointers and state. At a given endpoint, exact starts lie between their boundaries, so the contribution is leftForKMinusOne-leftForK. That is still a sliding-window algorithm. It is wrong to say exact counts cannot use windows at all. It is the single valid-suffix formula applied directly to equality that lacks the needed shape.

Use prefix-frequency methods for signed exact sums, and an order-aware prefix structure for general signed upper-sum counts. Those alternatives have their own lessons and contracts. Do not sort a subarray-counting input to restore monotonicity: sorting changes which positions are contiguous and therefore changes the question.

## How I check the pattern

For small arrays, enumerate endpoint pairs independently. Sum or multiply the actual range, count it, and compare totals. Include zero-budget sum cases, a singleton that empties the window, long runs of ones, strict-equality thresholds and full-int values. For generalized products, use BigInteger in the oracle so the test itself cannot share the production overflow bug. For every trace endpoint, enumerate starts and verify the first valid start and contribution, not only the final total.

The [worked ledger](../worked-examples/zero-budget-boundaries.md) and [practice route](../problem-sets/valid-suffix-practice.md) exercise these proof obligations. Revision questions: can a removed start ever become useful again? Does every suffix qualify? Is state removal exact? Is zero a valid payload? Are intervals identified by indices? Which arithmetic expression can overflow before assignment?


## Visual reasoning

![Diagram: Count valid suffixes at each endpoint](../diagrams/valid-suffix-contribution.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[At fixed right endpoint r] --> B[Starts before L are invalid]
 A --> C[Starts L through r are valid]
 B --> D[Old discarded starts stay invalid
under right extension]
 C --> E[Valid range stays valid
under left removal]
 D --> F[Smallest valid start is L]
 E --> F
 F --> G[Count r minus L plus one
Then sum across right endpoints]
```

</details>
