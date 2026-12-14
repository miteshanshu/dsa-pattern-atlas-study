[Queue](../README.md) | [Repository root](../../README.md)

# The Chain With Two References

## The shape

`NodeQueue` keeps two references, `head` for the next value out and `tail` for where the next node goes, plus a size and the same counts. Each node holds one value and one link to the node behind it.

An offer builds a node and hangs it off the tail: `tail.next = node`, then `tail = node`. A poll reads the head's value and moves `head = head.next`. Both operations write two links at most and never look at anything else.

## The two cases that need care

The first offer is the case where the chain does not exist yet: both references are null, so the new node becomes the head and the tail at once. Without that branch the offer would follow a null link.

The last poll is the case where the chain disappears: the head moves to null, and the tail has to be cleared with it. A tail left pointing at the node that was just removed would make the next offer append to a node nothing can reach, and the queue would lose every value after it.

## Why nothing is copied

The chain has no block to fill, so it has no growth and no re-heading. The cost of an offer is one node and two link writes, and the cost of a poll is one link write. The memory is one node per value held, which is more than the array needs per value, and it is paid back by never copying.

The array's peak block holds up to twice what the queue held, and the chain holds exactly what the queue holds. That is the trade: the array is cheaper per value and copies at growths, the chain is dearer per value and never copies.

## The order

The head is the oldest value because every offer appends at the tail and every poll removes from the head. Nothing else can reorder the chain, which is why the class needs no sorting, no shifting and no index arithmetic.

## What it costs

- An offer is one allocation and two link writes.
- A poll is one read and one link write, plus the tail clear on the last value.
- A peek is one read.
- The space is one node per value, with two references per node.

## Where it goes wrong

- Forgetting to clear the tail on the last poll, which loses every later value.
- Appending at the head instead of the tail, which reverses the order.
- Moving the tail on every poll, which leaves the queue with no end to append at.
- Reading `head.next` before saving the value, which loses the value being polled.
- Assuming the chain has a capacity, which it does not, so the size has to be kept by hand.


![Diagram: the head leaves, the tail arrives](../diagrams/qu-chain.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The head is the next value out"]
 A --> B["The tail is where the new node goes"]
 B --> C["A poll moves the head one link"]
```

</details>
