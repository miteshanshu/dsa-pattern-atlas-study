# Merge counting or Fenwick counting

[Count Inversions](../04-arrays/notes/32-count-inversions.md) | [Root](../README.md)

## Shared problem

Both methods count strict positional inversions without enumerating all pairs. Both preserve the caller's input in this implementation, use long totals, accept full-range int payloads and distinguish equal values. Their index constraints are removed in different ways.

## Modified Merge Sort

The index split makes every cross-left position earlier than every cross-right position. Sorting within each half then makes qualifying left values a suffix. One smaller right value contributes the whole remaining-left length. The key invariant is sorted recursive output with all internal counts settled.

This is a direct choice for a single static total and has a short correctness proof based on a disjoint partition of pairs. It needs an input clone, a work array and logarithmic recursion depth. It does not need coordinate compression. The implementation always performs merge passes, even for sorted input. Worst-case time is O(n log(n+1)), auxiliary space O(n).

## Fenwick Tree

A reverse scan makes every recorded position later than the current one. Ordered rank prefixes then count smaller recorded values. The invariant is a suffix frequency multiset. Sorted distinct coordinates preserve comparison order; frequencies preserve repeated positions.

This route returns each position's contribution naturally. A private merge sort builds the coordinate order, binary search finds a rank, and the Fenwick array aggregates prefix frequencies. It uses O(n log(n+1)) worst-case time including compression and O(n) peak auxiliary space. The particular total wrapper also allocates the per-position array. Compression is not free, and tree storage O(u) alone is not the entire memory cost.

## Decision diagram

![Diagram: inversion-method-selection](../04-arrays/diagrams/inversion-method-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Static pairs: i before j and value i greater"] --> B["Only total needed?<br/>Merge counting is a direct choice"]
 A --> C["Per-position suffix count useful?<br/>Fenwick produces it directly"]
 B --> D["Sorted private halves<br/>Count cross pairs in batches"]
 C --> E["Known coordinate universe<br/>Count strict rank prefixes"]
 D --> F["Both handle duplicates and negatives<br/>Both use linear extra storage here"]
 E --> F
 F --> G["Arbitrary edits or changed predicate?<br/>Re-derive; neither template is automatic"]
```

</details>

[Editable source](../04-arrays/diagrams/inversion-method-selection.mmd).

## Preconditions and differences

Neither method requires the original array to be sorted or nonnegative. Neither silently changes greater-than to greater-than-or-equal. Both require a static view of the input during the call. A merge solution changes a private working order. A Fenwick solution scans original positions and sorts a separate coordinate copy.

For a total alone, start with merge counting unless another constraint favors frequency queries. For original-position counts, the supplied Fenwick routine already returns them. A merge variant could carry original indices, but that is a different implementation. For online unknown values, the prepared coordinate universe is not available. For arbitrary edits after preprocessing, rerunning either routine is possible, but it is not efficient dynamic inversion maintenance.

## Suitable examples and misleading look-alikes

SPOJ INVCNT asks for the total. LeetCode 315 asks for every position's count. Their shared strict inversion relation lets the same derivation serve different output shapes. Their adapters still need different signatures and input/output handling.

Counting pairs whose sum reaches a target is another predicate. Reverse Pairs doubles one side of the comparison. Minimum arbitrary swaps is a cycle problem, not inversion count. A question using the word inversion is therefore a clue to inspect, not permission to paste this code.

## Strengths, limits and common mistakes

Merge batching makes the long result and duplicate tie rule visible. Fenwick makes scan direction and rank boundaries visible. Either can be faster on a particular machine or workload; no benchmark was run here, so neither is labelled universally faster. A nested-loop oracle is simpler for tiny inputs and is useful for testing both independent optimized routes.

See the [two guides](../patterns/modified-merge-sort-inversions.md), [rank-frequency guide](../patterns/fenwick-inversion-counting.md), [worked example](../worked-examples/inversions-halves-and-ranks.md) and [practice](../problem-sets/inversion-counts-and-right-smaller.md).
