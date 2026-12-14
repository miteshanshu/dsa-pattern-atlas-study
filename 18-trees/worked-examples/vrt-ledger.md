[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one column walk

## The tree

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## Column by column

The root is at column zero. Two goes one left, to minus one, and three one right, to plus one. Four goes one left again, to minus two, five back to zero, and six one right of three, to plus two.

The walk meets one, then two and three, then four, five and six. Grouped by column and read left to right, the answer is four alone at minus two, two at minus one, one and five at zero, three at plus one and six at plus two.

Six visits, three levels, and five columns.

## The same walk on two other questions

The width of the lesson tree is four, measured on its deepest level, where the leftmost node sits at position zero and the rightmost at position three. The tree is not complete, because there is a gap before its last leaf.

## The same answers from the array form

The tree as slots is `[1, 2, 3, 4, 5, gap, 6]`, and the array-form walk gives the same columns, the same width and the same verdict.

## What the ledger proves

The columns, the width and the verdict agree with the array form, and the counters say what the walk cost: one visit per node. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the columns](../diagrams/vrt-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One sits at column zero] --> B[Two is one left and three one right]
  B --> C[Four and five share the left columns]
  C --> D[Six is far right]
```

</details>
