# Breadth-First Search

## What the row asks

The previous two rows fixed how a graph is stored. This row walks one: from a chosen vertex, read every vertex it can reach, in order of how many edges away they are.

The walk is breadth first because it finishes one distance before it starts the next. The last two rows of this chapter walk the same graph depth first, and the difference between the two is only the order the frontier is read.

## The queue

The frontier is a queue: a vertex goes in at the back and comes out at the front. The source goes in first, and each vertex taken out puts its unread neighbours in behind the ones already waiting.

That order is the whole trick. A vertex one edge away is queued before any vertex two edges away, so the queue never holds two distances at once except the boundary between them, and the first time a vertex leaves the queue is the shortest distance to it.

## The level

One pass reads one distance: the size of the queue at the start of the pass is exactly how many vertices sit at that distance, and taking exactly that many out reads the level without mixing it with the next.

The size is read before the pass because the pass changes it. Reading it inside the loop is the classic mistake, and it turns a level walk into a plain walk that never knows where one level ended.

## The mark

A mark per vertex says whether it has entered the queue already. It is set when the vertex enters, not when it leaves.

Setting it on the way out lets the same vertex enter twice, once from each of two neighbours at the same distance, and on a graph with cycles the queue then grows without ever finishing the work.

## Why the first arrival is shortest

Every edge costs one step, so a path of k edges is reached after k levels. A vertex reached at level k has a path of k edges, and no shorter path exists, because a shorter one would have reached it at an earlier level and it cannot be in two levels.

That is why breadth first answers every shortest-path question on an unweighted graph, and why it stops being enough as soon as edges carry weights: a cheap long path can beat a dear short one, and a queue has no way to prefer it.

## The two problems

2039 needs the distance from the master server to every other one, and then a little arithmetic on each server's own timer. The walk supplies the distances; the row says plainly that the arithmetic is the problem's own and not the technique's.

2685 walks each component once, collecting its members, and compares the number of edges inside the component with the number a complete component of that size must have.

![Diagram: the queue, the level and the mark](../diagrams/04-breadth-first-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Source enters the queue] --> B[Read the queue size]
    B --> C[Take that many out]
    C --> D[Queue unread neighbours]
    D --> E{More levels?}
    E -->|yes| B
    E -->|no| F[Walk finished]
    C --> G[Mark on the way in]
    G --> H[Each vertex enters once]
```

</details>

## Where to read next

- [The queue read closely](../explanations/bfs-queue.md) for the frontier and the mark.
- [What the walk costs](../explanations/bfs-costs.md) for the linear cost and the space.
- [Breadth first against the other walks](../comparisons/bfs-versus-dfs-and-dijkstra.md) for when each is the right walk.
- [The walk ledger](../worked-examples/bfs-ledger.md) for this row's numbers and the practice output.
- [The practice route](../problem-sets/bfs-practice.md) for the two problems.
- [The guide](../../patterns/level-order-queue.md) for the queue as a template.
- [Chapter 24](../README.md).
