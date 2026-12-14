[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Reach a Node

## A queue, one layer at a time

- Nodes come out in the order they were queued, so the passes come out in increasing distance.
- The first time a node is reached is therefore the fewest roads, and its distance is written once.
- Every node is queued once and taken once, and every road is read once from each end, so the walk is linear in the graph.
- This is the walk this row teaches, and the one the guide's template implementation writes.

## A stack, one road at a time

- A stack takes the most recently queued node instead, so the walk follows one route to its end before trying another.
- It still reaches every node of a connected graph and still finds a path to each, but the path it finds is not the shortest in general.
- It is the right walk when the question is whether a path exists, or when the answer is a property of the whole graph rather than a distance.
- It costs the same time as the queue, which is what makes using it for a shortest path a quiet mistake rather than a slow one.

## Relaxation, with no queue at all

- Set the start at zero and every other node to unknown.
- Sweep every node and lower a neighbour's distance whenever the node offers one less than the neighbour holds.
- Repeat until a whole sweep changes nothing, which happens after at most as many sweeps as the largest distance.
- It answers the same distances and needs no frontier, which is why it makes a good oracle for the tests.

## Which is which

- The queue is the definition of the fewest roads written out one layer at a time.
- The stack is the same reachability with the order thrown away, and it is the version to reach for when only reachability matters.
- Relaxation is the definition written as a fixed point, and it costs more time but no queue.

## What all three keep

All three agree on which nodes can be reached, and the queue and relaxation agree on every distance, which the tests check on a hundred and fifty random graphs. They differ in what they say about the order and the paths, not in what they can reach.

![Diagram: a queue, a stack and a sweep](../diagrams/sp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A queue gives distances"]
 A --> B["A stack gives a path"]
 B --> C["Relaxation gives both"]
```

</details>
