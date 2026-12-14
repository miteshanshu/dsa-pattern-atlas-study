[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the view from below

## The tree

The lesson tree is one at the root, two and three below it, four and five under two, and six under three's right.

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## The writes, in the order the walk makes them

Each row is one visit, and the last column is what the distance holds after that visit.

| Node | At | Entry |
| --- | --- | --- |
| 1 | 0 | 0 holds 1 |
| 2 | -1 | -1 holds 2 |
| 3 | 1 | 1 holds 3 |
| 4 | -2 | -2 holds 4 |
| 5 | 0 | 0 holds 5 |
| 6 | 2 | 2 holds 6 |

Read in distance order the map gives four at minus two, two at minus one, five at zero, three at plus one and six at plus two, so the bottom view is four, two, five, three, six.

## What the counters say

Six visits, five distances, and a range from minus two to plus two. The single distance that holds two nodes is zero, and the later, deeper node wins it.

## The same answers from the array form

The tree is slots `[1, 2, 3, 4, 5, gap, 6]`, and the array-form walk gives the same view. The top view of the same tree is four, two, one, three, six, which is the one entry the overwrite changes.

## What the ledger proves

Every distance is written once per node at that distance, the last write is the deepest node, and the counters say what the walk cost: one visit per node. The lesson's demo prints these same numbers, which is why the row's tests can assert them exactly.

![Diagram: five distances and one overwrite](../diagrams/btm-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five distances on the tree] --> B[One sits at zero]
  B --> C[Five overwrites it]
  C --> D[The view reads four, two, five, three, six]
```

</details>
