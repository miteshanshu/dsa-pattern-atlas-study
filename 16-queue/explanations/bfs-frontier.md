[Queue](../README.md) | [Repository root](../../README.md)

# The Frontier and Its Layers

## What the queue is holding

The queue never holds the whole graph. It holds the frontier: the cities that have been found and not yet read. Every city in it was queued by a city that has already come out, so the frontier is always one layer ahead of the walk.

## Why the layers come out in order

- The start is queued alone, so the frontier begins as one layer.
- Taking a city queues only its unmarked neighbours, and those are exactly one road further away.
- So everything queued while one layer is being read belongs to the next layer, and it waits behind everything already in the queue.
- That is why the cities come out in non-decreasing distance, and why a city's first distance is its shortest.

## The three steps of one take

- Take the city at the front and write it down as the next city in the order.
- Read each of its roads and skip the neighbour that is already marked.
- Mark and queue the neighbour that is not, with the distance of the city that found it plus one.

## What it costs

- One enqueue and one dequeue per reached city, so `n` of each at most.
- One road read per road end, so twice the number of roads in the reached part of the graph.
- One distance per city, and a queue that never holds more than one layer's worth of cities.

## What the counters show

On the lesson five cities are reached in four layers: one city at distance zero, two at distance one, one at distance two and one at distance three. Ten roads are read, which is the degrees of those five cities added up, and the queue never holds more than three cities.

On the second walk only two cities are reached, in two layers, from two roads.

## Where it goes wrong

- Reporting the order as the answer, when the answer is the distance and the order is only how the queue happened to empty.
- Reading a city's roads before taking it from the queue, which counts a road twice for nothing.
- Treating the queue as a bag and taking the newest city first, which turns the walk into a depth-first one.

![Diagram: the frontier, one layer behind the walk](../diagrams/bfs-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start city at distance zero"]
 A --> B["Its neighbours wait behind"]
 B --> C["Each layer comes out together"]
```

</details>
