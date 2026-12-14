# Partition Array, decide what the returned number means

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## The idea I need first

Partitioning settles a relation between groups without sorting every group. That smaller promise is useful when a later step needs only a category border or one rank. The dangerous part is that several methods called partition return different things. A predicate boundary can equal the exclusive end. A pivot-final index names one fixed occurrence. A Hoare split separates two nonempty ranges and does not name a fixed pivot.

The source maps this row to Two-Pointer Partitioning. Read [opposite-end pointers](01-opposite-direction-two-pointers.md), [same-direction pointers](02-same-direction-two-pointers.md) and [DNF](14-dutch-national-flag.md). The earlier [binary guide](../../patterns/partitioning.md) and [array grouping lesson](../../04-arrays/notes/31-rearrange-by-sign-parity.md) remain unchanged. This occurrence adds selected-range contracts, three return meanings, duplicate progress and selection that consumes a split rather than a pivot rank.

## Start with a correct baseline

Suppose values below 4 must precede the others. A stable in-place baseline scans left to right. When a selected value arrives, save it, shift the false group right and insert it at its current border. [stableLessThan](../src/main/java/atlas/twopointers/PartitionContracts.java) does this. On [9,8,1,2], inserting 1 shifts 9 and 8, then inserting 2 shifts both again. Four shifts produce [1,2,9,8]. A false block followed by a true block gives quadratically many shifts. A grouped array still needs a linear scan but no shifts.

An output array gives stable linear grouping: count selected occurrences, then fill both regions in encounter order. That uses linear output storage. If relative order does not matter, swapping avoids shifting and the output buffer. This is a contract choice, not proof that stable linear constant-workspace partitioning is impossible.

## Range ownership before pointer movement

[PartitionContracts](../src/main/java/atlas/twopointers/PartitionContracts.java) validates a non-null int array and half-open [from,to) before writing. Outside cells never change. Empty ranges are valid for predicate grouping, including from=to=length. They are invalid for choosing an occurrence or rank. Hoare splitting needs at least two values because it promises two nonempty parts. Signed comparisons never subtract or negate keys.

All in-place operations retain the same array. Other references observe writes. Native judge methods trust their official domains; the library checks its own bounds. No method supports another thread editing the array during the call.

## One yes/no test, two inward borders

[from,left) is below threshold, [left,right) unknown and [right,to) at least threshold. If values[left] belongs left, advance left. Otherwise exchange it with --right. Its replacement is unknown, so leave left unchanged. Every iteration consumes one unknown occurrence. The [predicate pattern](../patterns/selected-predicate-boundary.md) gives the complete standalone template and proof.

For k=to-from there are exactly k threshold tests and one swap call per false occurrence, including self swaps. Time is Theta(k+1), auxiliary space O(1). All false returns from, all true returns to. Neither side is promised internally sorted or stable. Reading values[cut] without checking cut<to can be invalid.

## A pivot occurrence has another contract

[pivotFinal](../src/main/java/atlas/twopointers/PartitionContracts.java) copies the chosen value and moves its occurrence to the last slot. Scan every other selected cell. A boundary separates values strictly below pivot from scanned values at least pivot. Finally exchange the stored pivot into that boundary. Its index is now its sorted occurrence rank, because exactly that many selected occurrences are strictly smaller. Equal occurrences can occupy later ranks.

There are exactly k-1 comparisons, linear time and constant workspace. But a later loop can still be quadratic: strict-less partitioning on equal keys repeatedly fixes the pivot at the start and leaves k-1 values. The cost of one partition is not the cost of a whole sort or selection.

## A Hoare split does not fix a pivot

[hoareSplit](../src/main/java/atlas/twopointers/PartitionContracts.java) copies the FIRST selected value. Advance left at least once until value>=pivot, and decrease right until value<=pivot. Exchange the stopped values if left<right. Otherwise return right+1 as an exclusive left border. Both groups are nonempty, left values are <=pivot and right values >=pivot.

The [split pattern](../patterns/hoare-split-progress.md) proves safe scans and strict progress. Equality stops both scans, but their next pre-movement still advances them. On all-equal input the split is near-half. The [comparison](../comparisons/predicate-pivot-or-split.md) explains why this border cannot replace a pivot-final index.

The [compiled ledger](../worked-examples/partition-contract-ledger.md) runs each alternative from the same selected input. Different numbers and layouts can all be correct. Stable output is another valid layout, not the required layout for unstable methods.

## Selection consumes the split

[selectInPlace](../src/main/java/atlas/twopointers/PartitionContracts.java) converts a relative rank into one absolute wanted index. Move a uniformly sampled actual occurrence to the first slot before splitting. If wanted<cut keep [from,cut), otherwise [cut,to). Neither update skips a supposed fixed pivot. The active length strictly shrinks until one cell remains.

Expected linear work requires uniform random sampling. Worst-case work is quadratic; the iterative implementation uses constant auxiliary algorithm storage. The injected Random gives repeatable tests, not a guarantee that every supplied sequence behaves uniformly. The native 215 method uses ThreadLocalRandom.

## Boundaries, mistakes and revision

All true, all false, an absent external threshold, equal keys, duplicate extremes, singleton and empty end ranges test different contracts. A chosen pivot index must name an actual selected occurrence. A 100000-cell equal range tests duplicate progress. Invalid bounds, invalid pivot, invalid rank and null Random fail before writes.

The [tests](../src/test/java/atlas/twopointers/PartitionContractsTest.java) compare independent stable output, sorted occurrence multisets, every pivot occurrence and every rank. Group order alone misses lost items. A correct rank value alone misses writes outside the selected range.

Why leave left after a right swap? Its replacement is unknown. Why copy pivot? Its original cell may change. Why can Hoare scans omit inner bounds? An actual first pivot and exchanged stops provide sentinels; changing pivot placement needs another proof. Why does selection retain cut on the right? It names a border, not a fixed rank. What is not promised? Stability, internal sorting, balanced arbitrary splits or online acceptance.

A yes/no category request suggests one border. An order statistic needs cross-order and a shrinking rank interval. Three pivot classes suggest DNF. Stability, original-index output and alternation reject some of these contracts. The [practice route](../problem-sets/partition-contract-practice.md) covers Easy 905, Medium 215 and Hard 41. The last first filters nonpositive values, then marks presence. Partitioning alone does not find the missing value.

![Diagram: 15 partition array](../diagrams/15-partition-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What does the returned number certify?"]
 A --> B["ONE OPTION: predicate border<br/>true prefix, false suffix<br/>may equal either endpoint"]
 A --> C["OR: pivot-final index<br/>one occurrence at sorted rank<br/>exclude only that index"]
 A --> D["OR: Hoare split<br/>two nonempty ordered sides<br/>NO fixed pivot index"]
 B ~~~ C
 C ~~~ D
 D --> E["Use bounds from THAT contract<br/>Never exchange the return meanings"]
```

</details>

[Editable diagram](../diagrams/15-partition-array.mmd) | [SVG](../diagrams/15-partition-array.svg)
