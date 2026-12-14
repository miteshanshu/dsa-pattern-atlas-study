[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of two views

## The tree

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## Distance by distance

The root is at zero. Two goes to minus one and three to plus one. Four goes to minus two, five back to zero, and six to plus two.

The level walk meets one, then two and three, then four, five and six. Recorded first time only, the distances hold four at minus two, two at minus one, one at zero, three at plus one and six at plus two, so the top view is four, two, one, three, six.

Recorded last time, distance zero is overwritten by five, so the bottom view is four, two, five, three, six.

## What the counters say

Six visits for either view, and five distances, so one node is hidden in the top view and one in the bottom.

## The same answers from the array form

The tree as slots is `[1, 2, 3, 4, 5, gap, 6]`, and the array-form walk gives the same two views.

## What the ledger proves

The two views and the array form agree, and the counters say what each cost: one visit per node. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the ledger](../diagrams/top-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One sits at zero] --> B[Two and three take the sides]
  B --> C[Four and six take the ends]
  C --> D[Five hides behind one]
```

</details>
