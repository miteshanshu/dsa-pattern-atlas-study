[Queue](../README.md) | [Repository root](../../README.md)

# Shortest Path in Unweighted Graph

## The row and what it asks

Every row in this chapter so far walked for the sake of the walk: a tree in rows, a grid in minutes, a grid from many sources at once. This row asks a question about what the walk produced. A graph of nodes joined by roads and one node to start from, and the question is how few roads separate the start from every other node, and which nodes those few roads pass through.

The walk is the one the chapter already has. What is new is that the answer is read off the walk instead of being the walk: the layer a node is taken in is its distance, and the node that queued it is kept so the roads can be listed afterwards.

## The guide this row reuses

The technique already has a guide, [Breadth-First Search](../../patterns/breadth-first-search.md), written for the breadth-first rows before this one. This row adds its own lesson and its own two problems to the same idea rather than writing a second guide.

## The three rules

- Set the start's distance to zero and every other node's distance to unknown, and queue the start.
- When a node is taken, give each unseen neighbour one more than the node's own distance, keep the node as that neighbour's predecessor, and queue it.
- Read a node's distance from the layer it came out in, and read its path by following predecessors back from it and reversing what comes out.

A neighbour is given a distance only the first time it is seen, because the node that reaches it first is in the earliest layer that could reach it, and every later arrival is at least as far.

## The lesson

Eight nodes and seven roads: a ring of five nodes, a tail of three, and one node with no road at all.

```
roads: 0-1, 1-2, 2-3, 3-4, 0-4, 4-5, 5-6
nodes: 0 1 2 3 4 5 6 7
start: 0
```

- The first pass holds node 0 alone, so its width is one, and taking it queues 1 and 4 at distance 1.
- The second pass holds 1 and 4, so its width is two. Taking 1 queues 2, and taking 4 queues 3 and 5, all three at distance 2.
- The third pass holds 2, 3 and 5, so its width is three. Only 5 has an unseen neighbour, which is 6 at distance 3.
- The fourth pass holds 6 alone, so its width is one, and taking it finds nothing unseen.

The order the nodes came out in is 0, 1, 4, 2, 3, 5, 6, and the distances are 0, 1, 2, 2, 1, 2, 3 in that order, with `-1` for node 7. The counters read seven enqueues, seven dequeues, fourteen edges, four layers, a widest layer of three and seven nodes reached, and the relaxation oracle agrees on every distance.

## Three more graphs, and what they show

- A start with no road: node 7 on its own gives one layer, no edge read and one node reached, and every other node stays unknown.
- A ring of four, walked from node 0, gives distance 1 to both its neighbours and 2 to the far node, and the path kept is the one the walk found first, because both routes to the far node are two roads long.
- A chain of five gives five layers with a widest layer of one, so a chain is the shape where the widest layer says nothing at all.

The first shows that a node with no road is answered rather than assumed, and the third shows that the layer count is a distance only because the walk never skips a step.

## What the answer has to keep true

- Every node is queued once and taken once, so the enqueues equal the dequeues and both equal the number of nodes reached.
- A node's distance is one more than the distance of the node that queued it, so no distance is written twice and none is written too large.
- A path holds one node more than the distance it belongs to, begins at the start and ends at the node it was asked for, and a node never reached has no path rather than an empty one.
- The distances equal the ones found by relaxing every node against its neighbours until nothing changes, on a hundred and fifty random graphs.

## Where this goes next

The next row leaves the graph and keeps the queue: a scheduler that has to say which job runs next, with one form built on a plain queue and one on a priority queue.

![Diagram: one start, the queue walking outward](../diagrams/16-shortest-path-in-unweighted-graph.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A graph and one start"]
 A --> B["The queue walks outward"]
 B --> C["Each node keeps a distance"]
```

</details>
