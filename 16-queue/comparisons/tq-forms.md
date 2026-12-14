[Queue](../README.md) | [Repository root](../../README.md)

# Two Stacks, One Block and a Library Queue

## Three ways to keep a queue in order

All three answer the oldest value first. They differ in what they cost per call, and in how much of the work is spread out.

## Two stacks

- The inbox takes every offer, and the outbox serves until it empties.
- An offer is one push. A poll is one pop, plus a turn when the outbox is empty.
- The worst poll is linear and the average poll is constant, because each value crosses once.
- The container grows with the values, so there is no ceiling to refuse.

## One block with a head and a tail

- A head index, a tail index and a size, with the tail wrapping by a modulo.
- An offer and a poll are each constant in the worst case, with no transfer anywhere.
- A full block refuses rather than growing, or doubles and re-heads if it grows.
- The values sit in arrival order in the block, so the layout says what the order is.

## The library queue

- The container grows and answers both ends in constant time.
- There is no turn to arrange and no transfer count to reason about.
- The mechanism is the library's, so the code says less about what the queue costs.
- It is the reference the two-stack queue is checked against in the tests.

## The lesson, all three

The lesson offers `1`, `2`, `3`, polls once, offers `4`, peeks, then polls three more times.

- The two-stack queue answers `1`, `2`, `3`, `4` with four transfers in all, three of them on the first poll.
- A block with a head and a tail would move nothing and would answer the same order, because the values never need reversing.
- A library queue would answer the same order without a transfer count at all.

## Choosing between them

Choose two stacks when a stack is what the surrounding system gives, such as a call stack or a pair of existing stack objects, and the queue is a small adapter over them. Choose a block when the queue is the point and the worst case matters. Choose the library queue when the mechanism is not the lesson.

## One line about the stack

The row after this one builds a stack out of queues, and the expensive call moves from the poll to the offer. The accounting is the same shape with the two ends swapped.


![Diagram: three containers, one order](../diagrams/tq-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two stacks cost one move per value"]
 A --> B["One block costs one index per call"]
 B --> C["Both answer oldest first"]
```

</details>
