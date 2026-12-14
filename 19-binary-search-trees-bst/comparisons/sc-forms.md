[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The descent, the walk and the two cases

## Three ways to the successor

| Form | Steps on the lesson tree | Space |
| --- | --- | --- |
| One descent with a record | the depth plus one edge | one reference |
| A walk in order, then the next value | one visit per node | the height |
| The floor-and-ceiling descent of the previous row | one comparison per level | one reference |

The first two answer the question; the third answers the same question as a neighbour question, because the successor of a value is the smallest value not below it that is not the value itself. The descent is the cheapest of the three.

## The two cases against each other

| Case | Cost | Answer |
| --- | --- | --- |
| A right subtree | one step plus the left edge | below the node |
| No right subtree | the depth | above the node |

The first case can be deeper than the second when the right subtree is a chain, and the second is bounded by the depth of the node, so neither case is always cheaper.

## The mirror

The predecessor is the same question from the other side: the rightmost value of the left subtree, or the last ancestor the descent went right from. Both together are the two neighbours of a value, which is what a range question and a nearest-value question need.

- Use the descent for the neighbour of one value.
- Use a walk only when many neighbours of one tree are asked.
- Use the floor and ceiling descent when the value may be absent and a nearest value is wanted.
- Never report the next value of a walk as the successor of a value that is not in the tree.

![Diagram: three ways, two cases](../diagrams/sc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One descent keeps a record] --> B[A walk pays for the whole tree]
  B --> C[The predecessor is the mirror]
  C --> D[Both neighbours come from the same path]
```

</details>

## Where to read next

[The two cases](../explanations/sc-cases.md) takes the descent apart, and the [note](../notes/10-inorder-successor.md) holds the counters.
