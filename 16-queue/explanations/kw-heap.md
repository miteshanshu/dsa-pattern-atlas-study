[Queue](../README.md) | [Repository root](../../README.md)

# A Heap of Heads

## What the heap holds

The heap holds run indexes and nothing else. Every comparison reads the head of the run each index points at, so the heap is ordered by a value it does not store, which is the same shape the priority queue guide describes for any key that lives beside the item.

## Why the smallest head is at the root

- The heap keeps every parent no larger than its children, so the smallest key in the container is at the root.
- An offer appends at the end and sifts up, which moves a new head up while it is smaller than its parent.
- A poll takes the root, moves the last entry into it and sifts down, which restores the order along the one path that changed.
- Nothing else in the heap is ordered, and nothing needs to be, because only the root is ever read.

## Why the tie needs the run's index

- Two runs can hold the same head, and a heap that compares only the head would leave their order to the arrangement of the block.
- Comparing the run's index when the heads are equal gives the merge a fixed order, which is the run order.
- That order is what makes the merge stable, and it is why the comparison in this row reads two numbers rather than one.

## What the counters show

- One offer per run at the start, plus one per value that leaves a run with more behind it.
- One poll per value, because every value is taken exactly once.
- One comparison per step of a sift, which is why the comparisons are the logarithm of the runs per value.
- The peak is the number of runs, because a run is in the heap at most once.

## What the numbers say

On the lesson four runs are offered at the start, and the eleven values cost eleven polls. The offers are eleven, because each of the seven values that is not the last of its run is offered again after it is taken. The heap never holds more than four entries, and the comparisons come to twenty-nine.

## Where it goes wrong

- Storing values in the heap rather than run indexes, which loses the run the value came from and cannot advance anything.
- Comparing heads without a second key, so two equal heads can come out in either order and the merge stops being stable.
- Offering a run whose cursor is spent, which puts the largest int in the heap and stalls the merge behind it.
- Forgetting to offer the run again after taking a value, which stops the merge after one value per run.
- Reading the head after advancing the cursor, which skips the value that was just taken.

![Diagram: one head per run, the smallest on top](../diagrams/kw-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One head per run"]
 A --> B["A heap keeps the smallest"]
 B --> C["The spent run leaves"]
```

</details>
