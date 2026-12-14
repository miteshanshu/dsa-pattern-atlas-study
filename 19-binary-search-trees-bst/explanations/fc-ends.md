[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the two ends mean

## A missing answer is not a value

A target below every value has no floor, and a target above every value has no ceiling. Returning minus one or zero for that case would be a lie, because those are values the tree could hold: on a tree of positive values, minus one is a placeholder that can never be told apart from a real answer.

The row returns a missing answer, so the caller has to decide what a missing floor means for its own question. The demonstration prints the word none.

## The two ends of the whole tree

The floor of a value above the largest is the largest value, and the ceiling of a value below the smallest is the smallest value. Those two cases are the extremes of the earlier row seen as answers to a question, and they cost the full height of the tree because the descent has to reach the end of an edge.

| Target | Floor | Ceiling |
| --- | --- | --- |
| 10 | none | 20 |
| 90 | 80 | none |
| 50 | 50 | 50 |

## The empty tree

An empty tree has neither answer for any target, and the descent costs nothing because there is nothing to compare. The row reports both ends as missing after zero steps.

## Where the answers are used

A floor or a ceiling is how a search tree answers a question about the nearest value: the closest value to a target, the insertion point of a value, the range of values a window covers, and the neighbour of a value that is not in the tree. The next two rows name the last two of those as the successor and the predecessor.

![Diagram: the two ends](../diagrams/fc-ends.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A target below every value has no floor] --> B[A target above every value has no ceiling]
  B --> C[A missing answer is not a value]
  C --> D[The floor above the largest is the largest]
  D --> E[An empty tree has neither]
```

</details>

## Where to read next

[Why the candidate is kept](fc-candidates.md) shows the descent, and [the forms](../comparisons/fc-forms.md) compares the two answers with a walk.
