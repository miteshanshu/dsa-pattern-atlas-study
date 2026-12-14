[Trees](../README.md) | [Repository root](../../README.md)

# The coin count carries one number

## Surplus and shortfall

Every node must end with one coin, so a subtree either has coins to spare or is short. The number a subtree returns is exactly that difference: its own coins plus what its children returned, minus the one coin it must keep.

The moves across an edge are the size of the imbalance that has to cross it, so the node adds the absolute value of each side's number to the total. That is why one number is enough here, unlike the robber: the question is about the size of a flow, not about a choice.

## Why the absolute value

A subtree with a surplus sends coins upward, and one with a shortfall receives them. Both cost moves, and the number of moves is the same either way, which is what the absolute value counts. The sign still matters for the return, because it says which direction the flow goes.

## What the counters say

On the tree of three, zero, zero the root returns zero, because it gives one coin to each child, and the count is two, one move per edge. Three visits, two moves.

## Where it goes wrong

- Adding the signed numbers instead of their absolute values, so a surplus and a shortfall cancel.
- Forgetting to subtract the coin the node keeps.
- Counting a move at the node instead of at the edge.
- Assuming the coins add up to the node count, which the problem guarantees but a test tree must respect.

![Diagram: surplus across each edge](../diagrams/tdp-coins.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each subtree returns its surplus or shortfall] --> B[The moves across each edge are its absolute size]
  B --> C[The node adds both sides to the count]
  C --> D[And returns its own coins minus one, plus both sides]
```

</details>
