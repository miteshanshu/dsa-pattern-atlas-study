[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one zigzag walk

## The tree

```
        1
       / \
      2   3
     / \    \
    4   5    6
```

## Level by level, with the direction

The queue starts with one, so the first level's width is one. One is read and its children two and three go in behind. The level is written as it was read, because level zero is forward, so the answer begins `[1]`.

The queue now holds two and three, so the second level's width is two. Two is read and pushes four and five; three is read and pushes six. The level read is `[2, 3]`, but level one is backward, so it is written `[3, 2]`.

The third level's width is three. Four, five and six are read in that order and none has a child. Level two is forward, so it is written `[4, 5, 6]`, and the queue empties.

The answer is `[[1], [3, 2], [4, 5, 6]]`: six visits, a largest queue of three, three levels and one flip.

## The same answer from the front insert form

The depth-first walk meets one at depth zero and appends it, meets two and three at depth one and puts each at the front of that level, so the level becomes `[3, 2]`, and meets four, five and six at depth two and appends them in order. Six visits, a largest depth of two, and two front inserts.

## The same answer from the array form

Written as slots, the tree is `[1, 2, 3, 4, 5, gap, 6]`. Reading it by position gives the plain levels, and reversing the odd one gives the same zigzag lists.

## What the ledger proves

Both forms agree, and the counters say what each one cost: one reversal, or two front inserts. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the ledger](../diagrams/zz-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[First level holds one value] --> B[Second level is written backwards]
  B --> C[Third level is written forwards]
  C --> D[Six nodes in three levels]
  D --> E[One level is flipped]
```

</details>
