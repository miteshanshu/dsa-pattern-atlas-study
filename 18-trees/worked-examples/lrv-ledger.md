[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of the two views

## The tree

The lesson tree is one at the root, two and three below it, four and five under two, and six under three's right.

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## The levels, in the order the walk builds them

| Level | Row and its two ends |
| --- | --- |
| 0 | 1, so the left is 1 and the right is 1 |
| 1 | 2 and 3, so the left is 2 and the right is 3 |
| 2 | 4, 5 and 6, so the left is 4 and the right is 6 |

Read down the left of each row the left view is one, two, four, and read down the right of each row it is one, three, six.

## The same answers from a depth-first walk

Walking left first meets one, then two, then four, then five, then three, then six, and the first node met at each depth is one, two and four. Walking right first meets one, then three, then six, then two, then four, then five, and the first node met at each depth is one, three and six.

## What the counters say

Six visits either way and three levels. The level walk builds three rows, and the depth-first walk reaches a depth of two below the root.

## What the ledger proves

Both walks answer with one value per level, the two answers are the two edges of the same rows, and the counters say what each cost. The lesson's demo prints these numbers, which is why the row's tests can assert them exactly.

![Diagram: three levels and two edges](../diagrams/lrv-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three levels on the tree] --> B[Left takes one, two, four]
  B --> C[Right takes one, three, six]
  C --> D[Six visits either way]
```

</details>
