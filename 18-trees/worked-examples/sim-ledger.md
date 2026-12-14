[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of a paired walk

## What is counted

The lesson tree holds one at the root, two and three below it, four and five under the two, and six as the right child of the three. The walk is run against a copy of it, so every pair should match, and the ledger records the order in which the pairs are visited.

## The thirteen pairs

| Pair | Values |
| --- | --- |
| 1 | one, one |
| 2 | two, two |
| 3 | four, four |
| 4 | empty, empty |
| 5 | empty, empty |
| 6 | five, five |
| 7 | empty, empty |
| 8 | empty, empty |
| 9 | three, three |
| 10 | empty, empty |
| 11 | six, six |
| 12 | empty, empty |
| 13 | empty, empty |

The left side is finished before the right, which is why the four and the five come before the three.

## The same tree with one leaf changed

Change the last leaf from six to seven and the walk visits the first ten pairs as before, then pair eleven compares six with seven and answers false. Eleven pairs, not thirteen, because the two empty pairs below that leaf are never reached.

## A shape difference near the root

One tree with a two on the left against one with a two on the right answers false at pair two: the roots match, then one side is a node and the other is empty.

## What the ledger shows

The count of pairs is the count of positions the walk actually visits, and a copy of a six-node tree visits thirteen of them. The difference between thirteen and eleven is the whole point of stopping early: the walk pays for the pairs above a difference and nothing below it.

![Diagram: the pairs in order](../diagrams/sim-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Pair one: the roots] --> B[Pair two: left of left]
  B --> C[Down to the leaves]
  C --> D[Thirteen pairs for a copy]
```

</details>
