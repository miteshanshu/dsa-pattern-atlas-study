[Queue](../README.md) | [Repository root](../../README.md)

# Priority Queue

## The row and what it asks

The four rows before this one released values in the order they arrived. This row drops that rule: the value that leaves first is the smallest or the largest, whichever the queue was built for. The container that keeps that promise cheaply is a heap, and the row's two mapped techniques are the two ways to read it, Min Heap and Max Heap.

A heap is not sorted. It keeps one promise about one cell, the root, and it keeps that promise with two sifts rather than a sort. The row is about what that single promise buys and what it costs.

## The two guides

The row's techniques are registered differently, and the difference matters for what this row writes.

- [Min Heap](../../07-sorting-algorithms/patterns/bounded-displacement-frontier.md) already had a guide from the sorting chapter, where a min heap holds a bounded frontier of candidates. This row reuses that page and registers itself against it.
- [Max Heap](../../patterns/max-heap.md) had no guide, so this row creates it: the page, its diagram and a template implementation taken from the row's own engine.

## What a heap keeps

A heap is a complete tree stored in a block. The cell at index `i` has its parent at `(i - 1) / 2` and its children at `2i + 1` and `2i + 2`, so the tree needs no links and no allocation. The only rule is that a parent is no larger than its children in a min heap, or no smaller in a max heap.

Two moves keep that rule:

- An offer writes at the end of the block and sifts up, swapping with its parent while it is out of order.
- A poll takes the root, moves the last value into it and sifts down, swapping with the smaller child while it is out of order.

Both moves walk one path from a leaf to the root or the other way, so both cost the height of the tree rather than its size.

## The lesson

Both heaps take the same six values, `5`, `3`, `8`, `1`, `9`, `2`, into a block that starts at four cells.

- The first four offers fill the block. The fifth offer finds it full, so the block doubles to eight cells and the offer continues; the sixth writes in the new half.
- The roots are the whole point: the min heap answers `1` and the max heap answers `9`.
- Draining the min heap answers `1`, `2`, `3`, `5`, `8`, `9`. Draining the max heap answers `9`, `8`, `5`, `3`, `2`, `1`.
- The min heap sifted up four times and the max heap three, which is the only count that differs: the same values arrive in the same order, and the two blocks settle differently.

Both heaps report six offers, six polls, four sift downs, fifteen comparisons, one growth and a peak size of six.

## What the answer has to keep true

- The root is the smallest or the largest value, whichever heap it is, at every moment.
- Every parent is ordered against its children, not against its grandchildren or its siblings.
- An offer and a poll each cost the height of the tree, so a thousand values cost about ten steps.
- The block grows by doubling and copies its cells in place, which keeps the tree's shape without moving any value.
- An empty poll refuses rather than answering a sentinel, and a capacity below one is rejected.
- Both heaps agree with a library priority queue on hundreds of random scripts, in the tests and in the native harness.

## Where this goes next

The next row builds a queue out of two stacks, which is the same trick from the other side: a container that is cheap at one end is used to make a container that is cheap at the other.


![Diagram: the smallest value at the root](../diagrams/05-priority-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The smallest value waits at the root"]
 A --> B["An offer sifts up"]
 B --> C["A poll sifts down"]
```

</details>
