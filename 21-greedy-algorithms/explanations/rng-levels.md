[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why every level is a range

## The question

The fewest jumps looks like a shortest path question, and the usual answer to a shortest path is a queue: put the start in, expand it, count the rounds. The row answers it with one walk and no queue, and the reason is that each round of that search covers a range of indexes with no gaps.

## The first level

Level zero is the first index alone. From it the reading can land on any index up to its jump length, so level one is every index from 1 up to that length. That is a range, and it begins exactly where level zero ends.

## The step

Suppose level k is a range from some index to the end of the level. Every index in that range can be jumped from, and each offers a range of its own starting at itself. The union of those ranges is a range too, because each one starts inside the level and they all overlap through the level's own indexes. So level k plus one is a range, and it begins at the index after the end of level k.

That is the whole argument, and it is the same shape as the previous row's: a union of overlapping stretches is a stretch. The difference is that the row now needs the boundaries between levels, not only the final end.

## Why no queue is needed

A queue is a way of keeping track of which indexes are in the current round and which are in the next. Here the rounds are contiguous and they follow one another, so the boundary between them is a single number: the end of the current level. The walk moves through the indexes in order, raises the furthest reach with each one, and when it arrives at the level's end it knows every index of that level has been read. That is a queue's work done by an index and a counter.

## What the ranges look like

On 2, 3, 1, 1, 4 the levels are 0 to 0, 1 to 2 and 3 to 4. The reading prints them as ranges, and the printed list is the shortest-path search written out: three levels, so two jumps, and every index of the array sits in exactly one of them.

![Diagram: Each level is a range and the ranges are contiguous](../diagrams/rng-levels.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Level zero is the first index] --> B[Level one is the stretch it reaches]
  B[Level one is the stretch it reaches] --> C[Level two is the union of those stretches]
  C[Level two is the union of those stretches] --> D[The ranges are contiguous]
  D[The ranges are contiguous] --> E[No queue is needed]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/08-jump-game-ii.md)
- [Why the furthest reach cannot count the jumps](rng-count.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
- [The ledger of this row](../worked-examples/rng-ledger.md)
