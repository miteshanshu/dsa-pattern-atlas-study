[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one bottom-up check

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## Up from the leaves

Four, five and six are leaves, so each returns a height of one, and none of them has a side to compare with.

Two receives one and one, which differ by zero, so it returns two. Three receives zero from its empty left side and one from six, which differ by one, so it returns two.

One receives two and two, which differ by zero, so it returns three, and no node ever reported the sentinel. The tree is balanced, from six visits.

## The lopsided tree

Now take a root with one left branch three levels deep. The deepest leaf returns one, its parent returns two, and the node above returns three while its other side is empty.

At the root the two sides are three and zero, which differ by three, so the sentinel is reported there, and the check answers false. The sentinel travelled up once and was seen twice in the counters, because the node that produced it and the node above it both recorded a failure.

## The same walk checking search order

Returning ranges instead of heights, four, five and six return one-number ranges of themselves. Two receives four and five, and five is not below two, so the range fails and the failure travels up. One receives that failure and reports false.

Six visits, and the answer is that the values are not in search order, which the in-order reading four, two, five, one, three, six confirms.

## What the ledger proves

Both checks agree with the array form, and the counters say what each cost: six visits for a tree of six nodes, with no subtree measured twice. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: no side differs by more than one](../diagrams/bal-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The leaves return a height of one] --> B[Each parent compares its two sides]
  B --> C[No side differs by more than one]
  C --> D[So the tree is balanced]
```

</details>
