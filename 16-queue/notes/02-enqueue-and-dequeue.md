[Queue](../README.md) | [Repository root](../../README.md)

# Enqueue & Dequeue

## The row and what it asks

The row before this one built a queue two ways. This row takes the four calls that use it and pins down what each one promises, because a queue is only useful when every caller knows what an offer, a poll and a peek answer and what an empty or full queue does with them.

The row has one mapped technique, [FIFO Operations](../../patterns/fifo-operations.md), and it had no guide before it, so this row creates the guide and its diagram.

## The four calls and their answers

- `offer` puts a value at the back and answers whether the queue took it. A bounded queue can refuse, and a refusal is an answer, not an error.
- `poll` removes the value at the front and answers it. An empty queue has nothing to answer, so the call refuses loudly instead of returning a value that could be real data.
- `peek` answers the value at the front and changes nothing.
- `size` and `isEmpty` say how much is waiting, and neither changes the queue.

The contract is the whole row. A queue that answers `-1` for an empty poll cannot be told apart from a queue holding `-1`, and that is the mistake the row is written to prevent.

## The lesson

The queue has room for three values.

- Offer `5`, `9` and `2`. Each is taken, and the queue is full.
- Offer `11`. The queue is full, so the offer is refused and the size stays three.
- Peek answers `5`, which is the oldest value.
- Poll answers `5`, and the next poll answers `9`.
- Offer `7`. The queue now has room again, because two polls freed two cells, and the value is taken at the back.
- Peek answers `2`, which is the oldest value still waiting.
- Poll answers `2`, then `7`, and the queue is empty.
- A poll on the empty queue refuses.

The counts for the lesson are four accepted offers, one refusal, four polls, two peeks and a peak size of three.

## Why the order is the whole point

Every answer above follows from one rule: a value leaves in the order it arrived. The peek after the fourth offer answers `2` and not `7`, because `2` arrived earlier even though `7` was written more recently. That is the difference from a stack, where the newest value would leave first, and it is why the two containers are never interchangeable.

## What the answer has to keep true

- The order out is the order in, on the lesson and on a hundred and twenty values across repeated wraps.
- A full queue refuses an offer instead of growing, and its size stays at its capacity.
- An empty queue refuses a poll and a peek, and the refusal is an exception rather than a sentinel value.
- The counts separate accepted offers from refused ones, so a refusal cannot hide inside a total.
- The ring agrees with a plain deque on hundreds of random scripts, in the tests and in the native harness.

## Where this goes next

The next row turns the same ring into a fixed size circular queue with its own index arithmetic, where the wrap is the subject rather than a detail of the implementation.


![Diagram: the four calls and their answers](../diagrams/02-enqueue-and-dequeue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Work leaves in the order it arrived"]
 A --> B["Enqueue writes at the back"]
 B --> C["Dequeue reads at the front"]
 C --> D["Each answer is the contract"]
```

</details>
