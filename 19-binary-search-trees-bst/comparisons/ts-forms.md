[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Three readings of one pair question

## The list, the set and the two iterators

The same question has three readings, and they differ in what they keep and when they can stop.

| Form | What it keeps | Reads | Stops early |
| --- | --- | --- | --- |
| Walk, then two pointers | the whole order | every node | no |
| A set of the values read | the values read so far | until the pair completes | yes |
| Two iterators over the order | one stack per end | every node | no |

The first form is the row's main reading and the one the ordering rule makes possible. The second form needs no rule and answers for any tree. The third form is the same two pointers with the order produced lazily, so it costs the height in space instead of the whole list, and the next row builds exactly that iterator.

## What separates them

The first form is the cheapest in pointer work and the most expensive in what it keeps. The second form can stop as soon as the pair completes, and it keeps the values it read, which is the whole tree when the pair is absent. The third form is the only one whose space is the height of the tree, which is what makes it the answer for a tree that does not fit in memory.

All three cost the same in time in the worst case, which is the size of the tree. The difference is the constant and the space, and whether the answer can arrive before the walk is done.

## Choosing

Choose the walk and the two pointers when the tree is small enough to read whole, which is the case for every tree in this chapter. Choose the set when the tree is not a search tree, or when the pair is likely to complete early. Choose two iterators when the space matters and the order is needed twice, once from each end.

The one form that is wrong everywhere is the nested loop: for every value, a search for its complement. It costs the depth of the tree for each value, so the size times the depth, and it repeats work the other three forms do once.

![Diagram: three readings](../diagrams/ts-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The walk gives a sorted list] --> B[Two pointers move inwards]
  B --> C[A set answers membership]
  C --> D[Two iterators give both ends lazily]
```

</details>

## Where to read next

[The two pointers](../explanations/ts-pointers.md) takes the first form apart, and [the ledger](../worked-examples/ts-ledger.md) holds the counts of all three.
