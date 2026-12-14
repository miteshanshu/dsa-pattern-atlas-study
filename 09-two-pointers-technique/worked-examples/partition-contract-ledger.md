# One input, several correct partitions

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Same original selected input

The [compiled demo](../src/main/java/atlas/twopointers/PartitionContractsDemo.java) starts each method from [91,4,1,4,0,3,4,-91], selecting [1,7). The outside values are sentinels. Each alternative receives a fresh clone. Running methods successively on one array would hide which contract caused each state.

Selected values below 4 are 1,0,3. Every binary threshold method must therefore return absolute boundary 4, but need not put a required key there. The pivot-final call chooses the occurrence initially at index 1. Hoare returns a cross-order border, not a rank.

## Actual Java 17 output

```text
binary=Boundary[index=4, comparisons=6, swapCalls=3]
[91, 3, 1, 0, 4, 4, 4, -91]
pivotFinal=Boundary[index=4, comparisons=5, swapCalls=5]
[91, 1, 0, 3, 4, 4, 4, -91]
hoare=Boundary[index=5, comparisons=8, swapCalls=2]
[91, 4, 1, 3, 0, 4, 4, -91]
stable=StableBoundary[index=4, classifications=6, shiftedCells=5]
[91, 1, 0, 3, 4, 4, 4, -91]
rank3=4
```

The primitive selection result 4 is the fourth-smallest selected occurrence. Seed 15 makes the demo repeatable; it does not make every intermediate group sorted. The demo's output is checked against the text rather than transcribed from an imagined run.

## Follow the alternatives separately

For binary grouping, left=1,right=7. Swap the first 4 with the last selected 4, right=6. Swap that 4 with 3 at index 5, right=5. Consume 3 and 1, left=3. Exchange its 4 with 0 at index 4, right=4. Consume 0 and finish. Six comparisons and three swap calls classify six occurrences. Both sentinels survive.

For pivot-final, first move the chosen 4 to the last selected slot, exchanging equal keys. Scan indices 1 through 5. Move 1 into the first true position, 0 into the second and 3 into the third. Final placement fixes 4 at index 4. Five comparisons, three scan swaps and two pivot-placement swaps explain the counters. Self swaps count too.

For Hoare, the first equal stops exchange the two outer 4s. Next stops at absolute indices 3 and 5 exchange 4 and 3. Then left passes 0 at index 4 and stops on 4 at 5, while right stops on 0 at 4. Return cut=5. Values in [1,5) are <=4 and in [5,7) >=4. Nothing at the cut is excluded as already fixed.

For stable rotation, consume the first false 4. Inserting 1 shifts one false value. Inserting 0 before two false values shifts two cells. Inserting 3 shifts those two again. Five shifts retain true order 1,0,3 and false order 4,4,4. Equal scalar keys hide false-group identities here; the [comparison](../comparisons/predicate-pivot-or-split.md) uses distinct values to expose reversal.

## What the output does not establish

Binary and pivot-final happen to return the same number here. Stable rotation and pivot-final happen to produce the same layout. Neither coincidence equates their guarantees. On another input a predicate border may be the exclusive end; a pivot-final index cannot be that end. Hoare always splits a length>=2 range into nonempty sides.

The [tests](../src/test/java/atlas/twopointers/PartitionContractsTest.java) check every short selected range, pivot occurrence and rank, full-int ranges and large equal inputs. Independent oracles compare separate sorted occurrence multisets and outside sentinels. Counter totals are not runtime benchmarks or online verdicts. Return to the [main lesson](../notes/15-partition-array.md) and state the postcondition before choosing recursive bounds.

![Diagram: partition contract ledger](../diagrams/partition-contract-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same ORIGINAL range<br/>[4,1,4,0,3,4], pivot/threshold 4"]
 A --> B["OPTION binary<br/>[3,1,0 | 4,4,4]<br/>absolute boundary 4"]
 A --> C["OR pivot-final<br/>[1,0,3 | 4 | 4,4]<br/>fixed absolute index 4"]
 A --> D["OR Hoare<br/>[4,1,3,0 | 4,4]<br/>absolute split 5"]
 A --> E["OR stable rotation<br/>[1,0,3 | 4,4,4]<br/>boundary 4, five shifts"]
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>

[Editable diagram](../diagrams/partition-contract-ledger.mmd) | [SVG](../diagrams/partition-contract-ledger.svg)
