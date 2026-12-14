[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one walk

## The tree

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## Down the left side

One is pushed, so the buffer is one. Two is pushed, so it is one and two. Four is pushed, and four is a leaf, so the buffer is copied as the path one, two, four. Four is popped and the buffer is one and two again.

Five is pushed and copied as one, two, five, then popped. Two is popped, and the buffer is one.

## Down the right side

Three is pushed, so the buffer is one and three. Six is pushed and copied as one, three, six, then popped. Three is popped and the buffer is empty again.

Six visits, three leaves, three copies, and the deepest buffer held three values.

## The same walk with directions

Walking for the six appends a right step at three and another at six, so the directions are right, right. Walking for the five appends a left step at two and a right step at five, so they are left, right.

## The same answers from the array form

The tree as slots is `[1, 2, 3, 4, 5, gap, 6]`, and the array-form walk lists the same three paths in the same order and gives the same directions.

## What the ledger proves

The buffer, the copy and the array form agree, and the counters say what the walk cost: one visit per node and one copy per leaf. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the walk](../diagrams/walk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One is pushed] --> B[Two is pushed and four recorded]
  B --> C[Four is popped, five recorded]
  C --> D[Three and six record the last path]
```

</details>
