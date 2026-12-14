[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Seven Nodes, Three Rows

## The script

The tree is `3` at the root, `9` and `20` under it, and `15` and `7` under `20`. The queue is written down at the top of every pass, its width is read, and the row is taken whole before the next pass begins. The depth oracle runs beside it.

## Pass by pass

- The queue holds `3`, so the width is one. Taking `3` answers the row `3` and queues `9` and `20`.
- The queue holds `9` and `20`, so the width is two. Taking both answers the row `9 20`, queues `15` and `7` from `20`, and queues nothing from `9`, which has no children.
- The queue holds `15` and `7`, so the width is two. Taking both answers the row `15 7` and queues nothing, and the queue is empty at the top of the next pass, so the walk ends.

## What the counters say

- Five enqueues and five dequeues, one per node of the tree.
- Three rows, one per pass, which is the tree's depth.
- A widest row of two, which is the largest width the queue ever held.
- The oracle agrees with the rows, and it reaches the same answer by descending and dropping each value into its depth.

## The single node and the leaning tree

- A tree of one node answers one row of one value, from one enqueue and one dequeue, with a widest row of one.
- A tree that leans left, `1` with `2` under it and `3` under that, answers three rows of one value each, from three enqueues and three dequeues, with a widest row of one.
- Both show that the number of rows follows the depth rather than the size, and that a width of one on every pass is what a chain looks like from above.

## The two problems, traced

The first problem asks for the rows from the leaves up.

- On the seven-node tree the rows are `3`, `9 20`, `15 7`, and read from the leaves up they are `15 7`, `9 20`, `3`.
- On a single node the one row is the answer either way, and on an empty tree the answer is no rows at all.

The second problem asks for the largest value of every row.

- On the tree `1` with `3` and `2` under it, `5` and `3` under `3` and `9` under `2`, the rows are `1`, `3 2` and `5 3 9`, and the largest of each is `1`, `3` and `9`.
- On a tree of three nodes the rows are `1` and `2 3`, and the largest of each is `1` and `3`.

![Diagram: seven nodes, three rows](../diagrams/lo-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seven nodes, three rows"]
 A --> B["Five queued, five taken"]
 B --> C["Widest row is two"]
```

</details>
