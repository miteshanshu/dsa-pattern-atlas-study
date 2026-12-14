[Queue](../README.md) | [Repository root](../../README.md)

# Two Costs, Two Ends, One Sweep

## What the sweep does

The sweep form throws the frontier away. It walks every node in index order, reads its roads, and lowers a neighbour's distance whenever the road is cheaper than the way the neighbour was reached before. It repeats the whole pass until a pass changes nothing, and then every distance is final.

That is a slow way to answer the question and a good way to check the answer, because it uses no container and no ordering at all. If the deque walk and the sweep disagree, the walk is wrong.

## Why the sweep agrees with the deque

- Both start with the source at zero and every other node at the largest `int`.
- Both only lower a distance, and both take the smallest value they can prove.
- The sweep stops when no road can improve anything, which is the definition of a shortest distance.
- The deque stops when no node is left to settle, and its order guarantees that each node was settled at its smallest cost.
- So the two agree exactly, and the agreement is what the tests check on two hundred random graphs.

## Why the sweep is only a check

- One pass costs every road end, and the number of passes is the longest chain of paid roads, so the sweep is slower than the walk by that factor.
- The sweep needs no extra memory beyond the distance array, which is why it is easy to write.
- The sweep cannot report an order, because it settles nothing in particular.

## What the numbers say

On the lesson the sweep needs two passes: the first already reaches every node, because the free chain from `0` is walked in index order, and the second changes nothing and stops the sweep. The costs it ends with are `0 0 0 1 1 2`, which are the walk's costs.

The two forms therefore report the same six numbers and differ only in how much work they did to find them.

## Where it goes wrong

- Stopping after one pass, which leaves every node behind a paid road at the largest `int`.
- Relaxing a node whose distance is still the largest `int`, which invents a distance from an unreached node.
- Repeating until a fixed number of passes rather than until nothing changes, which either stops early or runs too long.
- Forgetting that a road is read from both of its ends, so a distance is only ever lowered in one direction.
- Treating the sweep's order as a settling order, which it is not.

![Diagram: costs rise by one, the sweep settles](../diagrams/zob-relax.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Costs rise by one only"]
 A --> B["Two levels in the deque"]
 B --> C["Pops never fall back"]
```

</details>
