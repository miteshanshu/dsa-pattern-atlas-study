[Queue](../README.md) | [Repository root](../../README.md)

# The Circular Array and Its Three Numbers

## The shape

`ArrayQueue` keeps one `int[]` and three `int` fields. `head` is the index of the oldest value, `tail` is the index where the next offer writes, and `size` is how many values are in the queue. Every operation touches one index and the size.

An offer writes `values[tail]`, sets `tail = (tail + 1) % values.length`, adds one to the size and records the new peak. A poll reads `values[head]`, sets `head = (head + 1) % values.length`, takes one off the size and returns the value. Neither moves any other value.

## Why the modulo matters

A block with a head that only ever increases would run out of room after one pass, even with empty cells behind it. The modulo turns the block into a ring, so after the tail reaches the last cell it comes back to the first, and the cells that earlier polls freed are the cells the next offers fill.

On the lesson the block starts at two cells. The offer of `4` writes at index zero, the offer of `8` writes at index one and fills the block. The third offer has to grow first.

## Why the size is kept apart

With only `head` and `tail` the block cannot say whether it is empty or full: both states have the two indices equal. A separate size answers both questions in one read, and it also gives `isEmpty` and the peak without counting.

The alternative is to leave one cell empty as a marker, which wastes a cell and makes the capacity a lie. Keeping the size costs one integer and nothing else.

## The growth

When an offer finds `size == values.length`, `grow` allocates a block of twice the length and copies the values in queue order: the value at `head` goes to index zero, the next one to index one, and so on around the ring. Then `head` becomes zero and `tail` becomes the size.

Copying in queue order is what makes the new block readable from the front, and the re-heading is what makes the next poll a plain read at zero. A growth costs one copy per value held, which is the only operation in the class whose cost depends on how much is already in the queue.

On the lesson the block is four cells with three values after the fourth offer, and `head` is zero because the growth reset it.

## What it costs

- An offer is one write, one modulo, one increment, and a copy of every value only when the block is full.
- A poll is one read, one modulo and one decrement.
- A peek is one read.
- The space is the block's length, which is at most twice the peak size.

Doubling keeps the copying cheap in the average: a queue that offered a thousand values copied a total of about a thousand values across all its growths, not a thousand per growth.

## Where it goes wrong

- Growing after the write instead of before it, which writes past the end of a full block.
- Forgetting the modulo on the tail, which walks off the block after one pass.
- Copying from index zero instead of from `head`, which reorders the queue.
- Reporting `values.length` as the size, which counts cells that were never written.
- Keeping `head == tail` as the emptiness test, which reports a full block as empty.
- Leaving `head` where it was after a growth, so the values no longer start at the front.


![Diagram: head and tail on a ring](../diagrams/qu-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Head and tail walk one block"]
 A --> B["Both wrap with a modulo"]
 B --> C["A full block doubles once"]
```

</details>
