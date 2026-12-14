[Queue](../README.md) | [Repository root](../../README.md)

# The Inbox and the Outbox

## The shape

`StackQueue` holds two `IntStack` values and four counters. The stacks are named for what they do: the inbox takes arrivals, and the outbox holds the values that are ready to leave. The counters are the offers, the polls, the peeks and the transfers.

The size is the two stack sizes added, because a value is in exactly one of them at any moment. There is no third place for a value to sit.

## Why the outbox has to be the oldest on top

A stack gives back the last value that went in. The inbox therefore gives back the newest value first, which is the wrong end for a queue. Turning the inbox over reverses it: the value that arrived first ends up on top of the outbox, so reading the outbox gives the oldest value.

That is the whole mechanism. The queue is not faster than a stack; it is a stack read at the right end after one reversal.

## Why the turn happens only when the outbox is empty

If the queue turned the inbox over while the outbox still held values, the newer values would land on top of the older ones and the next poll would answer a value that arrived later. The emptiness test is what keeps the order.

It also keeps the cost down. A turn moves every value in the inbox, so a turn on a nearly empty outbox would move values that did not need moving yet, and a value could cross more than once.

## The lesson, in the two stacks

- Offers of `1`, `2`, `3`: the inbox holds `1`, `2`, `3` with `3` on top. Outbox empty.
- First poll: the outbox is empty, so the turn pushes `3`, then `2`, then `1`, which leaves `1` on top. The poll answers `1`.
- Offer `4`: the inbox holds `4`.
- Peek: answers `2`, the top of the outbox.
- Polls: `2`, then `3`, and the outbox is empty again. The next poll turns the inbox over, which is one value, and answers `4`.

The counters end at four offers, four polls, one peek and four transfers, and each stack reports four pushes and four pops.

## What it costs

- An offer is one push, so it costs the growth of the block at worst.
- A poll is one pop, plus a turn when the outbox is empty.
- A turn is one push and one pop per value in the inbox, and each value is turned at most once in its life.
- The average cost of a poll over a long run is constant, because the turns are paid for by the offers that filled the inbox.

## Where it goes wrong

- Turning the inbox over while the outbox still holds values, which puts newer values on top of older ones.
- Turning only part of the inbox, which leaves the oldest value buried.
- Reporting the inbox size as the queue size, which ignores the values waiting in the outbox.
- Counting a turn on every poll, which reports a cost the queue never pays.
- Answering a sentinel from an empty poll, which cannot be told apart from a real value.
- Copying the inbox into a block and re-heading it, which is a queue in a block rather than a queue in two stacks.


![Diagram: the two stacks and their rule](../diagrams/tq-inbox.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The inbox takes every offer"]
 A --> B["The outbox holds the oldest on top"]
 B --> C["A value crosses once"]
```

</details>
