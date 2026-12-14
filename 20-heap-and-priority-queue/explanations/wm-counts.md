[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Counting the halves without the marks

## The sizes decide which front is the median

The median is the front of the max heap when that heap holds one more value than the other, and the mean of both fronts when the two hold the same number. So the decision rests on the two counts, and a delayed value that still sits inside a heap is not in the window any more.

Counting it would make the max heap look larger than it is, and the median would then be read from one front when it should be the mean of both, or the other way round. That is the trap of this row: the marks have to be left out of the counts, not only out of the fronts.

## How the counts are kept

| Structure | What it counts | Why |
| --- | --- | --- |
| the heap | every value pushed, including the marked ones | that is what a heap does |
| the mark | the values that left and have not surfaced yet | one per removal |
| the count used | the heap minus its own marks | the values really in the window |

The mark is recorded against the heap that holds the value, which is decided by comparing the value with the front of the max heap just after the fronts have been tidied. That comparison is why the tidying comes first: a marked value at a front would otherwise answer the comparison itself.

## What the counts say in the lesson run

The run of eight values with a window of three makes twelve pushes, four moves and four skips. Five values left the window and four of them were thrown away at a front, so the raw heap sizes were ahead of the true window by up to four at a time, and the true counts are what every median in that run was read from.

![Diagram: the counts leave the marks out](../diagrams/wm-counts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count the two halves without the delayed values] --> B[The sizes decide which front is the median]
  B --> C[Delayed values still occupy a heap]
  C --> D[So the raw sizes would put the median on the wrong side]
```

</details>

## Where to read next

- [Why a value is marked instead of removed](wm-delayed.md)
- [The ledger of this row](../worked-examples/wm-ledger.md)
- [The guide this row reuses](../../patterns/two-heaps-lazy-deletion.md)
