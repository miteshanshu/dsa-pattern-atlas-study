[Queue](../README.md) | [Repository root](../../README.md)

# The Block and the Chain

## The same four calls, two costs

Both forms answer the same four calls in the same order, and both refuse a poll on an empty queue. They differ in what an operation writes and in what the queue owns.

## The block

- One `int[]`, a head index, a tail index and a size.
- An offer is one write and a modulo; a poll is one read and a modulo.
- The block is at most twice the peak size, so a queue that held a thousand values may own a block of two thousand cells.
- A growth copies every value once and re-heads the queue, which is the only cost that depends on what is held.
- The values sit next to each other in memory, so reading them in order is quick.

## The chain

- One node per value, a head reference and a tail reference.
- An offer is one allocation and two link writes; a poll is one link write.
- The memory is exactly what the queue holds, plus a link per value.
- There is no growth and no copy, so no operation depends on the queue's size.
- The nodes are scattered, so reading them in order follows a link each time.

## The lesson, both ways

The lesson offers `4`, `8`, `15`, peeks, polls once and offers `16`.

- The block starts at two cells, grows once to four, and ends with three values at `head` zero.
- The chain starts empty, ends with three nodes, and its head has moved past the node that held `4`.
- Both report four offers, one poll, no moves and a peak of three, because the counts describe the queue rather than the storage.

## When to choose which

Choose the block when the queue's size is roughly known, when the values should sit together in memory, and when a doubling copy is acceptable. Choose the chain when the queue is long, when it grows and shrinks unpredictably, and when no operation may ever copy.

There is a third choice worth naming: the library's `ArrayDeque` is a ring of references that grows by doubling, so it behaves like the block and needs no code. The row keeps both hand written forms because the counts are the lesson, and it uses the library deque in the oracle that checks them.

## The stack, one line away

A queue and a stack are the same two ends with different rules about which one is used. Move every poll to the back and the same block is a stack; that is exactly what chapter 15 built, and it is why the array form here has a tail at all.


![Diagram: one block, one chain, one order](../diagrams/qu-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The array owns one block"]
 A --> B["The chain owns one node per value"]
 B --> C["Both release the oldest first"]
```

</details>
