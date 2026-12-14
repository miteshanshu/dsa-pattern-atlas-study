[Queue](../README.md) | [Repository root](../../README.md)

# Queue Implementation

## The row and what it asks

Chapter 15 ended with a container whose newest value leaves first. This chapter opens with the other rule: the oldest value leaves first. A queue keeps a sequence and hands it back in the order it arrived, which makes the two ends do different jobs, one for arrivals and one for departures.

The row's job is to keep those two ends cheap in both of the ways a sequence can be stored. An array with two indices does it without moving a value, and a chain with two references does it without ever copying one.

The row has two mapped techniques, [Array](../../patterns/array.md) and [Linked List](../../patterns/linked-list.md). Both already have guides, so this row reuses them and registers itself against them rather than creating a page.

## The four calls

- `offer` puts a value at the back.
- `poll` takes the value at the front, and refuses when there is nothing there.
- `peek` reads the front without removing it.
- `size` and `isEmpty` say how much is waiting.

The difference from a stack is one word: a stack's removal end is the same end as its insertion end, and a queue's is the other one.

## The array form

Three numbers run the block: `head`, `tail` and `size`.

- An offer writes at `tail`, then moves `tail` on by one with a modulo, so the tail wraps to the start of the block instead of running off the end.
- A poll reads at `head` and moves `head` on by one the same way.
- `size` is kept separately because `head == tail` cannot tell a full block from an empty one.

The modulo is what makes the block circular, and the circular shape is what lets the queue reuse the cells that earlier polls left behind. Without it, a queue that polled a thousand values would have to shift everything left, or waste the front of the block forever.

When the block is full, the offer doubles it and copies the values in queue order into the new block, starting at index zero, and resets `head` to zero and `tail` to the size. That reset is the re-heading: after a growth the queue is contiguous again, which is cheaper to read and easier to reason about.

## The chain form

Two references run the chain: `head` is the next value out and `tail` is where the next node goes.

- An offer appends a node at the tail. The first offer sets both references to the new node.
- A poll reads the head and moves `head` on to the next node.
- When the poll empties the chain, `tail` is cleared too, so the next offer starts a fresh chain instead of appending to a node nobody can reach.

Nothing is copied and nothing is resized, so the chain never pays a growth, but every value owns a node.

## What the row counts

Both forms report the same four numbers: the offers, the polls, the moves between ends, and the largest size the queue ever reached.

- The lesson offers `4`, `8`, `15`, peeks, polls once and offers `16`.
- Both forms peek `4` and poll `4`, then peek `8` after the fourth offer.
- Both forms report four offers, one poll, no moves and a peak size of three.
- The array's block is four cells holding three values, because the third offer grew it from two.

## What the answer has to keep true

- The order out is the order in, on the lesson and on a hundred values.
- Both forms agree with a plain `ArrayDeque` on thousands of random operations, in the tests and in the native harness.
- An empty queue refuses a poll and a peek instead of returning a value.
- A full array block doubles, copies in queue order and re-heads, and its capacity is never reported as its size.
- The peak size is the largest the queue ever held, not the size at the end.

## Where this goes next

The next row takes the two calls this row uses and pins down exactly what each promises: what an offer answers, what a poll answers, what a peek answers, and what an empty queue does with the last two.


![Diagram: two ends, one order](../diagrams/01-queue-implementation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values leave in the order they arrived"]
 A --> B["An offer writes at the tail"]
 B --> C["A poll reads at the head"]
 C --> D["Nothing else moves"]
```

</details>
