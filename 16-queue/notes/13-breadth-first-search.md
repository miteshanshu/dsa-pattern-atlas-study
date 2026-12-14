[Queue](../README.md) | [Repository root](../../README.md)

# Breadth-First Search

## The row and what it asks

The rows before this one held values that were already there, or made new ones from them. This row walks something that already exists: a graph of cities joined by roads, where each road costs the same and the question is how few roads away a city is.

The queue is the whole idea. It holds the frontier, the cities that have been found but not yet read, and because it hands them out in the order they arrived, every city one road from the start comes out before any city two roads away.

## The guide this row creates

The technique had no guide, so this row creates [Queue-Based Graph Traversal](../../patterns/queue-based-graph-traversal.md): the page, its diagram and a template implementation taken from the row's own walk.

## The three rules

- Mark a city when it is queued, not when it is taken, so no city enters the queue twice.
- Take the city at the front and read every road from it.
- Give each unmarked neighbour the distance of the city that found it plus one, then queue it.

The first distance a city receives is the fewest roads from the start, because every city at a smaller distance has already come out of the queue.

## The lesson

The graph has seven cities and six roads: `0-1`, `0-2`, `1-3`, `2-3`, `3-4`, and a separate pair `5-6`.

- The start is city `0` at distance zero, and its two neighbours `1` and `2` are queued at distance one.
- City `1` comes out first and queues `3` at distance two, and city `2` finds `3` already marked.
- City `3` comes out and queues `4` at distance three, and `4` has nothing new to offer.
- Cities `5` and `6` are never queued, because no road joins them to the start.

The distances read `0 1 1 2 3 -1 -1`, the order the cities came out is `0 1 2 3 4`, and the counters read five enqueues, five dequeues, ten roads read and four layers.

## A second walk, from a city the first never reached

Starting at city `5` the walk reaches only `5` and `6`: the distances read `-1 -1 -1 -1 -1 0 1`, the order is `5 6`, and the counters read two enqueues, two dequeues, two roads and two layers.

Read beside the first walk, the two show that a walk answers for the start it was given and leaves every other city at `-1` rather than guessing.

## What the answer has to keep true

- Every distance is the fewest roads from the start, which the relaxation oracle confirms on hundreds of random graphs.
- The cities reached, the enqueues and the dequeues are the same number, because each city enters and leaves the queue once.
- The roads read are the degrees of the reached cities added up, because every road of a reached city is read once.
- A city that cannot be reached keeps `-1`, and a source outside the graph is refused rather than answered.

## Where this goes next

The next row keeps the same walk and changes what it reports: instead of one distance per city it hands back the cities of each depth as their own list, which is the same queue read one layer at a time.

![Diagram: a graph, a queue and its layers](../diagrams/13-breadth-first-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A graph and a start city"]
 A --> B["The queue holds the frontier"]
 B --> C["Distance grows one layer at a time"]
```

</details>
