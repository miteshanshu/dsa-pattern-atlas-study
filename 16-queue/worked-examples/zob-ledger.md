[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Six Nodes, Seven Pops

## The graph

Six nodes and seven roads, three of them free.

```
road      cost
0 - 1       0
1 - 2       0
0 - 2       1
2 - 3       1
3 - 4       0
1 - 4       1
4 - 5       1
```

The walk starts at node `0`. Every pop is written down, with the deque's contents after it, and a plain sweep runs beside the walk as a check.

## The walk, pop by pop

- Node `0` is pushed at the front and taken at cost zero. The free road to `1` puts `1` at the front and the paid road to `2` puts `2` at the back. The deque holds `1 2`.
- Node `1` is taken at cost zero. The free road to `2` lowers `2` from one to zero and puts it at the front, and the paid road to `4` puts `4` at the back. The deque holds `2 2 4`.
- The new `2` is taken at cost zero, and the paid road to `3` puts `3` at the back. The deque holds `2 4 3`.
- The old `2` is taken next and skipped, because `2` is already settled. That is the walk's one stale pop.
- Node `4` is taken at cost one. The free road to `3` cannot lower it, because `3` is already at one, and the paid road to `5` puts `5` at the back. The deque holds `3 5`.
- Node `3` is taken at cost one, and both of its roads lead to settled nodes. The deque holds `5`.
- Node `5` is taken at cost two, and its only road leads back to `4`. The deque is empty.

The order is `0 1 2 4 3 5` at costs zero, zero, zero, one, one and two.

## What the counters say

- Three pushes at the front, for the source and for the two free improvements.
- Four pushes at the back, for the paid roads to `2`, `4`, `3` and `5`.
- Seven pops, six settled nodes and one stale entry.
- Fourteen road ends read, six of them free and eight paid.

## The sweep beside it

- One pass in index order already reaches every node, because the free chain from `0` is walked in the order the nodes are numbered.
- A second pass changes nothing, which is how the sweep knows it is done.
- The six costs it ends with are `0 0 0 1 1 2`, which are the walk's costs.

## Starting somewhere else

The same graph from node `2` settles in the order `2 1 0 3 4 5` with the same six costs and the same counters, because every road is read from both ends. That is a useful check on a graph like this one, where the free roads form a chain that is easy to walk in either direction.

## The two problems, traced

The first problem gives every cell four possible moves, one of which follows the cell's arrow for free and three of which change the arrow for a cost of one.

- On the first official grid the walk changes three signs, because the arrows send it along the top row, back along the second, along the third and down to the corner.
- On the second grid the arrows already lead to the corner, so nothing is changed.
- On the third grid one change is enough: the first cell points right, so changing the second cell's sign sends the path down to the corner.

The second problem charges one for entering a cell that holds an obstacle and nothing for entering an empty one.

- On the first official grid two obstacles are removed, along the top row to the right column.
- On the second grid the empty cells already form a path, so nothing is removed.

![Diagram: six nodes, seven pops](../diagrams/zob-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six nodes, seven roads"]
 A --> B["Costs zero zero zero one one two"]
 B --> C["Seven pops, one stale"]
```

</details>
