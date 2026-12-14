[Trees](../README.md) | [Repository root](../../README.md)

# 979. Distribute Coins in Binary Tree

## The statement

Every node of a binary tree holds some coins, and the coins add up to the number of nodes. In one move a coin crosses one edge in either direction. Return the fewest moves that leave exactly one coin on every node.

## Hints

1. A subtree either has coins to spare or is short, and the difference has to cross the edge above it.
2. The moves across an edge are the size of that difference, whatever its direction.
3. Each node keeps one coin, so it returns its own coins plus both sides minus one.

## The solution

```java
public final class Q979 {

    private int moves;

    public int distributeCoins(DpNode root) {
        moves = 0;
        excess(root);
        return moves;
    }

    private int excess(DpNode node) {
        if (node == null) {
            return 0;
        }
        int left = excess(node.left);
        int right = excess(node.right);
        moves += Math.abs(left) + Math.abs(right);
        return node.value + left + right - 1;
    }
}
```

## Why it is right

Each subtree returns its surplus, or its shortfall as a negative number. Whatever that number is, that many coins must cross the edge above the subtree, so the absolute value is the cost of that edge. Summing over every edge gives the total, and every move is forced by some edge's imbalance, so the total is the minimum.

## Cost

One visit per node, so the cost is linear, and the extra space is the height of the tree.

## Edges

- `[3, 0, 0]` answers `2`, one coin to each child.
- `[0, 3, 0]` answers `3`, two coins up from the left and one down to the right.
- The empty tree answers `0`, and a single node answers `0`.
- `[1, 0, 2]` answers `2`, one coin crossing each edge.

![Diagram: one signed number per subtree](../diagrams/tdp-solution-979.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for its surplus] --> B[Add both surpluses to the move count]
  B --> C[Return own coins minus one plus both surpluses]
```

</details>
