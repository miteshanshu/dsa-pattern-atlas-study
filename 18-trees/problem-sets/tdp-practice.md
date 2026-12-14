[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for tree tables

## Two problems, two tables

Both problems are postorder walks that return a fact per subtree and combine it at the parent, and they differ in how big the table is.

- [337, House Robber III](../solutions/house-robber-iii-337.md) asks for the largest haul when no two joined houses may both be taken.
- [979, Distribute Coins in Binary Tree](../solutions/distribute-coins-in-binary-tree-979.md) asks for the fewest moves that leave one coin on every node.

## How to work them

For 337, each subtree returns two numbers: what it is worth if its root is taken, and what it is worth if not. A taken root adds its children's skipped values; a skipped root takes the better entry of each child. The answer is the larger of the root's two entries.

For 979, each subtree returns one signed number: its surplus or its shortfall. The node adds the absolute value of each side to the move count, and returns its own coins plus both sides minus the one it keeps.

## Order

Do 337 first, because the table has two entries and the combination is the whole idea. Then do 979, where the table collapses to one number and the absolute value does the counting.

## What to watch

- 337 must add the children's skipped values when the root is taken.
- 337 must return the larger of the root's two entries.
- 979 must add absolute values, or a surplus and a shortfall cancel.
- 979 must subtract the coin each node keeps.

![Diagram: the two tables](../diagrams/tdp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[337 chooses houses that are not joined] --> B[979 moves coins until every node has one]
  B --> C[Both return a fact per subtree]
  C --> D[337 keeps two numbers, 979 one]
```

</details>
