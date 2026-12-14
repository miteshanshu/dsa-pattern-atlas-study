[Queue](../README.md) | [Repository root](../../README.md)

# Where One Row Ends

## The boundary is a count, not a marker

A tree has no cycles, so nothing has to be marked. The only thing a level walk has to keep apart is one row from the next, and there are two honest ways to do it: keep a count of how many nodes belong to the row being taken, or put a marker in the queue after each row.

The count is what this row's walk uses, because the queue already knows it: the size at the top of a pass is the row's width.

## Why the children land in the right place

- Every node queued during a pass is a child of a node in that pass, so it belongs to the row after it.
- The queue hands out the oldest node first, and the children of the whole pass are newer than every node still waiting, so they sit behind the pass's own boundary and come out together next time.
- That is why the rows come out in depth order without any sorting: the queue's arrival order is the depth order.

## A marker instead of a count

- Queue the root, then queue a marker that stands for the end of the first row.
- Take nodes until the marker comes out, queueing their children behind it.
- When the marker comes out, close the row and queue another marker if anything is waiting.
- The marker version needs a sentinel value and one extra queue entry per row, and it ends when the queue empties after a marker with nothing behind it.

Both versions cost the same in the end, one entry per node plus one per row, and the count version reads the size instead of holding a value that cannot be a real node.

## What ends the walk

The walk ends when the queue is empty at the top of a pass, which happens after the last row has been taken and has queued no children. A leaf queues nothing, so a tree of one node ends after its only pass, and an empty tree never enters a pass at all.

## Where it goes wrong

- Adding the marker before the children of the row, which closes the row one node early.
- Ending the walk on an empty row rather than on an empty queue, which answers a trailing empty row.
- Mixing the two ways, counting a width and also holding a marker, which closes rows twice as often as it should.

![Diagram: the boundary between one row and the next](../diagrams/lo-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One level in the queue"]
 A --> B["Its children form the next"]
 B --> C["An empty queue ends it"]
```

</details>
