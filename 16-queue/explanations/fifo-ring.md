[Queue](../README.md) | [Repository root](../../README.md)

# A Bounded Ring That Reuses Its Cells

## The shape

The block has a fixed length, and three numbers run it: `head`, the index of the oldest value; `size`, how many values are waiting; and the length itself, which never changes. There is no tail index, because the tail is where an offer writes and that is always `head + size`, wrapped by the length.

An offer writes at `(head + size) % values.length` and adds one to the size. A poll reads at `head`, moves the head on by one with the same modulo, and takes one off the size.

## Why the cells come back

The block is bounded, so an offer that arrives when the size equals the length has nowhere to write. It answers `false` and changes nothing. The next poll frees a cell, and the offer after that writes into it, which is why the same three cells serve an unbounded number of operations as long as the queue never holds more than three values at once.

On the lesson the block holds `5`, `9` and `2` and refuses `11`. Two polls later it takes `7` into the cell that `5` left, and the queue holds `2` and `7` in that order.

## Why there is no growth here

The row before this one doubled its block when it filled. This row refuses instead, because the row is about the operation contract rather than about the storage: a bounded queue is a real thing, and a caller that is told `false` can decide what to do about it.

The two behaviours are not in conflict. One class grows and one refuses, and the choice belongs to whoever creates the queue, not to the queue itself.

## The numbers

- An offer is one write, one modulo, one increment and one comparison.
- A poll is one read, one modulo and one decrement.
- The space is the capacity, whether or not the queue is full.

Because the size is kept rather than inferred, the ring never has to leave a cell empty as a marker, so a queue with capacity three really holds three values.

## Where it goes wrong

- Writing at the size instead of at `head + size`, which overwrites the front of the queue.
- Forgetting the modulo on the write, which walks off the block once the queue has wrapped.
- Refusing on `size == capacity - 1`, which wastes a cell for no reason.
- Growing on a refusal, which makes the capacity a suggestion.
- Leaving the head where it was when the queue empties, which is harmless here but wrong in a class that reuses the block by index.
- Counting a refused offer as a peak, which reports a size the queue never held.


![Diagram: the ring, the head and the size](../diagrams/fifo-ring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A bounded block with a head and a size"]
 A --> B["The wrap reuses the freed cells"]
 B --> C["A full block refuses, it does not grow"]
```

</details>
