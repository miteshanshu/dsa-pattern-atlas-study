[Queue](../README.md) | [Repository root](../../README.md)

# Marking a City When It Is Queued

## The mistake the mark prevents

A graph has many roads into the same city. Without a mark, a city found by two neighbours would be queued twice, taken twice and read twice, and on a graph with a cycle the queue would keep growing without ever finishing.

The mark is one boolean per city, set at the moment the city is queued.

## Why the mark goes on at the enqueue

- The queue already knows the city is coming, so nothing else should queue it again.
- Marking at the dequeue leaves a window: two neighbours read before the city is taken would both queue it.
- Marking at the enqueue closes that window, because the first neighbour to find the city marks it before the second one looks.

## Each city once, each road twice

- Each city is queued once, so the enqueues equal the cities reached.
- Each city is taken once, so the dequeues equal the cities reached too.
- Each road is read from both of its ends, so the roads read are the degrees of the reached cities added up, which is twice the roads inside the reached part plus the roads that leave it.

## What changes when the mark moves

- Marked at the enqueue, the counters read enqueues equal to cities reached, and the queue stays at most one layer wide.
- Marked at the dequeue, the enqueues climb above the cities reached, and the same city can be written into the order twice.
- No mark at all loops forever on a graph with a cycle, because the two ends of a road keep queueing each other.

## Where it goes wrong

- Marking the source late, so its own neighbours queue it again.
- Reusing one mark array for a second walk from a different start, which hides every city the first walk reached.
- Marking the neighbour but forgetting to queue it, which loses the rest of that branch.

![Diagram: the mark set at the enqueue](../diagrams/bfs-marking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark a city when it is queued"]
 A --> B["Each city enters once"]
 B --> C["Each road is read twice"]
```

</details>
