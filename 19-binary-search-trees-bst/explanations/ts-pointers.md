[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Two pointers on an order that is already sorted

## Why one comparison is enough

The order of a search tree is sorted, so the smallest value is at one end and the largest at the other. The two ends give the smallest possible sum and the largest possible sum of two different values, and every other pair sits between them. A sum that is too small therefore cannot be fixed by keeping the smallest value and looking for a smaller partner, because there is none; the smallest value has to go. A sum that is too large cannot be fixed by keeping the largest value, so the largest has to go.

Each comparison therefore removes one value from the search for good, and the two pointers meet after at most the size of the tree in moves. No pair is ever visited twice.

## The counts on the lesson tree

| Target | First comparison | Last comparison | Moves |
| --- | --- | --- | --- |
| 100 | 20 + 80 | 20 + 80 | 1 |
| 90 | 20 + 80 | 20 + 70 | 2 |
| 60 | 20 + 80 | 20 + 40 | 5 |
| 95 | 20 + 80 | 40 + 50 | 6 |

The target of one hundred is answered by the two ends at once. The target of ninety-five is answered by nothing, and the pointers walk towards each other until they meet, which costs six moves for seven values.

## What the walk costs before the pointers start

The pointers need the whole order, so the walk reads every node first, and its cost does not depend on the target: seven reads for every one of the four targets above. The saving of the two pointers is in the moves, not in the reads.

That is why the iterator form exists. Two iterators, one that yields the values ascending and one that yields them descending, give the same two ends without materialising the list, and they cost one stack per end instead of the whole order. The row describes that form and does not code it, because the next row builds the iterator.

## Where the form is the wrong tool

The form needs an order. On a general binary tree there is no sorted order to walk, so the two-pointer form has nothing to point at, and the question falls back to the set. On a search tree that is a chain, the order is still sorted and the pointers still work, but the walk costs the length of the chain.

![Diagram: two pointers](../diagrams/ts-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The smallest and the largest] --> B[Compare their sum]
  B --> C[Too small: drop the smallest]
  C --> D[Too large: drop the largest]
  D --> E[They meet after at most the size]
```

</details>

## Where to read next

[The set](ts-set.md) answers the same question without the order, and [the ledger](../worked-examples/ts-ledger.md) records every count on this page.
