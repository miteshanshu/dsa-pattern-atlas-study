[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Walk a Graph

## A queue, layer by layer

- The queue holds the frontier and hands out the oldest city first.
- Distances come out in non-decreasing order, so the first distance a city gets is its shortest.
- Every city is queued once and every road read twice, so the walk is linear in the graph.
- This is the walk this row teaches, and the one the guide's template implementation writes.

## A stack, one branch at a time

- The stack hands out the newest city first, so the walk follows one road to its end before trying another.
- It still reaches every city, and it still reads every road twice.
- It answers reachability, but not the fewest roads, because the first time it reaches a city is not necessarily by the shortest route.
- It is the right choice when the question is about a path that goes deep, such as a maze with one route through it.

## Repeated relaxation, with no container at all

- Start with the source at zero and every other city unknown.
- Sweep every road and lower a city's distance whenever a neighbour offers something smaller.
- Repeat until a whole sweep changes nothing, which happens after at most as many sweeps as the longest shortest path.
- It is slower than the queue and needs no frontier, which is why it makes a good oracle for the tests.

## Which is which

- The queue is the definition of fewest roads written out.
- The stack is the same code with the container swapped, and it answers a different question.
- Relaxation is the definition of distance written as a fixed point, and it costs more time but no queue.

## What both keep

All three agree on which cities can be reached. The queue and relaxation agree on every distance, and the tests compare them on a hundred and fifty random graphs. The stack agrees only on reachability, which is the difference worth remembering.

![Diagram: three containers, three walks](../diagrams/bfs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A queue walks layer by layer"]
 A --> B["A stack follows one branch"]
 B --> C["Relaxation repeats over roads"]
```

</details>
