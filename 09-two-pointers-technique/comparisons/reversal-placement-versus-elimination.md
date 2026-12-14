# Mirror placement versus endpoint elimination

## Indices do not identify the proof

Both methods can start at the outer ends. Mirror placement knows each selected endpoint's final destination. Sorted-pair elimination knows that a numeric inequality rules out every partner for one endpoint. The shape of the loop is similar; what permits an update is different.

For reversal of [4,1,3], swap four/three and finish [3,1,4]. No sorting is needed. For target-sum search on this unsorted array with target4, using a sorted-pair rule would see4+3>4, discard three, and miss1+3. Reversal's invariant cannot justify search elimination, and search's inequality cannot replace reversal's destination map.

## Placement contracts

A fresh copy and in-place reversal can have equal values but different owners. The copy baseline needs output-sized storage and keeps aliases to the original unchanged. The mutator needs caller permission and constant scalar state. Both take linear time. A raw char unit is not a complete displayed character. Java String construction still allocates, even when its working buffer is manipulated in place.

Whole reversal selects one interval. Alternating block reversal selects disjoint intervals and preserves skipped gaps. Word-order reversal composes a whole-buffer reversal with per-word restoration and then normalization. These are different postconditions, not speed tiers. [The source note](../notes/08-reverse-array-string.md) names the exact methods and [the ledger](../worked-examples/reversal-block-and-word-ledger.md) gives traces.

![Diagram: Mirror placement versus endpoint elimination](../diagrams/reversal-placement-versus-elimination.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the required output"]
 B["Alternative 1: mirror placement<br/>Known destinations<br/>No sortedness needed"]
 C["Alternative 2: target pair<br/>Sorted data required<br/>Eliminate one endpoint"]
 D["Alternative 3: word order<br/>Keep word interiors<br/>Normalize literal spaces"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

[Editable source](../diagrams/reversal-placement-versus-elimination.mmd).

## Elimination contracts

For sorted pair sum, compare widened endpoint sum with target. If too small, the left endpoint cannot form a target pair with any remaining partner at or left of right. Only left can be discarded by that argument. If too large, discard right by the symmetric proof. Moving both without such a proof can skip a required pair. Sorting a copy may change indices and uses extra storage; those costs belong to the caller's actual contract.

Palindrome checking compares endpoints and can reject at the first mismatch. Reversal must still produce all mirror destinations and does not reject unequal endpoints. Equal values can hide incorrect swaps in a weak test. The [earlier convergence note](../notes/01-opposite-direction-two-pointers.md) retains its separate pair/palindrome/container examples; this lesson does not mark later source rows complete.

## Select by required result and available storage

Choose direct indexed construction when a new result is wanted and mutation is forbidden. Choose mirror swaps for mutable indexed storage and known mirrored destinations. Choose a backward word scan when you want a clear immutable output construction. Choose word-buffer reversal only after accounting for String allocation and a separate compaction proof. A stack is a linear-space alternative for reversing removal order, not an O(1)-space substitute for 344. A sliding window maintains a validity condition; its boundaries do not inherently encode a mirror permutation.

All explicit selected-block methods here are linear or better for degenerate no-write cases, never logarithmic simply because two positions settle per swap. The exact range primitive does floor(m/2) swaps. Scanning disjoint words and restoring each once is linear in their total length, not quadratic merely because one loop appears inside another.

## Common wrong transfers

Do not copy CodePath's single-space mutable word-array assumptions into 151, which allows repeated/outer spaces and returns immutable String. Do not copy a community zero-based mapping using n-i instead of n-1-i. Do not compare raw UTF-16 unit swapping with StringBuilder.reverse as if their surrogate contracts were identical. Do not assert universal runtime superiority from fewer passes. Actual allocation, writes and input contract are separate from asymptotic order.

[Pattern guide](../../patterns/opposite-direction-placement.md) | [Practice](../problem-sets/reversal-selection-practice.md) | [Chapter](../README.md) | [Root](../../README.md)
