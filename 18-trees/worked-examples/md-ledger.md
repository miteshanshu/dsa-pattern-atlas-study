[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one depth measurement

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## The recursion, node by node

Four and five are leaves, so each asks two empty subtrees, gets zero from both, and answers one. Two takes the larger of one and one, adds one, and answers two.

Six is a leaf on three's right, so it answers one, and three answers two because its left subtree is empty and its right is not.

One takes the larger of two and two, adds one, and answers three. Six visits were made, and the deepest level reached was three.

## The queue, level by level

The queue starts with one. The first pass reads one node and pushes two and three, so one level is counted and the largest queue so far is two. The second pass reads two nodes and pushes four, five and six, so a second level is counted and the queue reaches three. The third pass reads three nodes and pushes nothing, so a third level is counted and the queue empties.

Six visits, three levels and a largest queue of three, so the depth is three.

## The same answer from the array form

Written as slots, the tree is `[1, 2, 3, 4, 5, gap, 6]`. The deepest non-empty slot is six, which sits at level three, so the depth is three without any walk at all.

## What the ledger proves

Both forms agree with the array form, and the counters say what each cost: the recursion went three calls deep, and the queue never held more than three nodes. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: three levels](../diagrams/md-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[First level holds one node] --> B[Second level holds two]
  B --> C[Third level holds three]
  C --> D[Six nodes in three levels]
  D --> E[So the depth is three]
```

</details>
