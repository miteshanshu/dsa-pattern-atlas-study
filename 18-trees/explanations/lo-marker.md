[Trees](../README.md) | [Repository root](../../README.md)

# The marker form

## A marker ends a level

The marker form puts a marker in the queue after the last node of each level. Nodes are taken out and read until the marker comes out, which means the level has ended; then a new marker is pushed behind the children that are already waiting, and the next level begins.

On the lesson tree the queue starts with one and a marker. One is read and its children go in behind the marker. The marker comes out, so the first level is closed and a new marker is pushed. Two and three are read, their children go in, and the marker closes the second level the same way.

## What it costs

The walk visits six nodes and pushes three markers, one per level, and its queue holds at most four entries, because the marker shares the queue with the nodes. The extra entry is the price of not having to count.

The marker needs a value the node type does not use, which is why the queue here is one that accepts an empty entry. A language without one has to wrap the entry or keep a separate flag, which is where the size form is simpler.

## Where it goes wrong

- Forgetting the marker after the last level, so the final level is never closed.
- Pushing a marker when the queue is already empty, which adds an empty level at the end.
- Treating the marker as a node, which either crashes or adds a gap.
- Using a queue that refuses empty entries, which fails on the first marker.

![Diagram: marker ends the level](../diagrams/lo-marker.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the root and a marker] --> B[Pop until the marker]
  B --> C[The marker ends a level]
  C --> D[Push a new marker after the children]
  D --> E[Stop when the queue empties]
```

</details>
