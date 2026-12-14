[Queue](../README.md) | [Repository root](../../README.md)

# Circular Queue

## The row and what it asks

The two rows before this one kept a queue in a block and reused the cells that polls freed. This row makes that reuse the subject: the block is a ring, every index move is a modulo, and the queue is full or empty by its size rather than by where its two indices happen to sit.

The row has one mapped technique, [Modular Indexing](../../patterns/modular-indexing.md). The guide already exists from an earlier chapter, so this row reuses it and registers itself against it rather than creating a page.

## What the modulo does

An index that only ever increases runs off the end of a block after one pass. A modulo brings it back: `(index + 1) % length` is the next cell, and after the last cell comes the first one again.

Three moves cover the whole row:

- The next cell, which is a step of one.
- A step of `k` cells, which is `(index + k) % length`.
- The distance from one cell to another going forward, which is `(to - from + length) % length`.

The distance is the one that is easy to get wrong, because going forward from index `2` to index `1` in a block of four is three steps, not minus one.

## The queue on a ring

The block keeps a `head`, a `tail` and a `size`. An offer writes at `tail` and moves the tail on by one, a poll reads at `head` and moves the head on by one, and both moves are the modulo.

The size is what makes the ring readable. With only a head and a tail the queue cannot say whether it is empty or full, because both states have the two indices equal. The size answers both questions, and it also means no cell has to be left empty as a marker.

## The lesson

The ring has four cells.

- Offer `10`, `20`, `30` and `40`. Each write moves the tail one cell on, and the fourth write moves it from three back to zero, which is the ring's first wrap.
- Offer `50`. The size equals the length, so the offer is refused and nothing is written.
- Peek answers `10`.
- Poll answers `10` and moves the head to one, then poll answers `20` and moves the head to two.
- Offer `50`. The tail is still at zero, which is the cell the fourth write filled and the head has since passed, so the write lands there and the tail moves to one.
- Peek answers `30`, which is the oldest value still waiting.

The counts are five accepted offers, one refusal, two polls, two peeks, a peak size of four and one wrap.

## What the answer has to keep true

- The order out is the order in, across repeated wraps.
- The head and the tail are always inside the block, and the tail is `head + size` wrapped by the length.
- A full ring refuses an offer and an empty ring refuses a poll and a peek.
- The wraps are counted, because the wrap is the operation this row exists to show.
- The ring agrees with a plain deque on hundreds of random scripts, in the tests and in the native harness.

## Where this goes next

The next row gives the ring a second open end, so a value can leave from the back as well as the front, and the modular moves have to keep both ends apart.


![Diagram: the block used as a ring](../diagrams/03-circular-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The block is used as a ring"]
 A --> B["Every move is a modulo"]
 B --> C["A full ring refuses an offer"]
 C --> D["Freed cells come back in order"]
```

</details>
