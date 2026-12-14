# Hoare split, a boundary without a fixed pivot

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Recognition and exact preconditions

Use this split when two cross-ordered nonempty ranges are useful and no finished equal interval is required. The [implementation](../src/main/java/atlas/twopointers/PartitionContracts.java) uses [from,to), at least two cells and a copy of values[from]. Pivot placement matters. Merely copying values[to-1] without moving it can produce cut=to and an unchanged recursive interval.

This is an alternative to [binary grouping](selected-predicate-boundary.md), pivot-final partition and [DNF](../notes/14-dutch-national-flag.md), not a sequence of all three. The [main note](../notes/15-partition-array.md) supplies range validation and ownership.

## Why the unbounded inner scans stay inside

Set left=from-1,right=to. Advance left before testing value<pivot. Decrease right before testing value>pivot. The first left scan stops at the original pivot occurrence. The first right scan cannot pass it. Both indices therefore access selected cells.

When left<right, stops satisfy values[left]>=pivot and values[right]<=pivot. Exchange them. The left stop becomes safe for the left group and the right stop safe for the right group. Next iteration advances both positions before testing again. The exchanged right stop, a value>=pivot, blocks a later left scan. The exchanged left stop similarly blocks a right scan. Those sentinels remain ahead of their scans, preventing escape.

Equal keys stop both tests immediately, but an exchange is followed by index movement. Thus equality cannot freeze the loop. The gap shrinks after every exchange. When left>=right, return cut=right+1.

## What is proved at termination

[from,cut) contains only values<=pivot, [cut,to) only values>=pivot. Settled scanned regions and stopped values cover both sides. If the pointers coincide, that meeting value equals pivot. Therefore every left value is no greater than every right value.

The cut is strict: from<cut<to. If the first scans cross, left=right=from, giving cut=from+1. Otherwise an exchange happened. Subsequent pre-movement ensures left>from and right<to-1 before crossing, while sentinels keep right>=from. Both sides are nonempty. That is the consumer's progress certificate, not the physical position of the old pivot occurrence.

On [3,1,2], the first exchange gives [2,1,3]. Next scans cross with right=1, cut=2. The original pivot 3 is at index 2, which is the start of the right group. No element at cut has been declared fixed. Using a pivot-final recurrence would silently change the certificate.

## Selection keeps one side, not one pivot

For a wanted absolute ascending rank, retain [from,cut) when wanted<cut, otherwise [cut,to). Cross-order divides sorted ranks at exactly the left count. Duplicates may occupy both sides, but each occurrence still contributes one rank. Both intervals shrink. A singleton contains the answer. Discarded groups remain cross-ordered around it, giving the final rank certificate.

The library samples a random active occurrence, moves it to from and invokes this exact first-pivot split. The [215 native solution](../solutions/hoare-select-215.md) uses that contract. The reusable method checks rank and an injected Random before mutation. A supplied deterministic or adversarial random source does not establish uniform sampling merely because its type is Random.

## Dry run and complexity

For [4,1,4,0,3,4], pivot 4. First stops 0 and 5 are equal; exchange. Next stops 2 and 4 hold 4 and 3; exchange to [4,1,3,0,4,4]. Next left passes 0 at index 3 and stops at 4; right stops at 3. Return cut 4, leaving four values<=4 and two>=4. No unique final pivot rank is claimed.

Each scan moves only inward. Total key comparisons are at most k+2 here; swap calls at most floor(k/2). The partition is Theta(k) time and O(1) space. Iterative selection repeats partitions on one side. Under uniform actual-occurrence sampling its expected total work is O(k), with O(k^2) worst-case time. It allocates no recursive stack. All-equal input gives near-half splits here, while DNF finishes the whole equal interval at once.

## Common mistakes and checks

Non-strict comparisons can run past equal sentinels. Removing pre-movement can exchange equal keys forever. Reading pivot through a changing array cell changes the relation midway. A singleton cannot meet the two-nonempty-side promise. The old pivot being somewhere in the result does not establish its final position.

The [tests](../src/test/java/atlas/twopointers/PartitionContractsTest.java) enumerate short ranges and every rank, require strict cuts and outside sentinels, then compare against an independent sort. The [comparison](../comparisons/predicate-pivot-or-split.md) and [practice](../problem-sets/partition-contract-practice.md) contrast this certificate with grouping and presence marking.

![Diagram: hoare split progress](../diagrams/hoare-split-progress.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Copy FIRST selected value<br/>left=from-1, right=to"] --> B["Advance left at least once<br/>stop on value >= pivot"]
 B --> C["Decrease right at least once<br/>stop on value <= pivot"]
 C --> D{"left >= right?"}
 D -->|Yes| E["Return cut=right+1<br/>from < cut < to<br/>NO fixed pivot index"]
 D -->|No| F["Exchange stopped values<br/>left gets <= pivot<br/>right gets >= pivot"]
 F --> B
 E --> G["Selection keeps ONE side<br/>wanted < cut: [from,cut)<br/>otherwise: [cut,to)"]
```

</details>

[Editable diagram](../diagrams/hoare-split-progress.mmd) | [SVG](../diagrams/hoare-split-progress.svg)
