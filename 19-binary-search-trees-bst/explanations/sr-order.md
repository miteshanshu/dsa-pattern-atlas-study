[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the order answers

## Two kinds of question

A search answers a question about one value. A walk in order answers questions about many: a range, a rank, a neighbour, a merge. The difference is the shape of the work. The search reads one path and stops; the walk reads a subtree and skips the parts the question rules out.

## A range skips a side

The window from thirty-five to sixty-five on the lesson tree shows how much is skipped. The root is fifty, which is inside the window, so both sides are read. Thirty is below the window, so its left subtree, which holds twenty, is never entered. Seventy is above the window, so its right subtree, which holds eighty, is never entered. Five nodes are visited, three values are answered, and two subtrees are skipped whole.

A window that covers everything visits all seven nodes and answers all seven values, which is the walk in order with no pruning. A window that matches nothing visits a path and answers nothing, which is the search that missed.

## A rank adds a subtree without reading it

The number of values smaller than fifty is three. The walk reaches the root, sees that the root is not smaller, and goes left. Thirty is smaller, so the count takes the one for thirty plus the size of its left subtree, which holds twenty, and then looks at thirty's right side, where forty is smaller again. Three values are counted and three nodes are asked, because a subtree's size is known from its root.

## A merge walks two orders

Two trees are read into two sorted lists, and the lists are merged with one comparison per output value. The merge itself needs no tree at all, which is why the two orders are usually collected first: a tree cannot be walked in two places at once without a stack, and a stack is exactly what a collected list replaces.

![Diagram: the range and its skips](../diagrams/sr-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A range skips a side] --> B[Too small goes right]
  B --> C[Too large goes left]
  C --> D[Inside reads both sides]
  D --> E[Five visits for a window]
  E --> F[Seven for the whole tree]
```

</details>

## Where to read next

[The two forms](../comparisons/sr-forms.md) sets the loop and the recursion beside each other, and the [practice route](../problem-sets/sr-practice.md) uses both on real problems.
