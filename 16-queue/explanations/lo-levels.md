[Queue](../README.md) | [Repository root](../../README.md)

# Reading the Width Before the Row

## What the size means at the start of a pass

At the moment a pass begins, the queue holds exactly one row and nothing else. Every node in it is at the same depth, because all of them were queued by nodes of the row before, and the row before was taken whole. So the queue's size at that instant is the width of the row about to come out.

Read that number into a local variable, loop that many times, and the pass cannot reach into the next row, however many children the nodes queue while it runs.

## Why the pass cannot be a plain while loop

- A while loop over an empty test takes whatever is at the front, including nodes queued a moment ago, so one pass would swallow every row at once and answer a flat list.
- Reading the size first and looping that many times closes the row exactly, because each take removes one node and each node adds at most two, both of which land behind the pass's own boundary.
- The size is the only thing that marks the boundary, which is why it is read once at the top rather than tested again inside.

## What the counters record

- One enqueue for the root and one for each child as it is queued.
- One dequeue for each node taken, so the dequeues and the enqueues end equal.
- One row per pass, with its width, which is how the widest row is known afterwards.

## What the counts show

On the lesson the passes read widths of one, two and two, and the counters end at five enqueues, five dequeues, three rows and a widest row of two. On a tree that leans left the widths are one, one and one, so the rows and the depth agree and the widest row is one. On a single node the whole walk is one pass of width one.

## Where it goes wrong

- Testing the queue for emptiness inside the pass instead of looping a fixed width, which merges the rows.
- Reading the size after the first take, which reports a width one short and leaves the last node of the row for the next pass.
- Writing the node's value after queueing its children, which is harmless for the rows but breaks the order a marker-based walk would depend on.

![Diagram: the width read first, the row taken whole](../diagrams/lo-levels.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the width first"]
 A --> B["Take exactly that many"]
 B --> C["The next row waits behind"]
```

</details>
