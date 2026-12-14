# Stable compaction versus permutation

## Shared storage does not mean a shared output contract

Reversal, rotation, prefix filtering and Move Zeroes can all change an array in place. Their loops may all have two or more positions. I choose between them by writing down what each final slot means. A shrinking unresolved region proves progress, but the rule for settling it must match the output.

Reversal assigns each position its mirror partner. Rotation assigns each position its offset destination modulo range length. Neither asks whether a value should be kept. Stable compaction instead constructs the retained original subsequence. A logical prefix-only filter says nothing about the remaining slots. Move Zeroes keeps the full physical length and additionally requires a zero suffix.

![Diagram: stable compaction vs permutation](diagrams/stable-compaction-vs-permutation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What does the output require?"] --> B["Stable kept prefix only<br/>Suffix unspecified<br/>Return logical boundary"]
 B -. "Stronger contract" .-> C["All original array slots matter<br/>Move literal zeros to the end<br/>Keep nonzero relative order"]
 C --> D["Read/write overwrite then clear<br/>Or zero-gap swap frontier<br/>Both linear, constant workspace"]
 D -. "Different task" .-> E["Reverse or rotate positions<br/>Every item has a permutation destination<br/>Compaction does not implement it"]
 E -. "Another difference" .-> F["Arbitrary records in two stable groups<br/>Zero-fill destroys discarded identities<br/>Do not generalize literal-zero code"]
```

</details>

[Editable diagram source](diagrams/stable-compaction-vs-permutation.mmd).

## What the invariants actually protect

For reversal, both endpoint values have known final destinations. Save one, swap them and move both boundaries. No numeric ordering is required. For rotation, cycle or reversal structure follows a prescribed index mapping. Every occurrence survives and its required position is fixed by the distance.

For read/write compaction, write marks the next output slot and read marks the next original input. The retained prefix contains exactly the kept subsequence already seen. The write<=read inequality protects unread data. It does not say that all processed tail positions are zero. The overwrite version establishes that full suffix in a separate fill phase.

The swap frontier strengthens the processed gap to all zero. Appending each nonzero into that gap preserves nonzero order. It is not the same as swapping an arbitrary first unwanted item with the last wanted item. That opposite-end rule can group values while changing their order.

## Preconditions and useful counterexamples

[0,1,2] must become [1,2,0] for Move Zeroes. An endpoint swap can produce [2,1,0], which groups nonzeros but fails stability. A full reversal produces [2,1,0] too, correct for reversal but wrong for zero movement. The sample output must be judged against the requested contract.

For [0,1,0,3,12], overwrite compaction temporarily gives [1,3,12,3,12]. This is a valid retained prefix of length 3 for a filter with unspecified tail. It is not a valid full Move Zeroes answer until the last two slots are cleared. Do not copy a logical-deletion stopping condition into a fully specified output.

Literal zeros are interchangeable numeric labels. Filling a zero suffix preserves their count. If unwanted records carry distinct identities or metadata, overwriting them with one synthetic value loses information. Stable grouping of both record classes needs its own algorithm and contract. This comparison makes no impossibility claim about stable in-place record partitioning.

Sequential transforms impose another restriction. [2,0,2] under Apply Operations must not merge those twos. Compaction before pair simulation changes original adjacency. Fusion is safe only after proving each current value is finalized and future operations cannot touch it again.

## Complexity and tradeoffs

For a selected range of m positions, reversal, normalized rotations and linear compaction can all have linear worst-case time and constant scalar workspace. Their identical Big-O classes do not make them interchangeable. Some already-correct rotation distances return early, while zero compaction still scans to know all values are in the right class.

Stable shifting is a simple in-place compaction baseline but can cross the same zero gap many times, taking quadratic worst time. Fresh output construction is linear with m returned slots. Copying a buffer back adds m auxiliary slots relative to the caller's output and violates official 283's no-copy condition.

Swapping and overwriting are both linear constant-space zero methods. Guarded overwrite changes exactly the slots that differ from the fixed final output. Swap can use more writes, such as four instead of two on [0,1,1], but avoids a separate tail fill and some value comparisons. State the cost model rather than calling either universally optimal. The official operations follow-up does not define all primitive-operation costs.

## How I choose

If every occurrence has a prescribed index destination, derive that mapping first. Use [mirror placement](../patterns/two-pointers-boundaries.md), [modular indexing](../patterns/modular-indexing.md) or [cycles](../patterns/cyclic-replacement.md) as appropriate. If output is a stable retained subsequence, use [read/write pointers](../patterns/read-write-pointers.md) and prove write cannot overwrite unread input. Then decide whether the suffix is unspecified, zero-filled or another required result.

If original input must remain unchanged, return a fresh result and count its storage honestly. If mutation is permitted but the official task forbids copying, do not present the buffer baseline as admissible merely because it gets the right values. If future operations depend on original positions, establish their order before moving any output item.

## Practice and revision

[Move Zeroes, 283](../problem-sets/move-zeroes.md) tests stable nonzeros, complete suffix and write costs. [Apply Operations, 2460](../problem-sets/apply-operations-to-an-array.md) tests sequential finalization before compaction. [Rotate Array](../problem-sets/rotate-array.md) tests a specified cyclic permutation rather than selection. All are real tasks with distinct entry/output contracts.

**What does the phrase two pointers prove?** Nothing by itself. I still need state meaning, a safe movement rule, termination and the final contract.

**Can a prefix-correct result still be wrong?** Yes, when the full suffix is required. [1,3,12,3,12] has the right retained prefix but is wrong for Move Zeroes.

**Why not zero-fill discarded records?** This code only represents literal numeric zeros. Record identity is additional information that a fill destroys.

[Arrays](../04-arrays/README.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
