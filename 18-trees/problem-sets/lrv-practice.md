[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the two walks

## Two problems, one walk each

Both problems read the tree once and keep one fact per level or per path, and they differ in which walk they need.

- [1609, Even Odd Tree](https://leetcode.com/problems/even-odd-tree/) checks every level at once, so the level walk is the natural one: the parity of the level decides what its values must be, and the order inside the level decides whether they pass.
- [1448, Count Good Nodes in Binary Tree](https://leetcode.com/problems/count-good-nodes-in-binary-tree/) asks how many nodes are the largest on their own root path, so the walk carries the largest value down the path, which is the depth-first walk with one more thing in its hand.

## How to work them

For 1609, take one level at a time, keep the previous value to compare against, and stop at the first value that fails either the parity or the order.

For 1448, carry the largest value seen so far into both calls, count a node when it is not smaller than that value, and pass the larger of the two down.

## Order

Do 1609 first, because the level walk needs nothing but the level itself. Then do 1448, where the recursion carries a value as well as a depth.

## What to watch

- 1609 needs strictly increasing odd values on even levels and strictly decreasing even values on odd levels.
- 1609 rejects a level that repeats a value, because the order is strict.
- 1448 counts the root always, since nothing on its path is larger.
- 1448 must pass the larger value down, not the node's own value.

![Diagram: two problems on two walks](../diagrams/lrv-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1609 checks every level] --> B[Parity and order together]
  B --> C[1448 carries the largest value]
  C --> D[Both walk the tree once]
```

</details>
