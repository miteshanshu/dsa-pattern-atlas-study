# Pair sum: two pointers or HashMap?

Both methods search for two distinct positions with exact target sum. Their speed comes from different evidence. A sorted endpoint comparison rules out many impossible pairs. A HashMap replaces a repeated partner search with an earlier-value lookup. Seeing two indices or a target is not enough to choose between them.


![Diagram: pair space choice](diagrams/pair-space-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need one exact-sum pair"] --> B["Already sorted: two pointers, constant extra space"]
 B --> C["Unsorted original indices: earlier-value map, expected linear time"]
 C --> D["Choose sorting? Decorate original positions; n log n time, linear space"]
 D --> E["Small input or oracle: enumerate each unordered pair"]
 E --> F["Choose by the actual contract; these are alternatives"]
 F --> G["Two positions are not a contiguous range; no prefix-sum equation here"]
```

</details>

[Editable diagram source](diagrams/pair-space-choice.mmd).

## Start from the same baseline

The nested approach enumerates n(n-1)/2 unordered pairs in the no-answer case, widening each sum before comparing. It uses constant auxiliary space and can return early. Every pair is represented exactly once by first<second, making it a useful small-input oracle. Optimization must preserve that existence question, original-position requirement and distinctness rule.

## Already sorted, strict space budget

Use [sorted pair elimination](../patterns/two-pointers.md) when values are nondecreasing. If the endpoint sum is too small, even the largest remaining partner cannot help the left value. If too large, even the smallest remaining partner cannot help the right value. One endpoint is safely discarded. At most n-1 comparisons are needed after validation, with constant extra state.

The compiled PairSums.inSorted method checks the whole input first. Its complete time is Theta(n), including an immediate search match, and extra storage is O(1). On the official [Two Sum II](../problem-sets/two-sum-sorted-positions.md) domain this respects the constant-space requirement. Return positions become one-based only in the judge adapter.

Sorted order, not nonnegative values, is the requirement. [-5,-2,3,9] is valid sorted input. [1,9,2,6] is not, and blindly moving endpoints can discard the only answer. Do not confuse pair elimination with the nonnegative contiguous-window proof from Longest Subarray.

## Unsorted original positions, map memory allowed

Use [earlier-value complement lookup](../patterns/earlier-value-complement.md). Before reading j, store earlier values with earliest original positions. Query target-a[j] before insertion, then record the current value if absent. A successful query produces a distinct earlier position and preserves original identity without sorting.

Expected time is O(n) under proper hash dispersion; worst-case auxiliary storage is O(n). That space disqualifies it when a problem explicitly requires constant extra space. It works on arbitrary input order and negative values. It is not a claim of unconditional worst-case linear hashing.

The map returns the earliest successful second endpoint, which need not be the smallest first endpoint globally. HashMap iteration order is irrelevant because this implementation never iterates its entries. The scan and putIfAbsent determine ties.

## Sorting is a third complete option

For unsorted input, sorting can create the two-pointer precondition. If the answer must use original positions, copy (value,originalIndex) records and sort those, not bare values. The sorted entries retain identity, so the output can map back. PairSums.bySortedCopy keeps the input unchanged, pays O(n log n) worst-case time and O(n) auxiliary space, including records/references and sorting workspace.

This can be useful when sorted processing is required for surrounding work or a deterministic comparison-based approach is preferable to hashing. It is not an improvement over already sorted constant-space scanning, and it does not retain the bare scan's time/space bounds once preparation is counted. Do not say sorting always loses original indices; sorting without retaining identity does.

## Answer order and completeness

On [1,2,3,4], target five, nested enumeration returns (0,3), earlier-value lookup returns (1,2), and endpoint scanning returns (0,3). All solve any-pair existence. If a specification requests the smallest original first index, the map's early return cannot be substituted silently. If a specification wants all pairs, each approach needs an output-sensitive extension and duplicate policy.

All four compiled approaches accept full-int values, long targets, empty input and no-answer cases under their explicit contracts. The official practices guarantee one pair and narrower numeric domains. Do not present those extensions as official requirements. Every method rejects null; only inSorted rejects an unsorted array.

## Shared numeric pitfalls

Widen before adding two ints. A cast after the addition cannot undo overflow. The map must also protect target-current against an arbitrary extreme long target and check complement bounds before narrowing. Sorting comparison must use comparingInt rather than a-b. The decorated method's comparator orders by value then original position, preserving deterministic identity.

## Decision examples

[3,2,4], target six, needs original indices: the map returns (1,2); decorated sorting also returns those original coordinates. Raw sorted indices (0,2) are wrong for that input. [-1,0], target minus one, sorted and constant space: endpoints return zero-based (0,1), adapted to official one-based (1,2). [3], target six: no method may reuse the only position. [3,3], target six: two positions make a legal pair.

For a target at Long.MAX_VALUE, no sum of two int values can match. The hash method rejects it before subtraction; sorted and nested methods compare safe long sums without target subtraction. These are different arithmetic routes to the same no-answer result.

## Revision questions

Can the left endpoint's largest possible partner reach the target? If not, discard it. Is the input unordered? Then that bound may not exist. Can I afford a map? If yes, the exact complement lookup may avoid sorting. Do I need original identity after sorting? Decorate it before moving values. Do all methods need identical tie results? Only if that stronger contract has been requested.

Read the [complete Pair Sum note](../04-arrays/notes/15-pair-sum.md), [order-and-identity worked example](../worked-examples/pair-sum-order-and-identity.md), [Two Sum practice](../problem-sets/two-sum.md) and [sorted practice](../problem-sets/two-sum-sorted-positions.md). These choices do not complete later Three Sum, Hashing or Two Pointers source rows. [Root](../README.md).
