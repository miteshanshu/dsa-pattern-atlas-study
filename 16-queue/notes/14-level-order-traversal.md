[Queue](../README.md) | [Repository root](../../README.md)

# Level Order Traversal

## The row and what it asks

The row before this one walked a graph and answered with one number per city. This row walks a tree and answers with the values themselves, gathered into rows: everything at depth zero, then everything at depth one, and so on to the deepest leaf.

A tree has no cycles and no distances to work out, so the question changes shape. Nothing has to be marked, because a tree offers each node exactly one way in. What the walk has to know is where one row ends and the next begins, and the queue answers that on its own: the nodes of one row sit in the queue together, and their children queue behind them.

## The guide this row creates

The technique had no guide, so this row creates [Breadth-First Search](../../patterns/breadth-first-search.md): the page, its diagram and a template implementation taken from the row's own walk.

## The three rules

- Queue the root, then read the queue's size before taking anything, because that number is the width of the row about to come out.
- Take exactly that many nodes, writing each value into the current row and queueing each child behind everything already waiting.
- Repeat until the queue is empty, adding one row per pass.

The size is read before the pass rather than during it, and that is the whole trick: children queued during the pass belong to the next row and must not be taken with this one.

## The lesson

The tree has seven nodes: `3` at the root, `9` and `20` under it, and `15` and `7` under `20`.

- The queue starts with `3`, so the first pass takes one node and answers the row `3`, queueing `9` and `20`.
- The second pass reads a width of two, takes `9` and `20`, answers the row `9 20`, and queues `15` and `7` from `20`, because `9` has no children.
- The third pass reads a width of two, takes `15` and `7`, answers the row `15 7`, and queues nothing.

The rows read `3`, `9 20`, `15 7`, and the counters read five enqueues, five dequeues, three rows and a widest row of two.

## Three more trees, and what they show

- A single node answers one row of one value, from one enqueue and one dequeue, and the widest row is one.
- A tree that leans left, `1` with `2` under it and `3` under that, answers three rows of one value each, from three enqueues and three dequeues.
- An empty tree answers no rows at all, because there is nothing to queue and the walk never starts.

The first two show that the number of rows is the tree's depth rather than its size, and the third shows that an empty tree is answered rather than refused.

## What the answer has to keep true

- Every value appears once and in its own row, which the depth oracle confirms on hundreds of random trees.
- The rows in order are the nodes in order of depth, and the order inside a row is left to right.
- The enqueues and the dequeues are the same number, because each node enters and leaves the queue once.
- The widest row is the largest width the queue ever held, which is the tree's width and not its size.

## Where this goes next

The next row keeps the same walk and starts it from several places at once, which is how a grid of oranges is turned rotten in the fewest minutes. That is a second technique with its own guide, so it begins a new page rather than extending this one.

![Diagram: a tree, its queue and its rows](../diagrams/14-level-order-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A tree and its root"]
 A --> B["The queue holds one row"]
 B --> C["Each row comes out whole"]
```

</details>
