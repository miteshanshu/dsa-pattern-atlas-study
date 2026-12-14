# A complete fixed-window ledger

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## One input, several statistics

Use values [1,2,1,3,-2,3] and width 3. Indices are 0 through 5. The full-window starts are 0,1,2,3, so four answers are required. I track sum, positive frequencies, distinct values and values occurring exactly once. The [demo](../src/main/java/atlas/window/FixedWindowDemo.java) runs this exact input.

## Build the first full window

Insert index 0 with value 1. The partial sum is 1 and the map is 1:1. Insert index 1 with value 2. The partial sum is 3 and counts are 1:1,2:1. Insert index 2 with value 1. The partial sum becomes 4 and counts are 1:2,2:1. Only now is the width 3, so the first result can be observed.

For [0,3), sum is 4, distinct count is 2 and singleton count is 1. The repeated value 1 is one distinct key, not two. It is not a singleton. The only singleton is 2.

## Move from start 0 to start 1

Incoming right is index 3, so outgoing is right-k=0. Remove one occurrence of 1, changing its count 2 to 1 and sum 4 to 3. This creates a new singleton 1 without changing distinct count. Insert value 3 from index 3, changing sum 3 to 6 and adding key 3 with count 1.

The observed [1,4) is [2,1,3]. All three values occur once. Sum is 6, distinct is 3 and singletons is 3. The intermediate two-position state was never emitted as a full-window result.

## Move from start 1 to start 2

Incoming right is index 4, so outgoing is index 1, value 2. Its count 1 becomes zero, so delete key 2. Sum changes from 6 to 4. Insert -2, creating a new key and reducing sum to 2. The [2,5) block is [1,3,-2], with three distinct values and three singletons.

A negative incoming value does not make the block invalid. Fixed width determines membership. There is no threshold-driven decision to repair here.

## Move from start 2 to start 3

Outgoing index 2 contains 1. Delete its now-zero key and change sum 2 to 1. Incoming index 5 contains 3, whose count increases from 1 to 2, changing sum to 4. The [3,6) block is [3,-2,3]. Distinct count is 2 and singleton count is 1. The value -2 is the singleton.

There is no incoming index 6. The scan stops after observing the start 3 block, which is the last legal start n-k. No attempt is made to access the exclusive boundary as a live position.

## Read the final sequence

| Start | Sum | Keys | Once |
| --- | --- | --- | --- |
| 0 | 4 | 2 | 1 |
| 1 | 6 | 3 | 3 |
| 2 | 2 | 3 | 3 |
| 3 | 4 | 2 | 1 |

The largest distinct-eligible sum is 6 from start 1. Start 2 is also eligible but sums to 2. Starts 0 and 3 have repeated values and are not eligible. The general API returns OptionalLong[6], not an integer zero used as a guess for absence.

## Same value in, same value out

For [4,2,4,4] and k=3, the first block [4,2,4] has counts 4:2,2:1 and sum 10. The outgoing 4 decreases its count to 1. The incoming 4 increases it back to 2. The next block [2,4,4] has the same statistics. Boundaries still moved from [0,3) to [1,4).

This is why I do not update an answer halfway through a slide. The temporary singleton count after removal is different, but that temporary state does not describe a complete candidate block.

## Negative and empty-answer boundaries

For [-4,-1,-9] and k=2, both blocks have distinct values. Their sums are -5 and -10, so the maximum is -5. Initializing the best result to zero without a found flag would invent an answer. For [3,3] and k=2, there is no eligible distinct block. These two situations must not return the same general result.

Width 1 makes every nonempty block distinct. Width n has one state. Width larger than n gives no state. The [core tests](../src/test/java/atlas/window/FixedWindowTest.java) check these contracts, full-int arithmetic, unchanged input and independent rebuilt statistics.

## Costs and revision

This six-element example makes six insertions and three removals. In general, fitting width gives n insertions and n-k removals. Expected time is O(n) with the frequency map, live map space is O(min(k,d)) and returning every row adds O(n-k+1) space. The [comparison](../comparisons/fixed-width-prefix-and-validity.md) explains when that saved state should be replaced by another structure.

Before moving on, reconstruct the second row from the first without rebuilding the block. Explain why key 1 stays after one occurrence leaves. Then give the distinct and singleton counts for [1,1,2,2]. They are 2 and 0, respectively. A correct sum alone would not catch that statistic mix-up.

## Visual reasoning

![Diagram: A complete fixed-window ledger](../diagrams/fixed-window-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["start 0: [1,2,1]<br/>sum 4, distinct 2, once 1"] -->|remove 1, add 3| B["start 1: [2,1,3]<br/>sum 6, distinct 3, once 3"]
 B -->|remove 2, add -2| C["start 2: [1,3,-2]<br/>sum 2, distinct 3, once 3"]
 C -->|remove 1, add 3| D["start 3: [3,-2,3]<br/>sum 4, distinct 2, once 1"]
```

</details>

[Editable diagram](../diagrams/fixed-window-ledger.mmd).
