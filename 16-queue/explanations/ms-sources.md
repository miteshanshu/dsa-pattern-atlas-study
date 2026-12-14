[Queue](../README.md) | [Repository root](../../README.md)

# Starting From Every Source

## What changes when the queue starts full

A walk from one start has one cell in the queue and grows outwards from it. A walk from many starts has every source in the queue before the first pass, so the first pass is already a whole ring of cells rather than a point. The rest of the walk is unchanged: read the width, take that many, queue what they can see.

The effect is that a cell's distance is measured to the nearest source rather than to a chosen one, and it costs no extra work: the queue does the comparing, because the source nearest to a cell is the first one whose ring reaches it.

## Why the sources go in together

- Queueing the sources one after another leaves them all at distance zero, so the rings they spread are one layer each and the first ring to arrive wins.
- Queueing one source and walking it to the end would answer the distance to that source only, and would have to be repeated for every other source.
- Marking each source as it is queued keeps a source from being queued again by a neighbour that reaches it later.

## What the counters show

- One source counted per cell that starts in the queue, so the lesson counts two.
- One enqueue per source plus one per cell turned, so the enqueues are the sources plus the fresh cells reached.
- One dequeue per cell taken, which ends equal to the enqueues.
- One layer per pass, with its width, which is where the widest layer and the minute count come from.

## What the counts show

On the lesson two sources and nine fresh cells give eleven enqueues and eleven dequeues over three layers, and the widest layer is five. A grid with no rotten cell counts no sources and no enqueues at all, and a grid that is already rotten counts four sources and one layer.

## Where it goes wrong

- Walking from one source and calling it the answer, which measures every other source's ring as well and reports a number that is too large.
- Forgetting to mark the sources, so the first ring queues them again and they are counted twice.
- Adding a source after the first pass has started, which gives that source a head start of zero minutes in a walk that has already counted one.

![Diagram: every source queued before the first minute](../diagrams/ms-sources.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every source queues at once"]
 A --> B["One layer is one minute"]
 B --> C["A cell is taken once"]
```

</details>
